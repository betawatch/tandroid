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
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class v37 implements jh6, v22, nhb, id9, xh8 {
    public static int e;
    public static volatile v37 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final j13 n = new j13(0);
    public static final wa r = new wa(29);
    public static final a33 s = new a33();
    public static final byte[] w = new byte[0];
    public static final eh6 x = new eh6(0, -9223372036854775807L);
    public static final eh6 y = new eh6(2, -9223372036854775807L);
    public static final eh6 E = new eh6(3, -9223372036854775807L);

    public v37(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        i37 i37Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            gi6.j("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            gi6.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = erb.b;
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
            i37Var = new o37(context, str);
            this.b = i37Var;
        } else if (i2 >= 28) {
            i37Var = new m37(context, str);
            this.b = i37Var;
        } else {
            i37Var = new i37(context, str);
            this.b = i37Var;
        }
        i37 i37Var2 = i37Var;
        l0(new f37((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        i37Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new xt4(context, i37Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void D(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(v37.class.getClassLoader());
        }
    }

    public static v37 O(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new v37(context);
                }
            }
        }
        return f;
    }

    public static void c0(gh4 gh4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            gh4Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    public static void i0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static final void v() {
        if (((Boolean) new z23(0, s, a33.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void w() {
        if (((Boolean) new z23(0, s, a33.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static Bundle w0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        D(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static sd3 x(cz6 cz6Var) {
        vl4 vl4Var = new vl4((byte) 5);
        vl4Var.d = null;
        Uri uri = cz6Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = cz6Var.f;
        vl4 vl4Var2 = new vl4();
        k7f.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        vl4Var2.b = vl4Var;
        vl4Var2.c = uri2;
        vl4Var2.a = z;
        vl4Var2.d = new HashMap();
        cv5 cv5Var = cz6Var.c;
        kv5 kv5Var = cv5Var.a;
        if (kv5Var == null) {
            kv5Var = cv5Var.c();
            cv5Var.a = kv5Var;
        }
        bkc it = kv5Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) vl4Var2.d)) {
                ((HashMap) vl4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = a71.a;
        yhf yhfVar = new yhf((byte) 17);
        UUID uuid = cz6Var.a;
        uuid.getClass();
        boolean z2 = cz6Var.d;
        boolean z3 = cz6Var.e;
        int[] e2 = f1f.e(cz6Var.g);
        int length = e2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = e2[i2];
            k7f.f(i3 == 2 || i3 == 1);
        }
        sd3 sd3Var = new sd3(uuid, vl4Var2, hashMap, z2, (int[]) e2.clone(), z3, yhfVar);
        byte[] bArr = cz6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        k7f.p(sd3Var.x.isEmpty());
        sd3Var.L = copyOf;
        return sd3Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    public final void B(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (bw5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new ks2(e2);
            }
        }
    }

    public final Object C(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (wcf.b()) {
            try {
                wcf.a(cls.getSimpleName());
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
                bw5 bw5Var = (bw5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = bw5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            C(cls2, hashSet);
                        }
                    }
                }
                obj = bw5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new ks2(th);
            }
        }
        return obj;
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        tlb tlbVar;
        String str = (String) this.c;
        ts0 ts0Var = (ts0) this.d;
        long j3 = ts0Var.d;
        b32 b32Var = (b32) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof tu6) {
                dib l = dib.l((tu6) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                ulb D = ulb.D(ts0Var.a.getParentActivity(), ts0Var.b);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (lj7.s1(i4).x2()) {
                        i5.b(i4);
                    } else {
                        D.w0 = j3;
                        D.x0 = str;
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (tlbVar = D.n) != null && tlbVar.getParent() == null) {
                            bm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.P1 = l.K ? 1 : 0;
                        D.t0.g = false;
                        D.K = false;
                        float M = bm.M(100.0f);
                        Point point = bm.q;
                        rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
                        D.H = bm.M(8.0f);
                        D.r.c();
                        hlb hlbVar = D.i0;
                        boolean z5 = D.K;
                        hlbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.h2(D.b);
                        dib dibVar = D.L1;
                        if (dibVar != null) {
                            D.d1.setText(dibVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.c1.b(false, false);
                        D.c1.b(true, true);
                        D.e(1.0f, true, new dkb(D, (byte) 26));
                        D.b();
                    }
                }
                bm.g3(new es0(b32Var, b), 400L);
            }
        }
    }

    public final void E(kv2 kv2Var) {
        ne6 ne6Var;
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (d47Var == null) {
            return;
        }
        y0();
        do {
            jv2 jv2Var = (jv2) kv2Var.c.poll();
            if (jv2Var == null) {
                kv2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            M(kv2Var.a);
            atomicReference.set(jv2Var.run());
            ne6Var = (ne6) atomicReference.get();
        } while (ne6Var.isDone());
        ne6Var.b(new ip1(this, d47Var, kv2Var, (byte) 24), lr3.a);
    }

    public final void F(final a37 a37Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            final to8 to8Var = kv2Var.g;
            kv2Var.g = to8.b;
            kv2Var.c.add(new jv2(a37Var, to8Var) { // from class: iv2
                public final /* synthetic */ a37 b;

                @Override // jv2
                public final ne6 run() {
                    d47 d47Var = (d47) ((WeakReference) v37.this.d).get();
                    if (d47Var != null) {
                        d47Var.n(this.b);
                    }
                    return mu5.b;
                }
            });
            if (kv2Var.f) {
                return;
            }
            kv2Var.f = true;
            E(kv2Var);
        }
    }

    public final ou3 G(kz6 kz6Var) {
        sd3 sd3Var;
        kz6Var.b.getClass();
        cz6 cz6Var = kz6Var.b.c;
        if (cz6Var == null) {
            return ou3.u;
        }
        synchronized (this.b) {
            if (!cz6Var.equals((cz6) this.c)) {
                this.c = cz6Var;
                this.d = x(cz6Var);
            }
            sd3Var = (sd3) this.d;
            sd3Var.getClass();
        }
        return sd3Var;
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
        dl0 dl0Var = (dl0) this.b;
        long j = 0;
        if (!dl0Var.c) {
            WeakReference weakReference = dl0Var.a;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        switch (((nfc) this.c).a) {
            case 15:
                if (bitmap != null && !bitmap.isRecycled()) {
                    Bitmap E2 = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                    E2.setHasAlpha(false);
                    obj = E2;
                    break;
                } else {
                    obj = null;
                    break;
                }
            case 16:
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
        dl0Var.a = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        dl0Var.b = j;
        dl0Var.c = false;
        return this.d;
    }

    public bl0 I() {
        int[] iArr;
        ep6 ep6Var = (ep6) this.b;
        int i = ep6Var.a;
        int i2 = ep6Var.b;
        bl0 bl0Var = new bl0(i, i2);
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
            byte[] b = ep6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            throw av7.a();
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
        byte[] a = ep6Var.a();
        for (int i25 = 0; i25 < i2; i25++) {
            int i26 = i25 * i;
            for (int i27 = 0; i27 < i; i27++) {
                if ((a[i26 + i27] & 255) < i24) {
                    bl0Var.c(i27, i25);
                }
            }
        }
        return bl0Var;
    }

    public final View J(int i) {
        return ((RecyclerView) ((kx8) this.b).b).getChildAt(P(i));
    }

    public final int K() {
        return ((RecyclerView) ((kx8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final yu5 L() {
        y0();
        return yu5.q(((pt) this.b).values());
    }

    public final a37 M(Object obj) {
        y0();
        return (a37) ((pt) this.b).get(obj);
    }

    public final long N() {
        yd3 yd3Var = (yd3) this.d;
        if (yd3Var != null) {
            return yd3Var.d;
        }
        return -1L;
    }

    public final int P(int i) {
        jj2 jj2Var = (jj2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((kx8) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int r2 = i - (i2 - jj2Var.r(i2));
            if (r2 == 0) {
                while (jj2Var.v(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += r2;
        }
        return -1;
    }

    public final e01 Q(a37 a37Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            return kv2Var.b;
        }
        return null;
    }

    public final View R(int i) {
        return ((RecyclerView) ((kx8) this.b).b).getChildAt(i);
    }

    public final int S() {
        return ((RecyclerView) ((kx8) this.b).b).getChildCount();
    }

    public final boolean T() {
        return ((IOException) this.d) != null;
    }

    public final void U(View view) {
        ((ArrayList) this.d).add(view);
        kx8 kx8Var = (kx8) this.b;
        eh9 W = RecyclerView.W(view);
        if (W != null) {
            View view2 = W.a;
            RecyclerView recyclerView = (RecyclerView) kx8Var.b;
            int i = W.s;
            if (i != -1) {
                W.r = i;
            } else {
                WeakHashMap weakHashMap = rrc.a;
                W.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.f0()) {
                W.s = 4;
                recyclerView.L0.add(W);
            } else {
                WeakHashMap weakHashMap2 = rrc.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    @Override // v22
    public final boolean U1() {
        return true;
    }

    @Override // v22
    public final boolean V() {
        return false;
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
    public final void W(u93 u93Var, Uri uri, Map map, long j, long j2, h59 h59Var) {
        bb4 bb4Var;
        yd3 yd3Var = new yd3(u93Var, j, j2);
        this.d = yd3Var;
        if (((bb4) this.c) != null) {
            return;
        }
        bb4[] f2 = ((eb4) this.b).f(uri, map);
        int length = f2.length;
        wu5 wu5Var = yu5.b;
        s7e.b(length, "expectedSize");
        vu5 vu5Var = new vu5(length);
        boolean z = true;
        byte b = 0;
        if (f2.length == 1) {
            bb4Var = f2[0];
            this.c = bb4Var;
        } else {
            int length2 = f2.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                bb4 bb4Var2 = f2[i];
                try {
                } catch (EOFException unused) {
                    if (((bb4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((bb4) this.c) == null && yd3Var.d != j) {
                        z = false;
                    }
                    k7f.p(z);
                    yd3Var.f = 0;
                    throw th;
                }
                if (bb4Var2.c(yd3Var)) {
                    this.c = bb4Var2;
                    yd3Var.f = 0;
                    break;
                }
                vu5Var.d(bb4Var2.e());
                if (((bb4) this.c) == null) {
                }
                boolean z2 = true;
                k7f.p(z2);
                yd3Var.f = 0;
                i++;
            }
            bb4 bb4Var3 = (bb4) this.c;
            if (bb4Var3 == null) {
                String str = "None of the available extractors (" + new a36(", ").d(y3f.b(yu5.r(f2), new y41(b))) + ") could read the stream.";
                uri.getClass();
                throw new fkc(str, vu5Var.f());
            }
            bb4Var = bb4Var3;
        }
        bb4Var.f(h59Var);
    }

    public final boolean X(a37 a37Var) {
        y0();
        return ((pt) this.c).get(a37Var) != null;
    }

    public final boolean Y() {
        return ((fh6) this.c) != null;
    }

    public final boolean Z(a37 a37Var, int i) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (kv2Var == null || !kv2Var.e.a(i) || d47Var == null) {
            return false;
        }
        d47Var.t();
        return d47Var.t.q().a(i);
    }

    @Override // nhb
    public final void a(ArrayList arrayList) {
        yd1 yd1Var = (yd1) this.c;
        if (yd1Var.getParent() == null) {
            ((td1) this.d).b.o();
        } else {
            yd1Var.setSegments(arrayList);
        }
    }

    public final boolean a0(a37 a37Var, int i) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            nia niaVar = kv2Var.d;
            niaVar.getClass();
            k7f.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = niaVar.a.iterator();
            while (it.hasNext()) {
                if (((mia) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // jh6
    public final void b() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        fh6 fh6Var = (fh6) this.c;
        if (fh6Var != null) {
            int i = fh6Var.a;
            IOException iOException2 = fh6Var.e;
            if (iOException2 != null && fh6Var.f > i) {
                throw iOException2;
            }
        }
    }

    public final boolean b0(a37 a37Var, mia miaVar) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var == null) {
            return false;
        }
        kv5 kv5Var = kv2Var.d.a;
        miaVar.getClass();
        return kv5Var.contains(miaVar) || np2.i(miaVar.b);
    }

    @Override // nhb
    public final void c(long j, long j2, boolean z) {
        ((ud1) this.b).i(j, j2, z);
    }

    public final void d(Object obj, a37 a37Var, nia niaVar, to8 to8Var) {
        pt ptVar = (pt) this.c;
        y0();
        a37 M = M(obj);
        if (M != null) {
            kv2 kv2Var = (kv2) ptVar.get(M);
            kv2Var.getClass();
            kv2Var.d = niaVar;
            kv2Var.e = to8Var;
            return;
        }
        ((pt) this.b).put(obj, a37Var);
        h2c h2cVar = h2c.a;
        lcc lccVar = lcc.b;
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (d47Var != null) {
            d47Var.t();
            ip8 ip8Var = d47Var.t;
            h2cVar = ip8Var.T0();
            if (ip8Var.m0(30)) {
                lccVar = ip8Var.f0();
            }
        }
        e01 e01Var = new e01();
        e01Var.c = new Object();
        e01Var.d = new pt(0);
        ptVar.put(a37Var, new kv2(obj, e01Var, niaVar, to8Var, h2cVar, lccVar));
    }

    public final void d0(hh6 hh6Var) {
        qi9 qi9Var = (qi9) this.b;
        fh6 fh6Var = (fh6) this.c;
        if (fh6Var != null) {
            fh6Var.a(true);
        }
        if (hh6Var != null) {
            qi9Var.execute(new dx3(hh6Var, (byte) 24));
        }
        g95 g95Var = qi9Var.b;
        qi9Var.a.shutdown();
    }

    @Override // xh8
    public final boolean e() {
        return true;
    }

    public final void e0(hk hkVar) {
        cp8 cp8Var = (cp8) ((HashMap) this.b).remove(hkVar);
        cp8Var.getClass();
        ze3 ze3Var = (ze3) ((af3) this.d).o.get(cp8Var);
        if (ze3Var != null) {
            synchronized (ze3Var) {
                ze3Var.d--;
            }
        }
    }

    @Override // nhb
    public final void f() {
        td1 td1Var = (td1) this.d;
        sd1 sd1Var = td1Var.a;
        ud1 ud1Var = td1Var.c;
        if (ud1Var != null) {
            ud1Var.e();
            td1Var.c = null;
        }
        yd1 yd1Var = (yd1) this.c;
        if (yd1Var.getParent() != null) {
            sd1Var.g0(yd1Var);
        }
        new m41(sd1Var.o(), sd1Var.q()).Q(R.raw.error, 36, hi6.M0(2131744266, null)).k(true);
    }

    public final void f0() {
        RecyclerView recyclerView;
        int i;
        ((jj2) this.c).z();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((kx8) this.b).b;
            if (size < 0) {
                break;
            }
            eh9 W = RecyclerView.W((View) arrayList.get(size));
            if (W != null) {
                int i2 = W.r;
                if (recyclerView.f0()) {
                    W.s = i2;
                    recyclerView.L0.add(W);
                } else {
                    View view = W.a;
                    WeakHashMap weakHashMap = rrc.a;
                    view.setImportantForAccessibility(i2);
                }
                W.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.t(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    public final void g(a37 a37Var, int i, jv2 jv2Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            to8 to8Var = kv2Var.g;
            to8Var.getClass();
            so8 so8Var = new so8(to8Var);
            so8Var.a.b(i);
            kv2Var.g = so8Var.b();
            kv2Var.c.add(jv2Var);
        }
    }

    public final void g0(a37 a37Var) {
        ArrayList arrayList;
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).remove(a37Var);
        if (kv2Var != null) {
            ((pt) this.b).remove(kv2Var.a);
            e01 e01Var = kv2Var.b;
            synchronized (e01Var.c) {
                e01Var.b = true;
                arrayList = new ArrayList(((pt) e01Var.d).values());
                ((pt) e01Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jha) obj).o();
            }
            d47 d47Var = (d47) ((WeakReference) this.d).get();
            if (d47Var == null || d47Var.i()) {
                return;
            }
            nmc.X(d47Var.l, new hv2(d47Var, a37Var, b));
        }
    }

    public final void h0(ak2 ak2Var) {
        if (((xj2) this.b) != null) {
            for (int i = 0; i < ak2Var.a.size(); i++) {
                xj2 xj2Var = (xj2) this.b;
                xj2Var.h.remove(ak2Var.e(i).d);
                xj2Var.g();
            }
        }
    }

    @Override // xh8
    public final void j() {
        ((h52) this.c).f0.A();
    }

    public final void j0(boolean z) {
        ((i37) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw d37.l(it);
        }
    }

    public final void k(ak2 ak2Var) {
        if (((xj2) this.b) == null) {
            this.b = new xj2();
        }
        for (int i = 0; i < ak2Var.a.size(); i++) {
            xj2 xj2Var = (xj2) this.b;
            zj2 e2 = ak2Var.e(i);
            xj2Var.h.put(e2.d, e2);
            xj2Var.g();
        }
    }

    public final void k0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            xad.f("Null backendName");
        }
    }

    @Override // xh8
    public final void l(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        h52 h52Var = (h52) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        b32 b32Var = h52Var.d;
        if (hashMap.isEmpty() || h52Var.f0 == null || h52Var.W) {
            return;
        }
        h52Var.W = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            pga pgaVar = new pga();
            arrayList2.add(pgaVar);
            if (obj instanceof tu6) {
                tu6 tu6Var = (tu6) obj;
                String str = tu6Var.h;
                if (str != null) {
                    pgaVar.c = str;
                } else {
                    pgaVar.c = tu6Var.I;
                }
                pgaVar.e = tu6Var.c;
                pgaVar.f = tu6Var.g;
                pgaVar.k = tu6Var.s;
                pgaVar.o = tu6Var.b;
                CharSequence charSequence = tu6Var.a;
                pgaVar.d = charSequence != null ? charSequence.toString() : null;
                pgaVar.i = tu6Var.n;
                pgaVar.j = tu6Var.r;
                pgaVar.h = tu6Var.x;
            }
        }
        dk.X(b32Var.N2, b32Var.k0(), arrayList2.size() + b32Var.f0(), new t42(h52Var, arrayList2, z2, i, (byte) 0));
    }

    public final void l0(h37 h37Var, Handler handler) {
        i37 i37Var = (i37) this.b;
        if (h37Var == null) {
            i37Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        i37Var.d(h37Var, handler);
    }

    @Override // id9
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        gw1 gw1Var = (gw1) this.d;
        rg0 K6 = gw1Var.K6(((ab7) this.b).f1(), true);
        yd9 yd9Var = K6 instanceof yd2 ? ((yd2) K6).O : K6 instanceof lm1 ? ((lm1) K6).a0 : null;
        if ((yd9Var != null ? yd9Var.k(xd9Var) : null) != null) {
            f3 = (r5.A / 2.0f) + yd9Var.c + r5.x;
            f2 = (r5.z / 2.0f) + yd9Var.b + r5.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        gw1Var.tb(K6, (ab7) this.b, (jd9) this.c, view, f2, f3, xd9Var, false, (xd9Var == null || !xd9Var.a) ? z : true, z2, false);
    }

    public final void m0(uj2 uj2Var) {
        ak2 ak2Var;
        ak2 ak2Var2 = (ak2) this.c;
        if (ak2Var2 != null && ((uj2) this.d) == null && uj2Var != null) {
            k(ak2Var2);
        }
        if (((uj2) this.d) != null && (ak2Var = (ak2) this.c) != null && uj2Var == null) {
            h0(ak2Var);
        }
        uj2 uj2Var2 = (uj2) this.d;
        if (uj2Var2 != null) {
            ui9 ui9Var = uj2Var2.a;
            j7f.e("Must be called from the main thread.");
            ui9Var.i.remove(uj2Var2);
        }
        if (uj2Var != null) {
            uj2Var.a.p(uj2Var);
            ak2 ak2Var3 = (ak2) this.c;
            if (ak2Var3 != null) {
                uj2Var.d = ak2Var3;
                uj2Var.g = 0;
                uj2Var.h = 0;
                uj2Var.p();
            }
        }
        this.d = uj2Var;
    }

    @Override // id9
    public final boolean n() {
        return true;
    }

    public final void n0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        i37 i37Var = (i37) this.b;
        i37Var.h = mediaMetadataCompat;
        MediaSession mediaSession = i37Var.a;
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

    @Override // id9
    public final boolean o() {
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
    public final void o0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            i37 r8 = (i37) r8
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
            tq5 r2 = (tq5) r2     // Catch: java.lang.Throwable -> L8b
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
            android.media.session.PlaybackState$Builder r1 = jo8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            jo8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            jo8.u(r1, r2)
            long r2 = r9.e
            jo8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            jo8.v(r1, r0)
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
            android.media.session.PlaybackState$CustomAction$Builder r5 = jo8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            jo8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = jo8.b(r5)
        L71:
            jo8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            jo8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            ko8.b(r1, r0)
            android.media.session.PlaybackState r0 = jo8.c(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: v37.o0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void p(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((kx8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : P(i);
        ((jj2) this.c).w(childCount, z);
        if (z) {
            U(view);
        }
        recyclerView.addView(view, childCount);
        eh9 W = RecyclerView.W(view);
        recyclerView.j0(view);
        ig9 ig9Var = recyclerView.x;
        if (ig9Var != null && W != null) {
            ig9Var.y(W);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((rg9) recyclerView.Q.get(size)).c(view);
            }
        }
    }

    public final void p0(ArrayList arrayList) {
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
                    gi6.j("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", d37.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        i37 i37Var = (i37) this.b;
        MediaSession mediaSession = i37Var.a;
        i37Var.g = arrayList;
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
                queueItem = r37.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void q(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((kx8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : P(i);
        ((jj2) this.c).w(childCount, z);
        if (z) {
            U(view);
        }
        eh9 W = RecyclerView.W(view);
        if (W != null) {
            if (!W.l() && !W.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + W + recyclerView.E());
            }
            W.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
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
    public final void q0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            i37 r3 = (i37) r3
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
            tq5 r2 = (tq5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: v37.q0(int):void");
    }

    public final cc0 r() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((mv8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new cc0((String) this.b, (byte[]) this.c, (mv8) this.d);
        }
        prb.b("Missing required properties:".concat(str));
        return null;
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
    public final void r0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            i37 r3 = (i37) r3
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
            tq5 r2 = (tq5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: v37.r0(int):void");
    }

    public final void s() {
        fh6 fh6Var = (fh6) this.c;
        fh6Var.getClass();
        fh6Var.a(false);
    }

    public final void s0(gh6 gh6Var, dh6 dh6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        fh6 fh6Var = new fh6(this, myLooper, gh6Var, dh6Var, i, SystemClock.elapsedRealtime());
        k7f.p(((fh6) this.c) == null);
        this.c = fh6Var;
        fh6Var.b();
    }

    public final FileOutputStream t0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            i0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                vg.f(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((jj2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final synchronized void u0() {
        ((af3) this.d).c.E();
    }

    public final void v0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            kx8 kx8Var = (kx8) this.b;
            eh9 W = RecyclerView.W(view);
            if (W != null) {
                RecyclerView recyclerView = (RecyclerView) kx8Var.b;
                int i = W.r;
                if (recyclerView.f0()) {
                    W.s = i;
                    recyclerView.L0.add(W);
                } else {
                    View view2 = W.a;
                    WeakHashMap weakHashMap = rrc.a;
                    view2.setImportantForAccessibility(i);
                }
                W.r = 0;
            }
        }
    }

    public final void x0(boolean z, float f2) {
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

    @Override // id9
    public final boolean y() {
        return false;
    }

    public final void y0() {
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (d47Var != null) {
            k7f.p(Looper.myLooper() == d47Var.l.getLooper());
        }
    }

    public final void z(int i) {
        eh9 W;
        int P = P(i);
        ((jj2) this.c).x(P);
        RecyclerView recyclerView = (RecyclerView) ((kx8) this.b).b;
        View childAt = recyclerView.getChildAt(P);
        if (childAt != null && (W = RecyclerView.W(childAt)) != null) {
            if (W.l() && !W.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + W + recyclerView.E());
            }
            W.a(256);
        }
        recyclerView.detachViewFromParent(P);
    }

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void M0() {
    }

    @Override // xh8
    public final void h() {
    }

    @Override // id9
    public final void u() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // xh8
    public final void i(Editable editable) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    public /* synthetic */ v37(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ v37(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ v37(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public v37(CastDevice castDevice, kxf kxfVar) {
        this.a = (byte) 15;
        j7f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = kxfVar;
    }

    public v37(nfc nfcVar) {
        this.a = (byte) 9;
        dl0 dl0Var = new dl0();
        dl0Var.c = true;
        this.b = dl0Var;
        this.c = nfcVar;
    }

    public v37(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new y23(executorService);
        this.c = new y23(executorService);
        Tasks.forResult(null);
        this.d = new y23(executorService2);
    }

    public v37(ep6 ep6Var) {
        this.a = (byte) 4;
        this.b = ep6Var;
        this.c = w;
        this.d = new int[32];
    }

    public v37() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public v37(kx8 kx8Var) {
        this.a = (byte) 21;
        this.b = kx8Var;
        this.c = new jj2((byte) 0);
        this.d = new ArrayList();
    }

    public v37(gh4 gh4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = gh4Var;
    }

    public v37(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public v37(d47 d47Var) {
        this.a = (byte) 25;
        this.b = new pt(0);
        this.c = new pt(0);
        this.d = new WeakReference(d47Var);
    }

    public v37(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public v37(byte[] bArr, ne6 ne6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = ne6Var;
    }

    public v37(sz6 sz6Var, ne6 ne6Var) {
        this.a = (byte) 12;
        this.b = sz6Var.k;
        this.c = sz6Var.n;
        this.d = ne6Var;
    }

    public v37(w30[] w30VarArr) {
        this.a = (byte) 27;
        pua puaVar = new pua();
        puaVar.m = 0;
        puaVar.o = 0;
        puaVar.p = 0;
        byte[] bArr = nmc.b;
        puaVar.n = bArr;
        puaVar.q = bArr;
        wxa wxaVar = new wxa();
        wxaVar.b = 1.0f;
        wxaVar.c = 1.0f;
        s30 s30Var = s30.e;
        wxaVar.d = s30Var;
        wxaVar.e = s30Var;
        wxaVar.f = s30Var;
        wxaVar.g = s30Var;
        ByteBuffer byteBuffer = w30.a;
        wxaVar.j = byteBuffer;
        wxaVar.k = byteBuffer;
        w30[] w30VarArr2 = new w30[w30VarArr.length + 2];
        this.b = w30VarArr2;
        System.arraycopy(w30VarArr, 0, w30VarArr2, 0, w30VarArr.length);
        this.c = puaVar;
        this.d = wxaVar;
        w30VarArr2[w30VarArr.length] = puaVar;
        w30VarArr2[w30VarArr.length + 1] = wxaVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v37(String str) {
        this((Object) new qi9(Executors.newSingleThreadExecutor(new bu2(r4, (byte) 1)), new g95((byte) 24)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = nmc.a;
    }

    public v37(pv2 pv2Var) {
        this.a = (byte) 6;
        this.b = pv2Var;
        this.c = Choreographer.getInstance();
        this.d = new oo(this, (byte) 0);
    }

    public v37(h52 h52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = h52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ v37(byte b) {
        this.a = b;
    }

    public v37(af3 af3Var, cp8 cp8Var) {
        this.a = (byte) 29;
        this.d = af3Var;
        this.b = new HashMap();
        this.c = cp8Var;
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // id9
    public final void t(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
