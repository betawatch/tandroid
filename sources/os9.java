// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class os9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ os9(at9 at9Var, long j, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        ev6 ev6Var;
        ?? r3;
        char c;
        gv6 gv6Var;
        File file;
        pr1 pr1Var;
        pkc pkcVar;
        switch (this.a) {
            case 0:
                at9 at9Var = this.b;
                long j2 = this.c;
                if (at9Var.b0 == 6) {
                    at9Var.J = j2;
                    at9Var.P = 0L;
                    at9Var.L = 0L;
                    at9Var.M = j2;
                    at9Var.x(2);
                    at9Var.l.V(at9Var.V, at9Var.J * 1000, at9Var.s);
                    break;
                }
                break;
            default:
                at9 at9Var2 = this.b;
                long j3 = this.c;
                if (at9Var2.b0 == 4) {
                    at9Var2.P = j3;
                    long min = Math.min(at9Var2.r, j3);
                    at9Var2.J = min;
                    at9Var2.L = 0L;
                    at9Var2.M = min;
                    at9Var2.b.setSurfaceTextureListener(null);
                    at9Var2.b.setTransform(at9Var2.h);
                    d74 a = new q64(at9Var2.a).a();
                    at9Var2.X = a;
                    a.s1(at9Var2.b);
                    d74 d74Var = at9Var2.X;
                    Uri fromFile = Uri.fromFile(at9Var2.W);
                    zu6 zu6Var = new zu6();
                    cv6 cv6Var = new cv6();
                    List list = Collections.EMPTY_LIST;
                    qq5 qq5Var = sq5.b;
                    yc9 yc9Var = yc9.e;
                    ev6 ev6Var2 = new ev6();
                    hv6 hv6Var = hv6.d;
                    u0f.p(cv6Var.b == null || cv6Var.a != null);
                    if (fromFile != null) {
                        j = 0;
                        ev6Var = ev6Var2;
                        r3 = 0;
                        c = 2;
                        gv6Var = new gv6(fromFile, null, cv6Var.a != null ? new dv6(cv6Var) : null, null, list, null, yc9Var, -9223372036854775807L);
                    } else {
                        j = 0;
                        ev6Var = ev6Var2;
                        r3 = 0;
                        c = 2;
                        gv6Var = null;
                    }
                    d74Var.q0(new lv6("", new bv6(zu6Var), gv6Var, new fv6(ev6Var), tv6.M, hv6Var));
                    at9Var2.X.n0(r3);
                    at9Var2.X.R(1.0f);
                    at9Var2.X.y(at9Var2.a0);
                    at9Var2.X.a();
                    at9Var2.X.k1(at9Var2.L);
                    at9Var2.m.b("preview player prepared: durationMs=" + at9Var2.J + ", trim=" + at9Var2.L + ".." + at9Var2.M);
                    at9Var2.x(5);
                    bj4 bj4Var = at9Var2.d;
                    long j4 = at9Var2.J;
                    long j5 = at9Var2.L;
                    long j6 = at9Var2.M;
                    ((r) bj4Var.b).x.setProgress(((float) j4) / 60000.0f);
                    r rVar = (r) bj4Var.b;
                    rVar.l0 = r3;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) bj4Var.b;
                    if (rVar2.W == null) {
                        at9 at9Var3 = rVar2.Q;
                        if (at9Var3 == null) {
                            file = null;
                        } else {
                            at9.v();
                            file = at9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) bj4Var.b;
                            rVar3.V = rVar3.i(file, j4, null);
                            r rVar4 = (r) bj4Var.b;
                            nic nicVar = rVar4.V;
                            char c2 = r3;
                            File file2 = file;
                            nicVar.a = j5 > j ? j5 : -1L;
                            nicVar.b = j6 < j4 ? j6 : -1L;
                            lq7 f = lq7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) bj4Var.b).n);
                            nic nicVar2 = ((r) bj4Var.b).V;
                            String absolutePath = file2.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[c2] = valueOf;
                            objArr[1] = nicVar2;
                            objArr[c] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(lq7.r2, objArr);
                            float max = Math.max(1L, j4);
                            float f2 = j5 / max;
                            float f3 = j6 / max;
                            et5 et5Var = ((r) bj4Var.b).b;
                            if (et5Var != null && (pr1Var = ((gl1) et5Var).b.a0) != null && (pkcVar = pr1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                pkcVar.b = max2;
                                pkcVar.c = Math.max(max2, Math.min(1.0f, f3));
                                pkcVar.invalidate();
                            }
                        }
                    }
                    at9Var2.r();
                    break;
                }
                break;
        }
    }
}
