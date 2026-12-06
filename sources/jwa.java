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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jwa extends jhc {
    public gwa e;
    public iwa f;
    public iwa[] h;
    public String[] n;
    public String r;
    public byte s;
    public final Runnable w;
    public boolean x;
    public LinearLayout y;

    public jwa(String str) {
        this.h = new iwa[0];
        this.n = new String[0];
        this.w = new fwa(this, (byte) 0);
        this.r = str;
    }

    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        LinearLayout linearLayout = this.y;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(ul.M(21.0f), ul.M(16.0f), ul.M(21.0f), ul.M(13.0f));
            FrameLayout d0 = d0(R.drawable.speech_row_lock, fg6.M0(2131744919, null), fg6.M0(2131744920, null));
            LinearLayout linearLayout2 = (LinearLayout) d0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = svb.q6;
            int w0 = svb.w0(i, getResourceProvider());
            textView.setTextColor(w0);
            SpannableStringBuilder append = new SpannableStringBuilder(fg6.M0(2131744913, null)).append((CharSequence) " >");
            ro2 ro2Var = new ro2(R.drawable.msg_arrowright, 0);
            ro2Var.a(i);
            ro2Var.c(ul.M(16.0f));
            ro2Var.F = ul.M(10.0f);
            ro2Var.r = -ul.M(4.5f);
            ro2Var.s = ul.M(1.0f);
            append.setSpan(ro2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(ul.M(6.75f), ul.M(3.0f), ul.M(5.0f), ul.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(ul.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(svb.r1(0.14f, w0)), null, gradientDrawable));
            textView.setOnClickListener(new hwa(this, b));
            linearLayout2.addView(textView, n0f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(R.drawable.speech_row_mic, fg6.M0(2131744900, null), fg6.M0(2131744921, null)));
            linearLayout.addView(d0(R.drawable.speech_row_captions, fg6.M0(2131744934, null), fg6.M0(2131744922, null)), n0f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, n0f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(svb.w0(svb.d6, getResourceProvider()));
            this.y = linearLayout;
        }
        arrayList.add(yfc.j(12, linearLayout));
        arrayList.add(yfc.D(null));
        yfc i2 = yfc.i(6, fg6.M0(2131744908, null));
        i2.M(qh7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(yfc.D(fg6.M0(2131744907, null)));
        hhcVar.V();
        arrayList.add(yfc.u(2, fg6.M0(2131744916, null)));
        iwa iwaVar = this.f;
        if (iwaVar != null) {
            arrayList.add(yfc.j(1, iwaVar));
        }
        int i3 = 0;
        while (true) {
            iwa[] iwaVarArr = this.h;
            if (i3 >= iwaVarArr.length) {
                break;
            }
            iwa iwaVar2 = iwaVarArr[i3];
            if (iwaVar2 != null) {
                arrayList.add(yfc.j(i3 + 100, iwaVar2));
            }
            i3++;
        }
        boolean z = j21.a;
        this.x = DictationAsr.m();
        iwa[] iwaVarArr2 = this.h;
        if (iwaVarArr2.length > 0 && iwaVarArr2[iwaVarArr2.length - 1] != null) {
            iwa iwaVar3 = iwaVarArr2[iwaVarArr2.length - 1];
            if (!iwaVar3.f) {
                iwaVar3.f = true;
                iwaVar3.requestLayout();
                iwaVar3.invalidate();
            }
        }
        if (this.x) {
            yfc e = yfc.e(4, fg6.M0(2131744933, null));
            e.s = true;
            arrayList.add(e);
        }
        yfc e2 = yfc.e(5, fg6.M0(2131744932, null));
        e2.s = true;
        arrayList.add(e2);
        hhcVar.U();
        arrayList.add(yfc.D(null));
        boolean G = DictationAsr.G(this.currentAccount);
        hhcVar.V();
        arrayList.add(yfc.u(3, fg6.M0(2131744877, null)));
        yfc y = yfc.y(10, fg6.M0(2131744875, null));
        y.M(G);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(fg6.M0(2131744879, null)).append((CharSequence) "  *");
        vr8 vr8Var = xr8.d().f;
        if (vr8Var != null) {
            im imVar = new im(ul.M(18.0f), ul.M(18.0f), vr8Var);
            imVar.setBounds(0, 0, ul.M(18.0f), ul.M(18.0f));
            append2.setSpan(new ImageSpan(imVar, 2), append2.length() - 1, append2.length(), 33);
        }
        yfc y2 = yfc.y(11, append2);
        y2.M(!G);
        arrayList.add(y2);
        hhcVar.U();
        arrayList.add(yfc.D(fg6.M0(2131744876, null)));
        yfc i4 = yfc.i(8, "Show Detected Languages");
        i4.M(DictationAsr.L());
        arrayList.add(i4);
        arrayList.add(yfc.D(null));
        yfc i5 = yfc.i(13, fg6.M0(2131744902, null));
        i5.M(DictationAsr.K());
        arrayList.add(i5);
        arrayList.add(yfc.D(fg6.M0(2131744901, null)));
        i0();
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131744903, null);
    }

    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        boolean z;
        int i = yfcVar.d;
        byte b = 1;
        if (i != 4) {
            byte b2 = 6;
            if (i == 5) {
                int i2 = 0;
                while (i2 < 4) {
                    if (uic.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        gk7 a0 = gk7.a0(i2);
                        a0.a.b(new od7(a0, new ua(b2, this, z2), (byte) 20));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                qh7.e1().edit().putBoolean("asr_live_text", !qh7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                qh7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.L()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !uic.h(this.currentAccount).p()) {
                    z31 J = h41.b0(this).J(R.raw.star_premium_2, ul.U2(fg6.M0(2131744878, null)), fg6.M0(2131743157, null), 2750, false, new fwa(this, b));
                    d31 d31Var = J.e;
                    if (d31Var instanceof g31) {
                        ((g31) d31Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.G(this.currentAccount)) {
                    return;
                }
                if (uic.h(this.currentAccount).p()) {
                    qh7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (uic.h(i3).o()) {
                        yt7.f(i3).k(yt7.G1, new Object[0]);
                    }
                }
            } else {
                boolean K = DictationAsr.K();
                boolean z3 = !K;
                if (z3 != DictationAsr.K()) {
                    qh7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                    if (!K && DictationAsr.m()) {
                        DictationAsr.x(true);
                    }
                    if (K) {
                        for (so3 so3Var : DictationAsr.W()) {
                            synchronized (so3Var) {
                                DictationAsr.f0(so3Var);
                            }
                        }
                    }
                }
            }
        } else {
            DictationAsr.r();
        }
        this.a.h3.O(true);
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        iwa iwaVar = new iwa(context, null, fg6.M0(2131744935, null), false, true);
        this.f = iwaVar;
        iwaVar.setOnClickListener(new hwa(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.j(this.w);
        wp3.k();
        f0();
        g0();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = svb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(svb.w0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, n0f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(svb.w0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        db6 db6Var = new db6(parentActivity, getResourceProvider());
        db6Var.setTextSize(1, 14.0f);
        db6Var.setTextColor(svb.w0(svb.B6, getResourceProvider()));
        db6Var.setLineSpacing(ul.M(1.5f), 1.0f);
        db6Var.setText(str2);
        linearLayout.addView(db6Var, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, n0f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void e0(Context context) {
        String[] P = DictationAsr.P();
        this.n = P;
        this.h = new iwa[P.length];
        int i = 0;
        while (i < P.length) {
            boolean z = i == 0 || DictationAsr.V(P[i + (-1)]) != DictationAsr.V(P[i]);
            boolean z2 = i < P.length - 1;
            String t = ip3.t(P[i]);
            iwa[] iwaVarArr = this.h;
            String str = P[i];
            Context context2 = context;
            iwa iwaVar = new iwa(context2, str, t != null ? t : str, z, z2);
            iwaVarArr[i] = iwaVar;
            iwaVar.l0 = new b4a((Object) this, (Object) iwaVar, (byte) 26);
            iwaVar.m0 = new fwa(this, (byte) 2);
            iwaVar.setOnClickListener(new x39(this, iwaVar, (byte) 15));
            i++;
            context = context2;
        }
    }

    public final void f0() {
        int i;
        int H1;
        if (this.r == null || this.a == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            String[] strArr = this.n;
            if (i2 >= strArr.length) {
                i2 = -1;
                break;
            } else if (op3.g(strArr[i2], this.r)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || (H1 = this.a.H1((i = i2 + 100))) < 0) {
            return;
        }
        this.r = null;
        boolean z = this.a.getLayoutManager() instanceof l96;
        ya yaVar = this.a;
        if (z) {
            ((l96) yaVar.getLayoutManager()).g1(H1, ul.M(120.0f));
        } else {
            yaVar.z0(H1);
        }
        ul.f3(new ej7(this, i, (byte) 22), 200L);
    }

    public final void g0() {
        ya yaVar;
        int H1;
        byte b = this.s;
        if (b == 0 || (yaVar = this.a) == null || (H1 = yaVar.H1(b)) < 0) {
            return;
        }
        this.s = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof l96;
        ya yaVar2 = this.a;
        if (z) {
            ((l96) yaVar2.getLayoutManager()).g1(H1, ul.M(120.0f));
        } else {
            yaVar2.z0(H1);
        }
        ul.f3(new nx1(this, b, (byte) 6), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gwa, nvb] */
    @Override // org.telegram.ui.ActionBar.e
    public final nvb getResourceProvider() {
        gwa gwaVar = this.e;
        if (gwaVar != null) {
            return gwaVar;
        }
        final nvb resourceProvider = super.getResourceProvider();
        ?? r1 = new nvb() { // from class: gwa
            @Override // nvb
            public final boolean b() {
                return svb.I.o();
            }

            @Override // nvb
            public final void c(float f, float f2, int i, int i2) {
                svb.q(f, f2, i, i2);
            }

            @Override // nvb
            public final ColorFilter d() {
                return svb.v3;
            }

            @Override // nvb
            public final Paint e(String str) {
                return svb.U0(str);
            }

            @Override // nvb
            public final boolean f() {
                return fma.C0;
            }

            @Override // nvb
            public final int g(int i) {
                return j(i);
            }

            @Override // nvb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // nvb
            public final boolean h() {
                return false;
            }

            @Override // nvb
            public final int j(int i) {
                jwa jwaVar = jwa.this;
                boolean h0 = jwaVar.h0();
                nvb nvbVar = resourceProvider;
                return (h0 && i == svb.N6) ? svb.w0(svb.Di, nvbVar) : (jwaVar.h0() && i == svb.L6) ? qo2.f(0.28f, svb.w0(svb.Di, nvbVar), -1) : svb.w0(i, nvbVar);
            }

            @Override // nvb
            public final int l(int i) {
                return j(i);
            }

            @Override // nvb
            public final nvb i() {
                return this;
            }

            @Override // nvb
            public final void k(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    public final boolean h0() {
        return ul.B(svb.w0(svb.d6, super.getResourceProvider())) < 0.5f;
    }

    public final void i0() {
        iwa iwaVar = this.f;
        if (iwaVar != null) {
            iwaVar.e();
        }
        for (iwa iwaVar2 : this.h) {
            if (iwaVar2 != null) {
                iwaVar2.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.e0(this.w);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public jwa() {
        this.h = new iwa[0];
        this.n = new String[0];
        this.w = new fwa(this, (byte) 0);
    }
}
