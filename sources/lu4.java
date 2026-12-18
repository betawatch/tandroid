// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Canvas;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import j$.util.DesugarCollections;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lu4 implements du4, x32, b16, a8b, e85, zac, t95, jk0, og9, tc9, uc9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public lu4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                break;
            case 14:
                this.b = new o97((byte) 21);
                break;
            case 26:
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    @Override // e85
    public final void A(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            c0e.k(eGLContext, eGLDisplay);
        }
    }

    public final void B(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.B(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void C(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.C(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void D(ax4 ax4Var, Bundle bundle, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.D(ax4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void E(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.E(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // x32
    public final boolean F() {
        return false;
    }

    public final void G(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.G(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d42 d42Var = (d42) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = d42Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            p07 p07Var = (p07) selectedPhotos.values().iterator().next();
            String str = p07Var.h;
            if (str == null) {
                str = p07Var.I;
            }
            ra6 ra6Var = (ra6) this.c;
            ra6Var.U(ra6Var.X(str, true));
            d42Var.dismiss();
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // zac
    public final void I(boolean z, float f) {
        pr8 pr8Var = (pr8) this.b;
        ws8 ws8Var = (ws8) this.c;
        b0d b0dVar = ws8Var.d;
        if (b0dVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * b0dVar.U());
            ws8Var.e = U;
            ws8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            cm.r(pr8Var);
            cm.g3(pr8Var, 120L);
        }
    }

    public final void J(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.J(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // x32
    public final boolean J0() {
        System.currentTimeMillis();
        return true;
    }

    public final void K(String str, PrintWriter printWriter) {
        sm6 sm6Var = (sm6) this.c;
        if (sm6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            z5b z5bVar = sm6Var.b;
            if (i >= z5bVar.c) {
                return;
            }
            rm6 rm6Var = (rm6) z5bVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(sm6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(rm6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(rm6Var.l);
            fud fudVar = rm6Var.l;
            String concat2 = concat.concat("  ");
            fudVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(fudVar.a);
            if (fudVar.b || fudVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(fudVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(fudVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (fudVar.c || fudVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(fudVar.c);
                printWriter.print(" mReset=");
                printWriter.println(fudVar.d);
            }
            if (fudVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(fudVar.g);
                printWriter.print(" waiting=");
                fudVar.g.getClass();
                printWriter.println(false);
            }
            if (fudVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(fudVar.h);
                printWriter.print(" waiting=");
                fudVar.h.getClass();
                printWriter.println(false);
            }
            if (rm6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(rm6Var.n);
                n51 n51Var = rm6Var.n;
                String concat3 = concat.concat("  ");
                n51Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(n51Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            fud fudVar2 = rm6Var.l;
            Object obj = rm6Var.e;
            Object obj2 = obj != ew7.k ? obj : null;
            fudVar2.getClass();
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
            printWriter.println(rm6Var.c > 0);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory L(String str) {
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

    public final synchronized Map N() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final boolean O(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            oo9 oo9Var = (oo9) ((HashMap) this.c).get(l);
            z = (oo9Var == null || oo9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final boolean P(ra7 ra7Var, String str) {
        int i = ra7Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, ra7Var.a) == 0 : context.checkPermission(str, i, ra7Var.c) == 0;
    }

    public final void S(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        lg8 lg8Var = ((vf8) this.c).a;
        if (equals) {
            lg8Var.Z1(true, str2, (p88) this.b, this, lg8Var.F1);
        } else {
            lg8Var.Y1(true, false);
        }
    }

    public final void T(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        sl8 sl8Var = (sl8) this.c;
        kub kubVar = sl8Var.e;
        kub.E1 = f;
        jub jubVar = kubVar.D0;
        if (jubVar != null) {
            jubVar.setSpeed(f);
        }
        xl8 xl8Var = sl8Var.x;
        int i = xl8.I3;
        xl8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    public final void U(int i) {
        try {
            cwe cweVar = (cwe) this.b;
            Parcel R = cweVar.R();
            R.writeInt(i);
            cweVar.V(R, 16);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override // og9
    public final void a(ng9 ng9Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            ng9Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            ng9Var.close();
        }
    }

    @Override // e85
    public final EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext b = ((o97) this.b).b(eGLDisplay, i, iArr);
        this.c = b;
        return b;
    }

    @Override // jk0
    public final ik0 c(tf3 tf3Var, long j) {
        long j2 = tf3Var.d;
        int min = (int) Math.min(20000L, tf3Var.c - j2);
        jd8 jd8Var = (jd8) this.c;
        jd8Var.K(min);
        tf3Var.l(jd8Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (jd8Var.a() >= 4) {
            if (tr4.b(jd8Var.b, jd8Var.a) != 442) {
                jd8Var.O(1);
            } else {
                jd8Var.O(4);
                long c = pd9.c(jd8Var);
                if (c != -9223372036854775807L) {
                    long b = ((pbc) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new ik0(b, -1, j2) : new ik0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = jd8Var.b;
                    if (j4 > j) {
                        return new ik0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = jd8Var.c;
                if (jd8Var.a() >= 10) {
                    jd8Var.O(9);
                    int A = jd8Var.A() & 7;
                    if (jd8Var.a() >= A) {
                        jd8Var.O(A);
                        if (jd8Var.a() >= 4) {
                            if (tr4.b(jd8Var.b, jd8Var.a) == 443) {
                                jd8Var.O(4);
                                int H = jd8Var.H();
                                if (jd8Var.a() < H) {
                                    jd8Var.N(i4);
                                } else {
                                    jd8Var.O(H);
                                }
                            }
                            while (true) {
                                if (jd8Var.a() < 4) {
                                    break;
                                }
                                int b2 = tr4.b(jd8Var.b, jd8Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                jd8Var.O(4);
                                if (jd8Var.a() < 2) {
                                    jd8Var.N(i4);
                                    break;
                                }
                                jd8Var.N(Math.min(jd8Var.c, jd8Var.b + jd8Var.H()));
                            }
                        } else {
                            jd8Var.N(i4);
                        }
                    } else {
                        jd8Var.N(i4);
                    }
                } else {
                    jd8Var.N(i4);
                }
                i = jd8Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new ik0(j3, -2, j2 + i) : ik0.d;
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
    @Override // du4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(eu4 eu4Var, v03 v03Var) {
        ku4 ku4Var;
        int i;
        Throwable th;
        ru4 ru4Var;
        int i2;
        ou4 ou4Var;
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj = r13.a;
        switch (b) {
            case 0:
                if (v03Var instanceof ku4) {
                    ku4Var = (ku4) v03Var;
                    int i3 = ku4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        ku4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = ku4Var.a;
                        i = ku4Var.b;
                        if (i != 0) {
                            wjf.b(obj2);
                            du4 du4Var = (du4) this.b;
                            ku4Var.d = this;
                            ku4Var.e = eu4Var;
                            ku4Var.b = 1;
                            obj2 = y8f.a(du4Var, eu4Var, ku4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    wjf.b(obj2);
                                    return fscVar;
                                }
                                wzb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            eu4Var = ku4Var.e;
                            this = ku4Var.d;
                            wjf.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return fscVar;
                        }
                        z0b z0bVar = (z0b) this.c;
                        ku4Var.d = null;
                        ku4Var.e = null;
                        ku4Var.b = 2;
                        if (z0bVar.a(eu4Var, th, ku4Var) != obj) {
                            return fscVar;
                        }
                        return obj;
                    }
                }
                ku4Var = new ku4(this, v03Var);
                Object obj22 = ku4Var.a;
                i = ku4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (v03Var instanceof ru4) {
                    ru4Var = (ru4) v03Var;
                    int i4 = ru4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        ru4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = ru4Var.a;
                        i2 = ru4Var.b;
                        if (i2 != 0) {
                            wjf.b(obj3);
                            bb4 bb4Var = (bb4) this.b;
                            ou4 ou4Var2 = new ou4((wb3) this.c, eu4Var);
                            try {
                                ru4Var.d = ou4Var2;
                                ru4Var.b = 1;
                                return bb4Var.d(ou4Var2, ru4Var) == obj ? obj : fscVar;
                            } catch (i1 e) {
                                e = e;
                                ou4Var = ou4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                wzb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ou4Var = ru4Var.d;
                            try {
                                wjf.b(obj3);
                                return fscVar;
                            } catch (i1 e2) {
                                e = e2;
                            }
                        }
                        if (e.a != ou4Var) {
                            return fscVar;
                        }
                        throw e;
                    }
                }
                ru4Var = new ru4(this, v03Var);
                Object obj32 = ru4Var.a;
                i2 = ru4Var.b;
                if (i2 != 0) {
                }
                if (e.a != ou4Var) {
                }
        }
    }

    @Override // jk0
    public final void e() {
        jd8 jd8Var = (jd8) this.c;
        byte[] bArr = ovc.b;
        jd8Var.L(bArr.length, bArr);
    }

    public final void f(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(ny6.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override // a8b
    public final StackTraceElement[] g(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        a8b[] a8bVarArr = (a8b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            a8b a8bVar = a8bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = a8bVar.g(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((uq5) this.c).g(stackTraceElementArr2) : stackTraceElementArr2;
    }

    @Override // uc9
    public final Object get() {
        switch (this.a) {
            case 27:
                return new aq9((ss) ((tc9) this.b).get(), (i13) ((x16) this.c).a);
            default:
                r9d r9dVar = new r9d();
                ipf ipfVar = new ipf((byte) 29);
                Object obj = ((pf9) this.b).get();
                uc9 uc9Var = (uc9) this.c;
                return new p8a(r9dVar, ipfVar, mb0.f, (xaa) obj, uc9Var);
        }
    }

    @Override // e85
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((o97) this.b).h(eGLDisplay, obj, i, z);
    }

    public final void i(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.i(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void j(ax4 ax4Var, boolean z) {
        dy4 dy4Var = (dy4) this.b;
        Context context = dy4Var.w.b;
        ax4 ax4Var2 = dy4Var.y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.j(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.k(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // b16
    public final a16 l(bb4 bb4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) bb4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new vx6(bb4Var, (ArrayList) this.b, arrayList);
    }

    public final void n(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.n(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void q(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.q(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void r(ax4 ax4Var, boolean z) {
        ax4 ax4Var2 = ((dy4) this.b).y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.r(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // t95
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        q89 q89Var = (q89) this.c;
        float f5 = q89Var.l != null ? q89Var.o : 0.0f;
        if (f5 < 1.0f) {
            ((o89) this.b).t(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            q89Var.l.t(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((ef6) this.b).getClass();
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

    @Override // x32
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // e85
    public final l85 w(int i, int i2, int i3) {
        return ((o97) this.b).w(i, i2, i3);
    }

    public final void x(ax4 ax4Var, boolean z) {
        dy4 dy4Var = (dy4) this.b;
        Context context = dy4Var.w.b;
        ax4 ax4Var2 = dy4Var.y;
        if (ax4Var2 != null) {
            ax4Var2.p().o.x(ax4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                nhc.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // e85
    public final EGLSurface z(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return c0e.i(eGLContext, eGLDisplay);
    }

    @Override // zac
    public final void H() {
    }

    @Override // x32
    public final void n0() {
    }

    @Override // x32
    public final void s0() {
    }

    @Override // zac
    public final void u0() {
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
    }

    @Override // zac
    public final void D0(long j) {
    }

    @Override // zac
    public final void M(float f) {
    }

    @Override // zac
    public final void Q(boolean z) {
    }

    @Override // zac
    public final void W(float f) {
    }

    @Override // zac
    public final void d0(long j) {
    }

    @Override // zac
    public final void e0(boolean z) {
    }

    @Override // zac
    public final void i0(float f) {
    }

    @Override // zac
    public final void m(int i) {
    }

    @Override // zac
    public final void o0(float f) {
    }

    @Override // zac
    public final void p(float f) {
    }

    @Override // zac
    public final void t0(float f) {
    }

    @Override // zac
    public final void v(float f) {
    }

    @Override // x32
    public final void w0(Object obj) {
    }

    @Override // zac
    public final void y0(float f) {
    }

    @Override // zac
    public final void B0(int i, long j) {
    }

    @Override // zac
    public final void R(float f, int i) {
    }

    @Override // zac
    public final void f0(float f, int i) {
    }

    @Override // zac
    public final void r0(float f, int i) {
    }

    @Override // zac
    public final void y(long j, boolean z) {
    }

    public /* synthetic */ lu4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ lu4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ lu4(Object obj) {
        this.a = (byte) 16;
        this.c = obj;
        this.b = new ArrayList();
    }

    public lu4(cwe cweVar) {
        this.a = (byte) 3;
        mif.h(cweVar);
        this.b = cweVar;
    }

    public lu4(dy4 dy4Var) {
        this.a = (byte) 2;
        this.b = dy4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public lu4(a8b[] a8bVarArr) {
        this.a = (byte) 13;
        this.b = a8bVarArr;
        this.c = new uq5();
    }

    public lu4(ExecutorService executorService) {
        this.a = (byte) 28;
        this.c = new rt(0);
        this.b = executorService;
    }

    public lu4(ef6 ef6Var, m2d m2dVar) {
        this.a = (byte) 8;
        this.b = ef6Var;
        this.c = (sm6) new d99(m2dVar, sm6.d).t(sm6.class);
    }

    public lu4(pbc pbcVar) {
        this.a = (byte) 23;
        this.b = pbcVar;
        this.c = new jd8();
    }

    public lu4(ws8 ws8Var) {
        this.a = (byte) 20;
        this.c = ws8Var;
        this.b = new pr8(this, (byte) 7);
    }

    public /* synthetic */ lu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public lu4(Context context) {
        this.a = (byte) 12;
        this.c = null;
        this.b = context;
    }

    public lu4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 4;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public lu4(int i, int i2) {
        this.a = (byte) 4;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public lu4(int i, int i2, int i3) {
        this.a = (byte) 4;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public lu4(hp9 hp9Var, int[] iArr) {
        this.a = (byte) 15;
        this.b = uz5.q(hp9Var);
        this.c = iArr;
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
