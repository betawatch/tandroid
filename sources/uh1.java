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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uh1 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new uh1());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        Object obj = sgcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                vh1 vh1Var = (vh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = sgcVar.s;
                TLRPC.User X1 = xi7.s1(vh1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                zc0 zc0Var = new zc0((iwb) null);
                zc0Var.q(X1);
                vh1Var.c.g(X1, zc0Var);
                vh1Var.h.setText(bkc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    xi4 xi4Var = new xi4();
                    int i = nwb.jk;
                    xi4Var.f = nwb.w0(i, null);
                    xi4Var.r = i;
                    xi4Var.s = null;
                    xi4Var.n = true;
                    xi4Var.w = fc.J0(starrefprogram.commission_permille);
                    if (xi4Var.c != null) {
                        xi4Var.c = null;
                        xi4Var.a();
                    }
                    spannableStringBuilder.setSpan(xi4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) kh6.M0(2131748721, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) kh6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) kh6.G(i2 / 12, "Years", new Object[0]));
                }
                vh1Var.n.setText(spannableStringBuilder);
                vh1Var.r.setVisibility(z2 ? 0 : 8);
                vh1Var.d.setVisibility(8);
                vh1Var.f.setVisibility(8);
                vh1Var.e.setVisibility(8);
                vh1Var.s = z;
                vh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        vh1 vh1Var2 = (vh1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = sgcVar.s;
        iwb iwbVar = vh1Var2.b;
        View view2 = vh1Var2.e;
        ImageView imageView = vh1Var2.f;
        TLRPC.User X12 = xi7.s1(vh1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        zc0 zc0Var2 = new zc0((iwb) null);
        zc0Var2.q(X12);
        vh1Var2.c.g(X12, zc0Var2);
        TextView textView = vh1Var2.h;
        textView.setText(dy3.m(bkc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            xi4 xi4Var2 = new xi4();
            int i3 = nwb.jk;
            xi4Var2.f = nwb.w0(i3, null);
            xi4Var2.r = i3;
            xi4Var2.s = null;
            xi4Var2.n = true;
            xi4Var2.w = fc.J0(connectedbotstarref.commission_permille);
            if (xi4Var2.c != null) {
                xi4Var2.c = null;
                xi4Var2.a();
            }
            spannableStringBuilder2.setSpan(xi4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) kh6.M0(2131748721, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) kh6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) kh6.G(i4 / 12, "Years", new Object[0]));
        }
        vh1Var2.n.setText(spannableStringBuilder2);
        vh1Var2.r.setVisibility(z3 ? 0 : 8);
        vh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = nwb.K(bm.M(9.665f), nwb.w0(connectedbotstarref.revoked ? nwb.lk : nwb.jk, iwbVar));
        hxb M = lxb.M(connectedbotstarref.revoked ? nwb.lk : nwb.jk);
        view2.setBackground(K);
        lxb.j(view2, K, M, null, iwbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        vh1Var2.s = z;
        vh1Var2.setWillNotDraw(!z);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new vh1(i, iwbVar, context);
    }
}
