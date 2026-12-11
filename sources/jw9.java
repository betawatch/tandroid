// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ jw9(ww9 ww9Var, long j, byte b) {
        this.a = b;
        this.b = ww9Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        fy6 fy6Var;
        hy6 hy6Var;
        File file;
        ws1 ws1Var;
        zoc zocVar;
        switch (this.a) {
            case 0:
                ww9 ww9Var = this.b;
                long j = this.c;
                if (ww9Var.b0 == 6) {
                    ww9Var.J = j;
                    ww9Var.P = 0L;
                    ww9Var.L = 0L;
                    ww9Var.M = j;
                    ww9Var.x(2);
                    ww9Var.l.X(ww9Var.V, ww9Var.J * 1000, ww9Var.s);
                    break;
                }
                break;
            default:
                ww9 ww9Var2 = this.b;
                long j2 = this.c;
                if (ww9Var2.b0 == 4) {
                    ww9Var2.P = j2;
                    long min = Math.min(ww9Var2.r, j2);
                    ww9Var2.J = min;
                    ww9Var2.L = 0L;
                    ww9Var2.M = min;
                    ww9Var2.b.setSurfaceTextureListener(null);
                    ww9Var2.b.setTransform(ww9Var2.h);
                    n84 n84Var = new n84(ww9Var2.a);
                    int i = tnc.m0;
                    g5f.p(!n84Var.A);
                    n84Var.C = false;
                    a94 a = n84Var.a();
                    ww9Var2.X = a;
                    a.s1(ww9Var2.b);
                    a94 a94Var = ww9Var2.X;
                    Uri fromFile = Uri.fromFile(ww9Var2.W);
                    ay6 ay6Var = new ay6();
                    dy6 dy6Var = new dy6();
                    List list = Collections.EMPTY_LIST;
                    zt5 zt5Var = bu5.b;
                    dh9 dh9Var = dh9.e;
                    fy6 fy6Var2 = new fy6();
                    iy6 iy6Var = iy6.d;
                    g5f.p(dy6Var.b == null || dy6Var.a != null);
                    if (fromFile != null) {
                        c = 1;
                        fy6Var = fy6Var2;
                        hy6Var = new hy6(fromFile, null, dy6Var.a != null ? new ey6(dy6Var) : null, null, list, null, dh9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        fy6Var = fy6Var2;
                        hy6Var = null;
                    }
                    a94Var.q0(new my6("", new cy6(ay6Var), hy6Var, new gy6(fy6Var), uy6.M, iy6Var));
                    ww9Var2.X.n0(0);
                    ww9Var2.X.R(1.0f);
                    ww9Var2.X.y(ww9Var2.a0);
                    ww9Var2.X.a();
                    ww9Var2.X.k1(ww9Var2.L);
                    ww9Var2.m.b("preview player prepared: durationMs=" + ww9Var2.J + ", trim=" + ww9Var2.L + ".." + ww9Var2.M);
                    ww9Var2.x(5);
                    dd3 dd3Var = ww9Var2.d;
                    long j3 = ww9Var2.J;
                    long j4 = ww9Var2.L;
                    long j5 = ww9Var2.M;
                    ((r) dd3Var.b).x.setProgress(((float) j3) / 60000.0f);
                    r rVar = (r) dd3Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) dd3Var.b;
                    if (rVar2.W == null) {
                        ww9 ww9Var3 = rVar2.Q;
                        if (ww9Var3 == null) {
                            file = null;
                        } else {
                            ww9.v();
                            file = ww9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) dd3Var.b;
                            rVar3.V = rVar3.i(file, j3, null);
                            r rVar4 = (r) dd3Var.b;
                            wmc wmcVar = rVar4.V;
                            wmcVar.a = j4 > 0 ? j4 : -1L;
                            wmcVar.b = j5 < j3 ? j5 : -1L;
                            ru7 f = ru7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) dd3Var.b).n);
                            wmc wmcVar2 = ((r) dd3Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = wmcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(ru7.t2, objArr);
                            float max = Math.max(1L, j3);
                            float f2 = j4 / max;
                            float f3 = j5 / max;
                            mw5 mw5Var = ((r) dd3Var.b).b;
                            if (mw5Var != null && (ws1Var = ((pm1) mw5Var).b.a0) != null && (zocVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                zocVar.b = max2;
                                zocVar.c = Math.max(max2, Math.min(1.0f, f3));
                                zocVar.invalidate();
                            }
                        }
                    }
                    ww9Var2.r();
                    break;
                }
                break;
        }
    }
}
