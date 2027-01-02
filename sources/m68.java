// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m68 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new m68());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        n68 n68Var = (n68) view;
        btc btcVar = (btc) zefVar.H;
        c05 c05Var = n68Var.h;
        yz4 yz4Var = n68Var.e;
        n68Var.a = btcVar.gift.id;
        n68Var.setPadding(0, 0, 0, 0);
        n68Var.c(vci.b(btcVar.gift), btcVar.gift);
        n68Var.b = (qwc) nva.i(btcVar.gift.attributes, qwc.class);
        n68Var.c = (wwc) nva.i(btcVar.gift.attributes, wwc.class);
        yz4Var.d(n68Var.b);
        yz4Var.e(n68Var.c);
        if (c05Var != null) {
            c05Var.setBackdrop(n68Var.b);
            String concat = "#".concat(md6.E(btcVar.gift.num, ','));
            c05Var.b = concat;
            c05Var.a.h(9, concat, false);
        }
        n68Var.b(zefVar.e, false);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new n68(aveVar, context, true);
    }
}
