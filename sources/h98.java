// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class h98 extends h01 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final d81 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public h98(int i, z6c z6cVar, cxc cxcVar, Context context) {
        super(1, z6cVar, context, true);
        this.a = i;
        ht htVar = cq7.w1(i).r4;
        this.k1 = Math.max(htVar.q.f(), 10000000L);
        long f = htVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = d7c.U6;
        p0(i2);
        H(i2);
        this.d0 = i2;
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(uo6.M0(2131749377, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(8388627);
        f8c.X(textView, d7c.A6, z6cVar);
        j.addView(textView, eff.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = g98.z0(context, z6cVar);
        j.addView(z0, eff.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(uo6.M0(2131749383, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cn.o());
        f8c.X(textView2, d7c.F6, z6cVar);
        z0.addView(textView2, eff.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, eff.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, eff.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cn.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(d7c.u0(d7c.i6, z6cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(d7c.u0(d7c.B6, z6cVar));
        frameLayout.addView(editTextBoldCursor, eff.d(-1, -1.0f, v28.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        f8c.X(textView3, d7c.s6, z6cVar);
        TextView m = k09.m(frameLayout, textView3, eff.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, eff.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d81 g = bxb.g(24, z6cVar, context, true);
        this.p1 = g;
        g.setOnClickListener(new o46(this, cxcVar, (byte) 17));
        j.addView(g, eff.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j;
        dh0 dh0Var = new dh0(context, i, kl.b, z6cVar);
        dh0Var.a();
        slf.a(dh0Var);
        dh0Var.setOnClickListener(new q30((byte) 11));
        this.c.addView(dh0Var, eff.d(-2, -2.0f, 49, 0.0f, (cn.m / cn.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new ms6(this, (byte) 7));
        z0(0L);
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        super.show();
        cn.h3(new p18(this, (byte) 8), 50L);
    }

    public final void z0(long j) {
        int i;
        kl klVar = kl.b;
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
        f8c.X(this.m1, i == 0 ? d7c.A6 : d7c.k7, this.K0);
        double d = (j / 1.0E9d) * cq7.w1(this.a).r4.k.i;
        TextView textView = this.n1;
        yk0.h();
        textView.setText(yk0.f("USD", 2, (long) (d * 100.0d), false));
        int i2 = this.s1;
        int i3 = i2 & 2;
        TextView textView2 = this.o1;
        if (i3 != 0) {
            hd9.q(null, null, 2131749382, new Object[]{jl.j(this.l1, klVar).d()}, textView2);
        } else if ((i2 & 1) != 0) {
            hd9.q(null, null, 2131749381, new Object[]{jl.j(this.k1, klVar).d()}, textView2);
        } else {
            textView2.setText(uo6.M0((this.t1 || this.w1) ? 2131749387 : 2131749388, null));
        }
        f8c.X(this.o1, this.s1 == 0 ? d7c.s6 : d7c.k7, this.K0);
        this.p1.i(uo6.a0(null, null, this.t1 ? 2131749518 : 2131749384, jl.j(j, klVar).b()), true, true);
        if (j > 0 && this.s1 == 0 && (!this.t1 || j != this.u1)) {
            z = true;
        }
        this.p1.setEnabled(z);
        this.p1.setClickable(z);
        k09.t(this.p1.animate(), z ? 1.0f : 0.6f, 180L);
    }
}
