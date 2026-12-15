// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ux9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ux9(gy9 gy9Var, long j, byte b) {
        this.a = b;
        this.b = gy9Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        ez6 ez6Var;
        gz6 gz6Var;
        File file;
        ws1 ws1Var;
        crc crcVar;
        switch (this.a) {
            case 0:
                gy9 gy9Var = this.b;
                long j = this.c;
                if (gy9Var.b0 == 6) {
                    gy9Var.J = j;
                    gy9Var.P = 0L;
                    gy9Var.L = 0L;
                    gy9Var.M = j;
                    gy9Var.x(2);
                    gy9Var.l.X(gy9Var.V, gy9Var.J * 1000, gy9Var.s);
                    break;
                }
                break;
            default:
                gy9 gy9Var2 = this.b;
                long j2 = this.c;
                if (gy9Var2.b0 == 4) {
                    gy9Var2.P = j2;
                    long min = Math.min(gy9Var2.r, j2);
                    gy9Var2.J = min;
                    gy9Var2.L = 0L;
                    gy9Var2.M = min;
                    gy9Var2.b.setSurfaceTextureListener(null);
                    gy9Var2.b.setTransform(gy9Var2.h);
                    e94 e94Var = new e94(gy9Var2.a);
                    int i = vpc.m0;
                    m7f.p(!e94Var.A);
                    e94Var.C = false;
                    r94 a = e94Var.a();
                    gy9Var2.X = a;
                    a.s1(gy9Var2.b);
                    r94 r94Var = gy9Var2.X;
                    Uri fromFile = Uri.fromFile(gy9Var2.W);
                    zy6 zy6Var = new zy6();
                    cz6 cz6Var = new cz6();
                    List list = Collections.EMPTY_LIST;
                    xu5 xu5Var = zu5.b;
                    ji9 ji9Var = ji9.e;
                    ez6 ez6Var2 = new ez6();
                    hz6 hz6Var = hz6.d;
                    m7f.p(cz6Var.b == null || cz6Var.a != null);
                    if (fromFile != null) {
                        c = 1;
                        ez6Var = ez6Var2;
                        gz6Var = new gz6(fromFile, null, cz6Var.a != null ? new dz6(cz6Var) : null, null, list, null, ji9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        ez6Var = ez6Var2;
                        gz6Var = null;
                    }
                    r94Var.q0(new lz6("", new bz6(zy6Var), gz6Var, new fz6(ez6Var), tz6.M, hz6Var));
                    gy9Var2.X.n0(0);
                    gy9Var2.X.R(1.0f);
                    gy9Var2.X.y(gy9Var2.a0);
                    gy9Var2.X.a();
                    gy9Var2.X.k1(gy9Var2.L);
                    gy9Var2.m.b("preview player prepared: durationMs=" + gy9Var2.J + ", trim=" + gy9Var2.L + ".." + gy9Var2.M);
                    gy9Var2.x(5);
                    xl4 xl4Var = gy9Var2.d;
                    long j3 = gy9Var2.J;
                    long j4 = gy9Var2.L;
                    long j5 = gy9Var2.M;
                    ((r) xl4Var.b).x.setProgress(((float) j3) / 60000.0f);
                    r rVar = (r) xl4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) xl4Var.b;
                    if (rVar2.W == null) {
                        gy9 gy9Var3 = rVar2.Q;
                        if (gy9Var3 == null) {
                            file = null;
                        } else {
                            gy9.v();
                            file = gy9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) xl4Var.b;
                            rVar3.V = rVar3.i(file, j3, null);
                            r rVar4 = (r) xl4Var.b;
                            zoc zocVar = rVar4.V;
                            zocVar.a = j4 > 0 ? j4 : -1L;
                            zocVar.b = j5 < j3 ? j5 : -1L;
                            sv7 f = sv7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) xl4Var.b).n);
                            zoc zocVar2 = ((r) xl4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = zocVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(sv7.t2, objArr);
                            float max = Math.max(1L, j3);
                            float f2 = j4 / max;
                            float f3 = j5 / max;
                            lx5 lx5Var = ((r) xl4Var.b).b;
                            if (lx5Var != null && (ws1Var = ((om1) lx5Var).b.a0) != null && (crcVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                crcVar.b = max2;
                                crcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                crcVar.invalidate();
                            }
                        }
                    }
                    gy9Var2.r();
                    break;
                }
                break;
        }
    }
}
