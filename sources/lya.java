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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lya extends tjc {
    public LinearLayout E;
    public iya e;
    public String[] f;
    public kya h;
    public kya[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public lya(String str) {
        this.n = new kya[0];
        this.r = new String[0];
        this.x = new hya(this, (byte) 0);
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

    @Override // tjc
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        LinearLayout linearLayout = this.E;
        int i = 0;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(21.0f), bm.M(16.0f), bm.M(21.0f), bm.M(13.0f));
            FrameLayout e0 = e0(R.drawable.speech_row_lock, hi6.M0(2131744880, null), hi6.M0(2131744881, null));
            LinearLayout linearLayout2 = (LinearLayout) e0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = cyb.k6;
            int u0 = cyb.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(hi6.M0(2131744874, null)).append((CharSequence) " >");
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
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(cyb.p1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new jya(this, b));
            linearLayout2.addView(textView, h3f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(e0(R.drawable.speech_row_mic, hi6.M0(2131744861, null), hi6.M0(2131744882, null)));
            linearLayout.addView(e0(R.drawable.speech_row_captions, hi6.M0(2131744895, null), hi6.M0(2131744883, null)), h3f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(e0, h3f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(cyb.u0(cyb.X5, getResourceProvider()));
            this.E = linearLayout;
        }
        arrayList.add(gic.j(12, linearLayout));
        arrayList.add(gic.E(null));
        gic i3 = gic.i(6, hi6.M0(2131744869, null));
        i3.N(lj7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(gic.E(hi6.M0(2131744868, null)));
        boolean I = DictationAsr.I(this.currentAccount);
        rjcVar.V();
        arrayList.add(gic.u(3, hi6.M0(2131744838, null)));
        gic y = gic.y(10, hi6.M0(2131744836, null));
        y.N(I);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(hi6.M0(2131744840, null)).append((CharSequence) "  *");
        tt8 tt8Var = vt8.d().f;
        if (tt8Var != null) {
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), tt8Var);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            append2.setSpan(new ImageSpan(pmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        gic y2 = gic.y(11, append2);
        y2.N(!I);
        arrayList.add(y2);
        rjcVar.U();
        arrayList.add(gic.E(hi6.M0(2131744837, null)));
        rjcVar.V();
        arrayList.add(gic.u(2, hi6.M0(2131744877, null)));
        kya kyaVar = this.h;
        if (kyaVar != null) {
            arrayList.add(gic.j(1, kyaVar));
        }
        while (true) {
            kya[] kyaVarArr = this.n;
            if (i >= kyaVarArr.length) {
                break;
            }
            kya kyaVar2 = kyaVarArr[i];
            if (kyaVar2 != null) {
                arrayList.add(gic.j(i + 100, kyaVar2));
            }
            i++;
        }
        boolean z = o21.a;
        this.y = DictationAsr.m();
        kya[] kyaVarArr2 = this.n;
        if (kyaVarArr2.length > 0 && kyaVarArr2[kyaVarArr2.length - 1] != null) {
            kya kyaVar3 = kyaVarArr2[kyaVarArr2.length - 1];
            if (!kyaVar3.H) {
                kyaVar3.H = true;
                kyaVar3.requestLayout();
                kyaVar3.invalidate();
            }
        }
        if (this.y) {
            gic e = gic.e(4, hi6.M0(2131744894, null));
            e.s = true;
            arrayList.add(e);
        }
        gic e2 = gic.e(5, hi6.M0(2131744893, null));
        e2.s = true;
        arrayList.add(e2);
        rjcVar.U();
        arrayList.add(gic.E(null));
        gic i4 = gic.i(8, "Show Detected Languages");
        i4.N(DictationAsr.N());
        arrayList.add(i4);
        arrayList.add(gic.E(null));
        gic i5 = gic.i(13, hi6.M0(2131744863, null));
        i5.N(DictationAsr.M());
        arrayList.add(i5);
        arrayList.add(gic.E(hi6.M0(2131744862, null)));
        k0();
    }

    @Override // tjc
    public final CharSequence b0() {
        return hi6.M0(2131744864, null);
    }

    @Override // tjc
    public final void c0(gic gicVar, View view) {
        boolean z;
        int i = gicVar.d;
        byte b = 1;
        if (i != 4) {
            if (i == 5) {
                lj7.e1().edit().putInt("videoCaptionsEpoch", lj7.e1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                shb.K = null;
                shb.L = null;
                int i2 = 0;
                while (i2 < 4) {
                    if (dlc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        zl7 a0 = zl7.a0(i2);
                        a0.a.b(new af7(a0, new va((byte) 7, this, z2), (byte) 21));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                lj7.e1().edit().putBoolean("asr_live_text", !lj7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                lj7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.N()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !dlc.h(this.currentAccount).p()) {
                    e41 J = m41.b0(this).J(R.raw.star_premium_2, bm.V2(hi6.M0(2131744839, null)), hi6.M0(2131743118, null), 2750, false, new hya(this, b));
                    i31 i31Var = J.e;
                    if (i31Var instanceof l31) {
                        ((l31) i31Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.I(this.currentAccount)) {
                    return;
                }
                if (dlc.h(this.currentAccount).p()) {
                    lj7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (dlc.h(i3).o()) {
                        rv7.f(i3).k(rv7.G1, new Object[0]);
                    }
                }
            } else {
                boolean M = DictationAsr.M();
                boolean z3 = !M;
                if (z3 != DictationAsr.M()) {
                    lj7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                    if (!M && DictationAsr.m()) {
                        DictationAsr.y(true);
                    }
                    if (M) {
                        for (jp3 jp3Var : DictationAsr.Z()) {
                            synchronized (jp3Var) {
                                DictationAsr.i0(jp3Var);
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

    @Override // tjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        kya kyaVar = new kya(context, null, hi6.M0(2131744896, null), false, true);
        this.h = kyaVar;
        kyaVar.setOnClickListener(new jya(this, (byte) 0));
        g0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.j(this.x);
        nq3.k();
        h0();
        i0();
        return this.fragmentView;
    }

    @Override // tjc
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    public final FrameLayout e0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = cyb.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(cyb.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, h3f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(cyb.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        fd6 fd6Var = new fd6(parentActivity, getResourceProvider());
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setTextColor(cyb.u0(cyb.v6, getResourceProvider()));
        fd6Var.setLineSpacing(bm.M(1.5f), 1.0f);
        fd6Var.setText(str2);
        linearLayout.addView(fd6Var, h3f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, h3f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void g0(Context context) {
        String[] R = DictationAsr.R();
        this.f = R;
        ArrayList arrayList = new ArrayList(R.length);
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
            int length = R.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str2 = R[i3];
                    if (fq3.i(str2, str) && !f0(str2, arrayList)) {
                        arrayList.add(str2);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str3 : R) {
            if (!f0(str3, arrayList)) {
                arrayList.add(str3);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new kya[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.Y(strArr[i4]));
            boolean z = i4 < strArr.length - 1;
            String t = zp3.t(strArr[i4]);
            kya[] kyaVarArr = this.n;
            String str4 = strArr[i4];
            Context context2 = context;
            kya kyaVar = new kya(context2, str4, t != null ? t : str4, add, z);
            kyaVarArr[i4] = kyaVar;
            kyaVar.w0 = new ara((Object) this, (Object) kyaVar, (byte) 5);
            kyaVar.x0 = new hya(this, (byte) 2);
            kyaVar.setOnClickListener(new ky8(this, kyaVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [iya, yxb] */
    @Override // org.telegram.ui.ActionBar.e
    public final yxb getResourceProvider() {
        iya iyaVar = this.e;
        if (iyaVar != null) {
            return iyaVar;
        }
        final yxb resourceProvider = super.getResourceProvider();
        ?? r1 = new yxb() { // from class: iya
            @Override // yxb
            public final boolean a() {
                return cyb.I.o();
            }

            @Override // yxb
            public final ColorFilter b() {
                return cyb.p3;
            }

            @Override // yxb
            public final Paint c(String str) {
                return cyb.U0(str);
            }

            @Override // yxb
            public final vha d() {
                return cyb.X;
            }

            @Override // yxb
            public final boolean e() {
                return goa.C0;
            }

            @Override // yxb
            public final int f(int i) {
                return i(i);
            }

            @Override // yxb
            public final boolean g() {
                return false;
            }

            @Override // yxb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // yxb
            public final int i(int i) {
                lya lyaVar = lya.this;
                boolean j0 = lyaVar.j0();
                yxb yxbVar = resourceProvider;
                return (j0 && i == cyb.H6) ? cyb.u0(cyb.xi, yxbVar) : (lyaVar.j0() && i == cyb.F6) ? hp2.f(0.28f, cyb.u0(cyb.xi, yxbVar), -1) : cyb.u0(i, yxbVar);
            }

            @Override // yxb
            public final int k(int i) {
                return i(i);
            }

            @Override // yxb
            public final yxb h() {
                return this;
            }

            @Override // yxb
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
        boolean z = this.a.getLayoutManager() instanceof nb6;
        za zaVar = this.a;
        if (z) {
            ((nb6) zaVar.getLayoutManager()).g1(H1, bm.M(120.0f));
        } else {
            zaVar.A0(H1);
        }
        bm.g3(new ji7(this, i, (byte) 23), 200L);
    }

    public final void i0() {
        za zaVar;
        int H1;
        byte b = this.w;
        if (b == 0 || (zaVar = this.a) == null || (H1 = zaVar.H1(b)) < 0) {
            return;
        }
        this.w = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof nb6;
        za zaVar2 = this.a;
        if (z) {
            ((nb6) zaVar2.getLayoutManager()).g1(H1, bm.M(120.0f));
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
        return bm.B(cyb.u0(cyb.X5, super.getResourceProvider())) < 0.5f;
    }

    public final void k0() {
        kya kyaVar = this.h;
        if (kyaVar != null) {
            kyaVar.f();
        }
        for (kya kyaVar2 : this.n) {
            if (kyaVar2 != null) {
                kyaVar2.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.h0(this.x);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public lya() {
        this.n = new kya[0];
        this.r = new String[0];
        this.x = new hya(this, (byte) 0);
    }
}
