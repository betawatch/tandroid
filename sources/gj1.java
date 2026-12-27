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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gj1 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new gj1());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        Object obj = zaeVar.H;
        if (!(obj instanceof c1c)) {
            if (obj instanceof TL_payments.starRefProgram) {
                hj1 hj1Var = (hj1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = zaeVar.s;
                TLRPC.User b2 = wp7.w1(hj1Var.a).b2(Long.valueOf(starrefprogram.bot_id));
                je0 je0Var = new je0((bqd) null);
                je0Var.q(b2);
                hj1Var.c.g(b2, je0Var);
                hj1Var.h.setText(nee.r(b2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    wn4 wn4Var = new wn4();
                    int i = fqd.dk;
                    wn4Var.f = fqd.u0(i, null);
                    wn4Var.r = i;
                    wn4Var.s = null;
                    wn4Var.n = true;
                    wn4Var.w = fc.R0(starrefprogram.commission_permille);
                    if (wn4Var.c != null) {
                        wn4Var.c = null;
                        wn4Var.a();
                    }
                    spannableStringBuilder.setSpan(wn4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) oo6.M0(2131748625, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) oo6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) oo6.G(i2 / 12, "Years", new Object[0]));
                }
                hj1Var.n.setText(spannableStringBuilder);
                hj1Var.r.setVisibility(z2 ? 0 : 8);
                hj1Var.d.setVisibility(8);
                hj1Var.f.setVisibility(8);
                hj1Var.e.setVisibility(8);
                hj1Var.s = z;
                hj1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        hj1 hj1Var2 = (hj1) view;
        c1c c1cVar = (c1c) obj;
        boolean z3 = zaeVar.s;
        bqd bqdVar = hj1Var2.b;
        View view2 = hj1Var2.e;
        ImageView imageView = hj1Var2.f;
        TLRPC.User b22 = wp7.w1(hj1Var2.a).b2(Long.valueOf(c1cVar.bot_id));
        je0 je0Var2 = new je0((bqd) null);
        je0Var2.q(b22);
        hj1Var2.c.g(b22, je0Var2);
        TextView textView = hj1Var2.h;
        textView.setText(o24.m(nee.r(b22), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (c1cVar.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            wn4 wn4Var2 = new wn4();
            int i3 = fqd.dk;
            wn4Var2.f = fqd.u0(i3, null);
            wn4Var2.r = i3;
            wn4Var2.s = null;
            wn4Var2.n = true;
            wn4Var2.w = fc.R0(c1cVar.commission_permille);
            if (wn4Var2.c != null) {
                wn4Var2.c = null;
                wn4Var2.a();
            }
            spannableStringBuilder2.setSpan(wn4Var2, 1, 2, 33);
        }
        int i4 = c1cVar.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) oo6.M0(2131748625, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) oo6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) oo6.G(i4 / 12, "Years", new Object[0]));
        }
        hj1Var2.n.setText(spannableStringBuilder2);
        hj1Var2.r.setVisibility(z3 ? 0 : 8);
        hj1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = fqd.I(an.M(9.665f), fqd.u0(c1cVar.revoked ? fqd.fk : fqd.dk, bqdVar));
        drd M = hrd.M(c1cVar.revoked ? fqd.fk : fqd.dk);
        view2.setBackground(I);
        hrd.j(view2, I, M, null, bqdVar);
        imageView.setImageResource(c1cVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(c1cVar.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(c1cVar.revoked ? 0.8f : 0.6f);
        hj1Var2.s = z;
        hj1Var2.setWillNotDraw(!z);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new hj1(i, bqdVar, context);
    }
}
