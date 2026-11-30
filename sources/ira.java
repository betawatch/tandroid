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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ira extends ecc {
    public fra e;
    public hra f;
    public hra[] h = new hra[0];
    public String[] n = new String[0];
    public final era r = new era(this, 0);
    public boolean s;
    public LinearLayout w;

    @Override // ecc
    public final void X(ArrayList arrayList, ccc cccVar) {
        LinearLayout linearLayout = this.w;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(gl.M(21.0f), gl.M(16.0f), gl.M(21.0f), gl.M(13.0f));
            FrameLayout b0 = b0(R.drawable.speech_row_lock, sc6.M0(2131744966, null), sc6.M0(2131744967, null));
            LinearLayout linearLayout2 = (LinearLayout) b0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = pqb.q6;
            int v0 = pqb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(sc6.M0(2131744960, null)).append((CharSequence) " >");
            fn2 fn2Var = new fn2(R.drawable.msg_arrowright, 0);
            fn2Var.a(i);
            fn2Var.c(gl.M(16.0f));
            fn2Var.F = gl.M(10.0f);
            fn2Var.r = -gl.M(4.5f);
            fn2Var.s = gl.M(1.0f);
            append.setSpan(fn2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(gl.M(6.75f), gl.M(3.0f), gl.M(5.0f), gl.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(gl.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(pqb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new gra(this, b));
            linearLayout2.addView(textView, que.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(b0(R.drawable.speech_row_mic, sc6.M0(2131744949, null), sc6.M0(2131744968, null)));
            linearLayout.addView(b0(R.drawable.speech_row_captions, sc6.M0(2131744981, null), sc6.M0(2131744969, null)), que.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(b0, que.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(pqb.v0(pqb.d6, getResourceProvider()));
            this.w = linearLayout;
        }
        arrayList.add(tac.j(12, linearLayout));
        arrayList.add(tac.C(null));
        tac i2 = tac.i(6, sc6.M0(2131744955, null));
        i2.L(ce7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(tac.C(sc6.M0(2131744954, null)));
        cccVar.V();
        dp1.o(2131744963, null, arrayList);
        hra hraVar = this.f;
        if (hraVar != null) {
            arrayList.add(tac.j(1, hraVar));
        }
        int i3 = 0;
        while (true) {
            hra[] hraVarArr = this.h;
            if (i3 >= hraVarArr.length) {
                break;
            }
            hra hraVar2 = hraVarArr[i3];
            if (hraVar2 != null) {
                arrayList.add(tac.j(i3 + 100, hraVar2));
            }
            i3++;
        }
        boolean l = DictationAsr.l();
        this.s = l;
        hra[] hraVarArr2 = this.h;
        if (hraVarArr2.length > 0 && hraVarArr2[hraVarArr2.length - 1] != null) {
            hra hraVar3 = hraVarArr2[hraVarArr2.length - 1];
            if (hraVar3.f != l) {
                hraVar3.f = l;
                hraVar3.requestLayout();
                hraVar3.invalidate();
            }
        }
        if (this.s) {
            tac e = tac.e(4, sc6.M0(2131744980, null));
            e.s = true;
            arrayList.add(e);
        }
        cccVar.U();
        arrayList.add(tac.C(null));
        boolean C = DictationAsr.C(this.currentAccount);
        cccVar.V();
        arrayList.add(tac.u(sc6.M0(2131744927, null)));
        tac x = tac.x(10, sc6.M0(2131744925, null));
        x.L(C);
        arrayList.add(x);
        SpannableStringBuilder append2 = new SpannableStringBuilder(sc6.M0(2131744929, null)).append((CharSequence) "  *");
        cn8 cn8Var = en8.d().f;
        if (cn8Var != null) {
            ul ulVar = new ul(gl.M(18.0f), gl.M(18.0f), cn8Var);
            ulVar.setBounds(0, 0, gl.M(18.0f), gl.M(18.0f));
            append2.setSpan(new ImageSpan(ulVar, 2), append2.length() - 1, append2.length(), 33);
        }
        tac x2 = tac.x(11, append2);
        x2.L(!C);
        arrayList.add(x2);
        cccVar.U();
        arrayList.add(tac.C(sc6.M0(2131744926, null)));
        boolean z = g11.a;
        tac i4 = tac.i(8, "Show Detected Languages");
        i4.L(DictationAsr.E());
        arrayList.add(i4);
        arrayList.add(tac.C(null));
        e0();
    }

    @Override // ecc
    public final CharSequence Y() {
        return sc6.M0(2131744950, null);
    }

    @Override // ecc
    public final void Z(tac tacVar, View view) {
        boolean z;
        int i = tacVar.d;
        byte b = 1;
        if (i != 4) {
            byte b2 = 6;
            if (i == 5) {
                int i2 = 0;
                while (i2 < 4) {
                    if (pdc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        rg7 a0 = rg7.a0(i2);
                        a0.a.c(new aa7(a0, new ra(b2, this, z2), (byte) 15));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                ce7.e1().edit().putBoolean("asr_live_text", !ce7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i != 8) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !pdc.h(this.currentAccount).p()) {
                    w21 J = e31.b0(this).J(R.raw.star_premium_2, gl.T2(sc6.M0(2131744928, null)), sc6.M0(2131743207, null), 2750, false, new era(this, b));
                    a21 a21Var = J.e;
                    if (a21Var instanceof d21) {
                        ((d21) a21Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.C(this.currentAccount)) {
                    return;
                }
                if (pdc.h(this.currentAccount).p()) {
                    ce7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (pdc.h(i3).o()) {
                        ep7.f(i3).k(ep7.E1, new Object[0]);
                    }
                }
            } else {
                ce7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.E()).apply();
            }
        } else {
            DictationAsr.q();
        }
        this.a.g3.O(true);
    }

    @Override // ecc
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    public final FrameLayout b0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = pqb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(pqb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, que.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(pqb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        s76 s76Var = new s76(parentActivity, getResourceProvider());
        s76Var.setTextSize(1, 14.0f);
        s76Var.setTextColor(pqb.v0(pqb.B6, getResourceProvider()));
        s76Var.setLineSpacing(gl.M(1.5f), 1.0f);
        s76Var.setText(str2);
        linearLayout.addView(s76Var, que.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, que.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void c0(Context context) {
        String[] I = DictationAsr.I();
        this.n = I;
        this.h = new hra[I.length];
        int i = 0;
        while (i < I.length) {
            boolean z = i == 0 || DictationAsr.N(I[i + (-1)]) != DictationAsr.N(I[i]);
            boolean z2 = i < I.length - 1;
            String t = ln3.t(I[i]);
            hra[] hraVarArr = this.h;
            String str = I[i];
            Context context2 = context;
            hra hraVar = new hra(context2, str, t != null ? t : str, z, z2);
            hraVarArr[i] = hraVar;
            hraVar.i0 = new x9a((Object) this, (Object) hraVar, (byte) 12);
            hraVar.setOnClickListener(new sz8(this, hraVar, (byte) 13));
            i++;
            context = context2;
        }
    }

    @Override // ecc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        hra hraVar = new hra(context, null, sc6.M0(2131744982, null), false, true);
        this.f = hraVar;
        hraVar.setOnClickListener(new gra(this, (byte) 0));
        c0(context);
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.r);
        ao3.j();
        return this.fragmentView;
    }

    public final boolean d0() {
        return gl.B(pqb.v0(pqb.d6, super.getResourceProvider())) < 0.5f;
    }

    public final void e0() {
        hra hraVar = this.f;
        if (hraVar != null) {
            hraVar.e();
        }
        for (hra hraVar2 : this.h) {
            if (hraVar2 != null) {
                hraVar2.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [fra, kqb] */
    @Override // org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        fra fraVar = this.e;
        if (fraVar != null) {
            return fraVar;
        }
        final kqb resourceProvider = super.getResourceProvider();
        ?? r1 = new kqb() { // from class: fra
            @Override // kqb
            public final boolean a() {
                return pqb.I.o();
            }

            @Override // kqb
            public final void b(float f, float f2, int i, int i2) {
                pqb.q(f, f2, i, i2);
            }

            @Override // kqb
            public final ColorFilter c() {
                return pqb.v3;
            }

            @Override // kqb
            public final Paint d(String str) {
                return pqb.T0(str);
            }

            @Override // kqb
            public final boolean e() {
                return kha.D0;
            }

            @Override // kqb
            public final int f(int i) {
                return h(i);
            }

            @Override // kqb
            public final boolean g() {
                return false;
            }

            @Override // kqb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // kqb
            public final int h(int i) {
                ira iraVar = ira.this;
                boolean d0 = iraVar.d0();
                kqb kqbVar = resourceProvider;
                return (d0 && i == pqb.N6) ? pqb.v0(pqb.Fi, kqbVar) : (iraVar.d0() && i == pqb.L6) ? en2.f(0.28f, pqb.v0(pqb.Fi, kqbVar), -1) : pqb.v0(i, kqbVar);
            }

            @Override // kqb
            public final int j(int i) {
                return h(i);
            }

            @Override // kqb
            public final void i(int i, int i2) {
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
        DictationAsr.V(this.r);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
