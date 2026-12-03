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
import android.widget.TextView;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m17 implements d4a, de2, vn9, e93, j81, xv3, g38, ep4 {
    public static w9d e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public m17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        c17 c17Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            nf6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = k47.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                amd.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                amd.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            c17Var = new h17(context, str, bundle);
            this.b = c17Var;
        } else if (i2 >= 29) {
            c17Var = new f17(context, str, bundle);
            this.b = c17Var;
        } else if (i2 >= 28) {
            c17Var = new d17(context, str, bundle);
            this.b = c17Var;
        } else {
            c17Var = new c17(context, str, bundle);
            this.b = c17Var;
        }
        Looper myLooper = Looper.myLooper();
        Q(new w07((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        c17Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new bo4(context, this);
    }

    public static gm2 B(gm2 gm2Var, List list) {
        gm2Var.getClass();
        Map map = gm2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new gm2(hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m17 e(Context context) {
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
            return new m17(fileChannel, fileLock, false, (byte) 18);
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

    public static Task r(Context context, Intent intent, boolean z) {
        w9d w9dVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            w9dVar = e;
            if (w9dVar == null) {
                w9dVar = new w9d(context);
                e = w9dVar;
            }
        }
        if (!z) {
            return w9dVar.b(intent).continueWith(new pc((byte) 1), new xt3((byte) 22));
        }
        if (gea.t().v(context)) {
            zod.c(context, w9dVar, intent);
        } else {
            w9dVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public final void A() {
        String str = (String) this.b;
        try {
            new File((File) ((yf4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList C() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        ks9 ks9Var = (ks9) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) ks9Var.b;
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
            arrayList2.add(new is2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    public final ea4 E(Object... objArr) {
        Constructor b;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        b = ((cc3) this.b).b();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            b = null;
        }
        if (b == null) {
            return null;
        }
        try {
            return (ea4) b.newInstance(objArr);
        } catch (Exception e3) {
            xt3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final KeyListener F(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof sz3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new sz3(keyListener);
    }

    public final void G(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, f79.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            R(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final pz3 H(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        nz3 nz3Var = (nz3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            m17 m17Var = (m17) nz3Var.b;
            if (!(inputConnection instanceof pz3)) {
                inputConnection = new pz3((EditText) m17Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (pz3) inputConnection2;
    }

    @Override // vn9
    public final void I() {
        co9 co9Var = ((j92) this.c).L;
        if (co9Var != null) {
            co9Var.e(false, true);
            int i = co9Var.c0;
            co9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // vn9
    public final by5 J(View view) {
        j92 j92Var = (j92) this.c;
        by5 by5Var = new by5(j92Var, (rtb) this.b, view, false, false, true);
        j92Var.T = by5Var;
        return by5Var;
    }

    public final void K(gm2 gm2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                qkc.c();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!B(gm2Var, list).equals(B((gm2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = gm2Var;
    }

    @Override // vn9
    public final void L() {
        j92 j92Var = (j92) this.c;
        j92Var.u0();
        j92Var.v0();
    }

    public final void M(long j, byte[] bArr) {
        r30 r30Var = (r30) this.c;
        if (r30Var.g) {
            r30Var.g = false;
            r30Var.b.h();
            return;
        }
        e40 e40Var = r30Var.b;
        e40Var.getClass();
        e40.q();
        c40 c40Var = e40Var.z;
        File file = (e40Var.G != 5 || c40Var == null) ? null : c40Var.b;
        qr6 qr6Var = (qr6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = qr6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            ue4.e("AudioRecorderV2 failed", illegalStateException);
            ds7.f(mediaController.i1).k(ds7.m2, Integer.valueOf(mediaController.h1));
            mediaController.t(false);
            return;
        }
        MediaController mediaController2 = qr6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.J0(file, j, bArr);
        gw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, bw6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        ds7.f(mediaController2.i1).k(ds7.o2, new Object[0]);
        ds7.f(mediaController2.i1).k(ds7.r2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.a0(false);
        MediaController.k0(false);
    }

    public final void N(rq4 rq4Var) {
        xj0 xj0Var = (xj0) this.c;
        xt8 xt8Var = (xt8) this.b;
        int i = rq4Var.b;
        if (i == 0) {
            xj0Var.execute(new cxd(xt8Var, rq4Var.a, (byte) 3));
        } else {
            xj0Var.execute(new ew(xt8Var, i));
        }
    }

    public final Task O(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        pc pcVar = (pc) this.c;
        boolean z = n2f.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(pcVar, new h93(context, intent, (byte) 4)).continueWithTask(pcVar, new ih((Object) context, (Object) intent, z2, (byte) 7)) : r(context, intent, z2);
    }

    public final void P() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void Q(z07 z07Var, Handler handler) {
        c17 c17Var = (c17) this.b;
        synchronized (c17Var.d) {
            c17Var.l = z07Var;
            c17Var.a.setCallback((y07) z07Var.e, handler);
            z07Var.d0(c17Var, handler);
        }
    }

    public final void R(boolean z) {
        e14 e14Var = (e14) ((m17) ((nz3) this.c).b).c;
        if (e14Var.c != z) {
            if (e14Var.b != null) {
                jz3 a = jz3.a();
                d14 d14Var = e14Var.b;
                a.getClass();
                z2f.a(d14Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(d14Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            e14Var.c = z;
            if (z) {
                e14.a(e14Var.a, jz3.a().b());
            }
        }
    }

    public final void S(lx6 lx6Var) {
        c17 c17Var = (c17) this.b;
        c17Var.i = lx6Var;
        MediaSession mediaSession = c17Var.a;
        Bundle bundle = lx6Var.a;
        MediaMetadata mediaMetadata = lx6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) lx6.c.get(str);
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
                amd.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            lx6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void T(xk8 xk8Var) {
        RemoteCallbackList remoteCallbackList;
        c17 c17Var = (c17) this.b;
        c17Var.g = xk8Var;
        synchronized (c17Var.d) {
            int beginBroadcast = c17Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = c17Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((do5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(xk8Var);
                } catch (RemoteException | SecurityException e2) {
                    amd.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = c17Var.a;
        PlaybackState playbackState = xk8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(xk8Var.a, xk8Var.b, xk8Var.d, xk8Var.n);
            builder.setBufferedPosition(xk8Var.c);
            builder.setActions(xk8Var.e);
            builder.setErrorMessage(xk8Var.h);
            for (wk8 wk8Var : xk8Var.r) {
                wk8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(wk8Var.a, wk8Var.b, wk8Var.c);
                builder2.setExtras(wk8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(xk8Var.s);
            builder.setExtras(xk8Var.w);
            playbackState = builder.build();
            xk8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    @Override // vn9
    public final void U(un9 un9Var, View view) {
        j92 j92Var = (j92) this.c;
        by5 by5Var = new by5(j92Var, (rtb) this.b, view, false, false, true);
        by5Var.b0 = true;
        j92Var.T = ko9.c(by5Var, j92Var.d.k1, j92Var.getContext(), (rtb) this.b, un9Var, true);
    }

    public final void V(fu8 fu8Var) {
        this.b = fu8Var;
        if (fu8Var.a() != null) {
            fu8Var.a().getClass();
            String str = fu8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void W(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((k17) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    amd.d("MediaSessionCompat", my6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        c17 c17Var = (c17) this.b;
        MediaSession mediaSession = c17Var.a;
        c17Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            k17 k17Var = (k17) obj2;
            MediaSession.QueueItem queueItem = k17Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(k17Var.a.a(), k17Var.b);
                k17Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void X(ArrayList arrayList) {
        cw7 cw7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((bw7) arrayList.get(i)).a == 1) {
                try {
                    cw7Var = new cw7((bw7) arrayList.get(i));
                } catch (aw7 unused) {
                    cw7Var = null;
                }
                this.c = cw7Var;
            }
        }
    }

    public final void Y() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((v35) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
    @Override // vn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(float f2) {
        boolean z;
        co9 co9Var = ((j92) this.c).L;
        if (co9Var != null) {
            FrameLayout frameLayout = co9Var.I;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    co9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            co9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // vn9
    public final void b(tr9 tr9Var, String str) {
        j92 j92Var = (j92) this.c;
        n3c n3cVar = j92Var.M;
        if (n3cVar == null) {
            rtb rtbVar = (rtb) this.b;
            n3cVar = new n3c(new e92((Object) this, (Object) rtbVar, (byte) 0), rtbVar);
            j92Var.M = n3cVar;
        }
        n3cVar.e(tr9Var, str);
    }

    @Override // vn9
    public final void c(int i) {
        ((j92) this.c).k0(74, i);
    }

    @Override // e93
    public final g93 createDataSource() {
        return new pc3((Context) this.b, ((pk4) this.c).createDataSource());
    }

    @Override // vn9
    public final void d() {
        j92 j92Var = (j92) this.c;
        xn9 xn9Var = j92Var.K;
        co9 co9Var = j92Var.L;
        if (co9Var != null) {
            ln9 ln9Var = xn9Var.v3;
            int i = (ln9Var != null && ln9Var.w() && xn9Var.L4()) ? 1 : 0;
            if (co9Var.b0 == 2) {
                co9Var.c0 = i;
            } else {
                co9Var.g(i, true);
            }
            if (i != 0) {
                j92Var.t0();
            }
        }
        j92Var.w0();
    }

    @Override // de2
    public final void dismiss() {
        switch (this.a) {
            case 13:
                ((by5) this.b).v();
                break;
            default:
                ((bh3) this.c).dismiss();
                break;
        }
    }

    @Override // vn9
    public final void f() {
        co9 co9Var = ((j92) this.c).L;
        if (co9Var != null) {
            int i = co9Var.b0;
            if (i == 2) {
                i = 0;
            }
            co9Var.c0 = i;
            co9Var.e(false, false);
            co9Var.g(2, true);
        }
    }

    @Override // vn9
    public final void g(ml9 ml9Var, boolean z) {
        ((j92) this.c).d.A0(ml9Var, z);
    }

    @Override // d4a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // j81
    public final void h(r71 r71Var, a81 a81Var, boolean z) {
        bh3 bh3Var = (bh3) this.c;
        ah3 ah3Var = bh3Var.O1;
        if (a81Var != null) {
            ((b81) this.b).i(a81Var);
            bh3Var.V1.e();
            b81 b81Var = bh3Var.X1;
            b75[] b75VarArr = bh3Var.S1;
            ii2[] ii2VarArr = bh3Var.T1;
            ii2 ii2Var = ii2VarArr[0];
            if (ii2Var != null) {
                b75 b75Var = b75VarArr[0];
                boolean z2 = b81Var.m;
                b75Var.b = z2;
                ii2Var.c(z2, true);
            }
            ii2 ii2Var2 = ii2VarArr[1];
            if (ii2Var2 != null) {
                b75 b75Var2 = b75VarArr[1];
                boolean z3 = b81Var.n;
                b75Var2.b = z3;
                ii2Var2.c(z3, true);
            }
            ii2 ii2Var3 = ii2VarArr[2];
            if (ii2Var3 != null) {
                b75 b75Var3 = b75VarArr[2];
                boolean z4 = b81Var.o;
                b75Var3.b = z4;
                ii2Var3.c(z4, true);
            }
            ii2 ii2Var4 = ii2VarArr[3];
            if (ii2Var4 != null) {
                b75 b75Var4 = b75VarArr[3];
                boolean z5 = b81Var.p;
                b75Var4.b = z5;
                ii2Var4.c(z5, true);
            }
            ii2 ii2Var5 = ii2VarArr[4];
            if (ii2Var5 != null) {
                b75 b75Var5 = b75VarArr[4];
                boolean z6 = b81Var.q;
                b75Var5.b = z6;
                ii2Var5.c(z6, true);
            }
            bh3Var.R1.a(ah3Var.d(), true);
            ah3Var.c(true);
        }
    }

    @Override // d4a
    public final int i0() {
        return 0;
    }

    @Override // de2
    public final void j() {
        ((by5) this.b).v();
        bw1 bw1Var = (bw1) this.c;
        bw1Var.Hc(true);
        b41.A(bw1Var, bw1Var.getMessagesController().p2(bw1Var.l6, bw1Var.c(), null), bw1Var.Da).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r6.a(r7, r8, r0) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r8 != r5) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // ep4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fp4 fp4Var, wy2 wy2Var) {
        lp4 lp4Var;
        int i;
        Throwable th;
        if (wy2Var instanceof lp4) {
            lp4Var = (lp4) wy2Var;
            int i2 = lp4Var.b;
            if ((i2 & TLObject.FLAG_31) != 0) {
                lp4Var.b = i2 - TLObject.FLAG_31;
                Object obj = lp4Var.a;
                i = lp4Var.b;
                Object obj2 = sz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    ep4 ep4Var = (ep4) this.b;
                    lp4Var.d = this;
                    lp4Var.e = fp4Var;
                    lp4Var.b = 1;
                    obj = pte.a(ep4Var, fp4Var, lp4Var);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            j4f.b(obj);
                            return ffc.a;
                        }
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fp4Var = lp4Var.e;
                    this = lp4Var.d;
                    j4f.b(obj);
                }
                th = (Throwable) obj;
                if (th != null) {
                    hpa hpaVar = (hpa) this.c;
                    lp4Var.d = null;
                    lp4Var.e = null;
                    lp4Var.b = 2;
                }
                return ffc.a;
            }
        }
        lp4Var = new lp4(this, wy2Var);
        Object obj3 = lp4Var.a;
        i = lp4Var.b;
        Object obj22 = sz2.a;
        if (i != 0) {
        }
        th = (Throwable) obj3;
        if (th != null) {
        }
        return ffc.a;
    }

    @Override // vn9
    public final void l() {
        j92 j92Var = (j92) this.c;
        if (j92Var.getCurrentItemTop() != j92Var.U) {
            j92Var.d.q1(j92Var, 0);
        }
        j92Var.x0();
        j92Var.s0();
    }

    @Override // vn9
    public final void m(jl0 jl0Var) {
        j92 j92Var = (j92) this.c;
        w22 w22Var = j92Var.d;
        e eVar = w22Var.k1;
        if (eVar == null || jl0Var == null || !(jl0Var.b instanceof TL_iv.pageBlockMap) || !ol.I1(eVar)) {
            return;
        }
        w22 w22Var2 = new w22(j92Var.getContext(), w22Var.k1, false, false, false, null);
        w22Var2.d3 = new khe();
        w22Var2.Q0 = true;
        w22Var2.B2.setVisibility(8);
        w22Var2.v4 = new pe((Object) j92Var, (Object) jl0Var, (Object) w22Var2, (byte) 26);
        w22Var2.v0();
        w22Var2.show();
    }

    @Override // d4a
    public final void n(boolean z, float f2) {
        vl0.i1 = f2;
        ((TextView) this.b).setText("Saturation " + (f2 * 5.0f));
        osa osaVar = ((vl0) this.c).h1;
        osaVar.N();
        osaVar.L();
    }

    @Override // xv3
    public final void o() {
        ((qv3) this.c).b(((zv3) this.b).getText());
    }

    @Override // vn9
    public final void onContentChanged() {
        j92 j92Var = (j92) this.c;
        co9 co9Var = j92Var.L;
        if (co9Var != null) {
            co9Var.setSendLoading(j92Var.K.p3());
        }
        j92Var.r0(true);
        j92Var.v0();
        z82 z82Var = j92Var.m0;
        ol.r(z82Var);
        ol.e3(z82Var, 1000L);
    }

    @Override // de2
    public final void p() {
        ((by5) this.b).v();
        bw1 bw1Var = (bw1) this.c;
        if (bw1Var.l6 == 0 || bw1Var.g4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", bw1Var.l6);
        if (bw1Var.c() != 0) {
            bundle.putLong("topic_id", bw1Var.c());
        }
        bw1Var.presentFragment(new i09(bundle, bw1Var.Da));
    }

    @Override // de2
    public final void q() {
        int i;
        ((by5) this.b).v();
        bw1 bw1Var = (bw1) this.c;
        i = ((e) bw1Var).currentAccount;
        SharedPreferences sharedPreferences = yg7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + eu7.p(bw1Var.l6, bw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + eu7.p(bw1Var.l6, bw1Var.c(), false), z2).apply();
        if (b41.a(bw1Var)) {
            b41.S(z ? 1 : 0, bw1Var.getResourceProvider(), bw1Var).j();
        }
        bw1Var.yd(false);
    }

    @Override // de2
    public final void s(int i) {
        ((by5) this.b).v();
        bw1 bw1Var = (bw1) this.c;
        if (i != 0) {
            bw1Var.getNotificationsController().H(bw1Var.l6, i, bw1Var.c());
            if (b41.a(bw1Var)) {
                b41.z(bw1Var, 5, i, bw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (bw1Var.getMessagesController().p2(bw1Var.l6, bw1Var.c(), null)) {
            bw1Var.Hc(true);
        }
        if (b41.a(bw1Var)) {
            b41.z(bw1Var, 4, i, bw1Var.getResourceProvider()).j();
        }
    }

    public final bj0 t() {
        if (((fu8) this.b) != null) {
            return new bj0(this);
        }
        g7d.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // vn9
    public final void u(int i) {
        j92 j92Var = (j92) this.c;
        j92Var.d.q1(j92Var, i);
        j92Var.x0();
        j92Var.s0();
    }

    @Override // vn9
    public final void v(wn9 wn9Var, View view) {
        j92 j92Var = (j92) this.c;
        by5 by5Var = new by5(j92Var, (rtb) this.b, view, false, false, true);
        by5Var.b0 = true;
        e eVar = j92Var.d.k1;
        j92Var.getContext();
        j92Var.T = ko9.b(by5Var, eVar, wn9Var, true);
    }

    @Override // g38
    public final Object y(Uri uri, k93 k93Var) {
        aj4 aj4Var = (aj4) ((g38) this.b).y(uri, k93Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? aj4Var : (aj4) aj4Var.a(list);
    }

    public final boolean z(int i) {
        return ((cn4) this.b).a.get(i);
    }

    @Override // j81
    public final void clear() {
    }

    @Override // de2
    public final void i() {
    }

    @Override // j81
    public final void w() {
    }

    @Override // d4a
    public final void x() {
    }

    public /* synthetic */ m17(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ m17(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public m17(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 25:
                this.b = new HashMap();
                this.c = gm2.b;
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new sdd(this);
                break;
        }
    }

    public m17(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.b = editText;
                e14 e14Var = new e14(editText);
                this.c = e14Var;
                editText.addTextChangedListener(e14Var);
                if (oz3.b == null) {
                    synchronized (oz3.a) {
                        if (oz3.b == null) {
                            oz3 oz3Var = new oz3();
                            try {
                                oz3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, oz3.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            oz3.b = oz3Var;
                        }
                    }
                }
                editText.setEditableFactory(oz3.b);
                return;
            default:
                this.b = editText;
                this.c = new nz3(editText);
                return;
        }
    }

    public m17(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                pk4 pk4Var = new pk4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = pk4Var;
                break;
            default:
                this.b = context;
                this.c = new pc((byte) 1);
                break;
        }
    }

    public m17(cn4 cn4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = cn4Var;
        SparseBooleanArray sparseBooleanArray = cn4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = cn4Var.a(i);
            bk bkVar = (bk) sparseArray.get(a);
            bkVar.getClass();
            sparseArray2.append(a, bkVar);
        }
        this.c = sparseArray2;
    }

    public m17(String str) {
        this.a = (byte) 26;
        this.c = null;
        this.b = str;
    }

    public /* synthetic */ m17(byte b, boolean z) {
        this.a = b;
    }

    public m17(cc3 cc3Var) {
        this.a = (byte) 21;
        this.b = cc3Var;
        this.c = new AtomicBoolean(false);
    }
}
