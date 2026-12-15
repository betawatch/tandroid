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
import org.telegram.messenger.beta.R;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mya extends vjc {
    public LinearLayout E;
    public jya e;
    public String[] f;
    public lya h;
    public lya[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public mya(String str) {
        this.n = new lya[0];
        this.r = new String[0];
        this.x = new iya(this, (byte) 0);
        this.s = str;
    }

    public static boolean f0(String str, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.equalsIgnoreCase(str) || fq3.i(str2, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // vjc
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        LinearLayout linearLayout = this.E;
        int i = 0;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(21.0f), bm.M(16.0f), bm.M(21.0f), bm.M(13.0f));
            FrameLayout e0 = e0(R.drawable.speech_row_lock, ii6.M0(2131744880, null), ii6.M0(2131744881, null));
            LinearLayout linearLayout2 = (LinearLayout) e0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = eyb.k6;
            int u0 = eyb.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(ii6.M0(2131744874, null)).append((CharSequence) " >");
            ip2 ip2Var = new ip2(R.drawable.msg_arrowright, 0);
            ip2Var.a(i2);
            ip2Var.c(bm.M(16.0f));
            ip2Var.F = bm.M(10.0f);
            ip2Var.r = -bm.M(4.5f);
            ip2Var.s = bm.M(1.0f);
            append.setSpan(ip2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(bm.M(6.75f), bm.M(3.0f), bm.M(5.0f), bm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(bm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(eyb.p1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new kya(this, b));
            linearLayout2.addView(textView, j3f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(e0(R.drawable.speech_row_mic, ii6.M0(2131744861, null), ii6.M0(2131744882, null)));
            linearLayout.addView(e0(R.drawable.speech_row_captions, ii6.M0(2131744895, null), ii6.M0(2131744883, null)), j3f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(e0, j3f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(eyb.u0(eyb.X5, getResourceProvider()));
            this.E = linearLayout;
        }
        arrayList.add(iic.j(12, linearLayout));
        arrayList.add(iic.E(null));
        iic i3 = iic.i(6, ii6.M0(2131744869, null));
        i3.N(mj7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(iic.E(ii6.M0(2131744868, null)));
        boolean J = DictationAsr.J(this.currentAccount);
        tjcVar.V();
        arrayList.add(iic.u(3, ii6.M0(2131744838, null)));
        iic y = iic.y(10, ii6.M0(2131744836, null));
        y.N(J);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(ii6.M0(2131744840, null)).append((CharSequence) "  *");
        ut8 ut8Var = wt8.d().f;
        if (ut8Var != null) {
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), ut8Var);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            append2.setSpan(new ImageSpan(pmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        iic y2 = iic.y(11, append2);
        y2.N(!J);
        arrayList.add(y2);
        tjcVar.U();
        arrayList.add(iic.E(ii6.M0(2131744837, null)));
        tjcVar.V();
        arrayList.add(iic.u(2, ii6.M0(2131744877, null)));
        lya lyaVar = this.h;
        if (lyaVar != null) {
            arrayList.add(iic.j(1, lyaVar));
        }
        while (true) {
            lya[] lyaVarArr = this.n;
            if (i >= lyaVarArr.length) {
                break;
            }
            lya lyaVar2 = lyaVarArr[i];
            if (lyaVar2 != null) {
                arrayList.add(iic.j(i + 100, lyaVar2));
            }
            i++;
        }
        boolean z = o21.a;
        this.y = DictationAsr.m();
        lya[] lyaVarArr2 = this.n;
        if (lyaVarArr2.length > 0 && lyaVarArr2[lyaVarArr2.length - 1] != null) {
            lya lyaVar3 = lyaVarArr2[lyaVarArr2.length - 1];
            if (!lyaVar3.H) {
                lyaVar3.H = true;
                lyaVar3.requestLayout();
                lyaVar3.invalidate();
            }
        }
        if (this.y) {
            iic e = iic.e(4, ii6.M0(2131744894, null));
            e.s = true;
            arrayList.add(e);
        }
        iic e2 = iic.e(5, ii6.M0(2131744893, null));
        e2.s = true;
        arrayList.add(e2);
        tjcVar.U();
        arrayList.add(iic.E(null));
        iic i4 = iic.i(8, "Show Detected Languages");
        i4.N(DictationAsr.O());
        arrayList.add(i4);
        arrayList.add(iic.E(null));
        iic i5 = iic.i(13, ii6.M0(2131744863, null));
        i5.N(DictationAsr.N());
        arrayList.add(i5);
        arrayList.add(iic.E(ii6.M0(2131744862, null)));
        k0();
    }

    @Override // vjc
    public final CharSequence b0() {
        return ii6.M0(2131744864, null);
    }

    @Override // vjc
    public final void c0(iic iicVar, View view) {
        boolean z;
        int i = iicVar.d;
        byte b = 1;
        if (i != 4) {
            if (i == 5) {
                mj7.e1().edit().putInt("videoCaptionsEpoch", mj7.e1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                vhb.L = null;
                vhb.M = null;
                int i2 = 0;
                while (i2 < 4) {
                    if (glc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        am7 a0 = am7.a0(i2);
                        a0.a.b(new bf7(a0, new va((byte) 7, this, z2), (byte) 21));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                mj7.e1().edit().putBoolean("asr_live_text", !mj7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                mj7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.O()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !glc.h(this.currentAccount).p()) {
                    e41 J = m41.b0(this).J(R.raw.star_premium_2, bm.V2(ii6.M0(2131744839, null)), ii6.M0(2131743118, null), 2750, false, new iya(this, b));
                    i31 i31Var = J.e;
                    if (i31Var instanceof l31) {
                        ((l31) i31Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.J(this.currentAccount)) {
                    return;
                }
                if (glc.h(this.currentAccount).p()) {
                    mj7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (glc.h(i3).o()) {
                        sv7.f(i3).k(sv7.G1, new Object[0]);
                    }
                }
            } else {
                boolean N = DictationAsr.N();
                boolean z3 = !N;
                if (z3 != DictationAsr.N()) {
                    mj7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                    if (!N && DictationAsr.m()) {
                        DictationAsr.y(true);
                    }
                    if (N) {
                        for (jp3 jp3Var : DictationAsr.a0()) {
                            synchronized (jp3Var) {
                                DictationAsr.j0(jp3Var);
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

    @Override // vjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        lya lyaVar = new lya(context, null, ii6.M0(2131744896, null), false, true);
        this.h = lyaVar;
        lyaVar.setOnClickListener(new kya(this, (byte) 0));
        g0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.j(this.x);
        oq3.k();
        h0();
        i0();
        return this.fragmentView;
    }

    @Override // vjc
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    public final FrameLayout e0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = eyb.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(eyb.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, j3f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(eyb.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        gd6 gd6Var = new gd6(parentActivity, getResourceProvider());
        gd6Var.setTextSize(1, 14.0f);
        gd6Var.setTextColor(eyb.u0(eyb.v6, getResourceProvider()));
        gd6Var.setLineSpacing(bm.M(1.5f), 1.0f);
        gd6Var.setText(str2);
        linearLayout.addView(gd6Var, j3f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, j3f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void g0(Context context) {
        String[] S = DictationAsr.S();
        this.f = S;
        ArrayList arrayList = new ArrayList(S.length);
        int i = this.currentAccount;
        HashMap hashMap = fq3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        fq3.d(linkedHashMap, i);
        fq3.b(linkedHashMap);
        fq3.e(linkedHashMap);
        if (context != null) {
            fq3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str = (String) obj;
            int length = S.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str2 = S[i3];
                    if (fq3.i(str2, str) && !f0(str2, arrayList)) {
                        arrayList.add(str2);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str3 : S) {
            if (!f0(str3, arrayList)) {
                arrayList.add(str3);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new lya[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.Z(strArr[i4]));
            boolean z = i4 < strArr.length - 1;
            String t = zp3.t(strArr[i4]);
            lya[] lyaVarArr = this.n;
            String str4 = strArr[i4];
            Context context2 = context;
            lya lyaVar = new lya(context2, str4, t != null ? t : str4, add, z);
            lyaVarArr[i4] = lyaVar;
            lyaVar.w0 = new bra((Object) this, (Object) lyaVar, (byte) 5);
            lyaVar.x0 = new iya(this, (byte) 2);
            lyaVar.setOnClickListener(new ly8(this, lyaVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ayb, jya] */
    @Override // org.telegram.ui.ActionBar.e
    public final ayb getResourceProvider() {
        jya jyaVar = this.e;
        if (jyaVar != null) {
            return jyaVar;
        }
        final ayb resourceProvider = super.getResourceProvider();
        ?? r1 = new ayb() { // from class: jya
            @Override // ayb
            public final boolean a() {
                return eyb.I.o();
            }

            @Override // ayb
            public final ColorFilter b() {
                return eyb.p3;
            }

            @Override // ayb
            public final Paint c(String str) {
                return eyb.U0(str);
            }

            @Override // ayb
            public final wha d() {
                return eyb.X;
            }

            @Override // ayb
            public final boolean e() {
                return hoa.C0;
            }

            @Override // ayb
            public final int f(int i) {
                return i(i);
            }

            @Override // ayb
            public final boolean g() {
                return false;
            }

            @Override // ayb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // ayb
            public final int i(int i) {
                mya myaVar = mya.this;
                boolean j0 = myaVar.j0();
                ayb aybVar = resourceProvider;
                return (j0 && i == eyb.H6) ? eyb.u0(eyb.xi, aybVar) : (myaVar.j0() && i == eyb.F6) ? hp2.f(0.28f, eyb.u0(eyb.xi, aybVar), -1) : eyb.u0(i, aybVar);
            }

            @Override // ayb
            public final int k(int i) {
                return i(i);
            }

            @Override // ayb
            public final ayb h() {
                return this;
            }

            @Override // ayb
            public final void j(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    public final void h0() {
        int i;
        int H1;
        if (this.s == null || this.a == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            String[] strArr = this.r;
            if (i2 >= strArr.length) {
                i2 = -1;
                break;
            } else if (fq3.i(strArr[i2], this.s)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || (H1 = this.a.H1((i = i2 + 100))) < 0) {
            return;
        }
        this.s = null;
        boolean z = this.a.getLayoutManager() instanceof ob6;
        za zaVar = this.a;
        if (z) {
            ((ob6) zaVar.getLayoutManager()).g1(H1, bm.M(120.0f));
        } else {
            zaVar.A0(H1);
        }
        bm.g3(new ki7(this, i, (byte) 23), 200L);
    }

    public final void i0() {
        za zaVar;
        int H1;
        byte b = this.w;
        if (b == 0 || (zaVar = this.a) == null || (H1 = zaVar.H1(b)) < 0) {
            return;
        }
        this.w = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof ob6;
        za zaVar2 = this.a;
        if (z) {
            ((ob6) zaVar2.getLayoutManager()).g1(H1, bm.M(120.0f));
        } else {
            zaVar2.A0(H1);
        }
        bm.g3(new ox1(this, b, (byte) 5), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        return bm.B(eyb.u0(eyb.X5, super.getResourceProvider())) < 0.5f;
    }

    public final void k0() {
        lya lyaVar = this.h;
        if (lyaVar != null) {
            lyaVar.f();
        }
        for (lya lyaVar2 : this.n) {
            if (lyaVar2 != null) {
                lyaVar2.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.i0(this.x);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public mya() {
        this.n = new lya[0];
        this.r = new String[0];
        this.x = new iya(this, (byte) 0);
    }
}
