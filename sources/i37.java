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
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class i37 implements me2, hq9, o93, v81, hw3, d68, wp4 {
    public static kcd e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public i37(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        y27 y27Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            jh6.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = g67.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                ood.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                ood.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            y27Var = new d37(context, str, bundle);
            this.b = y27Var;
        } else if (i2 >= 29) {
            y27Var = new b37(context, str, bundle);
            this.b = y27Var;
        } else if (i2 >= 28) {
            y27Var = new z27(context, str, bundle);
            this.b = y27Var;
        } else {
            y27Var = new y27(context, str, bundle);
            this.b = y27Var;
        }
        Looper myLooper = Looper.myLooper();
        P(new s27((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        y27Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new wr3(context, this);
    }

    public static pm2 A(pm2 pm2Var, List list) {
        pm2Var.getClass();
        Map map = pm2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new pm2(hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i37 c(Context context) {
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
            return new i37(fileChannel, fileLock, false, (byte) 17);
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

    public static Task d(Context context, Intent intent, boolean z) {
        kcd kcdVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            kcdVar = e;
            if (kcdVar == null) {
                kcdVar = new kcd(context);
                e = kcdVar;
            }
        }
        if (!z) {
            return kcdVar.b(intent).continueWith(new tc((byte) 1), new hu3((byte) 22));
        }
        if (uga.E().K(context)) {
            mrd.c(context, kcdVar, intent);
        } else {
            kcdVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList B() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        fid fidVar = (fid) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) fidVar.b;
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
            arrayList2.add(new ss2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // hq9
    public final wz5 D(View view) {
        s92 s92Var = (s92) this.c;
        wz5 wz5Var = new wz5(s92Var, (iwb) this.b, view, false, false, true);
        s92Var.T = wz5Var;
        return wz5Var;
    }

    public final ma4 E(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((mc3) this.b).a();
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
            return (ma4) a.newInstance(objArr);
        } catch (Exception e3) {
            hu3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override // hq9
    public final void F() {
        s92 s92Var = (s92) this.c;
        s92Var.u0();
        s92Var.v0();
    }

    public final KeyListener G(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof b04) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new b04(keyListener);
    }

    @Override // hq9
    public final void H(gq9 gq9Var, View view) {
        s92 s92Var = (s92) this.c;
        wz5 wz5Var = new wz5(s92Var, (iwb) this.b, view, false, false, true);
        wz5Var.h0 = true;
        s92Var.T = wq9.c(wz5Var, s92Var.d.k1, s92Var.getContext(), (iwb) this.b, gq9Var, true);
    }

    public final void I(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, da9.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            Q(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final yz3 J(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        wr3 wr3Var = (wr3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            i37 i37Var = (i37) wr3Var.b;
            if (!(inputConnection instanceof yz3)) {
                inputConnection = new yz3((EditText) i37Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (yz3) inputConnection2;
    }

    public final void K(pm2 pm2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                ffc.d();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!A(pm2Var, list).equals(A((pm2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = pm2Var;
    }

    public final void L(long j, byte[] bArr) {
        c40 c40Var = (c40) this.c;
        if (c40Var.g) {
            c40Var.g = false;
            c40Var.b.h();
            return;
        }
        p40 p40Var = c40Var.b;
        p40Var.getClass();
        p40.q();
        n40 n40Var = p40Var.z;
        File file = (p40Var.G != 5 || n40Var == null) ? null : n40Var.b;
        nt6 nt6Var = (nt6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = nt6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            mf4.e("AudioRecorderV2 failed", illegalStateException);
            dv7.f(mediaController.i1).k(dv7.o2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
            return;
        }
        MediaController mediaController2 = nt6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.K0(file, j, bArr);
        dy6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, yx6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        dv7.f(mediaController2.i1).k(dv7.q2, new Object[0]);
        dv7.f(mediaController2.i1).k(dv7.t2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.b0(false);
        MediaController.l0(false);
    }

    public final void M(jr4 jr4Var) {
        ik0 ik0Var = (ik0) this.c;
        sm9 sm9Var = (sm9) this.b;
        int i = jr4Var.b;
        if (i == 0) {
            ik0Var.execute(new qzd(sm9Var, jr4Var.a, (byte) 3));
        } else {
            ik0Var.execute(new pw(sm9Var, i));
        }
    }

    public final Task N(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        tc tcVar = (tc) this.c;
        boolean z = j5f.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(tcVar, new r93(context, intent, (byte) 4)).continueWithTask(tcVar, new vh((Object) context, (Object) intent, z2, (byte) 7)) : d(context, intent, z2);
    }

    public final void O() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void P(v27 v27Var, Handler handler) {
        y27 y27Var = (y27) this.b;
        synchronized (y27Var.d) {
            y27Var.l = v27Var;
            y27Var.a.setCallback((u27) v27Var.e, handler);
            v27Var.d0(y27Var, handler);
        }
    }

    public final void Q(boolean z) {
        o14 o14Var = (o14) ((i37) ((wr3) this.c).b).c;
        if (o14Var.c != z) {
            if (o14Var.b != null) {
                tz3 a = tz3.a();
                n14 n14Var = o14Var.b;
                a.getClass();
                r5f.a(n14Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(n14Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            o14Var.c = z;
            if (z) {
                o14.a(o14Var.a, tz3.a().b());
            }
        }
    }

    public final void R(iz6 iz6Var) {
        y27 y27Var = (y27) this.b;
        y27Var.i = iz6Var;
        MediaSession mediaSession = y27Var.a;
        Bundle bundle = iz6Var.a;
        MediaMetadata mediaMetadata = iz6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) iz6.c.get(str);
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
                ood.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            iz6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void S(tn8 tn8Var) {
        RemoteCallbackList remoteCallbackList;
        y27 y27Var = (y27) this.b;
        y27Var.g = tn8Var;
        synchronized (y27Var.d) {
            int beginBroadcast = y27Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = y27Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((wp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(tn8Var);
                } catch (RemoteException | SecurityException e2) {
                    ood.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = y27Var.a;
        PlaybackState playbackState = tn8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(tn8Var.a, tn8Var.b, tn8Var.d, tn8Var.n);
            builder.setBufferedPosition(tn8Var.c);
            builder.setActions(tn8Var.e);
            builder.setErrorMessage(tn8Var.h);
            for (sn8 sn8Var : tn8Var.r) {
                sn8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(sn8Var.a, sn8Var.b, sn8Var.c);
                builder2.setExtras(sn8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(tn8Var.s);
            builder.setExtras(tn8Var.w);
            playbackState = builder.build();
            tn8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void T(xw8 xw8Var) {
        this.b = xw8Var;
        if (xw8Var.a() != null) {
            xw8Var.a().getClass();
            String str = xw8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void U(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((g37) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    ood.d("MediaSessionCompat", j07.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        y27 y27Var = (y27) this.b;
        MediaSession mediaSession = y27Var.a;
        y27Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            g37 g37Var = (g37) obj2;
            MediaSession.QueueItem queueItem = g37Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(g37Var.a.a(), g37Var.b);
                g37Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void V(ArrayList arrayList) {
        yy7 yy7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((xy7) arrayList.get(i)).a == 1) {
                try {
                    yy7Var = new yy7((xy7) arrayList.get(i));
                } catch (wy7 unused) {
                    yy7Var = null;
                }
                this.c = yy7Var;
            }
        }
    }

    public final void W() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((p55) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[RETURN] */
    @Override // hq9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(float f2) {
        boolean z;
        oq9 oq9Var = ((s92) this.c).L;
        if (oq9Var != null) {
            FrameLayout frameLayout = oq9Var.I;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    oq9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            oq9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // hq9
    public final void b(fu9 fu9Var, String str) {
        s92 s92Var = (s92) this.c;
        d6c d6cVar = s92Var.M;
        if (d6cVar == null) {
            iwb iwbVar = (iwb) this.b;
            d6cVar = new d6c(new n92((Object) this, (Object) iwbVar, (byte) 0), iwbVar);
            s92Var.M = d6cVar;
        }
        d6cVar.e(fu9Var, str);
    }

    @Override // o93
    public final q93 createDataSource() {
        return new zc3((Context) this.b, ((hl4) this.c).createDataSource());
    }

    @Override // me2
    public final void dismiss() {
        switch (this.a) {
            case 12:
                ((wz5) this.b).v();
                break;
            default:
                ((nh3) this.c).dismiss();
                break;
        }
    }

    @Override // hq9
    public final void e(int i) {
        ((s92) this.c).k0(74, i);
    }

    public final mj0 f() {
        if (((xw8) this.b) != null) {
            return new mj0(this);
        }
        c9d.i("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // hq9
    public final void g() {
        s92 s92Var = (s92) this.c;
        jq9 jq9Var = s92Var.K;
        oq9 oq9Var = s92Var.L;
        if (oq9Var != null) {
            xp9 xp9Var = jq9Var.w3;
            int i = (xp9Var != null && xp9Var.w() && jq9Var.L4()) ? 1 : 0;
            if (oq9Var.b0 == 2) {
                oq9Var.c0 = i;
            } else {
                oq9Var.g(i, true);
            }
            if (i != 0) {
                s92Var.t0();
            }
        }
        s92Var.w0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a1, code lost:
    
        if (r11 != r3) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090  */
    @Override // wp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(xp4 xp4Var, gz2 gz2Var) {
        eq4 eq4Var;
        int i;
        Throwable th;
        kq4 kq4Var;
        int i2;
        hq4 hq4Var;
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj = c03.a;
        switch (b) {
            case 28:
                if (gz2Var instanceof eq4) {
                    eq4Var = (eq4) gz2Var;
                    int i3 = eq4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        eq4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = eq4Var.a;
                        i = eq4Var.b;
                        if (i != 0) {
                            f7f.b(obj2);
                            wp4 wp4Var = (wp4) this.b;
                            eq4Var.d = this;
                            eq4Var.e = xp4Var;
                            eq4Var.b = 1;
                            obj2 = dwe.a(wp4Var, xp4Var, eq4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    f7f.b(obj2);
                                    return whcVar;
                                }
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xp4Var = eq4Var.e;
                            this = eq4Var.d;
                            f7f.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return whcVar;
                        }
                        yra yraVar = (yra) this.c;
                        eq4Var.d = null;
                        eq4Var.e = null;
                        eq4Var.b = 2;
                        if (yraVar.a(xp4Var, th, eq4Var) != obj) {
                            return whcVar;
                        }
                        return obj;
                    }
                }
                eq4Var = new eq4(this, gz2Var);
                Object obj22 = eq4Var.a;
                i = eq4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (gz2Var instanceof kq4) {
                    kq4Var = (kq4) gz2Var;
                    int i4 = kq4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        kq4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = kq4Var.a;
                        i2 = kq4Var.b;
                        if (i2 != 0) {
                            f7f.b(obj3);
                            dq4 dq4Var = (dq4) this.b;
                            hq4 hq4Var2 = new hq4((ea3) this.c, xp4Var);
                            try {
                                kq4Var.d = hq4Var2;
                                kq4Var.b = 1;
                                return dq4Var.i(hq4Var2, kq4Var) == obj ? obj : whcVar;
                            } catch (j1 e2) {
                                e = e2;
                                hq4Var = hq4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            hq4Var = kq4Var.d;
                            try {
                                f7f.b(obj3);
                                return whcVar;
                            } catch (j1 e3) {
                                e = e3;
                            }
                        }
                        if (e.a != hq4Var) {
                            return whcVar;
                        }
                        throw e;
                    }
                }
                kq4Var = new kq4(this, gz2Var);
                Object obj32 = kq4Var.a;
                i2 = kq4Var.b;
                if (i2 != 0) {
                }
                if (e.a != hq4Var) {
                }
        }
    }

    @Override // hq9
    public final void j() {
        oq9 oq9Var = ((s92) this.c).L;
        if (oq9Var != null) {
            int i = oq9Var.b0;
            if (i == 2) {
                i = 0;
            }
            oq9Var.c0 = i;
            oq9Var.e(false, false);
            oq9Var.g(2, true);
        }
    }

    @Override // v81
    public final void k(c81 c81Var, l81 l81Var, boolean z) {
        nh3 nh3Var = (nh3) this.c;
        mh3 mh3Var = nh3Var.O1;
        if (l81Var != null) {
            ((m81) this.b).i(l81Var);
            nh3Var.V1.e();
            m81 m81Var = nh3Var.X1;
            w85[] w85VarArr = nh3Var.S1;
            ri2[] ri2VarArr = nh3Var.T1;
            ri2 ri2Var = ri2VarArr[0];
            if (ri2Var != null) {
                w85 w85Var = w85VarArr[0];
                boolean z2 = m81Var.m;
                w85Var.b = z2;
                ri2Var.c(z2, true);
            }
            ri2 ri2Var2 = ri2VarArr[1];
            if (ri2Var2 != null) {
                w85 w85Var2 = w85VarArr[1];
                boolean z3 = m81Var.n;
                w85Var2.b = z3;
                ri2Var2.c(z3, true);
            }
            ri2 ri2Var3 = ri2VarArr[2];
            if (ri2Var3 != null) {
                w85 w85Var3 = w85VarArr[2];
                boolean z4 = m81Var.o;
                w85Var3.b = z4;
                ri2Var3.c(z4, true);
            }
            ri2 ri2Var4 = ri2VarArr[3];
            if (ri2Var4 != null) {
                w85 w85Var4 = w85VarArr[3];
                boolean z5 = m81Var.p;
                w85Var4.b = z5;
                ri2Var4.c(z5, true);
            }
            ri2 ri2Var5 = ri2VarArr[4];
            if (ri2Var5 != null) {
                w85 w85Var5 = w85VarArr[4];
                boolean z6 = m81Var.q;
                w85Var5.b = z6;
                ri2Var5.c(z6, true);
            }
            nh3Var.R1.a(mh3Var.d(), true);
            mh3Var.c(true);
        }
    }

    @Override // me2
    public final void l() {
        ((wz5) this.b).v();
        kw1 kw1Var = (kw1) this.c;
        kw1Var.Ic(true);
        m41.A(kw1Var, kw1Var.getMessagesController().p2(kw1Var.l6, kw1Var.c(), null), kw1Var.Da).j();
    }

    @Override // hq9
    public final void m(yn9 yn9Var, boolean z) {
        ((s92) this.c).d.A0(yn9Var, z);
    }

    @Override // me2
    public final void n() {
        ((wz5) this.b).v();
        kw1 kw1Var = (kw1) this.c;
        if (kw1Var.l6 == 0 || kw1Var.g4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", kw1Var.l6);
        if (kw1Var.c() != 0) {
            bundle.putLong("topic_id", kw1Var.c());
        }
        kw1Var.presentFragment(new k39(bundle, kw1Var.Da));
    }

    @Override // hw3
    public final void o() {
        ((aw3) this.c).b(((jw3) this.b).getText());
    }

    @Override // hq9
    public final void onContentChanged() {
        s92 s92Var = (s92) this.c;
        oq9 oq9Var = s92Var.L;
        if (oq9Var != null) {
            oq9Var.setSendLoading(s92Var.K.p3());
        }
        s92Var.r0(true);
        s92Var.v0();
        i92 i92Var = s92Var.m0;
        bm.r(i92Var);
        bm.g3(i92Var, 1000L);
    }

    @Override // me2
    public final void p() {
        int i;
        ((wz5) this.b).v();
        kw1 kw1Var = (kw1) this.c;
        i = ((e) kw1Var).currentAccount;
        SharedPreferences sharedPreferences = xi7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + cx7.p(kw1Var.l6, kw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + cx7.p(kw1Var.l6, kw1Var.c(), false), z2).apply();
        if (m41.a(kw1Var)) {
            m41.S(z ? 1 : 0, kw1Var.getResourceProvider(), kw1Var).j();
        }
        kw1Var.Ad(false);
    }

    @Override // hq9
    public final void q() {
        s92 s92Var = (s92) this.c;
        if (s92Var.getCurrentItemTop() != s92Var.U) {
            s92Var.d.q1(s92Var, 0);
        }
        s92Var.x0();
        s92Var.s0();
    }

    public final boolean r(int i) {
        return ((tn4) this.b).a.get(i);
    }

    @Override // hq9
    public final void s(vl0 vl0Var) {
        s92 s92Var = (s92) this.c;
        f32 f32Var = s92Var.d;
        e eVar = f32Var.k1;
        if (eVar == null || vl0Var == null || !(vl0Var.b instanceof TL_iv.pageBlockMap) || !bm.K1(eVar)) {
            return;
        }
        f32 f32Var2 = new f32(s92Var.getContext(), f32Var.k1, false, false, false, null);
        f32Var2.d3 = new yje();
        f32Var2.Q0 = true;
        f32Var2.B2.setVisibility(8);
        f32Var2.v4 = new cf((Object) s92Var, (Object) vl0Var, (Object) f32Var2, (byte) 26);
        f32Var2.v0();
        f32Var2.show();
    }

    @Override // me2
    public final void t(int i) {
        ((wz5) this.b).v();
        kw1 kw1Var = (kw1) this.c;
        if (i != 0) {
            kw1Var.getNotificationsController().H(kw1Var.l6, i, kw1Var.c());
            if (m41.a(kw1Var)) {
                m41.z(kw1Var, 5, i, kw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (kw1Var.getMessagesController().p2(kw1Var.l6, kw1Var.c(), null)) {
            kw1Var.Ic(true);
        }
        if (m41.a(kw1Var)) {
            m41.z(kw1Var, 4, i, kw1Var.getResourceProvider()).j();
        }
    }

    @Override // hq9
    public final void u(int i) {
        s92 s92Var = (s92) this.c;
        s92Var.d.q1(s92Var, i);
        s92Var.x0();
        s92Var.s0();
    }

    @Override // hq9
    public final void v(iq9 iq9Var, View view) {
        s92 s92Var = (s92) this.c;
        wz5 wz5Var = new wz5(s92Var, (iwb) this.b, view, false, false, true);
        wz5Var.h0 = true;
        e eVar = s92Var.d.k1;
        s92Var.getContext();
        s92Var.T = wq9.b(wz5Var, eVar, iq9Var, true);
    }

    @Override // d68
    public final Object w(Uri uri, u93 u93Var) {
        sj4 sj4Var = (sj4) ((d68) this.b).w(uri, u93Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? sj4Var : (sj4) sj4Var.a(list);
    }

    public final void x() {
        String str = (String) this.b;
        try {
            new File((File) ((rg4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override // hq9
    public final void z() {
        oq9 oq9Var = ((s92) this.c).L;
        if (oq9Var != null) {
            oq9Var.e(false, true);
            int i = oq9Var.c0;
            oq9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // v81
    public final void clear() {
    }

    @Override // me2
    public final void h() {
    }

    @Override // v81
    public final void y() {
    }

    public /* synthetic */ i37(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ i37(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public i37(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 24:
                this.b = new HashMap();
                this.c = pm2.b;
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new ggd(this);
                break;
        }
    }

    public i37(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.b = editText;
                o14 o14Var = new o14(editText);
                this.c = o14Var;
                editText.addTextChangedListener(o14Var);
                if (xz3.b == null) {
                    synchronized (xz3.a) {
                        if (xz3.b == null) {
                            xz3 xz3Var = new xz3();
                            try {
                                xz3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, xz3.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            xz3.b = xz3Var;
                        }
                    }
                }
                editText.setEditableFactory(xz3.b);
                return;
            default:
                this.b = editText;
                this.c = new wr3(editText);
                return;
        }
    }

    public i37(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 19:
                hl4 hl4Var = new hl4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = hl4Var;
                break;
            default:
                this.b = context;
                this.c = new tc((byte) 1);
                break;
        }
    }

    public i37(tn4 tn4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = tn4Var;
        SparseBooleanArray sparseBooleanArray = tn4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = tn4Var.a(i);
            ok okVar = (ok) sparseArray.get(a);
            okVar.getClass();
            sparseArray2.append(a, okVar);
        }
        this.c = sparseArray2;
    }

    public i37(String str) {
        this.a = (byte) 25;
        this.c = null;
        this.b = str;
    }

    public /* synthetic */ i37(byte b, boolean z) {
        this.a = b;
    }

    public i37(mc3 mc3Var) {
        this.a = (byte) 20;
        this.b = mc3Var;
        this.c = new AtomicBoolean(false);
    }
}
