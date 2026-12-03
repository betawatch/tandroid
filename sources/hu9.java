// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class hu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ hu9(tu9 tu9Var, long j, byte b) {
        this.a = b;
        this.b = tu9Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        ww6 ww6Var;
        yw6 yw6Var;
        File file;
        os1 os1Var;
        tmc tmcVar;
        switch (this.a) {
            case 0:
                tu9 tu9Var = this.b;
                long j = this.c;
                if (tu9Var.b0 == 6) {
                    tu9Var.J = j;
                    tu9Var.P = 0L;
                    tu9Var.L = 0L;
                    tu9Var.M = j;
                    tu9Var.x(2);
                    tu9Var.l.V(tu9Var.V, tu9Var.J * 1000, tu9Var.s);
                    break;
                }
                break;
            default:
                tu9 tu9Var2 = this.b;
                long j2 = this.c;
                if (tu9Var2.b0 == 4) {
                    tu9Var2.P = j2;
                    long min = Math.min(tu9Var2.r, j2);
                    tu9Var2.J = min;
                    tu9Var2.L = 0L;
                    tu9Var2.M = min;
                    tu9Var2.b.setSurfaceTextureListener(null);
                    tu9Var2.b.setTransform(tu9Var2.h);
                    h84 h84Var = new h84(tu9Var2.a);
                    int i = mlc.l0;
                    v2f.p(!h84Var.A);
                    h84Var.C = false;
                    u84 a = h84Var.a();
                    tu9Var2.X = a;
                    a.s1(tu9Var2.b);
                    u84 u84Var = tu9Var2.X;
                    Uri fromFile = Uri.fromFile(tu9Var2.W);
                    rw6 rw6Var = new rw6();
                    uw6 uw6Var = new uw6();
                    List list = Collections.EMPTY_LIST;
                    is5 is5Var = ks5.b;
                    te9 te9Var = te9.e;
                    ww6 ww6Var2 = new ww6();
                    zw6 zw6Var = zw6.d;
                    v2f.p(uw6Var.b == null || uw6Var.a != null);
                    if (fromFile != null) {
                        c = 1;
                        ww6Var = ww6Var2;
                        yw6Var = new yw6(fromFile, null, uw6Var.a != null ? new vw6(uw6Var) : null, null, list, null, te9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        ww6Var = ww6Var2;
                        yw6Var = null;
                    }
                    u84Var.q0(new dx6("", new tw6(rw6Var), yw6Var, new xw6(ww6Var), lx6.M, zw6Var));
                    tu9Var2.X.n0(0);
                    tu9Var2.X.R(1.0f);
                    tu9Var2.X.y(tu9Var2.a0);
                    tu9Var2.X.a();
                    tu9Var2.X.k1(tu9Var2.L);
                    tu9Var2.m.b("preview player prepared: durationMs=" + tu9Var2.J + ", trim=" + tu9Var2.L + ".." + tu9Var2.M);
                    tu9Var2.x(5);
                    do4 do4Var = tu9Var2.d;
                    long j3 = tu9Var2.J;
                    long j4 = tu9Var2.L;
                    long j5 = tu9Var2.M;
                    ((r) do4Var.b).x.setProgress(((float) j3) / 60000.0f);
                    r rVar = (r) do4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) do4Var.b;
                    if (rVar2.W == null) {
                        tu9 tu9Var3 = rVar2.Q;
                        if (tu9Var3 == null) {
                            file = null;
                        } else {
                            tu9.v();
                            file = tu9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) do4Var.b;
                            rVar3.V = rVar3.i(file, j3, null);
                            r rVar4 = (r) do4Var.b;
                            pkc pkcVar = rVar4.V;
                            pkcVar.a = j4 > 0 ? j4 : -1L;
                            pkcVar.b = j5 < j3 ? j5 : -1L;
                            es7 f = es7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) do4Var.b).n);
                            pkc pkcVar2 = ((r) do4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = pkcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(es7.r2, objArr);
                            float max = Math.max(1L, j3);
                            float f2 = j4 / max;
                            float f3 = j5 / max;
                            xu5 xu5Var = ((r) do4Var.b).b;
                            if (xu5Var != null && (os1Var = ((gm1) xu5Var).b.a0) != null && (tmcVar = os1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                tmcVar.b = max2;
                                tmcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                tmcVar.invalidate();
                            }
                        }
                    }
                    tu9Var2.r();
                    break;
                }
                break;
        }
    }
}
