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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tuc extends k01 implements r18 {
    public final byte R1;
    public final wu7 S1;
    public final vu7 T1;
    public final l69 U1;
    public final uu7 V1;
    public final ck2 W1;
    public final at0 X1;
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
    public hja i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public hk2 n2;
    public final x1b o2;
    public int p2;
    public gh5 q2;
    public final HashSet r2;
    public rvc s2;

    public tuc(Activity activity, int i, x93 x93Var) {
        super(activity, null, true, false, x93Var);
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
        this.j2 = cm.M(120.0f);
        this.k2 = new ArrayList();
        final byte b = 0;
        this.l2 = false;
        this.o2 = new x1b(this, (byte) 11);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = j6c.b5;
        G(i2);
        this.r = false;
        this.R1 = (byte) 4;
        hja hjaVar = this.i2;
        byte b2 = 1;
        if (hjaVar != null) {
            hjaVar.y = true;
        }
        uu7 uu7Var = new uu7(getContext(), x93Var, b2);
        this.V1 = uu7Var;
        uu7Var.setOnCloseClickListener(new nuc(this, (byte) 10));
        uu7Var.setText(E0());
        uu7Var.setCloseImageVisible(false);
        uu7Var.f.c(false, 0.0f);
        this.n2 = new hk2(this, (byte) 4);
        vu7 vu7Var = new vu7(this, getContext(), x93Var, (byte) 1);
        this.T1 = vu7Var;
        m7c.h(i2, x93Var, vu7Var);
        vu7Var.setOnSearchTextChange(new ouc(this, b2));
        hashSet.isEmpty();
        vu7Var.b.s(on6.M0(2131745440, null), false);
        l69 l69Var = new l69((byte) 16, getContext(), this);
        this.U1 = l69Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(uu7Var, 0, zdf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(vu7Var, zdf.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(l69Var, zdf.f(1.0f, -1, 55, i5, 0, i5, 0));
        at0 at0Var = new at0(getContext(), x93Var, (bn9) null);
        this.X1 = at0Var;
        at0Var.setClickable(true);
        at0Var.setOrientation(1);
        at0Var.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(10.0f));
        m7c.h(i2, x93Var, at0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(cm.M(12.0f), cm.M(4.0f), cm.M(12.0f), cm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = j6c.c6;
        w2a V = j6c.V(j6c.u0(i6, this.K0), 6, 6);
        i7c M = m7c.M(i6);
        linearLayout.setBackground(V);
        m7c.j(linearLayout, V, null, M, x93Var);
        ck2 ck2Var = new ck2(24, x93Var, activity);
        this.W1 = ck2Var;
        ck2Var.b(j6c.xi, j6c.d7, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(false, false);
        ck2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ck2Var, zdf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        m7c.X(textView, j6c.d5, x93Var);
        xv2.q(14.0f, 1, 2131751784, textView, null);
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        nkf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ruc
            public final /* synthetic */ tuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                tuc tucVar = this.b;
                switch (b3) {
                    case 0:
                        tucVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = tucVar.R1;
                        ArrayList arrayList3 = tucVar.k2;
                        HashSet hashSet2 = tucVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : tucVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cm.w1(tucVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        rvc rvcVar = tucVar.s2;
                                        if (rvcVar != null) {
                                            ck2 ck2Var2 = tucVar.W1;
                                            rvcVar.a(Boolean.valueOf(ck2Var2 != null && ck2Var2.a.q), hashSet2);
                                            tucVar.s2 = null;
                                        }
                                        tucVar.dismiss();
                                        break;
                                    } else {
                                        List d = np0.d(np0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (muc.b(j)) {
                                                y40.w(on6.a0(null, null, 2131743264, gl3.s(j)), new d51(tucVar.c, tucVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                u75 u75Var = new u75(tucVar.getContext(), tucVar.a, j, d, new ouc(tucVar, b5));
                                                u75Var.V0(false);
                                                u75Var.show();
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
        at0Var.addView(linearLayout, zdf.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        wu7 wu7Var = new wu7(this, getContext(), x93Var, (byte) 1);
        this.S1 = wu7Var;
        at0Var.setAlpha(0.0f);
        at0Var.setVisibility(8);
        wu7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ruc
            public final /* synthetic */ tuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                tuc tucVar = this.b;
                switch (b32) {
                    case 0:
                        tucVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = tucVar.R1;
                        ArrayList arrayList3 = tucVar.k2;
                        HashSet hashSet2 = tucVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : tucVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cm.w1(tucVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        rvc rvcVar = tucVar.s2;
                                        if (rvcVar != null) {
                                            ck2 ck2Var2 = tucVar.W1;
                                            rvcVar.a(Boolean.valueOf(ck2Var2 != null && ck2Var2.a.q), hashSet2);
                                            tucVar.s2 = null;
                                        }
                                        tucVar.dismiss();
                                        break;
                                    } else {
                                        List d = np0.d(np0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (muc.b(j)) {
                                                y40.w(on6.a0(null, null, 2131743264, gl3.s(j)), new d51(tucVar.c, tucVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                u75 u75Var = new u75(tucVar.getContext(), tucVar.a, j, d, new ouc(tucVar, b5));
                                                u75Var.V0(false);
                                                u75Var.show();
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
        at0Var.addView(wu7Var, zdf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(at0Var, zdf.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, zdf.f(300.0f, -1, 87, i8, 0, i8, cm.M(68.0f)));
        hja hjaVar2 = this.i2;
        bn9 bn9Var = this.m1;
        hjaVar2.n = arrayList;
        hjaVar2.f = bn9Var;
        int i9 = this.v0;
        bn9Var.setPadding(i9, 0, i9, cm.M(60.0f));
        this.m1.l(new kgb(this, (byte) 10));
        this.m1.setOnItemClickListener(new suc(this, x93Var, i));
        this.m1.setOnItemLongClickListener(new suc(this));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.m1.setItemAnimator(pg3Var);
        this.m1.i(new ls(this, (byte) 12));
        vu7Var.setText("");
        vu7Var.d.b(false);
        vu7Var.b(false, hashSet, new nuc(this, (byte) 11), null);
        uu7Var.setText(E0());
        g01 g01Var = this.n1;
        if (g01Var != null) {
            g01Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(l47.d0(this.a).m1);
        }
        b1(false, true);
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        hja hjaVar = new hja(this.K0, getContext(), false);
        this.i2 = hjaVar;
        hjaVar.s = true;
        return hjaVar;
    }

    @Override // jz0
    public final void C() {
        super.C();
        cm.r(this.o2);
    }

    @Override // k01
    public final CharSequence E0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return on6.M0(2131749321, null);
            }
            if (b != 2) {
                return b != 4 ? on6.M0(2131749314, null) : on6.M0(2131742943, null);
            }
        }
        return on6.M0(2131749315, null);
    }

    @Override // k01
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, cm.m - cm.M(8.0f)) + cm.M(8.0f);
        uu7 uu7Var = this.V1;
        uu7Var.setTranslationY(max);
        float translationY = uu7Var.getTranslationY() + uu7Var.getMeasuredHeight();
        vu7 vu7Var = this.T1;
        vu7Var.setTranslationY(translationY);
        float translationY2 = vu7Var.getTranslationY() + vu7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (vu7Var.getMeasuredHeight() + uu7Var.getMeasuredHeight())) - cm.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            cm.g3(new nuc(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            cm.g3(new nuc(this, (byte) 4), 10L);
        }
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.T1.setText("");
        cm.r(this.o2);
        a1(true, true);
    }

    @Override // jz0
    public final void V(Configuration configuration) {
        a1(false, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [puc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [puc] */
    public final gja V0(gja gjaVar) {
        TLRPC.User user = gjaVar.c;
        if (this.R1 != 4) {
            gjaVar.m = new n0c(this, user, (byte) 13);
            return gjaVar;
        }
        if (user == null) {
            return gjaVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: puc
            public final /* synthetic */ tuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                tuc tucVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = tucVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        rvc rvcVar = tucVar.s2;
                        if (rvcVar != null) {
                            rvcVar.a(Boolean.FALSE, hashSet);
                            tucVar.s2 = null;
                        }
                        tucVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = tucVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        rvc rvcVar2 = tucVar.s2;
                        if (rvcVar2 != null) {
                            rvcVar2.a(Boolean.TRUE, hashSet2);
                            tucVar.s2 = null;
                        }
                        tucVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: puc
            public final /* synthetic */ tuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                tuc tucVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = tucVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        rvc rvcVar = tucVar.s2;
                        if (rvcVar != null) {
                            rvcVar.a(Boolean.FALSE, hashSet);
                            tucVar.s2 = null;
                        }
                        tucVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = tucVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        rvc rvcVar2 = tucVar.s2;
                        if (rvcVar2 != null) {
                            rvcVar2.a(Boolean.TRUE, hashSet2);
                            tucVar.s2 = null;
                        }
                        tucVar.dismiss();
                        break;
                }
            }
        };
        gjaVar.n = r2;
        gjaVar.o = r3;
        return gjaVar;
    }

    public final int W0() {
        if (this.R1 == 4) {
            return Math.max(0, (ep7.s1(this.a).q4.G3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(gz2.r(this.a).i0);
            this.e2.putAll(gz2.r(this.a).k0);
            this.f2.addAll(gz2.r(this.a).l0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String H = this.R1 == 4 ? on6.H(',', "UserSelectorLimit", W0()) : on6.M0(2131753259, null);
        f6c f6cVar = this.K0;
        az0 az0Var = this.c;
        new d51(az0Var, f6cVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            az0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        wu7 wu7Var = this.S1;
        wu7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131752598, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131749393, "GiftPremiumProceedBtn"));
        } else if (on6.a0) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131749406, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) on6.M0(2131749406, "GiftPremiumChooseRecipientsBtn"));
        }
        wu7Var.c(hashSet.size(), true);
        wu7Var.i(spannableStringBuilder, z, false);
        wu7Var.setEnabled(hashSet.size() > 0);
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
        gja gjaVar;
        int size;
        int i;
        int i2;
        int i3;
        hja hjaVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            TLRPC.UserFull Y1 = ep7.s1(this.a).Y1(ztc.h(this.a).e());
            if (Y1 == null) {
                ep7.s1(this.a).f3(ztc.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = cm.M(50.0f);
                String M0 = on6.M0(2131749278, null);
                gja gjaVar2 = new gja(9, false);
                gjaVar2.h = (byte) 1;
                gjaVar2.i = R.drawable.menu_birthday;
                gjaVar2.f = M0;
                arrayList2.add(gjaVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = on6.M0(2131742938, null);
                gja gjaVar3 = new gja(9, false);
                gjaVar3.h = (byte) 3;
                gjaVar3.i = R.drawable.msg2_link2;
                gjaVar3.f = M02;
                arrayList2.add(gjaVar3);
            }
            if ((b == 0 || b == 2) && (f = ztc.h(this.a).f()) != null) {
                arrayList2.add(gja.b(on6.M0(2131750024, null)));
                gja c = gja.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = on6.M0(2131750025, null);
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
                    ep7 s1 = ep7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !muc.C(j2) && !muc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += cm.M(56.0f);
                            gja c2 = gja.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            V0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += cm.M(32.0f);
                    gjaVar = gja.b(on6.M0(2131749404, null));
                    arrayList2.add(gjaVar);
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
                            long e = ztc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = ep7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!muc.C(X12.id)) {
                                        int M2 = cm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        gja c3 = gja.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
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
                            M = cm.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            gja gjaVar4 = new gja(7, false);
                            gjaVar4.f = upperCase;
                            arrayList2.add(gjaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (gjaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = on6.M0(2131751416, null);
                        n0c n0cVar = new n0c(this, arrayList3, (byte) 12);
                        gjaVar.g = M03;
                        gjaVar.l = n0cVar;
                    }
                    i2 = M;
                }
            }
            gjaVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (gjaVar != null) {
                String M032 = on6.M0(2131751416, null);
                n0c n0cVar2 = new n0c(this, arrayList3, (byte) 12);
                gjaVar.g = M032;
                gjaVar.l = n0cVar2;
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
                    if (!user.bot && !muc.C(user.id)) {
                        long j4 = user.id;
                        i2 += cm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            gja c4 = gja.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new gja(5, false));
            i2 += cm.M(150.0f);
        }
        int max = Math.max(0, ((int) (cm.q.y * 0.6f)) - i2);
        gja gjaVar5 = new gja(-1, false);
        gjaVar5.k = max;
        arrayList2.add(gjaVar5);
        if (!z2 || (hjaVar = this.i2) == null) {
            return;
        }
        if (z) {
            hjaVar.E(arrayList, arrayList2);
        } else {
            hjaVar.f();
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
            bn9 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof yja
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
            gja r3 = (gja) r3
            yja r4 = (yja) r4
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
            hja r11 = r9.i2
            r11.m(r0, r2)
            hja r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tuc.b1(boolean, boolean):void");
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V2) {
            dismiss();
            return;
        }
        if (i == v18.N) {
            cm.f3(new nuc(this, (byte) 0));
        } else if (i == v18.U0) {
            cm.f3(new nuc(this, (byte) 7));
        } else if (i == v18.G0) {
            cm.f3(new nuc(this, (byte) 9));
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        cm.w1(this.T1.getEditText());
        super.dismiss();
    }

    @Override // jz0
    public final void k0() {
        super.k0();
        bn9 bn9Var = this.m1;
        if (bn9Var != null) {
            for (int i = 0; i < bn9Var.getChildCount(); i++) {
                try {
                    bn9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.V2);
        v18.f(this.a).b(this, v18.G0);
        v18.f(this.a).b(this, v18.N);
        v18.f(this.a).b(this, v18.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.V2);
        v18.f(this.a).n(this, v18.G0);
        v18.f(this.a).n(this, v18.N);
        v18.f(this.a).n(this, v18.U0);
    }
}
