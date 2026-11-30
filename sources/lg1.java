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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lg1 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new lg1());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        Object obj = accVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                mg1 mg1Var = (mg1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = accVar.s;
                TLRPC.User X1 = ef7.s1(mg1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                rb0 rb0Var = new rb0((trb) null);
                rb0Var.q(X1);
                mg1Var.c.g(X1, rb0Var);
                mg1Var.h.setText(jfc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    og4 og4Var = new og4();
                    int i = xrb.lk;
                    og4Var.f = xrb.v0(i, null);
                    og4Var.r = i;
                    og4Var.s = null;
                    og4Var.n = true;
                    og4Var.w = cc.I0(starrefprogram.commission_permille);
                    if (og4Var.c != null) {
                        og4Var.c = null;
                        og4Var.a();
                    }
                    spannableStringBuilder.setSpan(og4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131748732, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) xd6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) xd6.G(i2 / 12, "Years", new Object[0]));
                }
                mg1Var.n.setText(spannableStringBuilder);
                mg1Var.r.setVisibility(z2 ? 0 : 8);
                mg1Var.d.setVisibility(8);
                mg1Var.f.setVisibility(8);
                mg1Var.e.setVisibility(8);
                mg1Var.s = z;
                mg1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        mg1 mg1Var2 = (mg1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = accVar.s;
        trb trbVar = mg1Var2.b;
        View view2 = mg1Var2.e;
        ImageView imageView = mg1Var2.f;
        TLRPC.User X12 = ef7.s1(mg1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        rb0 rb0Var2 = new rb0((trb) null);
        rb0Var2.q(X12);
        mg1Var2.c.g(X12, rb0Var2);
        TextView textView = mg1Var2.h;
        textView.setText(bw3.m(jfc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            og4 og4Var2 = new og4();
            int i3 = xrb.lk;
            og4Var2.f = xrb.v0(i3, null);
            og4Var2.r = i3;
            og4Var2.s = null;
            og4Var2.n = true;
            og4Var2.w = cc.I0(connectedbotstarref.commission_permille);
            if (og4Var2.c != null) {
                og4Var2.c = null;
                og4Var2.a();
            }
            spannableStringBuilder2.setSpan(og4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) xd6.M0(2131748732, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) xd6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) xd6.G(i4 / 12, "Years", new Object[0]));
        }
        mg1Var2.n.setText(spannableStringBuilder2);
        mg1Var2.r.setVisibility(z3 ? 0 : 8);
        mg1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = xrb.K(hl.M(9.665f), xrb.v0(connectedbotstarref.revoked ? xrb.nk : xrb.lk, trbVar));
        rsb M = vsb.M(connectedbotstarref.revoked ? xrb.nk : xrb.lk);
        view2.setBackground(K);
        vsb.j(view2, K, M, null, trbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        mg1Var2.s = z;
        mg1Var2.setWillNotDraw(!z);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new mg1(i, trbVar, context);
    }
}
