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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oua extends nfc {
    public lua e;
    public nua f;
    public nua[] h;
    public String[] n;
    public String r;
    public final Runnable s;
    public boolean w;
    public LinearLayout x;

    public oua(String str) {
        this.h = new nua[0];
        this.n = new String[0];
        this.s = new kua(this, (byte) 0);
        this.r = str;
    }

    @Override // nfc
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        LinearLayout linearLayout = this.x;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(ol.M(21.0f), ol.M(16.0f), ol.M(21.0f), ol.M(13.0f));
            FrameLayout d0 = d0(R.drawable.speech_row_lock, pf6.M0(2131744961, null), pf6.M0(2131744962, null));
            LinearLayout linearLayout2 = (LinearLayout) d0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = xtb.q6;
            int v0 = xtb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(pf6.M0(2131744955, null)).append((CharSequence) " >");
            mo2 mo2Var = new mo2(R.drawable.msg_arrowright, 0);
            mo2Var.a(i);
            mo2Var.c(ol.M(16.0f));
            mo2Var.F = ol.M(10.0f);
            mo2Var.r = -ol.M(4.5f);
            mo2Var.s = ol.M(1.0f);
            append.setSpan(mo2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(ol.M(6.75f), ol.M(3.0f), ol.M(5.0f), ol.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(ol.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(xtb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new mua(this, b));
            linearLayout2.addView(textView, tye.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(R.drawable.speech_row_mic, pf6.M0(2131744944, null), pf6.M0(2131744963, null)));
            linearLayout.addView(d0(R.drawable.speech_row_captions, pf6.M0(2131744976, null), pf6.M0(2131744964, null)), tye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, tye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(xtb.v0(xtb.d6, getResourceProvider()));
            this.x = linearLayout;
        }
        arrayList.add(cec.j(12, linearLayout));
        arrayList.add(cec.D(null));
        cec i2 = cec.i(6, pf6.M0(2131744950, null));
        i2.M(zg7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(cec.D(pf6.M0(2131744949, null)));
        lfcVar.V();
        cq1.o(2131744958, null, arrayList);
        nua nuaVar = this.f;
        if (nuaVar != null) {
            arrayList.add(cec.j(1, nuaVar));
        }
        int i3 = 0;
        while (true) {
            nua[] nuaVarArr = this.h;
            if (i3 >= nuaVarArr.length) {
                break;
            }
            nua nuaVar2 = nuaVarArr[i3];
            if (nuaVar2 != null) {
                arrayList.add(cec.j(i3 + 100, nuaVar2));
            }
            i3++;
        }
        boolean z = d21.a;
        this.w = DictationAsr.l();
        nua[] nuaVarArr2 = this.h;
        if (nuaVarArr2.length > 0 && nuaVarArr2[nuaVarArr2.length - 1] != null) {
            nua nuaVar3 = nuaVarArr2[nuaVarArr2.length - 1];
            if (!nuaVar3.f) {
                nuaVar3.f = true;
                nuaVar3.requestLayout();
                nuaVar3.invalidate();
            }
        }
        if (this.w) {
            cec e = cec.e(4, pf6.M0(2131744975, null));
            e.s = true;
            arrayList.add(e);
        }
        cec e2 = cec.e(5, pf6.M0(2131744974, null));
        e2.s = true;
        arrayList.add(e2);
        lfcVar.U();
        arrayList.add(cec.D(null));
        boolean E = DictationAsr.E(this.currentAccount);
        lfcVar.V();
        arrayList.add(cec.v(pf6.M0(2131744921, null)));
        cec y = cec.y(10, pf6.M0(2131744919, null));
        y.M(E);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(pf6.M0(2131744923, null)).append((CharSequence) "  *");
        fq8 fq8Var = hq8.d().f;
        if (fq8Var != null) {
            cm cmVar = new cm(ol.M(18.0f), ol.M(18.0f), fq8Var);
            cmVar.setBounds(0, 0, ol.M(18.0f), ol.M(18.0f));
            append2.setSpan(new ImageSpan(cmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        cec y2 = cec.y(11, append2);
        y2.M(!E);
        arrayList.add(y2);
        lfcVar.U();
        arrayList.add(cec.D(pf6.M0(2131744920, null)));
        cec i4 = cec.i(8, "Show Detected Languages");
        i4.M(DictationAsr.H());
        arrayList.add(i4);
        arrayList.add(cec.D(null));
        h0();
    }

    @Override // nfc
    public final CharSequence a0() {
        return pf6.M0(2131744945, null);
    }

    @Override // nfc
    public final void b0(cec cecVar, View view) {
        boolean z;
        int i = cecVar.d;
        byte b = 1;
        if (i != 4) {
            byte b2 = 6;
            if (i == 5) {
                int i2 = 0;
                while (i2 < 4) {
                    if (ygc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        pj7 a0 = pj7.a0(i2);
                        a0.a.c(new wc7(a0, new sa(b2, this, z2), (byte) 16));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                zg7.e1().edit().putBoolean("asr_live_text", !zg7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i != 8) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !ygc.h(this.currentAccount).p()) {
                    t31 J = b41.b0(this).J(R.raw.star_premium_2, ol.T2(pf6.M0(2131744922, null)), pf6.M0(2131743201, null), 2750, false, new kua(this, b));
                    x21 x21Var = J.e;
                    if (x21Var instanceof a31) {
                        ((a31) x21Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.E(this.currentAccount)) {
                    return;
                }
                if (ygc.h(this.currentAccount).p()) {
                    zg7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (ygc.h(i3).o()) {
                        es7.f(i3).k(es7.E1, new Object[0]);
                    }
                }
            } else {
                zg7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.H()).apply();
            }
        } else {
            DictationAsr.q();
        }
        this.a.g3.O(true);
    }

    @Override // nfc
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override // nfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        nua nuaVar = new nua(context, null, pf6.M0(2131744977, null), false, true);
        this.f = nuaVar;
        nuaVar.setOnClickListener(new mua(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.s);
        qp3.j();
        f0();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = xtb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(xtb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, tye.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(xtb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        na6 na6Var = new na6(parentActivity, getResourceProvider());
        na6Var.setTextSize(1, 14.0f);
        na6Var.setTextColor(xtb.v0(xtb.B6, getResourceProvider()));
        na6Var.setLineSpacing(ol.M(1.5f), 1.0f);
        na6Var.setText(str2);
        linearLayout.addView(na6Var, tye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, tye.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void e0(Context context) {
        String[] L = DictationAsr.L();
        this.n = L;
        this.h = new nua[L.length];
        int i = 0;
        while (i < L.length) {
            boolean z = i == 0 || DictationAsr.R(L[i + (-1)]) != DictationAsr.R(L[i]);
            boolean z2 = i < L.length - 1;
            String t = cp3.t(L[i]);
            nua[] nuaVarArr = this.h;
            String str = L[i];
            Context context2 = context;
            nua nuaVar = new nua(context2, str, t != null ? t : str, z, z2);
            nuaVarArr[i] = nuaVar;
            nuaVar.l0 = new kca((Object) this, (Object) nuaVar, (byte) 15);
            nuaVar.m0 = new kua(this, (byte) 2);
            nuaVar.setOnClickListener(new w29(this, nuaVar, (byte) 14));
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
            } else if (ip3.f(strArr[i2], this.r)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || (H1 = this.a.H1((i = i2 + 100))) < 0) {
            return;
        }
        this.r = null;
        boolean z = this.a.getLayoutManager() instanceof v86;
        wa waVar = this.a;
        if (z) {
            ((v86) waVar.getLayoutManager()).g1(H1, ol.M(120.0f));
        } else {
            waVar.z0(H1);
        }
        ol.e3(new ni7(this, i, (byte) 19), 200L);
    }

    public final boolean g0() {
        return ol.B(xtb.v0(xtb.d6, super.getResourceProvider())) < 0.5f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [lua, stb] */
    @Override // org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
        lua luaVar = this.e;
        if (luaVar != null) {
            return luaVar;
        }
        final stb resourceProvider = super.getResourceProvider();
        ?? r1 = new stb() { // from class: lua
            @Override // stb
            public final boolean b() {
                return xtb.I.o();
            }

            @Override // stb
            public final void c(float f, float f2, int i, int i2) {
                xtb.q(f, f2, i, i2);
            }

            @Override // stb
            public final ColorFilter d() {
                return xtb.v3;
            }

            @Override // stb
            public final Paint e(String str) {
                return xtb.T0(str);
            }

            @Override // stb
            public final boolean f() {
                return mka.C0;
            }

            @Override // stb
            public final int g(int i) {
                return i(i);
            }

            @Override // stb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // stb
            public final boolean h() {
                return false;
            }

            @Override // stb
            public final int i(int i) {
                oua ouaVar = oua.this;
                boolean g0 = ouaVar.g0();
                stb stbVar = resourceProvider;
                return (g0 && i == xtb.N6) ? xtb.v0(xtb.Fi, stbVar) : (ouaVar.g0() && i == xtb.L6) ? lo2.f(0.28f, xtb.v0(xtb.Fi, stbVar), -1) : xtb.v0(i, stbVar);
            }

            @Override // stb
            public final int k(int i) {
                return i(i);
            }

            @Override // stb
            public final void j(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    public final void h0() {
        nua nuaVar = this.f;
        if (nuaVar != null) {
            nuaVar.e();
        }
        for (nua nuaVar2 : this.h) {
            if (nuaVar2 != null) {
                nuaVar2.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.a0(this.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public oua() {
        this.h = new nua[0];
        this.n = new String[0];
        this.s = new kua(this, (byte) 0);
    }
}
