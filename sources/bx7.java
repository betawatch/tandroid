// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bx7 extends ny0 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final e61 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public bx7(int i, ave aveVar, xjf xjfVar, Context context) {
        super(1, aveVar, context, true);
        this.a = i;
        us usVar = rd7.w1(i).r4;
        this.k1 = Math.max(usVar.q.f(), 10000000L);
        long f = usVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = eve.U6;
        q0(i2);
        G(i2);
        this.d0 = i2;
        LinearLayout j = s98.j(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(md6.M0(2131749377, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(8388627);
        fwe.X(textView, eve.A6, aveVar);
        j.addView(textView, f2i.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = ax7.z0(context, aveVar);
        j.addView(z0, f2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(md6.M0(2131749383, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pm.o());
        fwe.X(textView2, eve.F6, aveVar);
        z0.addView(textView2, f2i.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, f2i.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, f2i.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(eve.u0(eve.i6, aveVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(eve.u0(eve.B6, aveVar));
        frameLayout.addView(editTextBoldCursor, f2i.d(-1, -1.0f, jq7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        fwe.X(textView3, eve.s6, aveVar);
        TextView m = qm8.m(frameLayout, textView3, f2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, f2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        e61 g = dja.g(24, aveVar, context, true);
        this.p1 = g;
        byte b = 16;
        g.setOnClickListener(new iv5(this, xjfVar, b));
        j.addView(g, f2i.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j;
        ag0 ag0Var = new ag0(context, i, xk.b, aveVar);
        ag0Var.a();
        bai.a(ag0Var);
        ag0Var.setOnClickListener(new t20((byte) 12));
        this.c.addView(ag0Var, f2i.d(-2, -2.0f, 49, 0.0f, (pm.m / pm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new jx4(this, b));
        z0(0L);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new xp7(this, (byte) 6), 50L);
    }

    public final void z0(long j) {
        int i;
        xk xkVar = xk.b;
        this.r1 = j;
        boolean z = false;
        this.s1 = 0;
        if (j > this.l1) {
            this.s1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        if (j > 0 && j < this.k1) {
            i |= 1;
            this.s1 = i;
        }
        fwe.X(this.m1, i == 0 ? eve.A6 : eve.k7, this.K0);
        double d = (j / 1.0E9d) * rd7.w1(this.a).r4.k.i;
        TextView textView = this.n1;
        vj0.h();
        textView.setText(vj0.f((long) (d * 100.0d), "USD", 2, false));
        int i2 = this.s1;
        int i3 = i2 & 2;
        TextView textView2 = this.o1;
        if (i3 != 0) {
            s98.p(null, null, 2131749382, new Object[]{wk.j(this.l1, xkVar).d()}, textView2);
        } else if ((i2 & 1) != 0) {
            s98.p(null, null, 2131749381, new Object[]{wk.j(this.k1, xkVar).d()}, textView2);
        } else {
            textView2.setText(md6.M0((this.t1 || this.w1) ? 2131749387 : 2131749388, null));
        }
        fwe.X(this.o1, this.s1 == 0 ? eve.s6 : eve.k7, this.K0);
        this.p1.i(md6.a0(null, null, this.t1 ? 2131749518 : 2131749384, wk.j(j, xkVar).b()), true, true);
        if (j > 0 && this.s1 == 0 && (!this.t1 || j != this.u1)) {
            z = true;
        }
        this.p1.setEnabled(z);
        this.p1.setClickable(z);
        qm8.t(this.p1.animate(), z ? 1.0f : 0.6f, 180L);
    }
}
