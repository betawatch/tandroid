// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hj1 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new hj1());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        Object obj = lceVar.H;
        if (!(obj instanceof j2c)) {
            if (obj instanceof TL_payments.starRefProgram) {
                ij1 ij1Var = (ij1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = lceVar.s;
                TLRPC.User b2 = kq7.w1(ij1Var.a).b2(Long.valueOf(starrefprogram.bot_id));
                je0 je0Var = new je0((krd) null);
                je0Var.q(b2);
                ij1Var.c.g(b2, je0Var);
                ij1Var.h.setText(zfe.r(b2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    xn4 xn4Var = new xn4();
                    int i = ord.dk;
                    xn4Var.f = ord.u0(i, null);
                    xn4Var.r = i;
                    xn4Var.s = null;
                    xn4Var.n = true;
                    xn4Var.w = fc.R0(starrefprogram.commission_permille);
                    if (xn4Var.c != null) {
                        xn4Var.c = null;
                        xn4Var.a();
                    }
                    spannableStringBuilder.setSpan(xn4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) qo6.M0(2131748625, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) qo6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) qo6.G(i2 / 12, "Years", new Object[0]));
                }
                ij1Var.n.setText(spannableStringBuilder);
                ij1Var.r.setVisibility(z2 ? 0 : 8);
                ij1Var.d.setVisibility(8);
                ij1Var.f.setVisibility(8);
                ij1Var.e.setVisibility(8);
                ij1Var.s = z;
                ij1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        ij1 ij1Var2 = (ij1) view;
        j2c j2cVar = (j2c) obj;
        boolean z3 = lceVar.s;
        krd krdVar = ij1Var2.b;
        View view2 = ij1Var2.e;
        ImageView imageView = ij1Var2.f;
        TLRPC.User b22 = kq7.w1(ij1Var2.a).b2(Long.valueOf(j2cVar.bot_id));
        je0 je0Var2 = new je0((krd) null);
        je0Var2.q(b22);
        ij1Var2.c.g(b22, je0Var2);
        TextView textView = ij1Var2.h;
        textView.setText(p24.m(zfe.r(b22), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (j2cVar.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            xn4 xn4Var2 = new xn4();
            int i3 = ord.dk;
            xn4Var2.f = ord.u0(i3, null);
            xn4Var2.r = i3;
            xn4Var2.s = null;
            xn4Var2.n = true;
            xn4Var2.w = fc.R0(j2cVar.commission_permille);
            if (xn4Var2.c != null) {
                xn4Var2.c = null;
                xn4Var2.a();
            }
            spannableStringBuilder2.setSpan(xn4Var2, 1, 2, 33);
        }
        int i4 = j2cVar.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) qo6.M0(2131748625, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) qo6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) qo6.G(i4 / 12, "Years", new Object[0]));
        }
        ij1Var2.n.setText(spannableStringBuilder2);
        ij1Var2.r.setVisibility(z3 ? 0 : 8);
        ij1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = ord.I(an.M(9.665f), ord.u0(j2cVar.revoked ? ord.fk : ord.dk, krdVar));
        msd M = qsd.M(j2cVar.revoked ? ord.fk : ord.dk);
        view2.setBackground(I);
        qsd.j(view2, I, M, null, krdVar);
        imageView.setImageResource(j2cVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(j2cVar.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(j2cVar.revoked ? 0.8f : 0.6f);
        ij1Var2.s = z;
        ij1Var2.setWillNotDraw(!z);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ij1(i, krdVar, context);
    }
}
