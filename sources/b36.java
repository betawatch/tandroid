// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class b36 extends dz0 {
    public boolean k1;

    public b36(Context context, bxb bxbVar) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout j = y69.j(context, 1);
        this.Q = j;
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(45.0f));
        j.addView(cg0Var, euh.t(90, 90, 49, 0, 29, 0, 0));
        cg0Var.g(bxbVar, new sd0(bxbVar));
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 18.0f);
        ane.X(textView, yle.d5, null);
        textView.setGravity(1);
        TextView l = y69.l(j, textView, euh.t(-2, -2, 49, 17, 24, 17, 0), context);
        l.setTextSize(1, 14.0f);
        ane.X(l, yle.l5, null);
        l.setGravity(1);
        j.addView(l, euh.t(-2, -2, 49, 30, 8, 30, 0));
        oe2 i1 = mk7.w1(j5.a(this.a).a).i1(bxbVar.id, false, null);
        if (i1 != null) {
            if (TextUtils.isEmpty(i1.b.title)) {
                textView.setText(bxbVar.title);
            } else {
                textView.setText(i1.b.title);
            }
            int i = i1.b.participants_count;
            if (i == 0) {
                l.setText(fj6.M0(2131747722, null));
            } else {
                l.setText(fj6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(bxbVar.title);
            l.setText(fj6.M0(2131747722, null));
        }
        a36 a36Var = new a36(context);
        View view = new View(context);
        a36Var.a = view;
        view.setBackground(qle.f(yle.xi, 4.0f));
        a36Var.addView(view, euh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        a36Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        sh4.w(textView2, yle.Bi, null, 1, 14.0f);
        a36Var.addView(textView2, euh.e(-2, -2, 17));
        a36Var.setBackground(null);
        if (qe2.W(bxbVar)) {
            a36Var.setText(fj6.M0(2131742885, null));
        } else {
            a36Var.setText(fj6.M0(2131742775, null));
        }
        view.setOnClickListener(new t35(this, (byte) 19));
        j.addView(a36Var, euh.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override // dz0
    public final void C() {
        super.C();
        if (this.k1) {
            z0();
        }
    }

    public abstract void z0();
}
