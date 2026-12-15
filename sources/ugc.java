// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ugc implements k7a, br3, yob, qb4, ui9, dpd, OnCompleteListener, zyd, ukd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ugc(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new v68();
                this.c = new qad();
                break;
            case 6:
            default:
                this.b = new pt(0);
                this.c = new wo6();
                break;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void n(Object obj, Object obj2) {
        boolean z;
        ova ovaVar;
        a2e a2eVar;
        ova ovaVar2;
        yb4 yb4Var;
        oy oyVar = (oy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        m3e m3eVar = (m3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        m3eVar.getClass();
        te6 j = oyVar.j();
        re6 re6Var = j.b;
        re6Var.getClass();
        r2f r2fVar = m3eVar.B;
        yb4[] yb4VarArr = r2fVar == null ? null : r2fVar.b;
        if (yb4VarArr != null) {
            int length = yb4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    yb4Var = null;
                    break;
                }
                yb4Var = yb4VarArr[r11];
                if ("location_updates_with_callback".equals(yb4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (yb4Var != null && yb4Var.b() >= 1) {
                z = true;
                ovaVar = m3eVar.G;
                synchronized (ovaVar) {
                    try {
                        try {
                            a2e a2eVar2 = (a2e) m3eVar.G.get(re6Var);
                            if (a2eVar2 == null || z) {
                                a2eVar = new a2e(oyVar);
                                m3eVar.G.put(re6Var, a2eVar);
                            } else {
                                a2eVar2.U(j);
                                a2eVar = a2eVar2;
                                a2eVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(re6Var.a);
                            String str = re6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                tif tifVar = (tif) m3eVar.k();
                                if (a2eVar2 == null) {
                                    a2eVar2 = null;
                                }
                                xzd xzdVar = new xzd(null, taskCompletionSource);
                                Parcel R = tifVar.R();
                                int i = mwd.a;
                                R.writeInt(1);
                                int r = q9f.r(R, 20293);
                                q9f.q(R, 1, 4);
                                R.writeInt(2);
                                q9f.f(R, 2, a2eVar2);
                                q9f.f(R, 3, a2eVar);
                                q9f.l(R, 6, sb2);
                                q9f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                mwd.c(R, xzdVar);
                                tifVar.V(R, 88);
                                ovaVar2 = ovaVar;
                            } else {
                                tif tifVar2 = (tif) m3eVar.k();
                                int i2 = locationRequest.a;
                                ovaVar2 = ovaVar;
                                long j2 = locationRequest.b;
                                long j3 = locationRequest.c;
                                long j4 = locationRequest.d;
                                long j5 = locationRequest.e;
                                int i3 = locationRequest.f;
                                float f = locationRequest.h;
                                boolean z2 = locationRequest.n;
                                long j6 = locationRequest.r;
                                int i4 = locationRequest.s;
                                int i5 = locationRequest.w;
                                String str2 = locationRequest.x;
                                boolean z3 = locationRequest.y;
                                WorkSource workSource = locationRequest.E;
                                x2e x2eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                f4e f4eVar = new f4e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), x2eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                s0e s0eVar = new s0e(taskCompletionSource, a2eVar);
                                int i6 = a2e.c;
                                IInterface queryLocalInterface = a2eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface enfVar = queryLocalInterface instanceof vqf ? (vqf) queryLocalInterface : new enf(a2eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = s0eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface qxeVar = queryLocalInterface2 instanceof a8f ? (a8f) queryLocalInterface2 : new qxe(s0eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = tifVar2.R();
                                int i7 = mwd.a;
                                R2.writeInt(1);
                                int r2 = q9f.r(R2, 20293);
                                q9f.q(R2, 1, 4);
                                R2.writeInt(1);
                                q9f.k(R2, 2, f4eVar, 0);
                                q9f.f(R2, 5, enfVar.asBinder());
                                q9f.f(R2, 6, qxeVar.asBinder());
                                q9f.l(R2, 8, sb2);
                                q9f.s(R2, r2);
                                tifVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = ovaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        ovaVar = m3eVar.G;
        synchronized (ovaVar) {
        }
    }

    public final void A(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new bp(status));
            }
        }
    }

    public final void B(zwe zweVar) {
        try {
            J(zweVar, (f1f) this.b);
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(zwe zweVar, int i, long j) {
        try {
            u0f u0fVar = (u0f) ((f1f) this.b).g();
            u0fVar.b();
            f1f.p((f1f) u0fVar.b, i);
            f1f f1fVar = (f1f) u0fVar.a();
            this.b = f1fVar;
            if (j != 0) {
                u0f u0fVar2 = (u0f) f1fVar.g();
                u0fVar2.b();
                f1f.r((f1f) u0fVar2.b, j);
                f1fVar = (f1f) u0fVar2.a();
            }
            J(zweVar, f1fVar);
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(zwe zweVar, long j, boolean z) {
        try {
            nwe nweVar = (nwe) zweVar.g();
            z2f z2fVar = (z2f) zweVar.o().g();
            z2fVar.b();
            z3f.n((z3f) z2fVar.b, z);
            nweVar.b();
            zwe.r((zwe) nweVar.b, (z3f) z2fVar.a());
            zwe zweVar2 = (zwe) nweVar.a();
            f1f f1fVar = (f1f) this.b;
            if (j != 0) {
                u0f u0fVar = (u0f) f1fVar.g();
                u0fVar.b();
                f1f.r((f1f) u0fVar.b, j);
                f1fVar = (f1f) u0fVar.a();
            }
            J(zweVar2, f1fVar);
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // qb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(float f, int i) {
        boolean z;
        zdd zddVar = (zdd) this.c;
        boolean z2 = true;
        if ((zddVar.c() == 0.0f && zddVar.s == 2) || zddVar.s == 3) {
            zddVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = zddVar.x;
            int i3 = zddVar.w;
            if (i2 != i3) {
                zddVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                zddVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        zddVar.a();
    }

    public final void F(zwe zweVar, int i, long j, boolean z) {
        try {
            u0f u0fVar = (u0f) ((f1f) this.b).g();
            u0fVar.b();
            f1f.p((f1f) u0fVar.b, i);
            this.b = (f1f) u0fVar.a();
            nwe nweVar = (nwe) zweVar.g();
            z2f z2fVar = (z2f) zweVar.o().g();
            z2fVar.b();
            z3f.n((z3f) z2fVar.b, z);
            nweVar.b();
            zwe.r((zwe) nweVar.b, (z3f) z2fVar.a());
            zwe zweVar2 = (zwe) nweVar.a();
            f1f f1fVar = (f1f) this.b;
            if (j != 0) {
                u0f u0fVar2 = (u0f) f1fVar.g();
                u0fVar2.b();
                f1f.r((f1f) u0fVar2.b, j);
                f1fVar = (f1f) u0fVar2.a();
            }
            J(zweVar2, f1fVar);
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(pze pzeVar) {
        try {
            f4f t = n4f.t();
            t.c((f1f) this.b);
            t.b();
            n4f.p((n4f) t.b, pzeVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(t5f t5fVar) {
        try {
            w41 w41Var = (w41) this.c;
            f4f t = n4f.t();
            t.c((f1f) this.b);
            t.b();
            n4f.r((n4f) t.b, t5fVar);
            w41Var.r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(i6f i6fVar) {
        if (i6fVar == null) {
            return;
        }
        try {
            f4f t = n4f.t();
            t.c((f1f) this.b);
            t.b();
            n4f.s((n4f) t.b, i6fVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(zwe zweVar, f1f f1fVar) {
        if (zweVar == null) {
            return;
        }
        try {
            f4f t = n4f.t();
            t.c(f1fVar);
            t.b();
            n4f.n((n4f) t.b, zweVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(zxe zxeVar, f1f f1fVar) {
        try {
            f4f t = n4f.t();
            t.c(f1fVar);
            t.b();
            n4f.o((n4f) t.b, zxeVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // br3
    public final void a(String str, String str2) {
        jyc jycVar = (jyc) this.c;
        cr3 cr3Var = (cr3) this.b;
        if (cr3Var != null && cr3Var == jycVar.H) {
            if (!str.isEmpty()) {
                jycVar.y(cr3Var, str);
            }
            cg4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            jycVar.i(false);
            return;
        }
        if (!jycVar.N) {
            if (cr3Var == jycVar.f) {
                jycVar.a(str, str2);
                return;
            }
            return;
        }
        if (cr3Var == jycVar.Y) {
            jycVar.Y = null;
            if (!str.isEmpty()) {
                jycVar.y(cr3Var, str);
            }
            jycVar.f();
            cg4.b("VoiceLive: field: final words in (" + jycVar.P.size() + " words)");
            jycVar.r();
            return;
        }
        if (cr3Var != jycVar.f) {
            return;
        }
        cg4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            jycVar.y(cr3Var, str);
        }
        jycVar.f = null;
        if (fef.a == jycVar) {
            fef.a = null;
        }
        jycVar.d = null;
        jycVar.e = null;
        jycVar.f();
        jycVar.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 9:
                tid tidVar = new tid((qe4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                kid kidVar = (kid) ((jjd) obj).k();
                fp fpVar = (fp) this.c;
                Parcel c = kidVar.c();
                yhd.c(c, tidVar);
                yhd.b(c, fpVar);
                kidVar.d(c, 1);
                return;
            case 12:
                n(obj, obj2);
                return;
            default:
                wud wudVar = (wud) this.b;
                String str = (String) this.c;
                fxf fxfVar = (fxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                n7f.j("Not connected to device", wudVar.G == 2);
                umd umdVar = (umd) fxfVar.k();
                Parcel R = umdVar.R();
                R.writeString(str);
                umdVar.W(R, 5);
                synchronized (wudVar.t) {
                    if (wudVar.q != null) {
                        taskCompletionSource.setException(d2e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        wudVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // k7a
    public final void b(v68 v68Var) {
        vgc vgcVar = (vgc) this.c;
        SparseArray sparseArray = vgcVar.h;
        nf1 nf1Var = (nf1) this.b;
        if (v68Var.A() != 0 || (v68Var.A() & 128) == 0) {
            return;
        }
        v68Var.O(6);
        int a = v68Var.a() / 4;
        for (int i = 0; i < a; i++) {
            v68Var.k(0, 4, nf1Var.b);
            nf1Var.l(0);
            int f = nf1Var.f(16);
            nf1Var.n(3);
            if (f == 0) {
                nf1Var.n(13);
            } else {
                int f2 = nf1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new l7a(new ncc(vgcVar, f2)));
                    vgcVar.n++;
                }
            }
        }
        if (vgcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // br3
    public final void d(String[] strArr, float[] fArr, int i) {
        cr3 cr3Var = (cr3) this.b;
        jyc jycVar = (jyc) this.c;
        if (cr3Var == jycVar.f) {
            String[] g = zp3.g(strArr, fArr, i);
            jycVar.M = g;
            myc mycVar = jycVar.h;
            if (mycVar != null) {
                mycVar.setDetected(g);
            }
            ayc aycVar = jycVar.O;
            if (aycVar != null) {
                aycVar.setDetected(jycVar.M);
            }
        }
    }

    @Override // br3
    public final void e(float f) {
        cr3 cr3Var = (cr3) this.b;
        jyc jycVar = (jyc) this.c;
        if (cr3Var == jycVar.f) {
            jycVar.e(f);
        }
    }

    @Override // ukd
    public final void f(Bitmap bitmap) {
        hza hzaVar = (hza) this.b;
        hzaVar.b = bitmap;
        wkf wkfVar = (wkf) this.c;
        wkfVar.l = hzaVar;
        wkfVar.b();
    }

    @Override // dpd
    public final void g(String str, long j, int i, ood oodVar, long j2, long j3) {
        ((wod) this.c).g = null;
        dpd dpdVar = (dpd) this.b;
        if (dpdVar != null) {
            dpdVar.g(str, j, i, oodVar, j2, j3);
        }
    }

    @Override // br3
    public final void h(String str) {
        ((jyc) this.c).q((cr3) this.b, str, -1);
    }

    @Override // dpd
    public final void i(String str, long j, long j2, long j3) {
        dpd dpdVar = (dpd) this.b;
        if (dpdVar != null) {
            dpdVar.i(str, j, j2, j3);
        }
    }

    @Override // yob
    public final /* synthetic */ oob j(int i, int i2, byte[] bArr) {
        return ss9.c(this, bArr, i2);
    }

    @Override // br3
    public final void k(int i, String str) {
        ((jyc) this.c).q((cr3) this.b, str, i);
    }

    @Override // br3
    public final void l(String str) {
        cr3 cr3Var = (cr3) this.b;
        jyc jycVar = (jyc) this.c;
        if (cr3Var == jycVar.f) {
            jycVar.l(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(qad.b(r11, r6)) == false) goto L58;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // yob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, xob xobVar, ew2 ew2Var) {
        sad sadVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        ugc ugcVar = this;
        v68 v68Var = (v68) ugcVar.b;
        v68Var.L(i + i2, bArr);
        v68Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            zad.d(v68Var);
            while (!TextUtils.isEmpty(v68Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z = false;
                int i4 = -1;
                int i5 = 0;
                char c2 = 65535;
                while (true) {
                    ?? r9 = 1;
                    if (c2 == 65535) {
                        i5 = v68Var.b;
                        String n = v68Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        v68Var.N(i5);
                        if (c2 == 0) {
                            s3f.b(new en9(arrayList2), xobVar, ew2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(v68Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    ji6.j("A style block was found after the first cue.");
                                    return;
                                }
                                v68Var.n(StandardCharsets.UTF_8);
                                qad qadVar = (qad) ugcVar.c;
                                v68 v68Var2 = qadVar.a;
                                StringBuilder sb2 = qadVar.b;
                                sb2.setLength(0);
                                int i6 = v68Var.b;
                                while (!TextUtils.isEmpty(v68Var.n(StandardCharsets.UTF_8))) {
                                }
                                v68Var2.L(v68Var.b, v68Var.a);
                                v68Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    qad.c(v68Var2);
                                    if (v68Var2.a() >= 5 && "::cue".equals(v68Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = v68Var2.b;
                                        String b = qad.b(v68Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                v68Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = v68Var2.b;
                                                int i9 = v68Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) v68Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = v68Var2.y((i8 - 1) - v68Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(qad.b(v68Var2, sb2))) {
                                                rad radVar = new rad();
                                                radVar.a = "";
                                                radVar.b = "";
                                                radVar.c = Collections.EMPTY_SET;
                                                radVar.d = "";
                                                radVar.e = str2;
                                                radVar.g = z;
                                                radVar.i = z;
                                                radVar.j = i4;
                                                radVar.k = i4;
                                                radVar.l = i4;
                                                radVar.m = i4;
                                                radVar.n = i4;
                                                radVar.p = i4;
                                                radVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = qad.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            radVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = smc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        radVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        radVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        radVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        o7f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        radVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = v68Var2.b;
                                                    str5 = qad.b(v68Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        v68Var2.N(i11);
                                                        qad.c(v68Var2);
                                                        String a = qad.a(v68Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(qad.b(v68Var2, sb2))) {
                                                            qad.c(v68Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = v68Var2.b;
                                                                    String b2 = qad.b(v68Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        v68Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = v68Var2.b;
                                                                String b3 = qad.b(v68Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        v68Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    radVar.f = oo2.a(sb, true);
                                                                    radVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        radVar.h = oo2.a(sb, true);
                                                                        radVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                radVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                radVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            radVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                radVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            radVar.e = t2e.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    radVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = qad.d.matcher(t2e.c(sb));
                                                                                if (matcher2.matches()) {
                                                                                    String group2 = matcher2.group(2);
                                                                                    group2.getClass();
                                                                                    switch (group2.hashCode()) {
                                                                                        case 37:
                                                                                            if (group2.equals("%")) {
                                                                                                c = 0;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3240:
                                                                                            if (group2.equals("em")) {
                                                                                                c = 1;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3592:
                                                                                            if (group2.equals("px")) {
                                                                                                c = 2;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    c = 65535;
                                                                                    switch (c) {
                                                                                        case 0:
                                                                                            r0 = 1;
                                                                                            radVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            radVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            radVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            vrb.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    radVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    nqd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            radVar.l = 1;
                                                                        }
                                                                        z4 = r0;
                                                                        z3 = z5;
                                                                        z = false;
                                                                    }
                                                                }
                                                                r0 = i3;
                                                                z4 = r0;
                                                                z3 = z5;
                                                                z = false;
                                                            }
                                                            r0 = 1;
                                                            z4 = r0;
                                                            z3 = z5;
                                                            z = false;
                                                        }
                                                    }
                                                    r0 = z4;
                                                    z4 = r0;
                                                    z3 = z5;
                                                    z = false;
                                                }
                                                boolean z7 = z4;
                                                if ("}".equals(str5)) {
                                                    arrayList3.add(radVar);
                                                }
                                                r9 = z7;
                                                z = false;
                                                i4 = -1;
                                                str2 = null;
                                            }
                                        }
                                    }
                                    str = str2;
                                    if (str == null) {
                                    }
                                }
                            } else if (c2 == 3) {
                                Pattern pattern = xad.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = v68Var.n(charset);
                                if (n2 == null) {
                                    sadVar = null;
                                } else {
                                    Pattern pattern2 = xad.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        sadVar = xad.d(null, matcher3, v68Var, arrayList);
                                    } else {
                                        sadVar = null;
                                        String n3 = v68Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                sadVar = xad.d(n2.trim(), matcher4, v68Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (sadVar != null) {
                                    arrayList2.add(sadVar);
                                }
                            }
                            ugcVar = this;
                        }
                    }
                }
            }
        } catch (y68 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void o(hh9 hh9Var, r99 r99Var) {
        pt ptVar = (pt) this.b;
        zrc zrcVar = (zrc) ptVar.get(hh9Var);
        if (zrcVar == null) {
            zrcVar = zrc.a();
            ptVar.put(hh9Var, zrcVar);
        }
        zrcVar.c = r99Var;
        zrcVar.a |= 8;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        ze1 ze1Var;
        msd msdVar = (msd) this.b;
        ze1 ze1Var2 = (ze1) this.c;
        r27 r27Var = msdVar.b;
        el6 el6Var = msd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            el6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(el6Var.a, el6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
                boolean z3 = !z && ze1Var2.y;
                if (r27Var != null || (ze1Var = msdVar.c) == null) {
                }
                boolean z4 = ze1Var.w;
                boolean z5 = ze1Var.s;
                s27 s27Var = new s27();
                if (Build.VERSION.SDK_INT >= 30) {
                    s27Var.b = z3;
                    s27Var.d = z4;
                    s27Var.c = z5;
                }
                r27.i(new t27(s27Var));
                Log.i(el6Var.a, el6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(msdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    utd utdVar = msdVar.e;
                    n7f.h(utdVar);
                    trd trdVar = new trd(utdVar);
                    r27.b();
                    r27.c().f = trdVar;
                    clf.a(ehf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(el6Var.a, el6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
        if (z) {
        }
        if (r27Var != null) {
        }
    }

    @Override // yob
    public final int p() {
        return 1;
    }

    public final void q(kc3 kc3Var) {
        synchronized (kc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new iqc(this, kc3Var, (byte) 1));
        }
    }

    public final boolean r() {
        m1d m1dVar = (m1d) this.c;
        return m1dVar.R0 > 0.0f || m1dVar.v0();
    }

    public final r99 s(hh9 hh9Var, int i) {
        zrc zrcVar;
        r99 r99Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(hh9Var);
        if (d >= 0 && (zrcVar = (zrc) ptVar.i(d)) != null) {
            int i2 = zrcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                zrcVar.a = i3;
                if (i == 4) {
                    r99Var = zrcVar.b;
                } else if (i == 8) {
                    r99Var = zrcVar.c;
                } else {
                    ji6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    zrcVar.a = 0;
                    zrcVar.b = null;
                    zrcVar.c = null;
                    zrc.d.q0(zrcVar);
                }
                return r99Var;
            }
        }
        return null;
    }

    public final void t(hh9 hh9Var) {
        zrc zrcVar = (zrc) ((pt) this.b).get(hh9Var);
        if (zrcVar == null) {
            return;
        }
        zrcVar.a &= -2;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        vy9 vy9Var = (vy9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : vy9Var.d(bundle).onSuccessTask(nr3.d, bmd.a);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        zdd zddVar = (zdd) this.c;
        zddVar.c.a(f);
        zddVar.d.a(f);
        zddVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void v(hh9 hh9Var) {
        pt ptVar = (pt) this.b;
        wo6 wo6Var = (wo6) this.c;
        int m = wo6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (hh9Var == wo6Var.n(m)) {
                Object[] objArr = wo6Var.c;
                Object obj = objArr[m];
                Object obj2 = oqd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    wo6Var.a = true;
                }
            } else {
                m--;
            }
        }
        zrc zrcVar = (zrc) ptVar.get(hh9Var);
        if (zrcVar != null) {
            ptVar.remove(hh9Var);
            zrcVar.a = 0;
            zrcVar.b = null;
            zrcVar.c = null;
            zrc.d.q0(zrcVar);
        }
    }

    public final void w(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new lfb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void x(uqc uqcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new hlc(this, uqcVar, (byte) 16));
        }
    }

    public final int y(Context context, b65 b65Var) {
        n7f.h(context);
        n7f.h(b65Var);
        int i = 0;
        if (!b65Var.v()) {
            return 0;
        }
        int i2 = b65Var.i();
        int z = z(i2);
        if (z != -1) {
            return z;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 >= sparseIntArray.size()) {
                    i = -1;
                    break;
                }
                int keyAt = sparseIntArray.keyAt(i3);
                if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                    break;
                }
                i3++;
            }
            if (i == -1) {
                i = ((h65) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int z(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override // yob
    public final void reset() {
    }

    public /* synthetic */ ugc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ugc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // k7a
    public final void c(g3c g3cVar, eb4 eb4Var, xgc xgcVar) {
    }

    public ugc(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new qe4(context, qe4.o, new rub("mlkit:vision"), e65.c);
    }

    public ugc(Context context, f1f f1fVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            tfc.b(context);
            w41Var.c = tfc.a().c(c71.e).a("PLAY_BILLING_LIBRARY", new o64("proto"), new vld());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = f1fVar;
    }

    public ugc(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new d3e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public ugc(dyd dydVar) {
        this.a = (byte) 20;
        this.c = new j8f();
        this.b = dydVar;
        cif.M3();
    }

    public ugc(h65 h65Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        n7f.h(h65Var);
        this.c = h65Var;
    }

    public /* synthetic */ ugc(byte b, boolean z) {
        this.a = b;
    }

    public ugc(Handler handler, jqc jqcVar) {
        this.a = (byte) 1;
        if (jqcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = jqcVar;
    }

    public ugc(jyc jycVar) {
        this.a = (byte) 3;
        this.c = jycVar;
    }

    public ugc(vgc vgcVar) {
        this.a = (byte) 0;
        this.c = vgcVar;
        this.b = new nf1(4, new byte[4]);
    }
}
