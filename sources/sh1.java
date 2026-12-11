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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sh1 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new sh1());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        Object obj = ggcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                th1 th1Var = (th1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = ggcVar.s;
                TLRPC.User X1 = li7.s1(th1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                zc0 zc0Var = new zc0((ewb) null);
                zc0Var.q(X1);
                th1Var.c.g(X1, zc0Var);
                th1Var.h.setText(rjc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    wi4 wi4Var = new wi4();
                    int i = jwb.jk;
                    wi4Var.f = jwb.w0(i, null);
                    wi4Var.r = i;
                    wi4Var.s = null;
                    wi4Var.n = true;
                    wi4Var.w = ec.K0(starrefprogram.commission_permille);
                    if (wi4Var.c != null) {
                        wi4Var.c = null;
                        wi4Var.a();
                    }
                    spannableStringBuilder.setSpan(wi4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131748713, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) jh6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) jh6.G(i2 / 12, "Years", new Object[0]));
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
        boolean z3 = ggcVar.s;
        ewb ewbVar = th1Var2.b;
        View view2 = th1Var2.e;
        ImageView imageView = th1Var2.f;
        TLRPC.User X12 = li7.s1(th1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        zc0 zc0Var2 = new zc0((ewb) null);
        zc0Var2.q(X12);
        th1Var2.c.g(X12, zc0Var2);
        TextView textView = th1Var2.h;
        textView.setText(ay3.m(rjc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            wi4 wi4Var2 = new wi4();
            int i3 = jwb.jk;
            wi4Var2.f = jwb.w0(i3, null);
            wi4Var2.r = i3;
            wi4Var2.s = null;
            wi4Var2.n = true;
            wi4Var2.w = ec.K0(connectedbotstarref.commission_permille);
            if (wi4Var2.c != null) {
                wi4Var2.c = null;
                wi4Var2.a();
            }
            spannableStringBuilder2.setSpan(wi4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) jh6.M0(2131748713, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) jh6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) jh6.G(i4 / 12, "Years", new Object[0]));
        }
        th1Var2.n.setText(spannableStringBuilder2);
        th1Var2.r.setVisibility(z3 ? 0 : 8);
        th1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = jwb.K(am.M(9.665f), jwb.w0(connectedbotstarref.revoked ? jwb.lk : jwb.jk, ewbVar));
        dxb M = hxb.M(connectedbotstarref.revoked ? jwb.lk : jwb.jk);
        view2.setBackground(K);
        hxb.j(view2, K, M, null, ewbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        th1Var2.s = z;
        th1Var2.setWillNotDraw(!z);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new th1(i, ewbVar, context);
    }
}
