// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ll9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new ll9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        nl9 nl9Var = (nl9) view;
        em0 em0Var = (em0) zefVar.H;
        yh9 yh9Var = (yh9) zefVar.I;
        pl9 pl9Var = nl9Var.w;
        boolean z2 = true;
        boolean z3 = nl9Var.a != em0Var;
        nl9Var.a = em0Var;
        nl9Var.I = yh9Var;
        nl9Var.H = md6.a0;
        nl9Var.c(em0Var);
        oic oicVar = em0Var.b;
        if (oicVar instanceof kkc) {
            lqe lqeVar = new lqe((kkc) oicVar);
            nl9Var.J = lqeVar;
            pl9Var.setModel(lqeVar);
            LinkedHashSet linkedHashSet = nl9Var.L;
            Objects.requireNonNull(linkedHashSet);
            pl9Var.setSelectionProvider(new jx8((Object) linkedHashSet, (byte) 19));
            nl9Var.A();
            kg9 kg9Var = nl9Var.r;
            em0 em0Var2 = nl9Var.a;
            if (em0Var2 != null) {
                oic oicVar2 = em0Var2.b;
                if (oicVar2 instanceof kkc) {
                    kkc kkcVar = (kkc) oicVar2;
                    qrc qrcVar = kkcVar.title;
                    if (qrcVar == null) {
                        qrcVar = new fsc();
                        kkcVar.title = qrcVar;
                    }
                    String l = gqg.l(qrcVar);
                    SpannableStringBuilder r = gqg.r(kkcVar.title, null, true);
                    em0 em0Var3 = nl9Var.a;
                    if (!em0Var3.s) {
                        em0Var3.s = true;
                        if (r.length() != 0 && (gqg.q(0, r.length(), r) & 1) == 0) {
                            z2 = false;
                        }
                        em0Var3.r = z2;
                    }
                    kg9Var.setAutoBold(nl9Var.a.r);
                    if (z3 || !String.valueOf(kg9Var.getText()).equals(l)) {
                        kg9Var.setTextSilently(lw3.m(r, kg9Var.getPaint().getFontMetricsInt(), false, null, 0));
                        kg9Var.f();
                    }
                }
            }
            nl9Var.updateColors();
            nl9Var.x.requestLayout();
        }
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        nl9 nl9Var = new nl9(context, aveVar);
        nl9Var.setBackground(new zg9(eve.u0(eve.X5, aveVar)));
        return nl9Var;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
