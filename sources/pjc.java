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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pjc extends rz0 implements ut7 {
    public final byte O1;
    public final gn7 P1;
    public final fn7 Q1;
    public final ox8 R1;
    public final en7 S1;
    public final ii2 T1;
    public final gs0 U1;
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
    public q9a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public oi2 k2;
    public final jra l2;
    public int m2;
    public ga5 n2;
    public final HashSet o2;
    public fkc p2;

    public pjc(Activity activity, int i, a83 a83Var) {
        super(activity, null, true, false, a83Var);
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
        this.g2 = ul.M(120.0f);
        this.h2 = new ArrayList();
        final byte b = 0;
        this.i2 = false;
        this.l2 = new jra(this, (byte) 11);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = svb.h5;
        H(i2);
        this.r = false;
        this.O1 = (byte) 4;
        q9a q9aVar = this.f2;
        byte b2 = 1;
        if (q9aVar != null) {
            q9aVar.y = true;
        }
        en7 en7Var = new en7(getContext(), a83Var, b2);
        this.S1 = en7Var;
        en7Var.setOnCloseClickListener(new jjc(this, (byte) 10));
        en7Var.setText(E0());
        en7Var.setCloseImageVisible(false);
        en7Var.f.c(false, 0.0f);
        this.k2 = new oi2(this, (byte) 4);
        fn7 fn7Var = new fn7(this, getContext(), a83Var, (byte) 1);
        this.Q1 = fn7Var;
        qwb.h(i2, a83Var, fn7Var);
        fn7Var.setOnSearchTextChange(new kjc(this, b2));
        hashSet.isEmpty();
        fn7Var.b.s(fg6.M0(2131745509, null), false);
        ox8 ox8Var = new ox8((byte) 16, getContext(), this);
        this.R1 = ox8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(en7Var, 0, n0f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(fn7Var, n0f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(ox8Var, n0f.f(1.0f, -1, 55, i5, 0, i5, 0));
        gs0 gs0Var = new gs0(getContext(), a83Var, (ce9) null);
        this.U1 = gs0Var;
        gs0Var.setClickable(true);
        gs0Var.setOrientation(1);
        gs0Var.setPadding(ul.M(10.0f), ul.M(10.0f), ul.M(10.0f), ul.M(10.0f));
        qwb.h(i2, a83Var, gs0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(ul.M(12.0f), ul.M(4.0f), ul.M(12.0f), ul.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = svb.i6;
        kg0 Y = svb.Y(svb.w0(i6, this.H0), 6, 6);
        mwb M = qwb.M(i6);
        linearLayout.setBackground(Y);
        qwb.j(linearLayout, Y, null, M, a83Var);
        ii2 ii2Var = new ii2(24, a83Var, activity);
        this.T1 = ii2Var;
        ii2Var.b(svb.Di, svb.j7, svb.k7);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(false, false);
        ii2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ii2Var, n0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        qwb.X(textView, svb.j5, a83Var);
        gu2.q(14.0f, 1, 2131751783, textView, null);
        linearLayout.addView(textView, n0f.t(-2, -2, 16, 9, 0, 0, 0));
        b7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: njc
            public final /* synthetic */ pjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pjc pjcVar = this.b;
                switch (b3) {
                    case 0:
                        pjcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = pjcVar.O1;
                        ArrayList arrayList3 = pjcVar.h2;
                        HashSet hashSet2 = pjcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : pjcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                ul.v1(pjcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        fkc fkcVar = pjcVar.p2;
                                        if (fkcVar != null) {
                                            ii2 ii2Var2 = pjcVar.T1;
                                            fkcVar.a(Boolean.valueOf(ii2Var2 != null && ii2Var2.a.q), hashSet2);
                                            pjcVar.p2 = null;
                                        }
                                        pjcVar.dismiss();
                                        break;
                                    } else {
                                        List d = ro0.d(ro0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (ijc.b(j)) {
                                                f10.v(fg6.a0(null, null, 2131743339, ai3.s(j)), new h41(pjcVar.c, pjcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                w15 w15Var = new w15(pjcVar.getContext(), pjcVar.a, j, d, new kjc(pjcVar, b5));
                                                w15Var.V0(false);
                                                w15Var.show();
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
        gs0Var.addView(linearLayout, n0f.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        gn7 gn7Var = new gn7(this, getContext(), a83Var, (byte) 1);
        this.P1 = gn7Var;
        gs0Var.setAlpha(0.0f);
        gs0Var.setVisibility(8);
        gn7Var.setOnClickListener(new View.OnClickListener(this) { // from class: njc
            public final /* synthetic */ pjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                pjc pjcVar = this.b;
                switch (b32) {
                    case 0:
                        pjcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = pjcVar.O1;
                        ArrayList arrayList3 = pjcVar.h2;
                        HashSet hashSet2 = pjcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : pjcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                ul.v1(pjcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        fkc fkcVar = pjcVar.p2;
                                        if (fkcVar != null) {
                                            ii2 ii2Var2 = pjcVar.T1;
                                            fkcVar.a(Boolean.valueOf(ii2Var2 != null && ii2Var2.a.q), hashSet2);
                                            pjcVar.p2 = null;
                                        }
                                        pjcVar.dismiss();
                                        break;
                                    } else {
                                        List d = ro0.d(ro0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (ijc.b(j)) {
                                                f10.v(fg6.a0(null, null, 2131743339, ai3.s(j)), new h41(pjcVar.c, pjcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                w15 w15Var = new w15(pjcVar.getContext(), pjcVar.a, j, d, new kjc(pjcVar, b5));
                                                w15Var.V0(false);
                                                w15Var.show();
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
        gs0Var.addView(gn7Var, n0f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(gs0Var, n0f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, n0f.f(300.0f, -1, 87, i8, 0, i8, ul.M(68.0f)));
        q9a q9aVar2 = this.f2;
        ce9 ce9Var = this.j1;
        q9aVar2.n = arrayList;
        q9aVar2.f = ce9Var;
        int i9 = this.s0;
        ce9Var.setPadding(i9, 0, i9, ul.M(60.0f));
        this.j1.j(new y6b(this, (byte) 8));
        this.j1.setOnItemClickListener(new ojc(this, a83Var, i));
        this.j1.setOnItemLongClickListener(new ojc(this));
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        this.j1.setItemAnimator(ee3Var);
        this.j1.i(new cs(this, (byte) 10));
        fn7Var.setText("");
        fn7Var.d.b(false);
        fn7Var.b(false, hashSet, new jjc(this, (byte) 11), null);
        en7Var.setText(E0());
        nz0 nz0Var = this.k1;
        if (nz0Var != null) {
            nz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(yw6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        q9a q9aVar = new q9a(this.H0, getContext(), false);
        this.f2 = q9aVar;
        q9aVar.s = true;
        return q9aVar;
    }

    @Override // qy0
    public final void E() {
        super.E();
        ul.r(this.l2);
    }

    @Override // rz0
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return fg6.M0(2131749371, null);
            }
            if (b != 2) {
                return b != 4 ? fg6.M0(2131749364, null) : fg6.M0(2131743019, null);
            }
        }
        return fg6.M0(2131749365, null);
    }

    @Override // rz0
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, ul.m - ul.M(8.0f)) + ul.M(8.0f);
        en7 en7Var = this.S1;
        en7Var.setTranslationY(max);
        float translationY = en7Var.getTranslationY() + en7Var.getMeasuredHeight();
        fn7 fn7Var = this.Q1;
        fn7Var.setTranslationY(translationY);
        float translationY2 = fn7Var.getTranslationY() + fn7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (fn7Var.getMeasuredHeight() + en7Var.getMeasuredHeight())) - ul.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            ul.f3(new jjc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            ul.f3(new jjc(this, (byte) 4), 10L);
        }
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.Q1.setText("");
        ul.r(this.l2);
        a1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ljc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [ljc] */
    public final p9a V0(p9a p9aVar) {
        TLRPC.User user = p9aVar.c;
        if (this.O1 != 4) {
            p9aVar.m = new vpb(this, user, (byte) 13);
            return p9aVar;
        }
        if (user == null) {
            return p9aVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: ljc
            public final /* synthetic */ pjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                pjc pjcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = pjcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        fkc fkcVar = pjcVar.p2;
                        if (fkcVar != null) {
                            fkcVar.a(Boolean.FALSE, hashSet);
                            pjcVar.p2 = null;
                        }
                        pjcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = pjcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        fkc fkcVar2 = pjcVar.p2;
                        if (fkcVar2 != null) {
                            fkcVar2.a(Boolean.TRUE, hashSet2);
                            pjcVar.p2 = null;
                        }
                        pjcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: ljc
            public final /* synthetic */ pjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                pjc pjcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = pjcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        fkc fkcVar = pjcVar.p2;
                        if (fkcVar != null) {
                            fkcVar.a(Boolean.FALSE, hashSet);
                            pjcVar.p2 = null;
                        }
                        pjcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = pjcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        fkc fkcVar2 = pjcVar.p2;
                        if (fkcVar2 != null) {
                            fkcVar2.a(Boolean.TRUE, hashSet2);
                            pjcVar.p2 = null;
                        }
                        pjcVar.dismiss();
                        break;
                }
            }
        };
        p9aVar.n = r2;
        p9aVar.o = r3;
        return p9aVar;
    }

    @Override // qy0
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (qh7.s1(this.a).n4.H3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(nx2.r(this.a).f0);
            this.b2.putAll(nx2.r(this.a).h0);
            this.c2.addAll(nx2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String H = this.O1 == 4 ? fg6.H(',', "UserSelectorLimit", W0()) : fg6.M0(2131753258, null);
        nvb nvbVar = this.H0;
        hy0 hy0Var = this.c;
        new h41(hy0Var, nvbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            hy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        gn7 gn7Var = this.P1;
        gn7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) fg6.M0(2131752597, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) fg6.M0(2131749443, "GiftPremiumProceedBtn"));
        } else if (fg6.a0) {
            spannableStringBuilder.append((CharSequence) fg6.M0(2131749456, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fg6.M0(2131749456, "GiftPremiumChooseRecipientsBtn"));
        }
        gn7Var.c(hashSet.size(), true);
        gn7Var.i(spannableStringBuilder, z, false);
        gn7Var.setEnabled(hashSet.size() > 0);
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
        p9a p9aVar;
        int size;
        int i;
        int i2;
        int i3;
        q9a q9aVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull Y1 = qh7.s1(this.a).Y1(uic.h(this.a).e());
            if (Y1 == null) {
                qh7.s1(this.a).f3(uic.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = ul.M(50.0f);
                String M0 = fg6.M0(2131749340, null);
                p9a p9aVar2 = new p9a(9, false);
                p9aVar2.h = (byte) 1;
                p9aVar2.i = R.drawable.menu_birthday;
                p9aVar2.f = M0;
                arrayList2.add(p9aVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = fg6.M0(2131743014, null);
                p9a p9aVar3 = new p9a(9, false);
                p9aVar3.h = (byte) 3;
                p9aVar3.i = R.drawable.msg2_link2;
                p9aVar3.f = M02;
                arrayList2.add(p9aVar3);
            }
            if ((b == 0 || b == 2) && (f = uic.h(this.a).f()) != null) {
                arrayList2.add(p9a.b(fg6.M0(2131750051, null)));
                p9a c = p9a.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = fg6.M0(2131750052, null);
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
                    qh7 s1 = qh7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !ijc.C(j2) && !ijc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += ul.M(56.0f);
                            p9a c2 = p9a.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            V0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += ul.M(32.0f);
                    p9aVar = p9a.b(fg6.M0(2131749454, null));
                    arrayList2.add(p9aVar);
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
                            long e = uic.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = qh7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!ijc.C(X12.id)) {
                                        int M2 = ul.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        p9a c3 = p9a.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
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
                            M = ul.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            p9a p9aVar4 = new p9a(7, false);
                            p9aVar4.f = upperCase;
                            arrayList2.add(p9aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (p9aVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = fg6.M0(2131751415, null);
                        vpb vpbVar = new vpb(this, arrayList3, (byte) 12);
                        p9aVar.g = M03;
                        p9aVar.l = vpbVar;
                    }
                    i2 = M;
                }
            }
            p9aVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (p9aVar != null) {
                String M032 = fg6.M0(2131751415, null);
                vpb vpbVar2 = new vpb(this, arrayList3, (byte) 12);
                p9aVar.g = M032;
                p9aVar.l = vpbVar2;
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
                    if (!user.bot && !ijc.C(user.id)) {
                        long j4 = user.id;
                        i2 += ul.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            p9a c4 = p9a.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new p9a(5, false));
            i2 += ul.M(150.0f);
        }
        int max = Math.max(0, ((int) (ul.q.y * 0.6f)) - i2);
        p9a p9aVar5 = new p9a(-1, false);
        p9aVar5.k = max;
        arrayList2.add(p9aVar5);
        if (!z2 || (q9aVar = this.f2) == null) {
            return;
        }
        if (z) {
            q9aVar.E(arrayList, arrayList2);
        } else {
            q9aVar.f();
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
            ce9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof haa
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
            p9a r3 = (p9a) r3
            haa r4 = (haa) r4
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
            q9a r11 = r9.f2
            r11.m(r0, r2)
            q9a r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pjc.b1(boolean, boolean):void");
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V2) {
            dismiss();
            return;
        }
        if (i == yt7.N) {
            ul.e3(new jjc(this, (byte) 0));
        } else if (i == yt7.U0) {
            ul.e3(new jjc(this, (byte) 7));
        } else if (i == yt7.G0) {
            ul.e3(new jjc(this, (byte) 9));
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        ul.v1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override // qy0
    public final void l0() {
        super.l0();
        ce9 ce9Var = this.j1;
        if (ce9Var != null) {
            for (int i = 0; i < ce9Var.getChildCount(); i++) {
                try {
                    ce9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.V2);
        yt7.f(this.a).b(this, yt7.G0);
        yt7.f(this.a).b(this, yt7.N);
        yt7.f(this.a).b(this, yt7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.a).n(this, yt7.V2);
        yt7.f(this.a).n(this, yt7.G0);
        yt7.f(this.a).n(this, yt7.N);
        yt7.f(this.a).n(this, yt7.U0);
    }
}
