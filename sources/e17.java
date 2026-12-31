// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.ViewGroup;
import android.widget.Toast;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e17 implements ot1, m12, v86, ResultCallback, eqa, r73 {
    public static hcg e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public e17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        u07 u07Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            qf6.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = d47.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                log.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                log.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            u07Var = new z07(context, str, bundle);
            this.b = u07Var;
        } else if (i2 >= 29) {
            u07Var = new x07(context, str, bundle);
            this.b = u07Var;
        } else if (i2 >= 28) {
            u07Var = new v07(context, str, bundle);
            this.b = u07Var;
        } else {
            u07Var = new u07(context, str, bundle);
            this.b = u07Var;
        }
        Looper myLooper = Looper.myLooper();
        B(new o07((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        u07Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new bn3(context, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e17 b(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e2) {
                e = e2;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e3) {
            e = e3;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new e17(fileChannel, fileLock, (byte) 23);
        } catch (IOException e4) {
            e = e4;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e5) {
            e = e5;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e6) {
            e = e6;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public static Task c(Context context, Intent intent, boolean z) {
        hcg hcgVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            hcgVar = e;
            if (hcgVar == null) {
                hcgVar = new hcg(context);
                e = hcgVar;
            }
        }
        if (!z) {
            return hcgVar.b(intent).continueWith(new mc((byte) 1), new lq3((byte) 26));
        }
        if (sca.p().s(context)) {
            irg.c(context, hcgVar, intent);
        } else {
            hcgVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public final void A() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void B(r07 r07Var, Handler handler) {
        u07 u07Var = (u07) this.b;
        synchronized (u07Var.d) {
            u07Var.l = r07Var;
            u07Var.a.setCallback((q07) r07Var.e, handler);
            r07Var.d0(u07Var, handler);
        }
    }

    public final void C(hx6 hx6Var) {
        u07 u07Var = (u07) this.b;
        u07Var.i = hx6Var;
        MediaSession mediaSession = u07Var.a;
        Bundle bundle = hx6Var.a;
        MediaMetadata mediaMetadata = hx6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) hx6.c.get(str);
                    if (num == null) {
                        num = -1;
                    }
                    int intValue = num.intValue();
                    if (intValue == 0) {
                        builder.putLong(str, bundle.getLong(str));
                    } else if (intValue == 1) {
                        builder.putText(str, bundle.getCharSequence(str));
                    } else if (intValue == 2) {
                        builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                    } else if (intValue != 3) {
                        Object obj = bundle.get(str);
                        if (obj == null || (obj instanceof CharSequence)) {
                            builder.putText(str, (CharSequence) obj);
                        } else if (obj instanceof Long) {
                            builder.putLong(str, ((Long) obj).longValue());
                        }
                    } else {
                        builder.putRating(str, (Rating) bundle.getParcelable(str));
                    }
                }
            } catch (RuntimeException e2) {
                log.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            hx6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void D(bl8 bl8Var) {
        RemoteCallbackList remoteCallbackList;
        u07 u07Var = (u07) this.b;
        u07Var.g = bl8Var;
        synchronized (u07Var.d) {
            int beginBroadcast = u07Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = u07Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((sn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(bl8Var);
                } catch (RemoteException | SecurityException e2) {
                    log.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = u07Var.a;
        PlaybackState playbackState = bl8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(bl8Var.a, bl8Var.b, bl8Var.d, bl8Var.n);
            builder.setBufferedPosition(bl8Var.c);
            builder.setActions(bl8Var.e);
            builder.setErrorMessage(bl8Var.h);
            for (al8 al8Var : bl8Var.r) {
                al8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(al8Var.a, al8Var.b, al8Var.c);
                builder2.setExtras(al8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(bl8Var.s);
            builder.setExtras(bl8Var.w);
            playbackState = builder.build();
            bl8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void E(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((c17) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    log.e("MediaSessionCompat", zo6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        u07 u07Var = (u07) this.b;
        MediaSession mediaSession = u07Var.a;
        u07Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            c17 c17Var = (c17) obj2;
            MediaSession.QueueItem queueItem = c17Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(c17Var.a.a(), c17Var.b);
                c17Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final m8f F(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                log.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new pq3();
            }
            if (i == iArr[i2]) {
                return ((yw9[]) this.c)[i2];
            }
            i2++;
        }
    }

    public final void G(long j, osd osdVar, yjf yjfVar) {
        vh1 vh1Var = new vh1();
        gg7 gg7Var = (gg7) this.b;
        gg7Var.C1(j);
        vh1Var.j = j;
        vh1Var.k = gg7Var.O0(Long.valueOf(-j));
        se7 se7Var = new se7(vh1Var, osdVar, yjfVar, (byte) 8);
        x0 x0Var = new x0(vh1Var, yjfVar, (byte) 15);
        ConnectionsManager.getInstance(zhf.w0).sendRequest(new e9e((byte) 7), new wo0((yjf) x0Var, gg7.w1(zhf.w0), (yjf) se7Var, (byte) 1));
    }

    @Override // m12
    public final boolean G1() {
        return false;
    }

    public final void H() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((e55) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    @Override // ot1
    public final void I(int i) {
        ((wu1) this.c).k(i, 0, true, 0, true, 0);
    }

    @Override // m12
    public final boolean Z() {
        return false;
    }

    @Override // r73
    public final t73 createDataSource() {
        return new lb3((Context) this.b, ((gk4) this.c).createDataSource());
    }

    public final void d() {
        String str = (String) this.b;
        try {
            new File((File) ((xf4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    public final void e(fa3 fa3Var) {
        synchronized (fa3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new h50(this, fa3Var, (byte) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList f() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        jt2 jt2Var = (jt2) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) jt2Var.b;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new zq2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    public final void g() {
        x42 x42Var = (x42) this.c;
        if (x42Var.Y0 == this.b) {
            x42Var.Y0 = null;
            x42Var.X0 = false;
        }
    }

    public final gm7 h(int i, long j, boolean z) {
        jt2 jt2Var = (jt2) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray k = jt2Var.k(j, 0L);
        gm7 gm7Var = (gm7) (k != null ? k.get(j2) : null);
        if (gm7Var != null || !z) {
            return gm7Var;
        }
        gm7 gm7Var2 = new gm7();
        jt2Var.o(j, 0L, j2, gm7Var2);
        return gm7Var2;
    }

    @Override // v86
    public final void i() {
        ((ga2) this.c).k0(true);
    }

    public final void j(long j, yjf yjfVar) {
        fle fleVar = new fle();
        fleVar.peer = ((gg7) this.b).n1(j);
        ((ConnectionsManager) this.c).sendRequest(fleVar, new th1(yjfVar, (byte) 0));
    }

    public final w94 k(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((ta3) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (w94) a.newInstance(objArr);
        } catch (Exception e3) {
            lq3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override // v86
    public final void l() {
        ga2 ga2Var = (ga2) this.c;
        qw5 qw5Var = new qw5((Context) this.b, ga2Var.p0, ga2Var.c0, ga2Var.s0, ga2Var, ga2Var.d0, true, gd2.T(ga2Var.b0));
        ga2Var.t0 = qw5Var;
        qw5Var.show();
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        om9 om9Var = ((b82) this.c).N;
        s12 s12Var = (s12) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            hm0 hm0Var = om9Var.m4;
            om9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof ds6)) {
                    i4++;
                } else if (hm0Var != null) {
                    om9Var.Y1(hm0Var, (ds6) obj);
                } else {
                    om9Var.j2((ds6) obj);
                }
            }
        }
        om9Var.m4 = null;
        s12Var.V(true);
    }

    @Override // eqa
    public final void m(int i) {
        gj2 gj2Var = (gj2) this.c;
        gj2Var.s1 = i;
        gj2Var.z0(true);
    }

    public final void n(i9 i9Var) {
        sca scaVar = (sca) this.b;
        ((ActionMode.Callback) scaVar.b).onDestroyActionMode(scaVar.o(i9Var));
        pq pqVar = (pq) this.c;
        if (pqVar.I != null) {
            pqVar.f.getDecorView().removeCallbacks(pqVar.J);
        }
        if (pqVar.H != null) {
            yrf yrfVar = pqVar.K;
            if (yrfVar != null) {
                yrfVar.b();
            }
            yrf a = fqf.a(pqVar.H);
            a.a(0.0f);
            pqVar.K = a;
            a.d(new fq(this, (byte) 2));
        }
        pqVar.y = null;
        ViewGroup viewGroup = pqVar.N;
        WeakHashMap weakHashMap = fqf.a;
        vpf.c(viewGroup);
        pqVar.y();
    }

    public final void o(long j, File file) {
        synchronized (((q40) this.c).c) {
            ((q40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        we2 we2Var = (we2) this.c;
        gf2 gf2Var = (gf2) this.b;
        ws7.f(we2Var.a).d(new sa2(this, gf2Var.d((gf2Var.f.c ? 2 : 0) | 5), (byte) 10));
        we2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(jxb jxbVar) {
        Toast.makeText(((we2) this.c).getContext(), jxbVar.text, 0).show();
    }

    @Override // eqa
    public final void p() {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.z(0 - ej2Var.getScrollX(), ((gj2) this.c).m1.getMeasuredHeight() - ej2Var.getScrollY(), false);
    }

    public final void q(long j, File file) {
        synchronized (((q40) this.c).c) {
            ((q40) this.c).d.put(Long.valueOf(j), file);
        }
        ((q40) this.c).a.post(new p40(this, j, (pr6) this.b, file, (byte) 1));
    }

    public final boolean r(i9 i9Var, p57 p57Var) {
        ViewGroup viewGroup = ((pq) this.c).N;
        WeakHashMap weakHashMap = fqf.a;
        vpf.c(viewGroup);
        sca scaVar = (sca) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) scaVar.b;
        qib o = scaVar.o(i9Var);
        zoa zoaVar = (zoa) scaVar.e;
        Menu menu = (Menu) zoaVar.get(p57Var);
        if (menu == null) {
            menu = new n67((Context) scaVar.c, p57Var);
            zoaVar.put(p57Var, menu);
        }
        return callback.onPrepareActionMode(o, menu);
    }

    @Override // ot1
    public final void t(boolean z, boolean z2) {
        y21 y21Var;
        int i;
        wu1 wu1Var = (wu1) this.b;
        wu1 wu1Var2 = (wu1) this.c;
        if (!z) {
            z77 z77Var = (z77) wu1Var2.c5.get(Integer.valueOf(wu1Var2.e5));
            if (z77Var == null) {
                z77Var = (z77) wu1Var2.L6[0].get(wu1Var2.e5);
            }
            wu1Var2.bd(z77Var);
            return;
        }
        ArrayList arrayList = new ArrayList(wu1Var2.a5);
        ArrayList arrayList2 = new ArrayList(wu1Var2.c5.values());
        c41 c41Var = null;
        if (z2) {
            i = ((e) wu1Var2).currentAccount;
            SharedPreferences sharedPreferences = gg7.w1(i).c4;
            if (wu1Var2.a5.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + wu1Var2.q6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + wu1Var2.q6, ((Integer) wu1Var2.a5.get(0)).intValue()).commit();
            }
            wu1Var2.Bd(0, true);
        } else {
            wu1Var2.getNotificationCenter().k(ws7.v0, Long.valueOf(wu1Var2.q6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        c41 c41Var2 = wu1Var2.T3;
        if (c41Var2 != null) {
            c41Var2.b();
        }
        wu1Var2.U3 = true;
        int i2 = wu1Var2.V3 + 1;
        wu1Var2.V3 = i2;
        int l7 = wu1Var2.B4 ? wu1Var.l7() : wu1Var2.l7();
        if (!wu1Var2.B4) {
            wu1Var = wu1Var2;
        }
        ArrayList arrayList3 = new ArrayList(wu1Var.a5);
        f9a f9aVar = new f9a(this, z2, arrayList, arrayList2, l7, i2);
        vs1 vs1Var = new vs1(this, z2, arrayList3, i2);
        uu1 uu1Var = wu1Var2.Na;
        if (wu1Var2.getParentActivity() == null) {
            vs1Var.run();
        } else {
            if (z2) {
                z31 z31Var = new z31(wu1Var2.getParentActivity(), uu1Var);
                z31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                z31Var.b.setText(rf6.M0(2131746755, null));
                z31Var.c.setText(rf6.M0(2131746754, null));
                y21Var = z31Var;
            } else {
                j31 j31Var = new j31(wu1Var2.getParentActivity(), uu1Var);
                j31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                j31Var.b.setText(rf6.G(l7, "MessagesUnpinned", new Object[0]));
                y21Var = j31Var;
            }
            a41 a41Var = new a41(uu1Var, wu1Var2.getParentActivity(), true);
            a41Var.b = f9aVar;
            a41Var.c = vs1Var;
            y21Var.setButton(a41Var);
            c41Var = c41.g(wu1Var2, y21Var, 5000);
        }
        wu1Var2.T3 = c41Var;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    il0 il0Var = (il0) this.c;
                    if (il0Var == null) {
                        il0Var = ((f17) this.b).G();
                        this.c = il0Var;
                    }
                    return il0Var.toString();
                } catch (fs7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final void u(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        vr5 q = vr5.q(hashSet);
        hashSet.clear();
        mp4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            ob3 ob3Var = (ob3) listIterator.next();
            ob3Var.getClass();
            ob3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void v(fq4 fq4Var) {
        rk0 rk0Var = (rk0) this.c;
        ina inaVar = (ina) this.b;
        int i = fq4Var.b;
        if (i == 0) {
            rk0Var.execute(new hzg((Object) inaVar, (Object) fq4Var.a, (byte) 3));
        } else {
            rk0Var.execute(new yw(inaVar, i));
        }
    }

    @Override // ot1
    public final void w(String str) {
        ((wu1) this.c).Da(str, false);
    }

    @Override // m12
    public final void x(o1 o1Var) {
        ws7.f(((b82) this.c).M).d(o1Var);
    }

    public final Task y(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        mc mcVar = (mc) this.c;
        boolean z = s6i.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(mcVar, new u73(context, intent, (byte) 3)).continueWithTask(mcVar, new li((Object) context, (Object) intent, z2, (byte) 7)) : c(context, intent, z2);
    }

    public final void z(ob3 ob3Var) {
        ((HashSet) this.b).add(ob3Var);
        if (((ob3) this.c) != null) {
            return;
        }
        this.c = ob3Var;
        l74 e2 = ob3Var.b.e();
        ob3Var.z = e2;
        mb3 mb3Var = ob3Var.s;
        String str = pjf.a;
        e2.getClass();
        mb3Var.getClass();
        mb3Var.obtainMessage(1, new nb3(ud6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e2)).sendToTarget();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // m12
    public final void A0() {
    }

    @Override // v86
    public final void a() {
    }

    @Override // m12
    public final void n0() {
    }

    @Override // v86
    public final void s() {
    }

    @Override // m12
    public final void I0(Object obj) {
    }

    @Override // m12
    public final void V(s8d s8dVar) {
    }

    public /* synthetic */ e17(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public e17(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new jt2((byte) 12);
                this.c = new SparseIntArray();
                break;
            case 10:
                break;
            case 26:
                this.b = new HashSet();
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new fgg(this);
                break;
        }
    }

    public e17(int i) {
        this.a = (byte) 13;
        this.b = gg7.w1(i);
        this.c = ConnectionsManager.getInstance(i);
    }

    public e17(f17 f17Var) {
        this.a = (byte) 8;
        this.b = f17Var;
    }

    public e17(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 25:
                gk4 gk4Var = new gk4((byte) 6);
                this.b = context.getApplicationContext();
                this.c = gk4Var;
                break;
            case 29:
                this.b = context;
                this.c = null;
                break;
            default:
                this.b = context;
                this.c = new mc((byte) 1);
                break;
        }
    }

    public e17(Handler handler, l50 l50Var) {
        this.a = (byte) 6;
        if (l50Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = l50Var;
    }

    public e17(kf3 kf3Var) {
        this.a = (byte) 28;
        this.c = kf3Var;
    }

    public /* synthetic */ e17(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public e17(ta3 ta3Var) {
        this.a = (byte) 27;
        this.b = ta3Var;
        this.c = new AtomicBoolean(false);
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
