// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class qn2 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new qn2());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        rn2 rn2Var = (rn2) view;
        pn2 pn2Var = (pn2) zefVar.H;
        w8d w8dVar = pn2Var.b;
        long j = pn2Var.a;
        ro2 ro2Var = (ro2) zefVar.I;
        boolean z2 = pn2Var.c;
        boolean z3 = !zefVar.j;
        int i = rn2.L;
        TextView textView = rn2Var.d;
        rn2Var.I = ro2Var;
        rn2Var.J = j;
        rn2Var.K = w8dVar.id;
        int i2 = rn2Var.b;
        jlb O0 = rd7.w1(i2).O0(Long.valueOf(-j));
        w8d b2 = rd7.w1(i2).b2(Long.valueOf(j));
        rn2Var.f.setText(pth.k(yhf.w0, j));
        rn2Var.h.setText(pm.R2(md6.a0(null, null, b2 != null ? 2131751821 : lc2.V(O0) ? 2131751820 : 2131751819, pth.t(w8dVar)), eve.Rl, null, new ud((byte) 10), false));
        if (b2 != null) {
            textView.setVisibility(8);
        } else if (O0 == null || O0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(rn2Var.s, 0, 1, 33);
            long j2 = O0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? md6.E(j2, ',') : pm.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = rn2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        rn2Var.y = z3;
        vf0 vf0Var = rn2Var.c;
        if (b2 != null) {
            vf0Var.h(b2, new md0(0, b2));
        } else {
            vf0Var.h(O0, new md0(O0));
        }
        rn2Var.e.h(w8dVar, new md0(0, w8dVar));
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        rn2 rn2Var = new rn2(i, aveVar, context);
        rn2Var.setLayoutParams(new l89(-1, -2));
        rn2Var.setClickable(false);
        return rn2Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        pn2 pn2Var = (pn2) zefVar.H;
        pn2 pn2Var2 = (pn2) zefVar2.H;
        return pn2Var.a == pn2Var2.a && pth.d(pn2Var.b) == pth.d(pn2Var2.b);
    }
}
