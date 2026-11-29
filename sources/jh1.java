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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jh1 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new jh1());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        Object obj = ebcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                kh1 kh1Var = (kh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = ebcVar.s;
                TLRPC.User Y1 = ye7.t1(kh1Var.a).Y1(Long.valueOf(starrefprogram.bot_id));
                rc0 rc0Var = new rc0((wqb) null);
                rc0Var.q(Y1);
                kh1Var.c.g(Y1, rc0Var);
                kh1Var.h.setText(nec.r(Y1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    pg4 pg4Var = new pg4();
                    int i = brb.lk;
                    pg4Var.f = brb.v0(i, null);
                    pg4Var.r = i;
                    pg4Var.s = null;
                    pg4Var.n = true;
                    pg4Var.w = cc.J0(starrefprogram.commission_permille);
                    if (pg4Var.c != null) {
                        pg4Var.c = null;
                        pg4Var.a();
                    }
                    spannableStringBuilder.setSpan(pg4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131748708, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) nd6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) nd6.G(i2 / 12, "Years", new Object[0]));
                }
                kh1Var.n.setText(spannableStringBuilder);
                kh1Var.r.setVisibility(z2 ? 0 : 8);
                kh1Var.d.setVisibility(8);
                kh1Var.f.setVisibility(8);
                kh1Var.e.setVisibility(8);
                kh1Var.s = z;
                kh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        kh1 kh1Var2 = (kh1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = ebcVar.s;
        wqb wqbVar = kh1Var2.b;
        View view2 = kh1Var2.e;
        ImageView imageView = kh1Var2.f;
        TLRPC.User Y12 = ye7.t1(kh1Var2.a).Y1(Long.valueOf(connectedbotstarref.bot_id));
        rc0 rc0Var2 = new rc0((wqb) null);
        rc0Var2.q(Y12);
        kh1Var2.c.g(Y12, rc0Var2);
        TextView textView = kh1Var2.h;
        textView.setText(uw3.m(nec.r(Y12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            pg4 pg4Var2 = new pg4();
            int i3 = brb.lk;
            pg4Var2.f = brb.v0(i3, null);
            pg4Var2.r = i3;
            pg4Var2.s = null;
            pg4Var2.n = true;
            pg4Var2.w = cc.J0(connectedbotstarref.commission_permille);
            if (pg4Var2.c != null) {
                pg4Var2.c = null;
                pg4Var2.a();
            }
            spannableStringBuilder2.setSpan(pg4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) nd6.M0(2131748708, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) nd6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) nd6.G(i4 / 12, "Years", new Object[0]));
        }
        kh1Var2.n.setText(spannableStringBuilder2);
        kh1Var2.r.setVisibility(z3 ? 0 : 8);
        kh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = brb.K(hm.L(9.665f), brb.v0(connectedbotstarref.revoked ? brb.nk : brb.lk, wqbVar));
        wrb M = asb.M(connectedbotstarref.revoked ? brb.nk : brb.lk);
        view2.setBackground(K);
        asb.j(view2, K, M, null, wqbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        kh1Var2.s = z;
        kh1Var2.setWillNotDraw(!z);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new kh1(i, wqbVar, context);
    }
}
