// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class c98 extends d01 {
    public final long k1;
    public final long l1;
    public final EditTextBoldCursor m1;
    public final TextView n1;
    public final TextView o1;
    public final y71 p1;
    public final TextView q1;
    public long r1;
    public int s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public boolean w1;

    public c98(int i, bqd bqdVar, ege egeVar, Context context) {
        super(1, bqdVar, context, true);
        this.a = i;
        ft ftVar = wp7.w1(i).r4;
        this.k1 = Math.max(ftVar.q.f(), 10000000L);
        long f = ftVar.r.f();
        this.l1 = f;
        this.R0 = true;
        this.y = true;
        int i2 = fqd.U6;
        q0(i2);
        G(i2);
        this.d0 = i2;
        LinearLayout j = dd9.j(context, 1);
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setText(oo6.M0(2131749377, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(8388627);
        hrd.X(textView, fqd.A6, bqdVar);
        j.addView(textView, hyg.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = b98.z0(context, bqdVar);
        j.addView(z0, hyg.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(oo6.M0(2131749383, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(an.o());
        hrd.X(textView2, fqd.F6, bqdVar);
        z0.addView(textView2, hyg.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, hyg.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, hyg.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.m1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(fqd.u0(fqd.i6, bqdVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(fqd.u0(fqd.B6, bqdVar));
        frameLayout.addView(editTextBoldCursor, hyg.d(-1, -1.0f, q28.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.n1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        hrd.X(textView3, fqd.s6, bqdVar);
        TextView m = g09.m(frameLayout, textView3, hyg.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.o1 = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, hyg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        y71 g = uwb.g(24, bqdVar, context, true);
        this.p1 = g;
        g.setOnClickListener(new h46(this, egeVar, (byte) 17));
        j.addView(g, hyg.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j;
        ah0 ah0Var = new ah0(context, i, il.b, bqdVar);
        ah0Var.a();
        y4h.a(ah0Var);
        ah0Var.setOnClickListener(new o30((byte) 11));
        this.c.addView(ah0Var, hyg.d(-2, -2.0f, 49, 0.0f, (an.m / an.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new gs6(this, (byte) 7));
        z0(0L);
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        an.i3(new e28(this, (byte) 6), 50L);
    }

    public final void z0(long j) {
        int i;
        il ilVar = il.b;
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
        hrd.X(this.m1, i == 0 ? fqd.A6 : fqd.k7, this.K0);
        double d = (j / 1.0E9d) * wp7.w1(this.a).r4.k.i;
        TextView textView = this.n1;
        vk0.h();
        textView.setText(vk0.f("USD", 2, (long) (d * 100.0d), false));
        int i2 = this.s1;
        int i3 = i2 & 2;
        TextView textView2 = this.o1;
        if (i3 != 0) {
            dd9.q(null, null, 2131749382, new Object[]{hl.j(this.l1, ilVar).d()}, textView2);
        } else if ((i2 & 1) != 0) {
            dd9.q(null, null, 2131749381, new Object[]{hl.j(this.k1, ilVar).d()}, textView2);
        } else {
            textView2.setText(oo6.M0((this.t1 || this.w1) ? 2131749387 : 2131749388, null));
        }
        hrd.X(this.o1, this.s1 == 0 ? fqd.s6 : fqd.k7, this.K0);
        this.p1.i(oo6.a0(null, null, this.t1 ? 2131749518 : 2131749384, hl.j(j, ilVar).b()), true, true);
        if (j > 0 && this.s1 == 0 && (!this.t1 || j != this.u1)) {
            z = true;
        }
        this.p1.setEnabled(z);
        this.p1.setClickable(z);
        g09.t(this.p1.animate(), z ? 1.0f : 0.6f, 180L);
    }
}
