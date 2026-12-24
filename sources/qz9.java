// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0a b;
    public final /* synthetic */ long c;

    public /* synthetic */ qz9(c0a c0aVar, long j, byte b) {
        this.a = b;
        this.b = c0aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        i07 i07Var;
        k07 k07Var;
        File file;
        ps1 ps1Var;
        luc lucVar;
        switch (this.a) {
            case 0:
                c0a c0aVar = this.b;
                long j = this.c;
                if (c0aVar.b0 == 6) {
                    c0aVar.J = j;
                    c0aVar.P = 0L;
                    c0aVar.L = 0L;
                    c0aVar.M = j;
                    c0aVar.x(2);
                    c0aVar.l.X(c0aVar.V, c0aVar.J * 1000, c0aVar.s);
                    break;
                }
                break;
            default:
                c0a c0aVar2 = this.b;
                long j2 = this.c;
                if (c0aVar2.b0 == 4) {
                    c0aVar2.P = j2;
                    long min = Math.min(c0aVar2.r, j2);
                    c0aVar2.J = min;
                    c0aVar2.L = 0L;
                    c0aVar2.M = min;
                    c0aVar2.b.setSurfaceTextureListener(null);
                    c0aVar2.b.setTransform(c0aVar2.h);
                    b94 b94Var = new b94(c0aVar2.a);
                    int i = ctc.n0;
                    vaf.p(!b94Var.A);
                    b94Var.C = false;
                    o94 a = b94Var.a();
                    c0aVar2.X = a;
                    a.s1(c0aVar2.b);
                    o94 o94Var = c0aVar2.X;
                    Uri fromFile = Uri.fromFile(c0aVar2.W);
                    d07 d07Var = new d07();
                    g07 g07Var = new g07();
                    List list = Collections.EMPTY_LIST;
                    jv5 jv5Var = lv5.b;
                    gk9 gk9Var = gk9.e;
                    i07 i07Var2 = new i07();
                    l07 l07Var = l07.d;
                    vaf.p(g07Var.b == null || g07Var.a != null);
                    if (fromFile != null) {
                        c = 1;
                        i07Var = i07Var2;
                        k07Var = new k07(fromFile, null, g07Var.a != null ? new h07(g07Var) : null, null, list, null, gk9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        i07Var = i07Var2;
                        k07Var = null;
                    }
                    o94Var.q0(new p07("", new f07(d07Var), k07Var, new j07(i07Var), x07.M, l07Var));
                    c0aVar2.X.n0(0);
                    c0aVar2.X.R(1.0f);
                    c0aVar2.X.y(c0aVar2.a0);
                    c0aVar2.X.a();
                    c0aVar2.X.k1(c0aVar2.L);
                    c0aVar2.m.b("preview player prepared: durationMs=" + c0aVar2.J + ", trim=" + c0aVar2.L + ".." + c0aVar2.M);
                    c0aVar2.x(5);
                    pr4 pr4Var = c0aVar2.d;
                    long j3 = c0aVar2.J;
                    long j4 = c0aVar2.L;
                    long j5 = c0aVar2.M;
                    ((r) pr4Var.b).x.setProgress(((float) j3) / 60000.0f);
                    r rVar = (r) pr4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) pr4Var.b;
                    if (rVar2.W == null) {
                        c0a c0aVar3 = rVar2.Q;
                        if (c0aVar3 == null) {
                            file = null;
                        } else {
                            c0a.v();
                            file = c0aVar3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) pr4Var.b;
                            rVar3.V = rVar3.i(file, j3, null);
                            r rVar4 = (r) pr4Var.b;
                            fsc fscVar = rVar4.V;
                            fscVar.a = j4 > 0 ? j4 : -1L;
                            fscVar.b = j5 < j3 ? j5 : -1L;
                            xw7 f = xw7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) pr4Var.b).n);
                            fsc fscVar2 = ((r) pr4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = fscVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(xw7.t2, objArr);
                            float max = Math.max(1L, j3);
                            float f2 = j4 / max;
                            float f3 = j5 / max;
                            yx5 yx5Var = ((r) pr4Var.b).b;
                            if (yx5Var != null && (ps1Var = ((km1) yx5Var).b.b0) != null && (lucVar = ps1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                lucVar.b = max2;
                                lucVar.c = Math.max(max2, Math.min(1.0f, f3));
                                lucVar.invalidate();
                            }
                        }
                    }
                    c0aVar2.r();
                    break;
                }
                break;
        }
    }
}
