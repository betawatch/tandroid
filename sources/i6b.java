// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i6b extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new i6b());
    }

    @Override // zef
    public final void a(rb9 rb9Var, View view, aff affVar) {
        j6b j6bVar = (j6b) view;
        boolean z = false;
        j6bVar.b(affVar != null && affVar.e, true);
        if ((rb9Var instanceof pgf) && ((pgf) rb9Var).n3) {
            z = true;
        }
        j6bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // zef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        int i = kgfVar.f;
        j6b j6bVar = (j6b) view;
        dpd dpdVar = (dpd) affVar.H;
        boolean z2 = false;
        j6bVar.d(dpdVar, z, false);
        j6bVar.b(affVar.e, false);
        j6bVar.c(pgfVar.n3);
        j6bVar.setOnOptionsClick(affVar.E);
        j6bVar.H.setOnClickListener(affVar.F);
        j6bVar.I.setOnClickListener(affVar.F);
        j6bVar.J.setOnClickListener(affVar.F);
        rzc rzcVar = dpdVar.set;
        if (rzcVar == null || !rzcVar.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = cw6.e0(i).E0(dpdVar.set.id, true);
        boolean p = zhf.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < dpdVar.documents.size(); i3++) {
                if (z77.A3(dpdVar.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !dpdVar.set.official) {
                i2 = 2;
            }
            j6bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        j6bVar.e(i2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        j6b j6bVar = new j6b(context, 1);
        if (rb9Var instanceof pgf) {
            j6bVar.setOnReorderButtonTouchListener(new h8((pgf) rb9Var, j6bVar, (byte) 7));
        }
        return j6bVar;
    }
}
