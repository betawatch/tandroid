// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.SurfaceTexture;
import android.media.metrics.LogSessionId;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class us4 implements cv4, n42, a26, q9b, h95, hwd, yg9, xj6, hx9, ple, ie9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public us4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                break;
            case 14:
                this.b = new sl2((byte) 22);
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    @Override // xj6
    public final void A() {
        ((hs9) this.b).g((is9) this.c);
    }

    public final void B(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.B(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void D(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.D(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void E(yx4 yx4Var, boolean z) {
        bz4 bz4Var = (bz4) this.b;
        Context context = bz4Var.w.b;
        yx4 yx4Var2 = bz4Var.y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.E(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // h95
    public final EGLSurface F(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return ylf.i(eGLContext, eGLDisplay);
    }

    @Override // yg9
    public final void F0(zg9 zg9Var) {
        an.F2(zg9Var);
        ((Runnable) this.c).run();
    }

    @Override // hx9
    public final void G(ix9 ix9Var, int i, int i2) {
        qpd F0;
        nw9 nw9Var = (nw9) this.b;
        if (((ow9) this.c).d || i == i2 || (F0 = nw9Var.F0()) == null) {
            return;
        }
        if (F0.w() && F0.W == nw9Var.Y0()) {
            return;
        }
        ix9Var.post(new b21(this, ix9Var, i2, F0, nw9Var, i, (byte) 3));
    }

    @Override // h95
    public final void H(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            ylf.k(eGLContext, eGLDisplay);
        }
    }

    @Override // n42
    public final boolean I() {
        return false;
    }

    @Override // hx9
    public final void I1(ix9 ix9Var) {
        ((nw9) this.b).s();
    }

    public final void J(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.J(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // n42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var = (t42) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = t42Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            t17 t17Var = (t17) selectedPhotos.values().iterator().next();
            String str = t17Var.h;
            if (str == null) {
                str = t17Var.I;
            }
            rb6 rb6Var = (rb6) this.c;
            rb6Var.U(rb6Var.X(str, true));
            t42Var.dismiss();
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    public final void K(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.K(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // n42
    public final boolean K0() {
        System.currentTimeMillis();
        return true;
    }

    public final void L(yx4 yx4Var, Bundle bundle, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.L(yx4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // hx9
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    public final void O(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.O(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void P(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.P(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void Q(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.Q(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // hx9
    public final boolean Q1(boolean z) {
        return false;
    }

    public final void R(String str, PrintWriter printWriter) {
        un6 un6Var = (un6) this.c;
        if (un6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            o7b o7bVar = un6Var.b;
            if (i >= o7bVar.c) {
                return;
            }
            tn6 tn6Var = (tn6) o7bVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(un6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(tn6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(tn6Var.l);
            zff zffVar = tn6Var.l;
            String concat2 = concat.concat("  ");
            zffVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(zffVar.a);
            if (zffVar.b || zffVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(zffVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(zffVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (zffVar.c || zffVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(zffVar.c);
                printWriter.print(" mReset=");
                printWriter.println(zffVar.d);
            }
            if (zffVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(zffVar.g);
                printWriter.print(" waiting=");
                zffVar.g.getClass();
                printWriter.println(false);
            }
            if (zffVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(zffVar.h);
                printWriter.print(" waiting=");
                zffVar.h.getClass();
                printWriter.println(false);
            }
            if (tn6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(tn6Var.n);
                h61 h61Var = tn6Var.n;
                String concat3 = concat.concat("  ");
                h61Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(h61Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            zff zffVar2 = tn6Var.l;
            Object obj = tn6Var.e;
            Object obj2 = obj != lx7.k ? obj : null;
            zffVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(concat);
            printWriter.print("mStarted=");
            printWriter.println(tn6Var.c > 0);
            i++;
        }
    }

    public final void T(int[] iArr, int i) {
        int i2;
        e45 e45Var = (e45) this.b;
        if (i <= 0) {
            po6.j("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            po6.j("No data bytes provided");
            return;
        }
        int length2 = iArr.length;
        short s = e45Var.e;
        short s2 = e45Var.e;
        if (length2 >= s) {
            po6.j("Block length exceeds field size");
            return;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i4 < 0 || i4 >= s2) {
                bt7.i(iArr[i3], "Invalid data value: ");
                return;
            }
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            f45 f45Var = (f45) w50.g(1, arrayList);
            int i5 = (e45Var.g ? 1 : 0) % (s2 - 1);
            for (int size = arrayList.size(); size <= i; size++) {
                int i6 = (size - 1) + i5;
                int[] iArr2 = e45Var.a;
                if (i6 < 0 || i6 >= iArr2.length) {
                    int i7 = s2 - 1;
                    int i8 = i6 % i7;
                    if (i8 < 0) {
                        i8 += i7;
                    }
                    i2 = iArr2[i8];
                } else {
                    i2 = iArr2[i6];
                }
                f45Var = f45Var.f(new f45(e45Var, new int[]{1, i2}));
                arrayList.add(f45Var);
            }
        }
        f45 f45Var2 = (f45) arrayList.get(i);
        int[] iArr3 = new int[length];
        System.arraycopy(iArr, 0, iArr3, 0, length);
        if (length == 0) {
            lf8.d();
            return;
        }
        if (length > 1 && iArr3[0] == 0) {
            int i9 = 1;
            while (i9 < length && iArr3[i9] == 0) {
                i9++;
            }
            if (i9 == length) {
                iArr3 = new int[]{0};
            } else {
                int i10 = length - i9;
                int[] iArr4 = new int[i10];
                System.arraycopy(iArr3, i9, iArr4, 0, i10);
                iArr3 = iArr4;
            }
        }
        if (i < 0) {
            lf8.d();
            return;
        }
        int d = e45Var.d(1);
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3 + i];
        for (int i11 = 0; i11 < length3; i11++) {
            iArr5[i11] = e45Var.f(iArr3[i11], d);
        }
        f45 f45Var3 = new f45(e45Var, iArr5);
        if (!e45Var.equals(f45Var2.a)) {
            po6.j("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (f45Var2.d()) {
            po6.j("Divide by 0");
            return;
        }
        f45 f45Var4 = e45Var.c;
        int c = e45Var.c(f45Var2.b(f45Var2.c()));
        while (f45Var3.c() >= f45Var2.c() && !f45Var3.d()) {
            int c2 = f45Var3.c() - f45Var2.c();
            int e = e45Var.e(f45Var3.b(f45Var3.c()), c);
            f45 g = f45Var2.g(c2, e);
            f45Var4 = f45Var4.a(e45Var.a(c2, e));
            f45Var3 = f45Var3.a(g);
        }
        int[] iArr6 = new f45[]{f45Var4, f45Var3}[1].b;
        int length4 = i - iArr6.length;
        for (int i12 = 0; i12 < length4; i12++) {
            iArr[length + i12] = 0;
        }
        System.arraycopy(iArr6, 0, iArr, length + length4, iArr6.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory U(String str) {
        Bundle bundle;
        PackageManager packageManager;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.c = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public final synchronized Map V() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final boolean W(wb7 wb7Var, String str) {
        int i = wb7Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, wb7Var.a) == 0 : context.checkPermission(str, i, wb7Var.c) == 0;
    }

    public final void X(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        rh8 rh8Var = ((ch8) this.c).a;
        if (equals) {
            rh8Var.Z1(true, str2, (s28) this.b, this, rh8Var.F1);
        } else {
            rh8Var.Y1(true, false);
        }
    }

    @Override // hwd
    public final void Y(boolean z, float f) {
        vp8 vp8Var = (vp8) this.b;
        fu8 fu8Var = (fu8) this.c;
        rle rleVar = fu8Var.d;
        if (rleVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * rleVar.U());
            fu8Var.e = U;
            fu8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            an.r(vp8Var);
            an.i3(vp8Var, 120L);
        }
    }

    public final void Z(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        an8 an8Var = (an8) this.c;
        ewb ewbVar = an8Var.e;
        ewb.E1 = f;
        dwb dwbVar = ewbVar.D0;
        if (dwbVar != null) {
            dwbVar.setSpeed(f);
        }
        fn8 fn8Var = an8Var.x;
        int i = fn8.I3;
        fn8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    @Override // xj6
    public final void a() {
        ((hs9) this.b).a();
    }

    public final void a0(int i) {
        try {
            whg whgVar = (whg) this.b;
            Parcel R = whgVar.R();
            R.writeInt(i);
            whgVar.V(R, 16);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override // hx9
    public final void a1(CharSequence charSequence) {
        ((nw9) this.b).N0(charSequence);
    }

    @Override // h95
    public final EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext b = ((sl2) this.b).b(eGLDisplay, i, iArr);
        this.c = b;
        return b;
    }

    @Override // yg9
    public final void c(String str) {
        ((qhe) this.b).a(str);
    }

    public final void d(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(qz6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override // hx9
    public final void e(ix9 ix9Var) {
        ((nw9) this.b).e(ix9Var);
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
    @Override // cv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dv4 dv4Var, p13 p13Var) {
        jv4 jv4Var;
        int i;
        Throwable th;
        pv4 pv4Var;
        int i2;
        mv4 mv4Var;
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj = l23.a;
        switch (b) {
            case 1:
                if (p13Var instanceof jv4) {
                    jv4Var = (jv4) p13Var;
                    int i3 = jv4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        jv4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = jv4Var.a;
                        i = jv4Var.b;
                        if (i != 0) {
                            q5h.b(obj2);
                            cv4 cv4Var = (cv4) this.b;
                            jv4Var.d = this;
                            jv4Var.e = dv4Var;
                            jv4Var.b = 1;
                            obj2 = uug.a(cv4Var, dv4Var, jv4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    q5h.b(obj2);
                                    return rdeVar;
                                }
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            dv4Var = jv4Var.e;
                            this = jv4Var.d;
                            q5h.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return rdeVar;
                        }
                        f2b f2bVar = (f2b) this.c;
                        jv4Var.d = null;
                        jv4Var.e = null;
                        jv4Var.b = 2;
                        if (f2bVar.a(dv4Var, th, jv4Var) != obj) {
                            return rdeVar;
                        }
                        return obj;
                    }
                }
                jv4Var = new jv4(this, p13Var);
                Object obj22 = jv4Var.a;
                i = jv4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (p13Var instanceof pv4) {
                    pv4Var = (pv4) p13Var;
                    int i4 = pv4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        pv4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = pv4Var.a;
                        i2 = pv4Var.b;
                        if (i2 != 0) {
                            q5h.b(obj3);
                            ti4 ti4Var = (ti4) this.b;
                            mv4 mv4Var2 = new mv4((sc3) this.c, dv4Var);
                            try {
                                pv4Var.d = mv4Var2;
                                pv4Var.b = 1;
                                return ti4Var.f(mv4Var2, pv4Var) == obj ? obj : rdeVar;
                            } catch (i1 e) {
                                e = e;
                                mv4Var = mv4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mv4Var = pv4Var.d;
                            try {
                                q5h.b(obj3);
                                return rdeVar;
                            } catch (i1 e2) {
                                e = e2;
                            }
                        }
                        if (e.a != mv4Var) {
                            return rdeVar;
                        }
                        throw e;
                    }
                }
                pv4Var = new pv4(this, p13Var);
                Object obj32 = pv4Var.a;
                i2 = pv4Var.b;
                if (i2 != 0) {
                }
                if (e.a != mv4Var) {
                }
        }
    }

    @Override // je9
    public final Object get() {
        return new rta((qua) ((ie9) this.b).get(), (qua) ((ie9) this.c).get());
    }

    @Override // xj6
    public final boolean h() {
        return false;
    }

    @Override // xj6
    public final boolean i(float f) {
        return false;
    }

    @Override // h95
    public final EGLSurface j(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((sl2) this.b).j(eGLDisplay, obj, i, z);
    }

    public final lz l(l14 l14Var, Looper looper, kz kzVar, jz jzVar) {
        switch (this.a) {
            case 6:
                return new jy5((Context) this.b, l14Var, kzVar, (gc3) this.c, jzVar.b);
            default:
                if (l14.d(l14Var.a)) {
                    return new mqa((oqa) this.c, l14Var.d);
                }
                gf3 gf3Var = (gf3) this.b;
                l67 l67Var = l14Var.a;
                Context context = gf3Var.a;
                String a = x9h.a(context, l67Var);
                if (a != null && vt7.k(a)) {
                    g67 g67Var = l67Var.b;
                    g67Var.getClass();
                    if (g67Var.h != -9223372036854775807L) {
                        us4 us4Var = gf3Var.e;
                        if (us4Var == null) {
                            us4Var = new us4(context, gf3Var.c, (byte) 6);
                            gf3Var.e = us4Var;
                        }
                        return us4Var.l(l14Var, looper, kzVar, jzVar);
                    }
                }
                fd4 fd4Var = gf3Var.f;
                if (fd4Var == null) {
                    fd4Var = new fd4(context, gf3Var.b, gf3Var.d);
                    gf3Var.f = fd4Var;
                }
                Context context2 = fd4Var.a;
                l14Var.getClass();
                qg3 qg3Var = new qg3();
                synchronized (qg3Var) {
                }
                qg3Var.b();
                vh3 vh3Var = new vh3(context2, qg3Var);
                vh3Var.d = true;
                om0 om0Var = fd4Var.b;
                int i = jzVar.a;
                ri3 ri3Var = fd4Var.c;
                LogSessionId logSessionId = fd4Var.d;
                qh3 qh3Var = (qh3) fd4Var.e.get();
                kb0 kb0Var = new kb0();
                kb0Var.c = context2;
                kb0Var.d = l14Var;
                ta7 ta7Var = new ta7((Object) om0Var, (byte) 15);
                kb0Var.e = ta7Var;
                kb0Var.g = vh3Var;
                wi3 wi3Var = ri3Var.a;
                bj3 bj3Var = new bj3(context2);
                bj3Var.m(wi3Var);
                dd4 dd4Var = new dd4(context2, new hd4(l14Var, ta7Var, i, kzVar, logSessionId));
                i4h.q(!dd4Var.A);
                dd4Var.d = new th3(vh3Var, (byte) 2);
                dd4Var.d(bj3Var);
                dd4Var.c(qh3Var);
                i4h.q(!dd4Var.A);
                looper.getClass();
                dd4Var.i = looper;
                i4h.q(!dd4Var.A);
                dd4Var.v = ConnectionsManager.DEFAULT_DATACENTER_ID;
                i4h.q(!dd4Var.A);
                dd4Var.w = ConnectionsManager.DEFAULT_DATACENTER_ID;
                i4h.q(!dd4Var.A);
                dd4Var.x = ConnectionsManager.DEFAULT_DATACENTER_ID;
                i4h.q(!dd4Var.A);
                dd4Var.z = false;
                dd4Var.b();
                td4 a2 = dd4Var.a();
                kb0Var.f = a2;
                a2.m.a(new gd4(kb0Var, kzVar, (byte) 0));
                kb0Var.a = (byte) 0;
                kb0Var.b = -9223372036854775807L;
                return kb0Var;
        }
    }

    @Override // q9b
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        q9b[] q9bVarArr = (q9b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            q9b q9bVar = q9bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = q9bVar.o(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((sr5) this.c).o(stackTraceElementArr2) : stackTraceElementArr2;
    }

    @Override // ple
    public final void onError(rle rleVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i <= 0) {
            mk4.g(exc, true);
        } else {
            secretMediaViewer.d0 = i - 1;
            an.i3(new wy9(this, (File) this.b, (byte) 27), 100L);
        }
    }

    @Override // ple
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.e0) {
            return;
        }
        secretMediaViewer.e0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // ple
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        ufa ufaVar = secretMediaViewer.k1;
        if (secretMediaViewer.H == null || secretMediaViewer.j0 == null) {
            return;
        }
        an.r(ufaVar);
        an.h3(ufaVar);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
        if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
            secretMediaViewer.x.setVisibility(0);
        }
        if (secretMediaViewer.H.c0() && i != 4) {
            if (secretMediaViewer.I) {
                return;
            }
            secretMediaViewer.I = true;
        } else if (secretMediaViewer.I) {
            secretMediaViewer.I = false;
            if (i == 4) {
                secretMediaViewer.L = true;
                if (secretMediaViewer.M) {
                    secretMediaViewer.c(true, !secretMediaViewer.s1);
                } else {
                    secretMediaViewer.H.p0(0L, false);
                    secretMediaViewer.H.g0();
                }
            }
        }
    }

    @Override // ple
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ple
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gz gzVar = ((SecretMediaViewer) this.c).x;
        if (gzVar != null) {
            gzVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    @Override // hx9
    public final boolean p() {
        return ((nw9) this.b).d1();
    }

    public final void q(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.q(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void r(yx4 yx4Var, boolean z) {
        bz4 bz4Var = (bz4) this.b;
        Context context = bz4Var.w.b;
        yx4 yx4Var2 = bz4Var.y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.r(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // n42
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((fg6) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 16:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.c.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb2.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // h95
    public final o95 u(int i, int i2, int i3) {
        return ((sl2) this.b).u(i, i2, i3);
    }

    @Override // hx9
    public final void v(int i, int i2) {
        ((nw9) this.b).n1(i, i2);
    }

    public final void w(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.w(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // hx9
    public final boolean w0(ix9 ix9Var) {
        return false;
    }

    public final void x(yx4 yx4Var, boolean z) {
        yx4 yx4Var2 = ((bz4) this.b).y;
        if (yx4Var2 != null) {
            yx4Var2.p().o.x(yx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                zwd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // a26
    public final z16 y(ti4 ti4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) ti4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new yy6(ti4Var, (ArrayList) this.b, arrayList);
    }

    @Override // hx9
    public final void z1(Editable editable) {
        ((ow9) this.c).i();
        ((nw9) this.b).C1();
    }

    @Override // ple
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // n42
    public final void N() {
    }

    @Override // hwd
    public final void S() {
    }

    @Override // hwd
    public final void T1() {
    }

    @Override // xj6
    public final void k() {
    }

    @Override // n42
    public final void m0() {
    }

    @Override // hx9
    public final void x0() {
    }

    @Override // hwd
    public final void D1(float f) {
    }

    @Override // n42
    public final void E0(TLRPC.User user) {
    }

    @Override // hwd
    public final void H0(float f) {
    }

    @Override // hwd
    public final void R1(float f) {
    }

    @Override // hwd
    public final void X0(long j) {
    }

    @Override // hwd
    public final void Z1(float f) {
    }

    @Override // hwd
    public final void c0(float f) {
    }

    @Override // hwd
    public final void e1(boolean z) {
    }

    @Override // xj6
    public final void g(boolean z) {
    }

    @Override // hwd
    public final void g2(long j) {
    }

    @Override // hwd
    public final void m(int i) {
    }

    @Override // ple
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ple
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ple
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // hwd
    public final void s0(boolean z) {
    }

    @Override // hwd
    public final void t(float f) {
    }

    @Override // hwd
    public final void t1(float f) {
    }

    @Override // hwd
    public final void z(float f) {
    }

    @Override // n42
    public final void z0(Object obj) {
    }

    public /* synthetic */ us4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ us4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ us4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public us4(whg whgVar) {
        this.a = (byte) 4;
        g4h.h(whgVar);
        this.b = whgVar;
    }

    @Override // hwd
    public final void C(long j, boolean z) {
    }

    @Override // hwd
    public final void C0(float f, int i) {
    }

    @Override // hwd
    public final void G1(float f, int i) {
    }

    @Override // hwd
    public final void b2(int i, long j) {
    }

    @Override // hwd
    public final void q1(float f, int i) {
    }

    public us4(bz4 bz4Var) {
        this.a = (byte) 3;
        this.b = bz4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public us4(q9b[] q9bVarArr) {
        this.a = (byte) 13;
        this.b = q9bVarArr;
        this.c = new sr5();
    }

    public us4(e45 e45Var) {
        this.a = (byte) 23;
        this.b = e45Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new f45(e45Var, new int[]{1}));
    }

    public us4(fg6 fg6Var, coe coeVar) {
        this.a = (byte) 8;
        this.b = fg6Var;
        this.c = (un6) new qs8(coeVar, un6.d).V0(un6.class);
    }

    public us4(fu8 fu8Var) {
        this.a = (byte) 20;
        this.c = fu8Var;
        this.b = new vp8(this, (byte) 13);
    }

    public /* synthetic */ us4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public us4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public us4(tq9 tq9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = t06.q(tq9Var);
        this.c = iArr;
    }

    @Override // n42
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
