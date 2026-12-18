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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class pi1 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new pi1());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        Object obj = zqcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                qi1 qi1Var = (qi1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = zqcVar.s;
                TLRPC.User X1 = ep7.s1(qi1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                ld0 ld0Var = new ld0((f6c) null);
                ld0Var.q(X1);
                qi1Var.c.g(X1, ld0Var);
                qi1Var.h.setText(muc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    zm4 zm4Var = new zm4();
                    int i = j6c.dk;
                    zm4Var.f = j6c.u0(i, null);
                    zm4Var.r = i;
                    zm4Var.s = null;
                    zm4Var.n = true;
                    zm4Var.w = fc.R0(starrefprogram.commission_permille);
                    if (zm4Var.c != null) {
                        zm4Var.c = null;
                        zm4Var.a();
                    }
                    spannableStringBuilder.setSpan(zm4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) on6.M0(2131748668, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) on6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) on6.G(i2 / 12, "Years", new Object[0]));
                }
                qi1Var.n.setText(spannableStringBuilder);
                qi1Var.r.setVisibility(z2 ? 0 : 8);
                qi1Var.d.setVisibility(8);
                qi1Var.f.setVisibility(8);
                qi1Var.e.setVisibility(8);
                qi1Var.s = z;
                qi1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        qi1 qi1Var2 = (qi1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = zqcVar.s;
        f6c f6cVar = qi1Var2.b;
        View view2 = qi1Var2.e;
        ImageView imageView = qi1Var2.f;
        TLRPC.User X12 = ep7.s1(qi1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        ld0 ld0Var2 = new ld0((f6c) null);
        ld0Var2.q(X12);
        qi1Var2.c.g(X12, ld0Var2);
        TextView textView = qi1Var2.h;
        textView.setText(m14.m(muc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            zm4 zm4Var2 = new zm4();
            int i3 = j6c.dk;
            zm4Var2.f = j6c.u0(i3, null);
            zm4Var2.r = i3;
            zm4Var2.s = null;
            zm4Var2.n = true;
            zm4Var2.w = fc.R0(connectedbotstarref.commission_permille);
            if (zm4Var2.c != null) {
                zm4Var2.c = null;
                zm4Var2.a();
            }
            spannableStringBuilder2.setSpan(zm4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) on6.M0(2131748668, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) on6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) on6.G(i4 / 12, "Years", new Object[0]));
        }
        qi1Var2.n.setText(spannableStringBuilder2);
        qi1Var2.r.setVisibility(z3 ? 0 : 8);
        qi1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable H = j6c.H(cm.M(9.665f), j6c.u0(connectedbotstarref.revoked ? j6c.fk : j6c.dk, f6cVar));
        i7c M = m7c.M(connectedbotstarref.revoked ? j6c.fk : j6c.dk);
        view2.setBackground(H);
        m7c.j(view2, H, M, null, f6cVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        qi1Var2.s = z;
        qi1Var2.setWillNotDraw(!z);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new qi1(i, f6cVar, context);
    }
}
