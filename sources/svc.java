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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class svc extends j11 implements r28 {
    public final byte R1;
    public final uv7 S1;
    public final tv7 T1;
    public final a79 U1;
    public final sv7 V1;
    public final dl2 W1;
    public final zt0 X1;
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
    public yja i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public il2 n2;
    public final l2b o2;
    public int p2;
    public ji5 q2;
    public final HashSet r2;
    public vwc s2;

    public svc(Activity activity, int i, za3 za3Var) {
        super((Context) activity, (e) null, true, false, (z6c) za3Var);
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
        this.o2 = new l2b(this, (byte) 12);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = d7c.b5;
        H(i2);
        this.r = false;
        this.R1 = (byte) 4;
        yja yjaVar = this.i2;
        byte b2 = 1;
        if (yjaVar != null) {
            yjaVar.y = true;
        }
        sv7 sv7Var = new sv7(getContext(), za3Var, b2);
        this.V1 = sv7Var;
        sv7Var.setOnCloseClickListener(new mvc(this, (byte) 10));
        sv7Var.setText(F0());
        sv7Var.setCloseImageVisible(false);
        sv7Var.f.c(false, 0.0f);
        this.n2 = new il2(this, (byte) 4);
        tv7 tv7Var = new tv7(this, getContext(), za3Var, (byte) 1);
        this.T1 = tv7Var;
        f8c.h(i2, za3Var, tv7Var);
        tv7Var.setOnSearchTextChange(new nvc(this, b2));
        hashSet.isEmpty();
        tv7Var.b.s(uo6.M0(2131745398, null), false);
        a79 a79Var = new a79((byte) 16, getContext(), this);
        this.U1 = a79Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(sv7Var, 0, eff.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(tv7Var, eff.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(a79Var, eff.f(1.0f, -1, 55, i5, 0, i5, 0));
        zt0 zt0Var = new zt0(getContext(), za3Var, (un9) null);
        this.X1 = zt0Var;
        zt0Var.setClickable(true);
        zt0Var.setOrientation(1);
        zt0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        f8c.h(i2, za3Var, zt0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = d7c.c6;
        k3a W = d7c.W(d7c.u0(i6, this.K0), 6, 6);
        b8c M = f8c.M(i6);
        linearLayout.setBackground(W);
        f8c.j(linearLayout, W, null, M, za3Var);
        dl2 dl2Var = new dl2(24, za3Var, activity);
        this.W1 = dl2Var;
        dl2Var.b(d7c.xi, d7c.d7, d7c.e7);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(false, false);
        dl2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(dl2Var, eff.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        f8c.X(textView, d7c.d5, za3Var);
        yw2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, eff.t(-2, -2, 16, 9, 0, 0, 0));
        slf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: qvc
            public final /* synthetic */ svc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                svc svcVar = this.b;
                switch (b3) {
                    case 0:
                        svcVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = svcVar.R1;
                        ArrayList arrayList3 = svcVar.k2;
                        HashSet hashSet2 = svcVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : svcVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cn.x1(svcVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        vwc vwcVar = svcVar.s2;
                                        if (vwcVar != null) {
                                            dl2 dl2Var2 = svcVar.W1;
                                            vwcVar.a(Boolean.valueOf(dl2Var2 != null && dl2Var2.a.q), hashSet2);
                                            svcVar.s2 = null;
                                        }
                                        svcVar.dismiss();
                                        break;
                                    } else {
                                        List d = mq0.d(mq0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (lvc.b(j)) {
                                                y50.w(uo6.a0(null, null, 2131743191, im3.s(j)), new b61(svcVar.c, svcVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                b95 b95Var = new b95(svcVar.getContext(), svcVar.a, j, d, new nvc(svcVar, b5));
                                                b95Var.W0(false);
                                                b95Var.show();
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
        zt0Var.addView(linearLayout, eff.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        uv7 uv7Var = new uv7(this, getContext(), za3Var, (byte) 1);
        this.S1 = uv7Var;
        zt0Var.setAlpha(0.0f);
        zt0Var.setVisibility(8);
        uv7Var.setOnClickListener(new View.OnClickListener(this) { // from class: qvc
            public final /* synthetic */ svc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                svc svcVar = this.b;
                switch (b32) {
                    case 0:
                        svcVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = svcVar.R1;
                        ArrayList arrayList3 = svcVar.k2;
                        HashSet hashSet2 = svcVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : svcVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cn.x1(svcVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        vwc vwcVar = svcVar.s2;
                                        if (vwcVar != null) {
                                            dl2 dl2Var2 = svcVar.W1;
                                            vwcVar.a(Boolean.valueOf(dl2Var2 != null && dl2Var2.a.q), hashSet2);
                                            svcVar.s2 = null;
                                        }
                                        svcVar.dismiss();
                                        break;
                                    } else {
                                        List d = mq0.d(mq0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (lvc.b(j)) {
                                                y50.w(uo6.a0(null, null, 2131743191, im3.s(j)), new b61(svcVar.c, svcVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                b95 b95Var = new b95(svcVar.getContext(), svcVar.a, j, d, new nvc(svcVar, b5));
                                                b95Var.W0(false);
                                                b95Var.show();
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
        zt0Var.addView(uv7Var, eff.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(zt0Var, eff.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, eff.f(300.0f, -1, 87, i8, 0, i8, cn.M(68.0f)));
        yja yjaVar2 = this.i2;
        un9 un9Var = this.m1;
        yjaVar2.n = arrayList;
        yjaVar2.f = un9Var;
        int i9 = this.v0;
        un9Var.setPadding(i9, 0, i9, cn.M(60.0f));
        byte b4 = 11;
        this.m1.l(new wbb(this, b4));
        this.m1.setOnItemClickListener(new rvc(this, za3Var, i));
        this.m1.setOnItemLongClickListener(new rvc(this));
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.m1.setItemAnimator(rh3Var);
        this.m1.i(new mt(this, (byte) 12));
        tv7Var.setText("");
        tv7Var.d.b(false);
        tv7Var.b(false, hashSet, new mvc(this, b4), null);
        sv7Var.setText(F0());
        f11 f11Var = this.n1;
        if (f11Var != null) {
            f11Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(i57.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        yja yjaVar = new yja(this.K0, getContext(), false);
        this.i2 = yjaVar;
        yjaVar.s = true;
        return yjaVar;
    }

    @Override // h01
    public final void D() {
        super.D();
        cn.r(this.o2);
    }

    @Override // j11
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return uo6.M0(2131749278, null);
            }
            if (b != 2) {
                return b != 4 ? uo6.M0(2131749271, null) : uo6.M0(2131742870, null);
            }
        }
        return uo6.M0(2131749272, null);
    }

    @Override // j11
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, cn.m - cn.M(8.0f)) + cn.M(8.0f);
        sv7 sv7Var = this.V1;
        sv7Var.setTranslationY(max);
        float translationY = sv7Var.getTranslationY() + sv7Var.getMeasuredHeight();
        tv7 tv7Var = this.T1;
        tv7Var.setTranslationY(translationY);
        float translationY2 = tv7Var.getTranslationY() + tv7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (tv7Var.getMeasuredHeight() + sv7Var.getMeasuredHeight())) - cn.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            cn.h3(new mvc(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            cn.h3(new mvc(this, (byte) 4), 10L);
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

    @Override // h01
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ovc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [ovc] */
    public final xja W0(xja xjaVar) {
        TLRPC.User user = xjaVar.c;
        if (this.R1 != 4) {
            xjaVar.m = new i1c(this, user, (byte) 13);
            return xjaVar;
        }
        if (user == null) {
            return xjaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: ovc
            public final /* synthetic */ svc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                svc svcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = svcVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        vwc vwcVar = svcVar.s2;
                        if (vwcVar != null) {
                            vwcVar.a(Boolean.FALSE, hashSet);
                            svcVar.s2 = null;
                        }
                        svcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = svcVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        vwc vwcVar2 = svcVar.s2;
                        if (vwcVar2 != null) {
                            vwcVar2.a(Boolean.TRUE, hashSet2);
                            svcVar.s2 = null;
                        }
                        svcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: ovc
            public final /* synthetic */ svc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                svc svcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = svcVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        vwc vwcVar = svcVar.s2;
                        if (vwcVar != null) {
                            vwcVar.a(Boolean.FALSE, hashSet);
                            svcVar.s2 = null;
                        }
                        svcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = svcVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        vwc vwcVar2 = svcVar.s2;
                        if (vwcVar2 != null) {
                            vwcVar2.a(Boolean.TRUE, hashSet2);
                            svcVar.s2 = null;
                        }
                        svcVar.dismiss();
                        break;
                }
            }
        };
        xjaVar.n = r2;
        xjaVar.o = r3;
        return xjaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (cq7.w1(this.a).r4.L3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(h03.r(this.a).i0);
            this.e2.putAll(h03.r(this.a).k0);
            this.f2.addAll(h03.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.R1 == 4 ? uo6.H(',', "UserSelectorLimit", X0()) : uo6.M0(2131753227, null);
        z6c z6cVar = this.K0;
        yz0 yz0Var = this.c;
        new b61(yz0Var, z6cVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            yz0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        uv7 uv7Var = this.S1;
        uv7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) uo6.M0(2131752566, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749350, "GiftPremiumProceedBtn"));
        } else if (uo6.a0) {
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
        }
        uv7Var.c(hashSet.size(), true);
        uv7Var.i(spannableStringBuilder, z, false);
        uv7Var.setEnabled(hashSet.size() > 0);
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
        xja xjaVar;
        int size;
        int i;
        int i2;
        int i3;
        yja yjaVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            TLRPC.UserFull c2 = cq7.w1(this.a).c2(yuc.h(this.a).e());
            if (c2 == null) {
                cq7.w1(this.a).k3(yuc.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && c2 != null && c2.birthday == null) {
                M = cn.M(50.0f);
                String M0 = uo6.M0(2131749235, null);
                xja xjaVar2 = new xja(9, false);
                xjaVar2.h = (byte) 1;
                xjaVar2.i = R.drawable.menu_birthday;
                xjaVar2.f = M0;
                arrayList2.add(xjaVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = uo6.M0(2131742865, null);
                xja xjaVar3 = new xja(9, false);
                xjaVar3.h = (byte) 3;
                xjaVar3.i = R.drawable.msg2_link2;
                xjaVar3.f = M02;
                arrayList2.add(xjaVar3);
            }
            if ((b == 0 || b == 2) && (f = yuc.h(this.a).f()) != null) {
                arrayList2.add(xja.b(uo6.M0(2131749977, null)));
                xja c = xja.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = uo6.M0(2131749978, null);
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
                    cq7 w1 = cq7.w1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User b2 = w1.b2(Long.valueOf(peer.user_id));
                    if (b2 != null) {
                        long j2 = b2.id;
                        if (j2 != 0 && !b2.self && !b2.bot && !lvc.C(j2) && !lvc.z(b2) && !hashSet.contains(Long.valueOf(b2.id))) {
                            if (hashSet2.contains(Long.valueOf(b2.id))) {
                                arrayList3.add(Long.valueOf(b2.id));
                            }
                            M += cn.M(56.0f);
                            xja c3 = xja.c(b2, hashSet2.contains(Long.valueOf(b2.id)));
                            W0(c3);
                            arrayList5.add(c3);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += cn.M(32.0f);
                    xjaVar = xja.b(uo6.M0(2131749361, null));
                    arrayList2.add(xjaVar);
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
                            long e = yuc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User b22 = cq7.w1(this.a).b2(Long.valueOf(tL_contact.user_id));
                                if (b22 == null || b22.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!lvc.C(b22.id)) {
                                        int M2 = cn.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(b22.id))) {
                                            arrayList3.add(Long.valueOf(b22.id));
                                        }
                                        xja c4 = xja.c(b22, hashSet2.contains(Long.valueOf(b22.id)));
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
                            M = cn.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            xja xjaVar4 = new xja(7, false);
                            xjaVar4.f = upperCase;
                            arrayList2.add(xjaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (xjaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = uo6.M0(2131751380, null);
                        i1c i1cVar = new i1c(this, arrayList3, (byte) 12);
                        xjaVar.g = M03;
                        xjaVar.l = i1cVar;
                    }
                    i2 = M;
                }
            }
            xjaVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (xjaVar != null) {
                String M032 = uo6.M0(2131751380, null);
                i1c i1cVar2 = new i1c(this, arrayList3, (byte) 12);
                xjaVar.g = M032;
                xjaVar.l = i1cVar2;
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
                    if (!user.bot && !lvc.C(user.id)) {
                        long j4 = user.id;
                        i2 += cn.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            xja c5 = xja.c(user, hashSet2.contains(Long.valueOf(j4)));
                            W0(c5);
                            arrayList2.add(c5);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new xja(5, false));
            i2 += cn.M(150.0f);
        }
        int max = Math.max(0, ((int) (cn.q.y * 0.6f)) - i2);
        xja xjaVar5 = new xja(-1, false);
        xjaVar5.k = max;
        arrayList2.add(xjaVar5);
        if (!z2 || (yjaVar = this.i2) == null) {
            return;
        }
        if (z) {
            yjaVar.E(arrayList, arrayList2);
        } else {
            yjaVar.f();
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
            un9 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof qka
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
            xja r3 = (xja) r3
            qka r4 = (qka) r4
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
            yja r11 = r9.i2
            r11.m(r0, r2)
            yja r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: svc.c1(boolean, boolean):void");
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V2) {
            dismiss();
            return;
        }
        if (i == v28.N) {
            cn.g3(new mvc(this, (byte) 0));
        } else if (i == v28.U0) {
            cn.g3(new mvc(this, (byte) 7));
        } else if (i == v28.G0) {
            cn.g3(new mvc(this, (byte) 9));
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        cn.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override // h01
    public final void l0() {
        super.l0();
        un9 un9Var = this.m1;
        if (un9Var != null) {
            for (int i = 0; i < un9Var.getChildCount(); i++) {
                try {
                    un9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).b(this, v28.V2);
        v28.f(this.a).b(this, v28.G0);
        v28.f(this.a).b(this, v28.N);
        v28.f(this.a).b(this, v28.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.a).n(this, v28.V2);
        v28.f(this.a).n(this, v28.G0);
        v28.f(this.a).n(this, v28.N);
        v28.f(this.a).n(this, v28.U0);
    }
}
