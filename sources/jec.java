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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jec extends oy0 implements ap7 {
    public final byte S1;
    public final xj7 T1;
    public final wj7 U1;
    public final vs8 V1;
    public final vj7 W1;
    public final xg2 X1;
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
    public y4a j2;
    public int k2;
    public final ArrayList l2;
    public boolean m2;
    public float n2;
    public ch2 o2;
    public final pxa p2;
    public int q2;
    public w65 r2;
    public final HashSet s2;
    public zec t2;

    public jec(Activity activity, int i, f63 f63Var) {
        super(activity, null, true, false, f63Var);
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
        this.k2 = gl.M(120.0f);
        this.l2 = new ArrayList();
        final byte b = 0;
        this.m2 = false;
        this.p2 = new pxa(this, (byte) 9);
        this.q2 = -1;
        this.s2 = new HashSet();
        this.a = i;
        int i2 = pqb.h5;
        L(i2);
        this.s = false;
        this.S1 = (byte) 4;
        y4a y4aVar = this.j2;
        byte b2 = 1;
        if (y4aVar != null) {
            y4aVar.y = true;
        }
        vj7 vj7Var = new vj7(getContext(), f63Var, b2);
        this.W1 = vj7Var;
        vj7Var.setOnCloseClickListener(new dec(this, (byte) 10));
        vj7Var.setText(K0());
        vj7Var.setCloseImageVisible(false);
        vj7Var.f.c(false, 0.0f);
        this.o2 = new ch2(this, (byte) 4);
        wj7 wj7Var = new wj7(this, getContext(), f63Var, (byte) 1);
        this.U1 = wj7Var;
        nrb.h(i2, f63Var, wj7Var);
        wj7Var.setOnSearchTextChange(new eec(this, b2));
        hashSet.isEmpty();
        wj7Var.b.r(sc6.M0(2131745556, null), false);
        vs8 vs8Var = new vs8((byte) 16, getContext(), this);
        this.V1 = vs8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(vj7Var, 0, que.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(wj7Var, que.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(vs8Var, que.f(1.0f, -1, 55, i5, 0, i5, 0));
        dr0 dr0Var = new dr0(getContext(), f63Var, (l99) null);
        this.Y1 = dr0Var;
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(10.0f));
        nrb.h(i2, f63Var, dr0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = pqb.i6;
        hf0 Y = pqb.Y(pqb.v0(i6, this.J0), 6, 6);
        jrb M = nrb.M(i6);
        linearLayout.setBackground(Y);
        nrb.j(linearLayout, Y, null, M, f63Var);
        xg2 xg2Var = new xg2(24, f63Var, activity);
        this.X1 = xg2Var;
        xg2Var.b(pqb.Fi, pqb.j7, pqb.k7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, que.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        nrb.X(textView, pqb.j5, f63Var);
        ks2.r(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, que.t(-2, -2, 16, 9, 0, 0, 0));
        g1f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: hec
            public final /* synthetic */ jec b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                jec jecVar = this.b;
                switch (b3) {
                    case 0:
                        jecVar.X1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = jecVar.S1;
                        ArrayList arrayList3 = jecVar.l2;
                        HashSet hashSet2 = jecVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : jecVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(jecVar.U1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        zec zecVar = jecVar.t2;
                                        if (zecVar != null) {
                                            xg2 xg2Var2 = jecVar.X1;
                                            zecVar.a(Boolean.valueOf(xg2Var2 != null && xg2Var2.a.q), hashSet2);
                                            jecVar.t2 = null;
                                        }
                                        jecVar.dismiss();
                                        break;
                                    } else {
                                        List d = on0.d(on0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (cec.b(j)) {
                                                b00.v(sc6.a0(null, null, 2131743389, fg3.s(j)), new e31(jecVar.c, jecVar.J0), R.raw.error, 36);
                                                break;
                                            } else {
                                                vy4 vy4Var = new vy4(jecVar.getContext(), jecVar.a, j, d, new eec(jecVar, b5));
                                                vy4Var.b1(false);
                                                vy4Var.show();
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
        dr0Var.addView(linearLayout, que.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        xj7 xj7Var = new xj7(this, getContext(), f63Var, (byte) 1);
        this.T1 = xj7Var;
        dr0Var.setAlpha(0.0f);
        dr0Var.setVisibility(8);
        xj7Var.setOnClickListener(new View.OnClickListener(this) { // from class: hec
            public final /* synthetic */ jec b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                jec jecVar = this.b;
                switch (b32) {
                    case 0:
                        jecVar.X1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = jecVar.S1;
                        ArrayList arrayList3 = jecVar.l2;
                        HashSet hashSet2 = jecVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : jecVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(jecVar.U1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        zec zecVar = jecVar.t2;
                                        if (zecVar != null) {
                                            xg2 xg2Var2 = jecVar.X1;
                                            zecVar.a(Boolean.valueOf(xg2Var2 != null && xg2Var2.a.q), hashSet2);
                                            jecVar.t2 = null;
                                        }
                                        jecVar.dismiss();
                                        break;
                                    } else {
                                        List d = on0.d(on0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (cec.b(j)) {
                                                b00.v(sc6.a0(null, null, 2131743389, fg3.s(j)), new e31(jecVar.c, jecVar.J0), R.raw.error, 36);
                                                break;
                                            } else {
                                                vy4 vy4Var = new vy4(jecVar.getContext(), jecVar.a, j, d, new eec(jecVar, b5));
                                                vy4Var.b1(false);
                                                vy4Var.show();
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
        dr0Var.addView(xj7Var, que.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.u0;
        viewGroup4.addView(dr0Var, que.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.u0;
        viewGroup5.addView(frameLayout, que.f(300.0f, -1, 87, i8, 0, i8, gl.M(68.0f)));
        y4a y4aVar2 = this.j2;
        l99 l99Var = this.n1;
        y4aVar2.n = arrayList;
        y4aVar2.f = l99Var;
        int i9 = this.u0;
        l99Var.setPadding(i9, 0, i9, gl.M(60.0f));
        this.n1.j(new v6b(this, (byte) 6));
        this.n1.setOnItemClickListener(new iec(this, f63Var, i));
        this.n1.setOnItemLongClickListener(new iec(this));
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        this.n1.setItemAnimator(ic3Var);
        this.n1.i(new kr(this, (byte) 10));
        wj7Var.setText("");
        wj7Var.d.b(false);
        wj7Var.b(false, hashSet, new dec(this, (byte) 11), null);
        vj7Var.setText(K0());
        ky0 ky0Var = this.o1;
        if (ky0Var != null) {
            ky0Var.setTitle(K0());
        }
        f1(false);
        d1(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(ot6.d0(this.a).j1);
        }
        h1(false, true);
    }

    @Override // nx0
    public final void H() {
        super.H();
        gl.r(this.p2);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        y4a y4aVar = new y4a(this.J0, getContext(), false);
        this.j2 = y4aVar;
        y4aVar.s = true;
        return y4aVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        byte b = this.S1;
        if (b != 0) {
            if (b == 1) {
                return sc6.M0(2131749370, null);
            }
            if (b != 2) {
                return b != 4 ? sc6.M0(2131749363, null) : sc6.M0(2131743069, null);
            }
        }
        return sc6.M0(2131749364, null);
    }

    @Override // oy0
    public final void N0(Canvas canvas, int i) {
        float max = Math.max(i, gl.m - gl.M(8.0f)) + gl.M(8.0f);
        vj7 vj7Var = this.W1;
        vj7Var.setTranslationY(max);
        float translationY = vj7Var.getTranslationY() + vj7Var.getMeasuredHeight();
        wj7 wj7Var = this.U1;
        wj7Var.setTranslationY(translationY);
        float translationY2 = wj7Var.getTranslationY() + wj7Var.getMeasuredHeight();
        this.V1.setTranslationY(translationY2);
        this.n1.setTranslationY((r2.getMeasuredHeight() + (wj7Var.getMeasuredHeight() + vj7Var.getMeasuredHeight())) - gl.M(8.0f));
    }

    @Override // nx0
    public final void Z(Configuration configuration) {
        g1(false, true);
    }

    public final void Z0() {
        byte b;
        if (!this.b2.isEmpty() || (b = this.S1) == 1 || b == 2 || b == 4) {
            if (this.m2) {
                return;
            }
            this.m2 = true;
            gl.e3(new dec(this, (byte) 3), 10L);
            return;
        }
        if (this.m2) {
            this.m2 = false;
            gl.e3(new dec(this, (byte) 4), 10L);
        }
    }

    public final void a1() {
        if (TextUtils.isEmpty(this.i2)) {
            return;
        }
        this.i2 = null;
        this.U1.setText("");
        gl.r(this.p2);
        g1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [fec] */
    /* JADX WARN: Type inference failed for: r3v1, types: [fec] */
    public final x4a b1(x4a x4aVar) {
        TLRPC.User user = x4aVar.c;
        if (this.S1 != 4) {
            x4aVar.m = new slb(this, user, (byte) 11);
            return x4aVar;
        }
        if (user == null) {
            return x4aVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: fec
            public final /* synthetic */ jec b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                jec jecVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = jecVar.b2;
                        hashSet.add(Long.valueOf(j2));
                        zec zecVar = jecVar.t2;
                        if (zecVar != null) {
                            zecVar.a(Boolean.FALSE, hashSet);
                            jecVar.t2 = null;
                        }
                        jecVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = jecVar.b2;
                        hashSet2.add(Long.valueOf(j2));
                        zec zecVar2 = jecVar.t2;
                        if (zecVar2 != null) {
                            zecVar2.a(Boolean.TRUE, hashSet2);
                            jecVar.t2 = null;
                        }
                        jecVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: fec
            public final /* synthetic */ jec b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                jec jecVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = jecVar.b2;
                        hashSet.add(Long.valueOf(j2));
                        zec zecVar = jecVar.t2;
                        if (zecVar != null) {
                            zecVar.a(Boolean.FALSE, hashSet);
                            jecVar.t2 = null;
                        }
                        jecVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = jecVar.b2;
                        hashSet2.add(Long.valueOf(j2));
                        zec zecVar2 = jecVar.t2;
                        if (zecVar2 != null) {
                            zecVar2.a(Boolean.TRUE, hashSet2);
                            jecVar.t2 = null;
                        }
                        jecVar.dismiss();
                        break;
                }
            }
        };
        x4aVar.n = r2;
        x4aVar.o = r3;
        return x4aVar;
    }

    public final int c1() {
        if (this.S1 == 4) {
            return Math.max(0, (ce7.s1(this.a).l4.E3.f() - this.s2.size()) - 1);
        }
        return 10;
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.c2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(uv2.r(this.a).f0);
            this.f2.putAll(uv2.r(this.a).h0);
            this.g2.addAll(uv2.r(this.a).i0);
            if (z) {
                g1(true, true);
            }
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.U2) {
            dismiss();
            return;
        }
        if (i == ep7.N) {
            gl.d3(new dec(this, (byte) 0));
        } else if (i == ep7.S0) {
            gl.d3(new dec(this, (byte) 7));
        } else if (i == ep7.E0) {
            gl.d3(new dec(this, (byte) 9));
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        gl.u1(this.U1.getEditText());
        super.dismiss();
    }

    public final void e1() {
        String H = this.S1 == 4 ? sc6.H(',', "UserSelectorLimit", c1()) : sc6.M0(2131753257, null);
        kqb kqbVar = this.J0;
        ex0 ex0Var = this.c;
        new e31(ex0Var, kqbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            ex0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void f1(boolean z) {
        xj7 xj7Var = this.T1;
        xj7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.S1;
        HashSet hashSet = this.b2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) sc6.M0(2131752596, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) sc6.M0(2131749442, "GiftPremiumProceedBtn"));
        } else if (sc6.a0) {
            spannableStringBuilder.append((CharSequence) sc6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) sc6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
        }
        xj7Var.c(hashSet.size(), true);
        xj7Var.i(spannableStringBuilder, z, false);
        xj7Var.setEnabled(hashSet.size() > 0);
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
        x4a x4aVar;
        int size;
        int i;
        int i2;
        int i3;
        y4a y4aVar;
        ArrayList arrayList = this.Z1;
        arrayList.clear();
        ArrayList arrayList2 = this.a2;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.i2);
        HashSet hashSet = this.s2;
        HashSet hashSet2 = this.b2;
        if (isEmpty) {
            TLRPC.UserFull Y1 = ce7.s1(this.a).Y1(pdc.h(this.a).e());
            if (Y1 == null) {
                ce7.s1(this.a).f3(pdc.h(this.a).f(), 0, true, null);
            }
            byte b = this.S1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = gl.M(50.0f);
                String M0 = sc6.M0(2131749339, null);
                x4a x4aVar2 = new x4a(9, false);
                x4aVar2.h = (byte) 1;
                x4aVar2.i = R.drawable.menu_birthday;
                x4aVar2.f = M0;
                arrayList2.add(x4aVar2);
            } else {
                M = 0;
            }
            if (this.r2 != null && b == 4) {
                String M02 = sc6.M0(2131743064, null);
                x4a x4aVar3 = new x4a(9, false);
                x4aVar3.h = (byte) 3;
                x4aVar3.i = R.drawable.msg2_link2;
                x4aVar3.f = M02;
                arrayList2.add(x4aVar3);
            }
            if ((b == 0 || b == 2) && (f = pdc.h(this.a).f()) != null) {
                arrayList2.add(x4a.b(sc6.M0(2131750050, null)));
                x4a c = x4a.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = sc6.M0(2131750051, null);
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
                    ce7 s1 = ce7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !cec.C(j2) && !cec.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += gl.M(56.0f);
                            x4a c2 = x4a.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            b1(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += gl.M(32.0f);
                    x4aVar = x4a.b(sc6.M0(2131749453, null));
                    arrayList2.add(x4aVar);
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
                            long e = pdc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = ce7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!cec.C(X12.id)) {
                                        int M2 = gl.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        x4a c3 = x4a.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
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
                            M = gl.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            x4a x4aVar4 = new x4a(7, false);
                            x4aVar4.f = upperCase;
                            arrayList2.add(x4aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (x4aVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = sc6.M0(2131751414, null);
                        slb slbVar = new slb(this, arrayList3, (byte) 10);
                        x4aVar.g = M03;
                        x4aVar.l = slbVar;
                    }
                    i2 = M;
                }
            }
            x4aVar = null;
            ArrayList arrayList72 = this.g2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (x4aVar != null) {
                String M032 = sc6.M0(2131751414, null);
                slb slbVar2 = new slb(this, arrayList3, (byte) 10);
                x4aVar.g = M032;
                x4aVar.l = slbVar2;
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
                    if (!user.bot && !cec.C(user.id)) {
                        long j4 = user.id;
                        i2 += gl.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            x4a c4 = x4a.c(user, hashSet2.contains(Long.valueOf(j4)));
                            b1(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new x4a(5, false));
            i2 += gl.M(150.0f);
        }
        int max = Math.max(0, ((int) (gl.q.y * 0.6f)) - i2);
        x4a x4aVar5 = new x4a(-1, false);
        x4aVar5.k = max;
        arrayList2.add(x4aVar5);
        if (!z2 || (y4aVar = this.j2) == null) {
            return;
        }
        if (z) {
            y4aVar.E(arrayList, arrayList2);
        } else {
            y4aVar.f();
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
            l99 r4 = r9.n1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof p5a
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
            x4a r3 = (x4a) r3
            p5a r4 = (p5a) r4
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
            y4a r11 = r9.j2
            r11.l(r0, r2)
            y4a r11 = r9.j2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.l(r3, r0)
        L52:
            r9.f1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jec.h1(boolean, boolean):void");
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.a).b(this, ep7.U2);
        ep7.f(this.a).b(this, ep7.E0);
        ep7.f(this.a).b(this, ep7.N);
        ep7.f(this.a).b(this, ep7.S0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.a).n(this, ep7.U2);
        ep7.f(this.a).n(this, ep7.E0);
        ep7.f(this.a).n(this, ep7.N);
        ep7.f(this.a).n(this, ep7.S0);
    }

    @Override // nx0
    public final void p0() {
        super.p0();
        l99 l99Var = this.n1;
        if (l99Var != null) {
            for (int i = 0; i < l99Var.getChildCount(); i++) {
                try {
                    l99Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            }
        }
    }
}
