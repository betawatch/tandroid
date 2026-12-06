// default package

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class in7 extends rz0 {
    public static in7 l2;
    public final gn7 O1;
    public final fn7 P1;
    public final vb Q1;
    public final en7 R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final HashSet U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashMap X1;
    public final ArrayList Y1;
    public final LinkedHashMap Z1;
    public String a2;
    public q9a b2;
    public int c2;
    public int d2;
    public float e2;
    public oi2 f2;
    public final int g2;
    public final hn7 h2;
    public final Boolean i2;
    public final Boolean j2;
    public final q97 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in7(e eVar, int i, Boolean bool, Boolean bool2, hn7 hn7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        byte b = 0;
        this.S1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.T1 = arrayList;
        HashSet hashSet = new HashSet();
        this.U1 = hashSet;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.V1 = arrayList3;
        this.W1 = new ArrayList();
        HashMap hashMap = new HashMap();
        this.X1 = hashMap;
        ArrayList arrayList4 = new ArrayList();
        this.Y1 = arrayList4;
        this.Z1 = new LinkedHashMap();
        this.c2 = ul.M(120.0f);
        this.d2 = -1;
        this.k2 = new q97(this, (byte) 2);
        this.g2 = i;
        this.i2 = bool;
        this.j2 = bool2;
        this.h2 = hn7Var;
        this.k1.setTitle(E0());
        en7 en7Var = new en7(getContext(), this.H0, b);
        this.R1 = en7Var;
        en7Var.setOnCloseClickListener(new bn7(this, (byte) 0));
        en7Var.setText(E0());
        en7Var.setCloseImageVisible(false);
        en7Var.f.c(false, 0.0f);
        this.f2 = new oi2(this, (byte) 2);
        fn7 fn7Var = new fn7(this, getContext(), this.H0, b);
        this.P1 = fn7Var;
        int i2 = svb.h5;
        qwb.h(i2, this.H0, fn7Var);
        fn7Var.setOnSearchTextChange(new cn7(this, (byte) 0));
        fn7Var.b.s(fg6.M0(2131745509, null), false);
        vb vbVar = new vb((byte) 21, getContext(), this);
        this.Q1 = vbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(en7Var, 0, n0f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(fn7Var, n0f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(vbVar, n0f.f(1.0f, -1, 55, i5, 0, i5, 0));
        gs0 gs0Var = new gs0(getContext(), this.H0, (ce9) null);
        gs0Var.setClickable(true);
        gs0Var.setOrientation(1);
        gs0Var.setPadding(ul.M(10.0f), ul.M(10.0f), ul.M(10.0f), ul.M(10.0f));
        qwb.h(i2, this.H0, gs0Var);
        gn7 gn7Var = new gn7(this, getContext(), this.H0, (byte) 0);
        this.O1 = gn7Var;
        gn7Var.setOnClickListener(new dn7(this, (byte) 0));
        gs0Var.addView(gn7Var, n0f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.s0;
        viewGroup4.addView(gs0Var, n0f.f(-2.0f, -1, 87, i6, 0, i6, 0));
        q9a q9aVar = this.b2;
        ce9 ce9Var = this.j1;
        q9aVar.n = arrayList;
        q9aVar.f = ce9Var;
        int i7 = this.s0;
        ce9Var.setPadding(i7, 0, i7, ul.M(60.0f));
        this.j1.j(new lq2(this, (byte) 29));
        this.j1.setOnItemClickListener(new kh((Object) this, i, (byte) 15));
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        this.j1.setItemAnimator(ee3Var);
        this.j1.i(new cs(this, (byte) 7));
        fn7Var.setText("");
        fn7Var.d.b(false);
        fn7Var.b(false, hashSet, new bn7(this, (byte) 1), null);
        en7Var.setText(E0());
        U0(false);
        arrayList2.addAll(nx2.r(this.a).f0);
        hashMap.putAll(nx2.r(this.a).h0);
        arrayList4.addAll(nx2.r(this.a).i0);
        arrayList3.addAll(yw6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(yw6.d0(this.a).m1);
        }
        W0(false, true);
        F();
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        q9a q9aVar = new q9a(this.H0, getContext(), true);
        this.b2 = q9aVar;
        q9aVar.s = true;
        return q9aVar;
    }

    @Override // qy0
    public final void E() {
        super.E();
        l2 = null;
        ul.r(this.k2);
    }

    @Override // rz0
    public final CharSequence E0() {
        Boolean bool = this.i2;
        if (bool == null || !bool.booleanValue()) {
            return fg6.M0(2131752067, null);
        }
        return fg6.M0(this.g2 > 1 ? 2131752094 : 2131752095, null);
    }

    @Override // rz0
    public final void H0(Canvas canvas, int i) {
        float f = ul.m;
        en7 en7Var = this.R1;
        en7Var.setTranslationY(Math.max(i, (((en7Var.getMeasuredHeight() - ul.m) - ul.M(40.0f)) / 2.0f) + f) + ul.M(8.0f));
        float translationY = en7Var.getTranslationY() + en7Var.getMeasuredHeight();
        fn7 fn7Var = this.P1;
        fn7Var.setTranslationY(translationY);
        float translationY2 = fn7Var.getTranslationY() + fn7Var.getMeasuredHeight();
        this.Q1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (fn7Var.getMeasuredHeight() + en7Var.getMeasuredHeight())) - ul.M(8.0f));
    }

    public final boolean T0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.i2;
        if (bool != null && ijc.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.j2;
        return bool2 == null || user.premium == bool2.booleanValue();
    }

    public final void U0(boolean z) {
        gn7 gn7Var = this.O1;
        gn7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.U1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.f2, 0, 1, 33);
            Boolean bool = this.i2;
            if (bool == null || !bool.booleanValue()) {
                spannableStringBuilder.append((CharSequence) fg6.M0(2131752067, null));
            } else {
                spannableStringBuilder.append((CharSequence) fg6.M0(this.g2 > 1 ? 2131752094 : 2131752095, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) fg6.M0(2131749443, null));
        }
        gn7Var.c(hashSet.size(), true);
        gn7Var.i(spannableStringBuilder, z, false);
        gn7Var.setEnabled(true);
    }

    public final void V0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        q9a q9aVar;
        ArrayList arrayList = this.S1;
        arrayList.clear();
        ArrayList arrayList2 = this.T1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.a2);
        float f3 = 56.0f;
        HashSet hashSet = this.U1;
        if (isEmpty) {
            ArrayList arrayList3 = this.V1;
            if (arrayList3.isEmpty()) {
                f = 32.0f;
                i = 0;
            } else {
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                i = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList3.get(i3);
                    i3++;
                    int i4 = size;
                    TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (!X1.self && !X1.bot && !ijc.C(X1.id) && !ijc.z(X1) && T0(X1)) {
                        i += ul.M(56.0f);
                        arrayList4.add(p9a.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size = i4;
                }
                f = 32.0f;
                if (!arrayList4.isEmpty()) {
                    i += ul.M(32.0f);
                    arrayList2.add(p9a.b(fg6.M0(2131749454, null)));
                    arrayList2.addAll(arrayList4);
                }
            }
            long e = uic.h(this.a).e();
            Boolean bool = this.i2;
            if (bool == null || !bool.booleanValue()) {
                j = e;
            } else {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = qh7.s1(this.a).y;
                int size2 = arrayList6.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList6.get(i5);
                    i5++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj2;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = qh7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (T0(X12)) {
                            i += ul.M(56.0f);
                            arrayList5.add(p9a.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList5.isEmpty()) {
                    i += ul.M(f);
                    arrayList2.add(p9a.b(fg6.M0(2131745495, null)));
                    arrayList2.addAll(arrayList5);
                }
            }
            ArrayList arrayList7 = this.Y1;
            int size3 = arrayList7.size();
            i2 = i;
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList7.get(i6);
                i6++;
                String str = (String) obj3;
                ArrayList arrayList8 = new ArrayList();
                List<TLRPC.TL_contact> list = (List) this.X1.get(str);
                if (list != null) {
                    for (TLRPC.TL_contact tL_contact : list) {
                        float f4 = f3;
                        if (tL_contact.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            TLRPC.User X13 = qh7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (T0(X13)) {
                                i2 += ul.M(f4);
                                arrayList8.add(p9a.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList8.isEmpty()) {
                        int M = ul.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        p9a p9aVar = new p9a(7, false);
                        p9aVar.f = upperCase;
                        arrayList2.add(p9aVar);
                        arrayList2.addAll(arrayList8);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        } else {
            ArrayList arrayList9 = this.W1;
            int size4 = arrayList9.size();
            i2 = 0;
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList9.get(i7);
                i7++;
                TLRPC.User user = (TLRPC.User) obj4;
                i2 += ul.M(56.0f);
                arrayList2.add(p9a.c(user, hashSet.contains(Long.valueOf(user.id))));
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new p9a(5, false));
            i2 += ul.M(150.0f);
        }
        int max = Math.max(0, ((int) (ul.q.y * 0.6f)) - i2);
        p9a p9aVar2 = new p9a(-1, false);
        p9aVar2.k = max;
        arrayList2.add(p9aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            q9a q9aVar2 = this.b2;
            if (size5 > 0) {
                dn7 dn7Var = new dn7(this, (byte) 1);
                w95 w95Var = q9aVar2.w;
                if (w95Var != null) {
                    w95Var.a(fg6.M0(2131743227, null), dn7Var);
                }
            } else {
                w95 w95Var2 = q9aVar2.w;
                if (w95Var2 != null) {
                    w95Var2.setRightText(null);
                }
            }
        }
        if (!z2 || (q9aVar = this.b2) == null) {
            return;
        }
        if (z) {
            q9aVar.E(arrayList, arrayList2);
        } else {
            q9aVar.f();
        }
    }

    @Override // qy0
    public final void W(Configuration configuration) {
        V0(false, true);
    }

    public final void W0(boolean z, boolean z2) {
        int S;
        V0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i2 >= ce9Var.getChildCount()) {
                break;
            }
            View childAt = ce9Var.getChildAt(i2);
            if ((childAt instanceof haa) && (S = RecyclerView.S(childAt)) > 0) {
                if (i == -1) {
                    i = S;
                }
                int i4 = S - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.T1;
                    if (i4 < arrayList.size()) {
                        haa haaVar = (haa) childAt;
                        haaVar.c(((p9a) arrayList.get(i4)).j, z);
                        haaVar.i(z, 1.0f);
                    }
                }
                i3 = S;
            }
            i2++;
        }
        if (z) {
            this.b2.m(0, i);
            q9a q9aVar = this.b2;
            q9aVar.m(i3, q9aVar.b() - i3);
        }
        U0(z);
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        ul.v1(this.P1.getEditText());
        super.dismiss();
    }
}
