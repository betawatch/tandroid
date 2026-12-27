// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaMetadata;
import android.media.metrics.LogSessionId;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class fa7 implements qn6, m42, fqb, wo2, k95, l95, vk9, zo8 {
    public static int e;
    public static volatile fa7 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final h33 n = new h33(0);
    public static final wa r = new wa(29);
    public static final z43 s = new z43();
    public static final byte[] w = new byte[0];
    public static final ln6 x = new ln6(0, -9223372036854775807L);
    public static final ln6 y = new ln6(2, -9223372036854775807L);
    public static final ln6 H = new ln6(3, -9223372036854775807L);

    public fa7(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        s97 s97Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            no6.j("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            no6.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = a0c.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            s97Var = new y97(context, str);
            this.b = s97Var;
        } else if (i2 >= 28) {
            s97Var = new w97(context, str);
            this.b = s97Var;
        } else {
            s97Var = new s97(context, str);
            this.b = s97Var;
        }
        s97 s97Var2 = s97Var;
        q0(new p97((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        s97Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new si4(context, s97Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void B(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(fa7.class.getClassLoader());
        }
    }

    public static Bundle H0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        B(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static fa7 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new fa7(context);
                }
            }
        }
        return f;
    }

    public static int g0(int i, int i2, byte[] bArr) {
        return (((bArr[i] & 255) - i2) >>> 31) | ((((bArr[i + 1] & 255) - i2) >>> 31) << 1) | ((((bArr[i + 2] & 255) - i2) >>> 31) << 2) | ((((bArr[i + 3] & 255) - i2) >>> 31) << 3) | ((((bArr[i + 4] & 255) - i2) >>> 31) << 4) | ((((bArr[i + 5] & 255) - i2) >>> 31) << 5) | ((((bArr[i + 6] & 255) - i2) >>> 31) << 6) | ((((bArr[i + 7] & 255) - i2) >>> 31) << 7);
    }

    public static void h0(sl4 sl4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            sl4Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    public static void n0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static final void t() {
        if (((Boolean) new y43(0, s, z43.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void w() {
        if (((Boolean) new y43(0, s, z43.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final Object A(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (i8h.b()) {
            try {
                i8h.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                w16 w16Var = (w16) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = w16Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            A(cls2, hashSet);
                        }
                    }
                }
                obj = w16Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new ju2(th);
            }
        }
        return obj;
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void A0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            s97 r3 = (s97) r3
            int r0 = r3.j
            if (r0 == r4) goto L2e
            r3.j = r4
            java.lang.Object r0 = r3.d
            monitor-enter(r0)
            android.os.RemoteCallbackList r1 = r3.e     // Catch: java.lang.Throwable -> L2c
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L2c
            int r1 = r1 + (-1)
        L15:
            android.os.RemoteCallbackList r2 = r3.e     // Catch: java.lang.Throwable -> L2c
            if (r1 < 0) goto L25
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L2c
            kw5 r2 = (kw5) r2     // Catch: java.lang.Throwable -> L2c
            r2.i(r4)     // Catch: android.os.RemoteException -> L22 java.lang.Throwable -> L2c
        L22:
            int r1 = r1 + (-1)
            goto L15
        L25:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r3
        L2c:
            r3 = move-exception
            goto L2a
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fa7.A0(int):void");
    }

    public final void B0(nn6 nn6Var, kn6 kn6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        mn6 mn6Var = new mn6(this, myLooper, nn6Var, kn6Var, i, SystemClock.elapsedRealtime());
        v2h.q(((mn6) this.c) == null);
        this.c = mn6Var;
        mn6Var.b();
    }

    @Override // k95
    public final synchronized void C() {
        ((s4e) this.c).C();
    }

    public final FileOutputStream C0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            n0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                yz.b(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public final void D(kx2 kx2Var) {
        vk6 vk6Var;
        ma7 ma7Var = (ma7) ((WeakReference) this.d).get();
        if (ma7Var == null) {
            return;
        }
        L0();
        do {
            jx2 jx2Var = (jx2) kx2Var.c.poll();
            if (jx2Var == null) {
                kx2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            L(kx2Var.a);
            atomicReference.set(jx2Var.run());
            vk6Var = (vk6) atomicReference.get();
        } while (vk6Var.isDone());
        vk6Var.b(new cr1(this, ma7Var, kx2Var, (byte) 25), bv3.a);
    }

    public final void E(final l97 l97Var) {
        L0();
        kx2 kx2Var = (kx2) ((pu) this.c).get(l97Var);
        if (kx2Var != null) {
            final vv8 vv8Var = kx2Var.g;
            kx2Var.g = vv8.b;
            kx2Var.c.add(new jx2(l97Var, vv8Var) { // from class: ix2
                public final /* synthetic */ l97 b;

                @Override // jx2
                public final vk6 run() {
                    ma7 ma7Var = (ma7) ((WeakReference) fa7.this.d).get();
                    if (ma7Var != null) {
                        ma7Var.n(this.b);
                    }
                    return g06.b;
                }
            });
            if (kx2Var.f) {
                return;
            }
            kx2Var.f = true;
            D(kx2Var);
        }
    }

    @Override // vk9
    public final boolean E0() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (((r10 == null || r10.isRecycled()) ? 0 : r10.getGenerationId()) != r0.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(Bitmap bitmap) {
        Object obj;
        int averageBitmapColor;
        lm0 lm0Var = (lm0) this.b;
        long j = 0;
        if (!lm0Var.c) {
            WeakReference weakReference = lm0Var.a;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        switch (((mvd) this.c).a) {
            case 25:
                if (bitmap != null && !bitmap.isRecycled()) {
                    Bitmap E = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                    E.setHasAlpha(false);
                    obj = E;
                    break;
                } else {
                    obj = null;
                    break;
                }
            case 26:
                if (bitmap != null && !bitmap.isRecycled()) {
                    int height = bitmap.getHeight();
                    averageBitmapColor = Utilities.averageBitmapColor(bitmap, 0, (height * 9) / 10, bitmap.getWidth(), height);
                    obj = Integer.valueOf(averageBitmapColor);
                    break;
                }
                averageBitmapColor = 0;
                obj = Integer.valueOf(averageBitmapColor);
                break;
            default:
                if (bitmap != null && !bitmap.isRecycled()) {
                    averageBitmapColor = Utilities.averageBitmapColor(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() / 10);
                    obj = Integer.valueOf(averageBitmapColor);
                    break;
                }
                averageBitmapColor = 0;
                obj = Integer.valueOf(averageBitmapColor);
                break;
        }
        this.d = obj;
        lm0Var.a = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        lm0Var.b = j;
        lm0Var.c = false;
        return this.d;
    }

    public final void F0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            jc5 jc5Var = (jc5) this.b;
            qo9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) jc5Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = dme.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    public jm0 G() {
        int[] iArr;
        ov6 ov6Var = (ov6) this.b;
        int i = ov6Var.a;
        int i2 = ov6Var.b;
        jm0 jm0Var = new jm0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i4 >= 32) {
                break;
            }
            iArr[i4] = 0;
            i4++;
        }
        for (int i5 = 1; i5 < 5; i5++) {
            byte[] b = ov6Var.b((i2 * i5) / 5, (byte[]) this.c);
            int i6 = (i << 2) / 5;
            for (int i7 = i / 5; i7 < i6; i7++) {
                int i8 = (b[i7] & 255) >> 3;
                iArr[i8] = iArr[i8] + 1;
            }
        }
        int length = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i13 > i9) {
                i11 = i12;
                i9 = i13;
            }
            if (i13 > i10) {
                i10 = i13;
            }
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 - i11;
            int i18 = iArr[i16] * i17 * i17;
            if (i18 > i15) {
                i14 = i16;
                i15 = i18;
            }
        }
        if (i11 <= i14) {
            int i19 = i11;
            i11 = i14;
            i14 = i19;
        }
        if (i11 - i14 <= length / 16) {
            throw y18.a();
        }
        int i20 = i11 - 1;
        int i21 = -1;
        int i22 = i20;
        while (i20 > i14) {
            int i23 = i20 - i14;
            int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
            if (i24 > i21) {
                i22 = i20;
                i21 = i24;
            }
            i20--;
        }
        int i25 = i22 << 3;
        byte[] a = ov6Var.a();
        int[] iArr2 = jm0Var.d;
        int i26 = jm0Var.c;
        int i27 = i >>> 5;
        int i28 = i & 31;
        int i29 = 0;
        while (i29 < i2) {
            int i30 = i29 * i;
            int i31 = i29 * i26;
            int i32 = i3;
            while (i32 < i27) {
                iArr2[i31 + i32] = g0(i30, i25, a) | (g0(i30 + 8, i25, a) << 8) | (g0(i30 + 16, i25, a) << 16) | (g0(i30 + 24, i25, a) << 24);
                i32++;
                i30 += 32;
            }
            if (i28 != 0) {
                int i33 = 0;
                for (int i34 = 0; i34 < i28; i34++) {
                    i33 |= (((a[i30 + i34] & 255) - i25) >>> 31) << i34;
                }
                iArr2[i31 + i27] = i33;
            }
            i29++;
            i3 = 0;
        }
        return jm0Var;
    }

    @Override // l95
    public final synchronized void G0(n95 n95Var, long j) {
        ((s4e) this.c).s(n95Var, j);
    }

    public final View H(int i) {
        return ((RecyclerView) ((jc5) this.b).b).getChildAt(R(i));
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        mub mubVar;
        String str = (String) this.c;
        cu0 cu0Var = (cu0) this.d;
        long j3 = cu0Var.d;
        s42 s42Var = (s42) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var.s1;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof f17) {
                vqb l = vqb.l((f17) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                nub D = nub.D(cu0Var.a.getParentActivity(), cu0Var.b);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (wp7.w1(i4).B2()) {
                        i5.b(i4);
                    } else {
                        D.z0 = j3;
                        D.A0 = str;
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (mubVar = D.n) != null && mubVar.getParent() == null) {
                            an.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.S1 = l.K ? 1 : 0;
                        D.w0.g = false;
                        D.N = false;
                        float M = an.M(100.0f);
                        Point point = an.q;
                        rectF.set(0.0f, M, point.x, an.M(100.0f) + point.y);
                        D.K = an.M(8.0f);
                        D.r.c();
                        aub aubVar = D.l0;
                        boolean z5 = D.N;
                        aubVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        an.i2(D.b);
                        vqb vqbVar = D.O1;
                        if (vqbVar != null) {
                            D.g1.setText(vqbVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.f1.b(false, false);
                        D.f1.b(true, true);
                        D.e(1.0f, true, new vsb(D, (byte) 26));
                        D.b();
                    }
                }
                an.i3(new pt0(s42Var, b), 400L);
            }
        }
    }

    public final int J() {
        return ((RecyclerView) ((jc5) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    @Override // m42
    public final boolean J0() {
        return true;
    }

    public final r06 K() {
        L0();
        return r06.q(((pu) this.b).values());
    }

    public final void K0(boolean z, float f2) {
        c8[] c8VarArr = (c8[]) this.d;
        for (int i = 0; i < c8VarArr.length; i++) {
            if (!z || ((i != 0 || Math.abs(f2 - 0.2f) >= 0.01f) && ((i != 1 || Math.abs(f2 - 0.5f) >= 0.1f) && ((i != 2 || Math.abs(f2 - 1.0f) >= 0.1f) && ((i != 3 || Math.abs(f2 - 1.5f) >= 0.1f) && (i != 4 || Math.abs(f2 - 2.0f) >= 0.1f)))))) {
                c8VarArr[i].d(-328966, -328966);
            } else {
                c8VarArr[i].d(-9718023, -9718023);
            }
        }
        ((x7) this.c).e(true, f2);
    }

    public final l97 L(Object obj) {
        L0();
        return (l97) ((pu) this.b).get(obj);
    }

    public final void L0() {
        ma7 ma7Var = (ma7) ((WeakReference) this.d).get();
        if (ma7Var != null) {
            v2h.q(Looper.myLooper() == ma7Var.l.getLooper());
        }
    }

    @Override // k95
    public final void M(n95 n95Var) {
        ((qie) this.d).f(new dh1(this, n95Var, (byte) 0), true);
    }

    @Override // k95
    public final synchronized void M0() {
        ((s4e) this.c).M0();
        qie qieVar = (qie) this.d;
        m95 m95Var = (m95) this.b;
        Objects.requireNonNull(m95Var);
        qieVar.f(new eh1(m95Var, (byte) 0), true);
    }

    public final long O() {
        og3 og3Var = (og3) this.d;
        if (og3Var != null) {
            return og3Var.d;
        }
        return -1L;
    }

    @Override // zo8
    public final void Q() {
        ((y62) this.c).i0.D();
    }

    public final int R(int i) {
        fl2 fl2Var = (fl2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((jc5) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int z = i - (i2 - fl2Var.z(i2));
            if (z == 0) {
                while (fl2Var.F(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += z;
        }
        return -1;
    }

    @Override // vk9
    public final boolean S() {
        return false;
    }

    public final m11 T(l97 l97Var) {
        L0();
        kx2 kx2Var = (kx2) ((pu) this.c).get(l97Var);
        if (kx2Var != null) {
            return kx2Var.b;
        }
        return null;
    }

    @Override // zo8
    public final void U(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        y62 y62Var = (y62) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        s42 s42Var = y62Var.d;
        if (hashMap.isEmpty() || y62Var.i0 == null || y62Var.c0) {
            return;
        }
        y62Var.c0 = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            woa woaVar = new woa();
            arrayList2.add(woaVar);
            if (obj instanceof f17) {
                f17 f17Var = (f17) obj;
                String str = f17Var.h;
                if (str != null) {
                    woaVar.c = str;
                } else {
                    woaVar.c = f17Var.I;
                }
                woaVar.e = f17Var.c;
                woaVar.f = f17Var.g;
                woaVar.k = f17Var.s;
                woaVar.o = f17Var.b;
                CharSequence charSequence = f17Var.a;
                woaVar.d = charSequence != null ? charSequence.toString() : null;
                woaVar.i = f17Var.n;
                woaVar.j = f17Var.r;
                woaVar.h = f17Var.x;
            }
        }
        dl.X(s42Var.Q2, s42Var.k0(), arrayList2.size() + s42Var.f0(), new k62(y62Var, arrayList2, z2, i, (byte) 0));
    }

    public final View V(int i) {
        return ((RecyclerView) ((jc5) this.b).b).getChildAt(i);
    }

    public final int W() {
        return ((RecyclerView) ((jc5) this.b).b).getChildCount();
    }

    public final boolean X() {
        return ((IOException) this.d) != null;
    }

    public final void Y(View view) {
        ((ArrayList) this.d).add(view);
        jc5 jc5Var = (jc5) this.b;
        qo9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) jc5Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = dme.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
            } else {
                WeakHashMap weakHashMap2 = dme.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (r1.d != r11) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (r1.d != r11) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(vb3 vb3Var, Uri uri, Map map, long j, long j2, qc9 qc9Var) {
        lf4 lf4Var;
        og3 og3Var = new og3(vb3Var, j, j2);
        this.d = og3Var;
        if (((lf4) this.c) != null) {
            return;
        }
        lf4[] h2 = ((of4) this.b).h(uri, map);
        int length = h2.length;
        uv4 uv4Var = r06.b;
        l4g.b(length, "expectedSize");
        p06 p06Var = new p06(length);
        boolean z = true;
        byte b = 0;
        if (h2.length == 1) {
            lf4Var = h2[0];
            this.c = lf4Var;
        } else {
            int length2 = h2.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                lf4 lf4Var2 = h2[i];
                try {
                } catch (EOFException unused) {
                    if (((lf4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((lf4) this.c) == null && og3Var.d != j) {
                        z = false;
                    }
                    v2h.q(z);
                    og3Var.f = 0;
                    throw th;
                }
                if (lf4Var2.c(og3Var)) {
                    this.c = lf4Var2;
                    og3Var.f = 0;
                    break;
                }
                p06Var.d(lf4Var2.e());
                if (((lf4) this.c) == null) {
                }
                boolean z2 = true;
                v2h.q(z2);
                og3Var.f = 0;
                i++;
            }
            lf4 lf4Var3 = (lf4) this.c;
            if (lf4Var3 == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                cw3 cw3Var = new cw3(", ", (byte) 1);
                Iterator it = wyg.b(r06.r(h2), new i61(b)).iterator();
                StringBuilder sb2 = new StringBuilder();
                cw3Var.a(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String sb3 = sb.toString();
                uri.getClass();
                throw new bde(sb3, p06Var.g());
            }
            lf4Var = lf4Var3;
        }
        lf4Var.f(qc9Var);
    }

    @Override // wo2
    public final qf3 a(bx4 bx4Var, LogSessionId logSessionId) {
        qf3 a = ((kg3) this.b).a(bx4Var, logSessionId);
        this.c = a.c();
        return a;
    }

    public final boolean a0(l97 l97Var) {
        L0();
        return ((pu) this.c).get(l97Var) != null;
    }

    @Override // qn6
    public final void b() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        mn6 mn6Var = (mn6) this.c;
        if (mn6Var != null) {
            int i = mn6Var.a;
            IOException iOException2 = mn6Var.e;
            if (iOException2 != null && mn6Var.f > i) {
                throw iOException2;
            }
        }
    }

    public final boolean b0() {
        return ((mn6) this.c) != null;
    }

    @Override // wo2
    public final boolean c() {
        return ((kg3) this.b).c();
    }

    public final boolean c0(l97 l97Var, int i) {
        L0();
        kx2 kx2Var = (kx2) ((pu) this.c).get(l97Var);
        ma7 ma7Var = (ma7) ((WeakReference) this.d).get();
        if (kx2Var == null || !kx2Var.e.a(i) || ma7Var == null) {
            return false;
        }
        ma7Var.t();
        return ma7Var.t.q().a(i);
    }

    @Override // wo2
    public final boolean d() {
        return false;
    }

    public final boolean d0(l97 l97Var, int i) {
        L0();
        kx2 kx2Var = (kx2) ((pu) this.c).get(l97Var);
        if (kx2Var != null) {
            xqa xqaVar = kx2Var.d;
            xqaVar.getClass();
            v2h.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = xqaVar.a.iterator();
            while (it.hasNext()) {
                if (((wqa) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // wo2
    public final qf3 e(bx4 bx4Var, LogSessionId logSessionId) {
        qf3 e2 = ((kg3) this.b).e(bx4Var, logSessionId);
        this.d = e2.c();
        return e2;
    }

    public final boolean e0(l97 l97Var, wqa wqaVar) {
        L0();
        kx2 kx2Var = (kx2) ((pu) this.c).get(l97Var);
        if (kx2Var == null) {
            return false;
        }
        d16 d16Var = kx2Var.d.a;
        wqaVar.getClass();
        return d16Var.contains(wqaVar) || lr2.i(wqaVar.b);
    }

    public final void f(Object obj, l97 l97Var, xqa xqaVar, vv8 vv8Var) {
        pu puVar = (pu) this.c;
        L0();
        l97 L = L(obj);
        if (L != null) {
            kx2 kx2Var = (kx2) puVar.get(L);
            kx2Var.getClass();
            kx2Var.d = xqaVar;
            kx2Var.e = vv8Var;
            return;
        }
        ((pu) this.b).put(obj, l97Var);
        nud nudVar = nud.a;
        u4e u4eVar = u4e.b;
        ma7 ma7Var = (ma7) ((WeakReference) this.d).get();
        if (ma7Var != null) {
            ma7Var.t();
            kw8 kw8Var = ma7Var.t;
            nudVar = kw8Var.T0();
            if (kw8Var.m0(30)) {
                u4eVar = kw8Var.f0();
            }
        }
        puVar.put(l97Var, new kx2(obj, new m11((byte) 3), xqaVar, vv8Var, nudVar, u4eVar));
    }

    @Override // zo8
    public final boolean g() {
        return true;
    }

    @Override // l95
    public final synchronized void h() {
        ((s4e) this.c).u();
    }

    public final void i(l97 l97Var, int i, jx2 jx2Var) {
        L0();
        kx2 kx2Var = (kx2) ((pu) this.c).get(l97Var);
        if (kx2Var != null) {
            vv8 vv8Var = kx2Var.g;
            vv8Var.getClass();
            uv8 uv8Var = new uv8(vv8Var);
            uv8Var.a.b(i);
            kx2Var.g = uv8Var.b();
            kx2Var.c.add(jx2Var);
        }
    }

    public final void i0(on6 on6Var) {
        cq9 cq9Var = (cq9) this.b;
        mn6 mn6Var = (mn6) this.c;
        if (mn6Var != null) {
            mn6Var.a(true);
        }
        if (on6Var != null) {
            cq9Var.execute(new t04(on6Var, (byte) 24));
        }
        we5 we5Var = cq9Var.b;
        cq9Var.a.shutdown();
    }

    public final void j(wl2 wl2Var) {
        if (((tl2) this.b) == null) {
            this.b = new tl2();
        }
        for (int i = 0; i < wl2Var.a.size(); i++) {
            tl2 tl2Var = (tl2) this.b;
            vl2 a = wl2Var.a(i);
            tl2Var.h.put(a.d, a);
            tl2Var.g();
        }
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((fl2) this.c).J();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((jc5) this.b).b;
            if (size < 0) {
                break;
            }
            qo9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = dme.a;
                    view.setImportantForAccessibility(i2);
                }
                X.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    @Override // fqb
    public final void k(ArrayList arrayList) {
        switch (this.a) {
            case 14:
                if1 if1Var = (if1) this.c;
                if (if1Var.getParent() != null) {
                    if1Var.setSegments(arrayList);
                    break;
                } else {
                    ((df1) this.d).b.u();
                    break;
                }
            default:
                lb2 lb2Var = (lb2) this.b;
                View view = lb2Var.a;
                if (lb2Var.c == ((kqb[]) this.c)[0]) {
                    lb2Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public final void k0(l97 l97Var) {
        ArrayList arrayList;
        L0();
        kx2 kx2Var = (kx2) ((pu) this.c).remove(l97Var);
        if (kx2Var != null) {
            ((pu) this.b).remove(kx2Var.a);
            m11 m11Var = kx2Var.b;
            synchronized (m11Var.c) {
                m11Var.b = true;
                arrayList = new ArrayList(((pu) m11Var.d).values());
                ((pu) m11Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((tpa) obj).o();
            }
            ma7 ma7Var = (ma7) ((WeakReference) this.d).get();
            if (ma7Var == null || ma7Var.i()) {
                return;
            }
            ufe.c0(ma7Var.l, new hx2(ma7Var, l97Var, b));
        }
    }

    public final void l(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((jc5) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : R(i);
        ((fl2) this.c).G(childCount, z);
        if (z) {
            Y(view);
        }
        recyclerView.addView(view, childCount);
        qo9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        un9 un9Var = recyclerView.x;
        if (un9Var != null && X != null) {
            un9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((do9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void m(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((jc5) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : R(i);
        ((fl2) this.c).G(childCount, z);
        if (z) {
            Y(view);
        }
        qo9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void m0(wl2 wl2Var) {
        if (((tl2) this.b) != null) {
            for (int i = 0; i < wl2Var.a.size(); i++) {
                tl2 tl2Var = (tl2) this.b;
                tl2Var.h.remove(wl2Var.a(i).d);
                tl2Var.g();
            }
        }
    }

    @Override // fqb
    public final void n(long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                ((ef1) this.b).h(j, j2, z);
                break;
        }
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        qx1 qx1Var = (qx1) this.d;
        ai0 U6 = qx1Var.U6(((hh7) this.b).i1(), true);
        ll9 ll9Var = U6 instanceof vf2 ? ((vf2) U6).R : U6 instanceof yn1 ? ((yn1) U6).d0 : null;
        if ((ll9Var != null ? ll9Var.k(kl9Var) : null) != null) {
            f3 = (r5.A / 2.0f) + ll9Var.c + r5.x;
            f2 = (r5.z / 2.0f) + ll9Var.b + r5.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        qx1Var.Hb(U6, (hh7) this.b, (wk9) this.c, view, f2, f3, kl9Var, false, (kl9Var == null || !kl9Var.a) ? z : true, z2, false);
    }

    public final void o0(boolean z) {
        ((s97) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw cz6.k(it);
        }
    }

    @Override // fqb
    public final void p() {
        switch (this.a) {
            case 14:
                df1 df1Var = (df1) this.d;
                cf1 cf1Var = df1Var.a;
                ef1 ef1Var = df1Var.c;
                if (ef1Var != null) {
                    ef1Var.e();
                    df1Var.c = null;
                }
                if1 if1Var = (if1) this.c;
                if (if1Var.getParent() != null) {
                    cf1Var.J0(if1Var);
                }
                new w51(cf1Var.A(), cf1Var.B()).Q(R.raw.error, 36, oo6.M0(2131744159, null)).k(true);
                break;
            default:
                if (((lb2) this.b).c == ((kqb[]) this.c)[0]) {
                    mb2.e((View) this.d);
                    break;
                }
                break;
        }
    }

    public final void p0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j9f.i("Null backendName");
        }
    }

    public final ld0 q() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((q29) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new ld0((String) this.b, (byte[]) this.c, (q29) this.d);
        }
        ujd.b("Missing required properties:".concat(str));
        return null;
    }

    public final void q0(r97 r97Var, Handler handler) {
        s97 s97Var = (s97) this.b;
        if (r97Var == null) {
            s97Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        s97Var.d(r97Var, handler);
    }

    public final void r() {
        mn6 mn6Var = (mn6) this.c;
        mn6Var.getClass();
        mn6Var.a(false);
    }

    @Override // m42
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    public final void s0(ql2 ql2Var) {
        wl2 wl2Var;
        wl2 wl2Var2 = (wl2) this.c;
        if (wl2Var2 != null && ((ql2) this.d) == null && ql2Var != null) {
            j(wl2Var2);
        }
        if (((ql2) this.d) != null && (wl2Var = (wl2) this.c) != null && ql2Var == null) {
            m0(wl2Var);
        }
        ql2 ql2Var2 = (ql2) this.d;
        if (ql2Var2 != null) {
            gq9 gq9Var = ql2Var2.a;
            t2h.e("Must be called from the main thread.");
            gq9Var.i.remove(ql2Var2);
        }
        if (ql2Var != null) {
            ql2Var.a.p(ql2Var);
            wl2 wl2Var3 = (wl2) this.c;
            if (wl2Var3 != null) {
                ql2Var.d = wl2Var3;
                ql2Var.g = 0;
                ql2Var.h = 0;
                ql2Var.p();
            }
        }
        this.d = ql2Var;
    }

    public final void t0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        s97 s97Var = (s97) this.b;
        s97Var.h = mediaMetadataCompat;
        MediaSession mediaSession = s97Var.a;
        if (mediaMetadataCompat == null) {
            mediaMetadata = null;
        } else {
            if (mediaMetadataCompat.b == null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                obtain.recycle();
            }
            mediaMetadata = mediaMetadataCompat.b;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final String toString() {
        switch (this.a) {
            case 25:
                return ((fl2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void u0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            s97 r8 = (s97) r8
            r8.f = r9
            java.lang.Object r1 = r8.d
            monitor-enter(r1)
            android.os.RemoteCallbackList r0 = r8.e     // Catch: java.lang.Throwable -> L8b
            int r0 = r0.beginBroadcast()     // Catch: java.lang.Throwable -> L8b
            int r0 = r0 + (-1)
        L11:
            android.os.RemoteCallbackList r2 = r8.e     // Catch: java.lang.Throwable -> L8b
            if (r0 < 0) goto L21
            android.os.IInterface r2 = r2.getBroadcastItem(r0)     // Catch: java.lang.Throwable -> L8b
            kw5 r2 = (kw5) r2     // Catch: java.lang.Throwable -> L8b
            r2.N(r9)     // Catch: android.os.RemoteException -> L1e java.lang.Throwable -> L8b
        L1e:
            int r0 = r0 + (-1)
            goto L11
        L21:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
            android.media.session.MediaSession r8 = r8.a
            android.media.session.PlaybackState r0 = r9.x
            if (r0 != 0) goto L85
            android.media.session.PlaybackState$Builder r1 = kv8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            kv8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            kv8.u(r1, r2)
            long r2 = r9.e
            kv8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            kv8.v(r1, r0)
            java.util.ArrayList r0 = r9.r
            int r2 = r0.size()
            r3 = 0
        L50:
            if (r3 >= r2) goto L75
            java.lang.Object r4 = r0.get(r3)
            int r3 = r3 + 1
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r4 = (android.support.v4.media.session.PlaybackStateCompat.CustomAction) r4
            android.media.session.PlaybackState$CustomAction r5 = r4.e
            if (r5 != 0) goto L71
            java.lang.String r5 = r4.a
            java.lang.CharSequence r6 = r4.b
            int r7 = r4.c
            android.media.session.PlaybackState$CustomAction$Builder r5 = kv8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            kv8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = kv8.b(r5)
        L71:
            kv8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            kv8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            lv8.b(r1, r0)
            android.media.session.PlaybackState r0 = kv8.c(r1)
            r9.x = r0
        L85:
            r8.setPlaybackState(r0)
            return
        L89:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
            throw r8
        L8b:
            r0 = move-exception
            r8 = r0
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: fa7.u0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    public final void v0(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) obj;
                if (mediaSessionCompat$QueueItem == null) {
                    no6.j("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", cz6.m(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        s97 s97Var = (s97) this.b;
        MediaSession mediaSession = s97Var.a;
        s97Var.g = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat$QueueItem) obj2;
            MediaSession.QueueItem queueItem = mediaSessionCompat$QueueItem2.c;
            if (queueItem == null) {
                queueItem = ba7.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void x0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            s97 r3 = (s97) r3
            byte r0 = r3.i
            if (r0 == r4) goto L2e
            r3.i = r4
            java.lang.Object r0 = r3.d
            monitor-enter(r0)
            android.os.RemoteCallbackList r1 = r3.e     // Catch: java.lang.Throwable -> L2c
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L2c
            int r1 = r1 + (-1)
        L15:
            android.os.RemoteCallbackList r2 = r3.e     // Catch: java.lang.Throwable -> L2c
            if (r1 < 0) goto L25
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L2c
            kw5 r2 = (kw5) r2     // Catch: java.lang.Throwable -> L2c
            r2.g(r4)     // Catch: android.os.RemoteException -> L22 java.lang.Throwable -> L2c
        L22:
            int r1 = r1 + (-1)
            goto L15
        L25:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r3
        L2c:
            r3 = move-exception
            goto L2a
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fa7.x0(int):void");
    }

    public final void y(int i) {
        qo9 X;
        int R = R(i);
        ((fl2) this.c).H(R);
        RecyclerView recyclerView = (RecyclerView) ((jc5) this.b).b;
        View childAt = recyclerView.getChildAt(R);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        recyclerView.detachViewFromParent(R);
    }

    public final void z(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (w16.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    A((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new ju2(e2);
            }
        }
    }

    @Override // m42
    public final void N() {
    }

    @Override // m42
    public final void l0() {
    }

    @Override // zo8
    public final void u() {
    }

    @Override // vk9
    public final void w0() {
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // zo8
    public final void x(Editable editable) {
    }

    @Override // m42
    public final void y0(Object obj) {
    }

    private final void f0(long j, long j2, boolean z) {
    }

    public /* synthetic */ fa7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ fa7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ fa7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public fa7(CastDevice castDevice, yrh yrhVar) {
        this.a = (byte) 17;
        t2h.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = yrhVar;
    }

    public fa7(mvd mvdVar) {
        this.a = (byte) 9;
        lm0 lm0Var = new lm0();
        lm0Var.c = true;
        this.b = lm0Var;
        this.c = mvdVar;
    }

    public fa7(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new x43(executorService);
        this.c = new x43(executorService);
        Tasks.forResult(null);
        this.d = new x43(executorService2);
    }

    public fa7(ov6 ov6Var) {
        this.a = (byte) 4;
        this.b = ov6Var;
        this.c = w;
        this.d = new int[32];
    }

    public fa7(jc5 jc5Var) {
        this.a = (byte) 25;
        this.b = jc5Var;
        this.c = new fl2((byte) 0);
        this.d = new ArrayList();
    }

    public fa7(sl4 sl4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = sl4Var;
    }

    public fa7(g95 g95Var, m95 m95Var, m95 m95Var2, qie qieVar) {
        this.a = (byte) 19;
        v2h.h(m95Var != m95Var2, "Creating a self loop in the chain: %s", m95Var);
        this.b = m95Var;
        this.c = new s4e(g95Var, m95Var2, qieVar);
        this.d = qieVar;
    }

    public fa7(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public fa7(ma7 ma7Var) {
        this.a = (byte) 29;
        this.b = new pu(0);
        this.c = new pu(0);
        this.d = new WeakReference(ma7Var);
    }

    public fa7(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public fa7(byte[] bArr, vk6 vk6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = vk6Var;
    }

    public fa7(f67 f67Var, vk6 vk6Var) {
        this.a = (byte) 12;
        this.b = f67Var.k;
        this.c = f67Var.n;
        this.d = vk6Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fa7(String str) {
        this((Object) new cq9(Executors.newSingleThreadExecutor(new bw2(r4, (byte) 1)), new we5((byte) 28)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = ufe.a;
    }

    public fa7(jb5 jb5Var) {
        this.a = (byte) 6;
        this.b = jb5Var;
        this.c = Choreographer.getInstance();
        this.d = new np(this, (byte) 0);
    }

    public fa7(y62 y62Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 22;
        this.c = y62Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ fa7(byte b) {
        this.a = b;
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
