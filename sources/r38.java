// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class r38 extends ry0 {
    public final long h1;
    public final long i1;
    public final EditTextBoldCursor j1;
    public final TextView k1;
    public final TextView l1;
    public final l61 m1;
    public final TextView n1;
    public long o1;
    public int p1;
    public boolean q1;
    public long r1;
    public boolean s1;
    public boolean t1;

    public r38(int i, k0c k0cVar, cqc cqcVar, Context context) {
        super(1, k0cVar, context, true);
        this.a = i;
        gs gsVar = pk7.u1(i).n4;
        this.h1 = Math.max(gsVar.q.f(), 10000000L);
        long f = gsVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = p0c.U6;
        q0(i2);
        H(i2);
        this.a0 = i2;
        LinearLayout i3 = nu9.i(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(wi6.M0(2131749407, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        r1c.X(textView, p0c.A6, k0cVar);
        i3.addView(textView, n6f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = q38.z0(context, k0cVar);
        i3.addView(z0, n6f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(wi6.M0(2131749413, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        r1c.X(textView2, p0c.F6, k0cVar);
        z0.addView(textView2, n6f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, n6f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, n6f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.j1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(p0c.u0(p0c.i6, k0cVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(p0c.u0(p0c.B6, k0cVar));
        frameLayout.addView(editTextBoldCursor, n6f.d(-1, -1.0f, xw7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        r1c.X(textView3, p0c.s6, k0cVar);
        TextView m = vu8.m(frameLayout, textView3, n6f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = m;
        m.setTextSize(1, 14.0f);
        i3.addView(m, n6f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i4 = m0c.i(24, k0cVar, context, true);
        this.m1 = i4;
        i4.setOnClickListener(new sy5(this, cqcVar, (byte) 17));
        i3.addView(i4, n6f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        rf0 rf0Var = new rf0(context, i, jk.b, k0cVar);
        rf0Var.a();
        bdf.a(rf0Var);
        rf0Var.setOnClickListener(new f20((byte) 12));
        this.c.addView(rf0Var, n6f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new fn6(this, (byte) 6));
        z0(0L);
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        bm.h3(new hb7(this, (byte) 28), 50L);
    }

    public final void z0(long j) {
        int i;
        jk jkVar = jk.b;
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
        r1c.X(this.j1, i == 0 ? p0c.A6 : p0c.k7, this.H0);
        double d = (j / 1.0E9d) * pk7.u1(this.a).n4.k.i;
        TextView textView = this.k1;
        mj0.h();
        textView.setText(mj0.f("USD", 2, (long) (d * 100.0d), false));
        int i2 = this.p1;
        int i3 = i2 & 2;
        TextView textView2 = this.l1;
        if (i3 != 0) {
            nu9.r(null, null, 2131749412, new Object[]{ik.j(this.i1, jkVar).d()}, textView2);
        } else if ((i2 & 1) != 0) {
            nu9.r(null, null, 2131749411, new Object[]{ik.j(this.h1, jkVar).d()}, textView2);
        } else {
            textView2.setText(wi6.M0((this.q1 || this.t1) ? 2131749417 : 2131749418, null));
        }
        r1c.X(this.l1, this.p1 == 0 ? p0c.s6 : p0c.k7, this.H0);
        this.m1.i(wi6.a0(null, null, this.q1 ? 2131749548 : 2131749414, ik.j(j, jkVar).b()), true, true);
        if (j > 0 && this.p1 == 0 && (!this.q1 || j != this.r1)) {
            z = true;
        }
        this.m1.setEnabled(z);
        this.m1.setClickable(z);
        vu8.t(this.m1.animate(), z ? 1.0f : 0.6f, 180L);
    }
}
