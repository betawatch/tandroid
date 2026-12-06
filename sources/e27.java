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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class e27 implements ie2, mp9, j93, p81, dw3, v48, qp4 {
    public static rbd e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public e27(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        u17 u17Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            eg6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = c57.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                vnd.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                vnd.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            u17Var = new z17(context, str, bundle);
            this.b = u17Var;
        } else if (i2 >= 29) {
            u17Var = new x17(context, str, bundle);
            this.b = u17Var;
        } else if (i2 >= 28) {
            u17Var = new v17(context, str, bundle);
            this.b = u17Var;
        } else {
            u17Var = new u17(context, str, bundle);
            this.b = u17Var;
        }
        Looper myLooper = Looper.myLooper();
        P(new o17((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        u17Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new kt4(context, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e27 d(Context context) {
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
            return new e27(fileChannel, fileLock, false, (byte) 17);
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

    public static Task p(Context context, Intent intent, boolean z) {
        rbd rbdVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            rbdVar = e;
            if (rbdVar == null) {
                rbdVar = new rbd(context);
                e = rbdVar;
            }
        }
        if (!z) {
            return rbdVar.b(intent).continueWith(new sc((byte) 1), new du3((byte) 22));
        }
        if (zfa.v().x(context)) {
            tqd.c(context, rbdVar, intent);
        } else {
            rbdVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public static km2 y(km2 km2Var, List list) {
        km2Var.getClass();
        Map map = km2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new km2(hashMap);
    }

    public final ia4 A(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((hc3) this.b).a();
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
            return (ia4) a.newInstance(objArr);
        } catch (Exception e3) {
            du3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final KeyListener B(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof xz3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new xz3(keyListener);
    }

    @Override // mp9
    public final void C(np9 np9Var, View view) {
        o92 o92Var = (o92) this.c;
        sy5 sy5Var = new sy5(o92Var, (nvb) this.b, view, false, false, true);
        sy5Var.h0 = true;
        e eVar = o92Var.d.k1;
        o92Var.getContext();
        o92Var.T = bq9.b(sy5Var, eVar, np9Var, true);
    }

    public final void E(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, y89.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            Q(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final uz3 F(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        ad3 ad3Var = (ad3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            e27 e27Var = (e27) ad3Var.b;
            if (!(inputConnection instanceof uz3)) {
                inputConnection = new uz3((EditText) e27Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (uz3) inputConnection2;
    }

    @Override // mp9
    public final void G() {
        tp9 tp9Var = ((o92) this.c).L;
        if (tp9Var != null) {
            tp9Var.e(false, true);
            int i = tp9Var.c0;
            tp9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // mp9
    public final sy5 H(View view) {
        o92 o92Var = (o92) this.c;
        sy5 sy5Var = new sy5(o92Var, (nvb) this.b, view, false, false, true);
        o92Var.T = sy5Var;
        return sy5Var;
    }

    public final void I(km2 km2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                lec.d();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!y(km2Var, list).equals(y((km2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = km2Var;
    }

    public final void J(long j, byte[] bArr) {
        x30 x30Var = (x30) this.c;
        if (x30Var.g) {
            x30Var.g = false;
            x30Var.b.h();
            return;
        }
        k40 k40Var = x30Var.b;
        k40Var.getClass();
        k40.q();
        i40 i40Var = k40Var.z;
        File file = (k40Var.G != 5 || i40Var == null) ? null : i40Var.b;
        is6 is6Var = (is6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = is6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            if4.e("AudioRecorderV2 failed", illegalStateException);
            yt7.f(mediaController.i1).k(yt7.o2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
            return;
        }
        MediaController mediaController2 = is6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.K0(file, j, bArr);
        yw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, tw6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        yt7.f(mediaController2.i1).k(yt7.q2, new Object[0]);
        yt7.f(mediaController2.i1).k(yt7.t2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.b0(false);
        MediaController.l0(false);
    }

    @Override // mp9
    public final void K() {
        o92 o92Var = (o92) this.c;
        o92Var.u0();
        o92Var.v0();
    }

    @Override // mp9
    public final void L(lp9 lp9Var, View view) {
        o92 o92Var = (o92) this.c;
        sy5 sy5Var = new sy5(o92Var, (nvb) this.b, view, false, false, true);
        sy5Var.h0 = true;
        o92Var.T = bq9.c(sy5Var, o92Var.d.k1, o92Var.getContext(), (nvb) this.b, lp9Var, true);
    }

    public final void M(dr4 dr4Var) {
        dk0 dk0Var = (dk0) this.c;
        cp8 cp8Var = (cp8) this.b;
        int i = dr4Var.b;
        if (i == 0) {
            dk0Var.execute(new xyd(cp8Var, dr4Var.a, (byte) 3));
        } else {
            dk0Var.execute(new kw(cp8Var, i));
        }
    }

    public final Task N(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        sc scVar = (sc) this.c;
        boolean z = m4f.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(scVar, new m93(context, intent, (byte) 4)).continueWithTask(scVar, new ph((Object) context, (Object) intent, z2, (byte) 7)) : p(context, intent, z2);
    }

    public final void O() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void P(r17 r17Var, Handler handler) {
        u17 u17Var = (u17) this.b;
        synchronized (u17Var.d) {
            u17Var.l = r17Var;
            u17Var.a.setCallback((q17) r17Var.e, handler);
            r17Var.d0(u17Var, handler);
        }
    }

    public final void Q(boolean z) {
        j14 j14Var = (j14) ((e27) ((ad3) this.c).b).c;
        if (j14Var.c != z) {
            if (j14Var.b != null) {
                pz3 a = pz3.a();
                i14 i14Var = j14Var.b;
                a.getClass();
                w4f.a(i14Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(i14Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            j14Var.c = z;
            if (z) {
                j14.a(j14Var.a, pz3.a().b());
            }
        }
    }

    public final void R(dy6 dy6Var) {
        u17 u17Var = (u17) this.b;
        u17Var.i = dy6Var;
        MediaSession mediaSession = u17Var.a;
        Bundle bundle = dy6Var.a;
        MediaMetadata mediaMetadata = dy6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) dy6.c.get(str);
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
                vnd.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            dy6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void S(mm8 mm8Var) {
        RemoteCallbackList remoteCallbackList;
        u17 u17Var = (u17) this.b;
        u17Var.g = mm8Var;
        synchronized (u17Var.d) {
            int beginBroadcast = u17Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = u17Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((so5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(mm8Var);
                } catch (RemoteException | SecurityException e2) {
                    vnd.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = u17Var.a;
        PlaybackState playbackState = mm8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(mm8Var.a, mm8Var.b, mm8Var.d, mm8Var.n);
            builder.setBufferedPosition(mm8Var.c);
            builder.setActions(mm8Var.e);
            builder.setErrorMessage(mm8Var.h);
            for (lm8 lm8Var : mm8Var.r) {
                lm8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(lm8Var.a, lm8Var.b, lm8Var.c);
                builder2.setExtras(lm8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(mm8Var.s);
            builder.setExtras(mm8Var.w);
            playbackState = builder.build();
            mm8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void T(sv8 sv8Var) {
        this.b = sv8Var;
        if (sv8Var.a() != null) {
            sv8Var.a().getClass();
            String str = sv8Var.a().d;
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
                long j = ((c27) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    vnd.d("MediaSessionCompat", ez6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        u17 u17Var = (u17) this.b;
        MediaSession mediaSession = u17Var.a;
        u17Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            c27 c27Var = (c27) obj2;
            MediaSession.QueueItem queueItem = c27Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(c27Var.a.a(), c27Var.b);
                c27Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void V(ArrayList arrayList) {
        tx7 tx7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((sx7) arrayList.get(i)).a == 1) {
                try {
                    tx7Var = new tx7((sx7) arrayList.get(i));
                } catch (rx7 unused) {
                    tx7Var = null;
                }
                this.c = tx7Var;
            }
        }
    }

    public final void W() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((l45) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
    @Override // mp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(float f2) {
        boolean z;
        tp9 tp9Var = ((o92) this.c).L;
        if (tp9Var != null) {
            FrameLayout frameLayout = tp9Var.I;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    tp9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            tp9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // mp9
    public final void b(kt9 kt9Var, String str) {
        o92 o92Var = (o92) this.c;
        j5c j5cVar = o92Var.M;
        if (j5cVar == null) {
            nvb nvbVar = (nvb) this.b;
            j5cVar = new j5c(new j92((Object) this, (Object) nvbVar, (byte) 0), nvbVar);
            o92Var.M = j5cVar;
        }
        j5cVar.e(kt9Var, str);
    }

    @Override // mp9
    public final void c(int i) {
        ((o92) this.c).k0(74, i);
    }

    @Override // j93
    public final l93 createDataSource() {
        return new uc3((Context) this.b, ((dl4) this.c).createDataSource());
    }

    @Override // ie2
    public final void dismiss() {
        switch (this.a) {
            case 12:
                ((sy5) this.b).v();
                break;
            default:
                ((hh3) this.c).dismiss();
                break;
        }
    }

    @Override // mp9
    public final void e() {
        o92 o92Var = (o92) this.c;
        op9 op9Var = o92Var.K;
        tp9 tp9Var = o92Var.L;
        if (tp9Var != null) {
            cp9 cp9Var = op9Var.w3;
            int i = (cp9Var != null && cp9Var.w() && op9Var.L4()) ? 1 : 0;
            if (tp9Var.b0 == 2) {
                tp9Var.c0 = i;
            } else {
                tp9Var.g(i, true);
            }
            if (i != 0) {
                o92Var.t0();
            }
        }
        o92Var.w0();
    }

    @Override // mp9
    public final void f() {
        tp9 tp9Var = ((o92) this.c).L;
        if (tp9Var != null) {
            int i = tp9Var.b0;
            if (i == 2) {
                i = 0;
            }
            tp9Var.c0 = i;
            tp9Var.e(false, false);
            tp9Var.g(2, true);
        }
    }

    @Override // p81
    public final void g(x71 x71Var, g81 g81Var, boolean z) {
        hh3 hh3Var = (hh3) this.c;
        gh3 gh3Var = hh3Var.O1;
        if (g81Var != null) {
            ((h81) this.b).i(g81Var);
            hh3Var.V1.e();
            h81 h81Var = hh3Var.X1;
            r75[] r75VarArr = hh3Var.S1;
            ni2[] ni2VarArr = hh3Var.T1;
            ni2 ni2Var = ni2VarArr[0];
            if (ni2Var != null) {
                r75 r75Var = r75VarArr[0];
                boolean z2 = h81Var.m;
                r75Var.b = z2;
                ni2Var.c(z2, true);
            }
            ni2 ni2Var2 = ni2VarArr[1];
            if (ni2Var2 != null) {
                r75 r75Var2 = r75VarArr[1];
                boolean z3 = h81Var.n;
                r75Var2.b = z3;
                ni2Var2.c(z3, true);
            }
            ni2 ni2Var3 = ni2VarArr[2];
            if (ni2Var3 != null) {
                r75 r75Var3 = r75VarArr[2];
                boolean z4 = h81Var.o;
                r75Var3.b = z4;
                ni2Var3.c(z4, true);
            }
            ni2 ni2Var4 = ni2VarArr[3];
            if (ni2Var4 != null) {
                r75 r75Var4 = r75VarArr[3];
                boolean z5 = h81Var.p;
                r75Var4.b = z5;
                ni2Var4.c(z5, true);
            }
            ni2 ni2Var5 = ni2VarArr[4];
            if (ni2Var5 != null) {
                r75 r75Var5 = r75VarArr[4];
                boolean z6 = h81Var.q;
                r75Var5.b = z6;
                ni2Var5.c(z6, true);
            }
            hh3Var.R1.a(gh3Var.d(), true);
            gh3Var.c(true);
        }
    }

    @Override // ie2
    public final void i() {
        ((sy5) this.b).v();
        gw1 gw1Var = (gw1) this.c;
        gw1Var.Ic(true);
        h41.A(gw1Var, gw1Var.getMessagesController().p2(gw1Var.l6, gw1Var.c(), null), gw1Var.Da).j();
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
    @Override // qp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(rp4 rp4Var, bz2 bz2Var) {
        yp4 yp4Var;
        int i;
        Throwable th;
        eq4 eq4Var;
        int i2;
        bq4 bq4Var;
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj = xz2.a;
        switch (b) {
            case 28:
                if (bz2Var instanceof yp4) {
                    yp4Var = (yp4) bz2Var;
                    int i3 = yp4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        yp4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = yp4Var.a;
                        i = yp4Var.b;
                        if (i != 0) {
                            i6f.b(obj2);
                            qp4 qp4Var = (qp4) this.b;
                            yp4Var.d = this;
                            yp4Var.e = rp4Var;
                            yp4Var.b = 1;
                            obj2 = kve.a(qp4Var, rp4Var, yp4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    i6f.b(obj2);
                                    return chcVar;
                                }
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            rp4Var = yp4Var.e;
                            this = yp4Var.d;
                            i6f.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return chcVar;
                        }
                        cra craVar = (cra) this.c;
                        yp4Var.d = null;
                        yp4Var.e = null;
                        yp4Var.b = 2;
                        if (craVar.a(rp4Var, th, yp4Var) != obj) {
                            return chcVar;
                        }
                        return obj;
                    }
                }
                yp4Var = new yp4(this, bz2Var);
                Object obj22 = yp4Var.a;
                i = yp4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (bz2Var instanceof eq4) {
                    eq4Var = (eq4) bz2Var;
                    int i4 = eq4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        eq4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = eq4Var.a;
                        i2 = eq4Var.b;
                        if (i2 != 0) {
                            i6f.b(obj3);
                            xp4 xp4Var = (xp4) this.b;
                            bq4 bq4Var2 = new bq4((z93) this.c, rp4Var);
                            try {
                                eq4Var.d = bq4Var2;
                                eq4Var.b = 1;
                                return xp4Var.j(bq4Var2, eq4Var) == obj ? obj : chcVar;
                            } catch (j1 e2) {
                                e = e2;
                                bq4Var = bq4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            bq4Var = eq4Var.d;
                            try {
                                i6f.b(obj3);
                                return chcVar;
                            } catch (j1 e3) {
                                e = e3;
                            }
                        }
                        if (e.a != bq4Var) {
                            return chcVar;
                        }
                        throw e;
                    }
                }
                eq4Var = new eq4(this, bz2Var);
                Object obj32 = eq4Var.a;
                i2 = eq4Var.b;
                if (i2 != 0) {
                }
                if (e.a != bq4Var) {
                }
        }
    }

    @Override // mp9
    public final void k(en9 en9Var, boolean z) {
        ((o92) this.c).d.A0(en9Var, z);
    }

    @Override // mp9
    public final void l() {
        o92 o92Var = (o92) this.c;
        if (o92Var.getCurrentItemTop() != o92Var.U) {
            o92Var.d.q1(o92Var, 0);
        }
        o92Var.x0();
        o92Var.s0();
    }

    @Override // ie2
    public final void m() {
        ((sy5) this.b).v();
        gw1 gw1Var = (gw1) this.c;
        if (gw1Var.l6 == 0 || gw1Var.g4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", gw1Var.l6);
        if (gw1Var.c() != 0) {
            bundle.putLong("topic_id", gw1Var.c());
        }
        gw1Var.presentFragment(new a29(bundle, gw1Var.Da));
    }

    @Override // dw3
    public final void n() {
        ((wv3) this.c).b(((fw3) this.b).getText());
    }

    @Override // ie2
    public final void o() {
        int i;
        ((sy5) this.b).v();
        gw1 gw1Var = (gw1) this.c;
        i = ((e) gw1Var).currentAccount;
        SharedPreferences sharedPreferences = qh7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + xv7.p(gw1Var.l6, gw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + xv7.p(gw1Var.l6, gw1Var.c(), false), z2).apply();
        if (h41.a(gw1Var)) {
            h41.S(z ? 1 : 0, gw1Var.getResourceProvider(), gw1Var).j();
        }
        gw1Var.Ad(false);
    }

    @Override // mp9
    public final void onContentChanged() {
        o92 o92Var = (o92) this.c;
        tp9 tp9Var = o92Var.L;
        if (tp9Var != null) {
            tp9Var.setSendLoading(o92Var.K.p3());
        }
        o92Var.r0(true);
        o92Var.v0();
        e92 e92Var = o92Var.m0;
        ul.r(e92Var);
        ul.f3(e92Var, 1000L);
    }

    public final hj0 q() {
        if (((sv8) this.b) != null) {
            return new hj0(this);
        }
        i8d.i("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // ie2
    public final void r(int i) {
        ((sy5) this.b).v();
        gw1 gw1Var = (gw1) this.c;
        if (i != 0) {
            gw1Var.getNotificationsController().H(gw1Var.l6, i, gw1Var.c());
            if (h41.a(gw1Var)) {
                h41.z(gw1Var, 5, i, gw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (gw1Var.getMessagesController().p2(gw1Var.l6, gw1Var.c(), null)) {
            gw1Var.Ic(true);
        }
        if (h41.a(gw1Var)) {
            h41.z(gw1Var, 4, i, gw1Var.getResourceProvider()).j();
        }
    }

    public final boolean t(int i) {
        return ((on4) this.b).a.get(i);
    }

    @Override // mp9
    public final void u(ql0 ql0Var) {
        o92 o92Var = (o92) this.c;
        b32 b32Var = o92Var.d;
        e eVar = b32Var.k1;
        if (eVar == null || ql0Var == null || !(ql0Var.b instanceof TL_iv.pageBlockMap) || !ul.J1(eVar)) {
            return;
        }
        b32 b32Var2 = new b32(o92Var.getContext(), b32Var.k1, false, false, false, null);
        b32Var2.d3 = new fje();
        b32Var2.Q0 = true;
        b32Var2.B2.setVisibility(8);
        b32Var2.v4 = new we((Object) o92Var, (Object) ql0Var, (Object) b32Var2, (byte) 26);
        b32Var2.v0();
        b32Var2.show();
    }

    @Override // mp9
    public final void v(int i) {
        o92 o92Var = (o92) this.c;
        o92Var.d.q1(o92Var, i);
        o92Var.x0();
        o92Var.s0();
    }

    public final void w() {
        String str = (String) this.b;
        try {
            new File((File) ((ng4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override // v48
    public final Object x(Uri uri, p93 p93Var) {
        oj4 oj4Var = (oj4) ((v48) this.b).x(uri, p93Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? oj4Var : (oj4) oj4Var.a(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList z() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        mhd mhdVar = (mhd) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) mhdVar.a;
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
            arrayList2.add(new ns2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // p81
    public final void clear() {
    }

    @Override // ie2
    public final void h() {
    }

    @Override // p81
    public final void s() {
    }

    public /* synthetic */ e27(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ e27(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public e27(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 24:
                this.b = new HashMap();
                this.c = km2.b;
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new nfd(this);
                break;
        }
    }

    public e27(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.b = editText;
                j14 j14Var = new j14(editText);
                this.c = j14Var;
                editText.addTextChangedListener(j14Var);
                if (tz3.b == null) {
                    synchronized (tz3.a) {
                        if (tz3.b == null) {
                            tz3 tz3Var = new tz3();
                            try {
                                tz3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, tz3.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            tz3.b = tz3Var;
                        }
                    }
                }
                editText.setEditableFactory(tz3.b);
                return;
            default:
                this.b = editText;
                this.c = new ad3(editText);
                return;
        }
    }

    public e27(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 19:
                dl4 dl4Var = new dl4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = dl4Var;
                break;
            default:
                this.b = context;
                this.c = new sc((byte) 1);
                break;
        }
    }

    public e27(on4 on4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = on4Var;
        SparseBooleanArray sparseBooleanArray = on4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = on4Var.a(i);
            ik ikVar = (ik) sparseArray.get(a);
            ikVar.getClass();
            sparseArray2.append(a, ikVar);
        }
        this.c = sparseArray2;
    }

    public e27(String str) {
        this.a = (byte) 25;
        this.c = null;
        this.b = str;
    }

    public /* synthetic */ e27(byte b, boolean z) {
        this.a = b;
    }

    public e27(hc3 hc3Var) {
        this.a = (byte) 20;
        this.b = hc3Var;
        this.c = new AtomicBoolean(false);
    }
}
