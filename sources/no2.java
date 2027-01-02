// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class no2 extends yef {
    static {
        yef.h(new no2());
    }

    public static zef i(wc7 wc7Var, bg3 bg3Var) {
        w8d w8dVar = wc7Var.c;
        if (w8dVar != null) {
            zef M = zef.M(no2.class);
            long j = w8dVar.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = w8dVar;
            M.I = bg3Var;
            return M;
        }
        jlb jlbVar = wc7Var.b;
        zef M2 = zef.M(no2.class);
        long j2 = jlbVar != null ? -jlbVar.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = jlbVar;
        M2.I = bg3Var;
        return M2;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        fg3 fg3Var = (fg3) view;
        fg3Var.setDialogCellDelegate((bg3) zefVar.I);
        Object obj = zefVar.H;
        if (obj instanceof jlb) {
            jlb jlbVar = (jlb) obj;
            fg3Var.T0 = lc2.e0(yhf.w0, jlbVar);
            krb U0 = rd7.w1(yhf.w0).U0(-jlbVar.id);
            fg3Var.S0 = U0 == null;
            if (U0 != null) {
                fg3Var.setCustomMessageWithoutRebuild(null);
                fg3Var.a0(U0, 0, 0);
                return;
            } else {
                fg3Var.setCustomMessageWithoutRebuild(md6.G(jlbVar.participants_count, "Members", new Object[0]));
                fg3Var.Z(-jlbVar.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof w8d) {
            w8d w8dVar = (w8d) obj;
            fg3Var.T0 = lc2.f0(yhf.w0, w8dVar);
            krb U02 = rd7.w1(yhf.w0).U0(w8dVar.id);
            fg3Var.S0 = U02 == null;
            if (U02 != null) {
                fg3Var.setCustomMessageWithoutRebuild(null);
                fg3Var.a0(U02, 0, 0);
            } else {
                fg3Var.setCustomMessageWithoutRebuild(md6.M0(2131753111, null));
                fg3Var.Z(w8dVar.id, null, 0, false, false);
            }
        }
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        fg3 fg3Var = new fg3(null, context, false, i, aveVar);
        fg3Var.R0 = true;
        return fg3Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }
}
