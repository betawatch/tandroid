// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ax7 extends ny0 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final kxc k1;
    public final long l1;
    public final opa m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final x76 s1;
    public final TextView t1;
    public final e61 u1;
    public long v1;
    public int w1;
    public int x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax7(int i, long j, opa opaVar, kxc kxcVar, ave aveVar, Context context) {
        super(1, aveVar, context, true);
        byte b = 1;
        this.w1 = 172800;
        this.a = i;
        this.k1 = kxcVar;
        this.l1 = j;
        this.m1 = opaVar;
        this.n1 = ww7.j(kxcVar);
        HashMap hashMap = ew7.a;
        long j2 = kxcVar.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = eve.U6;
        q0(i2);
        G(i2);
        this.d0 = i2;
        LinearLayout j3 = s98.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131749534, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(8388627);
        int i3 = eve.A6;
        fwe.X(textView, i3, aveVar);
        j3.addView(textView, f2i.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z0(context, this.K0);
        j3.addView(z0, f2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(md6.M0(2131749453, null));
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
        this.q1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = eve.i6;
        editTextBoldCursor.setCursorColor(eve.u0(i4, aveVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(eve.u0(eve.B6, aveVar));
        frameLayout.addView(editTextBoldCursor, f2i.d(-1, -1.0f, jq7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = eve.s6;
        fwe.X(textView3, i5, aveVar);
        frameLayout.addView(textView3, f2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        x76 x76Var = new x76(context, aveVar);
        this.s1 = x76Var;
        x76Var.setTextSize(1, 14.0f);
        x76Var.setLinkTextColor(eve.u0(i4, aveVar));
        j3.addView(x76Var, f2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = z0(context, this.K0);
        z02.setOrientation(0);
        z02.setGravity(16);
        j3.addView(z02, f2i.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        vd4.v(16.0f, 2131749578, 1, textView4, null);
        fwe.X(textView4, i3, aveVar);
        TextView i6 = dja.i(z02, textView4, f2i.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = i6;
        i6.setTextSize(1, 16.0f);
        i6.setGravity(16);
        i6.setCompoundDrawablePadding(pm.M(4.0f));
        fwe.X(i6, i4, aveVar);
        z02.addView(i6, f2i.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new yw7(this, (byte) 0));
        TextView textView5 = new TextView(context);
        vd4.v(14.0f, 2131749462, 1, textView5, null);
        fwe.X(textView5, i5, aveVar);
        j3.addView(textView5, f2i.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        e61 g = dja.g(24, aveVar, context, true);
        this.u1 = g;
        g.setOnClickListener(new yw7(this, b));
        j3.addView(g, f2i.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j3;
        ag0 ag0Var = new ag0(context, i, xk.b, aveVar);
        ag0Var.a();
        bai.a(ag0Var);
        ag0Var.setOnClickListener(new t20((byte) 11));
        this.c.addView(ag0Var, f2i.d(-2, -2.0f, 49, 0.0f, (pm.m / pm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new jx4(this, (byte) 15));
        B0(172800);
        A0(0L);
    }

    public static LinearLayout z0(Context context, ave aveVar) {
        LinearLayout j = s98.j(context, 1);
        int M = pm.M(16.0f);
        int i = eve.X5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        j.setBackground(Z);
        fwe.j(j, Z, M2, null, aveVar);
        return j;
    }

    public final void A0(long j) {
        int i;
        this.v1 = j;
        boolean z = false;
        this.x1 = 0;
        long j2 = this.p1;
        byte b = 2;
        if (j > j2) {
            this.x1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        if (j > 0 && j < this.o1) {
            this.x1 = i | 1;
        }
        if (j > 0 && j <= j2 && c.F(this.a).C() < j) {
            this.x1 |= 4;
        }
        fwe.X(this.q1, this.x1 == 0 ? eve.A6 : eve.k7, this.K0);
        double d = (j / 1.0E9d) * rd7.w1(this.a).r4.k.i;
        TextView textView = this.r1;
        vj0.h();
        textView.setText(vj0.f((long) (d * 100.0d), "USD", 2, false));
        xk xkVar = xk.b;
        String str = this.n1;
        x76 x76Var = this.s1;
        x76Var.setOnClickListener(null);
        int i2 = this.x1;
        if ((i2 & 2) != 0) {
            x76Var.setText(pm.X2(md6.a0(null, null, 2131749456, wk.j(this.p1, xkVar).o(2).d(), str)));
        } else if ((i2 & 1) != 0) {
            x76Var.setText(pm.X2(md6.a0(null, null, 2131749454, wk.j(this.o1, xkVar).p().d(), str)));
        } else if ((i2 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.J2(md6.M0(2131749450, null), true, pm.M(2.6666667f), pm.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(eve.u0(eve.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            x76Var.setText(spannableStringBuilder);
            x76Var.setOnClickListener(new yw7(this, b));
        } else {
            x76Var.setText(pm.X2(md6.a0(null, null, 2131749455, str)));
        }
        fwe.X(x76Var, this.x1 == 0 ? eve.s6 : eve.k7, this.K0);
        this.u1.i(md6.a0(null, null, 2131749470, wk.j(j, xkVar).b()), true, true);
        if (j > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        qm8.t(this.u1.animate(), z ? 1.0f : 0.6f, 180L);
    }

    public final void B0(int i) {
        this.w1 = i;
        String G = md6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrows_select).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new zw7(this, (byte) 0), 50L);
    }
}
