// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class da1 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new da1());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ea1 ea1Var = (ea1) view;
        jlb jlbVar = (jlb) zefVar.H;
        View.OnClickListener onClickListener = zefVar.E;
        ea1Var.c = jlbVar;
        nx8 nx8Var = ea1Var.b;
        nx8Var.setTag(Long.valueOf(jlbVar.id));
        ea1Var.a.v(jlbVar, null, null, (!lc2.T(jlbVar) || jlbVar.megagroup) ? jlbVar.has_geo ? md6.M0(2131748248, null) : !lc2.t0(jlbVar) ? md6.M0(2131748247, null).toLowerCase() : md6.M0(2131748244, null).toLowerCase() : !lc2.t0(jlbVar) ? md6.M0(2131752258, null).toLowerCase() : md6.M0(2131752247, null).toLowerCase(), false, false);
        nx8Var.setOnClickListener(onClickListener);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new ea1(context);
    }
}
