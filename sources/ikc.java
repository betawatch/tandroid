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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ikc extends wz0 implements zu7 {
    public final byte O1;
    public final mo7 P1;
    public final lo7 Q1;
    public final uy8 R1;
    public final ko7 S1;
    public final mi2 T1;
    public final ls0 U1;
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
    public laa f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public si2 k2;
    public final fsa l2;
    public int m2;
    public lb5 n2;
    public final HashSet o2;
    public zkc p2;

    public ikc(Activity activity, int i, f83 f83Var) {
        super(activity, null, true, false, f83Var);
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
        this.l2 = new fsa(this, (byte) 11);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = nwb.h5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        laa laaVar = this.f2;
        byte b2 = 1;
        if (laaVar != null) {
            laaVar.y = true;
        }
        ko7 ko7Var = new ko7(getContext(), f83Var, b2);
        this.S1 = ko7Var;
        ko7Var.setOnCloseClickListener(new ckc(this, (byte) 10));
        ko7Var.setText(E0());
        ko7Var.setCloseImageVisible(false);
        ko7Var.f.c(false, 0.0f);
        this.k2 = new si2(this, (byte) 4);
        lo7 lo7Var = new lo7(this, getContext(), f83Var, (byte) 1);
        this.Q1 = lo7Var;
        lxb.h(i2, f83Var, lo7Var);
        lo7Var.setOnSearchTextChange(new dkc(this, b2));
        hashSet.isEmpty();
        lo7Var.b.s(kh6.M0(2131745500, null), false);
        uy8 uy8Var = new uy8((byte) 16, getContext(), this);
        this.R1 = uy8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(ko7Var, 0, k1f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(lo7Var, k1f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(uy8Var, k1f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ls0 ls0Var = new ls0(getContext(), f83Var, (hf9) null);
        this.U1 = ls0Var;
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        lxb.h(i2, f83Var, ls0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = nwb.i6;
        pg0 Y = nwb.Y(nwb.w0(i6, this.H0), 6, 6);
        hxb M = lxb.M(i6);
        linearLayout.setBackground(Y);
        lxb.j(linearLayout, Y, null, M, f83Var);
        mi2 mi2Var = new mi2(24, f83Var, activity);
        this.T1 = mi2Var;
        mi2Var.b(nwb.Di, nwb.j7, nwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(mi2Var, k1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        lxb.X(textView, nwb.j5, f83Var);
        lu2.q(14.0f, 1, 2131751783, textView, null);
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 9, 0, 0, 0));
        w7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: gkc
            public final /* synthetic */ ikc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ikc ikcVar = this.b;
                switch (b3) {
                    case 0:
                        ikcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = ikcVar.O1;
                        ArrayList arrayList3 = ikcVar.h2;
                        HashSet hashSet2 = ikcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ikcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(ikcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        zkc zkcVar = ikcVar.p2;
                                        if (zkcVar != null) {
                                            mi2 mi2Var2 = ikcVar.T1;
                                            zkcVar.a(Boolean.valueOf(mi2Var2 != null && mi2Var2.a.q), hashSet2);
                                            ikcVar.p2 = null;
                                        }
                                        ikcVar.dismiss();
                                        break;
                                    } else {
                                        List d = wo0.d(wo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (bkc.b(j)) {
                                                k10.v(kh6.a0(null, null, 2131743330, gi3.s(j)), new m41(ikcVar.c, ikcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                a35 a35Var = new a35(ikcVar.getContext(), ikcVar.a, j, d, new dkc(ikcVar, b5));
                                                a35Var.V0(false);
                                                a35Var.show();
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
        ls0Var.addView(linearLayout, k1f.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        mo7 mo7Var = new mo7(this, getContext(), f83Var, (byte) 1);
        this.P1 = mo7Var;
        ls0Var.setAlpha(0.0f);
        ls0Var.setVisibility(8);
        mo7Var.setOnClickListener(new View.OnClickListener(this) { // from class: gkc
            public final /* synthetic */ ikc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ikc ikcVar = this.b;
                switch (b32) {
                    case 0:
                        ikcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = ikcVar.O1;
                        ArrayList arrayList3 = ikcVar.h2;
                        HashSet hashSet2 = ikcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ikcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(ikcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        zkc zkcVar = ikcVar.p2;
                                        if (zkcVar != null) {
                                            mi2 mi2Var2 = ikcVar.T1;
                                            zkcVar.a(Boolean.valueOf(mi2Var2 != null && mi2Var2.a.q), hashSet2);
                                            ikcVar.p2 = null;
                                        }
                                        ikcVar.dismiss();
                                        break;
                                    } else {
                                        List d = wo0.d(wo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (bkc.b(j)) {
                                                k10.v(kh6.a0(null, null, 2131743330, gi3.s(j)), new m41(ikcVar.c, ikcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                a35 a35Var = new a35(ikcVar.getContext(), ikcVar.a, j, d, new dkc(ikcVar, b5));
                                                a35Var.V0(false);
                                                a35Var.show();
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
        ls0Var.addView(mo7Var, k1f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(ls0Var, k1f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, k1f.f(300.0f, -1, 87, i8, 0, i8, bm.M(68.0f)));
        laa laaVar2 = this.f2;
        hf9 hf9Var = this.j1;
        laaVar2.n = arrayList;
        laaVar2.f = hf9Var;
        int i9 = this.s0;
        hf9Var.setPadding(i9, 0, i9, bm.M(60.0f));
        this.j1.j(new c7b(this, (byte) 9));
        this.j1.setOnItemClickListener(new hkc(this, f83Var, i));
        this.j1.setOnItemLongClickListener(new hkc(this));
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.j1.setItemAnimator(je3Var);
        this.j1.i(new js(this, (byte) 10));
        lo7Var.setText("");
        lo7Var.d.b(false);
        lo7Var.b(false, hashSet, new ckc(this, (byte) 11), null);
        ko7Var.setText(E0());
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(dy6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        laa laaVar = new laa(this.H0, getContext(), false);
        this.f2 = laaVar;
        laaVar.s = true;
        return laaVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return kh6.M0(2131749362, null);
            }
            if (b != 2) {
                return b != 4 ? kh6.M0(2131749355, null) : kh6.M0(2131743010, null);
            }
        }
        return kh6.M0(2131749356, null);
    }

    @Override // vy0
    public final void F() {
        super.F();
        bm.r(this.l2);
    }

    @Override // wz0
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, bm.m - bm.M(8.0f)) + bm.M(8.0f);
        ko7 ko7Var = this.S1;
        ko7Var.setTranslationY(max);
        float translationY = ko7Var.getTranslationY() + ko7Var.getMeasuredHeight();
        lo7 lo7Var = this.Q1;
        lo7Var.setTranslationY(translationY);
        float translationY2 = lo7Var.getTranslationY() + lo7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (lo7Var.getMeasuredHeight() + ko7Var.getMeasuredHeight())) - bm.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            bm.g3(new ckc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            bm.g3(new ckc(this, (byte) 4), 10L);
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

    /* JADX WARN: Type inference failed for: r2v2, types: [ekc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [ekc] */
    public final kaa V0(kaa kaaVar) {
        TLRPC.User user = kaaVar.c;
        if (this.O1 != 4) {
            kaaVar.m = new ahb(this, user, (byte) 15);
            return kaaVar;
        }
        if (user == null) {
            return kaaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: ekc
            public final /* synthetic */ ikc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                ikc ikcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = ikcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        zkc zkcVar = ikcVar.p2;
                        if (zkcVar != null) {
                            zkcVar.a(Boolean.FALSE, hashSet);
                            ikcVar.p2 = null;
                        }
                        ikcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = ikcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        zkc zkcVar2 = ikcVar.p2;
                        if (zkcVar2 != null) {
                            zkcVar2.a(Boolean.TRUE, hashSet2);
                            ikcVar.p2 = null;
                        }
                        ikcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: ekc
            public final /* synthetic */ ikc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                ikc ikcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = ikcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        zkc zkcVar = ikcVar.p2;
                        if (zkcVar != null) {
                            zkcVar.a(Boolean.FALSE, hashSet);
                            ikcVar.p2 = null;
                        }
                        ikcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = ikcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        zkc zkcVar2 = ikcVar.p2;
                        if (zkcVar2 != null) {
                            zkcVar2.a(Boolean.TRUE, hashSet2);
                            ikcVar.p2 = null;
                        }
                        ikcVar.dismiss();
                        break;
                }
            }
        };
        kaaVar.n = r2;
        kaaVar.o = r3;
        return kaaVar;
    }

    @Override // vy0
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (xi7.s1(this.a).n4.H3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(sx2.r(this.a).f0);
            this.b2.putAll(sx2.r(this.a).h0);
            this.c2.addAll(sx2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String H = this.O1 == 4 ? kh6.H(',', "UserSelectorLimit", W0()) : kh6.M0(2131753258, null);
        iwb iwbVar = this.H0;
        my0 my0Var = this.c;
        new m41(my0Var, iwbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            my0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        mo7 mo7Var = this.P1;
        mo7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) kh6.M0(2131752597, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) kh6.M0(2131749434, "GiftPremiumProceedBtn"));
        } else if (kh6.a0) {
            spannableStringBuilder.append((CharSequence) kh6.M0(2131749447, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) kh6.M0(2131749447, "GiftPremiumChooseRecipientsBtn"));
        }
        mo7Var.c(hashSet.size(), true);
        mo7Var.i(spannableStringBuilder, z, false);
        mo7Var.setEnabled(hashSet.size() > 0);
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
        kaa kaaVar;
        int size;
        int i;
        int i2;
        int i3;
        laa laaVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull Y1 = xi7.s1(this.a).Y1(njc.h(this.a).e());
            if (Y1 == null) {
                xi7.s1(this.a).f3(njc.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = bm.M(50.0f);
                String M0 = kh6.M0(2131749331, null);
                kaa kaaVar2 = new kaa(9, false);
                kaaVar2.h = (byte) 1;
                kaaVar2.i = R.drawable.menu_birthday;
                kaaVar2.f = M0;
                arrayList2.add(kaaVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = kh6.M0(2131743005, null);
                kaa kaaVar3 = new kaa(9, false);
                kaaVar3.h = (byte) 3;
                kaaVar3.i = R.drawable.msg2_link2;
                kaaVar3.f = M02;
                arrayList2.add(kaaVar3);
            }
            if ((b == 0 || b == 2) && (f = njc.h(this.a).f()) != null) {
                arrayList2.add(kaa.b(kh6.M0(2131750051, null)));
                kaa c = kaa.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = kh6.M0(2131750052, null);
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
                    xi7 s1 = xi7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !bkc.C(j2) && !bkc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += bm.M(56.0f);
                            kaa c2 = kaa.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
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
                    kaaVar = kaa.b(kh6.M0(2131749445, null));
                    arrayList2.add(kaaVar);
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
                            long e = njc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = xi7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!bkc.C(X12.id)) {
                                        int M2 = bm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        kaa c3 = kaa.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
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
                            kaa kaaVar4 = new kaa(7, false);
                            kaaVar4.f = upperCase;
                            arrayList2.add(kaaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (kaaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = kh6.M0(2131751415, null);
                        ahb ahbVar = new ahb(this, arrayList3, (byte) 14);
                        kaaVar.g = M03;
                        kaaVar.l = ahbVar;
                    }
                    i2 = M;
                }
            }
            kaaVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (kaaVar != null) {
                String M032 = kh6.M0(2131751415, null);
                ahb ahbVar2 = new ahb(this, arrayList3, (byte) 14);
                kaaVar.g = M032;
                kaaVar.l = ahbVar2;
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
                    if (!user.bot && !bkc.C(user.id)) {
                        long j4 = user.id;
                        i2 += bm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            kaa c4 = kaa.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new kaa(5, false));
            i2 += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i2);
        kaa kaaVar5 = new kaa(-1, false);
        kaaVar5.k = max;
        arrayList2.add(kaaVar5);
        if (!z2 || (laaVar = this.f2) == null) {
            return;
        }
        if (z) {
            laaVar.E(arrayList, arrayList2);
        } else {
            laaVar.f();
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
            hf9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof cba
            if (r5 == 0) goto L3e
            int r5 = androidx.recyclerview.widget.RecyclerView.S(r4)
            int r6 = r5 + (-1)
            if (r6 < 0) goto L3e
            java.util.ArrayList r7 = r9.W1
            int r8 = r7.size()
            if (r6 >= r8) goto L3e
            if (r2 != r11) goto L2b
            r2 = r5
        L2b:
            java.lang.Object r3 = r7.get(r6)
            kaa r3 = (kaa) r3
            cba r4 = (cba) r4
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
            laa r11 = r9.f2
            r11.m(r0, r2)
            laa r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ikc.b1(boolean, boolean):void");
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V2) {
            dismiss();
            return;
        }
        if (i == dv7.N) {
            bm.f3(new ckc(this, (byte) 0));
        } else if (i == dv7.U0) {
            bm.f3(new ckc(this, (byte) 7));
        } else if (i == dv7.G0) {
            bm.f3(new ckc(this, (byte) 9));
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        bm.w1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        hf9 hf9Var = this.j1;
        if (hf9Var != null) {
            for (int i = 0; i < hf9Var.getChildCount(); i++) {
                try {
                    hf9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.V2);
        dv7.f(this.a).b(this, dv7.G0);
        dv7.f(this.a).b(this, dv7.N);
        dv7.f(this.a).b(this, dv7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.V2);
        dv7.f(this.a).n(this, dv7.G0);
        dv7.f(this.a).n(this, dv7.N);
        dv7.f(this.a).n(this, dv7.U0);
    }
}
