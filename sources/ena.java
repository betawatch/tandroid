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
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ena extends lgf {
    public LinearLayout H;
    public bna e;
    public String[] f;
    public dna h;
    public dna[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public ena(String str) {
        this.n = new dna[0];
        this.r = new String[0];
        this.x = new ana(this, (byte) 0);
        this.s = str;
    }

    public static boolean k0(String str, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.equalsIgnoreCase(str) || un3.i(str2, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        dna dnaVar = new dna(context, null, md6.M0(2131744753, null), false, true);
        this.h = dnaVar;
        dnaVar.setOnClickListener(new cna(this, (byte) 0));
        l0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        eo3.l();
        m0();
        n0();
        return this.fragmentView;
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(pm.M(21.0f), pm.M(16.0f), pm.M(21.0f), pm.M(13.0f));
            FrameLayout j0 = j0(R.drawable.speech_row_lock, md6.M0(2131744737, null), md6.M0(2131744738, null));
            LinearLayout linearLayout2 = (LinearLayout) j0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = eve.k6;
            int u0 = eve.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(md6.M0(2131744731, null)).append((CharSequence) " >");
            jm2 jm2Var = new jm2(R.drawable.msg_arrowright, 0);
            jm2Var.a(i2);
            jm2Var.c(pm.M(16.0f));
            jm2Var.I = pm.M(10.0f);
            jm2Var.r = -pm.M(4.5f);
            jm2Var.s = pm.M(1.0f);
            append.setSpan(jm2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(pm.M(6.75f), pm.M(3.0f), pm.M(5.0f), pm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(pm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(eve.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new cna(this, b));
            linearLayout2.addView(textView, f2i.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(j0(R.drawable.speech_row_mic, md6.M0(2131744718, null), md6.M0(2131744739, null)));
            linearLayout.addView(j0(R.drawable.speech_row_captions, md6.M0(2131744752, null), md6.M0(2131744740, null)), f2i.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(j0, f2i.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(eve.u0(eve.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(zef.j(12, linearLayout));
        arrayList.add(zef.E(null));
        zef i3 = zef.i(6, md6.M0(2131744726, null));
        i3.N(rd7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(zef.E(md6.M0(2131744725, null)));
        boolean S = DictationAsr.S(this.currentAccount);
        jgfVar.V();
        arrayList.add(zef.u(3, md6.M0(2131744695, null)));
        zef y = zef.y(10, md6.M0(2131744693, null));
        y.N(S);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(md6.M0(2131744697, null)).append((CharSequence) "  *");
        in8 in8Var = kn8.d().f;
        if (in8Var != null) {
            dn dnVar = new dn(pm.M(18.0f), pm.M(18.0f), in8Var);
            dnVar.setBounds(0, 0, pm.M(18.0f), pm.M(18.0f));
            append2.setSpan(new ImageSpan(dnVar, 2), append2.length() - 1, append2.length(), 33);
        }
        zef y2 = zef.y(11, append2);
        y2.N(!S);
        arrayList.add(y2);
        jgfVar.U();
        arrayList.add(zef.E(md6.M0(2131744694, null)));
        jgfVar.V();
        arrayList.add(zef.u(2, md6.M0(2131744734, null)));
        dna dnaVar = this.h;
        if (dnaVar != null) {
            arrayList.add(zef.j(1, dnaVar));
        }
        while (true) {
            dna[] dnaVarArr = this.n;
            if (i >= dnaVarArr.length) {
                break;
            }
            dna dnaVar2 = dnaVarArr[i];
            if (dnaVar2 != null) {
                arrayList.add(zef.j(i + 100, dnaVar2));
            }
            i++;
        }
        boolean z = i21.a;
        this.y = DictationAsr.s();
        dna[] dnaVarArr2 = this.n;
        if (dnaVarArr2.length > 0 && dnaVarArr2[dnaVarArr2.length - 1] != null) {
            dna dnaVar3 = dnaVarArr2[dnaVarArr2.length - 1];
            if (!dnaVar3.K) {
                dnaVar3.K = true;
                dnaVar3.requestLayout();
                dnaVar3.invalidate();
            }
        }
        if (this.y) {
            zef e = zef.e(4, md6.M0(2131744751, null));
            e.s = true;
            arrayList.add(e);
        }
        zef e2 = zef.e(5, md6.M0(2131744750, null));
        e2.s = true;
        arrayList.add(e2);
        jgfVar.U();
        arrayList.add(zef.E(null));
        zef i4 = zef.i(8, "Show Detected Languages");
        i4.N(DictationAsr.X());
        arrayList.add(i4);
        arrayList.add(zef.E(null));
        zef i5 = zef.i(13, md6.M0(2131744720, null));
        i5.N(DictationAsr.W());
        arrayList.add(i5);
        arrayList.add(zef.E(md6.M0(2131744719, null)));
        r0();
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131744721, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ave, bna] */
    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        bna bnaVar = this.e;
        if (bnaVar != null) {
            return bnaVar;
        }
        final ave resourceProvider = super.getResourceProvider();
        ?? r1 = new ave() { // from class: bna
            @Override // ave
            public final boolean a() {
                return eve.I.o();
            }

            @Override // ave
            public final ColorFilter b() {
                return eve.p3;
            }

            @Override // ave
            public final Paint c(String str) {
                return eve.W0(str);
            }

            @Override // ave
            public final b8a d() {
                return eve.X;
            }

            @Override // ave
            public final boolean e() {
                return yda.B0;
            }

            @Override // ave
            public final int f(int i) {
                return h(i);
            }

            @Override // ave
            public final boolean g() {
                return false;
            }

            @Override // ave
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // ave
            public final int h(int i) {
                ena enaVar = ena.this;
                boolean p0 = enaVar.p0();
                ave aveVar = resourceProvider;
                return (p0 && i == eve.H6) ? eve.u0(eve.xi, aveVar) : (enaVar.p0() && i == eve.F6) ? im2.f(0.28f, eve.u0(eve.xi, aveVar), -1) : eve.u0(i, aveVar);
            }

            @Override // ave
            public final int j(int i) {
                return h(i);
            }

            @Override // ave
            public final void i(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        boolean z;
        int i = zefVar.d;
        byte b = 1;
        if (i != 4) {
            byte b2 = 5;
            if (i == 5) {
                LinkedHashSet linkedHashSet = cof.o;
                rd7.g1().edit().putInt("videoCaptionsEpoch", rd7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                j5b.T = null;
                j5b.U = null;
                cof.o.clear();
                p72.f();
                int i2 = 0;
                while (i2 < 4) {
                    if (yhf.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        hg7 c0 = hg7.c0(i2);
                        c0.a.b(new kd7(c0, new va(this, z2, (byte) 7), b2));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                rd7.g1().edit().putBoolean("asr_live_text", !rd7.g1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                rd7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.X()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !yhf.h(this.currentAccount).p()) {
                    w31 J = d41.b0(this).J(R.raw.star_premium_2, pm.X2(md6.M0(2131744696, null)), md6.M0(2131742910, null), 2750, false, new ana(this, b));
                    c31 c31Var = J.e;
                    if (c31Var instanceof e31) {
                        ((e31) c31Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.S(this.currentAccount)) {
                    return;
                }
                if (yhf.h(this.currentAccount).p()) {
                    rd7.g1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (yhf.h(i3).o()) {
                        jq7.f(i3).k(jq7.G1, new Object[0]);
                    }
                }
            } else {
                boolean W = DictationAsr.W();
                boolean z3 = !W;
                if (z3 != DictationAsr.W()) {
                    rd7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                    if (!W && DictationAsr.s()) {
                        DictationAsr.H(true);
                    }
                    if (W) {
                        for (ym3 ym3Var : DictationAsr.k0()) {
                            synchronized (ym3Var) {
                                DictationAsr.u0(ym3Var);
                            }
                        }
                    }
                }
            }
        } else {
            DictationAsr.A();
        }
        this.a.j3.O(true);
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final FrameLayout j0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = eve.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(eve.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, f2i.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(eve.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        x76 x76Var = new x76(parentActivity, getResourceProvider());
        x76Var.setTextSize(1, 14.0f);
        x76Var.setTextColor(eve.u0(eve.v6, getResourceProvider()));
        x76Var.setLineSpacing(pm.M(1.5f), 1.0f);
        x76Var.setText(str2);
        linearLayout.addView(x76Var, f2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, f2i.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void l0(Context context) {
        String[] b0 = DictationAsr.b0();
        this.f = b0;
        ArrayList arrayList = new ArrayList(b0.length);
        int i = this.currentAccount;
        HashMap hashMap = un3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        un3.d(linkedHashMap, i);
        un3.b(linkedHashMap);
        un3.e(linkedHashMap);
        if (context != null) {
            un3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str = (String) obj;
            int length = b0.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str2 = b0[i3];
                    if (un3.i(str2, str) && !k0(str2, arrayList)) {
                        arrayList.add(str2);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str3 : b0) {
            if (!k0(str3, arrayList)) {
                arrayList.add(str3);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new dna[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            boolean z = i4 < strArr.length - 1;
            String u = on3.u(strArr[i4]);
            dna[] dnaVarArr = this.n;
            String str4 = strArr[i4];
            Context context2 = context;
            dna dnaVar = new dna(context2, str4, u != null ? u : str4, add, z);
            dnaVarArr[i4] = dnaVar;
            dnaVar.z0 = new iy9((Object) this, (Object) dnaVar, (byte) 28);
            dnaVar.A0 = new ana(this, (byte) 2);
            dnaVar.setOnClickListener(new pr8(this, dnaVar, (byte) 15));
            i4++;
            context = context2;
        }
    }

    public final void m0() {
        int i;
        int J1;
        if (this.s == null || this.a == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            String[] strArr = this.r;
            if (i2 >= strArr.length) {
                i2 = -1;
                break;
            } else if (un3.i(strArr[i2], this.s)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || (J1 = this.a.J1((i = i2 + 100))) < 0) {
            return;
        }
        this.s = null;
        boolean z = this.a.getLayoutManager() instanceof h66;
        za zaVar = this.a;
        if (z) {
            ((h66) zaVar.getLayoutManager()).g1(J1, pm.M(120.0f));
        } else {
            zaVar.B0(J1);
        }
        pm.i3(new ff7(this, i, (byte) 23), 200L);
    }

    public final void n0() {
        za zaVar;
        int J1;
        byte b = this.w;
        if (b == 0 || (zaVar = this.a) == null || (J1 = zaVar.J1(b)) < 0) {
            return;
        }
        this.w = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof h66;
        za zaVar2 = this.a;
        if (z) {
            ((h66) zaVar2.getLayoutManager()).g1(J1, pm.M(120.0f));
        } else {
            zaVar2.B0(J1);
        }
        pm.i3(new vv1(this, b, (byte) 6), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        return pm.B(eve.u0(eve.X5, super.getResourceProvider())) < 0.5f;
    }

    public final void r0() {
        dna dnaVar = this.h;
        if (dnaVar != null) {
            dnaVar.f();
        }
        for (dna dnaVar2 : this.n) {
            if (dnaVar2 != null) {
                dnaVar2.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public ena() {
        this.n = new dna[0];
        this.r = new String[0];
        this.x = new ana(this, (byte) 0);
    }
}
