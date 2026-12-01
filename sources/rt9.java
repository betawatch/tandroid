// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class rt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ rt9(du9 du9Var, long j, byte b) {
        this.a = b;
        this.b = du9Var;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        bw6 bw6Var;
        ?? r3;
        char c;
        dw6 dw6Var;
        File file;
        as1 as1Var;
        ylc ylcVar;
        switch (this.a) {
            case 0:
                du9 du9Var = this.b;
                long j2 = this.c;
                if (du9Var.b0 == 6) {
                    du9Var.J = j2;
                    du9Var.P = 0L;
                    du9Var.L = 0L;
                    du9Var.M = j2;
                    du9Var.x(2);
                    du9Var.l.V(du9Var.V, du9Var.J * 1000, du9Var.s);
                    break;
                }
                break;
            default:
                du9 du9Var2 = this.b;
                long j3 = this.c;
                if (du9Var2.b0 == 4) {
                    du9Var2.P = j3;
                    long min = Math.min(du9Var2.r, j3);
                    du9Var2.J = min;
                    du9Var2.L = 0L;
                    du9Var2.M = min;
                    du9Var2.b.setSurfaceTextureListener(null);
                    du9Var2.b.setTransform(du9Var2.h);
                    y74 a = new l74(du9Var2.a).a();
                    du9Var2.X = a;
                    a.s1(du9Var2.b);
                    y74 y74Var = du9Var2.X;
                    Uri fromFile = Uri.fromFile(du9Var2.W);
                    wv6 wv6Var = new wv6();
                    zv6 zv6Var = new zv6();
                    List list = Collections.EMPTY_LIST;
                    mr5 mr5Var = or5.b;
                    de9 de9Var = de9.e;
                    bw6 bw6Var2 = new bw6();
                    ew6 ew6Var = ew6.d;
                    y1f.p(zv6Var.b == null || zv6Var.a != null);
                    if (fromFile != null) {
                        j = 0;
                        bw6Var = bw6Var2;
                        r3 = 0;
                        c = 2;
                        dw6Var = new dw6(fromFile, null, zv6Var.a != null ? new aw6(zv6Var) : null, null, list, null, de9Var, -9223372036854775807L);
                    } else {
                        j = 0;
                        bw6Var = bw6Var2;
                        r3 = 0;
                        c = 2;
                        dw6Var = null;
                    }
                    y74Var.q0(new iw6("", new yv6(wv6Var), dw6Var, new cw6(bw6Var), qw6.M, ew6Var));
                    du9Var2.X.n0(r3);
                    du9Var2.X.R(1.0f);
                    du9Var2.X.y(du9Var2.a0);
                    du9Var2.X.a();
                    du9Var2.X.k1(du9Var2.L);
                    du9Var2.m.b("preview player prepared: durationMs=" + du9Var2.J + ", trim=" + du9Var2.L + ".." + du9Var2.M);
                    du9Var2.x(5);
                    th4 th4Var = du9Var2.d;
                    long j4 = du9Var2.J;
                    long j5 = du9Var2.L;
                    long j6 = du9Var2.M;
                    ((r) th4Var.b).x.setProgress(((float) j4) / 60000.0f);
                    r rVar = (r) th4Var.b;
                    rVar.l0 = r3;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) th4Var.b;
                    if (rVar2.W == null) {
                        du9 du9Var3 = rVar2.Q;
                        if (du9Var3 == null) {
                            file = null;
                        } else {
                            du9.v();
                            file = du9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) th4Var.b;
                            rVar3.V = rVar3.i(file, j4, null);
                            r rVar4 = (r) th4Var.b;
                            vjc vjcVar = rVar4.V;
                            char c2 = r3;
                            File file2 = file;
                            vjcVar.a = j5 > j ? j5 : -1L;
                            vjcVar.b = j6 < j4 ? j6 : -1L;
                            or7 f = or7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) th4Var.b).n);
                            vjc vjcVar2 = ((r) th4Var.b).V;
                            String absolutePath = file2.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[c2] = valueOf;
                            objArr[1] = vjcVar2;
                            objArr[c] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(or7.r2, objArr);
                            float max = Math.max(1L, j4);
                            float f2 = j5 / max;
                            float f3 = j6 / max;
                            bu5 bu5Var = ((r) th4Var.b).b;
                            if (bu5Var != null && (as1Var = ((sl1) bu5Var).b.a0) != null && (ylcVar = as1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                ylcVar.b = max2;
                                ylcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                ylcVar.invalidate();
                            }
                        }
                    }
                    du9Var2.r();
                    break;
                }
                break;
        }
    }
}
