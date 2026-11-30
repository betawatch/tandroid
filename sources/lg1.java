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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lg1 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new lg1());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        Object obj = tacVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                mg1 mg1Var = (mg1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = tacVar.s;
                TLRPC.User X1 = ce7.s1(mg1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                rb0 rb0Var = new rb0((kqb) null);
                rb0Var.q(X1);
                mg1Var.c.g(X1, rb0Var);
                mg1Var.h.setText(cec.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    ig4 ig4Var = new ig4();
                    int i = pqb.lk;
                    ig4Var.f = pqb.v0(i, null);
                    ig4Var.r = i;
                    ig4Var.s = null;
                    ig4Var.n = true;
                    ig4Var.w = bc.I0(starrefprogram.commission_permille);
                    if (ig4Var.c != null) {
                        ig4Var.c = null;
                        ig4Var.a();
                    }
                    spannableStringBuilder.setSpan(ig4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) sc6.M0(2131748732, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) sc6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) sc6.G(i2 / 12, "Years", new Object[0]));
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
        boolean z3 = tacVar.s;
        kqb kqbVar = mg1Var2.b;
        View view2 = mg1Var2.e;
        ImageView imageView = mg1Var2.f;
        TLRPC.User X12 = ce7.s1(mg1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        rb0 rb0Var2 = new rb0((kqb) null);
        rb0Var2.q(X12);
        mg1Var2.c.g(X12, rb0Var2);
        TextView textView = mg1Var2.h;
        textView.setText(yv3.m(cec.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            ig4 ig4Var2 = new ig4();
            int i3 = pqb.lk;
            ig4Var2.f = pqb.v0(i3, null);
            ig4Var2.r = i3;
            ig4Var2.s = null;
            ig4Var2.n = true;
            ig4Var2.w = bc.I0(connectedbotstarref.commission_permille);
            if (ig4Var2.c != null) {
                ig4Var2.c = null;
                ig4Var2.a();
            }
            spannableStringBuilder2.setSpan(ig4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) sc6.M0(2131748732, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) sc6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) sc6.G(i4 / 12, "Years", new Object[0]));
        }
        mg1Var2.n.setText(spannableStringBuilder2);
        mg1Var2.r.setVisibility(z3 ? 0 : 8);
        mg1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = pqb.K(gl.M(9.665f), pqb.v0(connectedbotstarref.revoked ? pqb.nk : pqb.lk, kqbVar));
        jrb M = nrb.M(connectedbotstarref.revoked ? pqb.nk : pqb.lk);
        view2.setBackground(K);
        nrb.j(view2, K, M, null, kqbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        mg1Var2.s = z;
        mg1Var2.setWillNotDraw(!z);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new mg1(i, kqbVar, context);
    }
}
