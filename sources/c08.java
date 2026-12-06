// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c08 extends qy0 {
    public final long h1;
    public final long i1;
    public final EditTextBoldCursor j1;
    public final TextView k1;
    public final TextView l1;
    public final g61 m1;
    public final TextView n1;
    public long o1;
    public int p1;
    public boolean q1;
    public long r1;
    public boolean s1;
    public boolean t1;

    public c08(int i, nvb nvbVar, mkc mkcVar, Context context) {
        super(1, nvbVar, context, true);
        this.a = i;
        yr yrVar = qh7.s1(i).n4;
        this.h1 = Math.max(yrVar.q.f(), 10000000L);
        long f = yrVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = svb.a7;
        p0(i2);
        H(i2);
        this.a0 = i2;
        LinearLayout j = to9.j(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(fg6.M0(2131749470, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(8388627);
        qwb.X(textView, svb.G6, nvbVar);
        j.addView(textView, n0f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = b08.y0(context, nvbVar);
        j.addView(y0, n0f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(fg6.M0(2131749476, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ul.o());
        qwb.X(textView2, svb.L6, nvbVar);
        y0.addView(textView2, n0f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, n0f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, n0f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.j1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ul.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(svb.w0(svb.o6, nvbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(svb.w0(svb.H6, nvbVar));
        frameLayout.addView(editTextBoldCursor, n0f.d(-1, -1.0f, yt7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        qwb.X(textView3, svb.y6, nvbVar);
        TextView l = er8.l(frameLayout, textView3, n0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, n0f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        g61 i3 = pvb.i(24, nvbVar, context, true);
        this.m1 = i3;
        i3.setOnClickListener(new hy5(this, mkcVar, (byte) 15));
        j.addView(i3, n0f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j;
        lf0 lf0Var = new lf0(context, i, dk.b, nvbVar);
        lf0Var.a();
        b7f.a(lf0Var);
        lf0Var.setOnClickListener(new b20((byte) 11));
        this.c.addView(lf0Var, n0f.d(-2, -2.0f, 49, 0.0f, (ul.m / ul.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new fm6(this, (byte) 4));
        y0(0L);
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        ul.f3(new ub7(this, (byte) 24), 50L);
    }

    public final void y0(long j) {
        int i;
        dk dkVar = dk.b;
        this.o1 = j;
        boolean z = false;
        this.p1 = 0;
        if (j > this.i1) {
            this.p1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        if (j > 0 && j < this.h1) {
            i |= 1;
            this.p1 = i;
        }
        qwb.X(this.j1, i == 0 ? svb.G6 : svb.q7, this.H0);
        double d = (j / 1.0E9d) * qh7.s1(this.a).n4.k.i;
        TextView textView = this.k1;
        gj0.h();
        textView.setText(gj0.f("USD", 2, (long) (d * 100.0d), false));
        int i2 = this.p1;
        int i3 = i2 & 2;
        TextView textView2 = this.l1;
        if (i3 != 0) {
            to9.r(null, null, 2131749475, new Object[]{ck.j(this.i1, dkVar).d()}, textView2);
        } else if ((i2 & 1) != 0) {
            to9.r(null, null, 2131749474, new Object[]{ck.j(this.h1, dkVar).d()}, textView2);
        } else {
            textView2.setText(fg6.M0((this.q1 || this.t1) ? 2131749480 : 2131749481, null));
        }
        qwb.X(this.l1, this.p1 == 0 ? svb.y6 : svb.q7, this.H0);
        this.m1.i(fg6.a0(null, null, this.q1 ? 2131749608 : 2131749477, ck.j(j, dkVar).b()), true, true);
        if (j > 0 && this.p1 == 0 && (!this.q1 || j != this.r1)) {
            z = true;
        }
        this.m1.setEnabled(z);
        this.m1.setClickable(z);
        er8.s(this.m1.animate(), z ? 1.0f : 0.6f, 180L);
    }
}
