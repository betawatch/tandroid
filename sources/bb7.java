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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class bb7 implements zn6, u42, lrb, fp2, r95, s95, am9, eq8 {
    public static int e;
    public static volatile bb7 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final q33 n = new q33(0);
    public static final wa r = new wa(29);
    public static final i53 s = new i53();
    public static final byte[] w = new byte[0];
    public static final un6 x = new un6(0, -9223372036854775807L);
    public static final un6 y = new un6(2, -9223372036854775807L);
    public static final un6 H = new un6(3, -9223372036854775807L);

    public bb7(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        oa7 oa7Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            wo6.j("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            wo6.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = o1c.b;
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
            oa7Var = new ua7(context, str);
            this.b = oa7Var;
        } else if (i2 >= 28) {
            oa7Var = new sa7(context, str);
            this.b = oa7Var;
        } else {
            oa7Var = new oa7(context, str);
            this.b = oa7Var;
        }
        oa7 oa7Var2 = oa7Var;
        s0(new la7((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        oa7Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new aj4(context, oa7Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void C(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(bb7.class.getClassLoader());
        }
    }

    public static Bundle F0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static bb7 T(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new bb7(context);
                }
            }
        }
        return f;
    }

    public static void j0(am4 am4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            am4Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    public static void p0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static final void q() {
        if (((Boolean) new h53(0, s, i53.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void r() {
        if (((Boolean) new h53(0, s, i53.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // am9
    public final boolean A() {
        return false;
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
            oa7 r3 = (oa7) r3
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
            vw5 r2 = (vw5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: bb7.A0(int):void");
    }

    @Override // lrb
    public final void B() {
        switch (this.a) {
            case 14:
                kf1 kf1Var = (kf1) this.d;
                jf1 jf1Var = kf1Var.a;
                lf1 lf1Var = kf1Var.c;
                if (lf1Var != null) {
                    lf1Var.e();
                    kf1Var.c = null;
                }
                pf1 pf1Var = (pf1) this.c;
                if (pf1Var.getParent() != null) {
                    jf1Var.B0(pf1Var);
                }
                new d61(jf1Var.t(), jf1Var.u()).Q(R.raw.error, 36, xo6.M0(2131744156, null)).k(true);
                break;
            default:
                if (((ub2) this.b).c == ((qrb[]) this.c)[0]) {
                    vb2.e((View) this.d);
                    break;
                }
                break;
        }
    }

    public final void C0(wn6 wn6Var, tn6 tn6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        vn6 vn6Var = new vn6(this, myLooper, wn6Var, tn6Var, i, SystemClock.elapsedRealtime());
        alf.q(((vn6) this.c) == null);
        this.c = vn6Var;
        vn6Var.b();
    }

    public final void D(tx2 tx2Var) {
        dl6 dl6Var;
        ib7 ib7Var = (ib7) ((WeakReference) this.d).get();
        if (ib7Var == null) {
            return;
        }
        I0();
        do {
            sx2 sx2Var = (sx2) tx2Var.c.poll();
            if (sx2Var == null) {
                tx2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            R(tx2Var.a);
            atomicReference.set(sx2Var.run());
            dl6Var = (dl6) atomicReference.get();
        } while (dl6Var.isDone());
        dl6Var.b(new jr1(this, ib7Var, tx2Var, (byte) 25), iv3.a);
    }

    public final FileOutputStream D0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            p0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                a00.b(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public final void E(final ha7 ha7Var) {
        I0();
        tx2 tx2Var = (tx2) ((ru) this.c).get(ha7Var);
        if (tx2Var != null) {
            final ax8 ax8Var = tx2Var.g;
            tx2Var.g = ax8.b;
            tx2Var.c.add(new sx2(ha7Var, ax8Var) { // from class: rx2
                public final /* synthetic */ ha7 b;

                @Override // sx2
                public final dl6 run() {
                    ib7 ib7Var = (ib7) ((WeakReference) bb7.this.d).get();
                    if (ib7Var != null) {
                        ib7Var.n(this.b);
                    }
                    return q06.b;
                }
            });
            if (tx2Var.f) {
                return;
            }
            tx2Var.f = true;
            D(tx2Var);
        }
    }

    public final void E0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            eg9 eg9Var = (eg9) this.b;
            vp9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) eg9Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = m4d.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (((r10 == null || r10.isRecycled()) ? 0 : r10.getGenerationId()) != r0.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(Bitmap bitmap) {
        om0 om0Var = (om0) this.b;
        long j = 0;
        if (!om0Var.c) {
            WeakReference weakReference = om0Var.a;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        this.d = ((um0) this.c).a(bitmap);
        om0Var.a = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        om0Var.b = j;
        om0Var.c = false;
        return this.d;
    }

    public mm0 G() {
        int[] iArr;
        xv6 xv6Var = (xv6) this.b;
        int i = xv6Var.a;
        int i2 = xv6Var.b;
        mm0 mm0Var = new mm0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i3 >= 32) {
                break;
            }
            iArr[i3] = 0;
            i3++;
        }
        for (int i4 = 1; i4 < 5; i4++) {
            byte[] b = xv6Var.b((i2 * i4) / 5, (byte[]) this.c);
            int i5 = (i << 2) / 5;
            for (int i6 = i / 5; i6 < i5; i6++) {
                int i7 = (b[i6] & 255) >> 3;
                iArr[i7] = iArr[i7] + 1;
            }
        }
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            if (i12 > i8) {
                i10 = i11;
                i8 = i12;
            }
            if (i12 > i9) {
                i9 = i12;
            }
        }
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = i15 - i10;
            int i17 = iArr[i15] * i16 * i16;
            if (i17 > i14) {
                i13 = i15;
                i14 = i17;
            }
        }
        if (i10 <= i13) {
            int i18 = i10;
            i10 = i13;
            i13 = i18;
        }
        if (i10 - i13 <= length / 16) {
            throw r28.a();
        }
        int i19 = i10 - 1;
        int i20 = -1;
        int i21 = i19;
        while (i19 > i13) {
            int i22 = i19 - i13;
            int i23 = (i9 - iArr[i19]) * (i10 - i19) * i22 * i22;
            if (i23 > i20) {
                i21 = i19;
                i20 = i23;
            }
            i19--;
        }
        int i24 = i21 << 3;
        byte[] a = xv6Var.a();
        for (int i25 = 0; i25 < i2; i25++) {
            int i26 = i25 * i;
            for (int i27 = 0; i27 < i; i27++) {
                if ((a[i26 + i27] & 255) < i24) {
                    mm0Var.c(i27, i25);
                }
            }
        }
        return mm0Var;
    }

    public final void G0(boolean z, float f2) {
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

    @Override // s95
    public final synchronized void H0(u95 u95Var, long j) {
        ((dy6) this.c).v(u95Var, j);
    }

    @Override // eq8
    public final void I() {
        ((g72) this.c).i0.E();
    }

    public final void I0() {
        ib7 ib7Var = (ib7) ((WeakReference) this.d).get();
        if (ib7Var != null) {
            alf.q(Looper.myLooper() == ib7Var.l.getLooper());
        }
    }

    @Override // r95
    public final synchronized void J() {
        ((dy6) this.c).J();
    }

    @Override // u42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        rvb rvbVar;
        String str = (String) this.c;
        hu0 hu0Var = (hu0) this.d;
        long j3 = hu0Var.d;
        a52 a52Var = (a52) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof a27) {
                bsb l = bsb.l((a27) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                svb D = svb.D(hu0Var.a.getParentActivity(), hu0Var.b);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (pq7.v1(i4).A2()) {
                        i5.b(i4);
                    } else {
                        D.z0 = j3;
                        D.A0 = str;
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (rvbVar = D.n) != null && rvbVar.getParent() == null) {
                            cn.w3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.S1 = l.K ? 1 : 0;
                        D.w0.g = false;
                        D.N = false;
                        float M = cn.M(100.0f);
                        Point point = cn.q;
                        rectF.set(0.0f, M, point.x, cn.M(100.0f) + point.y);
                        D.K = cn.M(8.0f);
                        D.r.c();
                        gvb gvbVar = D.l0;
                        boolean z5 = D.N;
                        gvbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        cn.i2(D.b);
                        bsb bsbVar = D.O1;
                        if (bsbVar != null) {
                            D.g1.setText(bsbVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.f1.b(false, false);
                        D.f1.b(true, true);
                        D.e(1.0f, true, new bub(D, (byte) 27));
                        D.b();
                    }
                }
                cn.h3(new ut0(a52Var, b), 400L);
            }
        }
    }

    @Override // u42
    public final boolean K() {
        return false;
    }

    @Override // eq8
    public final void L(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        g72 g72Var = (g72) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        a52 a52Var = g72Var.d;
        if (hashMap.isEmpty() || g72Var.i0 == null || g72Var.c0) {
            return;
        }
        g72Var.c0 = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            dqa dqaVar = new dqa();
            arrayList2.add(dqaVar);
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                String str = a27Var.h;
                if (str != null) {
                    dqaVar.c = str;
                } else {
                    dqaVar.c = a27Var.I;
                }
                dqaVar.e = a27Var.c;
                dqaVar.f = a27Var.g;
                dqaVar.k = a27Var.s;
                dqaVar.o = a27Var.b;
                CharSequence charSequence = a27Var.a;
                dqaVar.d = charSequence != null ? charSequence.toString() : null;
                dqaVar.i = a27Var.n;
                dqaVar.j = a27Var.r;
                dqaVar.h = a27Var.x;
            }
        }
        el.X(a52Var.Q2, a52Var.j0(), arrayList2.size() + a52Var.e0(), new s62(g72Var, arrayList2, z2, i, (byte) 0));
    }

    public final View N(int i) {
        return ((RecyclerView) ((eg9) this.b).b).getChildAt(U(i));
    }

    @Override // u42
    public final boolean N0() {
        return true;
    }

    public final int O() {
        return ((RecyclerView) ((eg9) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final b16 P() {
        I0();
        return b16.q(((ru) this.b).values());
    }

    @Override // am9
    public final boolean Q() {
        return false;
    }

    public final ha7 R(Object obj) {
        I0();
        return (ha7) ((ru) this.b).get(obj);
    }

    public final long S() {
        xg3 xg3Var = (xg3) this.d;
        if (xg3Var != null) {
            return xg3Var.d;
        }
        return -1L;
    }

    public final int U(int i) {
        pl2 pl2Var = (pl2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((eg9) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int C = i - (i2 - pl2Var.C(i2));
            if (C == 0) {
                while (pl2Var.F(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += C;
        }
        return -1;
    }

    @Override // r95
    public final synchronized void U0() {
        ((dy6) this.c).U0();
        a1d a1dVar = (a1d) this.d;
        t95 t95Var = (t95) this.b;
        Objects.requireNonNull(t95Var);
        a1dVar.f(new lh1(t95Var, (byte) 0), true);
    }

    public final s11 V(ha7 ha7Var) {
        I0();
        tx2 tx2Var = (tx2) ((ru) this.c).get(ha7Var);
        if (tx2Var != null) {
            return tx2Var.b;
        }
        return null;
    }

    public final View W(int i) {
        return ((RecyclerView) ((eg9) this.b).b).getChildAt(i);
    }

    public final int X() {
        return ((RecyclerView) ((eg9) this.b).b).getChildCount();
    }

    public final boolean Y() {
        return ((IOException) this.d) != null;
    }

    @Override // r95
    public final void Z(u95 u95Var) {
        ((a1d) this.d).f(new kh1(this, u95Var, (byte) 0), true);
    }

    @Override // fp2
    public final zf3 a(ix4 ix4Var, LogSessionId logSessionId) {
        zf3 a = ((tg3) this.b).a(ix4Var, logSessionId);
        this.c = a.c();
        return a;
    }

    public final void a0(View view) {
        ((ArrayList) this.d).add(view);
        eg9 eg9Var = (eg9) this.b;
        vp9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) eg9Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = m4d.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
            } else {
                WeakHashMap weakHashMap2 = m4d.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    @Override // fp2
    public final boolean b() {
        return ((tg3) this.b).b();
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
    public final void b0(ec3 ec3Var, Uri uri, Map map, long j, long j2, ud9 ud9Var) {
        tf4 tf4Var;
        xg3 xg3Var = new xg3(ec3Var, j, j2);
        this.d = xg3Var;
        if (((tf4) this.c) != null) {
            return;
        }
        tf4[] e2 = ((wf4) this.b).e(uri, map);
        int length = e2.length;
        bw4 bw4Var = b16.b;
        ime.b(length, "expectedSize");
        z06 z06Var = new z06(length);
        boolean z = true;
        byte b = 0;
        if (e2.length == 1) {
            tf4Var = e2[0];
            this.c = tf4Var;
        } else {
            int length2 = e2.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                tf4 tf4Var2 = e2[i];
                try {
                } catch (EOFException unused) {
                    if (((tf4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((tf4) this.c) == null && xg3Var.d != j) {
                        z = false;
                    }
                    alf.q(z);
                    xg3Var.f = 0;
                    throw th;
                }
                if (tf4Var2.c(xg3Var)) {
                    this.c = tf4Var2;
                    xg3Var.f = 0;
                    break;
                }
                z06Var.d(tf4Var2.e());
                if (((tf4) this.c) == null) {
                }
                boolean z2 = true;
                alf.q(z2);
                xg3Var.f = 0;
                i++;
            }
            tf4 tf4Var3 = (tf4) this.c;
            if (tf4Var3 == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                ly2 ly2Var = new ly2(", ");
                Iterator it = chf.b(b16.r(e2), new p61(b)).iterator();
                StringBuilder sb2 = new StringBuilder();
                ly2Var.a(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String sb3 = sb.toString();
                uri.getClass();
                throw new jvc(sb3, z06Var.g());
            }
            tf4Var = tf4Var3;
        }
        tf4Var.f(ud9Var);
    }

    @Override // fp2
    public final boolean c() {
        return false;
    }

    public final boolean c0(ha7 ha7Var) {
        I0();
        return ((ru) this.c).get(ha7Var) != null;
    }

    @Override // fp2
    public final zf3 d(ix4 ix4Var, LogSessionId logSessionId) {
        zf3 d = ((tg3) this.b).d(ix4Var, logSessionId);
        this.d = d.c();
        return d;
    }

    public final boolean d0() {
        return ((vn6) this.c) != null;
    }

    public final void e(Object obj, ha7 ha7Var, esa esaVar, ax8 ax8Var) {
        ru ruVar = (ru) this.c;
        I0();
        ha7 R = R(obj);
        if (R != null) {
            tx2 tx2Var = (tx2) ruVar.get(R);
            tx2Var.getClass();
            tx2Var.d = esaVar;
            tx2Var.e = ax8Var;
            return;
        }
        ((ru) this.b).put(obj, ha7Var);
        wcc wccVar = wcc.a;
        cnc cncVar = cnc.b;
        ib7 ib7Var = (ib7) ((WeakReference) this.d).get();
        if (ib7Var != null) {
            ib7Var.t();
            px8 px8Var = ib7Var.t;
            wccVar = px8Var.T0();
            if (px8Var.m0(30)) {
                cncVar = px8Var.f0();
            }
        }
        ruVar.put(ha7Var, new tx2(obj, new s11((byte) 3), esaVar, ax8Var, wccVar, cncVar));
    }

    public final boolean e0(ha7 ha7Var, int i) {
        I0();
        tx2 tx2Var = (tx2) ((ru) this.c).get(ha7Var);
        ib7 ib7Var = (ib7) ((WeakReference) this.d).get();
        if (tx2Var == null || !tx2Var.e.a(i) || ib7Var == null) {
            return false;
        }
        ib7Var.t();
        return ib7Var.t.q().a(i);
    }

    @Override // eq8
    public final boolean f() {
        return true;
    }

    public final boolean f0(ha7 ha7Var, int i) {
        I0();
        tx2 tx2Var = (tx2) ((ru) this.c).get(ha7Var);
        if (tx2Var != null) {
            esa esaVar = tx2Var.d;
            esaVar.getClass();
            alf.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = esaVar.a.iterator();
            while (it.hasNext()) {
                if (((dsa) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // zn6
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        vn6 vn6Var = (vn6) this.c;
        if (vn6Var != null) {
            int i = vn6Var.a;
            IOException iOException2 = vn6Var.e;
            if (iOException2 != null && vn6Var.f > i) {
                throw iOException2;
            }
        }
    }

    public final boolean g0(ha7 ha7Var, dsa dsaVar) {
        I0();
        tx2 tx2Var = (tx2) ((ru) this.c).get(ha7Var);
        if (tx2Var == null) {
            return false;
        }
        n16 n16Var = tx2Var.d.a;
        dsaVar.getClass();
        return n16Var.contains(dsaVar) || ur2.i(dsaVar.b);
    }

    @Override // lrb
    public final void h(ArrayList arrayList) {
        switch (this.a) {
            case 14:
                pf1 pf1Var = (pf1) this.c;
                if (pf1Var.getParent() != null) {
                    pf1Var.setSegments(arrayList);
                    break;
                } else {
                    ((kf1) this.d).b.u();
                    break;
                }
            default:
                ub2 ub2Var = (ub2) this.b;
                View view = ub2Var.a;
                if (ub2Var.c == ((qrb[]) this.c)[0]) {
                    ub2Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public final void i(ha7 ha7Var, int i, sx2 sx2Var) {
        I0();
        tx2 tx2Var = (tx2) ((ru) this.c).get(ha7Var);
        if (tx2Var != null) {
            ax8 ax8Var = tx2Var.g;
            ax8Var.getClass();
            zw8 zw8Var = new zw8(ax8Var);
            zw8Var.a.b(i);
            tx2Var.g = zw8Var.b();
            tx2Var.c.add(sx2Var);
        }
    }

    public final void j(gm2 gm2Var) {
        if (((dm2) this.b) == null) {
            this.b = new dm2();
        }
        for (int i = 0; i < gm2Var.a.size(); i++) {
            dm2 dm2Var = (dm2) this.b;
            fm2 d = gm2Var.d(i);
            dm2Var.h.put(d.d, d);
            dm2Var.g();
        }
    }

    public final void k(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((eg9) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : U(i);
        ((pl2) this.c).G(childCount, z);
        if (z) {
            a0(view);
        }
        recyclerView.addView(view, childCount);
        vp9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        zo9 zo9Var = recyclerView.x;
        if (zo9Var != null && X != null) {
            zo9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ip9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void l(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((eg9) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : U(i);
        ((pl2) this.c).G(childCount, z);
        if (z) {
            a0(view);
        }
        vp9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void l0(xn6 xn6Var) {
        hr9 hr9Var = (hr9) this.b;
        vn6 vn6Var = (vn6) this.c;
        if (vn6Var != null) {
            vn6Var.a(true);
        }
        if (xn6Var != null) {
            hr9Var.execute(new z04(xn6Var, (byte) 24));
        }
        ff5 ff5Var = hr9Var.b;
        hr9Var.a.shutdown();
    }

    @Override // s95
    public final synchronized void m() {
        ((dy6) this.c).x();
    }

    public final void m0() {
        RecyclerView recyclerView;
        int i;
        ((pl2) this.c).I();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((eg9) this.b).b;
            if (size < 0) {
                break;
            }
            vp9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = m4d.a;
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

    public final void n0(ha7 ha7Var) {
        ArrayList arrayList;
        I0();
        tx2 tx2Var = (tx2) ((ru) this.c).remove(ha7Var);
        if (tx2Var != null) {
            ((ru) this.b).remove(tx2Var.a);
            s11 s11Var = tx2Var.b;
            synchronized (s11Var.c) {
                s11Var.b = true;
                arrayList = new ArrayList(((ru) s11Var.d).values());
                ((ru) s11Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ara) obj).o();
            }
            ib7 ib7Var = (ib7) ((WeakReference) this.d).get();
            if (ib7Var == null || ib7Var.i()) {
                return;
            }
            ayc.c0(ib7Var.l, new qx2(ib7Var, ha7Var, b));
        }
    }

    public final nd0 o() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((v39) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new nd0((String) this.b, (byte[]) this.c, (v39) this.d);
        }
        w5c.h("Missing required properties:".concat(str));
        return null;
    }

    public final void o0(gm2 gm2Var) {
        if (((dm2) this.b) != null) {
            for (int i = 0; i < gm2Var.a.size(); i++) {
                dm2 dm2Var = (dm2) this.b;
                dm2Var.h.remove(gm2Var.d(i).d);
                dm2Var.g();
            }
        }
    }

    public final void p() {
        vn6 vn6Var = (vn6) this.c;
        vn6Var.getClass();
        vn6Var.a(false);
    }

    public final void q0(boolean z) {
        ((oa7) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw yz6.j(it);
        }
    }

    public final void r0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            uod.j("Null backendName");
        }
    }

    public final void s0(na7 na7Var, Handler handler) {
        oa7 oa7Var = (oa7) this.b;
        if (na7Var == null) {
            oa7Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        oa7Var.d(na7Var, handler);
    }

    public final void t(int i) {
        vp9 X;
        int U = U(i);
        ((pl2) this.c).H(U);
        RecyclerView recyclerView = (RecyclerView) ((eg9) this.b).b;
        View childAt = recyclerView.getChildAt(U);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        recyclerView.detachViewFromParent(U);
    }

    public final void t0(am2 am2Var) {
        gm2 gm2Var;
        gm2 gm2Var2 = (gm2) this.c;
        if (gm2Var2 != null && ((am2) this.d) == null && am2Var != null) {
            j(gm2Var2);
        }
        if (((am2) this.d) != null && (gm2Var = (gm2) this.c) != null && am2Var == null) {
            o0(gm2Var);
        }
        am2 am2Var2 = (am2) this.d;
        if (am2Var2 != null) {
            lr9 lr9Var = am2Var2.a;
            zkf.e("Must be called from the main thread.");
            lr9Var.i.remove(am2Var2);
        }
        if (am2Var != null) {
            am2Var.a.p(am2Var);
            gm2 gm2Var3 = (gm2) this.c;
            if (gm2Var3 != null) {
                am2Var.d = gm2Var3;
                am2Var.g = 0;
                am2Var.h = 0;
                am2Var.p();
            }
        }
        this.d = am2Var;
    }

    public final String toString() {
        switch (this.a) {
            case 25:
                return ((pl2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override // u42
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    public final void u0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        oa7 oa7Var = (oa7) this.b;
        oa7Var.h = mediaMetadataCompat;
        MediaSession mediaSession = oa7Var.a;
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

    public final void v(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (g26.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    x((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new su2(e2);
            }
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
    public final void v0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            oa7 r8 = (oa7) r8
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
            vw5 r2 = (vw5) r2     // Catch: java.lang.Throwable -> L8b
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
            android.media.session.PlaybackState$Builder r1 = pw8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            pw8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            pw8.u(r1, r2)
            long r2 = r9.e
            pw8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            pw8.v(r1, r0)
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
            android.media.session.PlaybackState$CustomAction$Builder r5 = pw8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            pw8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = pw8.b(r5)
        L71:
            pw8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            pw8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            qw8.b(r1, r0)
            android.media.session.PlaybackState r0 = pw8.c(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: bb7.v0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    @Override // lrb
    public final void w(long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                ((lf1) this.b).h(j, j2, z);
                break;
        }
    }

    public final void w0(ArrayList arrayList) {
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
                    wo6.j("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", yz6.l(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        oa7 oa7Var = (oa7) this.b;
        MediaSession mediaSession = oa7Var.a;
        oa7Var.g = arrayList;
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
                queueItem = xa7.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final Object x(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (iqf.b()) {
            try {
                iqf.a(cls.getSimpleName());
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
                g26 g26Var = (g26) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = g26Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            x(cls2, hashSet);
                        }
                    }
                }
                obj = g26Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new su2(th);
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
    public final void x0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            oa7 r3 = (oa7) r3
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
            vw5 r2 = (vw5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: bb7.x0(int):void");
    }

    @Override // am9
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        yx1 yx1Var = (yx1) this.d;
        di0 S6 = yx1Var.S6(((fi7) this.b).i1(), true);
        qm9 qm9Var = S6 instanceof eg2 ? ((eg2) S6).R : S6 instanceof fo1 ? ((fo1) S6).d0 : null;
        if ((qm9Var != null ? qm9Var.k(pm9Var) : null) != null) {
            f3 = (r5.A / 2.0f) + qm9Var.c + r5.x;
            f2 = (r5.z / 2.0f) + qm9Var.b + r5.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        yx1Var.Db(S6, (fi7) this.b, (bm9) this.c, view, f2, f3, pm9Var, false, (pm9Var == null || !pm9Var.a) ? z : true, z2, false);
    }

    @Override // am9
    public final boolean z() {
        return true;
    }

    @Override // am9
    public final void M() {
    }

    @Override // u42
    public final void h0() {
    }

    @Override // u42
    public final void k0() {
    }

    @Override // eq8
    public final void n() {
    }

    @Override // u42
    public final void B0(TLRPC.User user) {
    }

    @Override // eq8
    public final void s(Editable editable) {
    }

    @Override // u42
    public final void y0(Object obj) {
    }

    private final void i0(long j, long j2, boolean z) {
    }

    public /* synthetic */ bb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ bb7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ bb7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public bb7(CastDevice castDevice, gag gagVar) {
        this.a = (byte) 17;
        zkf.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = gagVar;
    }

    public bb7(um0 um0Var) {
        this.a = (byte) 9;
        om0 om0Var = new om0();
        om0Var.c = true;
        this.b = om0Var;
        this.c = um0Var;
    }

    public bb7(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new g53(executorService);
        this.c = new g53(executorService);
        Tasks.forResult(null);
        this.d = new g53(executorService2);
    }

    public bb7(xv6 xv6Var) {
        this.a = (byte) 4;
        this.b = xv6Var;
        this.c = w;
        this.d = new int[32];
    }

    public bb7(eg9 eg9Var) {
        this.a = (byte) 25;
        this.b = eg9Var;
        this.c = new pl2((byte) 0);
        this.d = new ArrayList();
    }

    public bb7(am4 am4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = am4Var;
    }

    public bb7(n95 n95Var, t95 t95Var, t95 t95Var2, a1d a1dVar) {
        this.a = (byte) 19;
        alf.h(t95Var != t95Var2, "Creating a self loop in the chain: %s", t95Var);
        this.b = t95Var;
        this.c = new dy6(n95Var, t95Var2, a1dVar);
        this.d = a1dVar;
    }

    public bb7(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public bb7(ib7 ib7Var) {
        this.a = (byte) 29;
        this.b = new ru(0);
        this.c = new ru(0);
        this.d = new WeakReference(ib7Var);
    }

    public bb7(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public bb7(byte[] bArr, dl6 dl6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = dl6Var;
    }

    public bb7(a77 a77Var, dl6 dl6Var) {
        this.a = (byte) 12;
        this.b = a77Var.k;
        this.c = a77Var.n;
        this.d = dl6Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bb7(String str) {
        this((Object) new hr9(Executors.newSingleThreadExecutor(new kw2(r4, (byte) 1)), new ff5((byte) 27)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = ayc.a;
    }

    public bb7(qb5 qb5Var) {
        this.a = (byte) 6;
        this.b = qb5Var;
        this.c = Choreographer.getInstance();
        this.d = new pp(this, (byte) 0);
    }

    public bb7(g72 g72Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 22;
        this.c = g72Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ bb7(byte b) {
        this.a = b;
    }

    @Override // u42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // am9
    public final void H(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
