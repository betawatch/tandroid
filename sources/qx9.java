// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ qx9(cy9 cy9Var, long j, byte b) {
        this.a = b;
        this.b = cy9Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        az6 az6Var;
        cz6 cz6Var;
        File file;
        ws1 ws1Var;
        sqc sqcVar;
        switch (this.a) {
            case 0:
                cy9 cy9Var = this.b;
                long j = this.c;
                if (cy9Var.b0 == 6) {
                    cy9Var.J = j;
                    cy9Var.P = 0L;
                    cy9Var.L = 0L;
                    cy9Var.M = j;
                    cy9Var.x(2);
                    cy9Var.l.X(cy9Var.V, cy9Var.J * 1000, cy9Var.s);
                    break;
                }
                break;
            default:
                cy9 cy9Var2 = this.b;
                long j2 = this.c;
                if (cy9Var2.b0 == 4) {
                    cy9Var2.P = j2;
                    long min = Math.min(cy9Var2.r, j2);
                    cy9Var2.J = min;
                    cy9Var2.L = 0L;
                    cy9Var2.M = min;
                    cy9Var2.b.setSurfaceTextureListener(null);
                    cy9Var2.b.setTransform(cy9Var2.h);
                    b94 b94Var = new b94(cy9Var2.a);
                    int i = mpc.m0;
                    a7f.p(!b94Var.A);
                    b94Var.C = false;
                    o94 a = b94Var.a();
                    cy9Var2.X = a;
                    a.s1(cy9Var2.b);
                    o94 o94Var = cy9Var2.X;
                    Uri fromFile = Uri.fromFile(cy9Var2.W);
                    vy6 vy6Var = new vy6();
                    yy6 yy6Var = new yy6();
                    List list = Collections.EMPTY_LIST;
                    uu5 uu5Var = wu5.b;
                    fi9 fi9Var = fi9.e;
                    az6 az6Var2 = new az6();
                    dz6 dz6Var = dz6.d;
                    a7f.p(yy6Var.b == null || yy6Var.a != null);
                    if (fromFile != null) {
                        c = 1;
                        az6Var = az6Var2;
                        cz6Var = new cz6(fromFile, null, yy6Var.a != null ? new zy6(yy6Var) : null, null, list, null, fi9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        az6Var = az6Var2;
                        cz6Var = null;
                    }
                    o94Var.q0(new hz6("", new xy6(vy6Var), cz6Var, new bz6(az6Var), pz6.M, dz6Var));
                    cy9Var2.X.n0(0);
                    cy9Var2.X.R(1.0f);
                    cy9Var2.X.y(cy9Var2.a0);
                    cy9Var2.X.a();
                    cy9Var2.X.k1(cy9Var2.L);
                    cy9Var2.m.b("preview player prepared: durationMs=" + cy9Var2.J + ", trim=" + cy9Var2.L + ".." + cy9Var2.M);
                    cy9Var2.x(5);
                    ul4 ul4Var = cy9Var2.d;
                    long j3 = cy9Var2.J;
                    long j4 = cy9Var2.L;
                    long j5 = cy9Var2.M;
                    ((r) ul4Var.b).x.setProgress(((float) j3) / 60000.0f);
                    r rVar = (r) ul4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) ul4Var.b;
                    if (rVar2.W == null) {
                        cy9 cy9Var3 = rVar2.Q;
                        if (cy9Var3 == null) {
                            file = null;
                        } else {
                            cy9.v();
                            file = cy9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) ul4Var.b;
                            rVar3.V = rVar3.i(file, j3, null);
                            r rVar4 = (r) ul4Var.b;
                            qoc qocVar = rVar4.V;
                            qocVar.a = j4 > 0 ? j4 : -1L;
                            qocVar.b = j5 < j3 ? j5 : -1L;
                            ov7 f = ov7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) ul4Var.b).n);
                            qoc qocVar2 = ((r) ul4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = qocVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(ov7.t2, objArr);
                            float max = Math.max(1L, j3);
                            float f2 = j4 / max;
                            float f3 = j5 / max;
                            ix5 ix5Var = ((r) ul4Var.b).b;
                            if (ix5Var != null && (ws1Var = ((om1) ix5Var).b.a0) != null && (sqcVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                sqcVar.b = max2;
                                sqcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                sqcVar.invalidate();
                            }
                        }
                    }
                    cy9Var2.r();
                    break;
                }
                break;
        }
    }
}
