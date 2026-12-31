// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jp2 extends zef {
    static {
        zef.h(new jp2());
    }

    public static aff i(lf7 lf7Var, dh3 dh3Var) {
        s8d s8dVar = lf7Var.c;
        if (s8dVar != null) {
            aff M = aff.M(jp2.class);
            long j = s8dVar.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = s8dVar;
            M.I = dh3Var;
            return M;
        }
        iqb iqbVar = lf7Var.b;
        aff M2 = aff.M(jp2.class);
        long j2 = iqbVar != null ? -iqbVar.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = iqbVar;
        M2.I = dh3Var;
        return M2;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        hh3 hh3Var = (hh3) view;
        hh3Var.setDialogCellDelegate((dh3) affVar.I);
        Object obj = affVar.H;
        if (obj instanceof iqb) {
            iqb iqbVar = (iqb) obj;
            hh3Var.T0 = gd2.e0(zhf.w0, iqbVar);
            qub U0 = gg7.w1(zhf.w0).U0(-iqbVar.id);
            hh3Var.S0 = U0 == null;
            if (U0 != null) {
                hh3Var.setCustomMessageWithoutRebuild(null);
                hh3Var.c0(U0, 0, 0);
                return;
            } else {
                hh3Var.setCustomMessageWithoutRebuild(rf6.G(iqbVar.participants_count, "Members", new Object[0]));
                hh3Var.b0(-iqbVar.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof s8d) {
            s8d s8dVar = (s8d) obj;
            hh3Var.T0 = gd2.f0(zhf.w0, s8dVar);
            qub U02 = gg7.w1(zhf.w0).U0(s8dVar.id);
            hh3Var.S0 = U02 == null;
            if (U02 != null) {
                hh3Var.setCustomMessageWithoutRebuild(null);
                hh3Var.c0(U02, 0, 0);
            } else {
                hh3Var.setCustomMessageWithoutRebuild(rf6.M0(2131753111, null));
                hh3Var.b0(s8dVar.id, null, 0, false, false);
            }
        }
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        hh3 hh3Var = new hh3(null, context, false, i, wueVar);
        hh3Var.R0 = true;
        return hh3Var;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }
}
