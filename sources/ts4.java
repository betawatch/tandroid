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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ts4 implements bv4, m42, y16, r8b, g95, uud, xf9, vj6, iw9, ake, id9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ts4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                break;
            case 14:
                this.b = new rl2((byte) 22);
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    @Override // vj6
    public final void A() {
        ((ir9) this.b).g((jr9) this.c);
    }

    public final void B(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.B(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void D(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.D(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void E(xx4 xx4Var, boolean z) {
        az4 az4Var = (az4) this.b;
        Context context = az4Var.w.b;
        xx4 xx4Var2 = az4Var.y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.E(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // xf9
    public final void E0(yf9 yf9Var) {
        an.F2(yf9Var);
        ((Runnable) this.c).run();
    }

    @Override // g95
    public final EGLSurface F(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return qkf.i(eGLContext, eGLDisplay);
    }

    @Override // iw9
    public final void G(jw9 jw9Var, int i, int i2) {
        hod E0;
        ov9 ov9Var = (ov9) this.b;
        if (((pv9) this.c).d || i == i2 || (E0 = ov9Var.E0()) == null) {
            return;
        }
        if (E0.w() && E0.W == ov9Var.X0()) {
            return;
        }
        jw9Var.post(new a21(this, jw9Var, i2, E0, ov9Var, i, (byte) 3));
    }

    @Override // g95
    public final void H(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            qkf.k(eGLContext, eGLDisplay);
        }
    }

    @Override // iw9
    public final void H1(jw9 jw9Var) {
        ((ov9) this.b).s();
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s42 s42Var = (s42) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = s42Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            f17 f17Var = (f17) selectedPhotos.values().iterator().next();
            String str = f17Var.h;
            if (str == null) {
                str = f17Var.I;
            }
            pb6 pb6Var = (pb6) this.c;
            pb6Var.U(pb6Var.X(str, true));
            s42Var.dismiss();
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    public final void J(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.J(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // m42
    public final boolean J0() {
        System.currentTimeMillis();
        return true;
    }

    public final void K(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.K(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void L(xx4 xx4Var, Bundle bundle, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.L(xx4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // iw9
    public final boolean M(jw9 jw9Var) {
        return false;
    }

    public final void O(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.O(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void P(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.P(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void Q(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.Q(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // iw9
    public final boolean Q1(boolean z) {
        return false;
    }

    public final void R(String str, PrintWriter printWriter) {
        sn6 sn6Var = (sn6) this.c;
        if (sn6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            p6b p6bVar = sn6Var.b;
            if (i >= p6bVar.c) {
                return;
            }
            rn6 rn6Var = (rn6) p6bVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(sn6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(rn6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(rn6Var.l);
            kef kefVar = rn6Var.l;
            String concat2 = concat.concat("  ");
            kefVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(kefVar.a);
            if (kefVar.b || kefVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(kefVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(kefVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (kefVar.c || kefVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(kefVar.c);
                printWriter.print(" mReset=");
                printWriter.println(kefVar.d);
            }
            if (kefVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(kefVar.g);
                printWriter.print(" waiting=");
                kefVar.g.getClass();
                printWriter.println(false);
            }
            if (kefVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(kefVar.h);
                printWriter.print(" waiting=");
                kefVar.h.getClass();
                printWriter.println(false);
            }
            if (rn6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(rn6Var.n);
                g61 g61Var = rn6Var.n;
                String concat3 = concat.concat("  ");
                g61Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(g61Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            kef kefVar2 = rn6Var.l;
            Object obj = rn6Var.e;
            Object obj2 = obj != xw7.k ? obj : null;
            kefVar2.getClass();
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
            printWriter.println(rn6Var.c > 0);
            i++;
        }
    }

    public final void T(int[] iArr, int i) {
        int i2;
        d45 d45Var = (d45) this.b;
        if (i <= 0) {
            no6.j("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            no6.j("No data bytes provided");
            return;
        }
        int length2 = iArr.length;
        short s = d45Var.e;
        short s2 = d45Var.e;
        if (length2 >= s) {
            no6.j("Block length exceeds field size");
            return;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i4 < 0 || i4 >= s2) {
                ns7.i(iArr[i3], "Invalid data value: ");
                return;
            }
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            e45 e45Var = (e45) w50.g(1, arrayList);
            int i5 = (d45Var.g ? 1 : 0) % (s2 - 1);
            for (int size = arrayList.size(); size <= i; size++) {
                int i6 = (size - 1) + i5;
                int[] iArr2 = d45Var.a;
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
                e45Var = e45Var.f(new e45(d45Var, new int[]{1, i2}));
                arrayList.add(e45Var);
            }
        }
        e45 e45Var2 = (e45) arrayList.get(i);
        int[] iArr3 = new int[length];
        System.arraycopy(iArr, 0, iArr3, 0, length);
        if (length == 0) {
            le8.d();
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
            le8.d();
            return;
        }
        int d = d45Var.d(1);
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3 + i];
        for (int i11 = 0; i11 < length3; i11++) {
            iArr5[i11] = d45Var.f(iArr3[i11], d);
        }
        e45 e45Var3 = new e45(d45Var, iArr5);
        if (!d45Var.equals(e45Var2.a)) {
            no6.j("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (e45Var2.d()) {
            no6.j("Divide by 0");
            return;
        }
        e45 e45Var4 = d45Var.c;
        int c = d45Var.c(e45Var2.b(e45Var2.c()));
        while (e45Var3.c() >= e45Var2.c() && !e45Var3.d()) {
            int c2 = e45Var3.c() - e45Var2.c();
            int e = d45Var.e(e45Var3.b(e45Var3.c()), c);
            e45 g = e45Var2.g(c2, e);
            e45Var4 = e45Var4.a(d45Var.a(c2, e));
            e45Var3 = e45Var3.a(g);
        }
        int[] iArr6 = new e45[]{e45Var4, e45Var3}[1].b;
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

    public final boolean W(ib7 ib7Var, String str) {
        int i = ib7Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, ib7Var.a) == 0 : context.checkPermission(str, i, ib7Var.c) == 0;
    }

    @Override // uud
    public final void X(boolean z, float f) {
        vo8 vo8Var = (vo8) this.b;
        ft8 ft8Var = (ft8) this.c;
        cke ckeVar = ft8Var.d;
        if (ckeVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * ckeVar.U());
            ft8Var.e = U;
            ft8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            an.r(vo8Var);
            an.i3(vo8Var, 120L);
        }
    }

    public final void Y(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        rg8 rg8Var = ((cg8) this.c).a;
        if (equals) {
            rg8Var.Z1(true, str2, (e28) this.b, this, rg8Var.F1);
        } else {
            rg8Var.Y1(true, false);
        }
    }

    public final void Z(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        am8 am8Var = (am8) this.c;
        gvb gvbVar = am8Var.e;
        gvb.E1 = f;
        fvb fvbVar = gvbVar.D0;
        if (fvbVar != null) {
            fvbVar.setSpeed(f);
        }
        fm8 fm8Var = am8Var.x;
        int i = fm8.I3;
        fm8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    @Override // iw9
    public final void Z0(CharSequence charSequence) {
        ((ov9) this.b).M0(charSequence);
    }

    @Override // vj6
    public final void a() {
        ((ir9) this.b).a();
    }

    public final void a0(int i) {
        try {
            hgg hggVar = (hgg) this.b;
            Parcel R = hggVar.R();
            R.writeInt(i);
            hggVar.V(R, 16);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    @Override // g95
    public final EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext b = ((rl2) this.b).b(eGLDisplay, i, iArr);
        this.c = b;
        return b;
    }

    @Override // xf9
    public final void c(String str) {
        ((ege) this.b).a(str);
    }

    public final void d(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(cz6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override // iw9
    public final void e(jw9 jw9Var) {
        ((ov9) this.b).e(jw9Var);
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
    @Override // bv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cv4 cv4Var, o13 o13Var) {
        iv4 iv4Var;
        int i;
        Throwable th;
        ov4 ov4Var;
        int i2;
        lv4 lv4Var;
        byte b = this.a;
        fce fceVar = fce.a;
        Object obj = k23.a;
        switch (b) {
            case 1:
                if (o13Var instanceof iv4) {
                    iv4Var = (iv4) o13Var;
                    int i3 = iv4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        iv4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = iv4Var.a;
                        i = iv4Var.b;
                        if (i != 0) {
                            c4h.b(obj2);
                            bv4 bv4Var = (bv4) this.b;
                            iv4Var.d = this;
                            iv4Var.e = cv4Var;
                            iv4Var.b = 1;
                            obj2 = gtg.a(bv4Var, cv4Var, iv4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    c4h.b(obj2);
                                    return fceVar;
                                }
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            cv4Var = iv4Var.e;
                            this = iv4Var.d;
                            c4h.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return fceVar;
                        }
                        g1b g1bVar = (g1b) this.c;
                        iv4Var.d = null;
                        iv4Var.e = null;
                        iv4Var.b = 2;
                        if (g1bVar.a(cv4Var, th, iv4Var) != obj) {
                            return fceVar;
                        }
                        return obj;
                    }
                }
                iv4Var = new iv4(this, o13Var);
                Object obj22 = iv4Var.a;
                i = iv4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (o13Var instanceof ov4) {
                    ov4Var = (ov4) o13Var;
                    int i4 = ov4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        ov4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = ov4Var.a;
                        i2 = ov4Var.b;
                        if (i2 != 0) {
                            c4h.b(obj3);
                            si4 si4Var = (si4) this.b;
                            lv4 lv4Var2 = new lv4((rc3) this.c, cv4Var);
                            try {
                                ov4Var.d = lv4Var2;
                                ov4Var.b = 1;
                                return si4Var.f(lv4Var2, ov4Var) == obj ? obj : fceVar;
                            } catch (i1 e) {
                                e = e;
                                lv4Var = lv4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            lv4Var = ov4Var.d;
                            try {
                                c4h.b(obj3);
                                return fceVar;
                            } catch (i1 e2) {
                                e = e2;
                            }
                        }
                        if (e.a != lv4Var) {
                            return fceVar;
                        }
                        throw e;
                    }
                }
                ov4Var = new ov4(this, o13Var);
                Object obj32 = ov4Var.a;
                i2 = ov4Var.b;
                if (i2 != 0) {
                }
                if (e.a != lv4Var) {
                }
        }
    }

    @Override // jd9
    public final Object get() {
        return new rsa((qta) ((id9) this.b).get(), (qta) ((id9) this.c).get());
    }

    @Override // vj6
    public final boolean h() {
        return false;
    }

    @Override // vj6
    public final boolean i(float f) {
        return false;
    }

    @Override // g95
    public final EGLSurface j(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((rl2) this.b).j(eGLDisplay, obj, i, z);
    }

    public final lz l(k14 k14Var, Looper looper, kz kzVar, jz jzVar) {
        switch (this.a) {
            case 6:
                return new hy5((Context) this.b, k14Var, kzVar, (fc3) this.c, jzVar.b);
            default:
                if (k14.d(k14Var.a)) {
                    return new npa((ppa) this.c, k14Var.d);
                }
                ff3 ff3Var = (ff3) this.b;
                x57 x57Var = k14Var.a;
                Context context = ff3Var.a;
                String a = j8h.a(context, x57Var);
                if (a != null && ht7.k(a)) {
                    s57 s57Var = x57Var.b;
                    s57Var.getClass();
                    if (s57Var.h != -9223372036854775807L) {
                        ts4 ts4Var = ff3Var.e;
                        if (ts4Var == null) {
                            ts4Var = new ts4(context, ff3Var.c, (byte) 6);
                            ff3Var.e = ts4Var;
                        }
                        return ts4Var.l(k14Var, looper, kzVar, jzVar);
                    }
                }
                ed4 ed4Var = ff3Var.f;
                if (ed4Var == null) {
                    ed4Var = new ed4(context, ff3Var.b, ff3Var.d);
                    ff3Var.f = ed4Var;
                }
                Context context2 = ed4Var.a;
                k14Var.getClass();
                pg3 pg3Var = new pg3();
                synchronized (pg3Var) {
                }
                pg3Var.b();
                uh3 uh3Var = new uh3(context2, pg3Var);
                uh3Var.d = true;
                om0 om0Var = ed4Var.b;
                int i = jzVar.a;
                qi3 qi3Var = ed4Var.c;
                LogSessionId logSessionId = ed4Var.d;
                ph3 ph3Var = (ph3) ed4Var.e.get();
                kb0 kb0Var = new kb0();
                kb0Var.c = context2;
                kb0Var.d = k14Var;
                fa7 fa7Var = new fa7((Object) om0Var, (byte) 15);
                kb0Var.e = fa7Var;
                kb0Var.g = uh3Var;
                vi3 vi3Var = qi3Var.a;
                aj3 aj3Var = new aj3(context2);
                aj3Var.m(vi3Var);
                cd4 cd4Var = new cd4(context2, new gd4(k14Var, fa7Var, i, kzVar, logSessionId));
                v2h.q(!cd4Var.A);
                cd4Var.d = new sh3(uh3Var, (byte) 2);
                cd4Var.d(aj3Var);
                cd4Var.c(ph3Var);
                v2h.q(!cd4Var.A);
                looper.getClass();
                cd4Var.i = looper;
                v2h.q(!cd4Var.A);
                cd4Var.v = ConnectionsManager.DEFAULT_DATACENTER_ID;
                v2h.q(!cd4Var.A);
                cd4Var.w = ConnectionsManager.DEFAULT_DATACENTER_ID;
                v2h.q(!cd4Var.A);
                cd4Var.x = ConnectionsManager.DEFAULT_DATACENTER_ID;
                v2h.q(!cd4Var.A);
                cd4Var.z = false;
                cd4Var.b();
                sd4 a2 = cd4Var.a();
                kb0Var.f = a2;
                a2.m.a(new fd4(kb0Var, kzVar, (byte) 0));
                kb0Var.a = (byte) 0;
                kb0Var.b = -9223372036854775807L;
                return kb0Var;
        }
    }

    @Override // r8b
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        r8b[] r8bVarArr = (r8b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            r8b r8bVar = r8bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = r8bVar.o(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((qr5) this.c).o(stackTraceElementArr2) : stackTraceElementArr2;
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i <= 0) {
            lk4.g(exc, true);
        } else {
            secretMediaViewer.d0 = i - 1;
            an.i3(new wz9(this, (File) this.b, (byte) 24), 100L);
        }
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.e0) {
            return;
        }
        secretMediaViewer.e0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        vea veaVar = secretMediaViewer.k1;
        if (secretMediaViewer.H == null || secretMediaViewer.j0 == null) {
            return;
        }
        an.r(veaVar);
        an.h3(veaVar);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                lk4.g(e2, true);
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

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gz gzVar = ((SecretMediaViewer) this.c).x;
        if (gzVar != null) {
            gzVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    @Override // iw9
    public final boolean p() {
        return ((ov9) this.b).c1();
    }

    public final void q(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.q(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void r(xx4 xx4Var, boolean z) {
        az4 az4Var = (az4) this.b;
        Context context = az4Var.w.b;
        xx4 xx4Var2 = az4Var.y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.r(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // m42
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
                Class<?> cls = ((dg6) this.b).getClass();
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

    @Override // g95
    public final n95 u(int i, int i2, int i3) {
        return ((rl2) this.b).u(i, i2, i3);
    }

    @Override // iw9
    public final void v(int i, int i2) {
        ((ov9) this.b).m1(i, i2);
    }

    @Override // iw9
    public final boolean v0(jw9 jw9Var) {
        return false;
    }

    public final void w(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.w(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void x(xx4 xx4Var, boolean z) {
        xx4 xx4Var2 = ((az4) this.b).y;
        if (xx4Var2 != null) {
            xx4Var2.p().o.x(xx4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                mvd.f();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // y16
    public final x16 y(si4 si4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) si4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new ky6(si4Var, (ArrayList) this.b, arrayList);
    }

    @Override // iw9
    public final void y1(Editable editable) {
        ((pv9) this.c).i();
        ((ov9) this.b).B1();
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // m42
    public final void N() {
    }

    @Override // uud
    public final void S() {
    }

    @Override // uud
    public final void T1() {
    }

    @Override // vj6
    public final void k() {
    }

    @Override // m42
    public final void l0() {
    }

    @Override // iw9
    public final void w0() {
    }

    @Override // uud
    public final void C1(float f) {
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // uud
    public final void G0(float f) {
    }

    @Override // uud
    public final void R1(float f) {
    }

    @Override // uud
    public final void W0(long j) {
    }

    @Override // uud
    public final void Z1(float f) {
    }

    @Override // uud
    public final void b0(float f) {
    }

    @Override // uud
    public final void d1(boolean z) {
    }

    @Override // vj6
    public final void g(boolean z) {
    }

    @Override // uud
    public final void g2(long j) {
    }

    @Override // uud
    public final void m(int i) {
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // uud
    public final void r0(boolean z) {
    }

    @Override // uud
    public final void s1(float f) {
    }

    @Override // uud
    public final void t(float f) {
    }

    @Override // m42
    public final void y0(Object obj) {
    }

    @Override // uud
    public final void z(float f) {
    }

    public /* synthetic */ ts4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ ts4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ts4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public ts4(hgg hggVar) {
        this.a = (byte) 4;
        t2h.h(hggVar);
        this.b = hggVar;
    }

    @Override // uud
    public final void B0(float f, int i) {
    }

    @Override // uud
    public final void C(long j, boolean z) {
    }

    @Override // uud
    public final void F1(float f, int i) {
    }

    @Override // uud
    public final void b2(int i, long j) {
    }

    @Override // uud
    public final void p1(float f, int i) {
    }

    public ts4(az4 az4Var) {
        this.a = (byte) 3;
        this.b = az4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public ts4(r8b[] r8bVarArr) {
        this.a = (byte) 13;
        this.b = r8bVarArr;
        this.c = new qr5();
    }

    public ts4(d45 d45Var) {
        this.a = (byte) 23;
        this.b = d45Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new e45(d45Var, new int[]{1}));
    }

    public ts4(dg6 dg6Var, nme nmeVar) {
        this.a = (byte) 8;
        this.b = dg6Var;
        this.c = (sn6) new qr8(nmeVar, sn6.d).U0(sn6.class);
    }

    public ts4(ft8 ft8Var) {
        this.a = (byte) 20;
        this.c = ft8Var;
        this.b = new vo8(this, (byte) 13);
    }

    public /* synthetic */ ts4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ts4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public ts4(up9 up9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = r06.q(up9Var);
        this.c = iArr;
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
