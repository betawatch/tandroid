// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ox5 extends ny0 {
    public boolean k1;

    public ox5(Context context, jlb jlbVar) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout j = s98.j(context, 1);
        this.Q = j;
        vf0 vf0Var = new vf0(context);
        vf0Var.setRoundRadius(pm.M(45.0f));
        j.addView(vf0Var, f2i.t(90, 90, 49, 0, 29, 0, 0));
        vf0Var.h(jlbVar, new md0(jlbVar));
        TextView textView = new TextView(context);
        qm8.w(textView, 1, 18.0f);
        fwe.X(textView, eve.d5, null);
        textView.setGravity(1);
        TextView i = dja.i(j, textView, f2i.t(-2, -2, 49, 17, 24, 17, 0), context);
        i.setTextSize(1, 14.0f);
        fwe.X(i, eve.l5, null);
        i.setGravity(1);
        j.addView(i, f2i.t(-2, -2, 49, 30, 8, 30, 0));
        jc2 i1 = rd7.w1(l5.a(this.a).a).i1(jlbVar.id, false, null);
        if (i1 != null) {
            if (TextUtils.isEmpty(i1.b.title)) {
                textView.setText(jlbVar.title);
            } else {
                textView.setText(i1.b.title);
            }
            int i2 = i1.b.participants_count;
            if (i2 == 0) {
                i.setText(md6.M0(2131747722, null));
            } else {
                i.setText(md6.G(i2, "Participants", new Object[0]));
            }
        } else {
            textView.setText(jlbVar.title);
            i.setText(md6.M0(2131747722, null));
        }
        nx5 nx5Var = new nx5(context);
        View view = new View(context);
        nx5Var.a = view;
        view.setBackground(wue.f(eve.xi, 4.0f));
        nx5Var.addView(view, f2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        nx5Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        vd4.x(textView2, eve.Bi, null, 1, 14.0f);
        nx5Var.addView(textView2, f2i.e(-2, -2, 17));
        nx5Var.setBackground(null);
        if (lc2.W(jlbVar)) {
            nx5Var.setText(md6.M0(2131742821, null));
        } else {
            nx5Var.setText(md6.M0(2131742711, null));
        }
        view.setOnClickListener(new gz4(this, (byte) 19));
        j.addView(nx5Var, f2i.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override // ny0
    public final void C() {
        super.C();
        if (this.k1) {
            z0();
        }
    }

    public abstract void z0();
}
