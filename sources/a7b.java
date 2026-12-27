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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a7b extends mce {
    public LinearLayout H;
    public x6b e;
    public String[] f;
    public z6b h;
    public z6b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public a7b(String str) {
        this.n = new z6b[0];
        this.r = new String[0];
        this.x = new w6b(this, (byte) 0);
        this.s = str;
    }

    public static boolean m0(String str, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.equalsIgnoreCase(str) || st3.i(str2, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        z6b z6bVar = new z6b(context, null, oo6.M0(2131744789, null), false, true);
        this.h = z6bVar;
        z6bVar.setOnClickListener(new y6b(this, (byte) 0));
        n0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        cu3.k();
        o0();
        p0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [bqd, x6b] */
    @Override // org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        x6b x6bVar = this.e;
        if (x6bVar != null) {
            return x6bVar;
        }
        final bqd resourceProvider = super.getResourceProvider();
        ?? r1 = new bqd() { // from class: x6b
            @Override // bqd
            public final boolean a() {
                return fqd.I.o();
            }

            @Override // bqd
            public final ColorFilter b() {
                return fqd.p3;
            }

            @Override // bqd
            public final Paint c(String str) {
                return fqd.W0(str);
            }

            @Override // bqd
            public final fqa d() {
                return fqd.X;
            }

            @Override // bqd
            public final boolean e() {
                return pwa.B0;
            }

            @Override // bqd
            public final int f(int i) {
                return h(i);
            }

            @Override // bqd
            public final boolean g() {
                return false;
            }

            @Override // bqd
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // bqd
            public final int h(int i) {
                a7b a7bVar = a7b.this;
                boolean q0 = a7bVar.q0();
                bqd bqdVar = resourceProvider;
                return (q0 && i == fqd.H6) ? fqd.u0(fqd.xi, bqdVar) : (a7bVar.q0() && i == fqd.F6) ? fr2.f(0.28f, fqd.u0(fqd.xi, bqdVar), -1) : fqd.u0(i, bqdVar);
            }

            @Override // bqd
            public final int j(int i) {
                return h(i);
            }

            @Override // bqd
            public final void i(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(an.M(21.0f), an.M(16.0f), an.M(21.0f), an.M(13.0f));
            FrameLayout l0 = l0(R.drawable.speech_row_lock, oo6.M0(2131744773, null), oo6.M0(2131744774, null));
            LinearLayout linearLayout2 = (LinearLayout) l0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = fqd.k6;
            int u0 = fqd.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(oo6.M0(2131744767, null)).append((CharSequence) " >");
            gr2 gr2Var = new gr2(R.drawable.msg_arrowright, 0);
            gr2Var.a(i2);
            gr2Var.c(an.M(16.0f));
            gr2Var.I = an.M(10.0f);
            gr2Var.r = -an.M(4.5f);
            gr2Var.s = an.M(1.0f);
            append.setSpan(gr2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(an.M(6.75f), an.M(3.0f), an.M(5.0f), an.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(an.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(fqd.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new y6b(this, b));
            linearLayout2.addView(textView, hyg.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(l0(R.drawable.speech_row_mic, oo6.M0(2131744754, null), oo6.M0(2131744775, null)));
            linearLayout.addView(l0(R.drawable.speech_row_captions, oo6.M0(2131744788, null), oo6.M0(2131744776, null)), hyg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(l0, hyg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(fqd.u0(fqd.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(zae.j(12, linearLayout));
        arrayList.add(zae.E(null));
        zae i3 = zae.i(6, oo6.M0(2131744762, null));
        i3.N(wp7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(zae.E(oo6.M0(2131744761, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        kceVar.V();
        arrayList.add(zae.u(3, oo6.M0(2131744731, null)));
        zae y = zae.y(10, oo6.M0(2131744729, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(oo6.M0(2131744733, null)).append((CharSequence) "  *");
        y09 y09Var = a19.d().f;
        if (y09Var != null) {
            on onVar = new on(an.M(18.0f), an.M(18.0f), y09Var);
            onVar.setBounds(0, 0, an.M(18.0f), an.M(18.0f));
            append2.setSpan(new ImageSpan(onVar, 2), append2.length() - 1, append2.length(), 33);
        }
        zae y2 = zae.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        kceVar.U();
        arrayList.add(zae.E(oo6.M0(2131744730, null)));
        kceVar.V();
        arrayList.add(zae.u(2, oo6.M0(2131744770, null)));
        z6b z6bVar = this.h;
        if (z6bVar != null) {
            arrayList.add(zae.j(1, z6bVar));
        }
        while (true) {
            z6b[] z6bVarArr = this.n;
            if (i >= z6bVarArr.length) {
                break;
            }
            z6b z6bVar2 = z6bVarArr[i];
            if (z6bVar2 != null) {
                arrayList.add(zae.j(i + 100, z6bVar2));
            }
            i++;
        }
        boolean z = z31.a;
        this.y = DictationAsr.s();
        z6b[] z6bVarArr2 = this.n;
        if (z6bVarArr2.length > 0 && z6bVarArr2[z6bVarArr2.length - 1] != null) {
            z6b z6bVar3 = z6bVarArr2[z6bVarArr2.length - 1];
            if (!z6bVar3.K) {
                z6bVar3.K = true;
                z6bVar3.requestLayout();
                z6bVar3.invalidate();
            }
        }
        if (this.y) {
            zae e = zae.e(4, oo6.M0(2131744787, null));
            e.s = true;
            arrayList.add(e);
        }
        zae e2 = zae.e(5, oo6.M0(2131744786, null));
        e2.s = true;
        arrayList.add(e2);
        kceVar.U();
        arrayList.add(zae.E(null));
        zae i4 = zae.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(zae.E(null));
        zae i5 = zae.i(13, oo6.M0(2131744756, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(zae.E(oo6.M0(2131744755, null)));
        r0();
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131744757, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        boolean z;
        int i = zaeVar.d;
        byte b = 1;
        if (i != 4) {
            if (i == 5) {
                LinkedHashSet linkedHashSet = eke.l;
                wp7.g1().edit().putInt("videoCaptionsEpoch", wp7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                kqb.M = null;
                kqb.N = null;
                eke.l.clear();
                mb2.d();
                int i2 = 0;
                while (i2 < 4) {
                    if (aee.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        ms7 b0 = ms7.b0(i2);
                        b0.a.b(new qq7(b0, new va((byte) 7, this, z2), (byte) 2));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                wp7.g1().edit().putBoolean("asr_live_text", !wp7.g1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                wp7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !aee.h(this.currentAccount).p()) {
                    p51 J = w51.b0(this).J(R.raw.star_premium_2, an.X2(oo6.M0(2131744732, null)), oo6.M0(2131743009, null), 2750, false, new w6b(this, b));
                    t41 t41Var = J.e;
                    if (t41Var instanceof w41) {
                        ((w41) t41Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.T(this.currentAccount)) {
                    return;
                }
                if (aee.h(this.currentAccount).p()) {
                    wp7.g1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (aee.h(i3).o()) {
                        q28.f(i3).k(q28.G1, new Object[0]);
                    }
                }
            } else {
                boolean X = DictationAsr.X();
                boolean z3 = !X;
                if (z3 != DictationAsr.X()) {
                    wp7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                    if (!X && DictationAsr.s()) {
                        DictationAsr.H(true);
                    }
                    if (X) {
                        for (xs3 xs3Var : DictationAsr.k0()) {
                            synchronized (xs3Var) {
                                DictationAsr.u0(xs3Var);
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

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    public final FrameLayout l0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = fqd.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(fqd.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, hyg.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(fqd.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        nj6 nj6Var = new nj6(parentActivity, getResourceProvider());
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setTextColor(fqd.u0(fqd.v6, getResourceProvider()));
        nj6Var.setLineSpacing(an.M(1.5f), 1.0f);
        nj6Var.setText(str2);
        linearLayout.addView(nj6Var, hyg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, hyg.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void n0(Context context) {
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = st3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        st3.d(linkedHashMap, i);
        st3.b(linkedHashMap);
        st3.e(linkedHashMap);
        if (context != null) {
            st3.c(linkedHashMap, context);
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
                    if (st3.i(str2, str) && !m0(str2, arrayList)) {
                        arrayList.add(str2);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str3 : c0) {
            if (!m0(str3, arrayList)) {
                arrayList.add(str3);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new z6b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            boolean z = i4 < strArr.length - 1;
            String t = mt3.t(strArr[i4]);
            z6b[] z6bVarArr = this.n;
            String str4 = strArr[i4];
            Context context2 = context;
            z6b z6bVar = new z6b(context2, str4, t != null ? t : str4, add, z);
            z6bVarArr[i4] = z6bVar;
            z6bVar.z0 = new oma((Object) this, (Object) z6bVar, (byte) 23);
            z6bVar.A0 = new w6b(this, (byte) 2);
            z6bVar.setOnClickListener(new o59(this, z6bVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void o0() {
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
            } else if (st3.i(strArr[i2], this.s)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || (J1 = this.a.J1((i = i2 + 100))) < 0) {
            return;
        }
        this.s = null;
        boolean z = this.a.getLayoutManager() instanceof vh6;
        za zaVar = this.a;
        if (z) {
            ((vh6) zaVar.getLayoutManager()).g1(J1, an.M(120.0f));
        } else {
            zaVar.B0(J1);
        }
        an.i3(new jr7(this, i, (byte) 23), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final void p0() {
        za zaVar;
        int J1;
        byte b = this.w;
        if (b == 0 || (zaVar = this.a) == null || (J1 = zaVar.J1(b)) < 0) {
            return;
        }
        this.w = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof vh6;
        za zaVar2 = this.a;
        if (z) {
            ((vh6) zaVar2.getLayoutManager()).g1(J1, an.M(120.0f));
        } else {
            zaVar2.B0(J1);
        }
        an.i3(new cz1(this, b, (byte) 6), 200L);
    }

    public final boolean q0() {
        return an.B(fqd.u0(fqd.X5, super.getResourceProvider())) < 0.5f;
    }

    public final void r0() {
        z6b z6bVar = this.h;
        if (z6bVar != null) {
            z6bVar.f();
        }
        for (z6b z6bVar2 : this.n) {
            if (z6bVar2 != null) {
                z6bVar2.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public a7b() {
        this.n = new z6b[0];
        this.r = new String[0];
        this.x = new w6b(this, (byte) 0);
    }
}
