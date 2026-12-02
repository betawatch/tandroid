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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class o17 implements re6, q22, gdb, q99, ie8 {
    public static int e;
    public static volatile o17 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final p03 n = new p03(0);
    public static final ta r = new ta(29);
    public static final g23 s = new g23();
    public static final byte[] w = new byte[0];
    public static final me6 x = new me6(0, -9223372036854775807L);
    public static final me6 y = new me6(2, -9223372036854775807L);
    public static final me6 E = new me6(3, -9223372036854775807L);

    public o17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        b17 b17Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            of6.i("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            of6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = zmb.b;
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
            b17Var = new h17(context, str);
            this.b = b17Var;
        } else if (i2 >= 28) {
            b17Var = new f17(context, str);
            this.b = b17Var;
        } else {
            b17Var = new b17(context, str);
            this.b = b17Var;
        }
        b17 b17Var2 = b17Var;
        q0(new y07((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        b17Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new tp4(context, b17Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static vc3 A(uw6 uw6Var) {
        qk4 qk4Var = new qk4((byte) 5);
        qk4Var.d = null;
        Uri uri = uw6Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = uw6Var.f;
        qk4 qk4Var2 = new qk4();
        w2f.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        qk4Var2.b = qk4Var;
        qk4Var2.c = uri2;
        qk4Var2.a = z;
        qk4Var2.d = new HashMap();
        ns5 ns5Var = uw6Var.c;
        vs5 vs5Var = ns5Var.a;
        if (vs5Var == null) {
            vs5Var = ns5Var.c();
            ns5Var.a = vs5Var;
        }
        vfc it = vs5Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) qk4Var2.d)) {
                ((HashMap) qk4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = m61.a;
        rdf rdfVar = new rdf((byte) 17);
        UUID uuid = uw6Var.a;
        uuid.getClass();
        boolean z2 = uw6Var.d;
        boolean z3 = uw6Var.e;
        int[] e2 = uwe.e(uw6Var.g);
        int length = e2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = e2[i2];
            w2f.f(i3 == 2 || i3 == 1);
        }
        vc3 vc3Var = new vc3(uuid, qk4Var2, hashMap, z2, (int[]) e2.clone(), z3, rdfVar);
        byte[] bArr = uw6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        w2f.p(vc3Var.x.isEmpty());
        vc3Var.L = copyOf;
        return vc3Var;
    }

    public static Bundle D0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        E(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static void E(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(o17.class.getClassLoader());
        }
    }

    public static o17 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new o17(context);
                }
            }
        }
        return f;
    }

    public static void g0(zf4 zf4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            zf4Var.b(str, "aqs.".concat(str2)).createNewFile();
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

    public static final void y() {
        if (((Boolean) new f23(0, s, g23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void z() {
        if (((Boolean) new f23(0, s, g23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final FileOutputStream A0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            m0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                ig.f(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public final void B(int i) {
        pd9 V;
        int Q = Q(i);
        ((oi2) this.c).A(Q);
        RecyclerView recyclerView = (RecyclerView) ((gw8) this.b).b;
        View childAt = recyclerView.getChildAt(Q);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        recyclerView.detachViewFromParent(Q);
    }

    public final synchronized void B0() {
        ((de3) this.d).c.E();
    }

    public final void C(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (mt5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    D((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new pr2(e2);
            }
        }
    }

    public final void C0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            gw8 gw8Var = (gw8) this.b;
            pd9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) gw8Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = knc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (d8f.b()) {
            try {
                d8f.a(cls.getSimpleName());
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
                mt5 mt5Var = (mt5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = mt5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = mt5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new pr2(th);
            }
        }
        return obj;
    }

    public final void E0(boolean z, float f2) {
        a8[] a8VarArr = (a8[]) this.d;
        for (int i = 0; i < a8VarArr.length; i++) {
            if (!z || ((i != 0 || Math.abs(f2 - 0.2f) >= 0.01f) && ((i != 1 || Math.abs(f2 - 0.5f) >= 0.1f) && ((i != 2 || Math.abs(f2 - 1.0f) >= 0.1f) && ((i != 3 || Math.abs(f2 - 1.5f) >= 0.1f) && (i != 4 || Math.abs(f2 - 2.0f) >= 0.1f)))))) {
                a8VarArr[i].d(-328966, -328966);
            } else {
                a8VarArr[i].d(-9718023, -9718023);
            }
        }
        ((v7) this.c).e(true, f2);
    }

    public final void F(pu2 pu2Var) {
        vb6 vb6Var;
        v17 v17Var = (v17) ((WeakReference) this.d).get();
        if (v17Var == null) {
            return;
        }
        F0();
        do {
            ou2 ou2Var = (ou2) pu2Var.c.poll();
            if (ou2Var == null) {
                pu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            N(pu2Var.a);
            atomicReference.set(ou2Var.run());
            vb6Var = (vb6) atomicReference.get();
        } while (vb6Var.isDone());
        vb6Var.b(new po1(this, v17Var, pu2Var, (byte) 26), nq3.a);
    }

    public final void F0() {
        v17 v17Var = (v17) ((WeakReference) this.d).get();
        if (v17Var != null) {
            w2f.p(Looper.myLooper() == v17Var.l.getLooper());
        }
    }

    public final void G(final u07 u07Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            final fl8 fl8Var = pu2Var.g;
            pu2Var.g = fl8.b;
            pu2Var.c.add(new ou2(u07Var, fl8Var) { // from class: nu2
                public final /* synthetic */ u07 b;

                @Override // ou2
                public final vb6 run() {
                    v17 v17Var = (v17) ((WeakReference) o17.this.d).get();
                    if (v17Var != null) {
                        v17Var.n(this.b);
                    }
                    return xr5.b;
                }
            });
            if (pu2Var.f) {
                return;
            }
            pu2Var.f = true;
            F(pu2Var);
        }
    }

    public final qt3 H(cx6 cx6Var) {
        vc3 vc3Var;
        cx6Var.b.getClass();
        uw6 uw6Var = cx6Var.b.c;
        if (uw6Var == null) {
            return qt3.u;
        }
        synchronized (this.b) {
            if (!uw6Var.equals((uw6) this.c)) {
                this.c = uw6Var;
                this.d = A(uw6Var);
            }
            vc3Var = (vc3) this.d;
            vc3Var.getClass();
        }
        return vc3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (((r10 == null || r10.isRecycled()) ? 0 : r10.getGenerationId()) != r0.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(Bitmap bitmap) {
        Object obj;
        int averageBitmapColor;
        rk0 rk0Var = (rk0) this.b;
        long j = 0;
        if (!rk0Var.c) {
            WeakReference weakReference = rk0Var.a;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        switch (((rkc) this.c).a) {
            case 5:
                if (bitmap != null && !bitmap.isRecycled()) {
                    Bitmap E2 = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                    E2.setHasAlpha(false);
                    obj = E2;
                    break;
                } else {
                    obj = null;
                    break;
                }
            case 6:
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
        rk0Var.a = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        rk0Var.b = j;
        rk0Var.c = false;
        return this.d;
    }

    public pk0 J() {
        int[] iArr;
        lm6 lm6Var = (lm6) this.b;
        int i = lm6Var.a;
        int i2 = lm6Var.b;
        pk0 pk0Var = new pk0(i, i2);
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
            byte[] b = lm6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            throw or7.a();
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
        byte[] a = lm6Var.a();
        for (int i25 = 0; i25 < i2; i25++) {
            int i26 = i25 * i;
            for (int i27 = 0; i27 < i; i27++) {
                if ((a[i26 + i27] & 255) < i24) {
                    pk0Var.c(i27, i25);
                }
            }
        }
        return pk0Var;
    }

    public final View K(int i) {
        return ((RecyclerView) ((gw8) this.b).b).getChildAt(Q(i));
    }

    public final int L() {
        return ((RecyclerView) ((gw8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final js5 M() {
        F0();
        return js5.q(((bt) this.b).values());
    }

    public final u07 N(Object obj) {
        F0();
        return (u07) ((bt) this.b).get(obj);
    }

    public final long O() {
        bd3 bd3Var = (bd3) this.d;
        if (bd3Var != null) {
            return bd3Var.d;
        }
        return -1L;
    }

    public final int Q(int i) {
        oi2 oi2Var = (oi2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((gw8) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int t = i - (i2 - oi2Var.t(i2));
            if (t == 0) {
                while (oi2Var.y(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += t;
        }
        return -1;
    }

    public final tz0 S(u07 u07Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            return pu2Var.b;
        }
        return null;
    }

    public final View T(int i) {
        return ((RecyclerView) ((gw8) this.b).b).getChildAt(i);
    }

    public final int U() {
        return ((RecyclerView) ((gw8) this.b).b).getChildCount();
    }

    public final boolean V() {
        return ((IOException) this.d) != null;
    }

    public final void W(View view) {
        ((ArrayList) this.d).add(view);
        gw8 gw8Var = (gw8) this.b;
        pd9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) gw8Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = knc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
            } else {
                WeakHashMap weakHashMap2 = knc.a;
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
    public final void X(y83 y83Var, Uri uri, Map map, long j, long j2, m19 m19Var) {
        fa4 fa4Var;
        bd3 bd3Var = new bd3(y83Var, j, j2);
        this.d = bd3Var;
        if (((fa4) this.c) != null) {
            return;
        }
        fa4[] f2 = ((ia4) this.b).f(uri, map);
        int length = f2.length;
        hs5 hs5Var = js5.b;
        f3e.b(length, "expectedSize");
        gs5 gs5Var = new gs5(length);
        boolean z = true;
        byte b = 0;
        if (f2.length == 1) {
            fa4Var = f2[0];
            this.c = fa4Var;
        } else {
            int length2 = f2.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                fa4 fa4Var2 = f2[i];
                try {
                } catch (EOFException unused) {
                    if (((fa4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((fa4) this.c) == null && bd3Var.d != j) {
                        z = false;
                    }
                    w2f.p(z);
                    bd3Var.f = 0;
                    throw th;
                }
                if (fa4Var2.c(bd3Var)) {
                    this.c = fa4Var2;
                    bd3Var.f = 0;
                    break;
                }
                gs5Var.d(fa4Var2.e());
                if (((fa4) this.c) == null) {
                }
                boolean z2 = true;
                w2f.p(z2);
                bd3Var.f = 0;
                i++;
            }
            fa4 fa4Var3 = (fa4) this.c;
            if (fa4Var3 == null) {
                String str = "None of the available extractors (" + new re3(", ").e(kze.b(js5.r(f2), new n41(b))) + ") could read the stream.";
                uri.getClass();
                throw new zfc(str, gs5Var.f());
            }
            fa4Var = fa4Var3;
        }
        fa4Var.f(m19Var);
    }

    public final boolean Y(u07 u07Var) {
        F0();
        return ((bt) this.c).get(u07Var) != null;
    }

    public final boolean Z() {
        return ((ne6) this.c) != null;
    }

    public final void a(Object obj, u07 u07Var, vea veaVar, fl8 fl8Var) {
        bt btVar = (bt) this.c;
        F0();
        u07 N = N(obj);
        if (N != null) {
            pu2 pu2Var = (pu2) btVar.get(N);
            pu2Var.getClass();
            pu2Var.d = veaVar;
            pu2Var.e = fl8Var;
            return;
        }
        ((bt) this.b).put(obj, u07Var);
        xxb xxbVar = xxb.a;
        d8c d8cVar = d8c.b;
        v17 v17Var = (v17) ((WeakReference) this.d).get();
        if (v17Var != null) {
            v17Var.t();
            ul8 ul8Var = v17Var.t;
            xxbVar = ul8Var.T0();
            if (ul8Var.m0(30)) {
                d8cVar = ul8Var.f0();
            }
        }
        tz0 tz0Var = new tz0();
        tz0Var.c = new Object();
        tz0Var.d = new bt(0);
        btVar.put(u07Var, new pu2(obj, tz0Var, veaVar, fl8Var, xxbVar, d8cVar));
    }

    public final boolean a0(u07 u07Var, int i) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        v17 v17Var = (v17) ((WeakReference) this.d).get();
        if (pu2Var == null || !pu2Var.e.a(i) || v17Var == null) {
            return false;
        }
        v17Var.t();
        return v17Var.t.q().a(i);
    }

    @Override // gdb
    public final void c(ArrayList arrayList) {
        kd1 kd1Var = (kd1) this.c;
        if (kd1Var.getParent() == null) {
            ((fd1) this.d).b.i();
        } else {
            kd1Var.setSegments(arrayList);
        }
    }

    public final boolean c0(u07 u07Var, int i) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            vea veaVar = pu2Var.d;
            veaVar.getClass();
            w2f.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = veaVar.a.iterator();
            while (it.hasNext()) {
                if (((uea) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ie8
    public final boolean d() {
        return true;
    }

    public final boolean d0(u07 u07Var, uea ueaVar) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var == null) {
            return false;
        }
        vs5 vs5Var = pu2Var.d.a;
        ueaVar.getClass();
        return vs5Var.contains(ueaVar) || ro2.i(ueaVar.b);
    }

    @Override // gdb
    public final void e(long j, long j2, boolean z) {
        ((gd1) this.b).h(j, j2, z);
    }

    public final void f(u07 u07Var, int i, ou2 ou2Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            fl8 fl8Var = pu2Var.g;
            fl8Var.getClass();
            el8 el8Var = new el8(fl8Var);
            el8Var.a.b(i);
            pu2Var.g = el8Var.b();
            pu2Var.c.add(ou2Var);
        }
    }

    @Override // re6
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        ne6 ne6Var = (ne6) this.c;
        if (ne6Var != null) {
            int i = ne6Var.a;
            IOException iOException2 = ne6Var.e;
            if (iOException2 != null && ne6Var.f > i) {
                throw iOException2;
            }
        }
    }

    @Override // gdb
    public final void h() {
        fd1 fd1Var = (fd1) this.d;
        ed1 ed1Var = fd1Var.a;
        gd1 gd1Var = fd1Var.c;
        if (gd1Var != null) {
            gd1Var.e();
            fd1Var.c = null;
        }
        kd1 kd1Var = (kd1) this.c;
        if (kd1Var.getParent() != null) {
            ed1Var.N(kd1Var);
        }
        new b41(ed1Var.k(), ed1Var.l()).Q(R.raw.error, 36, pf6.M0(2131744349, null)).k(true);
    }

    public final void h0(pe6 pe6Var) {
        bf9 bf9Var = (bf9) this.b;
        ne6 ne6Var = (ne6) this.c;
        if (ne6Var != null) {
            ne6Var.a(true);
        }
        if (pe6Var != null) {
            bf9Var.execute(new fw3(pe6Var, (byte) 24));
        }
        v95 v95Var = bf9Var.b;
        bf9Var.a.shutdown();
    }

    public final void i(fj2 fj2Var) {
        if (((cj2) this.b) == null) {
            this.b = new cj2();
        }
        for (int i = 0; i < fj2Var.b.size(); i++) {
            cj2 cj2Var = (cj2) this.b;
            ej2 h2 = fj2Var.h(i);
            cj2Var.h.put(h2.d, h2);
            cj2Var.g();
        }
    }

    public final void i0(uj ujVar) {
        ol8 ol8Var = (ol8) ((HashMap) this.b).remove(ujVar);
        ol8Var.getClass();
        ce3 ce3Var = (ce3) ((de3) this.d).o.get(ol8Var);
        if (ce3Var != null) {
            synchronized (ce3Var) {
                ce3Var.d--;
            }
        }
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((oi2) this.c).C();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((gw8) this.b).b;
            if (size < 0) {
                break;
            }
            pd9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = knc.a;
                    view.setImportantForAccessibility(i2);
                }
                V.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0064  */
    @Override // q99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        float f2;
        ga9 ga9Var;
        da9 k;
        float f3;
        int i;
        float f4;
        bw1 bw1Var = (bw1) this.d;
        gg0 L6 = bw1Var.L6(((t87) this.b).e1(), true);
        float f5 = 0.0f;
        if (L6 instanceof ld2) {
            ga9 ga9Var2 = ((ld2) L6).O;
            da9 k2 = ga9Var2.k(fa9Var);
            if (k2 == null) {
                f4 = 0.0f;
                f2 = f5;
                f5 = f4;
                bw1Var.wb(L6, (t87) this.b, (r99) this.c, view, f2, f5, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
            }
            f5 = ga9Var2.b + k2.w + (k2.z / 2.0f);
            f3 = ga9Var2.c + k2.x;
            i = k2.A;
        } else if (!(L6 instanceof em1) || (k = (ga9Var = ((em1) L6).F0).k(fa9Var)) == null) {
            f2 = 0.0f;
            bw1Var.wb(L6, (t87) this.b, (r99) this.c, view, f2, f5, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
        } else {
            f5 = ga9Var.b + k.w + (k.z / 2.0f);
            f3 = ga9Var.c + k.x;
            i = k.A;
        }
        f4 = f3 + (i / 2.0f);
        f2 = f5;
        f5 = f4;
        bw1Var.wb(L6, (t87) this.b, (r99) this.c, view, f2, f5, fa9Var, false, (fa9Var == null && fa9Var.a) ? true : z, z2, false);
    }

    public final void k0(u07 u07Var) {
        ArrayList arrayList;
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).remove(u07Var);
        if (pu2Var != null) {
            ((bt) this.b).remove(pu2Var.a);
            tz0 tz0Var = pu2Var.b;
            synchronized (tz0Var.c) {
                tz0Var.b = true;
                arrayList = new ArrayList(((bt) tz0Var.d).values());
                ((bt) tz0Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wda) obj).o();
            }
            v17 v17Var = (v17) ((WeakReference) this.d).get();
            if (v17Var == null || v17Var.i()) {
                return;
            }
            hic.X(v17Var.l, new mu2(v17Var, u07Var, b));
        }
    }

    @Override // q99
    public final boolean l() {
        return true;
    }

    public final void l0(fj2 fj2Var) {
        if (((cj2) this.b) != null) {
            for (int i = 0; i < fj2Var.b.size(); i++) {
                cj2 cj2Var = (cj2) this.b;
                cj2Var.h.remove(fj2Var.h(i).d);
                cj2Var.g();
            }
        }
    }

    @Override // q99
    public final boolean m() {
        return false;
    }

    @Override // q22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    public final void n0(boolean z) {
        ((b17) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw ny6.l(it);
        }
    }

    public final void o(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((gw8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : Q(i);
        ((oi2) this.c).z(childCount, z);
        if (z) {
            W(view);
        }
        recyclerView.addView(view, childCount);
        pd9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        sc9 sc9Var = recyclerView.x;
        if (sc9Var != null && V != null) {
            sc9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((cd9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void o0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            h7d.j("Null backendName");
        }
    }

    @Override // ie8
    public final void q() {
        ((c52) this.c).f0.z();
    }

    public final void q0(a17 a17Var, Handler handler) {
        b17 b17Var = (b17) this.b;
        if (a17Var == null) {
            b17Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        b17Var.d(a17Var, handler);
    }

    public final void r0(zi2 zi2Var) {
        fj2 fj2Var;
        fj2 fj2Var2 = (fj2) this.c;
        if (fj2Var2 != null && ((zi2) this.d) == null && zi2Var != null) {
            i(fj2Var2);
        }
        if (((zi2) this.d) != null && (fj2Var = (fj2) this.c) != null && zi2Var == null) {
            l0(fj2Var);
        }
        zi2 zi2Var2 = (zi2) this.d;
        if (zi2Var2 != null) {
            ff9 ff9Var = zi2Var2.a;
            v2f.e("Must be called from the main thread.");
            ff9Var.i.remove(zi2Var2);
        }
        if (zi2Var != null) {
            zi2Var.a.p(zi2Var);
            fj2 fj2Var3 = (fj2) this.c;
            if (fj2Var3 != null) {
                zi2Var.d = fj2Var3;
                zi2Var.g = 0;
                zi2Var.h = 0;
                zi2Var.p();
            }
        }
        this.d = zi2Var;
    }

    @Override // ie8
    public final void s(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        c52 c52Var = (c52) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        w22 w22Var = c52Var.d;
        if (hashMap.isEmpty() || c52Var.f0 == null || c52Var.W) {
            return;
        }
        c52Var.W = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            cda cdaVar = new cda();
            arrayList2.add(cdaVar);
            if (obj instanceof ls6) {
                ls6 ls6Var = (ls6) obj;
                String str = ls6Var.h;
                if (str != null) {
                    cdaVar.c = str;
                } else {
                    cdaVar.c = ls6Var.I;
                }
                cdaVar.e = ls6Var.c;
                cdaVar.f = ls6Var.g;
                cdaVar.k = ls6Var.s;
                cdaVar.o = ls6Var.b;
                CharSequence charSequence = ls6Var.a;
                cdaVar.d = charSequence != null ? charSequence.toString() : null;
                cdaVar.i = ls6Var.n;
                cdaVar.j = ls6Var.r;
                cdaVar.h = ls6Var.x;
            }
        }
        qj.X(w22Var.N2, w22Var.k0(), arrayList2.size() + w22Var.f0(), new o42(c52Var, arrayList2, z2, i, (byte) 0));
    }

    public final void s0(MediaMetadataCompat mediaMetadataCompat) {
        b17 b17Var = (b17) this.b;
        b17Var.h = mediaMetadataCompat;
        MediaSession mediaSession = b17Var.a;
        if (mediaMetadataCompat.b == null) {
            Parcel obtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
            obtain.recycle();
        }
        mediaSession.setMetadata(mediaMetadataCompat.b);
    }

    public final void t(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((gw8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : Q(i);
        ((oi2) this.c).z(childCount, z);
        if (z) {
            W(view);
        }
        pd9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        nhb nhbVar;
        String str = (String) this.c;
        hs0 hs0Var = (hs0) this.d;
        long j3 = hs0Var.d;
        w22 w22Var = (w22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof ls6) {
                wdb l = wdb.l((ls6) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                ohb D = ohb.D(hs0Var.a.getParentActivity(), hs0Var.b);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (zg7.s1(i4).w2()) {
                        i5.b(i4);
                    } else {
                        D.w0 = j3;
                        D.x0 = str;
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (nhbVar = D.n) != null && nhbVar.getParent() == null) {
                            ol.t3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.P1 = l.K ? 1 : 0;
                        D.t0.g = false;
                        D.K = false;
                        float M = ol.M(100.0f);
                        Point point = ol.q;
                        rectF.set(0.0f, M, point.x, ol.M(100.0f) + point.y);
                        D.H = ol.M(8.0f);
                        D.r.c();
                        bhb bhbVar = D.i0;
                        boolean z5 = D.K;
                        bhbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        ol.f2(D.b);
                        wdb wdbVar = D.L1;
                        if (wdbVar != null) {
                            D.d1.setText(wdbVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.c1.b(false, false);
                        D.c1.b(true, true);
                        D.e(1.0f, true, new xfb(D, (byte) 27));
                        D.b();
                    }
                }
                ol.e3(new sr0(w22Var, b), 400L);
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((oi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override // q99
    public final boolean u() {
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
    public final void u0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            b17 r8 = (b17) r8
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
            fo5 r2 = (fo5) r2     // Catch: java.lang.Throwable -> L8b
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
            android.media.session.PlaybackState$Builder r1 = vk8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            vk8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            vk8.u(r1, r2)
            long r2 = r9.e
            vk8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            vk8.v(r1, r0)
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
            android.media.session.PlaybackState$CustomAction$Builder r5 = vk8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            vk8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = vk8.b(r5)
        L71:
            vk8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            vk8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            wk8.b(r1, r0)
            android.media.session.PlaybackState r0 = vk8.c(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: o17.u0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final qb0 v() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((wr8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new qb0((String) this.b, (byte[]) this.c, (wr8) this.d);
        }
        knb.g("Missing required properties:".concat(str));
        return null;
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
                    of6.i("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", ny6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        b17 b17Var = (b17) this.b;
        MediaSession mediaSession = b17Var.a;
        b17Var.g = arrayList;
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
                queueItem = k17.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void w() {
        ne6 ne6Var = (ne6) this.c;
        ne6Var.getClass();
        ne6Var.a(false);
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
    public final void w0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            b17 r3 = (b17) r3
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
            fo5 r2 = (fo5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: o17.w0(int):void");
    }

    @Override // q22
    public final boolean x() {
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
    public final void x0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            b17 r3 = (b17) r3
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
            fo5 r2 = (fo5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: o17.x0(int):void");
    }

    public final void y0(oe6 oe6Var, le6 le6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        ne6 ne6Var = new ne6(this, myLooper, oe6Var, le6Var, i, SystemClock.elapsedRealtime());
        w2f.p(((ne6) this.c) == null);
        this.c = ne6Var;
        ne6Var.b();
    }

    @Override // q22
    public final boolean z0() {
        return true;
    }

    @Override // q22
    public final void R() {
    }

    @Override // ie8
    public final void b() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // q99
    public final void r() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // ie8
    public final void j(Editable editable) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    public /* synthetic */ o17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ o17(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ o17(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public o17(CastDevice castDevice, ctf ctfVar) {
        this.a = (byte) 15;
        v2f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = ctfVar;
    }

    public o17(rkc rkcVar) {
        this.a = (byte) 9;
        rk0 rk0Var = new rk0();
        rk0Var.c = true;
        this.b = rk0Var;
        this.c = rkcVar;
    }

    public o17(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new e23(executorService);
        this.c = new e23(executorService);
        Tasks.forResult(null);
        this.d = new e23(executorService2);
    }

    public o17(lm6 lm6Var) {
        this.a = (byte) 4;
        this.b = lm6Var;
        this.c = w;
        this.d = new int[32];
    }

    public o17() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public o17(gw8 gw8Var) {
        this.a = (byte) 21;
        this.b = gw8Var;
        this.c = new oi2((byte) 0);
        this.d = new ArrayList();
    }

    public o17(zf4 zf4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = zf4Var;
    }

    public o17(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public o17(v17 v17Var) {
        this.a = (byte) 25;
        this.b = new bt(0);
        this.c = new bt(0);
        this.d = new WeakReference(v17Var);
    }

    public o17(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public o17(byte[] bArr, vb6 vb6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = vb6Var;
    }

    public o17(kx6 kx6Var, vb6 vb6Var) {
        this.a = (byte) 12;
        this.b = kx6Var.k;
        this.c = kx6Var.n;
        this.d = vb6Var;
    }

    public o17(m30[] m30VarArr) {
        this.a = (byte) 27;
        vqa vqaVar = new vqa();
        vqaVar.m = 0;
        vqaVar.o = 0;
        vqaVar.p = 0;
        byte[] bArr = hic.b;
        vqaVar.n = bArr;
        vqaVar.q = bArr;
        zta ztaVar = new zta();
        ztaVar.b = 1.0f;
        ztaVar.c = 1.0f;
        i30 i30Var = i30.e;
        ztaVar.d = i30Var;
        ztaVar.e = i30Var;
        ztaVar.f = i30Var;
        ztaVar.g = i30Var;
        ByteBuffer byteBuffer = m30.a;
        ztaVar.j = byteBuffer;
        ztaVar.k = byteBuffer;
        m30[] m30VarArr2 = new m30[m30VarArr.length + 2];
        this.b = m30VarArr2;
        System.arraycopy(m30VarArr, 0, m30VarArr2, 0, m30VarArr.length);
        this.c = vqaVar;
        this.d = ztaVar;
        m30VarArr2[m30VarArr.length] = vqaVar;
        m30VarArr2[m30VarArr.length + 1] = ztaVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o17(String str) {
        this((Object) new bf9(Executors.newSingleThreadExecutor(new gt2(r4, (byte) 1)), new v95((byte) 23)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = hic.a;
    }

    public o17(uu2 uu2Var) {
        this.a = (byte) 6;
        this.b = uu2Var;
        this.c = Choreographer.getInstance();
        this.d = new zn(this, (byte) 0);
    }

    public o17(c52 c52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = c52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ o17(byte b) {
        this.a = b;
    }

    public o17(de3 de3Var, ol8 ol8Var) {
        this.a = (byte) 29;
        this.d = de3Var;
        this.b = new HashMap();
        this.c = ol8Var;
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // q99
    public final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
