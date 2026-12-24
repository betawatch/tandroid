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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class sh1 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new sh1());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        Object obj = ykcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                th1 th1Var = (th1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = ykcVar.s;
                TLRPC.User Z1 = pk7.u1(th1Var.a).Z1(Long.valueOf(starrefprogram.bot_id));
                ad0 ad0Var = new ad0((k0c) null);
                ad0Var.q(Z1);
                th1Var.c.g(Z1, ad0Var);
                th1Var.h.setText(moc.r(Z1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    ij4 ij4Var = new ij4();
                    int i = p0c.dk;
                    ij4Var.f = p0c.u0(i, null);
                    ij4Var.r = i;
                    ij4Var.s = null;
                    ij4Var.n = true;
                    ij4Var.w = fc.K0(starrefprogram.commission_permille);
                    if (ij4Var.c != null) {
                        ij4Var.c = null;
                        ij4Var.a();
                    }
                    spannableStringBuilder.setSpan(ij4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) wi6.M0(2131748655, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) wi6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) wi6.G(i2 / 12, "Years", new Object[0]));
                }
                th1Var.n.setText(spannableStringBuilder);
                th1Var.r.setVisibility(z2 ? 0 : 8);
                th1Var.d.setVisibility(8);
                th1Var.f.setVisibility(8);
                th1Var.e.setVisibility(8);
                th1Var.s = z;
                th1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        th1 th1Var2 = (th1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = ykcVar.s;
        k0c k0cVar = th1Var2.b;
        View view2 = th1Var2.e;
        ImageView imageView = th1Var2.f;
        TLRPC.User Z12 = pk7.u1(th1Var2.a).Z1(Long.valueOf(connectedbotstarref.bot_id));
        ad0 ad0Var2 = new ad0((k0c) null);
        ad0Var2.q(Z12);
        th1Var2.c.g(Z12, ad0Var2);
        TextView textView = th1Var2.h;
        textView.setText(sy3.m(moc.r(Z12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            ij4 ij4Var2 = new ij4();
            int i3 = p0c.dk;
            ij4Var2.f = p0c.u0(i3, null);
            ij4Var2.r = i3;
            ij4Var2.s = null;
            ij4Var2.n = true;
            ij4Var2.w = fc.K0(connectedbotstarref.commission_permille);
            if (ij4Var2.c != null) {
                ij4Var2.c = null;
                ij4Var2.a();
            }
            spannableStringBuilder2.setSpan(ij4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) wi6.M0(2131748655, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) wi6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) wi6.G(i4 / 12, "Years", new Object[0]));
        }
        th1Var2.n.setText(spannableStringBuilder2);
        th1Var2.r.setVisibility(z3 ? 0 : 8);
        th1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = p0c.I(bm.M(9.665f), p0c.u0(connectedbotstarref.revoked ? p0c.fk : p0c.dk, k0cVar));
        n1c M = r1c.M(connectedbotstarref.revoked ? p0c.fk : p0c.dk);
        view2.setBackground(I);
        r1c.j(view2, I, M, null, k0cVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        th1Var2.s = z;
        th1Var2.setWillNotDraw(!z);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new th1(i, k0cVar, context);
    }
}
