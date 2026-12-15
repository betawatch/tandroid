// default package

import android.app.Activity;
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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rlc extends wz0 implements kv7 {
    public final byte O1;
    public final vo7 P1;
    public final uo7 Q1;
    public final lz8 R1;
    public final to7 S1;
    public final yi2 T1;
    public final ms0 U1;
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
    public iba f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ej2 k2;
    public final xta l2;
    public int m2;
    public ic5 n2;
    public final HashSet o2;
    public jmc p2;

    public rlc(Activity activity, int i, r83 r83Var) {
        super(activity, null, true, false, r83Var);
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
        byte b2 = 10;
        this.l2 = new xta(this, (byte) 10);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = vxb.b5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        iba ibaVar = this.f2;
        byte b3 = 1;
        if (ibaVar != null) {
            ibaVar.y = true;
        }
        to7 to7Var = new to7(getContext(), r83Var, b3);
        this.S1 = to7Var;
        to7Var.setOnCloseClickListener(new llc(this, b2));
        to7Var.setText(E0());
        to7Var.setCloseImageVisible(false);
        to7Var.f.c(false, 0.0f);
        this.k2 = new ej2(this, (byte) 4);
        uo7 uo7Var = new uo7(this, getContext(), r83Var, (byte) 1);
        this.Q1 = uo7Var;
        xyb.h(i2, r83Var, uo7Var);
        uo7Var.setOnSearchTextChange(new mlc(this, b3));
        hashSet.isEmpty();
        uo7Var.b.s(fi6.M0(2131745476, null), false);
        lz8 lz8Var = new lz8((byte) 16, getContext(), this);
        this.R1 = lz8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(to7Var, 0, x2f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(uo7Var, x2f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(lz8Var, x2f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), r83Var, (ag9) null);
        this.U1 = ms0Var;
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        xyb.h(i2, r83Var, ms0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = vxb.c6;
        tv9 V = vxb.V(vxb.u0(i6, this.H0), 6, 6);
        tyb M = xyb.M(i6);
        linearLayout.setBackground(V);
        xyb.j(linearLayout, V, null, M, r83Var);
        yi2 yi2Var = new yi2(24, r83Var, activity);
        this.T1 = yi2Var;
        yi2Var.b(vxb.xi, vxb.d7, vxb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, x2f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        xyb.X(textView, vxb.d5, r83Var);
        zu2.p(14.0f, 1, 2131751784, textView, null);
        linearLayout.addView(textView, x2f.t(-2, -2, 16, 9, 0, 0, 0));
        h9f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: plc
            public final /* synthetic */ rlc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                rlc rlcVar = this.b;
                switch (b4) {
                    case 0:
                        rlcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b5 = rlcVar.O1;
                        ArrayList arrayList3 = rlcVar.h2;
                        HashSet hashSet2 = rlcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b5 == 0 || b5 == 2 || b5 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : rlcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(rlcVar.Q1.getEditText());
                                if (b5 != 1) {
                                    byte b6 = 0;
                                    if (b5 == 4) {
                                        jmc jmcVar = rlcVar.p2;
                                        if (jmcVar != null) {
                                            yi2 yi2Var2 = rlcVar.T1;
                                            jmcVar.a(Boolean.valueOf(yi2Var2 != null && yi2Var2.a.q), hashSet2);
                                            rlcVar.p2 = null;
                                        }
                                        rlcVar.dismiss();
                                        break;
                                    } else {
                                        List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (klc.b(j)) {
                                                o40.w(fi6.a0(null, null, 2131743300, ri3.s(j)), new m41(rlcVar.c, rlcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                n35 n35Var = new n35(rlcVar.getContext(), rlcVar.a, j, d, new mlc(rlcVar, b6));
                                                n35Var.V0(false);
                                                n35Var.show();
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
        ms0Var.addView(linearLayout, x2f.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b4 = 1;
        vo7 vo7Var = new vo7(this, getContext(), r83Var, (byte) 1);
        this.P1 = vo7Var;
        ms0Var.setAlpha(0.0f);
        ms0Var.setVisibility(8);
        vo7Var.setOnClickListener(new View.OnClickListener(this) { // from class: plc
            public final /* synthetic */ rlc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                rlc rlcVar = this.b;
                switch (b42) {
                    case 0:
                        rlcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b5 = rlcVar.O1;
                        ArrayList arrayList3 = rlcVar.h2;
                        HashSet hashSet2 = rlcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b5 == 0 || b5 == 2 || b5 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : rlcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(rlcVar.Q1.getEditText());
                                if (b5 != 1) {
                                    byte b6 = 0;
                                    if (b5 == 4) {
                                        jmc jmcVar = rlcVar.p2;
                                        if (jmcVar != null) {
                                            yi2 yi2Var2 = rlcVar.T1;
                                            jmcVar.a(Boolean.valueOf(yi2Var2 != null && yi2Var2.a.q), hashSet2);
                                            rlcVar.p2 = null;
                                        }
                                        rlcVar.dismiss();
                                        break;
                                    } else {
                                        List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (klc.b(j)) {
                                                o40.w(fi6.a0(null, null, 2131743300, ri3.s(j)), new m41(rlcVar.c, rlcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                n35 n35Var = new n35(rlcVar.getContext(), rlcVar.a, j, d, new mlc(rlcVar, b6));
                                                n35Var.V0(false);
                                                n35Var.show();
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
        ms0Var.addView(vo7Var, x2f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(ms0Var, x2f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, x2f.f(300.0f, -1, 87, i8, 0, i8, bm.M(68.0f)));
        iba ibaVar2 = this.f2;
        ag9 ag9Var = this.j1;
        ibaVar2.n = arrayList;
        ibaVar2.f = ag9Var;
        int i9 = this.s0;
        ag9Var.setPadding(i9, 0, i9, bm.M(60.0f));
        this.j1.k(new k8b(this, (byte) 9));
        this.j1.setOnItemClickListener(new qlc(this, r83Var, i));
        this.j1.setOnItemLongClickListener(new qlc(this));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        byte b5 = 11;
        this.j1.i(new ks(this, b5));
        uo7Var.setText("");
        uo7Var.d.b(false);
        uo7Var.b(false, hashSet, new llc(this, b5), null);
        to7Var.setText(E0());
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(my6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        iba ibaVar = new iba(this.H0, getContext(), false);
        this.f2 = ibaVar;
        ibaVar.s = true;
        return ibaVar;
    }

    @Override // vy0
    public final void E() {
        super.E();
        bm.r(this.l2);
    }

    @Override // wz0
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return fi6.M0(2131749345, null);
            }
            if (b != 2) {
                return b != 4 ? fi6.M0(2131749338, null) : fi6.M0(2131742979, null);
            }
        }
        return fi6.M0(2131749339, null);
    }

    @Override // wz0
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, bm.m - bm.M(8.0f)) + bm.M(8.0f);
        to7 to7Var = this.S1;
        to7Var.setTranslationY(max);
        float translationY = to7Var.getTranslationY() + to7Var.getMeasuredHeight();
        uo7 uo7Var = this.Q1;
        uo7Var.setTranslationY(translationY);
        float translationY2 = uo7Var.getTranslationY() + uo7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (uo7Var.getMeasuredHeight() + to7Var.getMeasuredHeight())) - bm.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            bm.g3(new llc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            bm.g3(new llc(this, (byte) 4), 10L);
        }
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.Q1.setText("");
        bm.r(this.l2);
        a1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [nlc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [nlc] */
    public final hba V0(hba hbaVar) {
        TLRPC.User user = hbaVar.c;
        if (this.O1 != 4) {
            hbaVar.m = new yrb(this, user, (byte) 13);
            return hbaVar;
        }
        if (user == null) {
            return hbaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: nlc
            public final /* synthetic */ rlc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                rlc rlcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = rlcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        jmc jmcVar = rlcVar.p2;
                        if (jmcVar != null) {
                            jmcVar.a(Boolean.FALSE, hashSet);
                            rlcVar.p2 = null;
                        }
                        rlcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = rlcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        jmc jmcVar2 = rlcVar.p2;
                        if (jmcVar2 != null) {
                            jmcVar2.a(Boolean.TRUE, hashSet2);
                            rlcVar.p2 = null;
                        }
                        rlcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: nlc
            public final /* synthetic */ rlc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                rlc rlcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = rlcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        jmc jmcVar = rlcVar.p2;
                        if (jmcVar != null) {
                            jmcVar.a(Boolean.FALSE, hashSet);
                            rlcVar.p2 = null;
                        }
                        rlcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = rlcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        jmc jmcVar2 = rlcVar.p2;
                        if (jmcVar2 != null) {
                            jmcVar2.a(Boolean.TRUE, hashSet2);
                            rlcVar.p2 = null;
                        }
                        rlcVar.dismiss();
                        break;
                }
            }
        };
        hbaVar.n = r2;
        hbaVar.o = r3;
        return hbaVar;
    }

    @Override // vy0
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (ij7.s1(this.a).n4.F3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(by2.r(this.a).f0);
            this.b2.putAll(by2.r(this.a).h0);
            this.c2.addAll(by2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String H = this.O1 == 4 ? fi6.H(',', "UserSelectorLimit", W0()) : fi6.M0(2131753259, null);
        rxb rxbVar = this.H0;
        my0 my0Var = this.c;
        new m41(my0Var, rxbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            my0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        vo7 vo7Var = this.P1;
        vo7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) fi6.M0(2131752598, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) fi6.M0(2131749417, "GiftPremiumProceedBtn"));
        } else if (fi6.a0) {
            spannableStringBuilder.append((CharSequence) fi6.M0(2131749430, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fi6.M0(2131749430, "GiftPremiumChooseRecipientsBtn"));
        }
        vo7Var.c(hashSet.size(), true);
        vo7Var.i(spannableStringBuilder, z, false);
        vo7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(boolean z, boolean z2) {
        int M;
        TLRPC.User f;
        float f2;
        float f3;
        long j;
        hba hbaVar;
        int size;
        int i;
        int i2;
        int i3;
        iba ibaVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull Y1 = ij7.s1(this.a).Y1(wkc.h(this.a).e());
            if (Y1 == null) {
                ij7.s1(this.a).f3(wkc.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = bm.M(50.0f);
                String M0 = fi6.M0(2131749314, null);
                hba hbaVar2 = new hba(9, false);
                hbaVar2.h = (byte) 1;
                hbaVar2.i = R.drawable.menu_birthday;
                hbaVar2.f = M0;
                arrayList2.add(hbaVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = fi6.M0(2131742974, null);
                hba hbaVar3 = new hba(9, false);
                hbaVar3.h = (byte) 3;
                hbaVar3.i = R.drawable.msg2_link2;
                hbaVar3.f = M02;
                arrayList2.add(hbaVar3);
            }
            if ((b == 0 || b == 2) && (f = wkc.h(this.a).f()) != null) {
                arrayList2.add(hba.b(fi6.M0(2131750048, null)));
                hba c = hba.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = fi6.M0(2131750049, null);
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
                    ij7 s1 = ij7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !klc.C(j2) && !klc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += bm.M(56.0f);
                            hba c2 = hba.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            V0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += bm.M(32.0f);
                    hbaVar = hba.b(fi6.M0(2131749428, null));
                    arrayList2.add(hbaVar);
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
                            long e = wkc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = ij7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!klc.C(X12.id)) {
                                        int M2 = bm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        hba c3 = hba.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
                                        V0(c3);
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
                            hba hbaVar4 = new hba(7, false);
                            hbaVar4.f = upperCase;
                            arrayList2.add(hbaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (hbaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = fi6.M0(2131751416, null);
                        yrb yrbVar = new yrb(this, arrayList3, (byte) 12);
                        hbaVar.g = M03;
                        hbaVar.l = yrbVar;
                    }
                    i2 = M;
                }
            }
            hbaVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (hbaVar != null) {
                String M032 = fi6.M0(2131751416, null);
                yrb yrbVar2 = new yrb(this, arrayList3, (byte) 12);
                hbaVar.g = M032;
                hbaVar.l = yrbVar2;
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
                    if (!user.bot && !klc.C(user.id)) {
                        long j4 = user.id;
                        i2 += bm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            hba c4 = hba.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new hba(5, false));
            i2 += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i2);
        hba hbaVar5 = new hba(-1, false);
        hbaVar5.k = max;
        arrayList2.add(hbaVar5);
        if (!z2 || (ibaVar = this.f2) == null) {
            return;
        }
        if (z) {
            ibaVar.E(arrayList, arrayList2);
        } else {
            ibaVar.f();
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
    public final void b1(boolean r10, boolean r11) {
        /*
            r9 = this;
            r9.a1(r10, r11)
            r11 = -1
            r0 = 0
            r2 = r11
            r1 = r0
            r3 = r1
        L8:
            ag9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof zba
            if (r5 == 0) goto L3e
            int r5 = androidx.recyclerview.widget.RecyclerView.T(r4)
            int r6 = r5 + (-1)
            if (r6 < 0) goto L3e
            java.util.ArrayList r7 = r9.W1
            int r8 = r7.size()
            if (r6 >= r8) goto L3e
            if (r2 != r11) goto L2b
            r2 = r5
        L2b:
            java.lang.Object r3 = r7.get(r6)
            hba r3 = (hba) r3
            zba r4 = (zba) r4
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
            iba r11 = r9.f2
            r11.m(r0, r2)
            iba r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rlc.b1(boolean, boolean):void");
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.V2) {
            dismiss();
            return;
        }
        if (i == ov7.N) {
            bm.f3(new llc(this, (byte) 0));
        } else if (i == ov7.U0) {
            bm.f3(new llc(this, (byte) 7));
        } else if (i == ov7.G0) {
            bm.f3(new llc(this, (byte) 9));
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        bm.w1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        ag9 ag9Var = this.j1;
        if (ag9Var != null) {
            for (int i = 0; i < ag9Var.getChildCount(); i++) {
                try {
                    ag9Var.getChildAt(i).invalidate();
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
        ov7.f(this.a).b(this, ov7.V2);
        ov7.f(this.a).b(this, ov7.G0);
        ov7.f(this.a).b(this, ov7.N);
        ov7.f(this.a).b(this, ov7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.a).n(this, ov7.V2);
        ov7.f(this.a).n(this, ov7.G0);
        ov7.f(this.a).n(this, ov7.N);
        ov7.f(this.a).n(this, ov7.U0);
    }
}
