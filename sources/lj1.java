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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class lj1 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new lj1());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        Object obj = yrcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                mj1 mj1Var = (mj1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = yrcVar.s;
                TLRPC.User b2 = cq7.w1(mj1Var.a).b2(Long.valueOf(starrefprogram.bot_id));
                le0 le0Var = new le0((z6c) null);
                le0Var.q(b2);
                mj1Var.c.g(b2, le0Var);
                mj1Var.h.setText(lvc.r(b2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    co4 co4Var = new co4();
                    int i = d7c.dk;
                    co4Var.f = d7c.u0(i, null);
                    co4Var.r = i;
                    co4Var.s = null;
                    co4Var.n = true;
                    co4Var.w = fc.R0(starrefprogram.commission_permille);
                    if (co4Var.c != null) {
                        co4Var.c = null;
                        co4Var.a();
                    }
                    spannableStringBuilder.setSpan(co4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131748625, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) uo6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) uo6.G(i2 / 12, "Years", new Object[0]));
                }
                mj1Var.n.setText(spannableStringBuilder);
                mj1Var.r.setVisibility(z2 ? 0 : 8);
                mj1Var.d.setVisibility(8);
                mj1Var.f.setVisibility(8);
                mj1Var.e.setVisibility(8);
                mj1Var.s = z;
                mj1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        mj1 mj1Var2 = (mj1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = yrcVar.s;
        z6c z6cVar = mj1Var2.b;
        View view2 = mj1Var2.e;
        ImageView imageView = mj1Var2.f;
        TLRPC.User b22 = cq7.w1(mj1Var2.a).b2(Long.valueOf(connectedbotstarref.bot_id));
        le0 le0Var2 = new le0((z6c) null);
        le0Var2.q(b22);
        mj1Var2.c.g(b22, le0Var2);
        TextView textView = mj1Var2.h;
        textView.setText(s24.m(lvc.r(b22), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            co4 co4Var2 = new co4();
            int i3 = d7c.dk;
            co4Var2.f = d7c.u0(i3, null);
            co4Var2.r = i3;
            co4Var2.s = null;
            co4Var2.n = true;
            co4Var2.w = fc.R0(connectedbotstarref.commission_permille);
            if (co4Var2.c != null) {
                co4Var2.c = null;
                co4Var2.a();
            }
            spannableStringBuilder2.setSpan(co4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) uo6.M0(2131748625, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) uo6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) uo6.G(i4 / 12, "Years", new Object[0]));
        }
        mj1Var2.n.setText(spannableStringBuilder2);
        mj1Var2.r.setVisibility(z3 ? 0 : 8);
        mj1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = d7c.I(cn.M(9.665f), d7c.u0(connectedbotstarref.revoked ? d7c.fk : d7c.dk, z6cVar));
        b8c M = f8c.M(connectedbotstarref.revoked ? d7c.fk : d7c.dk);
        view2.setBackground(I);
        f8c.j(view2, I, M, null, z6cVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        mj1Var2.s = z;
        mj1Var2.setWillNotDraw(!z);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new mj1(i, z6cVar, context);
    }
}
