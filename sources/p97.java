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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class p97 implements qm6, x32, kpb, do2, i85, j85, gk9, qo8 {
    public static int e;
    public static volatile p97 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final o23 n = new o23(0);
    public static final wa r = new wa(29);
    public static final f43 s = new f43();
    public static final byte[] w = new byte[0];
    public static final lm6 x = new lm6(0, -9223372036854775807L);
    public static final lm6 y = new lm6(2, -9223372036854775807L);
    public static final lm6 H = new lm6(3, -9223372036854775807L);

    public p97(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        c97 c97Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            nn6.k("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            nn6.k("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = mzb.b;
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
            c97Var = new i97(context, str);
            this.b = c97Var;
        } else if (i2 >= 28) {
            c97Var = new g97(context, str);
            this.b = c97Var;
        } else {
            c97Var = new c97(context, str);
            this.b = c97Var;
        }
        c97 c97Var2 = c97Var;
        q0(new z87((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        c97Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new bb4(context, c97Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void B(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(p97.class.getClassLoader());
        }
    }

    public static Bundle E0(Bundle bundle) {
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

    public static p97 T(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new p97(context);
                }
            }
        }
        return f;
    }

    public static void h0(wk4 wk4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            wk4Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    public static void m0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static final void s() {
        if (((Boolean) new e43(0, s, f43.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void v() {
        if (((Boolean) new e43(0, s, f43.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // gk9
    public final boolean A() {
        return true;
    }

    public final void A0(nm6 nm6Var, km6 km6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        mm6 mm6Var = new mm6(this, myLooper, nm6Var, km6Var, i, SystemClock.elapsedRealtime());
        nif.q(((mm6) this.c) == null);
        this.c = mm6Var;
        mm6Var.b();
    }

    public final FileOutputStream B0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            m0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                wg.e(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public final void C(qw2 qw2Var) {
        uj6 uj6Var;
        w97 w97Var = (w97) ((WeakReference) this.d).get();
        if (w97Var == null) {
            return;
        }
        H0();
        do {
            pw2 pw2Var = (pw2) qw2Var.c.poll();
            if (pw2Var == null) {
                qw2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            Q(qw2Var.a);
            atomicReference.set(pw2Var.run());
            uj6Var = (uj6) atomicReference.get();
        } while (uj6Var.isDone());
        uj6Var.b(new hq1(this, w97Var, qw2Var, (byte) 24), bu3.a);
    }

    public final void D(final v87 v87Var) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            final nv8 nv8Var = qw2Var.g;
            qw2Var.g = nv8.b;
            qw2Var.c.add(new pw2(v87Var, nv8Var) { // from class: ow2
                public final /* synthetic */ v87 b;

                @Override // pw2
                public final uj6 run() {
                    w97 w97Var = (w97) ((WeakReference) p97.this.d).get();
                    if (w97Var != null) {
                        w97Var.n(this.b);
                    }
                    return jz5.b;
                }
            });
            if (qw2Var.f) {
                return;
            }
            qw2Var.f = true;
            C(qw2Var);
        }
    }

    public final void D0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            kf8 kf8Var = (kf8) this.b;
            co9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) kf8Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = c2d.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    @Override // gk9
    public final boolean E() {
        return false;
    }

    @Override // x32
    public final boolean F() {
        return false;
    }

    public final void F0(boolean z, float f2) {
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

    @Override // i85
    public final synchronized void G() {
        ((sw6) this.c).G();
    }

    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ptb ptbVar;
        String str = (String) this.c;
        ht0 ht0Var = (ht0) this.d;
        long j3 = ht0Var.d;
        d42 d42Var = (d42) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof p07) {
                aqb l = aqb.l((p07) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                qtb D = qtb.D(ht0Var.a.getParentActivity(), ht0Var.b);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (ep7.s1(i4).x2()) {
                        i5.b(i4);
                    } else {
                        D.z0 = j3;
                        D.A0 = str;
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (ptbVar = D.n) != null && ptbVar.getParent() == null) {
                            cm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.S1 = l.K ? 1 : 0;
                        D.w0.g = false;
                        D.N = false;
                        float M = cm.M(100.0f);
                        Point point = cm.q;
                        rectF.set(0.0f, M, point.x, cm.M(100.0f) + point.y);
                        D.K = cm.M(8.0f);
                        D.r.c();
                        etb etbVar = D.l0;
                        boolean z5 = D.N;
                        etbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        cm.h2(D.b);
                        aqb aqbVar = D.O1;
                        if (aqbVar != null) {
                            D.g1.setText(aqbVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.f1.b(false, false);
                        D.f1.b(true, true);
                        D.e(1.0f, true, new zrb(D, (byte) 26));
                        D.b();
                    }
                }
                cm.g3(new us0(d42Var, b), 400L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (((r10 == null || r10.isRecycled()) ? 0 : r10.getGenerationId()) != r0.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(Bitmap bitmap) {
        Object obj;
        int averageBitmapColor;
        ol0 ol0Var = (ol0) this.b;
        long j = 0;
        if (!ol0Var.c) {
            WeakReference weakReference = ol0Var.a;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        switch (((nhc) this.c).a) {
            case 23:
                if (bitmap != null && !bitmap.isRecycled()) {
                    Bitmap E = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                    E.setHasAlpha(false);
                    obj = E;
                    break;
                } else {
                    obj = null;
                    break;
                }
            case 24:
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
        ol0Var.a = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        ol0Var.b = j;
        ol0Var.c = false;
        return this.d;
    }

    public final void H0() {
        w97 w97Var = (w97) ((WeakReference) this.d).get();
        if (w97Var != null) {
            nif.q(Looper.myLooper() == w97Var.l.getLooper());
        }
    }

    public ml0 I() {
        int[] iArr;
        nu6 nu6Var = (nu6) this.b;
        int i = nu6Var.a;
        int i2 = nu6Var.b;
        ml0 ml0Var = new ml0(i, i2);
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
            byte[] b = nu6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            throw d18.a();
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
        byte[] a = nu6Var.a();
        for (int i25 = 0; i25 < i2; i25++) {
            int i26 = i25 * i;
            for (int i27 = 0; i27 < i; i27++) {
                if ((a[i26 + i27] & 255) < i24) {
                    ml0Var.c(i27, i25);
                }
            }
        }
        return ml0Var;
    }

    @Override // qo8
    public final void J() {
        ((j62) this.c).i0.D();
    }

    @Override // x32
    public final boolean J0() {
        return true;
    }

    public final View L(int i) {
        return ((RecyclerView) ((kf8) this.b).b).getChildAt(U(i));
    }

    public final int M() {
        return ((RecyclerView) ((kf8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    @Override // qo8
    public final void N(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        j62 j62Var = (j62) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        d42 d42Var = j62Var.d;
        if (hashMap.isEmpty() || j62Var.i0 == null || j62Var.c0) {
            return;
        }
        j62Var.c0 = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            moa moaVar = new moa();
            arrayList2.add(moaVar);
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                String str = p07Var.h;
                if (str != null) {
                    moaVar.c = str;
                } else {
                    moaVar.c = p07Var.I;
                }
                moaVar.e = p07Var.c;
                moaVar.f = p07Var.g;
                moaVar.k = p07Var.s;
                moaVar.o = p07Var.b;
                CharSequence charSequence = p07Var.a;
                moaVar.d = charSequence != null ? charSequence.toString() : null;
                moaVar.i = p07Var.n;
                moaVar.j = p07Var.r;
                moaVar.h = p07Var.x;
            }
        }
        ek.X(d42Var.Q2, d42Var.j0(), arrayList2.size() + d42Var.e0(), new v52(j62Var, arrayList2, z2, i, (byte) 0));
    }

    @Override // i85
    public final synchronized void O0() {
        ((sw6) this.c).O0();
        pyc pycVar = (pyc) this.d;
        k85 k85Var = (k85) this.b;
        Objects.requireNonNull(k85Var);
        pycVar.f(new ng1(k85Var, (byte) 0), true);
    }

    public final uz5 P() {
        H0();
        return uz5.q(((rt) this.b).values());
    }

    public final v87 Q(Object obj) {
        H0();
        return (v87) ((rt) this.b).get(obj);
    }

    public final long R() {
        tf3 tf3Var = (tf3) this.d;
        if (tf3Var != null) {
            return tf3Var.d;
        }
        return -1L;
    }

    @Override // gk9
    public final boolean S() {
        return false;
    }

    public final int U(int i) {
        mk2 mk2Var = (mk2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((kf8) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int z = i - (i2 - mk2Var.z(i2));
            if (z == 0) {
                while (mk2Var.F(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += z;
        }
        return -1;
    }

    public final s01 V(v87 v87Var) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            return qw2Var.b;
        }
        return null;
    }

    public final View W(int i) {
        return ((RecyclerView) ((kf8) this.b).b).getChildAt(i);
    }

    public final int X() {
        return ((RecyclerView) ((kf8) this.b).b).getChildCount();
    }

    public final boolean Y() {
        return ((IOException) this.d) != null;
    }

    public final void Z(View view) {
        ((ArrayList) this.d).add(view);
        kf8 kf8Var = (kf8) this.b;
        co9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) kf8Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = c2d.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
            } else {
                WeakHashMap weakHashMap2 = c2d.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    @Override // j85
    public final synchronized void Z0(l85 l85Var, long j) {
        ((sw6) this.c).v(l85Var, j);
    }

    @Override // do2
    public final we3 a(ew4 ew4Var, LogSessionId logSessionId) {
        we3 a = ((pf3) this.b).a(ew4Var, logSessionId);
        this.c = a.c();
        return a;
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
    public final void a0(ab3 ab3Var, Uri uri, Map map, long j, long j2, cc9 cc9Var) {
        pe4 pe4Var;
        tf3 tf3Var = new tf3(ab3Var, j, j2);
        this.d = tf3Var;
        if (((pe4) this.c) != null) {
            return;
        }
        pe4[] e2 = ((se4) this.b).e(uri, map);
        int length = e2.length;
        xu4 xu4Var = uz5.b;
        sje.b(length, "expectedSize");
        sz5 sz5Var = new sz5(length);
        boolean z = true;
        byte b = 0;
        if (e2.length == 1) {
            pe4Var = e2[0];
            this.c = pe4Var;
        } else {
            int length2 = e2.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                pe4 pe4Var2 = e2[i];
                try {
                } catch (EOFException unused) {
                    if (((pe4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((pe4) this.c) == null && tf3Var.d != j) {
                        z = false;
                    }
                    nif.q(z);
                    tf3Var.f = 0;
                    throw th;
                }
                if (pe4Var2.c(tf3Var)) {
                    this.c = pe4Var2;
                    tf3Var.f = 0;
                    break;
                }
                sz5Var.d(pe4Var2.e());
                if (((pe4) this.c) == null) {
                }
                boolean z2 = true;
                nif.q(z2);
                tf3Var.f = 0;
                i++;
            }
            pe4 pe4Var3 = (pe4) this.c;
            if (pe4Var3 == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                ix2 ix2Var = new ix2(", ", (byte) 1);
                Iterator it = pef.b(uz5.r(e2), new p51(b)).iterator();
                StringBuilder sb2 = new StringBuilder();
                ix2Var.a(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String sb3 = sb.toString();
                uri.getClass();
                throw new btc(sb3, sz5Var.g());
            }
            pe4Var = pe4Var3;
        }
        pe4Var.f(cc9Var);
    }

    @Override // do2
    public final boolean b() {
        return ((pf3) this.b).b();
    }

    public final boolean b0(v87 v87Var) {
        H0();
        return ((rt) this.c).get(v87Var) != null;
    }

    @Override // do2
    public final boolean c() {
        return false;
    }

    public final boolean c0() {
        return ((mm6) this.c) != null;
    }

    @Override // do2
    public final we3 d(ew4 ew4Var, LogSessionId logSessionId) {
        we3 d = ((pf3) this.b).d(ew4Var, logSessionId);
        this.d = d.c();
        return d;
    }

    public final boolean d0(v87 v87Var, int i) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        w97 w97Var = (w97) ((WeakReference) this.d).get();
        if (qw2Var == null || !qw2Var.e.a(i) || w97Var == null) {
            return false;
        }
        w97Var.t();
        return w97Var.t.q().a(i);
    }

    public final void e(Object obj, v87 v87Var, nqa nqaVar, nv8 nv8Var) {
        rt rtVar = (rt) this.c;
        H0();
        v87 Q = Q(obj);
        if (Q != null) {
            qw2 qw2Var = (qw2) rtVar.get(Q);
            qw2Var.getClass();
            qw2Var.d = nqaVar;
            qw2Var.e = nv8Var;
            return;
        }
        ((rt) this.b).put(obj, v87Var);
        uac uacVar = uac.a;
        ykc ykcVar = ykc.b;
        w97 w97Var = (w97) ((WeakReference) this.d).get();
        if (w97Var != null) {
            w97Var.t();
            cw8 cw8Var = w97Var.t;
            uacVar = cw8Var.T0();
            if (cw8Var.m0(30)) {
                ykcVar = cw8Var.f0();
            }
        }
        rtVar.put(v87Var, new qw2(obj, new s01((byte) 3), nqaVar, nv8Var, uacVar, ykcVar));
    }

    public final boolean e0(v87 v87Var, int i) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            nqa nqaVar = qw2Var.d;
            nqaVar.getClass();
            nif.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = nqaVar.a.iterator();
            while (it.hasNext()) {
                if (((mqa) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qo8
    public final boolean f() {
        return true;
    }

    public final boolean f0(v87 v87Var, mqa mqaVar) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var == null) {
            return false;
        }
        g06 g06Var = qw2Var.d.a;
        mqaVar.getClass();
        return g06Var.contains(mqaVar) || rq2.i(mqaVar.b);
    }

    @Override // qm6
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        mm6 mm6Var = (mm6) this.c;
        if (mm6Var != null) {
            int i = mm6Var.a;
            IOException iOException2 = mm6Var.e;
            if (iOException2 != null && mm6Var.f > i) {
                throw iOException2;
            }
        }
    }

    @Override // i85
    public final void g0(l85 l85Var) {
        ((pyc) this.d).f(new mg1(this, l85Var, (byte) 0), true);
    }

    @Override // j85
    public final synchronized void h() {
        ((sw6) this.c).x();
    }

    public final void i(v87 v87Var, int i, pw2 pw2Var) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            nv8 nv8Var = qw2Var.g;
            nv8Var.getClass();
            mv8 mv8Var = new mv8(nv8Var);
            mv8Var.a.b(i);
            qw2Var.g = mv8Var.b();
            qw2Var.c.add(pw2Var);
        }
    }

    public final void i0(om6 om6Var) {
        pp9 pp9Var = (pp9) this.b;
        mm6 mm6Var = (mm6) this.c;
        if (mm6Var != null) {
            mm6Var.a(true);
        }
        if (om6Var != null) {
            pp9Var.execute(new rz3(om6Var, (byte) 24));
        }
        wd5 wd5Var = pp9Var.b;
        pp9Var.a.shutdown();
    }

    public final void j(dl2 dl2Var) {
        if (((al2) this.b) == null) {
            this.b = new al2();
        }
        for (int i = 0; i < dl2Var.a.size(); i++) {
            al2 al2Var = (al2) this.b;
            cl2 b = dl2Var.b(i);
            al2Var.h.put(b.d, b);
            al2Var.g();
        }
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((mk2) this.c).I();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((kf8) this.b).b;
            if (size < 0) {
                break;
            }
            co9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = c2d.a;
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

    public final void k(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((kf8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : U(i);
        ((mk2) this.c).G(childCount, z);
        if (z) {
            Z(view);
        }
        recyclerView.addView(view, childCount);
        co9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        gn9 gn9Var = recyclerView.x;
        if (gn9Var != null && X != null) {
            gn9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pn9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void k0(v87 v87Var) {
        ArrayList arrayList;
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).remove(v87Var);
        if (qw2Var != null) {
            ((rt) this.b).remove(qw2Var.a);
            s01 s01Var = qw2Var.b;
            synchronized (s01Var.c) {
                s01Var.b = true;
                arrayList = new ArrayList(((rt) s01Var.d).values());
                ((rt) s01Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jpa) obj).o();
            }
            w97 w97Var = (w97) ((WeakReference) this.d).get();
            if (w97Var == null || w97Var.i()) {
                return;
            }
            ovc.c0(w97Var.l, new nw2(w97Var, v87Var, b));
        }
    }

    public final void l(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((kf8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : U(i);
        ((mk2) this.c).G(childCount, z);
        if (z) {
            Z(view);
        }
        co9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void l0(dl2 dl2Var) {
        if (((al2) this.b) != null) {
            for (int i = 0; i < dl2Var.a.size(); i++) {
                al2 al2Var = (al2) this.b;
                al2Var.h.remove(dl2Var.b(i).d);
                al2Var.g();
            }
        }
    }

    @Override // kpb
    public final void m(ArrayList arrayList) {
        pe1 pe1Var = (pe1) this.c;
        if (pe1Var.getParent() == null) {
            ((ke1) this.d).b.r();
        } else {
            pe1Var.setSegments(arrayList);
        }
    }

    public final nc0 n() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((i29) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new nc0((String) this.b, (byte[]) this.c, (i29) this.d);
        }
        wzb.b("Missing required properties:".concat(str));
        return null;
    }

    public final void o() {
        mm6 mm6Var = (mm6) this.c;
        mm6Var.getClass();
        mm6Var.a(false);
    }

    public final void o0(boolean z) {
        ((c97) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw ny6.j(it);
        }
    }

    @Override // kpb
    public final void p(long j, long j2, boolean z) {
        ((le1) this.b).i(j, j2, z);
    }

    public final void p0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            ild.c("Null backendName");
        }
    }

    public final void q0(b97 b97Var, Handler handler) {
        c97 c97Var = (c97) this.b;
        if (b97Var == null) {
            c97Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        c97Var.d(b97Var, handler);
    }

    @Override // kpb
    public final void r() {
        ke1 ke1Var = (ke1) this.d;
        je1 je1Var = ke1Var.a;
        le1 le1Var = ke1Var.c;
        if (le1Var != null) {
            le1Var.e();
            ke1Var.c = null;
        }
        pe1 pe1Var = (pe1) this.c;
        if (pe1Var.getParent() != null) {
            je1Var.w0(pe1Var);
        }
        new d51(je1Var.u(), je1Var.z()).Q(R.raw.error, 36, on6.M0(2131744230, null)).k(true);
    }

    public final void r0(xk2 xk2Var) {
        dl2 dl2Var;
        dl2 dl2Var2 = (dl2) this.c;
        if (dl2Var2 != null && ((xk2) this.d) == null && xk2Var != null) {
            j(dl2Var2);
        }
        if (((xk2) this.d) != null && (dl2Var = (dl2) this.c) != null && xk2Var == null) {
            l0(dl2Var);
        }
        xk2 xk2Var2 = (xk2) this.d;
        if (xk2Var2 != null) {
            tp9 tp9Var = xk2Var2.a;
            mif.e("Must be called from the main thread.");
            tp9Var.i.remove(xk2Var2);
        }
        if (xk2Var != null) {
            xk2Var.a.p(xk2Var);
            dl2 dl2Var3 = (dl2) this.c;
            if (dl2Var3 != null) {
                xk2Var.d = dl2Var3;
                xk2Var.g = 0;
                xk2Var.h = 0;
                xk2Var.p();
            }
        }
        this.d = xk2Var;
    }

    public final void t0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        c97 c97Var = (c97) this.b;
        c97Var.h = mediaMetadataCompat;
        MediaSession mediaSession = c97Var.a;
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
            case 24:
                return ((mk2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override // x32
    public final void u(o1 o1Var) {
        o1Var.run();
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
            c97 r8 = (c97) r8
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
            ov5 r2 = (ov5) r2     // Catch: java.lang.Throwable -> L8b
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
            android.media.session.PlaybackState$Builder r1 = cv8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            cv8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            cv8.u(r1, r2)
            long r2 = r9.e
            cv8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            cv8.v(r1, r0)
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
            android.media.session.PlaybackState$CustomAction$Builder r5 = cv8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            cv8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = cv8.b(r5)
        L71:
            cv8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            cv8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            dv8.b(r1, r0)
            android.media.session.PlaybackState r0 = cv8.c(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: p97.u0(android.support.v4.media.session.PlaybackStateCompat):void");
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
                    nn6.k("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", ny6.l(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        c97 c97Var = (c97) this.b;
        MediaSession mediaSession = c97Var.a;
        c97Var.g = arrayList;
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
                queueItem = l97.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void w(int i) {
        co9 X;
        int U = U(i);
        ((mk2) this.c).H(U);
        RecyclerView recyclerView = (RecyclerView) ((kf8) this.b).b;
        View childAt = recyclerView.getChildAt(U);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        recyclerView.detachViewFromParent(U);
    }

    public final void x(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (z06.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    y((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new pt2(e2);
            }
        }
    }

    public final Object y(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (vnf.b()) {
            try {
                vnf.a(cls.getSimpleName());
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
                z06 z06Var = (z06) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = z06Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            y(cls2, hashSet);
                        }
                    }
                }
                obj = z06Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new pt2(th);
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
    public final void y0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            c97 r3 = (c97) r3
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
            ov5 r2 = (ov5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: p97.y0(int):void");
    }

    @Override // gk9
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        zw1 zw1Var = (zw1) this.d;
        ch0 R6 = zw1Var.R6(((ug7) this.b).f1(), true);
        wk9 wk9Var = R6 instanceof bf2 ? ((bf2) R6).R : R6 instanceof hn1 ? ((hn1) R6).d0 : null;
        if ((wk9Var != null ? wk9Var.k(vk9Var) : null) != null) {
            f3 = (r5.A / 2.0f) + wk9Var.c + r5.x;
            f2 = (r5.z / 2.0f) + wk9Var.b + r5.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        zw1Var.Ab(R6, (ug7) this.b, (hk9) this.c, view, f2, f3, vk9Var, false, (vk9Var == null || !vk9Var.a) ? z : true, z2, false);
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
    public final void z0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            c97 r3 = (c97) r3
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
            ov5 r2 = (ov5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: p97.z0(int):void");
    }

    @Override // gk9
    public final void O() {
    }

    @Override // x32
    public final void n0() {
    }

    @Override // qo8
    public final void q() {
    }

    @Override // x32
    public final void s0() {
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
    }

    @Override // qo8
    public final void t(Editable editable) {
    }

    @Override // x32
    public final void w0(Object obj) {
    }

    public /* synthetic */ p97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ p97(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ p97(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public p97(CastDevice castDevice, u7g u7gVar) {
        this.a = (byte) 17;
        mif.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = u7gVar;
    }

    public p97(nhc nhcVar) {
        this.a = (byte) 9;
        ol0 ol0Var = new ol0();
        ol0Var.c = true;
        this.b = ol0Var;
        this.c = nhcVar;
    }

    public p97(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new d43(executorService);
        this.c = new d43(executorService);
        Tasks.forResult(null);
        this.d = new d43(executorService2);
    }

    public p97(nu6 nu6Var) {
        this.a = (byte) 4;
        this.b = nu6Var;
        this.c = w;
        this.d = new int[32];
    }

    public p97(kf8 kf8Var) {
        this.a = (byte) 24;
        this.b = kf8Var;
        this.c = new mk2((byte) 0);
        this.d = new ArrayList();
    }

    public p97(wk4 wk4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = wk4Var;
    }

    public p97(e85 e85Var, k85 k85Var, k85 k85Var2, pyc pycVar) {
        this.a = (byte) 19;
        nif.h(k85Var != k85Var2, "Creating a self loop in the chain: %s", k85Var);
        this.b = k85Var;
        this.c = new sw6(e85Var, k85Var2, pycVar);
        this.d = pycVar;
    }

    public p97(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public p97(w97 w97Var) {
        this.a = (byte) 28;
        this.b = new rt(0);
        this.c = new rt(0);
        this.d = new WeakReference(w97Var);
    }

    public p97(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public p97(byte[] bArr, uj6 uj6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = uj6Var;
    }

    public p97(o57 o57Var, uj6 uj6Var) {
        this.a = (byte) 12;
        this.b = o57Var.k;
        this.c = o57Var.n;
        this.d = uj6Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p97(String str) {
        this((Object) new pp9(Executors.newSingleThreadExecutor(new hv2(r4, (byte) 1)), new wd5((byte) 27)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = ovc.a;
    }

    public p97(ha5 ha5Var) {
        this.a = (byte) 6;
        this.b = ha5Var;
        this.c = Choreographer.getInstance();
        this.d = new po(this, (byte) 0);
    }

    public p97(j62 j62Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 22;
        this.c = j62Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ p97(byte b) {
        this.a = b;
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
