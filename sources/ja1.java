// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ja1 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new ja1());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ka1 ka1Var = (ka1) view;
        iqb iqbVar = (iqb) affVar.H;
        View.OnClickListener onClickListener = affVar.E;
        ka1Var.c = iqbVar;
        w09 w09Var = ka1Var.b;
        w09Var.setTag(Long.valueOf(iqbVar.id));
        ka1Var.a.v(iqbVar, null, null, (!gd2.T(iqbVar) || iqbVar.megagroup) ? iqbVar.has_geo ? rf6.M0(2131748248, null) : !gd2.t0(iqbVar) ? rf6.M0(2131748247, null).toLowerCase() : rf6.M0(2131748244, null).toLowerCase() : !gd2.t0(iqbVar) ? rf6.M0(2131752258, null).toLowerCase() : rf6.M0(2131752247, null).toLowerCase(), false, false);
        w09Var.setOnClickListener(onClickListener);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ka1(context);
    }
}
