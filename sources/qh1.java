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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qh1 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new qh1());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        Object obj = yfcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                rh1 rh1Var = (rh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = yfcVar.s;
                TLRPC.User X1 = qh7.s1(rh1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                uc0 uc0Var = new uc0((nvb) null);
                uc0Var.q(X1);
                rh1Var.c.g(X1, uc0Var);
                rh1Var.h.setText(ijc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    ti4 ti4Var = new ti4();
                    int i = svb.jk;
                    ti4Var.f = svb.w0(i, null);
                    ti4Var.r = i;
                    ti4Var.s = null;
                    ti4Var.n = true;
                    ti4Var.w = ec.J0(starrefprogram.commission_permille);
                    if (ti4Var.c != null) {
                        ti4Var.c = null;
                        ti4Var.a();
                    }
                    spannableStringBuilder.setSpan(ti4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) fg6.M0(2131748730, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) fg6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) fg6.G(i2 / 12, "Years", new Object[0]));
                }
                rh1Var.n.setText(spannableStringBuilder);
                rh1Var.r.setVisibility(z2 ? 0 : 8);
                rh1Var.d.setVisibility(8);
                rh1Var.f.setVisibility(8);
                rh1Var.e.setVisibility(8);
                rh1Var.s = z;
                rh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        rh1 rh1Var2 = (rh1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = yfcVar.s;
        nvb nvbVar = rh1Var2.b;
        View view2 = rh1Var2.e;
        ImageView imageView = rh1Var2.f;
        TLRPC.User X12 = qh7.s1(rh1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        uc0 uc0Var2 = new uc0((nvb) null);
        uc0Var2.q(X12);
        rh1Var2.c.g(X12, uc0Var2);
        TextView textView = rh1Var2.h;
        textView.setText(yx3.m(ijc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            ti4 ti4Var2 = new ti4();
            int i3 = svb.jk;
            ti4Var2.f = svb.w0(i3, null);
            ti4Var2.r = i3;
            ti4Var2.s = null;
            ti4Var2.n = true;
            ti4Var2.w = ec.J0(connectedbotstarref.commission_permille);
            if (ti4Var2.c != null) {
                ti4Var2.c = null;
                ti4Var2.a();
            }
            spannableStringBuilder2.setSpan(ti4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) fg6.M0(2131748730, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) fg6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) fg6.G(i4 / 12, "Years", new Object[0]));
        }
        rh1Var2.n.setText(spannableStringBuilder2);
        rh1Var2.r.setVisibility(z3 ? 0 : 8);
        rh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = svb.K(ul.M(9.665f), svb.w0(connectedbotstarref.revoked ? svb.lk : svb.jk, nvbVar));
        mwb M = qwb.M(connectedbotstarref.revoked ? svb.lk : svb.jk);
        view2.setBackground(K);
        qwb.j(view2, K, M, null, nvbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        rh1Var2.s = z;
        rh1Var2.setWillNotDraw(!z);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new rh1(i, nvbVar, context);
    }
}
