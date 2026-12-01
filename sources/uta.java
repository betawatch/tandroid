// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uta extends qec {
    public rta e;
    public tta f;
    public tta[] h = new tta[0];
    public String[] n = new String[0];
    public final qta r = new qta(this, 0);
    public boolean s;
    public LinearLayout w;

    @Override // qec
    public final void Y(ArrayList arrayList, oec oecVar) {
        LinearLayout linearLayout = this.w;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(gl.M(21.0f), gl.M(16.0f), gl.M(21.0f), gl.M(13.0f));
            FrameLayout c0 = c0(R.drawable.speech_row_lock, ve6.M0(2131744966, null), ve6.M0(2131744967, null));
            LinearLayout linearLayout2 = (LinearLayout) c0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = ctb.q6;
            int v0 = ctb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(ve6.M0(2131744960, null)).append((CharSequence) " >");
            zn2 zn2Var = new zn2(R.drawable.msg_arrowright, 0);
            zn2Var.a(i);
            zn2Var.c(gl.M(16.0f));
            zn2Var.F = gl.M(10.0f);
            zn2Var.r = -gl.M(4.5f);
            zn2Var.s = gl.M(1.0f);
            append.setSpan(zn2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(gl.M(6.75f), gl.M(3.0f), gl.M(5.0f), gl.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(gl.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(ctb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new sta(this, b));
            linearLayout2.addView(textView, uxe.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(c0(R.drawable.speech_row_mic, ve6.M0(2131744949, null), ve6.M0(2131744968, null)));
            linearLayout.addView(c0(R.drawable.speech_row_captions, ve6.M0(2131744981, null), ve6.M0(2131744969, null)), uxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(c0, uxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(ctb.v0(ctb.d6, getResourceProvider()));
            this.w = linearLayout;
        }
        arrayList.add(fdc.j(12, linearLayout));
        arrayList.add(fdc.D(null));
        fdc i2 = fdc.i(6, ve6.M0(2131744955, null));
        i2.M(fg7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(fdc.D(ve6.M0(2131744954, null)));
        oecVar.V();
        pp1.o(2131744963, null, arrayList);
        tta ttaVar = this.f;
        if (ttaVar != null) {
            arrayList.add(fdc.j(1, ttaVar));
        }
        int i3 = 0;
        while (true) {
            tta[] ttaVarArr = this.h;
            if (i3 >= ttaVarArr.length) {
                break;
            }
            tta ttaVar2 = ttaVarArr[i3];
            if (ttaVar2 != null) {
                arrayList.add(fdc.j(i3 + 100, ttaVar2));
            }
            i3++;
        }
        boolean l = DictationAsr.l();
        this.s = l;
        tta[] ttaVarArr2 = this.h;
        if (ttaVarArr2.length > 0 && ttaVarArr2[ttaVarArr2.length - 1] != null) {
            tta ttaVar3 = ttaVarArr2[ttaVarArr2.length - 1];
            if (ttaVar3.f != l) {
                ttaVar3.f = l;
                ttaVar3.requestLayout();
                ttaVar3.invalidate();
            }
        }
        if (this.s) {
            fdc e = fdc.e(4, ve6.M0(2131744980, null));
            e.s = true;
            arrayList.add(e);
        }
        oecVar.U();
        arrayList.add(fdc.D(null));
        boolean C = DictationAsr.C(this.currentAccount);
        oecVar.V();
        arrayList.add(fdc.v(ve6.M0(2131744927, null)));
        fdc y = fdc.y(10, ve6.M0(2131744925, null));
        y.M(C);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(ve6.M0(2131744929, null)).append((CharSequence) "  *");
        pp8 pp8Var = rp8.d().f;
        if (pp8Var != null) {
            ul ulVar = new ul(gl.M(18.0f), gl.M(18.0f), pp8Var);
            ulVar.setBounds(0, 0, gl.M(18.0f), gl.M(18.0f));
            append2.setSpan(new ImageSpan(ulVar, 2), append2.length() - 1, append2.length(), 33);
        }
        fdc y2 = fdc.y(11, append2);
        y2.M(!C);
        arrayList.add(y2);
        oecVar.U();
        arrayList.add(fdc.D(ve6.M0(2131744926, null)));
        boolean z = r11.a;
        fdc i4 = fdc.i(8, "Show Detected Languages");
        i4.M(DictationAsr.E());
        arrayList.add(i4);
        arrayList.add(fdc.D(null));
        f0();
    }

    @Override // qec
    public final CharSequence Z() {
        return ve6.M0(2131744950, null);
    }

    @Override // qec
    public final void a0(fdc fdcVar, View view) {
        boolean z;
        int i = fdcVar.d;
        byte b = 1;
        if (i != 4) {
            byte b2 = 6;
            if (i == 5) {
                int i2 = 0;
                while (i2 < 4) {
                    if (bgc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        vi7 a0 = vi7.a0(i2);
                        a0.a.c(new dc7(a0, new ra(b2, this, z2), (byte) 15));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                fg7.e1().edit().putBoolean("asr_live_text", !fg7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i != 8) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !bgc.h(this.currentAccount).p()) {
                    h31 J = p31.b0(this).J(R.raw.star_premium_2, gl.T2(ve6.M0(2131744928, null)), ve6.M0(2131743207, null), 2750, false, new qta(this, b));
                    l21 l21Var = J.e;
                    if (l21Var instanceof o21) {
                        ((o21) l21Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.C(this.currentAccount)) {
                    return;
                }
                if (bgc.h(this.currentAccount).p()) {
                    fg7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (bgc.h(i3).o()) {
                        nr7.f(i3).k(nr7.E1, new Object[0]);
                    }
                }
            } else {
                fg7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.E()).apply();
            }
        } else {
            DictationAsr.q();
        }
        this.a.g3.O(true);
    }

    @Override // qec
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    public final FrameLayout c0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = ctb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(ctb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, uxe.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(ctb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        t96 t96Var = new t96(parentActivity, getResourceProvider());
        t96Var.setTextSize(1, 14.0f);
        t96Var.setTextColor(ctb.v0(ctb.B6, getResourceProvider()));
        t96Var.setLineSpacing(gl.M(1.5f), 1.0f);
        t96Var.setText(str2);
        linearLayout.addView(t96Var, uxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, uxe.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    @Override // qec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        tta ttaVar = new tta(context, null, ve6.M0(2131744982, null), false, true);
        this.f = ttaVar;
        ttaVar.setOnClickListener(new sta(this, (byte) 0));
        d0(context);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.r);
        xo3.j();
        return this.fragmentView;
    }

    public final void d0(Context context) {
        String[] I = DictationAsr.I();
        this.n = I;
        this.h = new tta[I.length];
        int i = 0;
        while (i < I.length) {
            boolean z = i == 0 || DictationAsr.N(I[i + (-1)]) != DictationAsr.N(I[i]);
            boolean z2 = i < I.length - 1;
            String t = io3.t(I[i]);
            tta[] ttaVarArr = this.h;
            String str = I[i];
            Context context2 = context;
            tta ttaVar = new tta(context2, str, t != null ? t : str, z, z2);
            ttaVarArr[i] = ttaVar;
            ttaVar.i0 = new bca((Object) this, (Object) ttaVar, (byte) 13);
            ttaVar.setOnClickListener(new e29(this, ttaVar, (byte) 14));
            i++;
            context = context2;
        }
    }

    public final boolean e0() {
        return gl.B(ctb.v0(ctb.d6, super.getResourceProvider())) < 0.5f;
    }

    public final void f0() {
        tta ttaVar = this.f;
        if (ttaVar != null) {
            ttaVar.e();
        }
        for (tta ttaVar2 : this.h) {
            if (ttaVar2 != null) {
                ttaVar2.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [rta, ysb] */
    @Override // org.telegram.ui.ActionBar.e
    public final ysb getResourceProvider() {
        rta rtaVar = this.e;
        if (rtaVar != null) {
            return rtaVar;
        }
        final ysb resourceProvider = super.getResourceProvider();
        ?? r1 = new ysb() { // from class: rta
            @Override // ysb
            public final boolean b() {
                return ctb.I.o();
            }

            @Override // ysb
            public final void c(float f, float f2, int i, int i2) {
                ctb.q(f, f2, i, i2);
            }

            @Override // ysb
            public final ColorFilter d() {
                return ctb.v3;
            }

            @Override // ysb
            public final Paint e(String str) {
                return ctb.T0(str);
            }

            @Override // ysb
            public final boolean f() {
                return vja.D0;
            }

            @Override // ysb
            public final int g(int i) {
                return i(i);
            }

            @Override // ysb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // ysb
            public final boolean h() {
                return false;
            }

            @Override // ysb
            public final int i(int i) {
                uta utaVar = uta.this;
                boolean e0 = utaVar.e0();
                ysb ysbVar = resourceProvider;
                return (e0 && i == ctb.N6) ? ctb.v0(ctb.Fi, ysbVar) : (utaVar.e0() && i == ctb.L6) ? yn2.f(0.28f, ctb.v0(ctb.Fi, ysbVar), -1) : ctb.v0(i, ysbVar);
            }

            @Override // ysb
            public final int k(int i) {
                return i(i);
            }

            @Override // ysb
            public final void j(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.W(this.r);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
