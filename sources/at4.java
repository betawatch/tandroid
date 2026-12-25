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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class at4 implements gv4, s42, e26, y8b, l95, sbc, cg9, bk6, ow9, y0d, md9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public at4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                break;
            case 14:
                this.b = new zl2((byte) 22);
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    public final void A(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.A(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // l95
    public final s95 B(int i, int i2, int i3) {
        return ((zl2) this.b).B(i, i2, i3);
    }

    @Override // cg9
    public final void C(dg9 dg9Var) {
        cn.F2(dg9Var);
        ((Runnable) this.c).run();
    }

    @Override // l95
    public final EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return i1e.i(eGLContext, eGLDisplay);
    }

    public final void E(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.E(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ow9
    public final void E1(pw9 pw9Var) {
        ((uv9) this.b).p();
    }

    public final void F(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.F(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // sbc
    public final void H(boolean z, float f) {
        uo8 uo8Var = (uo8) this.b;
        jt8 jt8Var = (jt8) this.c;
        a1d a1dVar = jt8Var.d;
        if (a1dVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * a1dVar.U());
            jt8Var.e = U;
            jt8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            cn.r(uo8Var);
            cn.h3(uo8Var, 120L);
        }
    }

    @Override // bk6
    public final void I() {
        ((nr9) this.b).e((or9) this.c);
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var = (y42) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = y42Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            l17 l17Var = (l17) selectedPhotos.values().iterator().next();
            String str = l17Var.h;
            if (str == null) {
                str = l17Var.I;
            }
            wb6 wb6Var = (wb6) this.c;
            wb6Var.U(wb6Var.X(str, true));
            y42Var.dismiss();
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override // s42
    public final boolean K() {
        return false;
    }

    @Override // ow9
    public final boolean L(pw9 pw9Var) {
        return false;
    }

    public final void M(cy4 cy4Var, boolean z) {
        fz4 fz4Var = (fz4) this.b;
        Context context = fz4Var.w.b;
        cy4 cy4Var2 = fz4Var.y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.M(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // s42
    public final boolean M0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // l95
    public final void N(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            i1e.k(eGLContext, eGLDisplay);
        }
    }

    @Override // ow9
    public final boolean N1(boolean z) {
        return false;
    }

    public final void Q(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.Q(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void R(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.R(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void T(cy4 cy4Var, Bundle bundle, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.T(cy4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void U(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.U(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void V(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.V(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void W(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.W(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void X(String str, PrintWriter printWriter) {
        yn6 yn6Var = (yn6) this.c;
        if (yn6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            w6b w6bVar = yn6Var.b;
            if (i >= w6bVar.c) {
                return;
            }
            xn6 xn6Var = (xn6) w6bVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(yn6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(xn6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(xn6Var.l);
            jvd jvdVar = xn6Var.l;
            String concat2 = concat.concat("  ");
            jvdVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(jvdVar.a);
            if (jvdVar.b || jvdVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(jvdVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(jvdVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (jvdVar.c || jvdVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(jvdVar.c);
                printWriter.print(" mReset=");
                printWriter.println(jvdVar.d);
            }
            if (jvdVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(jvdVar.g);
                printWriter.print(" waiting=");
                jvdVar.g.getClass();
                printWriter.println(false);
            }
            if (jvdVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(jvdVar.h);
                printWriter.print(" waiting=");
                jvdVar.h.getClass();
                printWriter.println(false);
            }
            if (xn6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(xn6Var.n);
                l61 l61Var = xn6Var.n;
                String concat3 = concat.concat("  ");
                l61Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(l61Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            jvd jvdVar2 = xn6Var.l;
            Object obj = xn6Var.e;
            Object obj2 = obj != bx7.k ? obj : null;
            jvdVar2.getClass();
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
            printWriter.println(xn6Var.c > 0);
            i++;
        }
    }

    @Override // ow9
    public final void X0(CharSequence charSequence) {
        ((uv9) this.b).M0(charSequence);
    }

    public final void Y(int[] iArr, int i) {
        h45 h45Var = (h45) this.b;
        if (i == 0) {
            to6.k("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            to6.k("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            i45 i45Var = (i45) y50.g(1, arrayList);
            for (int size = arrayList.size(); size <= i; size++) {
                i45Var = i45Var.g(new i45(h45Var, new int[]{1, h45Var.a[(size - 1) + (h45Var.g ? 1 : 0)]}));
                arrayList.add(i45Var);
            }
        }
        i45 i45Var2 = (i45) arrayList.get(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            qe8.d();
            return;
        }
        if (length > 1 && iArr2[0] == 0) {
            int i2 = 1;
            while (i2 < length && iArr2[i2] == 0) {
                i2++;
            }
            if (i2 == length) {
                iArr2 = new int[]{0};
            } else {
                int i3 = length - i2;
                int[] iArr3 = new int[i3];
                System.arraycopy(iArr2, i2, iArr3, 0, i3);
                iArr2 = iArr3;
            }
        }
        if (i < 0) {
            qe8.d();
            return;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr4[i4] = h45Var.c(iArr2[i4], 1);
        }
        i45 i45Var3 = new i45(h45Var, iArr4);
        if (!h45Var.equals(i45Var2.a)) {
            to6.k("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (i45Var2.e()) {
            to6.k("Divide by 0");
            return;
        }
        i45 i45Var4 = h45Var.c;
        int b = h45Var.b(i45Var2.c(i45Var2.d()));
        while (i45Var3.d() >= i45Var2.d() && !i45Var3.e()) {
            int d = i45Var3.d() - i45Var2.d();
            int c = h45Var.c(i45Var3.c(i45Var3.d()), b);
            i45 h = i45Var2.h(d, c);
            i45Var4 = i45Var4.a(h45Var.a(d, c));
            i45Var3 = i45Var3.a(h);
        }
        int[] iArr5 = new i45[]{i45Var4, i45Var3}[1].b;
        int length3 = i - iArr5.length;
        for (int i5 = 0; i5 < length3; i5++) {
            iArr[length + i5] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }

    @Override // ow9
    public final void a(pw9 pw9Var) {
        ((uv9) this.b).a(pw9Var);
    }

    public final void b(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(jz6.p(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory b0(String str) {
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

    @Override // bk6
    public final void c() {
        ((nr9) this.b).c();
    }

    @Override // e26
    public final d26 d(yi4 yi4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) yi4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new qy6(yi4Var, (ArrayList) this.b, arrayList);
    }

    public final synchronized Map d0() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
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
    @Override // gv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hv4 hv4Var, v13 v13Var) {
        nv4 nv4Var;
        int i;
        Throwable th;
        tv4 tv4Var;
        int i2;
        qv4 qv4Var;
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj = r23.a;
        switch (b) {
            case 1:
                if (v13Var instanceof nv4) {
                    nv4Var = (nv4) v13Var;
                    int i3 = nv4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        nv4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = nv4Var.a;
                        i = nv4Var.b;
                        if (i != 0) {
                            blf.b(obj2);
                            gv4 gv4Var = (gv4) this.b;
                            nv4Var.d = this;
                            nv4Var.e = hv4Var;
                            nv4Var.b = 1;
                            obj2 = faf.a(gv4Var, hv4Var, nv4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    blf.b(obj2);
                                    return etcVar;
                                }
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            hv4Var = nv4Var.e;
                            this = nv4Var.d;
                            blf.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return etcVar;
                        }
                        n1b n1bVar = (n1b) this.c;
                        nv4Var.d = null;
                        nv4Var.e = null;
                        nv4Var.b = 2;
                        if (n1bVar.a(hv4Var, th, nv4Var) != obj) {
                            return etcVar;
                        }
                        return obj;
                    }
                }
                nv4Var = new nv4(this, v13Var);
                Object obj22 = nv4Var.a;
                i = nv4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (v13Var instanceof tv4) {
                    tv4Var = (tv4) v13Var;
                    int i4 = tv4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        tv4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = tv4Var.a;
                        i2 = tv4Var.b;
                        if (i2 != 0) {
                            blf.b(obj3);
                            yi4 yi4Var = (yi4) this.b;
                            qv4 qv4Var2 = new qv4((yc3) this.c, hv4Var);
                            try {
                                tv4Var.d = qv4Var2;
                                tv4Var.b = 1;
                                return yi4Var.e(qv4Var2, tv4Var) == obj ? obj : etcVar;
                            } catch (i1 e) {
                                e = e;
                                qv4Var = qv4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            qv4Var = tv4Var.d;
                            try {
                                blf.b(obj3);
                                return etcVar;
                            } catch (i1 e2) {
                                e = e2;
                            }
                        }
                        if (e.a != qv4Var) {
                            return etcVar;
                        }
                        throw e;
                    }
                }
                tv4Var = new tv4(this, v13Var);
                Object obj32 = tv4Var.a;
                i2 = tv4Var.b;
                if (i2 != 0) {
                }
                if (e.a != qv4Var) {
                }
        }
    }

    public final boolean e0(pb7 pb7Var, String str) {
        int i = pb7Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, pb7Var.a) == 0 : context.checkPermission(str, i, pb7Var.c) == 0;
    }

    @Override // cg9
    public final void f(String str) {
        ((cxc) this.b).a(str);
    }

    @Override // ow9
    public final boolean g() {
        return ((uv9) this.b).a1();
    }

    @Override // nd9
    public final Object get() {
        return new ysa((yta) ((md9) this.b).get(), (yta) ((md9) this.c).get());
    }

    @Override // y8b
    public final StackTraceElement[] h(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        y8b[] y8bVarArr = (y8b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            y8b y8bVar = y8bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = y8bVar.h(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((xr5) this.c).h(stackTraceElementArr2) : stackTraceElementArr2;
    }

    public final void h0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        wg8 wg8Var = ((hg8) this.c).a;
        if (equals) {
            wg8Var.Z1(true, str2, (p18) this.b, this, wg8Var.F1);
        } else {
            wg8Var.Y1(true, false);
        }
    }

    @Override // bk6
    public final boolean j() {
        return false;
    }

    @Override // bk6
    public final boolean k(float f) {
        return false;
    }

    public final void k0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        em8 em8Var = (em8) this.c;
        nvb nvbVar = em8Var.e;
        nvb.E1 = f;
        mvb mvbVar = nvbVar.D0;
        if (mvbVar != null) {
            mvbVar.setSpeed(f);
        }
        jm8 jm8Var = em8Var.x;
        int i = jm8.I3;
        jm8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    public final void l0(int i) {
        try {
            hxe hxeVar = (hxe) this.b;
            Parcel R = hxeVar.R();
            R.writeInt(i);
            hxeVar.V(R, 16);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override // l95
    public final EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext n = ((zl2) this.b).n(eGLDisplay, i, iArr);
        this.c = n;
        return n;
    }

    @Override // y0d
    public final void onError(a1d a1dVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i <= 0) {
            rk4.g(exc, true);
        } else {
            secretMediaViewer.d0 = i - 1;
            cn.h3(new qy9(this, (File) this.b, (byte) 25), 100L);
        }
    }

    @Override // y0d
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.e0) {
            return;
        }
        secretMediaViewer.e0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // y0d
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        cfa cfaVar = secretMediaViewer.k1;
        if (secretMediaViewer.H == null || secretMediaViewer.j0 == null) {
            return;
        }
        cn.r(cfaVar);
        cn.g3(cfaVar);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                rk4.g(e2, true);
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

    @Override // y0d
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // y0d
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        iz izVar = ((SecretMediaViewer) this.c).x;
        if (izVar != null) {
            izVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    public final nz q(o14 o14Var, Looper looper, mz mzVar, lz lzVar) {
        switch (this.a) {
            case 6:
                return new oy5((Context) this.b, o14Var, mzVar, (mc3) this.c, lzVar.b);
            default:
                if (o14.d(o14Var.a)) {
                    return new upa((wpa) this.c, o14Var.d);
                }
                mf3 mf3Var = (mf3) this.b;
                d67 d67Var = o14Var.a;
                Context context = mf3Var.a;
                String a = cpf.a(context, d67Var);
                if (a != null && lt7.k(a)) {
                    y57 y57Var = d67Var.b;
                    y57Var.getClass();
                    if (y57Var.h != -9223372036854775807L) {
                        at4 at4Var = mf3Var.e;
                        if (at4Var == null) {
                            at4Var = new at4(context, mf3Var.c, (byte) 6);
                            mf3Var.e = at4Var;
                        }
                        return at4Var.q(o14Var, looper, mzVar, lzVar);
                    }
                }
                kd4 kd4Var = mf3Var.f;
                if (kd4Var == null) {
                    kd4Var = new kd4(context, mf3Var.b, mf3Var.d);
                    mf3Var.f = kd4Var;
                }
                Context context2 = kd4Var.a;
                o14Var.getClass();
                wg3 wg3Var = new wg3();
                synchronized (wg3Var) {
                }
                wg3Var.b();
                bi3 bi3Var = new bi3(context2, wg3Var);
                bi3Var.d = true;
                h73 h73Var = kd4Var.b;
                int i = lzVar.a;
                yi3 yi3Var = kd4Var.c;
                LogSessionId logSessionId = kd4Var.d;
                wh3 wh3Var = (wh3) kd4Var.e.get();
                mb0 mb0Var = new mb0();
                mb0Var.c = context2;
                mb0Var.d = o14Var;
                ma7 ma7Var = new ma7((Object) h73Var, (byte) 15);
                mb0Var.e = ma7Var;
                mb0Var.g = bi3Var;
                dj3 dj3Var = yi3Var.a;
                ij3 ij3Var = new ij3(context2);
                ij3Var.m(dj3Var);
                id4 id4Var = new id4(context2, new md4(o14Var, ma7Var, i, mzVar, logSessionId));
                tjf.q(!id4Var.A);
                id4Var.d = new zh3(bi3Var, (byte) 2);
                id4Var.d(ij3Var);
                id4Var.c(wh3Var);
                tjf.q(!id4Var.A);
                looper.getClass();
                id4Var.i = looper;
                tjf.q(!id4Var.A);
                id4Var.v = ConnectionsManager.DEFAULT_DATACENTER_ID;
                tjf.q(!id4Var.A);
                id4Var.w = ConnectionsManager.DEFAULT_DATACENTER_ID;
                tjf.q(!id4Var.A);
                id4Var.x = ConnectionsManager.DEFAULT_DATACENTER_ID;
                tjf.q(!id4Var.A);
                id4Var.z = false;
                id4Var.b();
                yd4 a2 = id4Var.a();
                mb0Var.f = a2;
                a2.m.a(new ld4(mb0Var, mzVar, (byte) 0));
                mb0Var.a = (byte) 0;
                mb0Var.b = -9223372036854775807L;
                return mb0Var;
        }
    }

    public final void r(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.r(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // l95
    public final EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((zl2) this.b).s(eGLDisplay, obj, i, z);
    }

    @Override // ow9
    public final void t(int i, int i2) {
        ((uv9) this.b).j1(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((kg6) this.b).getClass();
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

    @Override // s42
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // ow9
    public final boolean u0(pw9 pw9Var) {
        return false;
    }

    @Override // ow9
    public final void u1(Editable editable) {
        ((vv9) this.c).i();
        ((uv9) this.b).y1();
    }

    public final void w(cy4 cy4Var, boolean z) {
        fz4 fz4Var = (fz4) this.b;
        Context context = fz4Var.w.b;
        cy4 cy4Var2 = fz4Var.y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.w(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ow9
    public final void x(pw9 pw9Var, int i, int i2) {
        f5c D0;
        uv9 uv9Var = (uv9) this.b;
        if (((vv9) this.c).d || i == i2 || (D0 = uv9Var.D0()) == null) {
            return;
        }
        if (D0.w() && D0.W == uv9Var.V0()) {
            return;
        }
        pw9Var.post(new f21(this, pw9Var, i2, D0, uv9Var, i, (byte) 3));
    }

    public final void z(cy4 cy4Var, boolean z) {
        cy4 cy4Var2 = ((fz4) this.b).y;
        if (cy4Var2 != null) {
            cy4Var2.p().o.z(cy4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                qac.n();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // y0d
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override // sbc
    public final void G() {
    }

    @Override // s42
    public final void g0() {
    }

    @Override // s42
    public final void j0() {
    }

    @Override // bk6
    public final void o() {
    }

    @Override // sbc
    public final void r0() {
    }

    @Override // ow9
    public final void v0() {
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
    }

    @Override // sbc
    public final void D0(long j) {
    }

    @Override // sbc
    public final void J(float f) {
    }

    @Override // sbc
    public final void O(boolean z) {
    }

    @Override // sbc
    public final void S(float f) {
    }

    @Override // sbc
    public final void Z(long j) {
    }

    @Override // sbc
    public final void a0(boolean z) {
    }

    @Override // sbc
    public final void f0(float f) {
    }

    @Override // bk6
    public final void i(boolean z) {
    }

    @Override // sbc
    public final void i0(float f) {
    }

    @Override // sbc
    public final void m(int i) {
    }

    @Override // y0d
    public final void onSeekFinished(pl plVar) {
    }

    @Override // y0d
    public final void onSeekStarted(pl plVar) {
    }

    @Override // y0d
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // sbc
    public final void p(float f) {
    }

    @Override // sbc
    public final void q0(float f) {
    }

    @Override // sbc
    public final void v(float f) {
    }

    @Override // sbc
    public final void w0(float f) {
    }

    @Override // s42
    public final void x0(Object obj) {
    }

    public /* synthetic */ at4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ at4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ at4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public at4(hxe hxeVar) {
        this.a = (byte) 4;
        rjf.h(hxeVar);
        this.b = hxeVar;
    }

    @Override // sbc
    public final void P(float f, int i) {
    }

    @Override // sbc
    public final void c0(float f, int i) {
    }

    @Override // sbc
    public final void p0(float f, int i) {
    }

    @Override // sbc
    public final void y(long j, boolean z) {
    }

    @Override // sbc
    public final void z0(int i, long j) {
    }

    public at4(fz4 fz4Var) {
        this.a = (byte) 3;
        this.b = fz4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public at4(y8b[] y8bVarArr) {
        this.a = (byte) 13;
        this.b = y8bVarArr;
        this.c = new xr5();
    }

    public at4(h45 h45Var) {
        this.a = (byte) 23;
        this.b = h45Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new i45(h45Var, new int[]{1}));
    }

    public at4(kg6 kg6Var, l3d l3dVar) {
        this.a = (byte) 8;
        this.b = kg6Var;
        this.c = (yn6) new r29(l3dVar, yn6.d).x(yn6.class);
    }

    public at4(jt8 jt8Var) {
        this.a = (byte) 20;
        this.c = jt8Var;
        this.b = new uo8(this, (byte) 15);
    }

    public /* synthetic */ at4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public at4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public at4(zp9 zp9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = x06.q(zp9Var);
        this.c = iArr;
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
