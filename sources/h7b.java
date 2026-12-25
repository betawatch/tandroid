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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h7b extends ltc {
    public LinearLayout H;
    public e7b e;
    public String[] f;
    public g7b h;
    public g7b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public h7b(String str) {
        this.n = new g7b[0];
        this.r = new String[0];
        this.x = new d7b(this, (byte) 0);
        this.s = str;
    }

    public static boolean l0(String str, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.equalsIgnoreCase(str) || yt3.i(str2, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // ltc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        g7b g7bVar = new g7b(context, null, uo6.M0(2131744789, null), false, true);
        this.h = g7bVar;
        g7bVar.setOnClickListener(new f7b(this, (byte) 0));
        m0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        hu3.k();
        n0();
        o0();
        return this.fragmentView;
    }

    @Override // ltc
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(cn.M(21.0f), cn.M(16.0f), cn.M(21.0f), cn.M(13.0f));
            FrameLayout k0 = k0(R.drawable.speech_row_lock, uo6.M0(2131744773, null), uo6.M0(2131744774, null));
            LinearLayout linearLayout2 = (LinearLayout) k0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = d7c.k6;
            int u0 = d7c.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(uo6.M0(2131744767, null)).append((CharSequence) " >");
            nr2 nr2Var = new nr2(R.drawable.msg_arrowright, 0);
            nr2Var.a(i2);
            nr2Var.c(cn.M(16.0f));
            nr2Var.I = cn.M(10.0f);
            nr2Var.r = -cn.M(4.5f);
            nr2Var.s = cn.M(1.0f);
            append.setSpan(nr2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(cn.M(6.75f), cn.M(3.0f), cn.M(5.0f), cn.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(cn.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(d7c.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new f7b(this, b));
            linearLayout2.addView(textView, eff.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(k0(R.drawable.speech_row_mic, uo6.M0(2131744754, null), uo6.M0(2131744775, null)));
            linearLayout.addView(k0(R.drawable.speech_row_captions, uo6.M0(2131744788, null), uo6.M0(2131744776, null)), eff.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(k0, eff.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(d7c.u0(d7c.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(yrc.j(12, linearLayout));
        arrayList.add(yrc.E(null));
        yrc i3 = yrc.i(6, uo6.M0(2131744762, null));
        i3.N(cq7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(yrc.E(uo6.M0(2131744761, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        jtcVar.V();
        arrayList.add(yrc.u(3, uo6.M0(2131744731, null)));
        yrc y = yrc.y(10, uo6.M0(2131744729, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(uo6.M0(2131744733, null)).append((CharSequence) "  *");
        c19 c19Var = e19.d().f;
        if (c19Var != null) {
            qn qnVar = new qn(cn.M(18.0f), cn.M(18.0f), c19Var);
            qnVar.setBounds(0, 0, cn.M(18.0f), cn.M(18.0f));
            append2.setSpan(new ImageSpan(qnVar, 2), append2.length() - 1, append2.length(), 33);
        }
        yrc y2 = yrc.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        jtcVar.U();
        arrayList.add(yrc.E(uo6.M0(2131744730, null)));
        jtcVar.V();
        arrayList.add(yrc.u(2, uo6.M0(2131744770, null)));
        g7b g7bVar = this.h;
        if (g7bVar != null) {
            arrayList.add(yrc.j(1, g7bVar));
        }
        while (true) {
            g7b[] g7bVarArr = this.n;
            if (i >= g7bVarArr.length) {
                break;
            }
            g7b g7bVar2 = g7bVarArr[i];
            if (g7bVar2 != null) {
                arrayList.add(yrc.j(i + 100, g7bVar2));
            }
            i++;
        }
        boolean z = e41.a;
        this.y = DictationAsr.s();
        g7b[] g7bVarArr2 = this.n;
        if (g7bVarArr2.length > 0 && g7bVarArr2[g7bVarArr2.length - 1] != null) {
            g7b g7bVar3 = g7bVarArr2[g7bVarArr2.length - 1];
            if (!g7bVar3.K) {
                g7bVar3.K = true;
                g7bVar3.requestLayout();
                g7bVar3.invalidate();
            }
        }
        if (this.y) {
            yrc e = yrc.e(4, uo6.M0(2131744787, null));
            e.s = true;
            arrayList.add(e);
        }
        yrc e2 = yrc.e(5, uo6.M0(2131744786, null));
        e2.s = true;
        arrayList.add(e2);
        jtcVar.U();
        arrayList.add(yrc.E(null));
        yrc i4 = yrc.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(yrc.E(null));
        yrc i5 = yrc.i(13, uo6.M0(2131744756, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(yrc.E(uo6.M0(2131744755, null)));
        q0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [e7b, z6c] */
    @Override // org.telegram.ui.ActionBar.e
    public final z6c getResourceProvider() {
        e7b e7bVar = this.e;
        if (e7bVar != null) {
            return e7bVar;
        }
        final z6c resourceProvider = super.getResourceProvider();
        ?? r1 = new z6c() { // from class: e7b
            @Override // z6c
            public final boolean a() {
                return d7c.I.o();
            }

            @Override // z6c
            public final ColorFilter b() {
                return d7c.p3;
            }

            @Override // z6c
            public final Paint c(String str) {
                return d7c.W0(str);
            }

            @Override // z6c
            public final mqa d() {
                return d7c.X;
            }

            @Override // z6c
            public final boolean e() {
                return xwa.B0;
            }

            @Override // z6c
            public final int f(int i) {
                return h(i);
            }

            @Override // z6c
            public final boolean g() {
                return false;
            }

            @Override // z6c
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // z6c
            public final int h(int i) {
                h7b h7bVar = h7b.this;
                boolean p0 = h7bVar.p0();
                z6c z6cVar = resourceProvider;
                return (p0 && i == d7c.H6) ? d7c.u0(d7c.xi, z6cVar) : (h7bVar.p0() && i == d7c.F6) ? mr2.f(0.28f, d7c.u0(d7c.xi, z6cVar), -1) : d7c.u0(i, z6cVar);
            }

            @Override // z6c
            public final int j(int i) {
                return h(i);
            }

            @Override // z6c
            public final void i(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    @Override // ltc
    public final CharSequence h0() {
        return uo6.M0(2131744757, null);
    }

    @Override // ltc
    public final void i0(yrc yrcVar, View view) {
        boolean z;
        int i = yrcVar.d;
        byte b = 1;
        if (i != 4) {
            if (i == 5) {
                LinkedHashSet linkedHashSet = c1d.l;
                cq7.g1().edit().putInt("videoCaptionsEpoch", cq7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                rqb.M = null;
                rqb.N = null;
                c1d.l.clear();
                tb2.d();
                int i2 = 0;
                while (i2 < 4) {
                    if (yuc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        qs7 a0 = qs7.a0(i2);
                        a0.a.b(new wq7(a0, new va((byte) 7, this, z2), b));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                cq7.g1().edit().putBoolean("asr_live_text", !cq7.g1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                cq7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !yuc.h(this.currentAccount).p()) {
                    u51 J = b61.b0(this).J(R.raw.star_premium_2, cn.W2(uo6.M0(2131744732, null)), uo6.M0(2131743009, null), 2750, false, new d7b(this, b));
                    y41 y41Var = J.e;
                    if (y41Var instanceof b51) {
                        ((b51) y41Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.T(this.currentAccount)) {
                    return;
                }
                if (yuc.h(this.currentAccount).p()) {
                    cq7.g1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (yuc.h(i3).o()) {
                        v28.f(i3).k(v28.G1, new Object[0]);
                    }
                }
            } else {
                boolean X = DictationAsr.X();
                boolean z3 = !X;
                if (z3 != DictationAsr.X()) {
                    cq7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                    if (!X && DictationAsr.s()) {
                        DictationAsr.H(true);
                    }
                    if (X) {
                        for (dt3 dt3Var : DictationAsr.k0()) {
                            synchronized (dt3Var) {
                                DictationAsr.u0(dt3Var);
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final FrameLayout k0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = d7c.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(d7c.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, eff.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(d7c.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        tj6 tj6Var = new tj6(parentActivity, getResourceProvider());
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setTextColor(d7c.u0(d7c.v6, getResourceProvider()));
        tj6Var.setLineSpacing(cn.M(1.5f), 1.0f);
        tj6Var.setText(str2);
        linearLayout.addView(tj6Var, eff.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, eff.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void m0(Context context) {
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = yt3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        yt3.d(linkedHashMap, i);
        yt3.b(linkedHashMap);
        yt3.e(linkedHashMap);
        if (context != null) {
            yt3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str = (String) obj;
            int length = c0.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str2 = c0[i3];
                    if (yt3.i(str2, str) && !l0(str2, arrayList)) {
                        arrayList.add(str2);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str3 : c0) {
            if (!l0(str3, arrayList)) {
                arrayList.add(str3);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new g7b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            boolean z = i4 < strArr.length - 1;
            String t = st3.t(strArr[i4]);
            g7b[] g7bVarArr = this.n;
            String str4 = strArr[i4];
            Context context2 = context;
            g7b g7bVar = new g7b(context2, str4, t != null ? t : str4, add, z);
            g7bVarArr[i4] = g7bVar;
            g7bVar.z0 = new yka((Object) this, (Object) g7bVar, (byte) 24);
            g7bVar.A0 = new d7b(this, (byte) 2);
            g7bVar.setOnClickListener(new t59(this, g7bVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void n0() {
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
            } else if (yt3.i(strArr[i2], this.s)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || (J1 = this.a.J1((i = i2 + 100))) < 0) {
            return;
        }
        this.s = null;
        boolean z = this.a.getLayoutManager() instanceof bi6;
        za zaVar = this.a;
        if (z) {
            ((bi6) zaVar.getLayoutManager()).g1(J1, cn.M(120.0f));
        } else {
            zaVar.B0(J1);
        }
        cn.h3(new pr7(this, i, (byte) 23), 200L);
    }

    public final void o0() {
        za zaVar;
        int J1;
        byte b = this.w;
        if (b == 0 || (zaVar = this.a) == null || (J1 = zaVar.J1(b)) < 0) {
            return;
        }
        this.w = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof bi6;
        za zaVar2 = this.a;
        if (z) {
            ((bi6) zaVar2.getLayoutManager()).g1(J1, cn.M(120.0f));
        } else {
            zaVar2.B0(J1);
        }
        cn.h3(new iz1(this, b, (byte) 6), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        return cn.B(d7c.u0(d7c.X5, super.getResourceProvider())) < 0.5f;
    }

    public final void q0() {
        g7b g7bVar = this.h;
        if (g7bVar != null) {
            g7bVar.f();
        }
        for (g7b g7bVar2 : this.n) {
            if (g7bVar2 != null) {
                g7bVar2.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public h7b() {
        this.n = new g7b[0];
        this.r = new String[0];
        this.x = new d7b(this, (byte) 0);
    }
}
