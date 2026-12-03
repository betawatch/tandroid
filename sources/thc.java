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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class thc extends mz0 implements as7 {
    public final byte O1;
    public final pm7 P1;
    public final om7 Q1;
    public final yv8 R1;
    public final nm7 S1;
    public final ei2 T1;
    public final bs0 U1;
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
    public y7a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ki2 k2;
    public final ppa l2;
    public int m2;
    public s95 n2;
    public final HashSet o2;
    public jic p2;

    public thc(Activity activity, int i, w73 w73Var) {
        super(activity, null, true, false, w73Var);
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
        this.g2 = pl.M(120.0f);
        this.h2 = new ArrayList();
        final byte b = 0;
        this.i2 = false;
        this.l2 = new ppa(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = wtb.h5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        y7a y7aVar = this.f2;
        byte b2 = 1;
        if (y7aVar != null) {
            y7aVar.y = true;
        }
        nm7 nm7Var = new nm7(getContext(), w73Var, b2);
        this.S1 = nm7Var;
        nm7Var.setOnCloseClickListener(new nhc(this, (byte) 10));
        nm7Var.setText(E0());
        nm7Var.setCloseImageVisible(false);
        nm7Var.f.c(false, 0.0f);
        this.k2 = new ki2(this, (byte) 4);
        om7 om7Var = new om7(this, getContext(), w73Var, (byte) 1);
        this.Q1 = om7Var;
        uub.h(i2, w73Var, om7Var);
        om7Var.setOnSearchTextChange(new ohc(this, b2));
        hashSet.isEmpty();
        om7Var.b.s(qf6.M0(2131745549, null), false);
        yv8 yv8Var = new yv8((byte) 15, getContext(), this);
        this.R1 = yv8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(nm7Var, 0, sye.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(om7Var, sye.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(yv8Var, sye.f(1.0f, -1, 55, i5, 0, i5, 0));
        bs0 bs0Var = new bs0(getContext(), w73Var, (mc9) null);
        this.U1 = bs0Var;
        bs0Var.setClickable(true);
        bs0Var.setOrientation(1);
        bs0Var.setPadding(pl.M(10.0f), pl.M(10.0f), pl.M(10.0f), pl.M(10.0f));
        uub.h(i2, w73Var, bs0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), pl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = wtb.i6;
        fg0 Y = wtb.Y(wtb.v0(i6, this.H0), 6, 6);
        qub M = uub.M(i6);
        linearLayout.setBackground(Y);
        uub.j(linearLayout, Y, null, M, w73Var);
        ei2 ei2Var = new ei2(24, w73Var, activity);
        this.T1 = ei2Var;
        ei2Var.b(wtb.Fi, wtb.j7, wtb.k7);
        ei2Var.setDrawUnchecked(true);
        ei2Var.a(false, false);
        ei2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ei2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        uub.X(textView, wtb.j5, w73Var);
        zt2.q(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, sye.t(-2, -2, 16, 9, 0, 0, 0));
        d5f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: rhc
            public final /* synthetic */ thc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                thc thcVar = this.b;
                switch (b3) {
                    case 0:
                        thcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = thcVar.O1;
                        ArrayList arrayList3 = thcVar.h2;
                        HashSet hashSet2 = thcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : thcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                pl.v1(thcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        jic jicVar = thcVar.p2;
                                        if (jicVar != null) {
                                            ei2 ei2Var2 = thcVar.T1;
                                            jicVar.a(Boolean.valueOf(ei2Var2 != null && ei2Var2.a.q), hashSet2);
                                            thcVar.p2 = null;
                                        }
                                        thcVar.dismiss();
                                        break;
                                    } else {
                                        List d = mo0.d(mo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (mhc.b(j)) {
                                                a10.v(qf6.a0(null, null, 2131743381, vh3.s(j)), new c41(thcVar.c, thcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                i15 i15Var = new i15(thcVar.getContext(), thcVar.a, j, d, new ohc(thcVar, b5));
                                                i15Var.V0(false);
                                                i15Var.show();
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
        bs0Var.addView(linearLayout, sye.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        pm7 pm7Var = new pm7(this, getContext(), w73Var, (byte) 1);
        this.P1 = pm7Var;
        bs0Var.setAlpha(0.0f);
        bs0Var.setVisibility(8);
        pm7Var.setOnClickListener(new View.OnClickListener(this) { // from class: rhc
            public final /* synthetic */ thc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                thc thcVar = this.b;
                switch (b32) {
                    case 0:
                        thcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = thcVar.O1;
                        ArrayList arrayList3 = thcVar.h2;
                        HashSet hashSet2 = thcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : thcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                pl.v1(thcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        jic jicVar = thcVar.p2;
                                        if (jicVar != null) {
                                            ei2 ei2Var2 = thcVar.T1;
                                            jicVar.a(Boolean.valueOf(ei2Var2 != null && ei2Var2.a.q), hashSet2);
                                            thcVar.p2 = null;
                                        }
                                        thcVar.dismiss();
                                        break;
                                    } else {
                                        List d = mo0.d(mo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (mhc.b(j)) {
                                                a10.v(qf6.a0(null, null, 2131743381, vh3.s(j)), new c41(thcVar.c, thcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                i15 i15Var = new i15(thcVar.getContext(), thcVar.a, j, d, new ohc(thcVar, b5));
                                                i15Var.V0(false);
                                                i15Var.show();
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
        bs0Var.addView(pm7Var, sye.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(bs0Var, sye.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, sye.f(300.0f, -1, 87, i8, 0, i8, pl.M(68.0f)));
        y7a y7aVar2 = this.f2;
        mc9 mc9Var = this.j1;
        y7aVar2.n = arrayList;
        y7aVar2.f = mc9Var;
        int i9 = this.s0;
        mc9Var.setPadding(i9, 0, i9, pl.M(60.0f));
        this.j1.j(new q6b(this, (byte) 7));
        this.j1.setOnItemClickListener(new shc(this, w73Var, i));
        this.j1.setOnItemLongClickListener(new shc(this));
        zd3 zd3Var = new zd3();
        zd3Var.n(350L);
        zd3Var.o(k63.h);
        zd3Var.C = false;
        zd3Var.m = false;
        this.j1.setItemAnimator(zd3Var);
        this.j1.i(new xr(this, (byte) 10));
        om7Var.setText("");
        om7Var.d.b(false);
        om7Var.b(false, hashSet, new nhc(this, (byte) 11), null);
        nm7Var.setText(E0());
        iz0 iz0Var = this.k1;
        if (iz0Var != null) {
            iz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(iw6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        y7a y7aVar = new y7a(this.H0, getContext(), false);
        this.f2 = y7aVar;
        y7aVar.s = true;
        return y7aVar;
    }

    @Override // ly0
    public final void E() {
        super.E();
        pl.r(this.l2);
    }

    @Override // mz0
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return qf6.M0(2131749370, null);
            }
            if (b != 2) {
                return b != 4 ? qf6.M0(2131749363, null) : qf6.M0(2131743061, null);
            }
        }
        return qf6.M0(2131749364, null);
    }

    @Override // mz0
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, pl.m - pl.M(8.0f)) + pl.M(8.0f);
        nm7 nm7Var = this.S1;
        nm7Var.setTranslationY(max);
        float translationY = nm7Var.getTranslationY() + nm7Var.getMeasuredHeight();
        om7 om7Var = this.Q1;
        om7Var.setTranslationY(translationY);
        float translationY2 = om7Var.getTranslationY() + om7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (om7Var.getMeasuredHeight() + nm7Var.getMeasuredHeight())) - pl.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            pl.f3(new nhc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            pl.f3(new nhc(this, (byte) 4), 10L);
        }
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.Q1.setText("");
        pl.r(this.l2);
        a1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [phc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [phc] */
    public final x7a V0(x7a x7aVar) {
        TLRPC.User user = x7aVar.c;
        if (this.O1 != 4) {
            x7aVar.m = new aob(this, user, (byte) 12);
            return x7aVar;
        }
        if (user == null) {
            return x7aVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: phc
            public final /* synthetic */ thc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                thc thcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = thcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        jic jicVar = thcVar.p2;
                        if (jicVar != null) {
                            jicVar.a(Boolean.FALSE, hashSet);
                            thcVar.p2 = null;
                        }
                        thcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = thcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        jic jicVar2 = thcVar.p2;
                        if (jicVar2 != null) {
                            jicVar2.a(Boolean.TRUE, hashSet2);
                            thcVar.p2 = null;
                        }
                        thcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: phc
            public final /* synthetic */ thc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                thc thcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = thcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        jic jicVar = thcVar.p2;
                        if (jicVar != null) {
                            jicVar.a(Boolean.FALSE, hashSet);
                            thcVar.p2 = null;
                        }
                        thcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = thcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        jic jicVar2 = thcVar.p2;
                        if (jicVar2 != null) {
                            jicVar2.a(Boolean.TRUE, hashSet2);
                            thcVar.p2 = null;
                        }
                        thcVar.dismiss();
                        break;
                }
            }
        };
        x7aVar.n = r2;
        x7aVar.o = r3;
        return x7aVar;
    }

    @Override // ly0
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (ah7.s1(this.a).n4.G3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(jx2.r(this.a).f0);
            this.b2.putAll(jx2.r(this.a).h0);
            this.c2.addAll(jx2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String H = this.O1 == 4 ? qf6.H(',', "UserSelectorLimit", W0()) : qf6.M0(2131753257, null);
        stb stbVar = this.H0;
        cy0 cy0Var = this.c;
        new c41(cy0Var, stbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            cy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        pm7 pm7Var = this.P1;
        pm7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) qf6.M0(2131752596, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) qf6.M0(2131749442, "GiftPremiumProceedBtn"));
        } else if (qf6.a0) {
            spannableStringBuilder.append((CharSequence) qf6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) qf6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
        }
        pm7Var.c(hashSet.size(), true);
        pm7Var.i(spannableStringBuilder, z, false);
        pm7Var.setEnabled(hashSet.size() > 0);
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
        x7a x7aVar;
        int size;
        int i;
        int i2;
        int i3;
        y7a y7aVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull Y1 = ah7.s1(this.a).Y1(ygc.h(this.a).e());
            if (Y1 == null) {
                ah7.s1(this.a).f3(ygc.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = pl.M(50.0f);
                String M0 = qf6.M0(2131749339, null);
                x7a x7aVar2 = new x7a(9, false);
                x7aVar2.h = (byte) 1;
                x7aVar2.i = R.drawable.menu_birthday;
                x7aVar2.f = M0;
                arrayList2.add(x7aVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = qf6.M0(2131743056, null);
                x7a x7aVar3 = new x7a(9, false);
                x7aVar3.h = (byte) 3;
                x7aVar3.i = R.drawable.msg2_link2;
                x7aVar3.f = M02;
                arrayList2.add(x7aVar3);
            }
            if ((b == 0 || b == 2) && (f = ygc.h(this.a).f()) != null) {
                arrayList2.add(x7a.b(qf6.M0(2131750050, null)));
                x7a c = x7a.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = qf6.M0(2131750051, null);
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
                    ah7 s1 = ah7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !mhc.C(j2) && !mhc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += pl.M(56.0f);
                            x7a c2 = x7a.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            V0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += pl.M(32.0f);
                    x7aVar = x7a.b(qf6.M0(2131749453, null));
                    arrayList2.add(x7aVar);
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
                            long e = ygc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = ah7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!mhc.C(X12.id)) {
                                        int M2 = pl.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        x7a c3 = x7a.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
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
                            M = pl.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            x7a x7aVar4 = new x7a(7, false);
                            x7aVar4.f = upperCase;
                            arrayList2.add(x7aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (x7aVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = qf6.M0(2131751414, null);
                        aob aobVar = new aob(this, arrayList3, (byte) 11);
                        x7aVar.g = M03;
                        x7aVar.l = aobVar;
                    }
                    i2 = M;
                }
            }
            x7aVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (x7aVar != null) {
                String M032 = qf6.M0(2131751414, null);
                aob aobVar2 = new aob(this, arrayList3, (byte) 11);
                x7aVar.g = M032;
                x7aVar.l = aobVar2;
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
                    if (!user.bot && !mhc.C(user.id)) {
                        long j4 = user.id;
                        i2 += pl.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            x7a c4 = x7a.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new x7a(5, false));
            i2 += pl.M(150.0f);
        }
        int max = Math.max(0, ((int) (pl.q.y * 0.6f)) - i2);
        x7a x7aVar5 = new x7a(-1, false);
        x7aVar5.k = max;
        arrayList2.add(x7aVar5);
        if (!z2 || (y7aVar = this.f2) == null) {
            return;
        }
        if (z) {
            y7aVar.E(arrayList, arrayList2);
        } else {
            y7aVar.f();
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
            mc9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof p8a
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
            x7a r3 = (x7a) r3
            p8a r4 = (p8a) r4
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
            y7a r11 = r9.f2
            r11.m(r0, r2)
            y7a r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: thc.b1(boolean, boolean):void");
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.T2) {
            dismiss();
            return;
        }
        if (i == es7.N) {
            pl.e3(new nhc(this, (byte) 0));
        } else if (i == es7.S0) {
            pl.e3(new nhc(this, (byte) 7));
        } else if (i == es7.E0) {
            pl.e3(new nhc(this, (byte) 9));
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        pl.v1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        mc9 mc9Var = this.j1;
        if (mc9Var != null) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                try {
                    mc9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.T2);
        es7.f(this.a).b(this, es7.E0);
        es7.f(this.a).b(this, es7.N);
        es7.f(this.a).b(this, es7.S0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.T2);
        es7.f(this.a).n(this, es7.E0);
        es7.f(this.a).n(this, es7.N);
        es7.f(this.a).n(this, es7.S0);
    }
}
