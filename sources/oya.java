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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oya extends xjc {
    public LinearLayout E;
    public lya e;
    public String[] f;
    public nya h;
    public nya[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public oya(String str) {
        this.n = new nya[0];
        this.r = new String[0];
        this.x = new kya(this, (byte) 0);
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

    @Override // xjc
    public final void a0(ArrayList arrayList, vjc vjcVar) {
        LinearLayout linearLayout = this.E;
        int i = 0;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(21.0f), bm.M(16.0f), bm.M(21.0f), bm.M(13.0f));
            FrameLayout e0 = e0(R.drawable.speech_row_lock, ki6.M0(2131744880, null), ki6.M0(2131744881, null));
            LinearLayout linearLayout2 = (LinearLayout) e0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = gyb.k6;
            int u0 = gyb.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(ki6.M0(2131744874, null)).append((CharSequence) " >");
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
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(gyb.p1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new mya(this, b));
            linearLayout2.addView(textView, l3f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(e0(R.drawable.speech_row_mic, ki6.M0(2131744861, null), ki6.M0(2131744882, null)));
            linearLayout.addView(e0(R.drawable.speech_row_captions, ki6.M0(2131744895, null), ki6.M0(2131744883, null)), l3f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(e0, l3f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(gyb.u0(gyb.X5, getResourceProvider()));
            this.E = linearLayout;
        }
        arrayList.add(kic.j(12, linearLayout));
        arrayList.add(kic.E(null));
        kic i3 = kic.i(6, ki6.M0(2131744869, null));
        i3.N(oj7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(kic.E(ki6.M0(2131744868, null)));
        boolean J = DictationAsr.J(this.currentAccount);
        vjcVar.V();
        arrayList.add(kic.u(3, ki6.M0(2131744838, null)));
        kic y = kic.y(10, ki6.M0(2131744836, null));
        y.N(J);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(ki6.M0(2131744840, null)).append((CharSequence) "  *");
        wt8 wt8Var = yt8.d().f;
        if (wt8Var != null) {
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), wt8Var);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            append2.setSpan(new ImageSpan(pmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        kic y2 = kic.y(11, append2);
        y2.N(!J);
        arrayList.add(y2);
        vjcVar.U();
        arrayList.add(kic.E(ki6.M0(2131744837, null)));
        vjcVar.V();
        arrayList.add(kic.u(2, ki6.M0(2131744877, null)));
        nya nyaVar = this.h;
        if (nyaVar != null) {
            arrayList.add(kic.j(1, nyaVar));
        }
        while (true) {
            nya[] nyaVarArr = this.n;
            if (i >= nyaVarArr.length) {
                break;
            }
            nya nyaVar2 = nyaVarArr[i];
            if (nyaVar2 != null) {
                arrayList.add(kic.j(i + 100, nyaVar2));
            }
            i++;
        }
        boolean z = o21.a;
        this.y = DictationAsr.m();
        nya[] nyaVarArr2 = this.n;
        if (nyaVarArr2.length > 0 && nyaVarArr2[nyaVarArr2.length - 1] != null) {
            nya nyaVar3 = nyaVarArr2[nyaVarArr2.length - 1];
            if (!nyaVar3.H) {
                nyaVar3.H = true;
                nyaVar3.requestLayout();
                nyaVar3.invalidate();
            }
        }
        if (this.y) {
            kic e = kic.e(4, ki6.M0(2131744894, null));
            e.s = true;
            arrayList.add(e);
        }
        kic e2 = kic.e(5, ki6.M0(2131744893, null));
        e2.s = true;
        arrayList.add(e2);
        vjcVar.U();
        arrayList.add(kic.E(null));
        kic i4 = kic.i(8, "Show Detected Languages");
        i4.N(DictationAsr.O());
        arrayList.add(i4);
        arrayList.add(kic.E(null));
        kic i5 = kic.i(13, ki6.M0(2131744863, null));
        i5.N(DictationAsr.N());
        arrayList.add(i5);
        arrayList.add(kic.E(ki6.M0(2131744862, null)));
        k0();
    }

    @Override // xjc
    public final CharSequence b0() {
        return ki6.M0(2131744864, null);
    }

    @Override // xjc
    public final void c0(kic kicVar, View view) {
        boolean z;
        int i = kicVar.d;
        byte b = 1;
        if (i != 4) {
            if (i == 5) {
                oj7.e1().edit().putInt("videoCaptionsEpoch", oj7.e1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                xhb.L = null;
                xhb.M = null;
                int i2 = 0;
                while (i2 < 4) {
                    if (ilc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        cm7 a0 = cm7.a0(i2);
                        a0.a.b(new df7(a0, new va((byte) 7, this, z2), (byte) 21));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                oj7.e1().edit().putBoolean("asr_live_text", !oj7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                oj7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.O()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !ilc.h(this.currentAccount).p()) {
                    e41 J = m41.b0(this).J(R.raw.star_premium_2, bm.V2(ki6.M0(2131744839, null)), ki6.M0(2131743118, null), 2750, false, new kya(this, b));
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
                if (ilc.h(this.currentAccount).p()) {
                    oj7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (ilc.h(i3).o()) {
                        uv7.f(i3).k(uv7.G1, new Object[0]);
                    }
                }
            } else {
                boolean N = DictationAsr.N();
                boolean z3 = !N;
                if (z3 != DictationAsr.N()) {
                    oj7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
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

    @Override // xjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        nya nyaVar = new nya(context, null, ki6.M0(2131744896, null), false, true);
        this.h = nyaVar;
        nyaVar.setOnClickListener(new mya(this, (byte) 0));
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

    @Override // xjc
    public final boolean d0(kic kicVar, View view) {
        return false;
    }

    public final FrameLayout e0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = gyb.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(gyb.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, l3f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(gyb.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        id6 id6Var = new id6(parentActivity, getResourceProvider());
        id6Var.setTextSize(1, 14.0f);
        id6Var.setTextColor(gyb.u0(gyb.v6, getResourceProvider()));
        id6Var.setLineSpacing(bm.M(1.5f), 1.0f);
        id6Var.setText(str2);
        linearLayout.addView(id6Var, l3f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, l3f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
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
        this.n = new nya[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.Z(strArr[i4]));
            boolean z = i4 < strArr.length - 1;
            String t = zp3.t(strArr[i4]);
            nya[] nyaVarArr = this.n;
            String str4 = strArr[i4];
            Context context2 = context;
            nya nyaVar = new nya(context2, str4, t != null ? t : str4, add, z);
            nyaVarArr[i4] = nyaVar;
            nyaVar.w0 = new dra((Object) this, (Object) nyaVar, (byte) 5);
            nyaVar.x0 = new kya(this, (byte) 2);
            nyaVar.setOnClickListener(new ny8(this, nyaVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [cyb, lya] */
    @Override // org.telegram.ui.ActionBar.e
    public final cyb getResourceProvider() {
        lya lyaVar = this.e;
        if (lyaVar != null) {
            return lyaVar;
        }
        final cyb resourceProvider = super.getResourceProvider();
        ?? r1 = new cyb() { // from class: lya
            @Override // cyb
            public final boolean a() {
                return gyb.I.o();
            }

            @Override // cyb
            public final ColorFilter b() {
                return gyb.p3;
            }

            @Override // cyb
            public final Paint c(String str) {
                return gyb.U0(str);
            }

            @Override // cyb
            public final yha d() {
                return gyb.X;
            }

            @Override // cyb
            public final boolean e() {
                return joa.C0;
            }

            @Override // cyb
            public final int f(int i) {
                return i(i);
            }

            @Override // cyb
            public final boolean g() {
                return false;
            }

            @Override // cyb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // cyb
            public final int i(int i) {
                oya oyaVar = oya.this;
                boolean j0 = oyaVar.j0();
                cyb cybVar = resourceProvider;
                return (j0 && i == gyb.H6) ? gyb.u0(gyb.xi, cybVar) : (oyaVar.j0() && i == gyb.F6) ? hp2.f(0.28f, gyb.u0(gyb.xi, cybVar), -1) : gyb.u0(i, cybVar);
            }

            @Override // cyb
            public final int k(int i) {
                return i(i);
            }

            @Override // cyb
            public final cyb h() {
                return this;
            }

            @Override // cyb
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
        boolean z = this.a.getLayoutManager() instanceof qb6;
        za zaVar = this.a;
        if (z) {
            ((qb6) zaVar.getLayoutManager()).g1(H1, bm.M(120.0f));
        } else {
            zaVar.A0(H1);
        }
        bm.g3(new mi7(this, i, (byte) 23), 200L);
    }

    public final void i0() {
        za zaVar;
        int H1;
        byte b = this.w;
        if (b == 0 || (zaVar = this.a) == null || (H1 = zaVar.H1(b)) < 0) {
            return;
        }
        this.w = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof qb6;
        za zaVar2 = this.a;
        if (z) {
            ((qb6) zaVar2.getLayoutManager()).g1(H1, bm.M(120.0f));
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
        return bm.B(gyb.u0(gyb.X5, super.getResourceProvider())) < 0.5f;
    }

    public final void k0() {
        nya nyaVar = this.h;
        if (nyaVar != null) {
            nyaVar.f();
        }
        for (nya nyaVar2 : this.n) {
            if (nyaVar2 != null) {
                nyaVar2.f();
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

    public oya() {
        this.n = new nya[0];
        this.r = new String[0];
        this.x = new kya(this, (byte) 0);
    }
}
