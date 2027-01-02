// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ch1 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new ch1());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        Object obj = zefVar.H;
        if (!(obj instanceof opb)) {
            if (obj instanceof zxc) {
                dh1 dh1Var = (dh1) view;
                zxc zxcVar = (zxc) obj;
                boolean z2 = zefVar.s;
                w8d b2 = rd7.w1(dh1Var.a).b2(Long.valueOf(zxcVar.bot_id));
                md0 md0Var = new md0((ave) null);
                md0Var.p(b2);
                dh1Var.c.h(b2, md0Var);
                dh1Var.h.setText(hif.r(b2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (zxcVar.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    dg4 dg4Var = new dg4();
                    int i = eve.dk;
                    dg4Var.f = eve.u0(i, null);
                    dg4Var.r = i;
                    dg4Var.s = null;
                    dg4Var.n = true;
                    dg4Var.w = fc.R0(zxcVar.commission_permille);
                    if (dg4Var.c != null) {
                        dg4Var.c = null;
                        dg4Var.a();
                    }
                    spannableStringBuilder.setSpan(dg4Var, 1, 2, 33);
                }
                int i2 = zxcVar.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) md6.M0(2131748622, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) md6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) md6.G(i2 / 12, "Years", new Object[0]));
                }
                dh1Var.n.setText(spannableStringBuilder);
                dh1Var.r.setVisibility(z2 ? 0 : 8);
                dh1Var.d.setVisibility(8);
                dh1Var.f.setVisibility(8);
                dh1Var.e.setVisibility(8);
                dh1Var.s = z;
                dh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        dh1 dh1Var2 = (dh1) view;
        opb opbVar = (opb) obj;
        boolean z3 = zefVar.s;
        ave aveVar = dh1Var2.b;
        View view2 = dh1Var2.e;
        ImageView imageView = dh1Var2.f;
        w8d b22 = rd7.w1(dh1Var2.a).b2(Long.valueOf(opbVar.bot_id));
        md0 md0Var2 = new md0((ave) null);
        md0Var2.p(b22);
        dh1Var2.c.h(b22, md0Var2);
        TextView textView = dh1Var2.h;
        textView.setText(lw3.m(hif.r(b22), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (opbVar.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            dg4 dg4Var2 = new dg4();
            int i3 = eve.dk;
            dg4Var2.f = eve.u0(i3, null);
            dg4Var2.r = i3;
            dg4Var2.s = null;
            dg4Var2.n = true;
            dg4Var2.w = fc.R0(opbVar.commission_permille);
            if (dg4Var2.c != null) {
                dg4Var2.c = null;
                dg4Var2.a();
            }
            spannableStringBuilder2.setSpan(dg4Var2, 1, 2, 33);
        }
        int i4 = opbVar.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) md6.M0(2131748622, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) md6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) md6.G(i4 / 12, "Years", new Object[0]));
        }
        dh1Var2.n.setText(spannableStringBuilder2);
        dh1Var2.r.setVisibility(z3 ? 0 : 8);
        dh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = eve.I(pm.M(9.665f), eve.u0(opbVar.revoked ? eve.fk : eve.dk, aveVar));
        bwe M = fwe.M(opbVar.revoked ? eve.fk : eve.dk);
        view2.setBackground(I);
        fwe.j(view2, I, M, null, aveVar);
        imageView.setImageResource(opbVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(opbVar.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(opbVar.revoked ? 0.8f : 0.6f);
        dh1Var2.s = z;
        dh1Var2.setWillNotDraw(!z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new dh1(i, aveVar, context);
    }
}
