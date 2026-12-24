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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class toc extends sz0 implements tw7 {
    public final byte O1;
    public final dq7 P1;
    public final cq7 Q1;
    public final g19 R1;
    public final bq7 S1;
    public final yi2 T1;
    public final is0 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public jda f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ej2 k2;
    public final uva l2;
    public int m2;
    public wc5 n2;
    public final HashSet o2;
    public vpc p2;

    public toc(Activity activity, int i, m83 m83Var) {
        super((Context) activity, (e) null, true, false, (k0c) m83Var);
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        this.Y1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        this.a2 = new ArrayList();
        this.b2 = new HashMap();
        this.c2 = new ArrayList();
        this.d2 = new LinkedHashMap();
        this.g2 = bm.M(120.0f);
        this.h2 = new ArrayList();
        final byte b = 0;
        this.i2 = false;
        this.l2 = new uva(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = p0c.b5;
        H(i2);
        this.r = false;
        this.O1 = (byte) 4;
        jda jdaVar = this.f2;
        byte b2 = 1;
        if (jdaVar != null) {
            jdaVar.y = true;
        }
        bq7 bq7Var = new bq7(getContext(), m83Var, b2);
        this.S1 = bq7Var;
        bq7Var.setOnCloseClickListener(new noc(this, (byte) 10));
        bq7Var.setText(F0());
        bq7Var.setCloseImageVisible(false);
        bq7Var.f.c(false, 0.0f);
        this.k2 = new ej2(this, (byte) 4);
        cq7 cq7Var = new cq7(this, getContext(), m83Var, (byte) 1);
        this.Q1 = cq7Var;
        r1c.h(i2, m83Var, cq7Var);
        cq7Var.setOnSearchTextChange(new ooc(this, b2));
        hashSet.isEmpty();
        cq7Var.b.s(wi6.M0(2131745426, null), false);
        g19 g19Var = new g19((byte) 16, getContext(), this);
        this.R1 = g19Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(bq7Var, 0, n6f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(cq7Var, n6f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(g19Var, n6f.f(1.0f, -1, 55, i5, 0, i5, 0));
        is0 is0Var = new is0(getContext(), m83Var, (bi9) null);
        this.U1 = is0Var;
        is0Var.setClickable(true);
        is0Var.setOrientation(1);
        is0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        r1c.h(i2, m83Var, is0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = p0c.c6;
        tx9 W = p0c.W(p0c.u0(i6, this.H0), 6, 6);
        n1c M = r1c.M(i6);
        linearLayout.setBackground(W);
        r1c.j(linearLayout, W, null, M, m83Var);
        yi2 yi2Var = new yi2(24, m83Var, activity);
        this.T1 = yi2Var;
        yi2Var.b(p0c.xi, p0c.d7, p0c.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, n6f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        r1c.X(textView, p0c.d5, m83Var);
        xu2.p(14.0f, 1, 2131751781, textView, null);
        linearLayout.addView(textView, n6f.t(-2, -2, 16, 9, 0, 0, 0));
        bdf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: roc
            public final /* synthetic */ toc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                toc tocVar = this.b;
                switch (b3) {
                    case 0:
                        tocVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = tocVar.O1;
                        ArrayList arrayList3 = tocVar.h2;
                        HashSet hashSet2 = tocVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : tocVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.x1(tocVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        vpc vpcVar = tocVar.p2;
                                        if (vpcVar != null) {
                                            yi2 yi2Var2 = tocVar.T1;
                                            vpcVar.a(Boolean.valueOf(yi2Var2 != null && yi2Var2.a.q), hashSet2);
                                            tocVar.p2 = null;
                                        }
                                        tocVar.dismiss();
                                        break;
                                    } else {
                                        List d = vo0.d(vo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (moc.b(j)) {
                                                o40.w(wi6.a0(null, null, 2131743219, qi3.s(j)), new j41(tocVar.c, tocVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                a45 a45Var = new a45(tocVar.getContext(), tocVar.a, j, d, new ooc(tocVar, b5));
                                                a45Var.W0(false);
                                                a45Var.show();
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
        is0Var.addView(linearLayout, n6f.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        dq7 dq7Var = new dq7(this, getContext(), m83Var, (byte) 1);
        this.P1 = dq7Var;
        is0Var.setAlpha(0.0f);
        is0Var.setVisibility(8);
        dq7Var.setOnClickListener(new View.OnClickListener(this) { // from class: roc
            public final /* synthetic */ toc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                toc tocVar = this.b;
                switch (b32) {
                    case 0:
                        tocVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = tocVar.O1;
                        ArrayList arrayList3 = tocVar.h2;
                        HashSet hashSet2 = tocVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : tocVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.x1(tocVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        vpc vpcVar = tocVar.p2;
                                        if (vpcVar != null) {
                                            yi2 yi2Var2 = tocVar.T1;
                                            vpcVar.a(Boolean.valueOf(yi2Var2 != null && yi2Var2.a.q), hashSet2);
                                            tocVar.p2 = null;
                                        }
                                        tocVar.dismiss();
                                        break;
                                    } else {
                                        List d = vo0.d(vo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (moc.b(j)) {
                                                o40.w(wi6.a0(null, null, 2131743219, qi3.s(j)), new j41(tocVar.c, tocVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                a45 a45Var = new a45(tocVar.getContext(), tocVar.a, j, d, new ooc(tocVar, b5));
                                                a45Var.W0(false);
                                                a45Var.show();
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
        is0Var.addView(dq7Var, n6f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(is0Var, n6f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, n6f.f(300.0f, -1, 87, i8, 0, i8, bm.M(68.0f)));
        jda jdaVar2 = this.f2;
        bi9 bi9Var = this.j1;
        jdaVar2.n = arrayList;
        jdaVar2.f = bi9Var;
        int i9 = this.s0;
        bi9Var.setPadding(i9, 0, i9, bm.M(60.0f));
        this.j1.l(new kab(this, (byte) 10));
        this.j1.setOnItemClickListener(new soc(this, m83Var, i));
        this.j1.setOnItemLongClickListener(new soc(this));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.j1.setItemAnimator(qe3Var);
        this.j1.i(new ks(this, (byte) 12));
        cq7Var.setText("");
        cq7Var.d.b(false);
        cq7Var.b(false, hashSet, new noc(this, (byte) 11), null);
        bq7Var.setText(F0());
        oz0 oz0Var = this.k1;
        if (oz0Var != null) {
            oz0Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(uz6.e0(this.a).j1);
        }
        c1(false, true);
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jda jdaVar = new jda(this.H0, getContext(), false);
        this.f2 = jdaVar;
        jdaVar.s = true;
        return jdaVar;
    }

    @Override // ry0
    public final void E() {
        super.E();
        bm.r(this.l2);
    }

    @Override // sz0
    public final CharSequence F0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return wi6.M0(2131749308, null);
            }
            if (b != 2) {
                return b != 4 ? wi6.M0(2131749301, null) : wi6.M0(2131742898, null);
            }
        }
        return wi6.M0(2131749302, null);
    }

    @Override // sz0
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, bm.m - bm.M(8.0f)) + bm.M(8.0f);
        bq7 bq7Var = this.S1;
        bq7Var.setTranslationY(max);
        float translationY = bq7Var.getTranslationY() + bq7Var.getMeasuredHeight();
        cq7 cq7Var = this.Q1;
        cq7Var.setTranslationY(translationY);
        float translationY2 = cq7Var.getTranslationY() + cq7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (cq7Var.getMeasuredHeight() + bq7Var.getMeasuredHeight())) - bm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            bm.h3(new noc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            bm.h3(new noc(this, (byte) 4), 10L);
        }
    }

    public final void V0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.Q1.setText("");
        bm.r(this.l2);
        b1(true, true);
    }

    @Override // ry0
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [poc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [poc] */
    public final ida W0(ida idaVar) {
        TLRPC.User user = idaVar.c;
        if (this.O1 != 4) {
            idaVar.m = new sub(this, user, (byte) 13);
            return idaVar;
        }
        if (user == null) {
            return idaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: poc
            public final /* synthetic */ toc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                toc tocVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = tocVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        vpc vpcVar = tocVar.p2;
                        if (vpcVar != null) {
                            vpcVar.a(Boolean.FALSE, hashSet);
                            tocVar.p2 = null;
                        }
                        tocVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = tocVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        vpc vpcVar2 = tocVar.p2;
                        if (vpcVar2 != null) {
                            vpcVar2.a(Boolean.TRUE, hashSet2);
                            tocVar.p2 = null;
                        }
                        tocVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: poc
            public final /* synthetic */ toc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                toc tocVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = tocVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        vpc vpcVar = tocVar.p2;
                        if (vpcVar != null) {
                            vpcVar.a(Boolean.FALSE, hashSet);
                            tocVar.p2 = null;
                        }
                        tocVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = tocVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        vpc vpcVar2 = tocVar.p2;
                        if (vpcVar2 != null) {
                            vpcVar2.a(Boolean.TRUE, hashSet2);
                            tocVar.p2 = null;
                        }
                        tocVar.dismiss();
                        break;
                }
            }
        };
        idaVar.n = r2;
        idaVar.o = r3;
        return idaVar;
    }

    public final int X0() {
        if (this.O1 == 4) {
            return Math.max(0, (pk7.u1(this.a).n4.L3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(yx2.r(this.a).f0);
            this.b2.putAll(yx2.r(this.a).h0);
            this.c2.addAll(yx2.r(this.a).i0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.O1 == 4 ? wi6.H(',', "UserSelectorLimit", X0()) : wi6.M0(2131753259, null);
        k0c k0cVar = this.H0;
        iy0 iy0Var = this.c;
        new j41(iy0Var, k0cVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            iy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        dq7 dq7Var = this.P1;
        dq7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) wi6.M0(2131752598, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) wi6.M0(2131749380, "GiftPremiumProceedBtn"));
        } else if (wi6.a0) {
            spannableStringBuilder.append((CharSequence) wi6.M0(2131749393, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) wi6.M0(2131749393, "GiftPremiumChooseRecipientsBtn"));
        }
        dq7Var.c(hashSet.size(), true);
        dq7Var.i(spannableStringBuilder, z, false);
        dq7Var.setEnabled(hashSet.size() > 0);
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
        ida idaVar;
        int size;
        int i;
        int i2;
        int i3;
        jda jdaVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull a2 = pk7.u1(this.a).a2(znc.h(this.a).e());
            if (a2 == null) {
                pk7.u1(this.a).h3(znc.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && a2 != null && a2.birthday == null) {
                M = bm.M(50.0f);
                String M0 = wi6.M0(2131749265, null);
                ida idaVar2 = new ida(9, false);
                idaVar2.h = (byte) 1;
                idaVar2.i = R.drawable.menu_birthday;
                idaVar2.f = M0;
                arrayList2.add(idaVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = wi6.M0(2131742893, null);
                ida idaVar3 = new ida(9, false);
                idaVar3.h = (byte) 3;
                idaVar3.i = R.drawable.msg2_link2;
                idaVar3.f = M02;
                arrayList2.add(idaVar3);
            }
            if ((b == 0 || b == 2) && (f = znc.h(this.a).f()) != null) {
                arrayList2.add(ida.b(wi6.M0(2131750011, null)));
                ida c = ida.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = wi6.M0(2131750012, null);
                arrayList2.add(c);
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Z1;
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
                    pk7 u1 = pk7.u1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User Z1 = u1.Z1(Long.valueOf(peer.user_id));
                    if (Z1 != null) {
                        long j2 = Z1.id;
                        if (j2 != 0 && !Z1.self && !Z1.bot && !moc.C(j2) && !moc.z(Z1) && !hashSet.contains(Long.valueOf(Z1.id))) {
                            if (hashSet2.contains(Long.valueOf(Z1.id))) {
                                arrayList3.add(Long.valueOf(Z1.id));
                            }
                            M += bm.M(56.0f);
                            ida c2 = ida.c(Z1, hashSet2.contains(Long.valueOf(Z1.id)));
                            W0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += bm.M(32.0f);
                    idaVar = ida.b(wi6.M0(2131749391, null));
                    arrayList2.add(idaVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.c2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (TLRPC.TL_contact tL_contact : (List) this.b2.get(str)) {
                            long e = znc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User Z12 = pk7.u1(this.a).Z1(Long.valueOf(tL_contact.user_id));
                                if (Z12 == null || Z12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!moc.C(Z12.id)) {
                                        int M2 = bm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(Z12.id))) {
                                            arrayList3.add(Long.valueOf(Z12.id));
                                        }
                                        ida c3 = ida.c(Z12, hashSet2.contains(Long.valueOf(Z12.id)));
                                        W0(c3);
                                        arrayList8.add(c3);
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
                            M = bm.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            ida idaVar4 = new ida(7, false);
                            idaVar4.f = upperCase;
                            arrayList2.add(idaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (idaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = wi6.M0(2131751413, null);
                        sub subVar = new sub(this, arrayList3, (byte) 12);
                        idaVar.g = M03;
                        idaVar.l = subVar;
                    }
                    i2 = M;
                }
            }
            idaVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (idaVar != null) {
                String M032 = wi6.M0(2131751413, null);
                sub subVar2 = new sub(this, arrayList3, (byte) 12);
                idaVar.g = M032;
                idaVar.l = subVar2;
            }
            i2 = M;
        } else {
            ArrayList arrayList11 = this.a2;
            int size3 = arrayList11.size();
            i2 = 0;
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList11.get(i8);
                i8++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (!user.bot && !moc.C(user.id)) {
                        long j4 = user.id;
                        i2 += bm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            ida c4 = ida.c(user, hashSet2.contains(Long.valueOf(j4)));
                            W0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ida(5, false));
            i2 += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i2);
        ida idaVar5 = new ida(-1, false);
        idaVar5.k = max;
        arrayList2.add(idaVar5);
        if (!z2 || (jdaVar = this.f2) == null) {
            return;
        }
        if (z) {
            jdaVar.E(arrayList, arrayList2);
        } else {
            jdaVar.f();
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
            bi9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof aea
            if (r5 == 0) goto L3e
            int r5 = androidx.recyclerview.widget.RecyclerView.U(r4)
            int r6 = r5 + (-1)
            if (r6 < 0) goto L3e
            java.util.ArrayList r7 = r9.W1
            int r8 = r7.size()
            if (r6 >= r8) goto L3e
            if (r2 != r11) goto L2b
            r2 = r5
        L2b:
            java.lang.Object r3 = r7.get(r6)
            ida r3 = (ida) r3
            aea r4 = (aea) r4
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
            jda r11 = r9.f2
            r11.m(r0, r2)
            jda r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: toc.c1(boolean, boolean):void");
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V2) {
            dismiss();
            return;
        }
        if (i == xw7.N) {
            bm.g3(new noc(this, (byte) 0));
        } else if (i == xw7.U0) {
            bm.g3(new noc(this, (byte) 7));
        } else if (i == xw7.G0) {
            bm.g3(new noc(this, (byte) 9));
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        bm.x1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override // ry0
    public final void l0() {
        super.l0();
        bi9 bi9Var = this.j1;
        if (bi9Var != null) {
            for (int i = 0; i < bi9Var.getChildCount(); i++) {
                try {
                    bi9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.V2);
        xw7.f(this.a).b(this, xw7.G0);
        xw7.f(this.a).b(this, xw7.N);
        xw7.f(this.a).b(this, xw7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.V2);
        xw7.f(this.a).n(this, xw7.G0);
        xw7.f(this.a).n(this, xw7.N);
        xw7.f(this.a).n(this, xw7.U0);
    }
}
