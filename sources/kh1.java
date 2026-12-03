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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kh1 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new kh1());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        Object obj = becVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                lh1 lh1Var = (lh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = becVar.s;
                TLRPC.User X1 = yg7.s1(lh1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                oc0 oc0Var = new oc0((rtb) null);
                oc0Var.q(X1);
                lh1Var.c.g(X1, oc0Var);
                lh1Var.h.setText(lhc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    ei4 ei4Var = new ei4();
                    int i = wtb.lk;
                    ei4Var.f = wtb.v0(i, null);
                    ei4Var.r = i;
                    ei4Var.s = null;
                    ei4Var.n = true;
                    ei4Var.w = cc.J0(starrefprogram.commission_permille);
                    if (ei4Var.c != null) {
                        ei4Var.c = null;
                        ei4Var.a();
                    }
                    spannableStringBuilder.setSpan(ei4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) of6.M0(2131748729, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) of6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) of6.G(i2 / 12, "Years", new Object[0]));
                }
                lh1Var.n.setText(spannableStringBuilder);
                lh1Var.r.setVisibility(z2 ? 0 : 8);
                lh1Var.d.setVisibility(8);
                lh1Var.f.setVisibility(8);
                lh1Var.e.setVisibility(8);
                lh1Var.s = z;
                lh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        lh1 lh1Var2 = (lh1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = becVar.s;
        rtb rtbVar = lh1Var2.b;
        View view2 = lh1Var2.e;
        ImageView imageView = lh1Var2.f;
        TLRPC.User X12 = yg7.s1(lh1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        oc0 oc0Var2 = new oc0((rtb) null);
        oc0Var2.q(X12);
        lh1Var2.c.g(X12, oc0Var2);
        TextView textView = lh1Var2.h;
        textView.setText(sx3.m(lhc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            ei4 ei4Var2 = new ei4();
            int i3 = wtb.lk;
            ei4Var2.f = wtb.v0(i3, null);
            ei4Var2.r = i3;
            ei4Var2.s = null;
            ei4Var2.n = true;
            ei4Var2.w = cc.J0(connectedbotstarref.commission_permille);
            if (ei4Var2.c != null) {
                ei4Var2.c = null;
                ei4Var2.a();
            }
            spannableStringBuilder2.setSpan(ei4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) of6.M0(2131748729, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) of6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) of6.G(i4 / 12, "Years", new Object[0]));
        }
        lh1Var2.n.setText(spannableStringBuilder2);
        lh1Var2.r.setVisibility(z3 ? 0 : 8);
        lh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = wtb.K(ol.M(9.665f), wtb.v0(connectedbotstarref.revoked ? wtb.nk : wtb.lk, rtbVar));
        qub M = uub.M(connectedbotstarref.revoked ? wtb.nk : wtb.lk);
        view2.setBackground(K);
        uub.j(view2, K, M, null, rtbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        lh1Var2.s = z;
        lh1Var2.setWillNotDraw(!z);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new lh1(i, rtbVar, context);
    }
}
