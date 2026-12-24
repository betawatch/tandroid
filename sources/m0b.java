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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m0b extends lmc {
    public LinearLayout E;
    public j0b e;
    public String[] f;
    public l0b h;
    public l0b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public m0b(String str) {
        this.n = new l0b[0];
        this.r = new String[0];
        this.x = new i0b(this, (byte) 0);
        this.s = str;
    }

    public static boolean e0(String str, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.equalsIgnoreCase(str) || iq3.i(str2, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // lmc
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        LinearLayout linearLayout = this.E;
        int i = 0;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(21.0f), bm.M(16.0f), bm.M(21.0f), bm.M(13.0f));
            FrameLayout d0 = d0(R.drawable.speech_row_lock, wi6.M0(2131744801, null), wi6.M0(2131744802, null));
            LinearLayout linearLayout2 = (LinearLayout) d0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = p0c.k6;
            int u0 = p0c.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(wi6.M0(2131744795, null)).append((CharSequence) " >");
            gp2 gp2Var = new gp2(R.drawable.msg_arrowright, 0);
            gp2Var.a(i2);
            gp2Var.c(bm.M(16.0f));
            gp2Var.F = bm.M(10.0f);
            gp2Var.r = -bm.M(4.5f);
            gp2Var.s = bm.M(1.0f);
            append.setSpan(gp2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(bm.M(6.75f), bm.M(3.0f), bm.M(5.0f), bm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(bm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(p0c.p1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new k0b(this, b));
            linearLayout2.addView(textView, n6f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(R.drawable.speech_row_mic, wi6.M0(2131744782, null), wi6.M0(2131744803, null)));
            linearLayout.addView(d0(R.drawable.speech_row_captions, wi6.M0(2131744816, null), wi6.M0(2131744804, null)), n6f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, n6f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(p0c.u0(p0c.X5, getResourceProvider()));
            this.E = linearLayout;
        }
        arrayList.add(ykc.j(12, linearLayout));
        arrayList.add(ykc.E(null));
        ykc i3 = ykc.i(6, wi6.M0(2131744790, null));
        i3.N(pk7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(ykc.E(wi6.M0(2131744789, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        jmcVar.V();
        arrayList.add(ykc.u(3, wi6.M0(2131744759, null)));
        ykc y = ykc.y(10, wi6.M0(2131744757, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(wi6.M0(2131744761, null)).append((CharSequence) "  *");
        nv8 nv8Var = pv8.d().f;
        if (nv8Var != null) {
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), nv8Var);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            append2.setSpan(new ImageSpan(pmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        ykc y2 = ykc.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        jmcVar.U();
        arrayList.add(ykc.E(wi6.M0(2131744758, null)));
        jmcVar.V();
        arrayList.add(ykc.u(2, wi6.M0(2131744798, null)));
        l0b l0bVar = this.h;
        if (l0bVar != null) {
            arrayList.add(ykc.j(1, l0bVar));
        }
        while (true) {
            l0b[] l0bVarArr = this.n;
            if (i >= l0bVarArr.length) {
                break;
            }
            l0b l0bVar2 = l0bVarArr[i];
            if (l0bVar2 != null) {
                arrayList.add(ykc.j(i + 100, l0bVar2));
            }
            i++;
        }
        boolean z = l21.a;
        this.y = DictationAsr.s();
        l0b[] l0bVarArr2 = this.n;
        if (l0bVarArr2.length > 0 && l0bVarArr2[l0bVarArr2.length - 1] != null) {
            l0b l0bVar3 = l0bVarArr2[l0bVarArr2.length - 1];
            if (!l0bVar3.H) {
                l0bVar3.H = true;
                l0bVar3.requestLayout();
                l0bVar3.invalidate();
            }
        }
        if (this.y) {
            ykc e = ykc.e(4, wi6.M0(2131744815, null));
            e.s = true;
            arrayList.add(e);
        }
        ykc e2 = ykc.e(5, wi6.M0(2131744814, null));
        e2.s = true;
        arrayList.add(e2);
        jmcVar.U();
        arrayList.add(ykc.E(null));
        ykc i4 = ykc.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(ykc.E(null));
        ykc i5 = ykc.i(13, wi6.M0(2131744784, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(ykc.E(wi6.M0(2131744783, null)));
        j0();
    }

    @Override // lmc
    public final CharSequence a0() {
        return wi6.M0(2131744785, null);
    }

    @Override // lmc
    public final void b0(ykc ykcVar, View view) {
        boolean z;
        int i = ykcVar.d;
        byte b = 1;
        if (i != 4) {
            if (i == 5) {
                LinkedHashSet linkedHashSet = ftc.l;
                pk7.e1().edit().putInt("videoCaptionsEpoch", pk7.e1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                wjb.M = null;
                wjb.N = null;
                ftc.l.clear();
                q92.d();
                int i2 = 0;
                while (i2 < 4) {
                    if (znc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        en7 a0 = en7.a0(i2);
                        a0.a.b(new uf7(a0, new va((byte) 7, this, z2), (byte) 23));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                pk7.e1().edit().putBoolean("asr_live_text", !pk7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                pk7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !znc.h(this.currentAccount).p()) {
                    b41 J = j41.b0(this).J(R.raw.star_premium_2, bm.W2(wi6.M0(2131744760, null)), wi6.M0(2131743037, null), 2750, false, new i0b(this, b));
                    f31 f31Var = J.e;
                    if (f31Var instanceof i31) {
                        ((i31) f31Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.T(this.currentAccount)) {
                    return;
                }
                if (znc.h(this.currentAccount).p()) {
                    pk7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (znc.h(i3).o()) {
                        xw7.f(i3).k(xw7.G1, new Object[0]);
                    }
                }
            } else {
                boolean X = DictationAsr.X();
                boolean z3 = !X;
                if (z3 != DictationAsr.X()) {
                    pk7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                    if (!X && DictationAsr.s()) {
                        DictationAsr.H(true);
                    }
                    if (X) {
                        for (np3 np3Var : DictationAsr.k0()) {
                            synchronized (np3Var) {
                                DictationAsr.u0(np3Var);
                            }
                        }
                    }
                }
            }
        } else {
            DictationAsr.A();
        }
        this.a.g3.O(true);
    }

    @Override // lmc
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override // lmc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        l0b l0bVar = new l0b(context, null, wi6.M0(2131744817, null), false, true);
        this.h = l0bVar;
        l0bVar.setOnClickListener(new k0b(this, (byte) 0));
        f0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        rq3.k();
        g0();
        h0();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = p0c.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(p0c.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, n6f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(p0c.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        ud6 ud6Var = new ud6(parentActivity, getResourceProvider());
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setTextColor(p0c.u0(p0c.v6, getResourceProvider()));
        ud6Var.setLineSpacing(bm.M(1.5f), 1.0f);
        ud6Var.setText(str2);
        linearLayout.addView(ud6Var, n6f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, n6f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void f0(Context context) {
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = iq3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        iq3.d(linkedHashMap, i);
        iq3.b(linkedHashMap);
        iq3.e(linkedHashMap);
        if (context != null) {
            iq3.c(linkedHashMap, context);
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
                    if (iq3.i(str2, str) && !e0(str2, arrayList)) {
                        arrayList.add(str2);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str3 : c0) {
            if (!e0(str3, arrayList)) {
                arrayList.add(str3);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new l0b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            boolean z = i4 < strArr.length - 1;
            String t = cq3.t(strArr[i4]);
            l0b[] l0bVarArr = this.n;
            String str4 = strArr[i4];
            Context context2 = context;
            l0b l0bVar = new l0b(context2, str4, t != null ? t : str4, add, z);
            l0bVarArr[i4] = l0bVar;
            l0bVar.w0 = new qma((Object) this, (Object) l0bVar, (byte) 14);
            l0bVar.x0 = new i0b(this, (byte) 2);
            l0bVar.setOnClickListener(new b09(this, l0bVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void g0() {
        int i;
        int I1;
        if (this.s == null || this.a == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            String[] strArr = this.r;
            if (i2 >= strArr.length) {
                i2 = -1;
                break;
            } else if (iq3.i(strArr[i2], this.s)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || (I1 = this.a.I1((i = i2 + 100))) < 0) {
            return;
        }
        this.s = null;
        boolean z = this.a.getLayoutManager() instanceof cc6;
        za zaVar = this.a;
        if (z) {
            ((cc6) zaVar.getLayoutManager()).g1(I1, bm.M(120.0f));
        } else {
            zaVar.B0(I1);
        }
        bm.h3(new cm7(this, i, (byte) 23), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [j0b, k0c] */
    @Override // org.telegram.ui.ActionBar.e
    public final k0c getResourceProvider() {
        j0b j0bVar = this.e;
        if (j0bVar != null) {
            return j0bVar;
        }
        final k0c resourceProvider = super.getResourceProvider();
        ?? r1 = new k0c() { // from class: j0b
            @Override // k0c
            public final boolean a() {
                return p0c.I.o();
            }

            @Override // k0c
            public final ColorFilter b() {
                return p0c.p3;
            }

            @Override // k0c
            public final Paint c(String str) {
                return p0c.V0(str);
            }

            @Override // k0c
            public final uja d() {
                return p0c.X;
            }

            @Override // k0c
            public final boolean e() {
                return hqa.B0;
            }

            @Override // k0c
            public final int f(int i) {
                return h(i);
            }

            @Override // k0c
            public final boolean g() {
                return false;
            }

            @Override // k0c
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // k0c
            public final int h(int i) {
                m0b m0bVar = m0b.this;
                boolean i0 = m0bVar.i0();
                k0c k0cVar = resourceProvider;
                return (i0 && i == p0c.H6) ? p0c.u0(p0c.xi, k0cVar) : (m0bVar.i0() && i == p0c.F6) ? fp2.f(0.28f, p0c.u0(p0c.xi, k0cVar), -1) : p0c.u0(i, k0cVar);
            }

            @Override // k0c
            public final int j(int i) {
                return h(i);
            }

            @Override // k0c
            public final void i(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    public final void h0() {
        za zaVar;
        int I1;
        byte b = this.w;
        if (b == 0 || (zaVar = this.a) == null || (I1 = zaVar.I1(b)) < 0) {
            return;
        }
        this.w = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof cc6;
        za zaVar2 = this.a;
        if (z) {
            ((cc6) zaVar2.getLayoutManager()).g1(I1, bm.M(120.0f));
        } else {
            zaVar2.B0(I1);
        }
        bm.h3(new hx1(this, b, (byte) 6), 200L);
    }

    public final boolean i0() {
        return bm.B(p0c.u0(p0c.X5, super.getResourceProvider())) < 0.5f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        l0b l0bVar = this.h;
        if (l0bVar != null) {
            l0bVar.f();
        }
        for (l0b l0bVar2 : this.n) {
            if (l0bVar2 != null) {
                l0bVar2.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public m0b() {
        this.n = new l0b[0];
        this.r = new String[0];
        this.x = new i0b(this, (byte) 0);
    }
}
