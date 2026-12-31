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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qif extends sz0 implements ss7 {
    public final byte R1;
    public final zl7 S1;
    public final yl7 T1;
    public final ti8 U1;
    public final xl7 V1;
    public final xg2 W1;
    public final os0 X1;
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
    public j6a i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public ch2 n2;
    public final o6a o2;
    public int p2;
    public ib5 q2;
    public final HashSet r2;
    public rjf s2;

    public qif(Activity activity, int i, i63 i63Var) {
        super((Context) activity, (e) null, true, false, (wue) i63Var);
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
        this.j2 = pm.M(120.0f);
        this.k2 = new ArrayList();
        final byte b = 0;
        this.l2 = false;
        this.o2 = new o6a(this, (byte) 17);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = ave.b5;
        F(i2);
        this.r = false;
        this.R1 = (byte) 4;
        j6a j6aVar = this.i2;
        byte b2 = 1;
        if (j6aVar != null) {
            j6aVar.y = true;
        }
        xl7 xl7Var = new xl7(getContext(), i63Var, b2);
        this.V1 = xl7Var;
        xl7Var.setOnCloseClickListener(new jif(this, (byte) 10));
        xl7Var.setText(E0());
        xl7Var.setCloseImageVisible(false);
        xl7Var.f.c(false, 0.0f);
        this.n2 = new ch2(this, (byte) 4);
        yl7 yl7Var = new yl7(this, getContext(), i63Var, (byte) 1);
        this.T1 = yl7Var;
        bwe.h(i2, i63Var, yl7Var);
        yl7Var.setOnSearchTextChange(new kif(this, b2));
        hashSet.isEmpty();
        yl7Var.b.s(rf6.M0(2131745365, null), false);
        ti8 ti8Var = new ti8((byte) 19, getContext(), this);
        this.U1 = ti8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(xl7Var, 0, g2i.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(yl7Var, g2i.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(ti8Var, g2i.f(1.0f, -1, 55, i5, 0, i5, 0));
        os0 os0Var = new os0(getContext(), i63Var, (rb9) null);
        this.X1 = os0Var;
        os0Var.setClickable(true);
        os0Var.setOrientation(1);
        os0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        bwe.h(i2, i63Var, os0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = ave.c6;
        rq9 W = ave.W(ave.u0(i6, this.K0), 6, 6);
        xve M = bwe.M(i6);
        linearLayout.setBackground(W);
        bwe.j(linearLayout, W, null, M, i63Var);
        xg2 xg2Var = new xg2(24, i63Var, activity);
        this.W1 = xg2Var;
        xg2Var.b(ave.xi, ave.d7, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        bwe.X(textView, ave.d5, i63Var);
        os2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        u8i.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: oif
            public final /* synthetic */ qif b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                qif qifVar = this.b;
                switch (b3) {
                    case 0:
                        qifVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = qifVar.R1;
                        ArrayList arrayList3 = qifVar.k2;
                        HashSet hashSet2 = qifVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (s8d s8dVar : qifVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(s8dVar.id))) {
                                        arrayList4.add(s8dVar);
                                    }
                                }
                                pm.x1(qifVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        rjf rjfVar = qifVar.s2;
                                        if (rjfVar != null) {
                                            xg2 xg2Var2 = qifVar.W1;
                                            rjfVar.a(Boolean.valueOf(xg2Var2 != null && xg2Var2.a.q), hashSet2);
                                            qifVar.s2 = null;
                                        }
                                        qifVar.dismiss();
                                        break;
                                    } else {
                                        List d = fp0.d(fp0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((s8d) arrayList4.get(0)).id;
                                            if (iif.b(j)) {
                                                c50.w(rf6.a0(null, null, 2131743155, nth.s(j)), new j41(qifVar.c, qifVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                d25 d25Var = new d25(qifVar.getContext(), qifVar.a, j, d, new kif(qifVar, b5));
                                                d25Var.W0(false);
                                                d25Var.show();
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
        os0Var.addView(linearLayout, g2i.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        zl7 zl7Var = new zl7(this, getContext(), i63Var, (byte) 1);
        this.S1 = zl7Var;
        os0Var.setAlpha(0.0f);
        os0Var.setVisibility(8);
        zl7Var.setOnClickListener(new View.OnClickListener(this) { // from class: oif
            public final /* synthetic */ qif b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                qif qifVar = this.b;
                switch (b32) {
                    case 0:
                        qifVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = qifVar.R1;
                        ArrayList arrayList3 = qifVar.k2;
                        HashSet hashSet2 = qifVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (s8d s8dVar : qifVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(s8dVar.id))) {
                                        arrayList4.add(s8dVar);
                                    }
                                }
                                pm.x1(qifVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        rjf rjfVar = qifVar.s2;
                                        if (rjfVar != null) {
                                            xg2 xg2Var2 = qifVar.W1;
                                            rjfVar.a(Boolean.valueOf(xg2Var2 != null && xg2Var2.a.q), hashSet2);
                                            qifVar.s2 = null;
                                        }
                                        qifVar.dismiss();
                                        break;
                                    } else {
                                        List d = fp0.d(fp0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((s8d) arrayList4.get(0)).id;
                                            if (iif.b(j)) {
                                                c50.w(rf6.a0(null, null, 2131743155, nth.s(j)), new j41(qifVar.c, qifVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                d25 d25Var = new d25(qifVar.getContext(), qifVar.a, j, d, new kif(qifVar, b5));
                                                d25Var.W0(false);
                                                d25Var.show();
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
        os0Var.addView(zl7Var, g2i.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(os0Var, g2i.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, g2i.f(300.0f, -1, 87, i8, 0, i8, pm.M(68.0f)));
        j6a j6aVar2 = this.i2;
        rb9 rb9Var = this.m1;
        j6aVar2.n = arrayList;
        j6aVar2.f = rb9Var;
        int i9 = this.v0;
        rb9Var.setPadding(i9, 0, i9, pm.M(60.0f));
        this.m1.l(new pma(this, (byte) 18));
        this.m1.setOnItemClickListener(new pif(this, i63Var, i));
        this.m1.setOnItemLongClickListener(new pif(this));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.m1.setItemAnimator(ad3Var);
        this.m1.i(new ys(this, (byte) 15));
        yl7Var.setText("");
        yl7Var.d.b(false);
        yl7Var.b(false, hashSet, new jif(this, (byte) 11), null);
        xl7Var.setText(E0());
        pz0 pz0Var = this.n1;
        if (pz0Var != null) {
            pz0Var.setTitle(E0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(cw6.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        j6a j6aVar = new j6a(this.K0, getContext(), false);
        this.i2 = j6aVar;
        j6aVar.s = true;
        return j6aVar;
    }

    @Override // sy0
    public final void C() {
        super.C();
        pm.r(this.o2);
    }

    @Override // sz0
    public final CharSequence E0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return rf6.M0(2131749278, null);
            }
            if (b != 2) {
                return b != 4 ? rf6.M0(2131749271, null) : rf6.M0(2131742833, null);
            }
        }
        return rf6.M0(2131749272, null);
    }

    @Override // sz0
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, pm.m - pm.M(8.0f)) + pm.M(8.0f);
        xl7 xl7Var = this.V1;
        xl7Var.setTranslationY(max);
        float translationY = xl7Var.getTranslationY() + xl7Var.getMeasuredHeight();
        yl7 yl7Var = this.T1;
        yl7Var.setTranslationY(translationY);
        float translationY2 = yl7Var.getTranslationY() + yl7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (yl7Var.getMeasuredHeight() + xl7Var.getMeasuredHeight())) - pm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            pm.i3(new jif(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            pm.i3(new jif(this, (byte) 4), 10L);
        }
    }

    public final void V0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.T1.setText("");
        pm.r(this.o2);
        b1(true, true);
    }

    @Override // sy0
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [lif] */
    /* JADX WARN: Type inference failed for: r3v1, types: [lif] */
    public final i6a W0(i6a i6aVar) {
        s8d s8dVar = i6aVar.c;
        if (this.R1 != 4) {
            i6aVar.m = new kpe(this, s8dVar, (byte) 12);
            return i6aVar;
        }
        if (s8dVar == null) {
            return i6aVar;
        }
        final long j = s8dVar.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: lif
            public final /* synthetic */ qif b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                qif qifVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = qifVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        rjf rjfVar = qifVar.s2;
                        if (rjfVar != null) {
                            rjfVar.a(Boolean.FALSE, hashSet);
                            qifVar.s2 = null;
                        }
                        qifVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = qifVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        rjf rjfVar2 = qifVar.s2;
                        if (rjfVar2 != null) {
                            rjfVar2.a(Boolean.TRUE, hashSet2);
                            qifVar.s2 = null;
                        }
                        qifVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: lif
            public final /* synthetic */ qif b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                qif qifVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = qifVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        rjf rjfVar = qifVar.s2;
                        if (rjfVar != null) {
                            rjfVar.a(Boolean.FALSE, hashSet);
                            qifVar.s2 = null;
                        }
                        qifVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = qifVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        rjf rjfVar2 = qifVar.s2;
                        if (rjfVar2 != null) {
                            rjfVar2.a(Boolean.TRUE, hashSet2);
                            qifVar.s2 = null;
                        }
                        qifVar.dismiss();
                        break;
                }
            }
        };
        i6aVar.n = r2;
        i6aVar.o = r3;
        return i6aVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (gg7.w1(this.a).r4.O3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(uv2.r(this.a).i0);
            this.e2.putAll(uv2.r(this.a).k0);
            this.f2.addAll(uv2.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.R1 == 4 ? rf6.H(',', "UserSelectorLimit", X0()) : rf6.M0(2131753227, null);
        wue wueVar = this.K0;
        jy0 jy0Var = this.c;
        new j41(jy0Var, wueVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            jy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        zl7 zl7Var = this.S1;
        zl7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131752566, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131749350, "GiftPremiumProceedBtn"));
        } else if (rf6.a0) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) rf6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
        }
        zl7Var.c(hashSet.size(), true);
        zl7Var.i(spannableStringBuilder, z, false);
        zl7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(boolean z, boolean z2) {
        int M;
        s8d f;
        float f2;
        float f3;
        long j;
        i6a i6aVar;
        int size;
        int i;
        int i2;
        int i3;
        j6a j6aVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            t8d c2 = gg7.w1(this.a).c2(zhf.h(this.a).e());
            if (c2 == null) {
                gg7.w1(this.a).i3(zhf.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && c2 != null && c2.birthday == null) {
                M = pm.M(50.0f);
                String M0 = rf6.M0(2131749235, null);
                i6a i6aVar2 = new i6a(9, false);
                i6aVar2.h = (byte) 1;
                i6aVar2.i = R.drawable.menu_birthday;
                i6aVar2.f = M0;
                arrayList2.add(i6aVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = rf6.M0(2131742828, null);
                i6a i6aVar3 = new i6a(9, false);
                i6aVar3.h = (byte) 3;
                i6aVar3.i = R.drawable.msg2_link2;
                i6aVar3.f = M02;
                arrayList2.add(i6aVar3);
            }
            if ((b == 0 || b == 2) && (f = zhf.h(this.a).f()) != null) {
                arrayList2.add(i6a.b(rf6.M0(2131749977, null)));
                i6a c = i6a.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = rf6.M0(2131749978, null);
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
                    gg7 w1 = gg7.w1(this.a);
                    bnc bncVar = ((v1d) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    s8d b2 = w1.b2(Long.valueOf(bncVar.user_id));
                    if (b2 != null) {
                        long j2 = b2.id;
                        if (j2 != 0 && !b2.self && !b2.bot && !iif.C(j2) && !iif.z(b2) && !hashSet.contains(Long.valueOf(b2.id))) {
                            if (hashSet2.contains(Long.valueOf(b2.id))) {
                                arrayList3.add(Long.valueOf(b2.id));
                            }
                            M += pm.M(56.0f);
                            i6a c3 = i6a.c(b2, hashSet2.contains(Long.valueOf(b2.id)));
                            W0(c3);
                            arrayList5.add(c3);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += pm.M(32.0f);
                    i6aVar = i6a.b(rf6.M0(2131749361, null));
                    arrayList2.add(i6aVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.f2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (jub jubVar : (List) this.e2.get(str)) {
                            long e = zhf.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = jubVar.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                s8d b22 = gg7.w1(this.a).b2(Long.valueOf(jubVar.user_id));
                                if (b22 == null || b22.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!iif.C(b22.id)) {
                                        int M2 = pm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(b22.id))) {
                                            arrayList3.add(Long.valueOf(b22.id));
                                        }
                                        i6a c4 = i6a.c(b22, hashSet2.contains(Long.valueOf(b22.id)));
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
                            M = pm.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            i6a i6aVar4 = new i6a(7, false);
                            i6aVar4.f = upperCase;
                            arrayList2.add(i6aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (i6aVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = rf6.M0(2131751380, null);
                        kpe kpeVar = new kpe(this, arrayList3, (byte) 11);
                        i6aVar.g = M03;
                        i6aVar.l = kpeVar;
                    }
                    i2 = M;
                }
            }
            i6aVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (i6aVar != null) {
                String M032 = rf6.M0(2131751380, null);
                kpe kpeVar2 = new kpe(this, arrayList3, (byte) 11);
                i6aVar.g = M032;
                i6aVar.l = kpeVar2;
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
                if (tLObject instanceof s8d) {
                    s8d s8dVar = (s8d) tLObject;
                    if (!s8dVar.bot && !iif.C(s8dVar.id)) {
                        long j4 = s8dVar.id;
                        i2 += pm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(s8dVar.id))) {
                            i6a c5 = i6a.c(s8dVar, hashSet2.contains(Long.valueOf(j4)));
                            W0(c5);
                            arrayList2.add(c5);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new i6a(5, false));
            i2 += pm.M(150.0f);
        }
        int max = Math.max(0, ((int) (pm.q.y * 0.6f)) - i2);
        i6a i6aVar5 = new i6a(-1, false);
        i6aVar5.k = max;
        arrayList2.add(i6aVar5);
        if (!z2 || (j6aVar = this.i2) == null) {
            return;
        }
        if (z) {
            j6aVar.E(arrayList, arrayList2);
        } else {
            j6aVar.f();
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
            rb9 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof b7a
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
            i6a r3 = (i6a) r3
            b7a r4 = (b7a) r4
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
            j6a r11 = r9.i2
            r11.m(r0, r2)
            j6a r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qif.c1(boolean, boolean):void");
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V2) {
            dismiss();
            return;
        }
        if (i == ws7.N) {
            pm.h3(new jif(this, (byte) 0));
        } else if (i == ws7.U0) {
            pm.h3(new jif(this, (byte) 7));
        } else if (i == ws7.G0) {
            pm.h3(new jif(this, (byte) 9));
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        pm.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override // sy0
    public final void l0() {
        super.l0();
        rb9 rb9Var = this.m1;
        if (rb9Var != null) {
            for (int i = 0; i < rb9Var.getChildCount(); i++) {
                try {
                    rb9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.V2);
        ws7.f(this.a).b(this, ws7.G0);
        ws7.f(this.a).b(this, ws7.N);
        ws7.f(this.a).b(this, ws7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.V2);
        ws7.f(this.a).n(this, ws7.G0);
        ws7.f(this.a).n(this, ws7.N);
        ws7.f(this.a).n(this, ws7.U0);
    }
}
