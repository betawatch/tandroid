// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class a36 extends dz0 {
    public boolean k1;

    public a36(Context context, tub tubVar) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout j = g59.j(context, 1);
        this.Q = j;
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(45.0f));
        j.addView(cg0Var, nqh.t(90, 90, 49, 0, 29, 0, 0));
        cg0Var.g(tubVar, new sd0(tubVar));
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 18.0f);
        cke.X(textView, aje.d5, null);
        textView.setGravity(1);
        TextView l = g59.l(j, textView, nqh.t(-2, -2, 49, 17, 24, 17, 0), context);
        l.setTextSize(1, 14.0f);
        cke.X(l, aje.l5, null);
        l.setGravity(1);
        j.addView(l, nqh.t(-2, -2, 49, 30, 8, 30, 0));
        ne2 i1 = gj7.w1(j5.a(this.a).a).i1(tubVar.id, false, null);
        if (i1 != null) {
            if (TextUtils.isEmpty(i1.b.title)) {
                textView.setText(tubVar.title);
            } else {
                textView.setText(i1.b.title);
            }
            int i = i1.b.participants_count;
            if (i == 0) {
                l.setText(ki6.M0(2131747755, null));
            } else {
                l.setText(ki6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(tubVar.title);
            l.setText(ki6.M0(2131747755, null));
        }
        z26 z26Var = new z26(context);
        View view = new View(context);
        z26Var.a = view;
        view.setBackground(sie.f(aje.xi, 4.0f));
        z26Var.addView(view, nqh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        z26Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        rh4.w(textView2, aje.Bi, null, 1, 14.0f);
        z26Var.addView(textView2, nqh.e(-2, -2, 17));
        z26Var.setBackground(null);
        if (pe2.W(tubVar)) {
            z26Var.setText(ki6.M0(2131742920, null));
        } else {
            z26Var.setText(ki6.M0(2131742810, null));
        }
        view.setOnClickListener(new s35(this, (byte) 19));
        j.addView(z26Var, nqh.t(-1, 50, 51, 0, 30, 0, 0));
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
