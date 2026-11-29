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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uec extends nz0 implements kp7 {
    public final byte S1;
    public final sk7 T1;
    public final rk7 U1;
    public final fi9 V1;
    public final qk7 W1;
    public final vh2 X1;
    public final ds0 Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashSet b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final HashMap f2;
    public final ArrayList g2;
    public final LinkedHashMap h2;
    public String i2;
    public f5a j2;
    public int k2;
    public final ArrayList l2;
    public boolean m2;
    public float n2;
    public bi2 o2;
    public final mpa p2;
    public int q2;
    public r75 r2;
    public final HashSet s2;
    public kfc t2;

    public uec(Activity activity, int i, e73 e73Var) {
        super(activity, null, true, false, e73Var);
        this.Z1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.a2 = arrayList;
        HashSet hashSet = new HashSet();
        this.b2 = hashSet;
        this.c2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.d2 = arrayList2;
        this.e2 = new ArrayList();
        this.f2 = new HashMap();
        this.g2 = new ArrayList();
        this.h2 = new LinkedHashMap();
        this.k2 = hm.L(120.0f);
        this.l2 = new ArrayList();
        final byte b = 0;
        this.m2 = false;
        byte b2 = 10;
        this.p2 = new mpa(this, (byte) 10);
        this.q2 = -1;
        this.s2 = new HashSet();
        this.a = i;
        int i2 = brb.h5;
        L(i2);
        this.s = false;
        this.S1 = (byte) 4;
        f5a f5aVar = this.j2;
        byte b3 = 1;
        if (f5aVar != null) {
            f5aVar.y = true;
        }
        qk7 qk7Var = new qk7(getContext(), e73Var, b3);
        this.W1 = qk7Var;
        qk7Var.setOnCloseClickListener(new oec(this, b2));
        qk7Var.setText(K0());
        qk7Var.setCloseImageVisible(false);
        qk7Var.f.c(false, 0.0f);
        this.o2 = new bi2(this, (byte) 4);
        rk7 rk7Var = new rk7(this, getContext(), e73Var, (byte) 1);
        this.U1 = rk7Var;
        asb.h(i2, e73Var, rk7Var);
        rk7Var.setOnSearchTextChange(new pec(this, b3));
        hashSet.isEmpty();
        rk7Var.b.r(nd6.M0(2131745532, null), false);
        fi9 fi9Var = new fi9((byte) 15, getContext(), this);
        this.V1 = fi9Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(qk7Var, 0, dve.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(rk7Var, dve.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(fi9Var, dve.f(1.0f, -1, 55, i5, 0, i5, 0));
        ds0 ds0Var = new ds0(getContext(), e73Var, (u99) null);
        this.Y1 = ds0Var;
        ds0Var.setClickable(true);
        ds0Var.setOrientation(1);
        ds0Var.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(10.0f), hm.L(10.0f));
        asb.h(i2, e73Var, ds0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(hm.L(12.0f), hm.L(4.0f), hm.L(12.0f), hm.L(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = brb.i6;
        hg0 Y = brb.Y(brb.v0(i6, this.J0), 6, 6);
        wrb M = asb.M(i6);
        linearLayout.setBackground(Y);
        asb.j(linearLayout, Y, null, M, e73Var);
        vh2 vh2Var = new vh2(24, e73Var, activity);
        this.X1 = vh2Var;
        vh2Var.b(brb.Fi, brb.j7, brb.k7);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(false, false);
        vh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(vh2Var, dve.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        asb.X(textView, brb.j5, e73Var);
        ht2.r(14.0f, 1, 2131751758, textView, null);
        linearLayout.addView(textView, dve.t(-2, -2, 16, 9, 0, 0, 0));
        s1f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: sec
            public final /* synthetic */ uec b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                uec uecVar = this.b;
                switch (b4) {
                    case 0:
                        uecVar.X1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b5 = uecVar.S1;
                        ArrayList arrayList3 = uecVar.l2;
                        HashSet hashSet2 = uecVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b5 == 0 || b5 == 2 || b5 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : uecVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                hm.t1(uecVar.U1.getEditText());
                                if (b5 != 1) {
                                    byte b6 = 0;
                                    if (b5 == 4) {
                                        kfc kfcVar = uecVar.t2;
                                        if (kfcVar != null) {
                                            vh2 vh2Var2 = uecVar.X1;
                                            kfcVar.a(Boolean.valueOf(vh2Var2 != null && vh2Var2.a.q), hashSet2);
                                            uecVar.t2 = null;
                                        }
                                        uecVar.dismiss();
                                        break;
                                    } else {
                                        List d = oo0.d(oo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (nec.b(j)) {
                                                b10.v(nd6.a0(null, null, 2131743365, fh3.s(j)), new d41(uecVar.c, uecVar.J0), R.raw.error, 36);
                                                break;
                                            } else {
                                                rz4 rz4Var = new rz4(uecVar.getContext(), uecVar.a, j, d, new pec(uecVar, b6));
                                                rz4Var.b1(false);
                                                rz4Var.show();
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
        ds0Var.addView(linearLayout, dve.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b4 = 1;
        sk7 sk7Var = new sk7(this, getContext(), e73Var, (byte) 1);
        this.T1 = sk7Var;
        ds0Var.setAlpha(0.0f);
        ds0Var.setVisibility(8);
        sk7Var.setOnClickListener(new View.OnClickListener(this) { // from class: sec
            public final /* synthetic */ uec b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                uec uecVar = this.b;
                switch (b42) {
                    case 0:
                        uecVar.X1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b5 = uecVar.S1;
                        ArrayList arrayList3 = uecVar.l2;
                        HashSet hashSet2 = uecVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b5 == 0 || b5 == 2 || b5 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : uecVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                hm.t1(uecVar.U1.getEditText());
                                if (b5 != 1) {
                                    byte b6 = 0;
                                    if (b5 == 4) {
                                        kfc kfcVar = uecVar.t2;
                                        if (kfcVar != null) {
                                            vh2 vh2Var2 = uecVar.X1;
                                            kfcVar.a(Boolean.valueOf(vh2Var2 != null && vh2Var2.a.q), hashSet2);
                                            uecVar.t2 = null;
                                        }
                                        uecVar.dismiss();
                                        break;
                                    } else {
                                        List d = oo0.d(oo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (nec.b(j)) {
                                                b10.v(nd6.a0(null, null, 2131743365, fh3.s(j)), new d41(uecVar.c, uecVar.J0), R.raw.error, 36);
                                                break;
                                            } else {
                                                rz4 rz4Var = new rz4(uecVar.getContext(), uecVar.a, j, d, new pec(uecVar, b6));
                                                rz4Var.b1(false);
                                                rz4Var.show();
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
        ds0Var.addView(sk7Var, dve.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.u0;
        viewGroup4.addView(ds0Var, dve.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.u0;
        viewGroup5.addView(frameLayout, dve.f(300.0f, -1, 87, i8, 0, i8, hm.L(68.0f)));
        f5a f5aVar2 = this.j2;
        u99 u99Var = this.n1;
        f5aVar2.n = arrayList;
        f5aVar2.f = u99Var;
        int i9 = this.u0;
        u99Var.setPadding(i9, 0, i9, hm.L(60.0f));
        this.n1.j(new c7b(this, (byte) 6));
        this.n1.setOnItemClickListener(new tec(this, e73Var, i));
        this.n1.setOnItemLongClickListener(new tec(this));
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.n1.setItemAnimator(hd3Var);
        this.n1.i(new ks(this, (byte) 10));
        rk7Var.setText("");
        rk7Var.d.b(false);
        rk7Var.b(false, hashSet, new oec(this, (byte) 11), null);
        qk7Var.setText(K0());
        jz0 jz0Var = this.o1;
        if (jz0Var != null) {
            jz0Var.setTitle(K0());
        }
        f1(false);
        d1(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(iu6.d0(this.a).j1);
        }
        h1(false, true);
    }

    @Override // my0
    public final void H() {
        super.H();
        hm.r(this.p2);
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        f5a f5aVar = new f5a(this.J0, getContext(), false);
        this.j2 = f5aVar;
        f5aVar.s = true;
        return f5aVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        byte b = this.S1;
        if (b != 0) {
            if (b == 1) {
                return nd6.M0(2131749346, null);
            }
            if (b != 2) {
                return b != 4 ? nd6.M0(2131749339, null) : nd6.M0(2131743045, null);
            }
        }
        return nd6.M0(2131749340, null);
    }

    @Override // nz0
    public final void N0(Canvas canvas, int i) {
        float max = Math.max(i, hm.m - hm.L(8.0f)) + hm.L(8.0f);
        qk7 qk7Var = this.W1;
        qk7Var.setTranslationY(max);
        float translationY = qk7Var.getTranslationY() + qk7Var.getMeasuredHeight();
        rk7 rk7Var = this.U1;
        rk7Var.setTranslationY(translationY);
        float translationY2 = rk7Var.getTranslationY() + rk7Var.getMeasuredHeight();
        this.V1.setTranslationY(translationY2);
        this.n1.setTranslationY((r2.getMeasuredHeight() + (rk7Var.getMeasuredHeight() + qk7Var.getMeasuredHeight())) - hm.L(8.0f));
    }

    public final void Z0() {
        byte b;
        if (!this.b2.isEmpty() || (b = this.S1) == 1 || b == 2 || b == 4) {
            if (this.m2) {
                return;
            }
            this.m2 = true;
            hm.d3(new oec(this, (byte) 3), 10L);
            return;
        }
        if (this.m2) {
            this.m2 = false;
            hm.d3(new oec(this, (byte) 4), 10L);
        }
    }

    @Override // my0
    public final void a0(Configuration configuration) {
        g1(false, true);
    }

    public final void a1() {
        if (TextUtils.isEmpty(this.i2)) {
            return;
        }
        this.i2 = null;
        this.U1.setText("");
        hm.r(this.p2);
        g1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [qec] */
    /* JADX WARN: Type inference failed for: r3v1, types: [qec] */
    public final e5a b1(e5a e5aVar) {
        TLRPC.User user = e5aVar.c;
        if (this.S1 != 4) {
            e5aVar.m = new jmb(this, user, (byte) 10);
            return e5aVar;
        }
        if (user == null) {
            return e5aVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: qec
            public final /* synthetic */ uec b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                uec uecVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = uecVar.b2;
                        hashSet.add(Long.valueOf(j2));
                        kfc kfcVar = uecVar.t2;
                        if (kfcVar != null) {
                            kfcVar.a(Boolean.FALSE, hashSet);
                            uecVar.t2 = null;
                        }
                        uecVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = uecVar.b2;
                        hashSet2.add(Long.valueOf(j2));
                        kfc kfcVar2 = uecVar.t2;
                        if (kfcVar2 != null) {
                            kfcVar2.a(Boolean.TRUE, hashSet2);
                            uecVar.t2 = null;
                        }
                        uecVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: qec
            public final /* synthetic */ uec b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                uec uecVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = uecVar.b2;
                        hashSet.add(Long.valueOf(j2));
                        kfc kfcVar = uecVar.t2;
                        if (kfcVar != null) {
                            kfcVar.a(Boolean.FALSE, hashSet);
                            uecVar.t2 = null;
                        }
                        uecVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = uecVar.b2;
                        hashSet2.add(Long.valueOf(j2));
                        kfc kfcVar2 = uecVar.t2;
                        if (kfcVar2 != null) {
                            kfcVar2.a(Boolean.TRUE, hashSet2);
                            uecVar.t2 = null;
                        }
                        uecVar.dismiss();
                        break;
                }
            }
        };
        e5aVar.n = r2;
        e5aVar.o = r3;
        return e5aVar;
    }

    public final int c1() {
        if (this.S1 == 4) {
            return Math.max(0, (ye7.t1(this.a).m4.E3.f() - this.s2.size()) - 1);
        }
        return 10;
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.c2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(rw2.r(this.a).f0);
            this.f2.putAll(rw2.r(this.a).h0);
            this.g2.addAll(rw2.r(this.a).i0);
            if (z) {
                g1(true, true);
            }
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T2) {
            dismiss();
            return;
        }
        if (i == op7.N) {
            hm.c3(new oec(this, (byte) 0));
        } else if (i == op7.S0) {
            hm.c3(new oec(this, (byte) 7));
        } else if (i == op7.E0) {
            hm.c3(new oec(this, (byte) 9));
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        hm.t1(this.U1.getEditText());
        super.dismiss();
    }

    public final void e1() {
        String H = this.S1 == 4 ? nd6.H(',', "UserSelectorLimit", c1()) : nd6.M0(2131753233, null);
        wqb wqbVar = this.J0;
        dy0 dy0Var = this.c;
        new d41(dy0Var, wqbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            dy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void f1(boolean z) {
        sk7 sk7Var = this.T1;
        sk7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.S1;
        HashSet hashSet = this.b2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) nd6.M0(2131752572, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) nd6.M0(2131749418, "GiftPremiumProceedBtn"));
        } else if (nd6.a0) {
            spannableStringBuilder.append((CharSequence) nd6.M0(2131749431, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131749431, "GiftPremiumChooseRecipientsBtn"));
        }
        sk7Var.c(hashSet.size(), true);
        sk7Var.i(spannableStringBuilder, z, false);
        sk7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(boolean z, boolean z2) {
        int L;
        TLRPC.User f;
        float f2;
        float f3;
        long j;
        e5a e5aVar;
        int size;
        int i;
        int i2;
        int i3;
        HashSet hashSet;
        f5a f5aVar;
        ArrayList arrayList = this.Z1;
        arrayList.clear();
        ArrayList arrayList2 = this.a2;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.i2);
        HashSet hashSet2 = this.s2;
        HashSet hashSet3 = this.b2;
        if (isEmpty) {
            TLRPC.UserFull Z1 = ye7.t1(this.a).Z1(aec.h(this.a).e());
            if (Z1 == null) {
                ye7.t1(this.a).g3(aec.h(this.a).f(), 0, true, null);
            }
            byte b = this.S1;
            if ((b == 0 || b == 2) && Z1 != null && Z1.birthday == null) {
                L = hm.L(50.0f);
                String M0 = nd6.M0(2131749315, null);
                e5a e5aVar2 = new e5a(9, false);
                e5aVar2.h = (byte) 1;
                e5aVar2.i = R.drawable.menu_birthday;
                e5aVar2.f = M0;
                arrayList2.add(e5aVar2);
            } else {
                L = 0;
            }
            if (this.r2 != null && b == 4) {
                String M02 = nd6.M0(2131743040, null);
                e5a e5aVar3 = new e5a(9, false);
                e5aVar3.h = (byte) 3;
                e5aVar3.i = R.drawable.msg2_link2;
                e5aVar3.f = M02;
                arrayList2.add(e5aVar3);
            }
            if ((b == 0 || b == 2) && (f = aec.h(this.a).f()) != null) {
                arrayList2.add(e5a.b(nd6.M0(2131750026, null)));
                e5a c = e5a.c(f, hashSet3.contains(Long.valueOf(f.id)));
                c.g = nd6.M0(2131750027, null);
                arrayList2.add(c);
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.d2;
            if (arrayList4.isEmpty()) {
                f2 = 56.0f;
                f3 = 32.0f;
                j = 0;
            } else {
                ArrayList arrayList5 = new ArrayList();
                f2 = 56.0f;
                int size2 = arrayList4.size();
                int i4 = 0;
                f3 = 32.0f;
                while (i4 < size2) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (Y1 != null) {
                        long j2 = Y1.id;
                        if (j2 != 0 && !Y1.self && !Y1.bot && !nec.C(j2) && !nec.z(Y1) && !hashSet2.contains(Long.valueOf(Y1.id))) {
                            if (hashSet3.contains(Long.valueOf(Y1.id))) {
                                arrayList3.add(Long.valueOf(Y1.id));
                            }
                            L += hm.L(56.0f);
                            e5a c2 = e5a.c(Y1, hashSet3.contains(Long.valueOf(Y1.id)));
                            b1(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                j = 0;
                if (!arrayList5.isEmpty()) {
                    L += hm.L(32.0f);
                    e5aVar = e5a.b(nd6.M0(2131749429, null));
                    arrayList2.add(e5aVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.g2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (TLRPC.TL_contact tL_contact : (List) this.f2.get(str)) {
                            long e = aec.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet2.contains(Long.valueOf(j3))) {
                                i3 = L;
                                hashSet = hashSet2;
                            } else {
                                i3 = L;
                                hashSet = hashSet2;
                                TLRPC.User Y12 = ye7.t1(this.a).Y1(Long.valueOf(tL_contact.user_id));
                                if (Y12 != null && !Y12.bot && !nec.C(Y12.id)) {
                                    int L2 = hm.L(f2) + i3;
                                    if (hashSet3.contains(Long.valueOf(Y12.id))) {
                                        arrayList3.add(Long.valueOf(Y12.id));
                                    }
                                    e5a c3 = e5a.c(Y12, hashSet3.contains(Long.valueOf(Y12.id)));
                                    b1(c3);
                                    arrayList8.add(c3);
                                    L = L2;
                                    arrayList7 = arrayList9;
                                    hashSet2 = hashSet;
                                    size = i5;
                                }
                            }
                            arrayList7 = arrayList9;
                            hashSet2 = hashSet;
                            L = i3;
                            size = i5;
                        }
                        int i6 = L;
                        ArrayList arrayList10 = arrayList7;
                        int i7 = size;
                        HashSet hashSet4 = hashSet2;
                        if (arrayList8.isEmpty()) {
                            L = i6;
                        } else {
                            L = hm.L(f3) + i6;
                            String upperCase = str.toUpperCase();
                            e5a e5aVar4 = new e5a(7, false);
                            e5aVar4.f = upperCase;
                            arrayList2.add(e5aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        hashSet2 = hashSet4;
                        size = i7;
                    }
                    if (e5aVar != null && arrayList3.size() > 0 && !hashSet3.isEmpty()) {
                        String M03 = nd6.M0(2131751390, null);
                        jmb jmbVar = new jmb(this, arrayList3, (byte) 9);
                        e5aVar.g = M03;
                        e5aVar.l = jmbVar;
                    }
                    i2 = L;
                }
            }
            e5aVar = null;
            ArrayList arrayList72 = this.g2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (e5aVar != null) {
                String M032 = nd6.M0(2131751390, null);
                jmb jmbVar2 = new jmb(this, arrayList3, (byte) 9);
                e5aVar.g = M032;
                e5aVar.l = jmbVar2;
            }
            i2 = L;
        } else {
            ArrayList arrayList11 = this.e2;
            int size3 = arrayList11.size();
            i2 = 0;
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList11.get(i8);
                i8++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (!user.bot && !nec.C(user.id)) {
                        long j4 = user.id;
                        i2 += hm.L(56.0f);
                        if (!hashSet2.contains(Long.valueOf(user.id))) {
                            e5a c4 = e5a.c(user, hashSet3.contains(Long.valueOf(j4)));
                            b1(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new e5a(5, false));
            i2 += hm.L(150.0f);
        }
        int max = Math.max(0, ((int) (hm.q.y * 0.6f)) - i2);
        e5a e5aVar5 = new e5a(-1, false);
        e5aVar5.k = max;
        arrayList2.add(e5aVar5);
        if (!z2 || (f5aVar = this.j2) == null) {
            return;
        }
        if (z) {
            f5aVar.E(arrayList, arrayList2);
        } else {
            f5aVar.f();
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
    public final void h1(boolean r10, boolean r11) {
        /*
            r9 = this;
            r9.g1(r10, r11)
            r11 = -1
            r0 = 0
            r2 = r11
            r1 = r0
            r3 = r1
        L8:
            u99 r4 = r9.n1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof w5a
            if (r5 == 0) goto L3e
            int r5 = androidx.recyclerview.widget.RecyclerView.S(r4)
            int r6 = r5 + (-1)
            if (r6 < 0) goto L3e
            java.util.ArrayList r7 = r9.a2
            int r8 = r7.size()
            if (r6 >= r8) goto L3e
            if (r2 != r11) goto L2b
            r2 = r5
        L2b:
            java.lang.Object r3 = r7.get(r6)
            e5a r3 = (e5a) r3
            w5a r4 = (w5a) r4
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
            f5a r11 = r9.j2
            r11.l(r0, r2)
            f5a r11 = r9.j2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.l(r3, r0)
        L52:
            r9.f1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uec.h1(boolean, boolean):void");
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.T2);
        op7.f(this.a).b(this, op7.E0);
        op7.f(this.a).b(this, op7.N);
        op7.f(this.a).b(this, op7.S0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.T2);
        op7.f(this.a).n(this, op7.E0);
        op7.f(this.a).n(this, op7.N);
        op7.f(this.a).n(this, op7.S0);
    }

    @Override // my0
    public final void q0() {
        super.q0();
        u99 u99Var = this.n1;
        if (u99Var != null) {
            for (int i = 0; i < u99Var.getChildCount(); i++) {
                try {
                    u99Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            }
        }
    }
}
