// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class aq2 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new aq2());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        bq2 bq2Var = (bq2) view;
        zp2 zp2Var = (zp2) d3fVar.H;
        qzc qzcVar = zp2Var.b;
        long j = zp2Var.a;
        yp2 yp2Var = (yp2) d3fVar.I;
        boolean z2 = zp2Var.c;
        boolean z3 = !d3fVar.j;
        int i = bq2.L;
        TextView textView = bq2Var.d;
        bq2Var.I = yp2Var;
        bq2Var.J = j;
        bq2Var.K = qzcVar.id;
        int i2 = bq2Var.b;
        tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
        qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
        bq2Var.f.setText(fj3.k(b6f.w0, j));
        bq2Var.h.setText(nm.R2(ki6.a0(null, null, b2 != null ? 2131751821 : pe2.V(O0) ? 2131751820 : 2131751819, fj3.t(qzcVar)), aje.Rl, null, new sd((byte) 10), false));
        if (b2 != null) {
            textView.setVisibility(8);
        } else if (O0 == null || O0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(bq2Var.s, 0, 1, 33);
            long j2 = O0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? ki6.E(j2, ',') : nm.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = bq2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        bq2Var.y = z3;
        cg0 cg0Var = bq2Var.c;
        if (b2 != null) {
            cg0Var.g(b2, new sd0(0, b2));
        } else {
            cg0Var.g(O0, new sd0(O0));
        }
        bq2Var.e.g(qzcVar, new sd0(0, qzcVar));
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        bq2 bq2Var = new bq2(i, wieVar, context);
        bq2Var.setLayoutParams(new wf9(-1, -2));
        bq2Var.setClickable(false);
        return bq2Var;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        zp2 zp2Var = (zp2) d3fVar.H;
        zp2 zp2Var2 = (zp2) d3fVar2.H;
        return zp2Var.a == zp2Var2.a && fj3.d(zp2Var.b) == fj3.d(zp2Var2.b);
    }
}
