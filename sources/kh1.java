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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kh1 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new kh1());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        Object obj = rfcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                lh1 lh1Var = (lh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = rfcVar.s;
                TLRPC.User X1 = kh7.s1(lh1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                pc0 pc0Var = new pc0((hvb) null);
                pc0Var.q(X1);
                lh1Var.c.g(X1, pc0Var);
                lh1Var.h.setText(bjc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    pi4 pi4Var = new pi4();
                    int i = lvb.lk;
                    pi4Var.f = lvb.v0(i, null);
                    pi4Var.r = i;
                    pi4Var.s = null;
                    pi4Var.n = true;
                    pi4Var.w = cc.J0(starrefprogram.commission_permille);
                    if (pi4Var.c != null) {
                        pi4Var.c = null;
                        pi4Var.a();
                    }
                    spannableStringBuilder.setSpan(pi4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) ag6.M0(2131748729, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) ag6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) ag6.G(i2 / 12, "Years", new Object[0]));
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
        boolean z3 = rfcVar.s;
        hvb hvbVar = lh1Var2.b;
        View view2 = lh1Var2.e;
        ImageView imageView = lh1Var2.f;
        TLRPC.User X12 = kh7.s1(lh1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        pc0 pc0Var2 = new pc0((hvb) null);
        pc0Var2.q(X12);
        lh1Var2.c.g(X12, pc0Var2);
        TextView textView = lh1Var2.h;
        textView.setText(ux3.m(bjc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            pi4 pi4Var2 = new pi4();
            int i3 = lvb.lk;
            pi4Var2.f = lvb.v0(i3, null);
            pi4Var2.r = i3;
            pi4Var2.s = null;
            pi4Var2.n = true;
            pi4Var2.w = cc.J0(connectedbotstarref.commission_permille);
            if (pi4Var2.c != null) {
                pi4Var2.c = null;
                pi4Var2.a();
            }
            spannableStringBuilder2.setSpan(pi4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) ag6.M0(2131748729, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) ag6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) ag6.G(i4 / 12, "Years", new Object[0]));
        }
        lh1Var2.n.setText(spannableStringBuilder2);
        lh1Var2.r.setVisibility(z3 ? 0 : 8);
        lh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = lvb.K(pl.M(9.665f), lvb.v0(connectedbotstarref.revoked ? lvb.nk : lvb.lk, hvbVar));
        fwb M = jwb.M(connectedbotstarref.revoked ? lvb.nk : lvb.lk);
        view2.setBackground(K);
        jwb.j(view2, K, M, null, hvbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        lh1Var2.s = z;
        lh1Var2.setWillNotDraw(!z);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new lh1(i, hvbVar, context);
    }
}
