// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class gu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ gu9(su9 su9Var, long j, byte b) {
        this.a = b;
        this.b = su9Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        uw6 uw6Var;
        ww6 ww6Var;
        File file;
        ns1 ns1Var;
        smc smcVar;
        switch (this.a) {
            case 0:
                su9 su9Var = this.b;
                long j = this.c;
                if (su9Var.b0 == 6) {
                    su9Var.J = j;
                    su9Var.P = 0L;
                    su9Var.L = 0L;
                    su9Var.M = j;
                    su9Var.x(2);
                    su9Var.l.V(su9Var.V, su9Var.J * 1000, su9Var.s);
                    break;
                }
                break;
            default:
                su9 su9Var2 = this.b;
                long j2 = this.c;
                if (su9Var2.b0 == 4) {
                    su9Var2.P = j2;
                    long min = Math.min(su9Var2.r, j2);
                    su9Var2.J = min;
                    su9Var2.L = 0L;
                    su9Var2.M = min;
                    su9Var2.b.setSurfaceTextureListener(null);
                    su9Var2.b.setTransform(su9Var2.h);
                    g84 g84Var = new g84(su9Var2.a);
                    int i = llc.l0;
                    v2f.p(!g84Var.A);
                    g84Var.C = false;
                    t84 a = g84Var.a();
                    su9Var2.X = a;
                    a.s1(su9Var2.b);
                    t84 t84Var = su9Var2.X;
                    Uri fromFile = Uri.fromFile(su9Var2.W);
                    pw6 pw6Var = new pw6();
                    sw6 sw6Var = new sw6();
                    List list = Collections.EMPTY_LIST;
                    gs5 gs5Var = is5.b;
                    se9 se9Var = se9.e;
                    uw6 uw6Var2 = new uw6();
                    xw6 xw6Var = xw6.d;
                    v2f.p(sw6Var.b == null || sw6Var.a != null);
                    if (fromFile != null) {
                        c = 1;
                        uw6Var = uw6Var2;
                        ww6Var = new ww6(fromFile, null, sw6Var.a != null ? new tw6(sw6Var) : null, null, list, null, se9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        uw6Var = uw6Var2;
                        ww6Var = null;
                    }
                    t84Var.q0(new bx6("", new rw6(pw6Var), ww6Var, new vw6(uw6Var), jx6.M, xw6Var));
                    su9Var2.X.n0(0);
                    su9Var2.X.R(1.0f);
                    su9Var2.X.y(su9Var2.a0);
                    su9Var2.X.a();
                    su9Var2.X.k1(su9Var2.L);
                    su9Var2.m.b("preview player prepared: durationMs=" + su9Var2.J + ", trim=" + su9Var2.L + ".." + su9Var2.M);
                    su9Var2.x(5);
                    bo4 bo4Var = su9Var2.d;
                    long j3 = su9Var2.J;
                    long j4 = su9Var2.L;
                    long j5 = su9Var2.M;
                    ((r) bo4Var.b).x.setProgress(((float) j3) / 60000.0f);
                    r rVar = (r) bo4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) bo4Var.b;
                    if (rVar2.W == null) {
                        su9 su9Var3 = rVar2.Q;
                        if (su9Var3 == null) {
                            file = null;
                        } else {
                            su9.v();
                            file = su9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) bo4Var.b;
                            rVar3.V = rVar3.i(file, j3, null);
                            r rVar4 = (r) bo4Var.b;
                            okc okcVar = rVar4.V;
                            okcVar.a = j4 > 0 ? j4 : -1L;
                            okcVar.b = j5 < j3 ? j5 : -1L;
                            ds7 f = ds7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) bo4Var.b).n);
                            okc okcVar2 = ((r) bo4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = okcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(ds7.r2, objArr);
                            float max = Math.max(1L, j3);
                            float f2 = j4 / max;
                            float f3 = j5 / max;
                            vu5 vu5Var = ((r) bo4Var.b).b;
                            if (vu5Var != null && (ns1Var = ((fm1) vu5Var).b.a0) != null && (smcVar = ns1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                smcVar.b = max2;
                                smcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                smcVar.invalidate();
                            }
                        }
                    }
                    su9Var2.r();
                    break;
                }
                break;
        }
    }
}
