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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class n17 implements qe6, q22, fdb, p99, he8 {
    public static int e;
    public static volatile n17 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final p03 n = new p03(0);
    public static final ta r = new ta(29);
    public static final g23 s = new g23();
    public static final byte[] w = new byte[0];
    public static final le6 x = new le6(0, -9223372036854775807L);
    public static final le6 y = new le6(2, -9223372036854775807L);
    public static final le6 E = new le6(3, -9223372036854775807L);

    public n17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        a17 a17Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            nf6.i("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            nf6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = ymb.b;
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
            a17Var = new g17(context, str);
            this.b = a17Var;
        } else if (i2 >= 28) {
            a17Var = new e17(context, str);
            this.b = a17Var;
        } else {
            a17Var = new a17(context, str);
            this.b = a17Var;
        }
        a17 a17Var2 = a17Var;
        q0(new x07((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        a17Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new sp4(context, a17Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static vc3 A(tw6 tw6Var) {
        pk4 pk4Var = new pk4((byte) 5);
        pk4Var.d = null;
        Uri uri = tw6Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = tw6Var.f;
        pk4 pk4Var2 = new pk4();
        v2f.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        pk4Var2.b = pk4Var;
        pk4Var2.c = uri2;
        pk4Var2.a = z;
        pk4Var2.d = new HashMap();
        ms5 ms5Var = tw6Var.c;
        us5 us5Var = ms5Var.a;
        if (us5Var == null) {
            us5Var = ms5Var.c();
            ms5Var.a = us5Var;
        }
        ufc it = us5Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) pk4Var2.d)) {
                ((HashMap) pk4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = m61.a;
        qdf qdfVar = new qdf((byte) 17);
        UUID uuid = tw6Var.a;
        uuid.getClass();
        boolean z2 = tw6Var.d;
        boolean z3 = tw6Var.e;
        int[] e2 = twe.e(tw6Var.g);
        int length = e2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = e2[i2];
            v2f.f(i3 == 2 || i3 == 1);
        }
        vc3 vc3Var = new vc3(uuid, pk4Var2, hashMap, z2, (int[]) e2.clone(), z3, qdfVar);
        byte[] bArr = tw6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        v2f.p(vc3Var.x.isEmpty());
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
            bundle.setClassLoader(n17.class.getClassLoader());
        }
    }

    public static n17 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new n17(context);
                }
            }
        }
        return f;
    }

    public static void g0(yf4 yf4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            yf4Var.b(str, "aqs.".concat(str2)).createNewFile();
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
        od9 V;
        int Q = Q(i);
        ((oi2) this.c).A(Q);
        RecyclerView recyclerView = (RecyclerView) ((fw8) this.b).b;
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
                        if (lt5.class.isAssignableFrom(cls)) {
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
            fw8 fw8Var = (fw8) this.b;
            od9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) fw8Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = jnc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (c8f.b()) {
            try {
                c8f.a(cls.getSimpleName());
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
                lt5 lt5Var = (lt5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = lt5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = lt5Var.b((Context) this.d);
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
        ub6 ub6Var;
        u17 u17Var = (u17) ((WeakReference) this.d).get();
        if (u17Var == null) {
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
            ub6Var = (ub6) atomicReference.get();
        } while (ub6Var.isDone());
        ub6Var.b(new po1(this, u17Var, pu2Var, (byte) 26), nq3.a);
    }

    public final void F0() {
        u17 u17Var = (u17) ((WeakReference) this.d).get();
        if (u17Var != null) {
            v2f.p(Looper.myLooper() == u17Var.l.getLooper());
        }
    }

    public final void G(final t07 t07Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(t07Var);
        if (pu2Var != null) {
            final el8 el8Var = pu2Var.g;
            pu2Var.g = el8.b;
            pu2Var.c.add(new ou2(t07Var, el8Var) { // from class: nu2
                public final /* synthetic */ t07 b;

                @Override // ou2
                public final ub6 run() {
                    u17 u17Var = (u17) ((WeakReference) n17.this.d).get();
                    if (u17Var != null) {
                        u17Var.n(this.b);
                    }
                    return wr5.b;
                }
            });
            if (pu2Var.f) {
                return;
            }
            pu2Var.f = true;
            F(pu2Var);
        }
    }

    public final qt3 H(bx6 bx6Var) {
        vc3 vc3Var;
        bx6Var.b.getClass();
        tw6 tw6Var = bx6Var.b.c;
        if (tw6Var == null) {
            return qt3.u;
        }
        synchronized (this.b) {
            if (!tw6Var.equals((tw6) this.c)) {
                this.c = tw6Var;
                this.d = A(tw6Var);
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
        switch (((qkc) this.c).a) {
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
        km6 km6Var = (km6) this.b;
        int i = km6Var.a;
        int i2 = km6Var.b;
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
            byte[] b = km6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            throw nr7.a();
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
        byte[] a = km6Var.a();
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
        return ((RecyclerView) ((fw8) this.b).b).getChildAt(Q(i));
    }

    public final int L() {
        return ((RecyclerView) ((fw8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final is5 M() {
        F0();
        return is5.q(((bt) this.b).values());
    }

    public final t07 N(Object obj) {
        F0();
        return (t07) ((bt) this.b).get(obj);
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
        int childCount = ((RecyclerView) ((fw8) this.b).b).getChildCount();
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

    public final tz0 S(t07 t07Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(t07Var);
        if (pu2Var != null) {
            return pu2Var.b;
        }
        return null;
    }

    public final View T(int i) {
        return ((RecyclerView) ((fw8) this.b).b).getChildAt(i);
    }

    public final int U() {
        return ((RecyclerView) ((fw8) this.b).b).getChildCount();
    }

    public final boolean V() {
        return ((IOException) this.d) != null;
    }

    public final void W(View view) {
        ((ArrayList) this.d).add(view);
        fw8 fw8Var = (fw8) this.b;
        od9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) fw8Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = jnc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
            } else {
                WeakHashMap weakHashMap2 = jnc.a;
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
    public final void X(y83 y83Var, Uri uri, Map map, long j, long j2, l19 l19Var) {
        ea4 ea4Var;
        bd3 bd3Var = new bd3(y83Var, j, j2);
        this.d = bd3Var;
        if (((ea4) this.c) != null) {
            return;
        }
        ea4[] f2 = ((ha4) this.b).f(uri, map);
        int length = f2.length;
        gs5 gs5Var = is5.b;
        e3e.b(length, "expectedSize");
        fs5 fs5Var = new fs5(length);
        boolean z = true;
        byte b = 0;
        if (f2.length == 1) {
            ea4Var = f2[0];
            this.c = ea4Var;
        } else {
            int length2 = f2.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                ea4 ea4Var2 = f2[i];
                try {
                } catch (EOFException unused) {
                    if (((ea4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((ea4) this.c) == null && bd3Var.d != j) {
                        z = false;
                    }
                    v2f.p(z);
                    bd3Var.f = 0;
                    throw th;
                }
                if (ea4Var2.c(bd3Var)) {
                    this.c = ea4Var2;
                    bd3Var.f = 0;
                    break;
                }
                fs5Var.d(ea4Var2.e());
                if (((ea4) this.c) == null) {
                }
                boolean z2 = true;
                v2f.p(z2);
                bd3Var.f = 0;
                i++;
            }
            ea4 ea4Var3 = (ea4) this.c;
            if (ea4Var3 == null) {
                String str = "None of the available extractors (" + new re3(", ").e(jze.b(is5.r(f2), new n41(b))) + ") could read the stream.";
                uri.getClass();
                throw new yfc(str, fs5Var.f());
            }
            ea4Var = ea4Var3;
        }
        ea4Var.f(l19Var);
    }

    public final boolean Y(t07 t07Var) {
        F0();
        return ((bt) this.c).get(t07Var) != null;
    }

    public final boolean Z() {
        return ((me6) this.c) != null;
    }

    public final void a(Object obj, t07 t07Var, uea ueaVar, el8 el8Var) {
        bt btVar = (bt) this.c;
        F0();
        t07 N = N(obj);
        if (N != null) {
            pu2 pu2Var = (pu2) btVar.get(N);
            pu2Var.getClass();
            pu2Var.d = ueaVar;
            pu2Var.e = el8Var;
            return;
        }
        ((bt) this.b).put(obj, t07Var);
        wxb wxbVar = wxb.a;
        c8c c8cVar = c8c.b;
        u17 u17Var = (u17) ((WeakReference) this.d).get();
        if (u17Var != null) {
            u17Var.t();
            tl8 tl8Var = u17Var.t;
            wxbVar = tl8Var.T0();
            if (tl8Var.m0(30)) {
                c8cVar = tl8Var.f0();
            }
        }
        tz0 tz0Var = new tz0();
        tz0Var.c = new Object();
        tz0Var.d = new bt(0);
        btVar.put(t07Var, new pu2(obj, tz0Var, ueaVar, el8Var, wxbVar, c8cVar));
    }

    public final boolean a0(t07 t07Var, int i) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(t07Var);
        u17 u17Var = (u17) ((WeakReference) this.d).get();
        if (pu2Var == null || !pu2Var.e.a(i) || u17Var == null) {
            return false;
        }
        u17Var.t();
        return u17Var.t.q().a(i);
    }

    @Override // fdb
    public final void c(ArrayList arrayList) {
        kd1 kd1Var = (kd1) this.c;
        if (kd1Var.getParent() == null) {
            ((fd1) this.d).b.i();
        } else {
            kd1Var.setSegments(arrayList);
        }
    }

    public final boolean c0(t07 t07Var, int i) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(t07Var);
        if (pu2Var != null) {
            uea ueaVar = pu2Var.d;
            ueaVar.getClass();
            v2f.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = ueaVar.a.iterator();
            while (it.hasNext()) {
                if (((tea) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // he8
    public final boolean d() {
        return true;
    }

    public final boolean d0(t07 t07Var, tea teaVar) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(t07Var);
        if (pu2Var == null) {
            return false;
        }
        us5 us5Var = pu2Var.d.a;
        teaVar.getClass();
        return us5Var.contains(teaVar) || ro2.i(teaVar.b);
    }

    @Override // fdb
    public final void e(long j, long j2, boolean z) {
        ((gd1) this.b).h(j, j2, z);
    }

    public final void f(t07 t07Var, int i, ou2 ou2Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(t07Var);
        if (pu2Var != null) {
            el8 el8Var = pu2Var.g;
            el8Var.getClass();
            dl8 dl8Var = new dl8(el8Var);
            dl8Var.a.b(i);
            pu2Var.g = dl8Var.b();
            pu2Var.c.add(ou2Var);
        }
    }

    @Override // qe6
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        me6 me6Var = (me6) this.c;
        if (me6Var != null) {
            int i = me6Var.a;
            IOException iOException2 = me6Var.e;
            if (iOException2 != null && me6Var.f > i) {
                throw iOException2;
            }
        }
    }

    @Override // fdb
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
        new b41(ed1Var.k(), ed1Var.l()).Q(R.raw.error, 36, of6.M0(2131744349, null)).k(true);
    }

    public final void h0(oe6 oe6Var) {
        af9 af9Var = (af9) this.b;
        me6 me6Var = (me6) this.c;
        if (me6Var != null) {
            me6Var.a(true);
        }
        if (oe6Var != null) {
            af9Var.execute(new fw3(oe6Var, (byte) 24));
        }
        u95 u95Var = af9Var.b;
        af9Var.a.shutdown();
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
        nl8 nl8Var = (nl8) ((HashMap) this.b).remove(ujVar);
        nl8Var.getClass();
        ce3 ce3Var = (ce3) ((de3) this.d).o.get(nl8Var);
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
            recyclerView = (RecyclerView) ((fw8) this.b).b;
            if (size < 0) {
                break;
            }
            od9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = jnc.a;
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
    @Override // p99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        float f2;
        fa9 fa9Var;
        ca9 k;
        float f3;
        int i;
        float f4;
        bw1 bw1Var = (bw1) this.d;
        gg0 L6 = bw1Var.L6(((s87) this.b).e1(), true);
        float f5 = 0.0f;
        if (L6 instanceof ld2) {
            fa9 fa9Var2 = ((ld2) L6).O;
            ca9 k2 = fa9Var2.k(ea9Var);
            if (k2 == null) {
                f4 = 0.0f;
                f2 = f5;
                f5 = f4;
                bw1Var.wb(L6, (s87) this.b, (q99) this.c, view, f2, f5, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
            }
            f5 = fa9Var2.b + k2.w + (k2.z / 2.0f);
            f3 = fa9Var2.c + k2.x;
            i = k2.A;
        } else if (!(L6 instanceof em1) || (k = (fa9Var = ((em1) L6).F0).k(ea9Var)) == null) {
            f2 = 0.0f;
            bw1Var.wb(L6, (s87) this.b, (q99) this.c, view, f2, f5, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
        } else {
            f5 = fa9Var.b + k.w + (k.z / 2.0f);
            f3 = fa9Var.c + k.x;
            i = k.A;
        }
        f4 = f3 + (i / 2.0f);
        f2 = f5;
        f5 = f4;
        bw1Var.wb(L6, (s87) this.b, (q99) this.c, view, f2, f5, ea9Var, false, (ea9Var == null && ea9Var.a) ? true : z, z2, false);
    }

    public final void k0(t07 t07Var) {
        ArrayList arrayList;
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).remove(t07Var);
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
                ((vda) obj).o();
            }
            u17 u17Var = (u17) ((WeakReference) this.d).get();
            if (u17Var == null || u17Var.i()) {
                return;
            }
            gic.X(u17Var.l, new mu2(u17Var, t07Var, b));
        }
    }

    @Override // p99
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

    @Override // p99
    public final boolean m() {
        return false;
    }

    @Override // q22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    public final void n0(boolean z) {
        ((a17) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw my6.l(it);
        }
    }

    public final void o(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((fw8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : Q(i);
        ((oi2) this.c).z(childCount, z);
        if (z) {
            W(view);
        }
        recyclerView.addView(view, childCount);
        od9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        rc9 rc9Var = recyclerView.x;
        if (rc9Var != null && V != null) {
            rc9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((bd9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void o0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            g7d.j("Null backendName");
        }
    }

    @Override // he8
    public final void q() {
        ((c52) this.c).f0.z();
    }

    public final void q0(z07 z07Var, Handler handler) {
        a17 a17Var = (a17) this.b;
        if (z07Var == null) {
            a17Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        a17Var.d(z07Var, handler);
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
            ef9 ef9Var = zi2Var2.a;
            u2f.e("Must be called from the main thread.");
            ef9Var.i.remove(zi2Var2);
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

    @Override // he8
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
            bda bdaVar = new bda();
            arrayList2.add(bdaVar);
            if (obj instanceof ks6) {
                ks6 ks6Var = (ks6) obj;
                String str = ks6Var.h;
                if (str != null) {
                    bdaVar.c = str;
                } else {
                    bdaVar.c = ks6Var.I;
                }
                bdaVar.e = ks6Var.c;
                bdaVar.f = ks6Var.g;
                bdaVar.k = ks6Var.s;
                bdaVar.o = ks6Var.b;
                CharSequence charSequence = ks6Var.a;
                bdaVar.d = charSequence != null ? charSequence.toString() : null;
                bdaVar.i = ks6Var.n;
                bdaVar.j = ks6Var.r;
                bdaVar.h = ks6Var.x;
            }
        }
        qj.X(w22Var.N2, w22Var.k0(), arrayList2.size() + w22Var.f0(), new o42(c52Var, arrayList2, z2, i, (byte) 0));
    }

    public final void s0(MediaMetadataCompat mediaMetadataCompat) {
        a17 a17Var = (a17) this.b;
        a17Var.h = mediaMetadataCompat;
        MediaSession mediaSession = a17Var.a;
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
        RecyclerView recyclerView = (RecyclerView) ((fw8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : Q(i);
        ((oi2) this.c).z(childCount, z);
        if (z) {
            W(view);
        }
        od9 V = RecyclerView.V(view);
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
        mhb mhbVar;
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
            if (next instanceof ks6) {
                vdb l = vdb.l((ks6) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                nhb D = nhb.D(hs0Var.a.getParentActivity(), hs0Var.b);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (yg7.s1(i4).w2()) {
                        i5.b(i4);
                    } else {
                        D.w0 = j3;
                        D.x0 = str;
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (mhbVar = D.n) != null && mhbVar.getParent() == null) {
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
                        ahb ahbVar = D.i0;
                        boolean z5 = D.K;
                        ahbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        ol.f2(D.b);
                        vdb vdbVar = D.L1;
                        if (vdbVar != null) {
                            D.d1.setText(vdbVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.c1.b(false, false);
                        D.c1.b(true, true);
                        D.e(1.0f, true, new wfb(D, (byte) 27));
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

    @Override // p99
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
            a17 r8 = (a17) r8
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
            eo5 r2 = (eo5) r2     // Catch: java.lang.Throwable -> L8b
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
            android.media.session.PlaybackState$Builder r1 = uk8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            uk8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            uk8.u(r1, r2)
            long r2 = r9.e
            uk8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            uk8.v(r1, r0)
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
            android.media.session.PlaybackState$CustomAction$Builder r5 = uk8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            uk8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = uk8.b(r5)
        L71:
            uk8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            uk8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            vk8.b(r1, r0)
            android.media.session.PlaybackState r0 = uk8.c(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: n17.u0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final qb0 v() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((vr8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new qb0((String) this.b, (byte[]) this.c, (vr8) this.d);
        }
        jnb.g("Missing required properties:".concat(str));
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
                    nf6.i("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", my6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        a17 a17Var = (a17) this.b;
        MediaSession mediaSession = a17Var.a;
        a17Var.g = arrayList;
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
                queueItem = j17.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void w() {
        me6 me6Var = (me6) this.c;
        me6Var.getClass();
        me6Var.a(false);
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
            a17 r3 = (a17) r3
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
            eo5 r2 = (eo5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: n17.w0(int):void");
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
            a17 r3 = (a17) r3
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
            eo5 r2 = (eo5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: n17.x0(int):void");
    }

    public final void y0(ne6 ne6Var, ke6 ke6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        me6 me6Var = new me6(this, myLooper, ne6Var, ke6Var, i, SystemClock.elapsedRealtime());
        v2f.p(((me6) this.c) == null);
        this.c = me6Var;
        me6Var.b();
    }

    @Override // q22
    public final boolean z0() {
        return true;
    }

    @Override // q22
    public final void R() {
    }

    @Override // he8
    public final void b() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // p99
    public final void r() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // he8
    public final void j(Editable editable) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    public /* synthetic */ n17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ n17(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ n17(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public n17(CastDevice castDevice, btf btfVar) {
        this.a = (byte) 15;
        u2f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = btfVar;
    }

    public n17(qkc qkcVar) {
        this.a = (byte) 9;
        rk0 rk0Var = new rk0();
        rk0Var.c = true;
        this.b = rk0Var;
        this.c = qkcVar;
    }

    public n17(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new e23(executorService);
        this.c = new e23(executorService);
        Tasks.forResult(null);
        this.d = new e23(executorService2);
    }

    public n17(km6 km6Var) {
        this.a = (byte) 4;
        this.b = km6Var;
        this.c = w;
        this.d = new int[32];
    }

    public n17() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public n17(fw8 fw8Var) {
        this.a = (byte) 21;
        this.b = fw8Var;
        this.c = new oi2((byte) 0);
        this.d = new ArrayList();
    }

    public n17(yf4 yf4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = yf4Var;
    }

    public n17(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public n17(u17 u17Var) {
        this.a = (byte) 25;
        this.b = new bt(0);
        this.c = new bt(0);
        this.d = new WeakReference(u17Var);
    }

    public n17(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public n17(byte[] bArr, ub6 ub6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = ub6Var;
    }

    public n17(jx6 jx6Var, ub6 ub6Var) {
        this.a = (byte) 12;
        this.b = jx6Var.k;
        this.c = jx6Var.n;
        this.d = ub6Var;
    }

    public n17(m30[] m30VarArr) {
        this.a = (byte) 27;
        uqa uqaVar = new uqa();
        uqaVar.m = 0;
        uqaVar.o = 0;
        uqaVar.p = 0;
        byte[] bArr = gic.b;
        uqaVar.n = bArr;
        uqaVar.q = bArr;
        yta ytaVar = new yta();
        ytaVar.b = 1.0f;
        ytaVar.c = 1.0f;
        i30 i30Var = i30.e;
        ytaVar.d = i30Var;
        ytaVar.e = i30Var;
        ytaVar.f = i30Var;
        ytaVar.g = i30Var;
        ByteBuffer byteBuffer = m30.a;
        ytaVar.j = byteBuffer;
        ytaVar.k = byteBuffer;
        m30[] m30VarArr2 = new m30[m30VarArr.length + 2];
        this.b = m30VarArr2;
        System.arraycopy(m30VarArr, 0, m30VarArr2, 0, m30VarArr.length);
        this.c = uqaVar;
        this.d = ytaVar;
        m30VarArr2[m30VarArr.length] = uqaVar;
        m30VarArr2[m30VarArr.length + 1] = ytaVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n17(String str) {
        this((Object) new af9(Executors.newSingleThreadExecutor(new gt2(r4, (byte) 1)), new u95((byte) 23)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = gic.a;
    }

    public n17(uu2 uu2Var) {
        this.a = (byte) 6;
        this.b = uu2Var;
        this.c = Choreographer.getInstance();
        this.d = new zn(this, (byte) 0);
    }

    public n17(c52 c52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = c52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ n17(byte b) {
        this.a = b;
    }

    public n17(de3 de3Var, nl8 nl8Var) {
        this.a = (byte) 29;
        this.d = de3Var;
        this.b = new HashMap();
        this.c = nl8Var;
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
