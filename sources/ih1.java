// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ih1 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new ih1());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        Object obj = affVar.H;
        if (!(obj instanceof iub)) {
            if (obj instanceof wxc) {
                jh1 jh1Var = (jh1) view;
                wxc wxcVar = (wxc) obj;
                boolean z2 = affVar.s;
                s8d b2 = gg7.w1(jh1Var.a).b2(Long.valueOf(wxcVar.bot_id));
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.p(b2);
                jh1Var.c.g(b2, nd0Var);
                jh1Var.h.setText(iif.r(b2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (wxcVar.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    wh4 wh4Var = new wh4();
                    int i = ave.dk;
                    wh4Var.f = ave.u0(i, null);
                    wh4Var.r = i;
                    wh4Var.s = null;
                    wh4Var.n = true;
                    wh4Var.w = fc.R0(wxcVar.commission_permille);
                    if (wh4Var.c != null) {
                        wh4Var.c = null;
                        wh4Var.a();
                    }
                    spannableStringBuilder.setSpan(wh4Var, 1, 2, 33);
                }
                int i2 = wxcVar.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) rf6.M0(2131748622, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) rf6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) rf6.G(i2 / 12, "Years", new Object[0]));
                }
                jh1Var.n.setText(spannableStringBuilder);
                jh1Var.r.setVisibility(z2 ? 0 : 8);
                jh1Var.d.setVisibility(8);
                jh1Var.f.setVisibility(8);
                jh1Var.e.setVisibility(8);
                jh1Var.s = z;
                jh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        jh1 jh1Var2 = (jh1) view;
        iub iubVar = (iub) obj;
        boolean z3 = affVar.s;
        wue wueVar = jh1Var2.b;
        View view2 = jh1Var2.e;
        ImageView imageView = jh1Var2.f;
        s8d b22 = gg7.w1(jh1Var2.a).b2(Long.valueOf(iubVar.bot_id));
        nd0 nd0Var2 = new nd0((wue) null);
        nd0Var2.p(b22);
        jh1Var2.c.g(b22, nd0Var2);
        TextView textView = jh1Var2.h;
        textView.setText(wx3.m(iif.r(b22), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (iubVar.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            wh4 wh4Var2 = new wh4();
            int i3 = ave.dk;
            wh4Var2.f = ave.u0(i3, null);
            wh4Var2.r = i3;
            wh4Var2.s = null;
            wh4Var2.n = true;
            wh4Var2.w = fc.R0(iubVar.commission_permille);
            if (wh4Var2.c != null) {
                wh4Var2.c = null;
                wh4Var2.a();
            }
            spannableStringBuilder2.setSpan(wh4Var2, 1, 2, 33);
        }
        int i4 = iubVar.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131748622, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) rf6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) rf6.G(i4 / 12, "Years", new Object[0]));
        }
        jh1Var2.n.setText(spannableStringBuilder2);
        jh1Var2.r.setVisibility(z3 ? 0 : 8);
        jh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = ave.I(pm.M(9.665f), ave.u0(iubVar.revoked ? ave.fk : ave.dk, wueVar));
        xve M = bwe.M(iubVar.revoked ? ave.fk : ave.dk);
        view2.setBackground(I);
        bwe.j(view2, I, M, null, wueVar);
        imageView.setImageResource(iubVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(iubVar.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(iubVar.revoked ? 0.8f : 0.6f);
        jh1Var2.s = z;
        jh1Var2.setWillNotDraw(!z);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new jh1(i, wueVar, context);
    }
}
