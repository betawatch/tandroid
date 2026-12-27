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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uee extends e11 implements m28 {
    public final byte R1;
    public final qv7 S1;
    public final pv7 T1;
    public final v69 U1;
    public final ov7 V1;
    public final vk2 W1;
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
    public rja i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public al2 n2;
    public final e2b o2;
    public int p2;
    public ci5 q2;
    public final HashSet r2;
    public xfe s2;

    public uee(Activity activity, int i, sa3 sa3Var) {
        super((Context) activity, (e) null, true, false, (bqd) sa3Var);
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
        this.o2 = new e2b(this, (byte) 12);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = fqd.b5;
        G(i2);
        this.r = false;
        this.R1 = (byte) 4;
        rja rjaVar = this.i2;
        byte b2 = 1;
        if (rjaVar != null) {
            rjaVar.y = true;
        }
        ov7 ov7Var = new ov7(getContext(), sa3Var, b2);
        this.V1 = ov7Var;
        ov7Var.setOnCloseClickListener(new oee(this, (byte) 10));
        ov7Var.setText(F0());
        ov7Var.setCloseImageVisible(false);
        ov7Var.f.c(false, 0.0f);
        this.n2 = new al2(this, (byte) 4);
        pv7 pv7Var = new pv7(this, getContext(), sa3Var, b2);
        this.T1 = pv7Var;
        hrd.h(i2, sa3Var, pv7Var);
        pv7Var.setOnSearchTextChange(new pee(this, b2));
        hashSet.isEmpty();
        pv7Var.b.s(oo6.M0(2131745398, null), false);
        v69 v69Var = new v69((byte) 16, getContext(), this);
        this.U1 = v69Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(ov7Var, 0, hyg.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(pv7Var, hyg.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(v69Var, hyg.f(1.0f, -1, 55, i5, 0, i5, 0));
        vt0 vt0Var = new vt0(getContext(), sa3Var, (pn9) null);
        this.X1 = vt0Var;
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(10.0f));
        hrd.h(i2, sa3Var, vt0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = fqd.c6;
        f3a W = fqd.W(fqd.u0(i6, this.K0), 6, 6);
        drd M = hrd.M(i6);
        linearLayout.setBackground(W);
        hrd.j(linearLayout, W, null, M, sa3Var);
        vk2 vk2Var = new vk2(24, sa3Var, activity);
        this.W1 = vk2Var;
        vk2Var.b(fqd.xi, fqd.d7, fqd.e7);
        vk2Var.setDrawUnchecked(true);
        vk2Var.a(false, false);
        vk2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(vk2Var, hyg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        hrd.X(textView, fqd.d5, sa3Var);
        rw2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, hyg.t(-2, -2, 16, 9, 0, 0, 0));
        y4h.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: see
            public final /* synthetic */ uee b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                uee ueeVar = this.b;
                switch (b3) {
                    case 0:
                        ueeVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = ueeVar.R1;
                        ArrayList arrayList3 = ueeVar.k2;
                        HashSet hashSet2 = ueeVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ueeVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                an.x1(ueeVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        xfe xfeVar = ueeVar.s2;
                                        if (xfeVar != null) {
                                            vk2 vk2Var2 = ueeVar.W1;
                                            xfeVar.a(Boolean.valueOf(vk2Var2 != null && vk2Var2.a.q), hashSet2);
                                            ueeVar.s2 = null;
                                        }
                                        ueeVar.dismiss();
                                        break;
                                    } else {
                                        List d = jq0.d(jq0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (nee.b(j)) {
                                                w50.w(oo6.a0(null, null, 2131743191, cm3.s(j)), new w51(ueeVar.c, ueeVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                w85 w85Var = new w85(ueeVar.getContext(), ueeVar.a, j, d, new pee(ueeVar, b5));
                                                w85Var.W0(false);
                                                w85Var.show();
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
        vt0Var.addView(linearLayout, hyg.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        qv7 qv7Var = new qv7(this, getContext(), sa3Var, (byte) 1);
        this.S1 = qv7Var;
        vt0Var.setAlpha(0.0f);
        vt0Var.setVisibility(8);
        qv7Var.setOnClickListener(new View.OnClickListener(this) { // from class: see
            public final /* synthetic */ uee b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                uee ueeVar = this.b;
                switch (b32) {
                    case 0:
                        ueeVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = ueeVar.R1;
                        ArrayList arrayList3 = ueeVar.k2;
                        HashSet hashSet2 = ueeVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ueeVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                an.x1(ueeVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        xfe xfeVar = ueeVar.s2;
                                        if (xfeVar != null) {
                                            vk2 vk2Var2 = ueeVar.W1;
                                            xfeVar.a(Boolean.valueOf(vk2Var2 != null && vk2Var2.a.q), hashSet2);
                                            ueeVar.s2 = null;
                                        }
                                        ueeVar.dismiss();
                                        break;
                                    } else {
                                        List d = jq0.d(jq0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (nee.b(j)) {
                                                w50.w(oo6.a0(null, null, 2131743191, cm3.s(j)), new w51(ueeVar.c, ueeVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                w85 w85Var = new w85(ueeVar.getContext(), ueeVar.a, j, d, new pee(ueeVar, b5));
                                                w85Var.W0(false);
                                                w85Var.show();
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
        vt0Var.addView(qv7Var, hyg.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(vt0Var, hyg.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, hyg.f(300.0f, -1, 87, i8, 0, i8, an.M(68.0f)));
        rja rjaVar2 = this.i2;
        pn9 pn9Var = this.m1;
        rjaVar2.n = arrayList;
        rjaVar2.f = pn9Var;
        int i9 = this.v0;
        pn9Var.setPadding(i9, 0, i9, an.M(60.0f));
        byte b4 = 11;
        this.m1.l(new obb(this, b4));
        this.m1.setOnItemClickListener(new tee(this, sa3Var, i));
        this.m1.setOnItemLongClickListener(new tee(this));
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        kh3Var.m = false;
        this.m1.setItemAnimator(kh3Var);
        this.m1.i(new kt(this, (byte) 14));
        pv7Var.setText("");
        pv7Var.d.b(false);
        pv7Var.b(false, hashSet, new oee(this, b4), null);
        ov7Var.setText(F0());
        a11 a11Var = this.n1;
        if (a11Var != null) {
            a11Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(c57.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override // d01
    public final void C() {
        super.C();
        an.r(this.o2);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        rja rjaVar = new rja(this.K0, getContext(), false);
        this.i2 = rjaVar;
        rjaVar.s = true;
        return rjaVar;
    }

    @Override // e11
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return oo6.M0(2131749278, null);
            }
            if (b != 2) {
                return b != 4 ? oo6.M0(2131749271, null) : oo6.M0(2131742870, null);
            }
        }
        return oo6.M0(2131749272, null);
    }

    @Override // e11
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, an.m - an.M(8.0f)) + an.M(8.0f);
        ov7 ov7Var = this.V1;
        ov7Var.setTranslationY(max);
        float translationY = ov7Var.getTranslationY() + ov7Var.getMeasuredHeight();
        pv7 pv7Var = this.T1;
        pv7Var.setTranslationY(translationY);
        float translationY2 = pv7Var.getTranslationY() + pv7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (pv7Var.getMeasuredHeight() + ov7Var.getMeasuredHeight())) - an.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            an.i3(new oee(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            an.i3(new oee(this, (byte) 4), 10L);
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

    /* JADX WARN: Type inference failed for: r2v2, types: [qee] */
    /* JADX WARN: Type inference failed for: r3v1, types: [qee] */
    public final qja W0(qja qjaVar) {
        TLRPC.User user = qjaVar.c;
        if (this.R1 != 4) {
            qjaVar.m = new kkd(this, user, (byte) 13);
            return qjaVar;
        }
        if (user == null) {
            return qjaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: qee
            public final /* synthetic */ uee b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                uee ueeVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = ueeVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        xfe xfeVar = ueeVar.s2;
                        if (xfeVar != null) {
                            xfeVar.a(Boolean.FALSE, hashSet);
                            ueeVar.s2 = null;
                        }
                        ueeVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = ueeVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        xfe xfeVar2 = ueeVar.s2;
                        if (xfeVar2 != null) {
                            xfeVar2.a(Boolean.TRUE, hashSet2);
                            ueeVar.s2 = null;
                        }
                        ueeVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: qee
            public final /* synthetic */ uee b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                uee ueeVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = ueeVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        xfe xfeVar = ueeVar.s2;
                        if (xfeVar != null) {
                            xfeVar.a(Boolean.FALSE, hashSet);
                            ueeVar.s2 = null;
                        }
                        ueeVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = ueeVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        xfe xfeVar2 = ueeVar.s2;
                        if (xfeVar2 != null) {
                            xfeVar2.a(Boolean.TRUE, hashSet2);
                            ueeVar.s2 = null;
                        }
                        ueeVar.dismiss();
                        break;
                }
            }
        };
        qjaVar.n = r2;
        qjaVar.o = r3;
        return qjaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (wp7.w1(this.a).r4.M3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(a03.r(this.a).i0);
            this.e2.putAll(a03.r(this.a).k0);
            this.f2.addAll(a03.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.R1 == 4 ? oo6.H(',', "UserSelectorLimit", X0()) : oo6.M0(2131753227, null);
        bqd bqdVar = this.K0;
        uz0 uz0Var = this.c;
        new w51(uz0Var, bqdVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            uz0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        qv7 qv7Var = this.S1;
        qv7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) oo6.M0(2131752566, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) oo6.M0(2131749350, "GiftPremiumProceedBtn"));
        } else if (oo6.a0) {
            spannableStringBuilder.append((CharSequence) oo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) oo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
        }
        qv7Var.c(hashSet.size(), true);
        qv7Var.i(spannableStringBuilder, z, false);
        qv7Var.setEnabled(hashSet.size() > 0);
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
        qja qjaVar;
        int size;
        int i;
        int i2;
        int i3;
        rja rjaVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            TLRPC.UserFull c2 = wp7.w1(this.a).c2(aee.h(this.a).e());
            if (c2 == null) {
                wp7.w1(this.a).k3(aee.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && c2 != null && c2.birthday == null) {
                M = an.M(50.0f);
                String M0 = oo6.M0(2131749235, null);
                qja qjaVar2 = new qja(9, false);
                qjaVar2.h = (byte) 1;
                qjaVar2.i = R.drawable.menu_birthday;
                qjaVar2.f = M0;
                arrayList2.add(qjaVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = oo6.M0(2131742865, null);
                qja qjaVar3 = new qja(9, false);
                qjaVar3.h = (byte) 3;
                qjaVar3.i = R.drawable.msg2_link2;
                qjaVar3.f = M02;
                arrayList2.add(qjaVar3);
            }
            if ((b == 0 || b == 2) && (f = aee.h(this.a).f()) != null) {
                arrayList2.add(qja.b(oo6.M0(2131749977, null)));
                qja c = qja.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = oo6.M0(2131749978, null);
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
                    wp7 w1 = wp7.w1(this.a);
                    TLRPC.Peer peer = ((l8c) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User b2 = w1.b2(Long.valueOf(peer.user_id));
                    if (b2 != null) {
                        long j2 = b2.id;
                        if (j2 != 0 && !b2.self && !b2.bot && !nee.C(j2) && !nee.z(b2) && !hashSet.contains(Long.valueOf(b2.id))) {
                            if (hashSet2.contains(Long.valueOf(b2.id))) {
                                arrayList3.add(Long.valueOf(b2.id));
                            }
                            M += an.M(56.0f);
                            qja c3 = qja.c(b2, hashSet2.contains(Long.valueOf(b2.id)));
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
                    qjaVar = qja.b(oo6.M0(2131749361, null));
                    arrayList2.add(qjaVar);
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
                            long e = aee.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User b22 = wp7.w1(this.a).b2(Long.valueOf(tL_contact.user_id));
                                if (b22 == null || b22.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!nee.C(b22.id)) {
                                        int M2 = an.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(b22.id))) {
                                            arrayList3.add(Long.valueOf(b22.id));
                                        }
                                        qja c4 = qja.c(b22, hashSet2.contains(Long.valueOf(b22.id)));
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
                            qja qjaVar4 = new qja(7, false);
                            qjaVar4.f = upperCase;
                            arrayList2.add(qjaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (qjaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = oo6.M0(2131751380, null);
                        kkd kkdVar = new kkd(this, arrayList3, (byte) 12);
                        qjaVar.g = M03;
                        qjaVar.l = kkdVar;
                    }
                    i2 = M;
                }
            }
            qjaVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (qjaVar != null) {
                String M032 = oo6.M0(2131751380, null);
                kkd kkdVar2 = new kkd(this, arrayList3, (byte) 12);
                qjaVar.g = M032;
                qjaVar.l = kkdVar2;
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
                    if (!user.bot && !nee.C(user.id)) {
                        long j4 = user.id;
                        i2 += an.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            qja c5 = qja.c(user, hashSet2.contains(Long.valueOf(j4)));
                            W0(c5);
                            arrayList2.add(c5);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new qja(5, false));
            i2 += an.M(150.0f);
        }
        int max = Math.max(0, ((int) (an.q.y * 0.6f)) - i2);
        qja qjaVar5 = new qja(-1, false);
        qjaVar5.k = max;
        arrayList2.add(qjaVar5);
        if (!z2 || (rjaVar = this.i2) == null) {
            return;
        }
        if (z) {
            rjaVar.E(arrayList, arrayList2);
        } else {
            rjaVar.f();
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
            pn9 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof jka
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
            qja r3 = (qja) r3
            jka r4 = (jka) r4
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
            rja r11 = r9.i2
            r11.m(r0, r2)
            rja r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uee.c1(boolean, boolean):void");
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V2) {
            dismiss();
            return;
        }
        if (i == q28.N) {
            an.h3(new oee(this, (byte) 0));
        } else if (i == q28.U0) {
            an.h3(new oee(this, (byte) 7));
        } else if (i == q28.G0) {
            an.h3(new oee(this, (byte) 9));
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
        pn9 pn9Var = this.m1;
        if (pn9Var != null) {
            for (int i = 0; i < pn9Var.getChildCount(); i++) {
                try {
                    pn9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.a).b(this, q28.V2);
        q28.f(this.a).b(this, q28.G0);
        q28.f(this.a).b(this, q28.N);
        q28.f(this.a).b(this, q28.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.a).n(this, q28.V2);
        q28.f(this.a).n(this, q28.G0);
        q28.f(this.a).n(this, q28.N);
        q28.f(this.a).n(this, q28.U0);
    }
}
