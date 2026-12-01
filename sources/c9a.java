// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c9a extends yx0 {
    public final ry7 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final hn k1;
    public final o51 l1;
    public final hn m1;
    public final aqb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final nj q1;
    public final nj r1;
    public final nj s1;
    public final nj t1;
    public nj u1;
    public int v1;

    public c9a(Context context, ysb ysbVar, int i, nj njVar, yv9 yv9Var) {
        super(1, ysbVar, context, true);
        this.a = i;
        this.O0 = true;
        this.y = true;
        fr frVar = fg7.s1(i).l4;
        long max = Math.max(frVar.q.f(), 10000000L);
        oj ojVar = oj.b;
        this.s1 = nj.j(max, ojVar);
        this.t1 = nj.j(frVar.r.f(), ojVar);
        long f = frVar.o.f();
        oj ojVar2 = oj.a;
        this.q1 = nj.h(f, ojVar2);
        this.r1 = nj.h(frVar.p.f(), ojVar2);
        I(ctb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i2 = mm9.i(context, 0);
        linearLayout.addView(i2, uxe.t(-1, 56, 55, 0, 0, 0, 0));
        hn hnVar = new hn(context, false, false, false);
        this.k1 = hnVar;
        int i3 = ctb.G6;
        aub.U(hnVar, i3, null);
        hnVar.setTextSize(gl.M(20.0f));
        hnVar.setGravity(8388627);
        hnVar.setTypeface(gl.o());
        i2.addView(hnVar, uxe.q(-1, -1, 1.0f, nr7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, uxe.l(1.0f, -1, -2));
        ry7 ry7Var = new ry7(context, null);
        this.h1 = ry7Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(gl.M(42.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        aub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        ry7Var.setLeftPadding(gl.M(28.0f));
        ry7Var.e(editTextBoldCursor);
        ry7Var.b(1.0f, njVar != null && !njVar.l() ? 1.0f : 0.0f, false);
        ry7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new ft0(this, (byte) 18));
        ry7Var.addView(editTextBoldCursor, uxe.e(-1, -2, 48));
        linearLayout2.addView(ry7Var, uxe.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        ry7Var.addView(imageView, uxe.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        ry7Var.addView(imageView2, uxe.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        hn hnVar2 = new hn(context, false, false, false);
        this.m1 = hnVar2;
        int i4 = ctb.y6;
        aub.U(hnVar2, i4, null);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setGravity(5);
        ry7Var.addView(hnVar2, uxe.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        aub.X(textView, i4, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, uxe.t(-1, -2, 55, 33, 4, 33, 0));
        aqb aqbVar = new aqb(context);
        this.n1 = aqbVar;
        aqbVar.c.setLayoutParams(uxe.d(20, 20.0f, (ve6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        aqbVar.b(ve6.M0(2131745847, null), ve6.M0(2131745848, null), true, false);
        aqbVar.setOnClickListener(new gs8(this, (byte) 22));
        linearLayout2.addView(aqbVar, uxe.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, uxe.r(-1, -2, 80));
        o51 i5 = nsb.i(24, ysbVar, context, true);
        this.l1 = i5;
        i5.setOnClickListener(new e29(this, yv9Var, (byte) 11));
        i5.i(ve6.M0(2131745870, null), false, true);
        linearLayout3.addView(i5, uxe.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (njVar != null) {
            z0(nj.j(njVar.b, njVar.a), !njVar.l(), true, false);
        } else {
            z0(nj.j(0L, ojVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new vk6(this, (byte) 13));
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        gl.e3(new w0a(this, (byte) 15), 50L);
    }

    public final nj y0() {
        return this.u1.a == oj.b ? this.t1 : this.r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(nj njVar, boolean z, boolean z2, boolean z3) {
        int i;
        oj ojVar = oj.b;
        oj ojVar2 = oj.a;
        nj njVar2 = this.u1;
        int i2 = this.v1;
        this.v1 = 0;
        if (njVar != null) {
            this.u1 = njVar;
        } else {
            this.u1 = nj.j(0L, njVar2.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        nj njVar3 = this.u1;
        if (j < njVar3.b) {
            this.v1 |= 4;
        }
        if (!njVar3.l()) {
            nj njVar4 = this.u1;
            if ((njVar4.a == ojVar ? this.s1 : this.q1).b > njVar4.b) {
                this.v1 |= 2;
            }
        }
        boolean z4 = z2 || njVar2.a != this.u1.a;
        boolean z5 = z2 || njVar2.b != this.u1.b;
        boolean z6 = z2 || i2 != this.v1;
        if (z6) {
            this.h1.a((this.v1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.p1;
            hn hnVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            oj ojVar3 = this.u1.a;
            if (ojVar3 == ojVar2) {
                hnVar.c(ve6.M0(2131745842, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (ojVar3 == ojVar) {
                hnVar.c(ve6.M0(2131745841, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            this.n1.c.a(this.u1.a == ojVar, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                imageView2.animate().alpha(this.u1.a == ojVar2 ? 1.0f : 0.0f).scaleX(this.u1.a == ojVar2 ? 1.0f : 0.0f).scaleY(this.u1.a == ojVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.u1.a == ojVar ? 1.0f : 0.0f).scaleX(this.u1.a == ojVar ? 1.0f : 0.0f).scaleY(this.u1.a == ojVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.u1.a == ojVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.u1.a == ojVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            ry7 ry7Var = this.h1;
            int i3 = this.v1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                ry7Var.setText(ve6.a0(null, null, 2131745844, objArr));
            } else {
                int i4 = i3 & 2;
                nj njVar5 = this.u1;
                if (i4 != 0) {
                    nj njVar6 = njVar5.a == ojVar ? this.s1 : this.q1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = njVar6.g();
                    ry7Var.setText(ve6.a0(null, null, 2131745843, objArr2));
                } else {
                    ry7Var.setText(ve6.M0(njVar5.a == ojVar2 ? 2131745846 : 2131745845, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            o51 o51Var = this.l1;
            boolean z7 = (this.v1 != 0 || this.u1.b <= 0) ? i : 1;
            if (o51Var.e0 != z7) {
                o51Var.setEnabled(z7);
                o51Var.setClickable(z7);
                if (z3) {
                    yo8.s(o51Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    o51Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            fr frVar = fg7.s1(this.a).l4;
            nj njVar7 = this.u1;
            oj ojVar4 = njVar7.a;
            if (ojVar4 == ojVar2) {
                this.j1.setText(gl.T2(ve6.G((int) nj.j((njVar7.b * frVar.m.f()) / 1000, njVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (ojVar4 == ojVar) {
                this.j1.setText(gl.T2(ve6.a0(null, null, 2131745851, nj.j((njVar7.b * frVar.n.f()) / 1000, njVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            oj ojVar5 = this.u1.a;
            int i5 = this.a;
            double d = ojVar5 == ojVar ? fg7.s1(i5).l4.k.i : fg7.s1(i5).l4.B3.i * 1.0E-5d;
            ni0.h();
            sb.append(ni0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
