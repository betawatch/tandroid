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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class amc extends wz0 implements ov7 {
    public final byte O1;
    public final zo7 P1;
    public final yo7 Q1;
    public final qz8 R1;
    public final xo7 S1;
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
    public mba f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ej2 k2;
    public final bua l2;
    public int m2;
    public lc5 n2;
    public final HashSet o2;
    public smc p2;

    public amc(Activity activity, int i, r83 r83Var) {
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
        this.l2 = new bua(this, (byte) 11);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = eyb.b5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        mba mbaVar = this.f2;
        byte b2 = 1;
        if (mbaVar != null) {
            mbaVar.y = true;
        }
        xo7 xo7Var = new xo7(getContext(), r83Var, b2);
        this.S1 = xo7Var;
        xo7Var.setOnCloseClickListener(new ulc(this, (byte) 10));
        xo7Var.setText(E0());
        xo7Var.setCloseImageVisible(false);
        xo7Var.f.c(false, 0.0f);
        this.k2 = new ej2(this, (byte) 4);
        yo7 yo7Var = new yo7(this, getContext(), r83Var, (byte) 1);
        this.Q1 = yo7Var;
        gzb.h(i2, r83Var, yo7Var);
        yo7Var.setOnSearchTextChange(new vlc(this, b2));
        hashSet.isEmpty();
        yo7Var.b.s(ii6.M0(2131745476, null), false);
        qz8 qz8Var = new qz8((byte) 16, getContext(), this);
        this.R1 = qz8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(xo7Var, 0, j3f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(yo7Var, j3f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(qz8Var, j3f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), r83Var, (eg9) null);
        this.U1 = ms0Var;
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        gzb.h(i2, r83Var, ms0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = eyb.c6;
        xv9 V = eyb.V(eyb.u0(i6, this.H0), 6, 6);
        czb M = gzb.M(i6);
        linearLayout.setBackground(V);
        gzb.j(linearLayout, V, null, M, r83Var);
        yi2 yi2Var = new yi2(24, r83Var, activity);
        this.T1 = yi2Var;
        yi2Var.b(eyb.xi, eyb.d7, eyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, j3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        gzb.X(textView, eyb.d5, r83Var);
        zu2.p(14.0f, 1, 2131751784, textView, null);
        linearLayout.addView(textView, j3f.t(-2, -2, 16, 9, 0, 0, 0));
        t9f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ylc
            public final /* synthetic */ amc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                amc amcVar = this.b;
                switch (b3) {
                    case 0:
                        amcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = amcVar.O1;
                        ArrayList arrayList3 = amcVar.h2;
                        HashSet hashSet2 = amcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : amcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(amcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        smc smcVar = amcVar.p2;
                                        if (smcVar != null) {
                                            yi2 yi2Var2 = amcVar.T1;
                                            smcVar.a(Boolean.valueOf(yi2Var2 != null && yi2Var2.a.q), hashSet2);
                                            amcVar.p2 = null;
                                        }
                                        amcVar.dismiss();
                                        break;
                                    } else {
                                        List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (tlc.b(j)) {
                                                o40.w(ii6.a0(null, null, 2131743300, si3.s(j)), new m41(amcVar.c, amcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                q35 q35Var = new q35(amcVar.getContext(), amcVar.a, j, d, new vlc(amcVar, b5));
                                                q35Var.V0(false);
                                                q35Var.show();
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
        ms0Var.addView(linearLayout, j3f.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        zo7 zo7Var = new zo7(this, getContext(), r83Var, (byte) 1);
        this.P1 = zo7Var;
        ms0Var.setAlpha(0.0f);
        ms0Var.setVisibility(8);
        zo7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ylc
            public final /* synthetic */ amc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                amc amcVar = this.b;
                switch (b32) {
                    case 0:
                        amcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = amcVar.O1;
                        ArrayList arrayList3 = amcVar.h2;
                        HashSet hashSet2 = amcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : amcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(amcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        smc smcVar = amcVar.p2;
                                        if (smcVar != null) {
                                            yi2 yi2Var2 = amcVar.T1;
                                            smcVar.a(Boolean.valueOf(yi2Var2 != null && yi2Var2.a.q), hashSet2);
                                            amcVar.p2 = null;
                                        }
                                        amcVar.dismiss();
                                        break;
                                    } else {
                                        List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (tlc.b(j)) {
                                                o40.w(ii6.a0(null, null, 2131743300, si3.s(j)), new m41(amcVar.c, amcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                q35 q35Var = new q35(amcVar.getContext(), amcVar.a, j, d, new vlc(amcVar, b5));
                                                q35Var.V0(false);
                                                q35Var.show();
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
        ms0Var.addView(zo7Var, j3f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(ms0Var, j3f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, j3f.f(300.0f, -1, 87, i8, 0, i8, bm.M(68.0f)));
        mba mbaVar2 = this.f2;
        eg9 eg9Var = this.j1;
        mbaVar2.n = arrayList;
        mbaVar2.f = eg9Var;
        int i9 = this.s0;
        eg9Var.setPadding(i9, 0, i9, bm.M(60.0f));
        this.j1.k(new o8b(this, (byte) 9));
        this.j1.setOnItemClickListener(new zlc(this, r83Var, i));
        this.j1.setOnItemLongClickListener(new zlc(this));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        byte b4 = 11;
        this.j1.i(new ks(this, b4));
        yo7Var.setText("");
        yo7Var.d.b(false);
        yo7Var.b(false, hashSet, new ulc(this, b4), null);
        xo7Var.setText(E0());
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(qy6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        mba mbaVar = new mba(this.H0, getContext(), false);
        this.f2 = mbaVar;
        mbaVar.s = true;
        return mbaVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return ii6.M0(2131749345, null);
            }
            if (b != 2) {
                return b != 4 ? ii6.M0(2131749338, null) : ii6.M0(2131742979, null);
            }
        }
        return ii6.M0(2131749339, null);
    }

    @Override // vy0
    public final void F() {
        super.F();
        bm.r(this.l2);
    }

    @Override // wz0
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, bm.m - bm.M(8.0f)) + bm.M(8.0f);
        xo7 xo7Var = this.S1;
        xo7Var.setTranslationY(max);
        float translationY = xo7Var.getTranslationY() + xo7Var.getMeasuredHeight();
        yo7 yo7Var = this.Q1;
        yo7Var.setTranslationY(translationY);
        float translationY2 = yo7Var.getTranslationY() + yo7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (yo7Var.getMeasuredHeight() + xo7Var.getMeasuredHeight())) - bm.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            bm.g3(new ulc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            bm.g3(new ulc(this, (byte) 4), 10L);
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

    /* JADX WARN: Type inference failed for: r2v2, types: [wlc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [wlc] */
    public final lba V0(lba lbaVar) {
        TLRPC.User user = lbaVar.c;
        if (this.O1 != 4) {
            lbaVar.m = new jsb(this, user, (byte) 13);
            return lbaVar;
        }
        if (user == null) {
            return lbaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: wlc
            public final /* synthetic */ amc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                amc amcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = amcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        smc smcVar = amcVar.p2;
                        if (smcVar != null) {
                            smcVar.a(Boolean.FALSE, hashSet);
                            amcVar.p2 = null;
                        }
                        amcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = amcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        smc smcVar2 = amcVar.p2;
                        if (smcVar2 != null) {
                            smcVar2.a(Boolean.TRUE, hashSet2);
                            amcVar.p2 = null;
                        }
                        amcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: wlc
            public final /* synthetic */ amc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                amc amcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = amcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        smc smcVar = amcVar.p2;
                        if (smcVar != null) {
                            smcVar.a(Boolean.FALSE, hashSet);
                            amcVar.p2 = null;
                        }
                        amcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = amcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        smc smcVar2 = amcVar.p2;
                        if (smcVar2 != null) {
                            smcVar2.a(Boolean.TRUE, hashSet2);
                            amcVar.p2 = null;
                        }
                        amcVar.dismiss();
                        break;
                }
            }
        };
        lbaVar.n = r2;
        lbaVar.o = r3;
        return lbaVar;
    }

    @Override // vy0
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (mj7.s1(this.a).n4.F3.f() - this.o2.size()) - 1);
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
        String H = this.O1 == 4 ? ii6.H(',', "UserSelectorLimit", W0()) : ii6.M0(2131753259, null);
        ayb aybVar = this.H0;
        my0 my0Var = this.c;
        new m41(my0Var, aybVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            my0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        zo7 zo7Var = this.P1;
        zo7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ii6.M0(2131752598, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) ii6.M0(2131749417, "GiftPremiumProceedBtn"));
        } else if (ii6.a0) {
            spannableStringBuilder.append((CharSequence) ii6.M0(2131749430, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ii6.M0(2131749430, "GiftPremiumChooseRecipientsBtn"));
        }
        zo7Var.c(hashSet.size(), true);
        zo7Var.i(spannableStringBuilder, z, false);
        zo7Var.setEnabled(hashSet.size() > 0);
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
        lba lbaVar;
        int size;
        int i;
        int i2;
        int i3;
        mba mbaVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull Y1 = mj7.s1(this.a).Y1(glc.h(this.a).e());
            if (Y1 == null) {
                mj7.s1(this.a).f3(glc.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = bm.M(50.0f);
                String M0 = ii6.M0(2131749314, null);
                lba lbaVar2 = new lba(9, false);
                lbaVar2.h = (byte) 1;
                lbaVar2.i = R.drawable.menu_birthday;
                lbaVar2.f = M0;
                arrayList2.add(lbaVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = ii6.M0(2131742974, null);
                lba lbaVar3 = new lba(9, false);
                lbaVar3.h = (byte) 3;
                lbaVar3.i = R.drawable.msg2_link2;
                lbaVar3.f = M02;
                arrayList2.add(lbaVar3);
            }
            if ((b == 0 || b == 2) && (f = glc.h(this.a).f()) != null) {
                arrayList2.add(lba.b(ii6.M0(2131750048, null)));
                lba c = lba.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = ii6.M0(2131750049, null);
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
                    mj7 s1 = mj7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !tlc.C(j2) && !tlc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += bm.M(56.0f);
                            lba c2 = lba.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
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
                    lbaVar = lba.b(ii6.M0(2131749428, null));
                    arrayList2.add(lbaVar);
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
                            long e = glc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = mj7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!tlc.C(X12.id)) {
                                        int M2 = bm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        lba c3 = lba.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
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
                            lba lbaVar4 = new lba(7, false);
                            lbaVar4.f = upperCase;
                            arrayList2.add(lbaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (lbaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = ii6.M0(2131751416, null);
                        jsb jsbVar = new jsb(this, arrayList3, (byte) 12);
                        lbaVar.g = M03;
                        lbaVar.l = jsbVar;
                    }
                    i2 = M;
                }
            }
            lbaVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (lbaVar != null) {
                String M032 = ii6.M0(2131751416, null);
                jsb jsbVar2 = new jsb(this, arrayList3, (byte) 12);
                lbaVar.g = M032;
                lbaVar.l = jsbVar2;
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
                    if (!user.bot && !tlc.C(user.id)) {
                        long j4 = user.id;
                        i2 += bm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            lba c4 = lba.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new lba(5, false));
            i2 += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i2);
        lba lbaVar5 = new lba(-1, false);
        lbaVar5.k = max;
        arrayList2.add(lbaVar5);
        if (!z2 || (mbaVar = this.f2) == null) {
            return;
        }
        if (z) {
            mbaVar.E(arrayList, arrayList2);
        } else {
            mbaVar.f();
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
            eg9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof dca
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
            lba r3 = (lba) r3
            dca r4 = (dca) r4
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
            mba r11 = r9.f2
            r11.m(r0, r2)
            mba r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: amc.b1(boolean, boolean):void");
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.V2) {
            dismiss();
            return;
        }
        if (i == sv7.N) {
            bm.f3(new ulc(this, (byte) 0));
        } else if (i == sv7.U0) {
            bm.f3(new ulc(this, (byte) 7));
        } else if (i == sv7.G0) {
            bm.f3(new ulc(this, (byte) 9));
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
        eg9 eg9Var = this.j1;
        if (eg9Var != null) {
            for (int i = 0; i < eg9Var.getChildCount(); i++) {
                try {
                    eg9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.a).b(this, sv7.V2);
        sv7.f(this.a).b(this, sv7.G0);
        sv7.f(this.a).b(this, sv7.N);
        sv7.f(this.a).b(this, sv7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.a).n(this, sv7.V2);
        sv7.f(this.a).n(this, sv7.G0);
        sv7.f(this.a).n(this, sv7.N);
        sv7.f(this.a).n(this, sv7.U0);
    }
}
