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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nj1 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new nj1());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        Object obj = htcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                oj1 oj1Var = (oj1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = htcVar.s;
                TLRPC.User a2 = pq7.v1(oj1Var.a).a2(Long.valueOf(starrefprogram.bot_id));
                le0 le0Var = new le0((h8c) null);
                le0Var.q(a2);
                oj1Var.c.g(a2, le0Var);
                oj1Var.h.setText(uwc.r(a2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    eo4 eo4Var = new eo4();
                    int i = l8c.dk;
                    eo4Var.f = l8c.u0(i, null);
                    eo4Var.r = i;
                    eo4Var.s = null;
                    eo4Var.n = true;
                    eo4Var.w = fc.R0(starrefprogram.commission_permille);
                    if (eo4Var.c != null) {
                        eo4Var.c = null;
                        eo4Var.a();
                    }
                    spannableStringBuilder.setSpan(eo4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) xo6.M0(2131748622, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) xo6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) xo6.G(i2 / 12, "Years", new Object[0]));
                }
                oj1Var.n.setText(spannableStringBuilder);
                oj1Var.r.setVisibility(z2 ? 0 : 8);
                oj1Var.d.setVisibility(8);
                oj1Var.f.setVisibility(8);
                oj1Var.e.setVisibility(8);
                oj1Var.s = z;
                oj1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        oj1 oj1Var2 = (oj1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = htcVar.s;
        h8c h8cVar = oj1Var2.b;
        View view2 = oj1Var2.e;
        ImageView imageView = oj1Var2.f;
        TLRPC.User a22 = pq7.v1(oj1Var2.a).a2(Long.valueOf(connectedbotstarref.bot_id));
        le0 le0Var2 = new le0((h8c) null);
        le0Var2.q(a22);
        oj1Var2.c.g(a22, le0Var2);
        TextView textView = oj1Var2.h;
        textView.setText(u24.m(uwc.r(a22), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            eo4 eo4Var2 = new eo4();
            int i3 = l8c.dk;
            eo4Var2.f = l8c.u0(i3, null);
            eo4Var2.r = i3;
            eo4Var2.s = null;
            eo4Var2.n = true;
            eo4Var2.w = fc.R0(connectedbotstarref.commission_permille);
            if (eo4Var2.c != null) {
                eo4Var2.c = null;
                eo4Var2.a();
            }
            spannableStringBuilder2.setSpan(eo4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) xo6.M0(2131748622, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) xo6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) xo6.G(i4 / 12, "Years", new Object[0]));
        }
        oj1Var2.n.setText(spannableStringBuilder2);
        oj1Var2.r.setVisibility(z3 ? 0 : 8);
        oj1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = l8c.I(cn.M(9.665f), l8c.u0(connectedbotstarref.revoked ? l8c.fk : l8c.dk, h8cVar));
        j9c M = n9c.M(connectedbotstarref.revoked ? l8c.fk : l8c.dk);
        view2.setBackground(I);
        n9c.j(view2, I, M, null, h8cVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        oj1Var2.s = z;
        oj1Var2.setWillNotDraw(!z);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new oj1(i, h8cVar, context);
    }
}
