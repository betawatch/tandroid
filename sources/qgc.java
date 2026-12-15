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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qgc implements h7a, ar3, tob, pb4, ri9, zod, OnCompleteListener, vyd, qkd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public qgc(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new s68();
                this.c = new mad();
                break;
            case 6:
            default:
                this.b = new pt(0);
                this.c = new to6();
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
        lva lvaVar;
        w1e w1eVar;
        lva lvaVar2;
        xb4 xb4Var;
        oy oyVar = (oy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        i3e i3eVar = (i3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        i3eVar.getClass();
        qe6 j = oyVar.j();
        oe6 oe6Var = j.b;
        oe6Var.getClass();
        n2f n2fVar = i3eVar.B;
        xb4[] xb4VarArr = n2fVar == null ? null : n2fVar.b;
        if (xb4VarArr != null) {
            int length = xb4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    xb4Var = null;
                    break;
                }
                xb4Var = xb4VarArr[r11];
                if ("location_updates_with_callback".equals(xb4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (xb4Var != null && xb4Var.b() >= 1) {
                z = true;
                lvaVar = i3eVar.G;
                synchronized (lvaVar) {
                    try {
                        try {
                            w1e w1eVar2 = (w1e) i3eVar.G.get(oe6Var);
                            if (w1eVar2 == null || z) {
                                w1eVar = new w1e(oyVar);
                                i3eVar.G.put(oe6Var, w1eVar);
                            } else {
                                w1eVar2.U(j);
                                w1eVar = w1eVar2;
                                w1eVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(oe6Var.a);
                            String str = oe6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                pif pifVar = (pif) i3eVar.k();
                                if (w1eVar2 == null) {
                                    w1eVar2 = null;
                                }
                                tzd tzdVar = new tzd(null, taskCompletionSource);
                                Parcel R = pifVar.R();
                                int i = iwd.a;
                                R.writeInt(1);
                                int r = m9f.r(R, 20293);
                                m9f.q(R, 1, 4);
                                R.writeInt(2);
                                m9f.f(R, 2, w1eVar2);
                                m9f.f(R, 3, w1eVar);
                                m9f.l(R, 6, sb2);
                                m9f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                iwd.c(R, tzdVar);
                                pifVar.V(R, 88);
                                lvaVar2 = lvaVar;
                            } else {
                                pif pifVar2 = (pif) i3eVar.k();
                                int i2 = locationRequest.a;
                                lvaVar2 = lvaVar;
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
                                t2e t2eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                b4e b4eVar = new b4e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), t2eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                o0e o0eVar = new o0e(taskCompletionSource, w1eVar);
                                int i6 = w1e.c;
                                IInterface queryLocalInterface = w1eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface anfVar = queryLocalInterface instanceof rqf ? (rqf) queryLocalInterface : new anf(w1eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = o0eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface mxeVar = queryLocalInterface2 instanceof w7f ? (w7f) queryLocalInterface2 : new mxe(o0eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = pifVar2.R();
                                int i7 = iwd.a;
                                R2.writeInt(1);
                                int r2 = m9f.r(R2, 20293);
                                m9f.q(R2, 1, 4);
                                R2.writeInt(1);
                                m9f.k(R2, 2, b4eVar, 0);
                                m9f.f(R2, 5, anfVar.asBinder());
                                m9f.f(R2, 6, mxeVar.asBinder());
                                m9f.l(R2, 8, sb2);
                                m9f.s(R2, r2);
                                pifVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = lvaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        lvaVar = i3eVar.G;
        synchronized (lvaVar) {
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

    public final void B(vwe vweVar) {
        try {
            J(vweVar, (b1f) this.b);
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(vwe vweVar, int i, long j) {
        try {
            q0f q0fVar = (q0f) ((b1f) this.b).g();
            q0fVar.b();
            b1f.p((b1f) q0fVar.b, i);
            b1f b1fVar = (b1f) q0fVar.a();
            this.b = b1fVar;
            if (j != 0) {
                q0f q0fVar2 = (q0f) b1fVar.g();
                q0fVar2.b();
                b1f.r((b1f) q0fVar2.b, j);
                b1fVar = (b1f) q0fVar2.a();
            }
            J(vweVar, b1fVar);
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(vwe vweVar, long j, boolean z) {
        try {
            jwe jweVar = (jwe) vweVar.g();
            v2f v2fVar = (v2f) vweVar.o().g();
            v2fVar.b();
            v3f.n((v3f) v2fVar.b, z);
            jweVar.b();
            vwe.r((vwe) jweVar.b, (v3f) v2fVar.a());
            vwe vweVar2 = (vwe) jweVar.a();
            b1f b1fVar = (b1f) this.b;
            if (j != 0) {
                q0f q0fVar = (q0f) b1fVar.g();
                q0fVar.b();
                b1f.r((b1f) q0fVar.b, j);
                b1fVar = (b1f) q0fVar.a();
            }
            J(vweVar2, b1fVar);
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // pb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(float f, int i) {
        boolean z;
        vdd vddVar = (vdd) this.c;
        boolean z2 = true;
        if ((vddVar.c() == 0.0f && vddVar.s == 2) || vddVar.s == 3) {
            vddVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = vddVar.x;
            int i3 = vddVar.w;
            if (i2 != i3) {
                vddVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                vddVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        vddVar.a();
    }

    public final void F(vwe vweVar, int i, long j, boolean z) {
        try {
            q0f q0fVar = (q0f) ((b1f) this.b).g();
            q0fVar.b();
            b1f.p((b1f) q0fVar.b, i);
            this.b = (b1f) q0fVar.a();
            jwe jweVar = (jwe) vweVar.g();
            v2f v2fVar = (v2f) vweVar.o().g();
            v2fVar.b();
            v3f.n((v3f) v2fVar.b, z);
            jweVar.b();
            vwe.r((vwe) jweVar.b, (v3f) v2fVar.a());
            vwe vweVar2 = (vwe) jweVar.a();
            b1f b1fVar = (b1f) this.b;
            if (j != 0) {
                q0f q0fVar2 = (q0f) b1fVar.g();
                q0fVar2.b();
                b1f.r((b1f) q0fVar2.b, j);
                b1fVar = (b1f) q0fVar2.a();
            }
            J(vweVar2, b1fVar);
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(lze lzeVar) {
        try {
            b4f t = j4f.t();
            t.c((b1f) this.b);
            t.b();
            j4f.p((j4f) t.b, lzeVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(p5f p5fVar) {
        try {
            w41 w41Var = (w41) this.c;
            b4f t = j4f.t();
            t.c((b1f) this.b);
            t.b();
            j4f.r((j4f) t.b, p5fVar);
            w41Var.r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(e6f e6fVar) {
        if (e6fVar == null) {
            return;
        }
        try {
            b4f t = j4f.t();
            t.c((b1f) this.b);
            t.b();
            j4f.s((j4f) t.b, e6fVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(vwe vweVar, b1f b1fVar) {
        if (vweVar == null) {
            return;
        }
        try {
            b4f t = j4f.t();
            t.c(b1fVar);
            t.b();
            j4f.n((j4f) t.b, vweVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(vxe vxeVar, b1f b1fVar) {
        try {
            b4f t = j4f.t();
            t.c(b1fVar);
            t.b();
            j4f.o((j4f) t.b, vxeVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // ar3
    public final void a(String str, String str2) {
        fyc fycVar = (fyc) this.c;
        br3 br3Var = (br3) this.b;
        if (br3Var != null && br3Var == fycVar.H) {
            if (!str.isEmpty()) {
                fycVar.y(br3Var, str);
            }
            bg4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            fycVar.i(false);
            return;
        }
        if (!fycVar.N) {
            if (br3Var == fycVar.f) {
                fycVar.a(str, str2);
                return;
            }
            return;
        }
        if (br3Var == fycVar.Y) {
            fycVar.Y = null;
            if (!str.isEmpty()) {
                fycVar.y(br3Var, str);
            }
            fycVar.f();
            bg4.b("VoiceLive: field: final words in (" + fycVar.P.size() + " words)");
            fycVar.r();
            return;
        }
        if (br3Var != fycVar.f) {
            return;
        }
        bg4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            fycVar.y(br3Var, str);
        }
        fycVar.f = null;
        if (bef.a == fycVar) {
            bef.a = null;
        }
        fycVar.d = null;
        fycVar.e = null;
        fycVar.f();
        fycVar.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ri9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 9:
                pid pidVar = new pid((pe4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                gid gidVar = (gid) ((fjd) obj).k();
                fp fpVar = (fp) this.c;
                Parcel c = gidVar.c();
                uhd.c(c, pidVar);
                uhd.b(c, fpVar);
                gidVar.d(c, 1);
                return;
            case 12:
                n(obj, obj2);
                return;
            default:
                sud sudVar = (sud) this.b;
                String str = (String) this.c;
                bxf bxfVar = (bxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                j7f.j("Not connected to device", sudVar.G == 2);
                qmd qmdVar = (qmd) bxfVar.k();
                Parcel R = qmdVar.R();
                R.writeString(str);
                qmdVar.W(R, 5);
                synchronized (sudVar.t) {
                    if (sudVar.q != null) {
                        taskCompletionSource.setException(z1e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        sudVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // h7a
    public final void b(s68 s68Var) {
        rgc rgcVar = (rgc) this.c;
        SparseArray sparseArray = rgcVar.h;
        nf1 nf1Var = (nf1) this.b;
        if (s68Var.A() != 0 || (s68Var.A() & 128) == 0) {
            return;
        }
        s68Var.O(6);
        int a = s68Var.a() / 4;
        for (int i = 0; i < a; i++) {
            s68Var.k(0, 4, nf1Var.b);
            nf1Var.l(0);
            int f = nf1Var.f(16);
            nf1Var.n(3);
            if (f == 0) {
                nf1Var.n(13);
            } else {
                int f2 = nf1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new i7a(new jcc(rgcVar, f2)));
                    rgcVar.n++;
                }
            }
        }
        if (rgcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // ar3
    public final void d(String[] strArr, float[] fArr, int i) {
        br3 br3Var = (br3) this.b;
        fyc fycVar = (fyc) this.c;
        if (br3Var == fycVar.f) {
            String[] g = zp3.g(strArr, fArr, i);
            fycVar.M = g;
            iyc iycVar = fycVar.h;
            if (iycVar != null) {
                iycVar.setDetected(g);
            }
            vxc vxcVar = fycVar.O;
            if (vxcVar != null) {
                vxcVar.setDetected(fycVar.M);
            }
        }
    }

    @Override // ar3
    public final void e(float f) {
        br3 br3Var = (br3) this.b;
        fyc fycVar = (fyc) this.c;
        if (br3Var == fycVar.f) {
            fycVar.e(f);
        }
    }

    @Override // qkd
    public final void f(Bitmap bitmap) {
        eza ezaVar = (eza) this.b;
        ezaVar.b = bitmap;
        skf skfVar = (skf) this.c;
        skfVar.l = ezaVar;
        skfVar.b();
    }

    @Override // zod
    public final void g(String str, long j, int i, kod kodVar, long j2, long j3) {
        ((sod) this.c).g = null;
        zod zodVar = (zod) this.b;
        if (zodVar != null) {
            zodVar.g(str, j, i, kodVar, j2, j3);
        }
    }

    @Override // ar3
    public final void h(String str) {
        ((fyc) this.c).q((br3) this.b, str, -1);
    }

    @Override // zod
    public final void i(String str, long j, long j2, long j3) {
        zod zodVar = (zod) this.b;
        if (zodVar != null) {
            zodVar.i(str, j, j2, j3);
        }
    }

    @Override // tob
    public final /* synthetic */ job j(int i, int i2, byte[] bArr) {
        return ps9.c(this, bArr, i2);
    }

    @Override // ar3
    public final void k(int i, String str) {
        ((fyc) this.c).q((br3) this.b, str, i);
    }

    @Override // ar3
    public final void l(String str) {
        br3 br3Var = (br3) this.b;
        fyc fycVar = (fyc) this.c;
        if (br3Var == fycVar.f) {
            fycVar.l(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(mad.b(r11, r6)) == false) goto L58;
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
    @Override // tob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, sob sobVar, ew2 ew2Var) {
        oad oadVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        qgc qgcVar = this;
        s68 s68Var = (s68) qgcVar.b;
        s68Var.L(i + i2, bArr);
        s68Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            vad.d(s68Var);
            while (!TextUtils.isEmpty(s68Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = s68Var.b;
                        String n = s68Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        s68Var.N(i5);
                        if (c2 == 0) {
                            o3f.b(new bn9(arrayList2), sobVar, ew2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(s68Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    gi6.j("A style block was found after the first cue.");
                                    return;
                                }
                                s68Var.n(StandardCharsets.UTF_8);
                                mad madVar = (mad) qgcVar.c;
                                s68 s68Var2 = madVar.a;
                                StringBuilder sb2 = madVar.b;
                                sb2.setLength(0);
                                int i6 = s68Var.b;
                                while (!TextUtils.isEmpty(s68Var.n(StandardCharsets.UTF_8))) {
                                }
                                s68Var2.L(s68Var.b, s68Var.a);
                                s68Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    mad.c(s68Var2);
                                    if (s68Var2.a() >= 5 && "::cue".equals(s68Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = s68Var2.b;
                                        String b = mad.b(s68Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                s68Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = s68Var2.b;
                                                int i9 = s68Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) s68Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = s68Var2.y((i8 - 1) - s68Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(mad.b(s68Var2, sb2))) {
                                                nad nadVar = new nad();
                                                nadVar.a = "";
                                                nadVar.b = "";
                                                nadVar.c = Collections.EMPTY_SET;
                                                nadVar.d = "";
                                                nadVar.e = str2;
                                                nadVar.g = z;
                                                nadVar.i = z;
                                                nadVar.j = i4;
                                                nadVar.k = i4;
                                                nadVar.l = i4;
                                                nadVar.m = i4;
                                                nadVar.n = i4;
                                                nadVar.p = i4;
                                                nadVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = mad.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            nadVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = nmc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        nadVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        nadVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        nadVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        k7f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        nadVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = s68Var2.b;
                                                    str5 = mad.b(s68Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        s68Var2.N(i11);
                                                        mad.c(s68Var2);
                                                        String a = mad.a(s68Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(mad.b(s68Var2, sb2))) {
                                                            mad.c(s68Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = s68Var2.b;
                                                                    String b2 = mad.b(s68Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        s68Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = s68Var2.b;
                                                                String b3 = mad.b(s68Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        s68Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    nadVar.f = oo2.a(sb, true);
                                                                    nadVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        nadVar.h = oo2.a(sb, true);
                                                                        nadVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                nadVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                nadVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            nadVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                nadVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            nadVar.e = p2e.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    nadVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = mad.d.matcher(p2e.c(sb));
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
                                                                                            nadVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            nadVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            nadVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            prb.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    nadVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    jqd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            nadVar.l = 1;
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
                                                    arrayList3.add(nadVar);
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
                                Pattern pattern = tad.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = s68Var.n(charset);
                                if (n2 == null) {
                                    oadVar = null;
                                } else {
                                    Pattern pattern2 = tad.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        oadVar = tad.d(null, matcher3, s68Var, arrayList);
                                    } else {
                                        oadVar = null;
                                        String n3 = s68Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                oadVar = tad.d(n2.trim(), matcher4, s68Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (oadVar != null) {
                                    arrayList2.add(oadVar);
                                }
                            }
                            qgcVar = this;
                        }
                    }
                }
            }
        } catch (v68 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void o(eh9 eh9Var, o99 o99Var) {
        pt ptVar = (pt) this.b;
        vrc vrcVar = (vrc) ptVar.get(eh9Var);
        if (vrcVar == null) {
            vrcVar = vrc.a();
            ptVar.put(eh9Var, vrcVar);
        }
        vrcVar.c = o99Var;
        vrcVar.a |= 8;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        ze1 ze1Var;
        isd isdVar = (isd) this.b;
        ze1 ze1Var2 = (ze1) this.c;
        o27 o27Var = isdVar.b;
        bl6 bl6Var = isd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            bl6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(bl6Var.a, bl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
                boolean z3 = !z && ze1Var2.y;
                if (o27Var != null || (ze1Var = isdVar.c) == null) {
                }
                boolean z4 = ze1Var.w;
                boolean z5 = ze1Var.s;
                p27 p27Var = new p27();
                if (Build.VERSION.SDK_INT >= 30) {
                    p27Var.b = z3;
                    p27Var.d = z4;
                    p27Var.c = z5;
                }
                o27.i(new q27(p27Var));
                Log.i(bl6Var.a, bl6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(isdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    qtd qtdVar = isdVar.e;
                    j7f.h(qtdVar);
                    prd prdVar = new prd(qtdVar);
                    o27.b();
                    o27.c().f = prdVar;
                    ykf.a(ahf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(bl6Var.a, bl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
        if (z) {
        }
        if (o27Var != null) {
        }
    }

    @Override // tob
    public final int p() {
        return 1;
    }

    public final void q(kc3 kc3Var) {
        synchronized (kc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new eqc(this, kc3Var, (byte) 1));
        }
    }

    public final boolean r() {
        i1d i1dVar = (i1d) this.c;
        return i1dVar.R0 > 0.0f || i1dVar.v0();
    }

    public final o99 s(eh9 eh9Var, int i) {
        vrc vrcVar;
        o99 o99Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(eh9Var);
        if (d >= 0 && (vrcVar = (vrc) ptVar.i(d)) != null) {
            int i2 = vrcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                vrcVar.a = i3;
                if (i == 4) {
                    o99Var = vrcVar.b;
                } else if (i == 8) {
                    o99Var = vrcVar.c;
                } else {
                    gi6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    vrcVar.a = 0;
                    vrcVar.b = null;
                    vrcVar.c = null;
                    vrc.d.q0(vrcVar);
                }
                return o99Var;
            }
        }
        return null;
    }

    public final void t(eh9 eh9Var) {
        vrc vrcVar = (vrc) ((pt) this.b).get(eh9Var);
        if (vrcVar == null) {
            return;
        }
        vrcVar.a &= -2;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        sy9 sy9Var = (sy9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : sy9Var.d(bundle).onSuccessTask(mr3.d, xld.a);
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        vdd vddVar = (vdd) this.c;
        vddVar.c.a(f);
        vddVar.d.a(f);
        vddVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void v(eh9 eh9Var) {
        pt ptVar = (pt) this.b;
        to6 to6Var = (to6) this.c;
        int m = to6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (eh9Var == to6Var.n(m)) {
                Object[] objArr = to6Var.c;
                Object obj = objArr[m];
                Object obj2 = kqd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    to6Var.a = true;
                }
            } else {
                m--;
            }
        }
        vrc vrcVar = (vrc) ptVar.get(eh9Var);
        if (vrcVar != null) {
            ptVar.remove(eh9Var);
            vrcVar.a = 0;
            vrcVar.b = null;
            vrcVar.c = null;
            vrc.d.q0(vrcVar);
        }
    }

    public final void w(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ifb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void x(qqc qqcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new hlc(this, qqcVar, (byte) 15));
        }
    }

    public final int y(Context context, y55 y55Var) {
        j7f.h(context);
        j7f.h(y55Var);
        int i = 0;
        if (!y55Var.v()) {
            return 0;
        }
        int i2 = y55Var.i();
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
                i = ((e65) this.c).c(context, i2);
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

    @Override // tob
    public final void reset() {
    }

    public /* synthetic */ qgc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // h7a
    public final void c(c3c c3cVar, db4 db4Var, tgc tgcVar) {
    }

    public /* synthetic */ qgc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qgc(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new pe4(context, pe4.o, new nub("mlkit:vision"), b65.c);
    }

    public qgc(Context context, b1f b1fVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            pfc.b(context);
            w41Var.c = pfc.a().c(c71.e).a("PLAY_BILLING_LIBRARY", new n64("proto"), new rld());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = b1fVar;
    }

    public qgc(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new z2e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qgc(zxd zxdVar) {
        this.a = (byte) 20;
        this.c = new f8f();
        this.b = zxdVar;
        yhf.M3();
    }

    public qgc(e65 e65Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        j7f.h(e65Var);
        this.c = e65Var;
    }

    public /* synthetic */ qgc(byte b, boolean z) {
        this.a = b;
    }

    public qgc(Handler handler, fqc fqcVar) {
        this.a = (byte) 1;
        if (fqcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = fqcVar;
    }

    public qgc(fyc fycVar) {
        this.a = (byte) 3;
        this.c = fycVar;
    }

    public qgc(rgc rgcVar) {
        this.a = (byte) 0;
        this.c = rgcVar;
        this.b = new nf1(4, new byte[4]);
    }
}
