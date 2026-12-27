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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gge extends e11 implements a38 {
    public final byte R1;
    public final ew7 S1;
    public final dw7 T1;
    public final u79 U1;
    public final cw7 V1;
    public final wk2 W1;
    public final vt0 X1;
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
    public ska i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public bl2 n2;
    public final d3b o2;
    public int p2;
    public ei5 q2;
    public final HashSet r2;
    public jhe s2;

    public gge(Activity activity, int i, ta3 ta3Var) {
        super((Context) activity, (e) null, true, false, (krd) ta3Var);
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
        this.j2 = an.M(120.0f);
        this.k2 = new ArrayList();
        final byte b = 0;
        this.l2 = false;
        this.o2 = new d3b(this, (byte) 12);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = ord.b5;
        G(i2);
        this.r = false;
        this.R1 = (byte) 4;
        ska skaVar = this.i2;
        byte b2 = 1;
        if (skaVar != null) {
            skaVar.y = true;
        }
        cw7 cw7Var = new cw7(getContext(), ta3Var, b2);
        this.V1 = cw7Var;
        cw7Var.setOnCloseClickListener(new age(this, (byte) 10));
        cw7Var.setText(F0());
        cw7Var.setCloseImageVisible(false);
        cw7Var.f.c(false, 0.0f);
        this.n2 = new bl2(this, (byte) 4);
        dw7 dw7Var = new dw7(this, getContext(), ta3Var, b2);
        this.T1 = dw7Var;
        qsd.h(i2, ta3Var, dw7Var);
        dw7Var.setOnSearchTextChange(new bge(this, b2));
        hashSet.isEmpty();
        dw7Var.b.s(qo6.M0(2131745398, null), false);
        u79 u79Var = new u79((byte) 16, getContext(), this);
        this.U1 = u79Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(cw7Var, 0, tzg.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(dw7Var, tzg.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(u79Var, tzg.f(1.0f, -1, 55, i5, 0, i5, 0));
        vt0 vt0Var = new vt0(getContext(), ta3Var, (oo9) null);
        this.X1 = vt0Var;
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(10.0f));
        qsd.h(i2, ta3Var, vt0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = ord.c6;
        e4a W = ord.W(ord.u0(i6, this.K0), 6, 6);
        msd M = qsd.M(i6);
        linearLayout.setBackground(W);
        qsd.j(linearLayout, W, null, M, ta3Var);
        wk2 wk2Var = new wk2(24, ta3Var, activity);
        this.W1 = wk2Var;
        wk2Var.b(ord.xi, ord.d7, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(false, false);
        wk2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(wk2Var, tzg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        qsd.X(textView, ord.d5, ta3Var);
        sw2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        m6h.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ege
            public final /* synthetic */ gge b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                gge ggeVar = this.b;
                switch (b3) {
                    case 0:
                        ggeVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = ggeVar.R1;
                        ArrayList arrayList3 = ggeVar.k2;
                        HashSet hashSet2 = ggeVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ggeVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                an.x1(ggeVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        jhe jheVar = ggeVar.s2;
                                        if (jheVar != null) {
                                            wk2 wk2Var2 = ggeVar.W1;
                                            jheVar.a(Boolean.valueOf(wk2Var2 != null && wk2Var2.a.q), hashSet2);
                                            ggeVar.s2 = null;
                                        }
                                        ggeVar.dismiss();
                                        break;
                                    } else {
                                        List d = jq0.d(jq0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (zfe.b(j)) {
                                                w50.w(qo6.a0(null, null, 2131743191, dm3.s(j)), new x51(ggeVar.c, ggeVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                x85 x85Var = new x85(ggeVar.getContext(), ggeVar.a, j, d, new bge(ggeVar, b5));
                                                x85Var.W0(false);
                                                x85Var.show();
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
        vt0Var.addView(linearLayout, tzg.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        ew7 ew7Var = new ew7(this, getContext(), ta3Var, (byte) 1);
        this.S1 = ew7Var;
        vt0Var.setAlpha(0.0f);
        vt0Var.setVisibility(8);
        ew7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ege
            public final /* synthetic */ gge b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                gge ggeVar = this.b;
                switch (b32) {
                    case 0:
                        ggeVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = ggeVar.R1;
                        ArrayList arrayList3 = ggeVar.k2;
                        HashSet hashSet2 = ggeVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ggeVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                an.x1(ggeVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        jhe jheVar = ggeVar.s2;
                                        if (jheVar != null) {
                                            wk2 wk2Var2 = ggeVar.W1;
                                            jheVar.a(Boolean.valueOf(wk2Var2 != null && wk2Var2.a.q), hashSet2);
                                            ggeVar.s2 = null;
                                        }
                                        ggeVar.dismiss();
                                        break;
                                    } else {
                                        List d = jq0.d(jq0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (zfe.b(j)) {
                                                w50.w(qo6.a0(null, null, 2131743191, dm3.s(j)), new x51(ggeVar.c, ggeVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                x85 x85Var = new x85(ggeVar.getContext(), ggeVar.a, j, d, new bge(ggeVar, b5));
                                                x85Var.W0(false);
                                                x85Var.show();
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
        vt0Var.addView(ew7Var, tzg.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(vt0Var, tzg.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, tzg.f(300.0f, -1, 87, i8, 0, i8, an.M(68.0f)));
        ska skaVar2 = this.i2;
        oo9 oo9Var = this.m1;
        skaVar2.n = arrayList;
        skaVar2.f = oo9Var;
        int i9 = this.v0;
        oo9Var.setPadding(i9, 0, i9, an.M(60.0f));
        byte b4 = 11;
        this.m1.l(new ncb(this, b4));
        this.m1.setOnItemClickListener(new fge(this, ta3Var, i));
        this.m1.setOnItemLongClickListener(new fge(this));
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.m1.setItemAnimator(lh3Var);
        this.m1.i(new kt(this, (byte) 14));
        dw7Var.setText("");
        dw7Var.d.b(false);
        dw7Var.b(false, hashSet, new age(this, b4), null);
        cw7Var.setText(F0());
        a11 a11Var = this.n1;
        if (a11Var != null) {
            a11Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(q57.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override // d01
    public final void C() {
        super.C();
        an.r(this.o2);
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        ska skaVar = new ska(this.K0, getContext(), false);
        this.i2 = skaVar;
        skaVar.s = true;
        return skaVar;
    }

    @Override // e11
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return qo6.M0(2131749278, null);
            }
            if (b != 2) {
                return b != 4 ? qo6.M0(2131749271, null) : qo6.M0(2131742870, null);
            }
        }
        return qo6.M0(2131749272, null);
    }

    @Override // e11
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, an.m - an.M(8.0f)) + an.M(8.0f);
        cw7 cw7Var = this.V1;
        cw7Var.setTranslationY(max);
        float translationY = cw7Var.getTranslationY() + cw7Var.getMeasuredHeight();
        dw7 dw7Var = this.T1;
        dw7Var.setTranslationY(translationY);
        float translationY2 = dw7Var.getTranslationY() + dw7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (dw7Var.getMeasuredHeight() + cw7Var.getMeasuredHeight())) - an.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            an.i3(new age(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            an.i3(new age(this, (byte) 4), 10L);
        }
    }

    public final void V0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.T1.setText("");
        an.r(this.o2);
        b1(true, true);
    }

    @Override // d01
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [cge] */
    /* JADX WARN: Type inference failed for: r3v1, types: [cge] */
    public final rka W0(rka rkaVar) {
        TLRPC.User user = rkaVar.c;
        if (this.R1 != 4) {
            rkaVar.m = new tld(this, user, (byte) 13);
            return rkaVar;
        }
        if (user == null) {
            return rkaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: cge
            public final /* synthetic */ gge b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                gge ggeVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = ggeVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        jhe jheVar = ggeVar.s2;
                        if (jheVar != null) {
                            jheVar.a(Boolean.FALSE, hashSet);
                            ggeVar.s2 = null;
                        }
                        ggeVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = ggeVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        jhe jheVar2 = ggeVar.s2;
                        if (jheVar2 != null) {
                            jheVar2.a(Boolean.TRUE, hashSet2);
                            ggeVar.s2 = null;
                        }
                        ggeVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: cge
            public final /* synthetic */ gge b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                gge ggeVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = ggeVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        jhe jheVar = ggeVar.s2;
                        if (jheVar != null) {
                            jheVar.a(Boolean.FALSE, hashSet);
                            ggeVar.s2 = null;
                        }
                        ggeVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = ggeVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        jhe jheVar2 = ggeVar.s2;
                        if (jheVar2 != null) {
                            jheVar2.a(Boolean.TRUE, hashSet2);
                            ggeVar.s2 = null;
                        }
                        ggeVar.dismiss();
                        break;
                }
            }
        };
        rkaVar.n = r2;
        rkaVar.o = r3;
        return rkaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (kq7.w1(this.a).r4.N3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(b03.r(this.a).i0);
            this.e2.putAll(b03.r(this.a).k0);
            this.f2.addAll(b03.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.R1 == 4 ? qo6.H(',', "UserSelectorLimit", X0()) : qo6.M0(2131753227, null);
        krd krdVar = this.K0;
        uz0 uz0Var = this.c;
        new x51(uz0Var, krdVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            uz0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        ew7 ew7Var = this.S1;
        ew7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) qo6.M0(2131752566, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749350, "GiftPremiumProceedBtn"));
        } else if (qo6.a0) {
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
        }
        ew7Var.c(hashSet.size(), true);
        ew7Var.i(spannableStringBuilder, z, false);
        ew7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(boolean z, boolean z2) {
        int M;
        TLRPC.User f;
        float f2;
        float f3;
        long j;
        rka rkaVar;
        int size;
        int i;
        int i2;
        int i3;
        ska skaVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            TLRPC.UserFull c2 = kq7.w1(this.a).c2(mfe.h(this.a).e());
            if (c2 == null) {
                kq7.w1(this.a).k3(mfe.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && c2 != null && c2.birthday == null) {
                M = an.M(50.0f);
                String M0 = qo6.M0(2131749235, null);
                rka rkaVar2 = new rka(9, false);
                rkaVar2.h = (byte) 1;
                rkaVar2.i = R.drawable.menu_birthday;
                rkaVar2.f = M0;
                arrayList2.add(rkaVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = qo6.M0(2131742865, null);
                rka rkaVar3 = new rka(9, false);
                rkaVar3.h = (byte) 3;
                rkaVar3.i = R.drawable.msg2_link2;
                rkaVar3.f = M02;
                arrayList2.add(rkaVar3);
            }
            if ((b == 0 || b == 2) && (f = mfe.h(this.a).f()) != null) {
                arrayList2.add(rka.b(qo6.M0(2131749977, null)));
                rka c = rka.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = qo6.M0(2131749978, null);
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
                    kq7 w1 = kq7.w1(this.a);
                    TLRPC.Peer peer = ((t9c) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User b2 = w1.b2(Long.valueOf(peer.user_id));
                    if (b2 != null) {
                        long j2 = b2.id;
                        if (j2 != 0 && !b2.self && !b2.bot && !zfe.C(j2) && !zfe.z(b2) && !hashSet.contains(Long.valueOf(b2.id))) {
                            if (hashSet2.contains(Long.valueOf(b2.id))) {
                                arrayList3.add(Long.valueOf(b2.id));
                            }
                            M += an.M(56.0f);
                            rka c3 = rka.c(b2, hashSet2.contains(Long.valueOf(b2.id)));
                            W0(c3);
                            arrayList5.add(c3);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += an.M(32.0f);
                    rkaVar = rka.b(qo6.M0(2131749361, null));
                    arrayList2.add(rkaVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.f2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (TLRPC.TL_contact tL_contact : (List) this.e2.get(str)) {
                            long e = mfe.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User b22 = kq7.w1(this.a).b2(Long.valueOf(tL_contact.user_id));
                                if (b22 == null || b22.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!zfe.C(b22.id)) {
                                        int M2 = an.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(b22.id))) {
                                            arrayList3.add(Long.valueOf(b22.id));
                                        }
                                        rka c4 = rka.c(b22, hashSet2.contains(Long.valueOf(b22.id)));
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
                            M = an.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            rka rkaVar4 = new rka(7, false);
                            rkaVar4.f = upperCase;
                            arrayList2.add(rkaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (rkaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = qo6.M0(2131751380, null);
                        tld tldVar = new tld(this, arrayList3, (byte) 12);
                        rkaVar.g = M03;
                        rkaVar.l = tldVar;
                    }
                    i2 = M;
                }
            }
            rkaVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (rkaVar != null) {
                String M032 = qo6.M0(2131751380, null);
                tld tldVar2 = new tld(this, arrayList3, (byte) 12);
                rkaVar.g = M032;
                rkaVar.l = tldVar2;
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
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (!user.bot && !zfe.C(user.id)) {
                        long j4 = user.id;
                        i2 += an.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            rka c5 = rka.c(user, hashSet2.contains(Long.valueOf(j4)));
                            W0(c5);
                            arrayList2.add(c5);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new rka(5, false));
            i2 += an.M(150.0f);
        }
        int max = Math.max(0, ((int) (an.q.y * 0.6f)) - i2);
        rka rkaVar5 = new rka(-1, false);
        rkaVar5.k = max;
        arrayList2.add(rkaVar5);
        if (!z2 || (skaVar = this.i2) == null) {
            return;
        }
        if (z) {
            skaVar.E(arrayList, arrayList2);
        } else {
            skaVar.f();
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
            oo9 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof jla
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
            rka r3 = (rka) r3
            jla r4 = (jla) r4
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
            ska r11 = r9.i2
            r11.m(r0, r2)
            ska r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gge.c1(boolean, boolean):void");
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V2) {
            dismiss();
            return;
        }
        if (i == e38.N) {
            an.h3(new age(this, (byte) 0));
        } else if (i == e38.U0) {
            an.h3(new age(this, (byte) 7));
        } else if (i == e38.G0) {
            an.h3(new age(this, (byte) 9));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        an.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        oo9 oo9Var = this.m1;
        if (oo9Var != null) {
            for (int i = 0; i < oo9Var.getChildCount(); i++) {
                try {
                    oo9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).b(this, e38.V2);
        e38.f(this.a).b(this, e38.G0);
        e38.f(this.a).b(this, e38.N);
        e38.f(this.a).b(this, e38.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.V2);
        e38.f(this.a).n(this, e38.G0);
        e38.f(this.a).n(this, e38.N);
        e38.f(this.a).n(this, e38.U0);
    }
}
