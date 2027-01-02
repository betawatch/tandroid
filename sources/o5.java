// default package

import android.text.SpannableStringBuilder;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o5 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new o5());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        p5 p5Var = (p5) view;
        tw4 tw4Var = (tw4) zefVar.I;
        ywc ywcVar = (ywc) zefVar.H;
        View.OnClickListener onClickListener = zefVar.E;
        int i = p5.c;
        p5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new pn(tw4Var.c, eve.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) md6.a0(null, null, 2131750189, tw4Var.d.title, Integer.valueOf(ywcVar.gift_num), Integer.valueOf(ywcVar.round)));
        spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) oxa.j1(false, "⭐️".concat(md6.E(ywcVar.bid_amount, ',')), 0.75f, null));
        String a0 = md6.a0(null, null, 2131750188, Integer.valueOf(ywcVar.pos));
        rqe rqeVar = new rqe(p5Var.getContext(), p5Var.a);
        rqeVar.b(spannableStringBuilder).setFilled(true);
        rqeVar.o(md6.M0(2131750191, null), p5Var.b, pth.n(ywcVar.peer), new he2(p5Var, onClickListener, (byte) 17));
        rqeVar.h(ywcVar.date, md6.M0(2131750195, null));
        rqeVar.f(md6.M0(2131750196, null), spannableStringBuilder2, a0, null, null);
        p5Var.addView(rqeVar, f2i.c(-2.0f, -1));
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
