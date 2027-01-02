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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pif extends nz0 implements fq7 {
    public final byte R1;
    public final kj7 S1;
    public final jj7 T1;
    public final zf8 U1;
    public final ij7 V1;
    public final cg2 W1;
    public final ls0 X1;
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
    public y1a i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public hg2 n2;
    public final wq9 o2;
    public int p2;
    public m95 q2;
    public final HashSet r2;
    public qjf s2;

    public pif(Activity activity, int i, d53 d53Var) {
        super((Context) activity, (e) null, true, false, (ave) d53Var);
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
        this.o2 = new wq9(this, (byte) 21);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = eve.b5;
        G(i2);
        this.r = false;
        this.R1 = (byte) 4;
        y1a y1aVar = this.i2;
        byte b2 = 1;
        if (y1aVar != null) {
            y1aVar.y = true;
        }
        ij7 ij7Var = new ij7(getContext(), d53Var, b2);
        this.V1 = ij7Var;
        ij7Var.setOnCloseClickListener(new iif(this, (byte) 10));
        ij7Var.setText(F0());
        ij7Var.setCloseImageVisible(false);
        ij7Var.f.c(false, 0.0f);
        this.n2 = new hg2(this, (byte) 4);
        jj7 jj7Var = new jj7(this, getContext(), d53Var, (byte) 1);
        this.T1 = jj7Var;
        fwe.h(i2, d53Var, jj7Var);
        jj7Var.setOnSearchTextChange(new jif(this, b2));
        hashSet.isEmpty();
        jj7Var.b.s(md6.M0(2131745365, null), false);
        zf8 zf8Var = new zf8((byte) 20, getContext(), this);
        this.U1 = zf8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(ij7Var, 0, f2i.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(jj7Var, f2i.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(zf8Var, f2i.f(1.0f, -1, 55, i5, 0, i5, 0));
        ls0 ls0Var = new ls0(getContext(), d53Var, (a89) null);
        this.X1 = ls0Var;
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        fwe.h(i2, d53Var, ls0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = eve.c6;
        km9 W = eve.W(eve.u0(i6, this.K0), 6, 6);
        bwe M = fwe.M(i6);
        linearLayout.setBackground(W);
        fwe.j(linearLayout, W, null, M, d53Var);
        cg2 cg2Var = new cg2(24, d53Var, activity);
        this.W1 = cg2Var;
        cg2Var.b(eve.xi, eve.d7, eve.e7);
        cg2Var.setDrawUnchecked(true);
        cg2Var.a(false, false);
        cg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(cg2Var, f2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        fwe.X(textView, eve.d5, d53Var);
        s98.l(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, f2i.t(-2, -2, 16, 9, 0, 0, 0));
        bai.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: nif
            public final /* synthetic */ pif b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pif pifVar = this.b;
                switch (b3) {
                    case 0:
                        pifVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = pifVar.R1;
                        ArrayList arrayList3 = pifVar.k2;
                        HashSet hashSet2 = pifVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (w8d w8dVar : pifVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(w8dVar.id))) {
                                        arrayList4.add(w8dVar);
                                    }
                                }
                                pm.x1(pifVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        qjf qjfVar = pifVar.s2;
                                        if (qjfVar != null) {
                                            cg2 cg2Var2 = pifVar.W1;
                                            qjfVar.a(Boolean.valueOf(cg2Var2 != null && cg2Var2.a.q), hashSet2);
                                            pifVar.s2 = null;
                                        }
                                        pifVar.dismiss();
                                        break;
                                    } else {
                                        List d = cp0.d(cp0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((w8d) arrayList4.get(0)).id;
                                            if (hif.b(j)) {
                                                b50.w(md6.a0(null, null, 2131743093, pth.s(j)), new d41(pifVar.c, pifVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                h05 h05Var = new h05(pifVar.getContext(), pifVar.a, j, d, new jif(pifVar, b5));
                                                h05Var.W0(false);
                                                h05Var.show();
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
        ls0Var.addView(linearLayout, f2i.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        kj7 kj7Var = new kj7(this, getContext(), d53Var, (byte) 1);
        this.S1 = kj7Var;
        ls0Var.setAlpha(0.0f);
        ls0Var.setVisibility(8);
        kj7Var.setOnClickListener(new View.OnClickListener(this) { // from class: nif
            public final /* synthetic */ pif b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                pif pifVar = this.b;
                switch (b32) {
                    case 0:
                        pifVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = pifVar.R1;
                        ArrayList arrayList3 = pifVar.k2;
                        HashSet hashSet2 = pifVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (w8d w8dVar : pifVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(w8dVar.id))) {
                                        arrayList4.add(w8dVar);
                                    }
                                }
                                pm.x1(pifVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        qjf qjfVar = pifVar.s2;
                                        if (qjfVar != null) {
                                            cg2 cg2Var2 = pifVar.W1;
                                            qjfVar.a(Boolean.valueOf(cg2Var2 != null && cg2Var2.a.q), hashSet2);
                                            pifVar.s2 = null;
                                        }
                                        pifVar.dismiss();
                                        break;
                                    } else {
                                        List d = cp0.d(cp0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((w8d) arrayList4.get(0)).id;
                                            if (hif.b(j)) {
                                                b50.w(md6.a0(null, null, 2131743093, pth.s(j)), new d41(pifVar.c, pifVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                h05 h05Var = new h05(pifVar.getContext(), pifVar.a, j, d, new jif(pifVar, b5));
                                                h05Var.W0(false);
                                                h05Var.show();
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
        ls0Var.addView(kj7Var, f2i.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(ls0Var, f2i.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, f2i.f(300.0f, -1, 87, i8, 0, i8, pm.M(68.0f)));
        y1a y1aVar2 = this.i2;
        a89 a89Var = this.m1;
        y1aVar2.n = arrayList;
        y1aVar2.f = a89Var;
        int i9 = this.v0;
        a89Var.setPadding(i9, 0, i9, pm.M(60.0f));
        this.m1.l(new uha(this, (byte) 18));
        this.m1.setOnItemClickListener(new oif(this, d53Var, i));
        this.m1.setOnItemLongClickListener(new oif(this));
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.m1.setItemAnimator(wb3Var);
        this.m1.i(new ys(this, (byte) 15));
        jj7Var.setText("");
        jj7Var.d.b(false);
        jj7Var.b(false, hashSet, new iif(this, (byte) 11), null);
        ij7Var.setText(F0());
        kz0 kz0Var = this.n1;
        if (kz0Var != null) {
            kz0Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(ut6.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override // ny0
    public final void C() {
        super.C();
        pm.r(this.o2);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        y1a y1aVar = new y1a(this.K0, getContext(), false);
        this.i2 = y1aVar;
        y1aVar.s = true;
        return y1aVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return md6.M0(2131749278, null);
            }
            if (b != 2) {
                return b != 4 ? md6.M0(2131749271, null) : md6.M0(2131742771, null);
            }
        }
        return md6.M0(2131749272, null);
    }

    @Override // nz0
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, pm.m - pm.M(8.0f)) + pm.M(8.0f);
        ij7 ij7Var = this.V1;
        ij7Var.setTranslationY(max);
        float translationY = ij7Var.getTranslationY() + ij7Var.getMeasuredHeight();
        jj7 jj7Var = this.T1;
        jj7Var.setTranslationY(translationY);
        float translationY2 = jj7Var.getTranslationY() + jj7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (jj7Var.getMeasuredHeight() + ij7Var.getMeasuredHeight())) - pm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            pm.i3(new iif(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            pm.i3(new iif(this, (byte) 4), 10L);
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

    @Override // ny0
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [kif] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kif] */
    public final x1a W0(x1a x1aVar) {
        w8d w8dVar = x1aVar.c;
        if (this.R1 != 4) {
            x1aVar.m = new ppe(this, w8dVar, (byte) 12);
            return x1aVar;
        }
        if (w8dVar == null) {
            return x1aVar;
        }
        final long j = w8dVar.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: kif
            public final /* synthetic */ pif b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                pif pifVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = pifVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        qjf qjfVar = pifVar.s2;
                        if (qjfVar != null) {
                            qjfVar.a(Boolean.FALSE, hashSet);
                            pifVar.s2 = null;
                        }
                        pifVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = pifVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        qjf qjfVar2 = pifVar.s2;
                        if (qjfVar2 != null) {
                            qjfVar2.a(Boolean.TRUE, hashSet2);
                            pifVar.s2 = null;
                        }
                        pifVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: kif
            public final /* synthetic */ pif b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                pif pifVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = pifVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        qjf qjfVar = pifVar.s2;
                        if (qjfVar != null) {
                            qjfVar.a(Boolean.FALSE, hashSet);
                            pifVar.s2 = null;
                        }
                        pifVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = pifVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        qjf qjfVar2 = pifVar.s2;
                        if (qjfVar2 != null) {
                            qjfVar2.a(Boolean.TRUE, hashSet2);
                            pifVar.s2 = null;
                        }
                        pifVar.dismiss();
                        break;
                }
            }
        };
        x1aVar.n = r2;
        x1aVar.o = r3;
        return x1aVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (rd7.w1(this.a).r4.O3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(wu2.r(this.a).i0);
            this.e2.putAll(wu2.r(this.a).k0);
            this.f2.addAll(wu2.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.R1 == 4 ? md6.H(',', "UserSelectorLimit", X0()) : md6.M0(2131753227, null);
        ave aveVar = this.K0;
        ey0 ey0Var = this.c;
        new d41(ey0Var, aveVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            ey0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        kj7 kj7Var = this.S1;
        kj7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131752566, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131749350, "GiftPremiumProceedBtn"));
        } else if (md6.a0) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) md6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
        }
        kj7Var.c(hashSet.size(), true);
        kj7Var.i(spannableStringBuilder, z, false);
        kj7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(boolean z, boolean z2) {
        int M;
        w8d f;
        float f2;
        float f3;
        long j;
        x1a x1aVar;
        int size;
        int i;
        int i2;
        int i3;
        y1a y1aVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            x8d c2 = rd7.w1(this.a).c2(yhf.h(this.a).e());
            if (c2 == null) {
                rd7.w1(this.a).i3(yhf.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && c2 != null && c2.birthday == null) {
                M = pm.M(50.0f);
                String M0 = md6.M0(2131749235, null);
                x1a x1aVar2 = new x1a(9, false);
                x1aVar2.h = (byte) 1;
                x1aVar2.i = R.drawable.menu_birthday;
                x1aVar2.f = M0;
                arrayList2.add(x1aVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = md6.M0(2131742766, null);
                x1a x1aVar3 = new x1a(9, false);
                x1aVar3.h = (byte) 3;
                x1aVar3.i = R.drawable.msg2_link2;
                x1aVar3.f = M02;
                arrayList2.add(x1aVar3);
            }
            if ((b == 0 || b == 2) && (f = yhf.h(this.a).f()) != null) {
                arrayList2.add(x1a.b(md6.M0(2131749977, null)));
                x1a c = x1a.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = md6.M0(2131749978, null);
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
                    rd7 w1 = rd7.w1(this.a);
                    ylc ylcVar = ((z1d) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    w8d b2 = w1.b2(Long.valueOf(ylcVar.user_id));
                    if (b2 != null) {
                        long j2 = b2.id;
                        if (j2 != 0 && !b2.self && !b2.bot && !hif.C(j2) && !hif.z(b2) && !hashSet.contains(Long.valueOf(b2.id))) {
                            if (hashSet2.contains(Long.valueOf(b2.id))) {
                                arrayList3.add(Long.valueOf(b2.id));
                            }
                            M += pm.M(56.0f);
                            x1a c3 = x1a.c(b2, hashSet2.contains(Long.valueOf(b2.id)));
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
                    x1aVar = x1a.b(md6.M0(2131749361, null));
                    arrayList2.add(x1aVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.f2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (ppb ppbVar : (List) this.e2.get(str)) {
                            long e = yhf.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = ppbVar.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                w8d b22 = rd7.w1(this.a).b2(Long.valueOf(ppbVar.user_id));
                                if (b22 == null || b22.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!hif.C(b22.id)) {
                                        int M2 = pm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(b22.id))) {
                                            arrayList3.add(Long.valueOf(b22.id));
                                        }
                                        x1a c4 = x1a.c(b22, hashSet2.contains(Long.valueOf(b22.id)));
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
                            x1a x1aVar4 = new x1a(7, false);
                            x1aVar4.f = upperCase;
                            arrayList2.add(x1aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (x1aVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = md6.M0(2131751380, null);
                        ppe ppeVar = new ppe(this, arrayList3, (byte) 11);
                        x1aVar.g = M03;
                        x1aVar.l = ppeVar;
                    }
                    i2 = M;
                }
            }
            x1aVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (x1aVar != null) {
                String M032 = md6.M0(2131751380, null);
                ppe ppeVar2 = new ppe(this, arrayList3, (byte) 11);
                x1aVar.g = M032;
                x1aVar.l = ppeVar2;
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
                if (tLObject instanceof w8d) {
                    w8d w8dVar = (w8d) tLObject;
                    if (!w8dVar.bot && !hif.C(w8dVar.id)) {
                        long j4 = w8dVar.id;
                        i2 += pm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(w8dVar.id))) {
                            x1a c5 = x1a.c(w8dVar, hashSet2.contains(Long.valueOf(j4)));
                            W0(c5);
                            arrayList2.add(c5);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new x1a(5, false));
            i2 += pm.M(150.0f);
        }
        int max = Math.max(0, ((int) (pm.q.y * 0.6f)) - i2);
        x1a x1aVar5 = new x1a(-1, false);
        x1aVar5.k = max;
        arrayList2.add(x1aVar5);
        if (!z2 || (y1aVar = this.i2) == null) {
            return;
        }
        if (z) {
            y1aVar.E(arrayList, arrayList2);
        } else {
            y1aVar.f();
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
            a89 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof p2a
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
            x1a r3 = (x1a) r3
            p2a r4 = (p2a) r4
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
            y1a r11 = r9.i2
            r11.m(r0, r2)
            y1a r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pif.c1(boolean, boolean):void");
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V2) {
            dismiss();
            return;
        }
        if (i == jq7.N) {
            pm.h3(new iif(this, (byte) 0));
        } else if (i == jq7.U0) {
            pm.h3(new iif(this, (byte) 7));
        } else if (i == jq7.G0) {
            pm.h3(new iif(this, (byte) 9));
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        pm.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        a89 a89Var = this.m1;
        if (a89Var != null) {
            for (int i = 0; i < a89Var.getChildCount(); i++) {
                try {
                    a89Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.a).b(this, jq7.V2);
        jq7.f(this.a).b(this, jq7.G0);
        jq7.f(this.a).b(this, jq7.N);
        jq7.f(this.a).b(this, jq7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.a).n(this, jq7.V2);
        jq7.f(this.a).n(this, jq7.G0);
        jq7.f(this.a).n(this, jq7.N);
        jq7.f(this.a).n(this, jq7.U0);
    }
}
