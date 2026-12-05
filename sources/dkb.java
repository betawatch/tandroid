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
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dkb implements e5a, dq3, bmb, sa4, hg9, gmd, OnCompleteListener, cwd, whd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public dkb(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = qnb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new onb(k));
            return;
        }
        String k2 = qnb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                onb onbVar = (onb) hashMap.get(str.trim());
                if (onbVar != null) {
                    ((ArrayList) this.b).add(onbVar);
                }
            }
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
        xsa xsaVar;
        dzd dzdVar;
        xsa xsaVar2;
        ab4 ab4Var;
        ey eyVar = (ey) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        q0e q0eVar = (q0e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        q0eVar.getClass();
        jc6 j = eyVar.j();
        hc6 hc6Var = j.b;
        hc6Var.getClass();
        vze vzeVar = q0eVar.B;
        ab4[] ab4VarArr = vzeVar == null ? null : vzeVar.b;
        if (ab4VarArr != null) {
            int length = ab4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    ab4Var = null;
                    break;
                }
                ab4Var = ab4VarArr[r11];
                if ("location_updates_with_callback".equals(ab4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (ab4Var != null && ab4Var.b() >= 1) {
                z = true;
                xsaVar = q0eVar.G;
                synchronized (xsaVar) {
                    try {
                        try {
                            dzd dzdVar2 = (dzd) q0eVar.G.get(hc6Var);
                            if (dzdVar2 == null || z) {
                                dzdVar = new dzd(eyVar);
                                q0eVar.G.put(hc6Var, dzdVar);
                            } else {
                                dzdVar2.U(j);
                                dzdVar = dzdVar2;
                                dzdVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(hc6Var.a);
                            String str = hc6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                wff wffVar = (wff) q0eVar.k();
                                if (dzdVar2 == null) {
                                    dzdVar2 = null;
                                }
                                axd axdVar = new axd(null, taskCompletionSource);
                                Parcel R = wffVar.R();
                                int i = qtd.a;
                                R.writeInt(1);
                                int r = q6f.r(R, 20293);
                                q6f.q(R, 1, 4);
                                R.writeInt(2);
                                q6f.f(R, 2, dzdVar2);
                                q6f.f(R, 3, dzdVar);
                                q6f.l(R, 6, sb2);
                                q6f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                qtd.c(R, axdVar);
                                wffVar.V(R, 88);
                                xsaVar2 = xsaVar;
                            } else {
                                wff wffVar2 = (wff) q0eVar.k();
                                int i2 = locationRequest.a;
                                xsaVar2 = xsaVar;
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
                                a0e a0eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                i1e i1eVar = new i1e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), a0eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                vxd vxdVar = new vxd(taskCompletionSource, dzdVar);
                                int i6 = dzd.c;
                                IInterface queryLocalInterface = dzdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface hkfVar = queryLocalInterface instanceof xnf ? (xnf) queryLocalInterface : new hkf(dzdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = vxdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface tueVar = queryLocalInterface2 instanceof e5f ? (e5f) queryLocalInterface2 : new tue(vxdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = wffVar2.R();
                                int i7 = qtd.a;
                                R2.writeInt(1);
                                int r2 = q6f.r(R2, 20293);
                                q6f.q(R2, 1, 4);
                                R2.writeInt(1);
                                q6f.k(R2, 2, i1eVar, 0);
                                q6f.f(R2, 5, hkfVar.asBinder());
                                q6f.f(R2, 6, tueVar.asBinder());
                                q6f.l(R2, 8, sb2);
                                q6f.s(R2, r2);
                                wffVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = xsaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        xsaVar = q0eVar.G;
        synchronized (xsaVar) {
        }
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        cbd cbdVar = (cbd) this.c;
        cbdVar.c.a(f);
        cbdVar.d.a(f);
        cbdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final int B(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void C(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new oo(status));
            }
        }
    }

    public final void D(cue cueVar) {
        try {
            L(cueVar, (jye) this.b);
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void E(cue cueVar, int i, long j) {
        try {
            yxe yxeVar = (yxe) ((jye) this.b).g();
            yxeVar.b();
            jye.p((jye) yxeVar.b, i);
            jye jyeVar = (jye) yxeVar.a();
            this.b = jyeVar;
            if (j != 0) {
                yxe yxeVar2 = (yxe) jyeVar.g();
                yxeVar2.b();
                jye.r((jye) yxeVar2.b, j);
                jyeVar = (jye) yxeVar2.a();
            }
            L(cueVar, jyeVar);
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(cue cueVar, long j, boolean z) {
        try {
            qte qteVar = (qte) cueVar.g();
            d0f d0fVar = (d0f) cueVar.o().g();
            d0fVar.b();
            d1f.n((d1f) d0fVar.b, z);
            qteVar.b();
            cue.r((cue) qteVar.b, (d1f) d0fVar.a());
            cue cueVar2 = (cue) qteVar.a();
            jye jyeVar = (jye) this.b;
            if (j != 0) {
                yxe yxeVar = (yxe) jyeVar.g();
                yxeVar.b();
                jye.r((jye) yxeVar.b, j);
                jyeVar = (jye) yxeVar.a();
            }
            L(cueVar2, jyeVar);
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(cue cueVar, int i, long j, boolean z) {
        try {
            yxe yxeVar = (yxe) ((jye) this.b).g();
            yxeVar.b();
            jye.p((jye) yxeVar.b, i);
            this.b = (jye) yxeVar.a();
            qte qteVar = (qte) cueVar.g();
            d0f d0fVar = (d0f) cueVar.o().g();
            d0fVar.b();
            d1f.n((d1f) d0fVar.b, z);
            qteVar.b();
            cue.r((cue) qteVar.b, (d1f) d0fVar.a());
            cue cueVar2 = (cue) qteVar.a();
            jye jyeVar = (jye) this.b;
            if (j != 0) {
                yxe yxeVar2 = (yxe) jyeVar.g();
                yxeVar2.b();
                jye.r((jye) yxeVar2.b, j);
                jyeVar = (jye) yxeVar2.a();
            }
            L(cueVar2, jyeVar);
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(twe tweVar) {
        try {
            j1f t = r1f.t();
            t.c((jye) this.b);
            t.b();
            r1f.p((r1f) t.b, tweVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(x2f x2fVar) {
        try {
            m41 m41Var = (m41) this.c;
            j1f t = r1f.t();
            t.c((jye) this.b);
            t.b();
            r1f.r((r1f) t.b, x2fVar);
            m41Var.o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // sa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(float f, int i) {
        boolean z;
        cbd cbdVar = (cbd) this.c;
        boolean z2 = true;
        if ((cbdVar.c() == 0.0f && cbdVar.s == 2) || cbdVar.s == 3) {
            cbdVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = cbdVar.x;
            int i3 = cbdVar.w;
            if (i2 != i3) {
                cbdVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                cbdVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        cbdVar.a();
    }

    public final void K(m3f m3fVar) {
        if (m3fVar == null) {
            return;
        }
        try {
            j1f t = r1f.t();
            t.c((jye) this.b);
            t.b();
            r1f.s((r1f) t.b, m3fVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(cue cueVar, jye jyeVar) {
        if (cueVar == null) {
            return;
        }
        try {
            j1f t = r1f.t();
            t.c(jyeVar);
            t.b();
            r1f.n((r1f) t.b, cueVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(cve cveVar, jye jyeVar) {
        try {
            j1f t = r1f.t();
            t.c(jyeVar);
            t.b();
            r1f.o((r1f) t.b, cveVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // dq3
    public final void a(String str, String str2) {
        lvc lvcVar = (lvc) this.c;
        eq3 eq3Var = (eq3) this.b;
        if (!lvcVar.K) {
            if (eq3Var == lvcVar.f) {
                lvcVar.a(str, str2);
                return;
            }
            return;
        }
        if (eq3Var == lvcVar.V) {
            lvcVar.V = null;
            if (!str.isEmpty()) {
                lvcVar.v(eq3Var, str);
            }
            lvcVar.f();
            ef4.b("VoiceLive: field: final words in (" + lvcVar.M.size() + " words)");
            lvcVar.p();
            return;
        }
        if (eq3Var != lvcVar.f) {
            return;
        }
        ef4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            lvcVar.v(eq3Var, str);
        }
        lvcVar.f = null;
        if (ebf.a == lvcVar) {
            ebf.a = null;
        }
        lvcVar.d = null;
        lvcVar.e = null;
        lvcVar.f();
        lvcVar.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 11:
                wfd wfdVar = new wfd((sd4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                nfd nfdVar = (nfd) ((lgd) obj).k();
                so soVar = (so) this.c;
                Parcel c = nfdVar.c();
                bfd.c(c, wfdVar);
                bfd.b(c, soVar);
                nfdVar.d(c, 1);
                return;
            case 14:
                n(obj, obj2);
                return;
            default:
                asd asdVar = (asd) this.b;
                String str = (String) this.c;
                iuf iufVar = (iuf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                n4f.j("Not connected to device", asdVar.G == 2);
                wjd wjdVar = (wjd) iufVar.k();
                Parcel R = wjdVar.R();
                R.writeString(str);
                wjdVar.W(R, 5);
                synchronized (asdVar.t) {
                    if (asdVar.q != null) {
                        taskCompletionSource.setException(gzd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        asdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // e5a
    public final void b(l48 l48Var) {
        wdc wdcVar = (wdc) this.c;
        SparseArray sparseArray = wdcVar.h;
        af1 af1Var = (af1) this.b;
        if (l48Var.A() != 0 || (l48Var.A() & 128) == 0) {
            return;
        }
        l48Var.O(6);
        int a = l48Var.a() / 4;
        for (int i = 0; i < a; i++) {
            l48Var.k(0, 4, af1Var.b);
            af1Var.l(0);
            int f = af1Var.f(16);
            af1Var.n(3);
            if (f == 0) {
                af1Var.n(13);
            } else {
                int f2 = af1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new f5a(new p9c(wdcVar, f2)));
                    wdcVar.n++;
                }
            }
        }
        if (wdcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // dq3
    public final void d(String[] strArr, float[] fArr, int i) {
        eq3 eq3Var = (eq3) this.b;
        lvc lvcVar = (lvc) this.c;
        if (eq3Var == lvcVar.f) {
            String[] g = dp3.g(strArr, fArr, i);
            lvcVar.J = g;
            ovc ovcVar = lvcVar.h;
            if (ovcVar != null) {
                ovcVar.setDetected(g);
            }
            dvc dvcVar = lvcVar.L;
            if (dvcVar != null) {
                dvcVar.setDetected(lvcVar.J);
            }
        }
    }

    @Override // dq3
    public final void e(float f) {
        eq3 eq3Var = (eq3) this.b;
        lvc lvcVar = (lvc) this.c;
        if (eq3Var == lvcVar.f) {
            lvcVar.e(f);
        }
    }

    @Override // gmd
    public final void f(String str, long j, int i, rld rldVar, long j2, long j3) {
        ((zld) this.c).g = null;
        gmd gmdVar = (gmd) this.b;
        if (gmdVar != null) {
            gmdVar.f(str, j, i, rldVar, j2, j3);
        }
    }

    @Override // whd
    public final void g(Bitmap bitmap) {
        wqb wqbVar = (wqb) this.b;
        wqbVar.c = bitmap;
        zhf zhfVar = (zhf) this.c;
        zhfVar.l = wqbVar;
        zhfVar.b();
    }

    @Override // dq3
    public final void h(String str) {
        ((lvc) this.c).o((eq3) this.b, str, -1);
    }

    @Override // gmd
    public final void i(String str, long j, long j2, long j3) {
        gmd gmdVar = (gmd) this.b;
        if (gmdVar != null) {
            gmdVar.i(str, j, j2, j3);
        }
    }

    @Override // dq3
    public final void j(int i, String str) {
        ((lvc) this.c).o((eq3) this.b, str, i);
    }

    @Override // dq3
    public final void k(String str) {
        eq3 eq3Var = (eq3) this.b;
        lvc lvcVar = (lvc) this.c;
        if (eq3Var == lvcVar.f) {
            lvcVar.k(str);
        }
    }

    @Override // bmb
    public final /* synthetic */ rlb l(int i, int i2, byte[] bArr) {
        return io9.c(this, bArr, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(q7d.b(r11, r6)) == false) goto L58;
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
    @Override // bmb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, amb ambVar, kv2 kv2Var) {
        s7d s7dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        dkb dkbVar = this;
        l48 l48Var = (l48) dkbVar.b;
        l48Var.L(i + i2, bArr);
        l48Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            z7d.d(l48Var);
            while (!TextUtils.isEmpty(l48Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = l48Var.b;
                        String n = l48Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        l48Var.N(i5);
                        if (c2 == 0) {
                            r0f.b(new du9(arrayList2), ambVar, kv2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(l48Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    zf6.i("A style block was found after the first cue.");
                                    return;
                                }
                                l48Var.n(StandardCharsets.UTF_8);
                                q7d q7dVar = (q7d) dkbVar.c;
                                l48 l48Var2 = q7dVar.a;
                                StringBuilder sb2 = q7dVar.b;
                                sb2.setLength(0);
                                int i6 = l48Var.b;
                                while (!TextUtils.isEmpty(l48Var.n(StandardCharsets.UTF_8))) {
                                }
                                l48Var2.L(l48Var.b, l48Var.a);
                                l48Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    q7d.c(l48Var2);
                                    if (l48Var2.a() >= 5 && "::cue".equals(l48Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = l48Var2.b;
                                        String b = q7d.b(l48Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                l48Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = l48Var2.b;
                                                int i9 = l48Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) l48Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = l48Var2.y((i8 - 1) - l48Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(q7d.b(l48Var2, sb2))) {
                                                r7d r7dVar = new r7d();
                                                r7dVar.a = "";
                                                r7dVar.b = "";
                                                r7dVar.c = Collections.EMPTY_SET;
                                                r7dVar.d = "";
                                                r7dVar.e = str2;
                                                r7dVar.g = z;
                                                r7dVar.i = z;
                                                r7dVar.j = i4;
                                                r7dVar.k = i4;
                                                r7dVar.l = i4;
                                                r7dVar.m = i4;
                                                r7dVar.n = i4;
                                                r7dVar.p = i4;
                                                r7dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = q7d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            r7dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = wjc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        r7dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        r7dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        r7dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        q4f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        r7dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = l48Var2.b;
                                                    str5 = q7d.b(l48Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        l48Var2.N(i11);
                                                        q7d.c(l48Var2);
                                                        String a = q7d.a(l48Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(q7d.b(l48Var2, sb2))) {
                                                            q7d.c(l48Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = l48Var2.b;
                                                                    String b2 = q7d.b(l48Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        l48Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = l48Var2.b;
                                                                String b3 = q7d.b(l48Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        l48Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    r7dVar.f = tn2.a(sb, true);
                                                                    r7dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        r7dVar.h = tn2.a(sb, true);
                                                                        r7dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                r7dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                r7dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            r7dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                r7dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            r7dVar.e = wzd.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    r7dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = q7d.d.matcher(wzd.c(sb));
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
                                                                                            r7dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            r7dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            r7dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            xob.b();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    r7dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    qnd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            r7dVar.l = 1;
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
                                                    arrayList3.add(r7dVar);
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
                                Pattern pattern = x7d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = l48Var.n(charset);
                                if (n2 == null) {
                                    s7dVar = null;
                                } else {
                                    Pattern pattern2 = x7d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        s7dVar = x7d.d(null, matcher3, l48Var, arrayList);
                                    } else {
                                        s7dVar = null;
                                        String n3 = l48Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                s7dVar = x7d.d(n2.trim(), matcher4, l48Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (s7dVar != null) {
                                    arrayList2.add(s7dVar);
                                }
                            }
                            dkbVar = this;
                        }
                    }
                }
            }
        } catch (o48 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void o(ue9 ue9Var, e79 e79Var) {
        ct ctVar = (ct) this.b;
        dpc dpcVar = (dpc) ctVar.get(ue9Var);
        if (dpcVar == null) {
            dpcVar = dpc.a();
            ctVar.put(ue9Var, dpcVar);
        }
        dpcVar.c = e79Var;
        dpcVar.a |= 8;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        me1 me1Var;
        qpd qpdVar = (qpd) this.b;
        me1 me1Var2 = (me1) this.c;
        t07 t07Var = qpdVar.b;
        ui6 ui6Var = qpd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            ui6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ui6Var.a, ui6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
                boolean z3 = !z && me1Var2.y;
                if (t07Var != null || (me1Var = qpdVar.c) == null) {
                }
                boolean z4 = me1Var.w;
                boolean z5 = me1Var.s;
                u07 u07Var = new u07();
                if (Build.VERSION.SDK_INT >= 30) {
                    u07Var.b = z3;
                    u07Var.d = z4;
                    u07Var.c = z5;
                }
                t07.i(new v07(u07Var));
                Log.i(ui6Var.a, ui6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(qpdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    yqd yqdVar = qpdVar.e;
                    n4f.h(yqdVar);
                    wod wodVar = new wod(yqdVar);
                    t07.b();
                    t07.c().f = wodVar;
                    fif.a(hef.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(ui6Var.a, ui6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
        if (z) {
        }
        if (t07Var != null) {
        }
    }

    @Override // bmb
    public final int p() {
        return 1;
    }

    public final void q(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new lnc(this, ob3Var, (byte) 1));
        }
    }

    public final String r(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((onb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? qnb.k(str, (Attributes) this.c) : str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer s(String str) {
        String r = r(str);
        if (r == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(r.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = qnb.a;
            String lowerCase = r.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -734239628:
                    if (lowerCase.equals("yellow")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 112785:
                    break;
                case 3027034:
                    if (lowerCase.equals("blue")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3068707:
                    if (lowerCase.equals("cyan")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3181155:
                    if (lowerCase.equals("gray")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 93818879:
                    if (lowerCase.equals("black")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 98619139:
                    if (lowerCase.equals("green")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 113101865:
                    if (lowerCase.equals("white")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 828922025:
                    if (lowerCase.equals("magenta")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return -256;
                case 1:
                    return -65536;
                case 2:
                    return -16776961;
                case 3:
                    return -16711681;
                case 4:
                    return -7829368;
                case 5:
                    return -16777216;
                case 6:
                    return -16711936;
                case 7:
                    return -1;
                case '\b':
                    return -65281;
                default:
                    return null;
            }
        }
    }

    public final boolean t() {
        pyc pycVar = (pyc) this.c;
        return pycVar.R0 > 0.0f || pycVar.u0();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        lw9 lw9Var = (lw9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : lw9Var.d(bundle).onSuccessTask(pq3.d, djd.a);
    }

    public final e79 u(ue9 ue9Var, int i) {
        dpc dpcVar;
        e79 e79Var;
        ct ctVar = (ct) this.b;
        int d = ctVar.d(ue9Var);
        if (d >= 0 && (dpcVar = (dpc) ctVar.i(d)) != null) {
            int i2 = dpcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                dpcVar.a = i3;
                if (i == 4) {
                    e79Var = dpcVar.b;
                } else if (i == 8) {
                    e79Var = dpcVar.c;
                } else {
                    zf6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ctVar.g(d);
                    dpcVar.a = 0;
                    dpcVar.b = null;
                    dpcVar.c = null;
                    dpc.d.s0(dpcVar);
                }
                return e79Var;
            }
        }
        return null;
    }

    public final void v(ue9 ue9Var) {
        dpc dpcVar = (dpc) ((ct) this.b).get(ue9Var);
        if (dpcVar == null) {
            return;
        }
        dpcVar.a &= -2;
    }

    public final void w(ue9 ue9Var) {
        ct ctVar = (ct) this.b;
        lm6 lm6Var = (lm6) this.c;
        int m = lm6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (ue9Var == lm6Var.n(m)) {
                Object[] objArr = lm6Var.c;
                Object obj = objArr[m];
                Object obj2 = rnd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    lm6Var.a = true;
                }
            } else {
                m--;
            }
        }
        dpc dpcVar = (dpc) ctVar.get(ue9Var);
        if (dpcVar != null) {
            ctVar.remove(ue9Var);
            dpcVar.a = 0;
            dpcVar.b = null;
            dpcVar.c = null;
            dpc.d.s0(dpcVar);
        }
    }

    public final void x(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new tcb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void y(ync yncVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new umc(this, yncVar, (byte) 5));
        }
    }

    public final int z(Context context, w35 w35Var) {
        n4f.h(context);
        n4f.h(w35Var);
        int i = 0;
        if (!w35Var.v()) {
            return 0;
        }
        int i2 = w35Var.i();
        int B = B(i2);
        if (B != -1) {
            return B;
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
                i = ((c45) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override // bmb
    public final void reset() {
    }

    @Override // e5a
    public final void c(h0c h0cVar, ga4 ga4Var, ydc ydcVar) {
    }

    public /* synthetic */ dkb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ dkb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public dkb(Context context) {
        this.a = (byte) 25;
        this.c = new AtomicLong(-1L);
        this.b = new sd4(context, sd4.o, new urb("mlkit:vision"), z35.c);
    }

    public dkb(Context context, jye jyeVar) {
        this.a = (byte) 17;
        m41 m41Var = new m41((byte) 12);
        try {
            vcc.b(context);
            m41Var.c = vcc.a().c(p61.e).a("PLAY_BILLING_LIBRARY", new r54("proto"), new xid());
        } catch (Throwable unused) {
            m41Var.b = true;
        }
        this.c = m41Var;
        this.b = jyeVar;
    }

    public dkb(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new h0e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public dkb(c0e c0eVar) {
        this.a = (byte) 22;
        this.c = new n5f();
        this.b = c0eVar;
        fff.O3();
    }

    public dkb(c45 c45Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        n4f.h(c45Var);
        this.c = c45Var;
    }

    public dkb(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new l48();
                this.c = new q7d();
                break;
            case 8:
            default:
                this.b = new ct(0);
                this.c = new lm6();
                break;
            case 9:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public dkb(Handler handler, mnc mncVar) {
        this.a = (byte) 3;
        if (mncVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = mncVar;
    }

    public dkb(lvc lvcVar) {
        this.a = (byte) 5;
        this.c = lvcVar;
    }

    public dkb(wdc wdcVar) {
        this.a = (byte) 2;
        this.c = wdcVar;
        this.b = new af1(4, new byte[4]);
    }

    public /* synthetic */ dkb(byte b, boolean z) {
        this.a = b;
    }
}
