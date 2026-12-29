// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class naf extends d01 implements ax7 {
    public final byte R1;
    public final fq7 S1;
    public final eq7 T1;
    public final vv8 U1;
    public final dq7 V1;
    public final ki2 W1;
    public final ys0 X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashSet a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final HashMap e2;
    public final ArrayList f2;
    public final LinkedHashMap g2;
    public String h2;
    public jca i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public pi2 n2;
    public final oca o2;
    public int p2;
    public ce5 q2;
    public final HashSet r2;
    public nbf s2;

    public naf(Activity activity, int i, x73 x73Var) {
        super((Context) activity, (e) null, true, false, (ule) x73Var);
        this.Y1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.Z1 = arrayList;
        HashSet hashSet = new HashSet();
        this.a2 = hashSet;
        this.b2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        this.d2 = new ArrayList();
        this.e2 = new HashMap();
        this.f2 = new ArrayList();
        this.g2 = new LinkedHashMap();
        this.j2 = nm.M(120.0f);
        this.k2 = new ArrayList();
        final byte b = 0;
        this.l2 = false;
        this.o2 = new oca(this, (byte) 16);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = yle.b5;
        F(i2);
        this.r = false;
        this.R1 = (byte) 4;
        jca jcaVar = this.i2;
        byte b2 = 1;
        if (jcaVar != null) {
            jcaVar.y = true;
        }
        dq7 dq7Var = new dq7(getContext(), x73Var, b2);
        this.V1 = dq7Var;
        dq7Var.setOnCloseClickListener(new gaf(this, (byte) 10));
        dq7Var.setText(F0());
        dq7Var.setCloseImageVisible(false);
        dq7Var.f.c(false, 0.0f);
        this.n2 = new pi2(this, (byte) 4);
        eq7 eq7Var = new eq7(this, getContext(), x73Var, (byte) 1);
        this.T1 = eq7Var;
        ane.h(i2, x73Var, eq7Var);
        eq7Var.setOnSearchTextChange(new haf(this, b2));
        hashSet.isEmpty();
        eq7Var.b.s(fj6.M0(2131745365, null), false);
        vv8 vv8Var = new vv8((byte) 17, getContext(), this);
        this.U1 = vv8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(dq7Var, 0, euh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(eq7Var, euh.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(vv8Var, euh.f(1.0f, -1, 55, i5, 0, i5, 0));
        ys0 ys0Var = new ys0(getContext(), x73Var, (ch9) null);
        this.X1 = ys0Var;
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        ane.h(i2, x73Var, ys0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = yle.c6;
        qw9 W = yle.W(yle.u0(i6, this.K0), 6, 6);
        wme M = ane.M(i6);
        linearLayout.setBackground(W);
        ane.j(linearLayout, W, null, M, x73Var);
        ki2 ki2Var = new ki2(24, x73Var, activity);
        this.W1 = ki2Var;
        ki2Var.b(yle.xi, yle.d7, yle.e7);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(false, false);
        ki2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ki2Var, euh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        ane.X(textView, yle.d5, x73Var);
        eu2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, euh.t(-2, -2, 16, 9, 0, 0, 0));
        u0i.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: laf
            public final /* synthetic */ naf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                naf nafVar = this.b;
                switch (b3) {
                    case 0:
                        nafVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = nafVar.R1;
                        ArrayList arrayList3 = nafVar.k2;
                        HashSet hashSet2 = nafVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (k2d k2dVar : nafVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(k2dVar.id))) {
                                        arrayList4.add(k2dVar);
                                    }
                                }
                                nm.x1(nafVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        nbf nbfVar = nafVar.s2;
                                        if (nbfVar != null) {
                                            ki2 ki2Var2 = nafVar.W1;
                                            nbfVar.a(Boolean.valueOf(ki2Var2 != null && ki2Var2.a.q), hashSet2);
                                            nafVar.s2 = null;
                                        }
                                        nafVar.dismiss();
                                        break;
                                    } else {
                                        List d = mp0.d(mp0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((k2d) arrayList4.get(0)).id;
                                            if (faf.b(j)) {
                                                h50.w(fj6.a0(null, null, 2131743157, gj3.s(j)), new v41(nafVar.c, nafVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                x45 x45Var = new x45(nafVar.getContext(), nafVar.a, j, d, new haf(nafVar, b5));
                                                x45Var.W0(false);
                                                x45Var.show();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ys0Var.addView(linearLayout, euh.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        fq7 fq7Var = new fq7(this, getContext(), x73Var, (byte) 1);
        this.S1 = fq7Var;
        ys0Var.setAlpha(0.0f);
        ys0Var.setVisibility(8);
        fq7Var.setOnClickListener(new View.OnClickListener(this) { // from class: laf
            public final /* synthetic */ naf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                naf nafVar = this.b;
                switch (b32) {
                    case 0:
                        nafVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = nafVar.R1;
                        ArrayList arrayList3 = nafVar.k2;
                        HashSet hashSet2 = nafVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (k2d k2dVar : nafVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(k2dVar.id))) {
                                        arrayList4.add(k2dVar);
                                    }
                                }
                                nm.x1(nafVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        nbf nbfVar = nafVar.s2;
                                        if (nbfVar != null) {
                                            ki2 ki2Var2 = nafVar.W1;
                                            nbfVar.a(Boolean.valueOf(ki2Var2 != null && ki2Var2.a.q), hashSet2);
                                            nafVar.s2 = null;
                                        }
                                        nafVar.dismiss();
                                        break;
                                    } else {
                                        List d = mp0.d(mp0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((k2d) arrayList4.get(0)).id;
                                            if (faf.b(j)) {
                                                h50.w(fj6.a0(null, null, 2131743157, gj3.s(j)), new v41(nafVar.c, nafVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                x45 x45Var = new x45(nafVar.getContext(), nafVar.a, j, d, new haf(nafVar, b5));
                                                x45Var.W0(false);
                                                x45Var.show();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ys0Var.addView(fq7Var, euh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(ys0Var, euh.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, euh.f(300.0f, -1, 87, i8, 0, i8, nm.M(68.0f)));
        jca jcaVar2 = this.i2;
        ch9 ch9Var = this.m1;
        jcaVar2.n = arrayList;
        jcaVar2.f = ch9Var;
        int i9 = this.v0;
        ch9Var.setPadding(i9, 0, i9, nm.M(60.0f));
        this.m1.l(new aua(this, (byte) 17));
        this.m1.setOnItemClickListener(new maf(this, x73Var, i));
        this.m1.setOnItemLongClickListener(new maf(this));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.m1.setItemAnimator(re3Var);
        this.m1.i(new ws(this, (byte) 14));
        eq7Var.setText("");
        eq7Var.d.b(false);
        eq7Var.b(false, hashSet, new gaf(this, (byte) 11), null);
        dq7Var.setText(F0());
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(zz6.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override // dz0
    public final void C() {
        super.C();
        nm.r(this.o2);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        jca jcaVar = new jca(this.K0, getContext(), false);
        this.i2 = jcaVar;
        jcaVar.s = true;
        return jcaVar;
    }

    @Override // d01
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return fj6.M0(2131749278, null);
            }
            if (b != 2) {
                return b != 4 ? fj6.M0(2131749271, null) : fj6.M0(2131742835, null);
            }
        }
        return fj6.M0(2131749272, null);
    }

    @Override // d01
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, nm.m - nm.M(8.0f)) + nm.M(8.0f);
        dq7 dq7Var = this.V1;
        dq7Var.setTranslationY(max);
        float translationY = dq7Var.getTranslationY() + dq7Var.getMeasuredHeight();
        eq7 eq7Var = this.T1;
        eq7Var.setTranslationY(translationY);
        float translationY2 = eq7Var.getTranslationY() + eq7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (eq7Var.getMeasuredHeight() + dq7Var.getMeasuredHeight())) - nm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            nm.i3(new gaf(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            nm.i3(new gaf(this, (byte) 4), 10L);
        }
    }

    public final void V0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.T1.setText("");
        nm.r(this.o2);
        b1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [iaf] */
    /* JADX WARN: Type inference failed for: r3v1, types: [iaf] */
    public final ica W0(ica icaVar) {
        k2d k2dVar = icaVar.c;
        if (this.R1 != 4) {
            icaVar.m = new hge(this, k2dVar, (byte) 13);
            return icaVar;
        }
        if (k2dVar == null) {
            return icaVar;
        }
        final long j = k2dVar.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: iaf
            public final /* synthetic */ naf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                naf nafVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = nafVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        nbf nbfVar = nafVar.s2;
                        if (nbfVar != null) {
                            nbfVar.a(Boolean.FALSE, hashSet);
                            nafVar.s2 = null;
                        }
                        nafVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = nafVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        nbf nbfVar2 = nafVar.s2;
                        if (nbfVar2 != null) {
                            nbfVar2.a(Boolean.TRUE, hashSet2);
                            nafVar.s2 = null;
                        }
                        nafVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: iaf
            public final /* synthetic */ naf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                naf nafVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = nafVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        nbf nbfVar = nafVar.s2;
                        if (nbfVar != null) {
                            nbfVar.a(Boolean.FALSE, hashSet);
                            nafVar.s2 = null;
                        }
                        nafVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = nafVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        nbf nbfVar2 = nafVar.s2;
                        if (nbfVar2 != null) {
                            nbfVar2.a(Boolean.TRUE, hashSet2);
                            nafVar.s2 = null;
                        }
                        nafVar.dismiss();
                        break;
                }
            }
        };
        icaVar.n = r2;
        icaVar.o = r3;
        return icaVar;
    }

    @Override // dz0
    public final void X(Configuration configuration) {
        b1(false, true);
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (mk7.w1(this.a).r4.O3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(jx2.r(this.a).i0);
            this.e2.putAll(jx2.r(this.a).k0);
            this.f2.addAll(jx2.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.R1 == 4 ? fj6.H(',', "UserSelectorLimit", X0()) : fj6.M0(2131753227, null);
        ule uleVar = this.K0;
        uy0 uy0Var = this.c;
        new v41(uy0Var, uleVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            uy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        fq7 fq7Var = this.S1;
        fq7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131752566, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749350, "GiftPremiumProceedBtn"));
        } else if (fj6.a0) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
        }
        fq7Var.c(hashSet.size(), true);
        fq7Var.i(spannableStringBuilder, z, false);
        fq7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(boolean z, boolean z2) {
        int M;
        k2d f;
        float f2;
        float f3;
        long j;
        ica icaVar;
        int size;
        int i;
        int i2;
        int i3;
        jca jcaVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            l2d c2 = mk7.w1(this.a).c2(t9f.h(this.a).e());
            if (c2 == null) {
                mk7.w1(this.a).i3(t9f.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && c2 != null && c2.birthday == null) {
                M = nm.M(50.0f);
                String M0 = fj6.M0(2131749235, null);
                ica icaVar2 = new ica(9, false);
                icaVar2.h = (byte) 1;
                icaVar2.i = R.drawable.menu_birthday;
                icaVar2.f = M0;
                arrayList2.add(icaVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = fj6.M0(2131742830, null);
                ica icaVar3 = new ica(9, false);
                icaVar3.h = (byte) 3;
                icaVar3.i = R.drawable.msg2_link2;
                icaVar3.f = M02;
                arrayList2.add(icaVar3);
            }
            if ((b == 0 || b == 2) && (f = t9f.h(this.a).f()) != null) {
                arrayList2.add(ica.b(fj6.M0(2131749977, null)));
                ica c = ica.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = fj6.M0(2131749978, null);
                arrayList2.add(c);
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.c2;
            if (arrayList4.isEmpty()) {
                f2 = 56.0f;
                f3 = 32.0f;
                j = 0;
            } else {
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                f2 = 56.0f;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    mk7 w1 = mk7.w1(this.a);
                    ukc ukcVar = ((mvc) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    k2d b2 = w1.b2(Long.valueOf(ukcVar.user_id));
                    if (b2 != null) {
                        long j2 = b2.id;
                        if (j2 != 0 && !b2.self && !b2.bot && !faf.C(j2) && !faf.z(b2) && !hashSet.contains(Long.valueOf(b2.id))) {
                            if (hashSet2.contains(Long.valueOf(b2.id))) {
                                arrayList3.add(Long.valueOf(b2.id));
                            }
                            M += nm.M(56.0f);
                            ica c3 = ica.c(b2, hashSet2.contains(Long.valueOf(b2.id)));
                            W0(c3);
                            arrayList5.add(c3);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += nm.M(32.0f);
                    icaVar = ica.b(fj6.M0(2131749361, null));
                    arrayList2.add(icaVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.f2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (zzb zzbVar : (List) this.e2.get(str)) {
                            long e = t9f.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = zzbVar.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                k2d b22 = mk7.w1(this.a).b2(Long.valueOf(zzbVar.user_id));
                                if (b22 == null || b22.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!faf.C(b22.id)) {
                                        int M2 = nm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(b22.id))) {
                                            arrayList3.add(Long.valueOf(b22.id));
                                        }
                                        ica c4 = ica.c(b22, hashSet2.contains(Long.valueOf(b22.id)));
                                        W0(c4);
                                        arrayList8.add(c4);
                                        arrayList7 = arrayList9;
                                        M = M2;
                                        size = i5;
                                    }
                                }
                            }
                            arrayList7 = arrayList9;
                            M = i3;
                            size = i5;
                        }
                        int i6 = M;
                        ArrayList arrayList10 = arrayList7;
                        int i7 = size;
                        if (arrayList8.isEmpty()) {
                            M = i6;
                        } else {
                            M = nm.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            ica icaVar4 = new ica(7, false);
                            icaVar4.f = upperCase;
                            arrayList2.add(icaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (icaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = fj6.M0(2131751380, null);
                        hge hgeVar = new hge(this, arrayList3, (byte) 12);
                        icaVar.g = M03;
                        icaVar.l = hgeVar;
                    }
                    i2 = M;
                }
            }
            icaVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (icaVar != null) {
                String M032 = fj6.M0(2131751380, null);
                hge hgeVar2 = new hge(this, arrayList3, (byte) 12);
                icaVar.g = M032;
                icaVar.l = hgeVar2;
            }
            i2 = M;
        } else {
            ArrayList arrayList11 = this.d2;
            int size3 = arrayList11.size();
            i2 = 0;
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList11.get(i8);
                i8++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof k2d) {
                    k2d k2dVar = (k2d) tLObject;
                    if (!k2dVar.bot && !faf.C(k2dVar.id)) {
                        long j4 = k2dVar.id;
                        i2 += nm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(k2dVar.id))) {
                            ica c5 = ica.c(k2dVar, hashSet2.contains(Long.valueOf(j4)));
                            W0(c5);
                            arrayList2.add(c5);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ica(5, false));
            i2 += nm.M(150.0f);
        }
        int max = Math.max(0, ((int) (nm.q.y * 0.6f)) - i2);
        ica icaVar5 = new ica(-1, false);
        icaVar5.k = max;
        arrayList2.add(icaVar5);
        if (!z2 || (jcaVar = this.i2) == null) {
            return;
        }
        if (z) {
            jcaVar.E(arrayList, arrayList2);
        } else {
            jcaVar.f();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v2 int, still in use, count: 2, list:
          (r5v2 int) from 0x003d: MOVE (r3v7 int) = (r5v2 int) (LINE:62)
          (r5v2 int) from 0x002a: MOVE (r2v4 int) = (r5v2 int) (LINE:43)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    public final void c1(boolean r10, boolean r11) {
        /*
            r9 = this;
            r9.b1(r10, r11)
            r11 = -1
            r0 = 0
            r2 = r11
            r1 = r0
            r3 = r1
        L8:
            ch9 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof bda
            if (r5 == 0) goto L3e
            int r5 = androidx.recyclerview.widget.RecyclerView.U(r4)
            int r6 = r5 + (-1)
            if (r6 < 0) goto L3e
            java.util.ArrayList r7 = r9.Z1
            int r8 = r7.size()
            if (r6 >= r8) goto L3e
            if (r2 != r11) goto L2b
            r2 = r5
        L2b:
            java.lang.Object r3 = r7.get(r6)
            ica r3 = (ica) r3
            bda r4 = (bda) r4
            boolean r3 = r3.j
            r4.c(r3, r10)
            r3 = 1065353216(0x3f800000, float:1.0)
            r4.i(r10, r3)
            r3 = r5
        L3e:
            int r1 = r1 + 1
            goto L8
        L41:
            if (r10 == 0) goto L52
            jca r11 = r9.i2
            r11.m(r0, r2)
            jca r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: naf.c1(boolean, boolean):void");
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V2) {
            dismiss();
            return;
        }
        if (i == ex7.N) {
            nm.h3(new gaf(this, (byte) 0));
        } else if (i == ex7.U0) {
            nm.h3(new gaf(this, (byte) 7));
        } else if (i == ex7.G0) {
            nm.h3(new gaf(this, (byte) 9));
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        nm.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        ch9 ch9Var = this.m1;
        if (ch9Var != null) {
            for (int i = 0; i < ch9Var.getChildCount(); i++) {
                try {
                    ch9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.V2);
        ex7.f(this.a).b(this, ex7.G0);
        ex7.f(this.a).b(this, ex7.N);
        ex7.f(this.a).b(this, ex7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.V2);
        ex7.f(this.a).n(this, ex7.G0);
        ex7.f(this.a).n(this, ex7.N);
        ex7.f(this.a).n(this, ex7.U0);
    }
}
