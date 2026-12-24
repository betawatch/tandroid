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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ct4 implements iv4, u42, i26, x9b, n95, ddc, dh9, dk6, ox9, k2d, le9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ct4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                break;
            case 14:
                this.b = new bm2((byte) 22);
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    public final void A(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.A(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // n95
    public final u95 B(int i, int i2, int i3) {
        return ((bm2) this.b).B(i, i2, i3);
    }

    @Override // dh9
    public final void C(eh9 eh9Var) {
        cn.F2(eh9Var);
        ((Runnable) this.c).run();
    }

    @Override // n95
    public final EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return q2e.i(eGLContext, eGLDisplay);
    }

    public final void E(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.E(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void F(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.F(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ox9
    public final void F1(px9 px9Var) {
        ((uw9) this.b).p();
    }

    @Override // ddc
    public final void H(boolean z, float f) {
        aq8 aq8Var = (aq8) this.b;
        ju8 ju8Var = (ju8) this.c;
        m2d m2dVar = ju8Var.d;
        if (m2dVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * m2dVar.U());
            ju8Var.e = U;
            ju8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            cn.r(aq8Var);
            cn.h3(aq8Var, 120L);
        }
    }

    @Override // dk6
    public final void I() {
        ((ns9) this.b).e((os9) this.c);
    }

    @Override // u42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        a52 a52Var = (a52) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = a52Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            a27 a27Var = (a27) selectedPhotos.values().iterator().next();
            String str = a27Var.h;
            if (str == null) {
                str = a27Var.I;
            }
            zb6 zb6Var = (zb6) this.c;
            zb6Var.U(zb6Var.X(str, true));
            a52Var.dismiss();
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override // u42
    public final boolean K() {
        return false;
    }

    @Override // ox9
    public final boolean L(px9 px9Var) {
        return false;
    }

    public final void M(ey4 ey4Var, boolean z) {
        hz4 hz4Var = (hz4) this.b;
        Context context = hz4Var.w.b;
        ey4 ey4Var2 = hz4Var.y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.M(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // n95
    public final void N(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            q2e.k(eGLContext, eGLDisplay);
        }
    }

    @Override // u42
    public final boolean N0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // ox9
    public final boolean N1(boolean z) {
        return false;
    }

    public final void Q(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.Q(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void R(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.R(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void T(ey4 ey4Var, Bundle bundle, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.T(ey4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void U(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.U(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void V(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.V(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void W(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.W(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void X(String str, PrintWriter printWriter) {
        bo6 bo6Var = (bo6) this.c;
        if (bo6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            v7b v7bVar = bo6Var.b;
            if (i >= v7bVar.c) {
                return;
            }
            ao6 ao6Var = (ao6) v7bVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(bo6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(ao6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(ao6Var.l);
            swd swdVar = ao6Var.l;
            String concat2 = concat.concat("  ");
            swdVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(swdVar.a);
            if (swdVar.b || swdVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(swdVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(swdVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (swdVar.c || swdVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(swdVar.c);
                printWriter.print(" mReset=");
                printWriter.println(swdVar.d);
            }
            if (swdVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(swdVar.g);
                printWriter.print(" waiting=");
                swdVar.g.getClass();
                printWriter.println(false);
            }
            if (swdVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(swdVar.h);
                printWriter.print(" waiting=");
                swdVar.h.getClass();
                printWriter.println(false);
            }
            if (ao6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(ao6Var.n);
                n61 n61Var = ao6Var.n;
                String concat3 = concat.concat("  ");
                n61Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(n61Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            swd swdVar2 = ao6Var.l;
            Object obj = ao6Var.e;
            Object obj2 = obj != px7.k ? obj : null;
            swdVar2.getClass();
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
            printWriter.println(ao6Var.c > 0);
            i++;
        }
    }

    public final void Y(int[] iArr, int i) {
        j45 j45Var = (j45) this.b;
        if (i == 0) {
            wo6.j("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            wo6.j("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            k45 k45Var = (k45) y50.g(1, arrayList);
            for (int size = arrayList.size(); size <= i; size++) {
                k45Var = k45Var.g(new k45(j45Var, new int[]{1, j45Var.a[(size - 1) + (j45Var.g ? 1 : 0)]}));
                arrayList.add(k45Var);
            }
        }
        k45 k45Var2 = (k45) arrayList.get(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            qf8.d();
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
            qf8.d();
            return;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr4[i4] = j45Var.c(iArr2[i4], 1);
        }
        k45 k45Var3 = new k45(j45Var, iArr4);
        if (!j45Var.equals(k45Var2.a)) {
            wo6.j("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (k45Var2.e()) {
            wo6.j("Divide by 0");
            return;
        }
        k45 k45Var4 = j45Var.c;
        int b = j45Var.b(k45Var2.c(k45Var2.d()));
        while (k45Var3.d() >= k45Var2.d() && !k45Var3.e()) {
            int d = k45Var3.d() - k45Var2.d();
            int c = j45Var.c(k45Var3.c(k45Var3.d()), b);
            k45 h = k45Var2.h(d, c);
            k45Var4 = k45Var4.a(j45Var.a(d, c));
            k45Var3 = k45Var3.a(h);
        }
        int[] iArr5 = new k45[]{k45Var4, k45Var3}[1].b;
        int length3 = i - iArr5.length;
        for (int i5 = 0; i5 < length3; i5++) {
            iArr[length + i5] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }

    @Override // ox9
    public final void Y0(CharSequence charSequence) {
        ((uw9) this.b).N0(charSequence);
    }

    @Override // ox9
    public final void a(px9 px9Var) {
        ((uw9) this.b).a(px9Var);
    }

    public final void b(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(yz6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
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

    @Override // dk6
    public final void c() {
        ((ns9) this.b).c();
    }

    @Override // i26
    public final h26 d(aj4 aj4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) aj4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new fz6(aj4Var, (ArrayList) this.b, arrayList);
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
    @Override // iv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jv4 jv4Var, x13 x13Var) {
        pv4 pv4Var;
        int i;
        Throwable th;
        vv4 vv4Var;
        int i2;
        sv4 sv4Var;
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj = t23.a;
        switch (b) {
            case 1:
                if (x13Var instanceof pv4) {
                    pv4Var = (pv4) x13Var;
                    int i3 = pv4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        pv4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = pv4Var.a;
                        i = pv4Var.b;
                        if (i != 0) {
                            jmf.b(obj2);
                            iv4 iv4Var = (iv4) this.b;
                            pv4Var.d = this;
                            pv4Var.e = jv4Var;
                            pv4Var.b = 1;
                            obj2 = lbf.a(iv4Var, jv4Var, pv4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    jmf.b(obj2);
                                    return nucVar;
                                }
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jv4Var = pv4Var.e;
                            this = pv4Var.d;
                            jmf.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return nucVar;
                        }
                        n2b n2bVar = (n2b) this.c;
                        pv4Var.d = null;
                        pv4Var.e = null;
                        pv4Var.b = 2;
                        if (n2bVar.a(jv4Var, th, pv4Var) != obj) {
                            return nucVar;
                        }
                        return obj;
                    }
                }
                pv4Var = new pv4(this, x13Var);
                Object obj22 = pv4Var.a;
                i = pv4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (x13Var instanceof vv4) {
                    vv4Var = (vv4) x13Var;
                    int i4 = vv4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        vv4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = vv4Var.a;
                        i2 = vv4Var.b;
                        if (i2 != 0) {
                            jmf.b(obj3);
                            aj4 aj4Var = (aj4) this.b;
                            sv4 sv4Var2 = new sv4((ad3) this.c, jv4Var);
                            try {
                                vv4Var.d = sv4Var2;
                                vv4Var.b = 1;
                                return aj4Var.e(sv4Var2, vv4Var) == obj ? obj : nucVar;
                            } catch (i1 e) {
                                e = e;
                                sv4Var = sv4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            sv4Var = vv4Var.d;
                            try {
                                jmf.b(obj3);
                                return nucVar;
                            } catch (i1 e2) {
                                e = e2;
                            }
                        }
                        if (e.a != sv4Var) {
                            return nucVar;
                        }
                        throw e;
                    }
                }
                vv4Var = new vv4(this, x13Var);
                Object obj32 = vv4Var.a;
                i2 = vv4Var.b;
                if (i2 != 0) {
                }
                if (e.a != sv4Var) {
                }
        }
    }

    @Override // dh9
    public final void f(String str) {
        ((kyc) this.b).a(str);
    }

    public final boolean f0(ec7 ec7Var, String str) {
        int i = ec7Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, ec7Var.a) == 0 : context.checkPermission(str, i, ec7Var.c) == 0;
    }

    @Override // ox9
    public final boolean g() {
        return ((uw9) this.b).b1();
    }

    public final void g0(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        wh8 wh8Var = ((hh8) this.c).a;
        if (equals) {
            wh8Var.Z1(true, str2, (x28) this.b, this, wh8Var.F1);
        } else {
            wh8Var.Y1(true, false);
        }
    }

    @Override // me9
    public final Object get() {
        return new yta((yua) ((le9) this.b).get(), (yua) ((le9) this.c).get());
    }

    @Override // x9b
    public final StackTraceElement[] h(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        x9b[] x9bVarArr = (x9b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            x9b x9bVar = x9bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = x9bVar.h(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((bs5) this.c).h(stackTraceElementArr2) : stackTraceElementArr2;
    }

    @Override // dk6
    public final boolean j() {
        return false;
    }

    public final void j0(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        en8 en8Var = (en8) this.c;
        lwb lwbVar = en8Var.e;
        lwb.E1 = f;
        kwb kwbVar = lwbVar.D0;
        if (kwbVar != null) {
            kwbVar.setSpeed(f);
        }
        jn8 jn8Var = en8Var.x;
        int i = jn8.I3;
        jn8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    @Override // dk6
    public final boolean k(float f) {
        return false;
    }

    public final void l0(int i) {
        try {
            qye qyeVar = (qye) this.b;
            Parcel R = qyeVar.R();
            R.writeInt(i);
            qyeVar.V(R, 16);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override // n95
    public final EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext n = ((bm2) this.b).n(eGLDisplay, i, iArr);
        this.c = n;
        return n;
    }

    @Override // k2d
    public final void onError(m2d m2dVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i <= 0) {
            tk4.g(exc, true);
        } else {
            secretMediaViewer.d0 = i - 1;
            cn.h3(new hw9(this, (File) this.b, (byte) 29), 100L);
        }
    }

    @Override // k2d
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.e0) {
            return;
        }
        secretMediaViewer.e0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // k2d
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        cga cgaVar = secretMediaViewer.k1;
        if (secretMediaViewer.H == null || secretMediaViewer.j0 == null) {
            return;
        }
        cn.r(cgaVar);
        cn.g3(cgaVar);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                tk4.g(e2, true);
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

    @Override // k2d
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // k2d
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        iz izVar = ((SecretMediaViewer) this.c).x;
        if (izVar != null) {
            izVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    public final nz q(q14 q14Var, Looper looper, mz mzVar, lz lzVar) {
        switch (this.a) {
            case 6:
                return new sy5((Context) this.b, q14Var, mzVar, (oc3) this.c, lzVar.b);
            default:
                if (q14.d(q14Var.a)) {
                    return new uqa((wqa) this.c, q14Var.d);
                }
                of3 of3Var = (of3) this.b;
                s67 s67Var = q14Var.a;
                Context context = of3Var.a;
                String a = kqf.a(context, s67Var);
                if (a != null && zt7.k(a)) {
                    n67 n67Var = s67Var.b;
                    n67Var.getClass();
                    if (n67Var.h != -9223372036854775807L) {
                        ct4 ct4Var = of3Var.e;
                        if (ct4Var == null) {
                            ct4Var = new ct4(context, of3Var.c, (byte) 6);
                            of3Var.e = ct4Var;
                        }
                        return ct4Var.q(q14Var, looper, mzVar, lzVar);
                    }
                }
                md4 md4Var = of3Var.f;
                if (md4Var == null) {
                    md4Var = new md4(context, of3Var.b, of3Var.d);
                    of3Var.f = md4Var;
                }
                Context context2 = md4Var.a;
                q14Var.getClass();
                yg3 yg3Var = new yg3();
                synchronized (yg3Var) {
                }
                yg3Var.b();
                di3 di3Var = new di3(context2, yg3Var);
                di3Var.d = true;
                j73 j73Var = md4Var.b;
                int i = lzVar.a;
                aj3 aj3Var = md4Var.c;
                LogSessionId logSessionId = md4Var.d;
                yh3 yh3Var = (yh3) md4Var.e.get();
                mb0 mb0Var = new mb0();
                mb0Var.c = context2;
                mb0Var.d = q14Var;
                bb7 bb7Var = new bb7((Object) j73Var, (byte) 15);
                mb0Var.e = bb7Var;
                mb0Var.g = di3Var;
                fj3 fj3Var = aj3Var.a;
                kj3 kj3Var = new kj3(context2);
                kj3Var.m(fj3Var);
                kd4 kd4Var = new kd4(context2, new od4(q14Var, bb7Var, i, mzVar, logSessionId));
                alf.q(!kd4Var.A);
                kd4Var.d = new bi3(di3Var, (byte) 2);
                kd4Var.d(kj3Var);
                kd4Var.c(yh3Var);
                alf.q(!kd4Var.A);
                looper.getClass();
                kd4Var.i = looper;
                alf.q(!kd4Var.A);
                kd4Var.v = ConnectionsManager.DEFAULT_DATACENTER_ID;
                alf.q(!kd4Var.A);
                kd4Var.w = ConnectionsManager.DEFAULT_DATACENTER_ID;
                alf.q(!kd4Var.A);
                kd4Var.x = ConnectionsManager.DEFAULT_DATACENTER_ID;
                alf.q(!kd4Var.A);
                kd4Var.z = false;
                kd4Var.b();
                ae4 a2 = kd4Var.a();
                mb0Var.f = a2;
                a2.m.a(new nd4(mb0Var, mzVar, (byte) 0));
                mb0Var.a = (byte) 0;
                mb0Var.b = -9223372036854775807L;
                return mb0Var;
        }
    }

    public final void r(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.r(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // n95
    public final EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((bm2) this.b).s(eGLDisplay, obj, i, z);
    }

    @Override // ox9
    public final void t(int i, int i2) {
        ((uw9) this.b).k1(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((ng6) this.b).getClass();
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

    @Override // u42
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // ox9
    public final boolean v0(px9 px9Var) {
        return false;
    }

    @Override // ox9
    public final void v1(Editable editable) {
        ((vw9) this.c).i();
        ((uw9) this.b).z1();
    }

    public final void w(ey4 ey4Var, boolean z) {
        hz4 hz4Var = (hz4) this.b;
        Context context = hz4Var.w.b;
        ey4 ey4Var2 = hz4Var.y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.w(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // ox9
    public final void x(px9 px9Var, int i, int i2) {
        m6c E0;
        uw9 uw9Var = (uw9) this.b;
        if (((vw9) this.c).d || i == i2 || (E0 = uw9Var.E0()) == null) {
            return;
        }
        if (E0.w() && E0.W == uw9Var.W0()) {
            return;
        }
        px9Var.post(new h21(this, px9Var, i2, E0, uw9Var, i, (byte) 3));
    }

    public final void z(ey4 ey4Var, boolean z) {
        ey4 ey4Var2 = ((hz4) this.b).y;
        if (ey4Var2 != null) {
            ey4Var2.p().o.z(ey4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                w5c.o();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // k2d
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override // ddc
    public final void G() {
    }

    @Override // u42
    public final void h0() {
    }

    @Override // u42
    public final void k0() {
    }

    @Override // dk6
    public final void o() {
    }

    @Override // ddc
    public final void r0() {
    }

    @Override // ox9
    public final void w0() {
    }

    @Override // ddc
    public final void A0(long j) {
    }

    @Override // u42
    public final void B0(TLRPC.User user) {
    }

    @Override // ddc
    public final void J(float f) {
    }

    @Override // ddc
    public final void O(boolean z) {
    }

    @Override // ddc
    public final void S(float f) {
    }

    @Override // ddc
    public final void Z(long j) {
    }

    @Override // ddc
    public final void a0(boolean z) {
    }

    @Override // ddc
    public final void e0(float f) {
    }

    @Override // dk6
    public final void i(boolean z) {
    }

    @Override // ddc
    public final void i0(float f) {
    }

    @Override // ddc
    public final void m(int i) {
    }

    @Override // k2d
    public final void onSeekFinished(pl plVar) {
    }

    @Override // k2d
    public final void onSeekStarted(pl plVar) {
    }

    @Override // k2d
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ddc
    public final void p(float f) {
    }

    @Override // ddc
    public final void q0(float f) {
    }

    @Override // ddc
    public final void t0(float f) {
    }

    @Override // ddc
    public final void v(float f) {
    }

    @Override // u42
    public final void y0(Object obj) {
    }

    public /* synthetic */ ct4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ ct4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ct4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public ct4(qye qyeVar) {
        this.a = (byte) 4;
        zkf.h(qyeVar);
        this.b = qyeVar;
    }

    @Override // ddc
    public final void P(float f, int i) {
    }

    @Override // ddc
    public final void c0(float f, int i) {
    }

    @Override // ddc
    public final void p0(float f, int i) {
    }

    @Override // ddc
    public final void x0(int i, long j) {
    }

    @Override // ddc
    public final void y(long j, boolean z) {
    }

    public ct4(hz4 hz4Var) {
        this.a = (byte) 3;
        this.b = hz4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public ct4(x9b[] x9bVarArr) {
        this.a = (byte) 13;
        this.b = x9bVarArr;
        this.c = new bs5();
    }

    public ct4(j45 j45Var) {
        this.a = (byte) 23;
        this.b = j45Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new k45(j45Var, new int[]{1}));
    }

    public ct4(ng6 ng6Var, w4d w4dVar) {
        this.a = (byte) 8;
        this.b = ng6Var;
        this.c = (bo6) new r39(w4dVar, bo6.d).x(bo6.class);
    }

    public ct4(ju8 ju8Var) {
        this.a = (byte) 20;
        this.c = ju8Var;
        this.b = new aq8(this, (byte) 13);
    }

    public /* synthetic */ ct4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ct4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public ct4(zq9 zq9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = b16.q(zq9Var);
        this.c = iArr;
    }

    @Override // u42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
