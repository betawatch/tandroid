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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qfc extends oy0 implements hq7 {
    public final byte S1;
    public final zk7 T1;
    public final yk7 U1;
    public final eu8 V1;
    public final xk7 W1;
    public final yg2 X1;
    public final dr0 Y1;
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
    public f6a j2;
    public int k2;
    public final ArrayList l2;
    public boolean m2;
    public float n2;
    public dh2 o2;
    public final mqa p2;
    public int q2;
    public z75 r2;
    public final HashSet s2;
    public ggc t2;

    public qfc(Activity activity, int i, i63 i63Var) {
        super(activity, null, true, false, i63Var);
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
        this.k2 = hl.M(120.0f);
        this.l2 = new ArrayList();
        final byte b = 0;
        this.m2 = false;
        byte b2 = 10;
        this.p2 = new mqa(this, (byte) 10);
        this.q2 = -1;
        this.s2 = new HashSet();
        this.a = i;
        int i2 = xrb.h5;
        L(i2);
        this.s = false;
        this.S1 = (byte) 4;
        f6a f6aVar = this.j2;
        byte b3 = 1;
        if (f6aVar != null) {
            f6aVar.y = true;
        }
        xk7 xk7Var = new xk7(getContext(), i63Var, b3);
        this.W1 = xk7Var;
        xk7Var.setOnCloseClickListener(new kfc(this, b2));
        xk7Var.setText(K0());
        xk7Var.setCloseImageVisible(false);
        xk7Var.f.c(false, 0.0f);
        this.o2 = new dh2(this, (byte) 4);
        yk7 yk7Var = new yk7(this, getContext(), i63Var, (byte) 1);
        this.U1 = yk7Var;
        vsb.h(i2, i63Var, yk7Var);
        yk7Var.setOnSearchTextChange(new lfc(this, b3));
        hashSet.isEmpty();
        yk7Var.b.r(xd6.M0(2131745556, null), false);
        eu8 eu8Var = new eu8((byte) 16, getContext(), this);
        this.V1 = eu8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(xk7Var, 0, rwe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(yk7Var, rwe.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(eu8Var, rwe.f(1.0f, -1, 55, i5, 0, i5, 0));
        dr0 dr0Var = new dr0(getContext(), i63Var, (ra9) null);
        this.Y1 = dr0Var;
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(hl.M(10.0f), hl.M(10.0f), hl.M(10.0f), hl.M(10.0f));
        vsb.h(i2, i63Var, dr0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(hl.M(12.0f), hl.M(4.0f), hl.M(12.0f), hl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = xrb.i6;
        hf0 Y = xrb.Y(xrb.v0(i6, this.J0), 6, 6);
        rsb M = vsb.M(i6);
        linearLayout.setBackground(Y);
        vsb.j(linearLayout, Y, null, M, i63Var);
        yg2 yg2Var = new yg2(24, i63Var, activity);
        this.X1 = yg2Var;
        yg2Var.b(xrb.Fi, xrb.j7, xrb.k7);
        yg2Var.setDrawUnchecked(true);
        yg2Var.a(false, false);
        yg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yg2Var, rwe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        vsb.X(textView, xrb.j5, i63Var);
        ls2.q(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, rwe.t(-2, -2, 16, 9, 0, 0, 0));
        c3f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ofc
            public final /* synthetic */ qfc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                qfc qfcVar = this.b;
                switch (b4) {
                    case 0:
                        qfcVar.X1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b5 = qfcVar.S1;
                        ArrayList arrayList3 = qfcVar.l2;
                        HashSet hashSet2 = qfcVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b5 == 0 || b5 == 2 || b5 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : qfcVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                hl.u1(qfcVar.U1.getEditText());
                                if (b5 != 1) {
                                    byte b6 = 0;
                                    if (b5 == 4) {
                                        ggc ggcVar = qfcVar.t2;
                                        if (ggcVar != null) {
                                            yg2 yg2Var2 = qfcVar.X1;
                                            ggcVar.a(Boolean.valueOf(yg2Var2 != null && yg2Var2.a.q), hashSet2);
                                            qfcVar.t2 = null;
                                        }
                                        qfcVar.dismiss();
                                        break;
                                    } else {
                                        List d = on0.d(on0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (jfc.b(j)) {
                                                b00.v(xd6.a0(null, null, 2131743389, ig3.s(j)), new e31(qfcVar.c, qfcVar.J0), R.raw.error, 36);
                                                break;
                                            } else {
                                                qz4 qz4Var = new qz4(qfcVar.getContext(), qfcVar.a, j, d, new lfc(qfcVar, b6));
                                                qz4Var.b1(false);
                                                qz4Var.show();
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
        dr0Var.addView(linearLayout, rwe.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b4 = 1;
        zk7 zk7Var = new zk7(this, getContext(), i63Var, (byte) 1);
        this.T1 = zk7Var;
        dr0Var.setAlpha(0.0f);
        dr0Var.setVisibility(8);
        zk7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ofc
            public final /* synthetic */ qfc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                qfc qfcVar = this.b;
                switch (b42) {
                    case 0:
                        qfcVar.X1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b5 = qfcVar.S1;
                        ArrayList arrayList3 = qfcVar.l2;
                        HashSet hashSet2 = qfcVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b5 == 0 || b5 == 2 || b5 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : qfcVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                hl.u1(qfcVar.U1.getEditText());
                                if (b5 != 1) {
                                    byte b6 = 0;
                                    if (b5 == 4) {
                                        ggc ggcVar = qfcVar.t2;
                                        if (ggcVar != null) {
                                            yg2 yg2Var2 = qfcVar.X1;
                                            ggcVar.a(Boolean.valueOf(yg2Var2 != null && yg2Var2.a.q), hashSet2);
                                            qfcVar.t2 = null;
                                        }
                                        qfcVar.dismiss();
                                        break;
                                    } else {
                                        List d = on0.d(on0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (jfc.b(j)) {
                                                b00.v(xd6.a0(null, null, 2131743389, ig3.s(j)), new e31(qfcVar.c, qfcVar.J0), R.raw.error, 36);
                                                break;
                                            } else {
                                                qz4 qz4Var = new qz4(qfcVar.getContext(), qfcVar.a, j, d, new lfc(qfcVar, b6));
                                                qz4Var.b1(false);
                                                qz4Var.show();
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
        dr0Var.addView(zk7Var, rwe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.u0;
        viewGroup4.addView(dr0Var, rwe.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.u0;
        viewGroup5.addView(frameLayout, rwe.f(300.0f, -1, 87, i8, 0, i8, hl.M(68.0f)));
        f6a f6aVar2 = this.j2;
        ra9 ra9Var = this.n1;
        f6aVar2.n = arrayList;
        f6aVar2.f = ra9Var;
        int i9 = this.u0;
        ra9Var.setPadding(i9, 0, i9, hl.M(60.0f));
        this.n1.j(new c8b(this, (byte) 6));
        this.n1.setOnItemClickListener(new pfc(this, i63Var, i));
        this.n1.setOnItemLongClickListener(new pfc(this));
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        this.n1.setItemAnimator(lc3Var);
        this.n1.i(new kr(this, (byte) 10));
        yk7Var.setText("");
        yk7Var.d.b(false);
        yk7Var.b(false, hashSet, new kfc(this, (byte) 11), null);
        xk7Var.setText(K0());
        ky0 ky0Var = this.o1;
        if (ky0Var != null) {
            ky0Var.setTitle(K0());
        }
        f1(false);
        d1(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(qu6.d0(this.a).j1);
        }
        h1(false, true);
    }

    @Override // nx0
    public final void H() {
        super.H();
        hl.r(this.p2);
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        f6a f6aVar = new f6a(this.J0, getContext(), false);
        this.j2 = f6aVar;
        f6aVar.s = true;
        return f6aVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        byte b = this.S1;
        if (b != 0) {
            if (b == 1) {
                return xd6.M0(2131749370, null);
            }
            if (b != 2) {
                return b != 4 ? xd6.M0(2131749363, null) : xd6.M0(2131743069, null);
            }
        }
        return xd6.M0(2131749364, null);
    }

    @Override // oy0
    public final void N0(Canvas canvas, int i) {
        float max = Math.max(i, hl.m - hl.M(8.0f)) + hl.M(8.0f);
        xk7 xk7Var = this.W1;
        xk7Var.setTranslationY(max);
        float translationY = xk7Var.getTranslationY() + xk7Var.getMeasuredHeight();
        yk7 yk7Var = this.U1;
        yk7Var.setTranslationY(translationY);
        float translationY2 = yk7Var.getTranslationY() + yk7Var.getMeasuredHeight();
        this.V1.setTranslationY(translationY2);
        this.n1.setTranslationY((r2.getMeasuredHeight() + (yk7Var.getMeasuredHeight() + xk7Var.getMeasuredHeight())) - hl.M(8.0f));
    }

    public final void Z0() {
        byte b;
        if (!this.b2.isEmpty() || (b = this.S1) == 1 || b == 2 || b == 4) {
            if (this.m2) {
                return;
            }
            this.m2 = true;
            hl.e3(new kfc(this, (byte) 3), 10L);
            return;
        }
        if (this.m2) {
            this.m2 = false;
            hl.e3(new kfc(this, (byte) 4), 10L);
        }
    }

    @Override // nx0
    public final void a0(Configuration configuration) {
        g1(false, true);
    }

    public final void a1() {
        if (TextUtils.isEmpty(this.i2)) {
            return;
        }
        this.i2 = null;
        this.U1.setText("");
        hl.r(this.p2);
        g1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [mfc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [mfc] */
    public final e6a b1(e6a e6aVar) {
        TLRPC.User user = e6aVar.c;
        if (this.S1 != 4) {
            e6aVar.m = new anb(this, user, (byte) 11);
            return e6aVar;
        }
        if (user == null) {
            return e6aVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: mfc
            public final /* synthetic */ qfc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                qfc qfcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = qfcVar.b2;
                        hashSet.add(Long.valueOf(j2));
                        ggc ggcVar = qfcVar.t2;
                        if (ggcVar != null) {
                            ggcVar.a(Boolean.FALSE, hashSet);
                            qfcVar.t2 = null;
                        }
                        qfcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = qfcVar.b2;
                        hashSet2.add(Long.valueOf(j2));
                        ggc ggcVar2 = qfcVar.t2;
                        if (ggcVar2 != null) {
                            ggcVar2.a(Boolean.TRUE, hashSet2);
                            qfcVar.t2 = null;
                        }
                        qfcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: mfc
            public final /* synthetic */ qfc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                qfc qfcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = qfcVar.b2;
                        hashSet.add(Long.valueOf(j2));
                        ggc ggcVar = qfcVar.t2;
                        if (ggcVar != null) {
                            ggcVar.a(Boolean.FALSE, hashSet);
                            qfcVar.t2 = null;
                        }
                        qfcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = qfcVar.b2;
                        hashSet2.add(Long.valueOf(j2));
                        ggc ggcVar2 = qfcVar.t2;
                        if (ggcVar2 != null) {
                            ggcVar2.a(Boolean.TRUE, hashSet2);
                            qfcVar.t2 = null;
                        }
                        qfcVar.dismiss();
                        break;
                }
            }
        };
        e6aVar.n = r2;
        e6aVar.o = r3;
        return e6aVar;
    }

    public final int c1() {
        if (this.S1 == 4) {
            return Math.max(0, (ef7.s1(this.a).l4.F3.f() - this.s2.size()) - 1);
        }
        return 10;
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.c2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(wv2.r(this.a).f0);
            this.f2.putAll(wv2.r(this.a).h0);
            this.g2.addAll(wv2.r(this.a).i0);
            if (z) {
                g1(true, true);
            }
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T2) {
            dismiss();
            return;
        }
        if (i == lq7.N) {
            hl.d3(new kfc(this, (byte) 0));
        } else if (i == lq7.S0) {
            hl.d3(new kfc(this, (byte) 7));
        } else if (i == lq7.E0) {
            hl.d3(new kfc(this, (byte) 9));
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        hl.u1(this.U1.getEditText());
        super.dismiss();
    }

    public final void e1() {
        String H = this.S1 == 4 ? xd6.H(',', "UserSelectorLimit", c1()) : xd6.M0(2131753257, null);
        trb trbVar = this.J0;
        ex0 ex0Var = this.c;
        new e31(ex0Var, trbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            ex0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void f1(boolean z) {
        zk7 zk7Var = this.T1;
        zk7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.S1;
        HashSet hashSet = this.b2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) xd6.M0(2131752596, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) xd6.M0(2131749442, "GiftPremiumProceedBtn"));
        } else if (xd6.a0) {
            spannableStringBuilder.append((CharSequence) xd6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
        }
        zk7Var.c(hashSet.size(), true);
        zk7Var.i(spannableStringBuilder, z, false);
        zk7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(boolean z, boolean z2) {
        int M;
        TLRPC.User f;
        float f2;
        float f3;
        long j;
        e6a e6aVar;
        int size;
        int i;
        int i2;
        int i3;
        f6a f6aVar;
        ArrayList arrayList = this.Z1;
        arrayList.clear();
        ArrayList arrayList2 = this.a2;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.i2);
        HashSet hashSet = this.s2;
        HashSet hashSet2 = this.b2;
        if (isEmpty) {
            TLRPC.UserFull Y1 = ef7.s1(this.a).Y1(wec.h(this.a).e());
            if (Y1 == null) {
                ef7.s1(this.a).f3(wec.h(this.a).f(), 0, true, null);
            }
            byte b = this.S1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = hl.M(50.0f);
                String M0 = xd6.M0(2131749339, null);
                e6a e6aVar2 = new e6a(9, false);
                e6aVar2.h = (byte) 1;
                e6aVar2.i = R.drawable.menu_birthday;
                e6aVar2.f = M0;
                arrayList2.add(e6aVar2);
            } else {
                M = 0;
            }
            if (this.r2 != null && b == 4) {
                String M02 = xd6.M0(2131743064, null);
                e6a e6aVar3 = new e6a(9, false);
                e6aVar3.h = (byte) 3;
                e6aVar3.i = R.drawable.msg2_link2;
                e6aVar3.f = M02;
                arrayList2.add(e6aVar3);
            }
            if ((b == 0 || b == 2) && (f = wec.h(this.a).f()) != null) {
                arrayList2.add(e6a.b(xd6.M0(2131750050, null)));
                e6a c = e6a.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = xd6.M0(2131750051, null);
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
                int size2 = arrayList4.size();
                f2 = 56.0f;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    ef7 s1 = ef7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !jfc.C(j2) && !jfc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += hl.M(56.0f);
                            e6a c2 = e6a.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            b1(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += hl.M(32.0f);
                    e6aVar = e6a.b(xd6.M0(2131749453, null));
                    arrayList2.add(e6aVar);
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
                            long e = wec.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = ef7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!jfc.C(X12.id)) {
                                        int M2 = hl.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        e6a c3 = e6a.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
                                        b1(c3);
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
                            M = hl.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            e6a e6aVar4 = new e6a(7, false);
                            e6aVar4.f = upperCase;
                            arrayList2.add(e6aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (e6aVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = xd6.M0(2131751414, null);
                        anb anbVar = new anb(this, arrayList3, (byte) 10);
                        e6aVar.g = M03;
                        e6aVar.l = anbVar;
                    }
                    i2 = M;
                }
            }
            e6aVar = null;
            ArrayList arrayList72 = this.g2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (e6aVar != null) {
                String M032 = xd6.M0(2131751414, null);
                anb anbVar2 = new anb(this, arrayList3, (byte) 10);
                e6aVar.g = M032;
                e6aVar.l = anbVar2;
            }
            i2 = M;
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
                    if (!user.bot && !jfc.C(user.id)) {
                        long j4 = user.id;
                        i2 += hl.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            e6a c4 = e6a.c(user, hashSet2.contains(Long.valueOf(j4)));
                            b1(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new e6a(5, false));
            i2 += hl.M(150.0f);
        }
        int max = Math.max(0, ((int) (hl.q.y * 0.6f)) - i2);
        e6a e6aVar5 = new e6a(-1, false);
        e6aVar5.k = max;
        arrayList2.add(e6aVar5);
        if (!z2 || (f6aVar = this.j2) == null) {
            return;
        }
        if (z) {
            f6aVar.E(arrayList, arrayList2);
        } else {
            f6aVar.f();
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
            ra9 r4 = r9.n1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof w6a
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
            e6a r3 = (e6a) r3
            w6a r4 = (w6a) r4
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
            f6a r11 = r9.j2
            r11.l(r0, r2)
            f6a r11 = r9.j2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.l(r3, r0)
        L52:
            r9.f1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qfc.h1(boolean, boolean):void");
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.T2);
        lq7.f(this.a).b(this, lq7.E0);
        lq7.f(this.a).b(this, lq7.N);
        lq7.f(this.a).b(this, lq7.S0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.T2);
        lq7.f(this.a).n(this, lq7.E0);
        lq7.f(this.a).n(this, lq7.N);
        lq7.f(this.a).n(this, lq7.S0);
    }

    @Override // nx0
    public final void q0() {
        super.q0();
        ra9 ra9Var = this.n1;
        if (ra9Var != null) {
            for (int i = 0; i < ra9Var.getChildCount(); i++) {
                try {
                    ra9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
        }
    }
}
