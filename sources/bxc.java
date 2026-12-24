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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bxc extends k11 implements f38 {
    public final byte R1;
    public final iw7 S1;
    public final hw7 T1;
    public final x79 U1;
    public final gw7 V1;
    public final fl2 W1;
    public final au0 X1;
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
    public ala i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public kl2 n2;
    public final l3b o2;
    public int p2;
    public ni5 q2;
    public final HashSet r2;
    public dyc s2;

    public bxc(Activity activity, int i, bb3 bb3Var) {
        super((Context) activity, (e) null, true, false, (h8c) bb3Var);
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
        this.j2 = cn.M(120.0f);
        this.k2 = new ArrayList();
        final byte b = 0;
        this.l2 = false;
        this.o2 = new l3b(this, (byte) 12);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = l8c.b5;
        H(i2);
        this.r = false;
        this.R1 = (byte) 4;
        ala alaVar = this.i2;
        byte b2 = 1;
        if (alaVar != null) {
            alaVar.y = true;
        }
        gw7 gw7Var = new gw7(getContext(), bb3Var, b2);
        this.V1 = gw7Var;
        gw7Var.setOnCloseClickListener(new vwc(this, (byte) 10));
        gw7Var.setText(F0());
        gw7Var.setCloseImageVisible(false);
        gw7Var.f.c(false, 0.0f);
        this.n2 = new kl2(this, (byte) 4);
        hw7 hw7Var = new hw7(this, getContext(), bb3Var, (byte) 1);
        this.T1 = hw7Var;
        n9c.h(i2, bb3Var, hw7Var);
        hw7Var.setOnSearchTextChange(new wwc(this, b2));
        hashSet.isEmpty();
        hw7Var.b.s(xo6.M0(2131745395, null), false);
        x79 x79Var = new x79((byte) 16, getContext(), this);
        this.U1 = x79Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(gw7Var, 0, mgf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(hw7Var, mgf.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(x79Var, mgf.f(1.0f, -1, 55, i5, 0, i5, 0));
        au0 au0Var = new au0(getContext(), bb3Var, (uo9) null);
        this.X1 = au0Var;
        au0Var.setClickable(true);
        au0Var.setOrientation(1);
        au0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        n9c.h(i2, bb3Var, au0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = l8c.c6;
        l4a W = l8c.W(l8c.u0(i6, this.K0), 6, 6);
        j9c M = n9c.M(i6);
        linearLayout.setBackground(W);
        n9c.j(linearLayout, W, null, M, bb3Var);
        fl2 fl2Var = new fl2(24, bb3Var, activity);
        this.W1 = fl2Var;
        fl2Var.b(l8c.xi, l8c.d7, l8c.e7);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(false, false);
        fl2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(fl2Var, mgf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        n9c.X(textView, l8c.d5, bb3Var);
        ax2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, mgf.t(-2, -2, 16, 9, 0, 0, 0));
        anf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: zwc
            public final /* synthetic */ bxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                bxc bxcVar = this.b;
                switch (b3) {
                    case 0:
                        bxcVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = bxcVar.R1;
                        ArrayList arrayList3 = bxcVar.k2;
                        HashSet hashSet2 = bxcVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : bxcVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cn.x1(bxcVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        dyc dycVar = bxcVar.s2;
                                        if (dycVar != null) {
                                            fl2 fl2Var2 = bxcVar.W1;
                                            dycVar.a(Boolean.valueOf(fl2Var2 != null && fl2Var2.a.q), hashSet2);
                                            bxcVar.s2 = null;
                                        }
                                        bxcVar.dismiss();
                                        break;
                                    } else {
                                        List d = nq0.d(nq0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (uwc.b(j)) {
                                                y50.w(xo6.a0(null, null, 2131743188, km3.s(j)), new d61(bxcVar.c, bxcVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                c95 c95Var = new c95(bxcVar.getContext(), bxcVar.a, j, d, new wwc(bxcVar, b5));
                                                c95Var.W0(false);
                                                c95Var.show();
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
        au0Var.addView(linearLayout, mgf.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        iw7 iw7Var = new iw7(this, getContext(), bb3Var, (byte) 1);
        this.S1 = iw7Var;
        au0Var.setAlpha(0.0f);
        au0Var.setVisibility(8);
        iw7Var.setOnClickListener(new View.OnClickListener(this) { // from class: zwc
            public final /* synthetic */ bxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                bxc bxcVar = this.b;
                switch (b32) {
                    case 0:
                        bxcVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = bxcVar.R1;
                        ArrayList arrayList3 = bxcVar.k2;
                        HashSet hashSet2 = bxcVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : bxcVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cn.x1(bxcVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        dyc dycVar = bxcVar.s2;
                                        if (dycVar != null) {
                                            fl2 fl2Var2 = bxcVar.W1;
                                            dycVar.a(Boolean.valueOf(fl2Var2 != null && fl2Var2.a.q), hashSet2);
                                            bxcVar.s2 = null;
                                        }
                                        bxcVar.dismiss();
                                        break;
                                    } else {
                                        List d = nq0.d(nq0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (uwc.b(j)) {
                                                y50.w(xo6.a0(null, null, 2131743188, km3.s(j)), new d61(bxcVar.c, bxcVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                c95 c95Var = new c95(bxcVar.getContext(), bxcVar.a, j, d, new wwc(bxcVar, b5));
                                                c95Var.W0(false);
                                                c95Var.show();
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
        au0Var.addView(iw7Var, mgf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(au0Var, mgf.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, mgf.f(300.0f, -1, 87, i8, 0, i8, cn.M(68.0f)));
        ala alaVar2 = this.i2;
        uo9 uo9Var = this.m1;
        alaVar2.n = arrayList;
        alaVar2.f = uo9Var;
        int i9 = this.v0;
        uo9Var.setPadding(i9, 0, i9, cn.M(60.0f));
        byte b4 = 11;
        this.m1.l(new ucb(this, b4));
        this.m1.setOnItemClickListener(new axc(this, bb3Var, i));
        this.m1.setOnItemLongClickListener(new axc(this));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.m1.setItemAnimator(th3Var);
        this.m1.i(new mt(this, (byte) 12));
        hw7Var.setText("");
        hw7Var.d.b(false);
        hw7Var.b(false, hashSet, new vwc(this, b4), null);
        gw7Var.setText(F0());
        g11 g11Var = this.n1;
        if (g11Var != null) {
            g11Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(x57.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        ala alaVar = new ala(this.K0, getContext(), false);
        this.i2 = alaVar;
        alaVar.s = true;
        return alaVar;
    }

    @Override // i01
    public final void D() {
        super.D();
        cn.r(this.o2);
    }

    @Override // k11
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return xo6.M0(2131749275, null);
            }
            if (b != 2) {
                return b != 4 ? xo6.M0(2131749268, null) : xo6.M0(2131742867, null);
            }
        }
        return xo6.M0(2131749269, null);
    }

    @Override // k11
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, cn.m - cn.M(8.0f)) + cn.M(8.0f);
        gw7 gw7Var = this.V1;
        gw7Var.setTranslationY(max);
        float translationY = gw7Var.getTranslationY() + gw7Var.getMeasuredHeight();
        hw7 hw7Var = this.T1;
        hw7Var.setTranslationY(translationY);
        float translationY2 = hw7Var.getTranslationY() + hw7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (hw7Var.getMeasuredHeight() + gw7Var.getMeasuredHeight())) - cn.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            cn.h3(new vwc(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            cn.h3(new vwc(this, (byte) 4), 10L);
        }
    }

    public final void V0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.T1.setText("");
        cn.r(this.o2);
        b1(true, true);
    }

    @Override // i01
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [xwc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [xwc] */
    public final zka W0(zka zkaVar) {
        TLRPC.User user = zkaVar.c;
        if (this.R1 != 4) {
            zkaVar.m = new o2c(this, user, (byte) 13);
            return zkaVar;
        }
        if (user == null) {
            return zkaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: xwc
            public final /* synthetic */ bxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                bxc bxcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = bxcVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        dyc dycVar = bxcVar.s2;
                        if (dycVar != null) {
                            dycVar.a(Boolean.FALSE, hashSet);
                            bxcVar.s2 = null;
                        }
                        bxcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = bxcVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        dyc dycVar2 = bxcVar.s2;
                        if (dycVar2 != null) {
                            dycVar2.a(Boolean.TRUE, hashSet2);
                            bxcVar.s2 = null;
                        }
                        bxcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: xwc
            public final /* synthetic */ bxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                bxc bxcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = bxcVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        dyc dycVar = bxcVar.s2;
                        if (dycVar != null) {
                            dycVar.a(Boolean.FALSE, hashSet);
                            bxcVar.s2 = null;
                        }
                        bxcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = bxcVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        dyc dycVar2 = bxcVar.s2;
                        if (dycVar2 != null) {
                            dycVar2.a(Boolean.TRUE, hashSet2);
                            bxcVar.s2 = null;
                        }
                        bxcVar.dismiss();
                        break;
                }
            }
        };
        zkaVar.n = r2;
        zkaVar.o = r3;
        return zkaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (pq7.v1(this.a).r4.L3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(j03.r(this.a).i0);
            this.e2.putAll(j03.r(this.a).k0);
            this.f2.addAll(j03.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.R1 == 4 ? xo6.H(',', "UserSelectorLimit", X0()) : xo6.M0(2131753227, null);
        h8c h8cVar = this.K0;
        zz0 zz0Var = this.c;
        new d61(zz0Var, h8cVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            zz0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        iw7 iw7Var = this.S1;
        iw7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) xo6.M0(2131752566, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) xo6.M0(2131749347, "GiftPremiumProceedBtn"));
        } else if (xo6.a0) {
            spannableStringBuilder.append((CharSequence) xo6.M0(2131749360, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xo6.M0(2131749360, "GiftPremiumChooseRecipientsBtn"));
        }
        iw7Var.c(hashSet.size(), true);
        iw7Var.i(spannableStringBuilder, z, false);
        iw7Var.setEnabled(hashSet.size() > 0);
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
        zka zkaVar;
        int size;
        int i;
        int i2;
        int i3;
        ala alaVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            TLRPC.UserFull b2 = pq7.v1(this.a).b2(hwc.h(this.a).e());
            if (b2 == null) {
                pq7.v1(this.a).j3(hwc.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && b2 != null && b2.birthday == null) {
                M = cn.M(50.0f);
                String M0 = xo6.M0(2131749232, null);
                zka zkaVar2 = new zka(9, false);
                zkaVar2.h = (byte) 1;
                zkaVar2.i = R.drawable.menu_birthday;
                zkaVar2.f = M0;
                arrayList2.add(zkaVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = xo6.M0(2131742862, null);
                zka zkaVar3 = new zka(9, false);
                zkaVar3.h = (byte) 3;
                zkaVar3.i = R.drawable.msg2_link2;
                zkaVar3.f = M02;
                arrayList2.add(zkaVar3);
            }
            if ((b == 0 || b == 2) && (f = hwc.h(this.a).f()) != null) {
                arrayList2.add(zka.b(xo6.M0(2131749978, null)));
                zka c = zka.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = xo6.M0(2131749979, null);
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
                    pq7 v1 = pq7.v1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User a2 = v1.a2(Long.valueOf(peer.user_id));
                    if (a2 != null) {
                        long j2 = a2.id;
                        if (j2 != 0 && !a2.self && !a2.bot && !uwc.C(j2) && !uwc.z(a2) && !hashSet.contains(Long.valueOf(a2.id))) {
                            if (hashSet2.contains(Long.valueOf(a2.id))) {
                                arrayList3.add(Long.valueOf(a2.id));
                            }
                            M += cn.M(56.0f);
                            zka c2 = zka.c(a2, hashSet2.contains(Long.valueOf(a2.id)));
                            W0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += cn.M(32.0f);
                    zkaVar = zka.b(xo6.M0(2131749358, null));
                    arrayList2.add(zkaVar);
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
                            long e = hwc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User a22 = pq7.v1(this.a).a2(Long.valueOf(tL_contact.user_id));
                                if (a22 == null || a22.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!uwc.C(a22.id)) {
                                        int M2 = cn.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(a22.id))) {
                                            arrayList3.add(Long.valueOf(a22.id));
                                        }
                                        zka c3 = zka.c(a22, hashSet2.contains(Long.valueOf(a22.id)));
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
                            M = cn.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            zka zkaVar4 = new zka(7, false);
                            zkaVar4.f = upperCase;
                            arrayList2.add(zkaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (zkaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = xo6.M0(2131751380, null);
                        o2c o2cVar = new o2c(this, arrayList3, (byte) 12);
                        zkaVar.g = M03;
                        zkaVar.l = o2cVar;
                    }
                    i2 = M;
                }
            }
            zkaVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (zkaVar != null) {
                String M032 = xo6.M0(2131751380, null);
                o2c o2cVar2 = new o2c(this, arrayList3, (byte) 12);
                zkaVar.g = M032;
                zkaVar.l = o2cVar2;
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
                    if (!user.bot && !uwc.C(user.id)) {
                        long j4 = user.id;
                        i2 += cn.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            zka c4 = zka.c(user, hashSet2.contains(Long.valueOf(j4)));
                            W0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new zka(5, false));
            i2 += cn.M(150.0f);
        }
        int max = Math.max(0, ((int) (cn.q.y * 0.6f)) - i2);
        zka zkaVar5 = new zka(-1, false);
        zkaVar5.k = max;
        arrayList2.add(zkaVar5);
        if (!z2 || (alaVar = this.i2) == null) {
            return;
        }
        if (z) {
            alaVar.E(arrayList, arrayList2);
        } else {
            alaVar.f();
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
            uo9 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof rla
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
            zka r3 = (zka) r3
            rla r4 = (rla) r4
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
            ala r11 = r9.i2
            r11.m(r0, r2)
            ala r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bxc.c1(boolean, boolean):void");
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V2) {
            dismiss();
            return;
        }
        if (i == j38.N) {
            cn.g3(new vwc(this, (byte) 0));
        } else if (i == j38.U0) {
            cn.g3(new vwc(this, (byte) 7));
        } else if (i == j38.G0) {
            cn.g3(new vwc(this, (byte) 9));
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        cn.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override // i01
    public final void l0() {
        super.l0();
        uo9 uo9Var = this.m1;
        if (uo9Var != null) {
            for (int i = 0; i < uo9Var.getChildCount(); i++) {
                try {
                    uo9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).b(this, j38.V2);
        j38.f(this.a).b(this, j38.G0);
        j38.f(this.a).b(this, j38.N);
        j38.f(this.a).b(this, j38.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.V2);
        j38.f(this.a).n(this, j38.G0);
        j38.f(this.a).n(this, j38.N);
        j38.f(this.a).n(this, j38.U0);
    }
}
