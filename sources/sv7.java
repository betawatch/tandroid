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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sv7 extends e11 {
    public static sv7 o2;
    public final qv7 R1;
    public final pv7 S1;
    public final wb T1;
    public final ov7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public rja e2;
    public int f2;
    public int g2;
    public float h2;
    public al2 i2;
    public final int j2;
    public final rv7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final mj7 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv7(e eVar, int i, Boolean bool, Boolean bool2, rv7 rv7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        byte b = 0;
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.Y1 = arrayList3;
        this.Z1 = new ArrayList();
        HashMap hashMap = new HashMap();
        this.a2 = hashMap;
        ArrayList arrayList4 = new ArrayList();
        this.b2 = arrayList4;
        this.c2 = new LinkedHashMap();
        this.f2 = an.M(120.0f);
        this.g2 = -1;
        this.n2 = new mj7(this, (byte) 1);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = rv7Var;
        this.n1.setTitle(F0());
        ov7 ov7Var = new ov7(getContext(), this.K0, b);
        this.U1 = ov7Var;
        ov7Var.setOnCloseClickListener(new mv7(this, (byte) 0));
        ov7Var.setText(F0());
        ov7Var.setCloseImageVisible(false);
        ov7Var.f.c(false, 0.0f);
        this.i2 = new al2(this, (byte) 2);
        pv7 pv7Var = new pv7(this, getContext(), this.K0, b);
        this.S1 = pv7Var;
        int i2 = fqd.b5;
        hrd.h(i2, this.K0, pv7Var);
        pv7Var.setOnSearchTextChange(new sh7(this, (byte) 2));
        pv7Var.b.s(oo6.M0(2131745398, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.T1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(ov7Var, 0, hyg.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(pv7Var, hyg.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(wbVar, hyg.f(1.0f, -1, 55, i5, 0, i5, 0));
        vt0 vt0Var = new vt0(getContext(), this.K0, (pn9) null);
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(10.0f));
        hrd.h(i2, this.K0, vt0Var);
        qv7 qv7Var = new qv7(this, getContext(), this.K0, (byte) 0);
        this.R1 = qv7Var;
        qv7Var.setOnClickListener(new nv7(this, (byte) 0));
        vt0Var.addView(qv7Var, hyg.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(vt0Var, hyg.f(-2.0f, -1, 87, i6, 0, i6, 0));
        rja rjaVar = this.e2;
        pn9 pn9Var = this.m1;
        rjaVar.n = arrayList;
        rjaVar.f = pn9Var;
        int i7 = this.v0;
        pn9Var.setPadding(i7, 0, i7, an.M(60.0f));
        this.m1.l(new nj7(this, (byte) 1));
        this.m1.setOnItemClickListener(new qi((Object) this, i, (byte) 15));
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        kh3Var.m = false;
        this.m1.setItemAnimator(kh3Var);
        this.m1.i(new kt(this, (byte) 11));
        pv7Var.setText("");
        pv7Var.d.b(false);
        pv7Var.b(false, hashSet, new mv7(this, (byte) 1), null);
        ov7Var.setText(F0());
        V0(false);
        arrayList2.addAll(a03.r(this.a).i0);
        hashMap.putAll(a03.r(this.a).k0);
        arrayList4.addAll(a03.r(this.a).l0);
        arrayList3.addAll(c57.e0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(c57.e0(this.a).p1);
        }
        X0(false, true);
        D();
    }

    @Override // d01
    public final void C() {
        super.C();
        o2 = null;
        an.r(this.n2);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        rja rjaVar = new rja(this.K0, getContext(), true);
        this.e2 = rjaVar;
        rjaVar.s = true;
        return rjaVar;
    }

    @Override // e11
    public final CharSequence F0() {
        Boolean bool = this.l2;
        if (bool == null || !bool.booleanValue()) {
            return oo6.M0(2131752032, null);
        }
        return oo6.M0(this.j2 > 1 ? 2131752059 : 2131752060, null);
    }

    @Override // e11
    public final void I0(Canvas canvas, int i) {
        float f = an.m;
        ov7 ov7Var = this.U1;
        ov7Var.setTranslationY(Math.max(i, (((ov7Var.getMeasuredHeight() - an.m) - an.M(40.0f)) / 2.0f) + f) + an.M(8.0f));
        float translationY = ov7Var.getTranslationY() + ov7Var.getMeasuredHeight();
        pv7 pv7Var = this.S1;
        pv7Var.setTranslationY(translationY);
        float translationY2 = pv7Var.getTranslationY() + pv7Var.getMeasuredHeight();
        this.T1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (pv7Var.getMeasuredHeight() + ov7Var.getMeasuredHeight())) - an.M(8.0f));
    }

    public final boolean U0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && nee.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.m2;
        return bool2 == null || user.premium == bool2.booleanValue();
    }

    public final void V0(boolean z) {
        qv7 qv7Var = this.R1;
        qv7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.X1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.i2, 0, 1, 33);
            Boolean bool = this.l2;
            if (bool == null || !bool.booleanValue()) {
                spannableStringBuilder.append((CharSequence) oo6.M0(2131752032, null));
            } else {
                spannableStringBuilder.append((CharSequence) oo6.M0(this.j2 > 1 ? 2131752059 : 2131752060, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) oo6.M0(2131749350, null));
        }
        qv7Var.c(hashSet.size(), true);
        qv7Var.i(spannableStringBuilder, z, false);
        qv7Var.setEnabled(true);
    }

    @Override // d01
    public final void W(Configuration configuration) {
        W0(false, true);
    }

    public final void W0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        rja rjaVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.d2);
        float f3 = 56.0f;
        HashSet hashSet = this.X1;
        if (isEmpty) {
            ArrayList arrayList3 = this.Y1;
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
                    TLRPC.User b2 = wp7.w1(this.a).b2(Long.valueOf(((l8c) obj).peer.user_id));
                    if (!b2.self && !b2.bot && !nee.C(b2.id) && !nee.z(b2) && U0(b2)) {
                        i += an.M(56.0f);
                        arrayList4.add(qja.c(b2, hashSet.contains(Long.valueOf(b2.id))));
                    }
                    size = i4;
                }
                f = 32.0f;
                if (!arrayList4.isEmpty()) {
                    i += an.M(32.0f);
                    arrayList2.add(qja.b(oo6.M0(2131749361, null)));
                    arrayList2.addAll(arrayList4);
                }
            }
            long e = aee.h(this.a).e();
            Boolean bool = this.l2;
            if (bool == null || !bool.booleanValue()) {
                j = e;
            } else {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = wp7.w1(this.a).y;
                int size2 = arrayList6.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList6.get(i5);
                    i5++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj2;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User b22 = wp7.w1(this.a).b2(Long.valueOf(dialog.id));
                        if (U0(b22)) {
                            i += an.M(56.0f);
                            arrayList5.add(qja.c(b22, hashSet.contains(Long.valueOf(b22.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList5.isEmpty()) {
                    i += an.M(f);
                    arrayList2.add(qja.b(oo6.M0(2131745384, null)));
                    arrayList2.addAll(arrayList5);
                }
            }
            ArrayList arrayList7 = this.b2;
            int size3 = arrayList7.size();
            i2 = i;
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList7.get(i6);
                i6++;
                String str = (String) obj3;
                ArrayList arrayList8 = new ArrayList();
                List<TLRPC.TL_contact> list = (List) this.a2.get(str);
                if (list != null) {
                    for (TLRPC.TL_contact tL_contact : list) {
                        float f4 = f3;
                        if (tL_contact.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            TLRPC.User b23 = wp7.w1(this.a).b2(Long.valueOf(tL_contact.user_id));
                            if (U0(b23)) {
                                i2 += an.M(f4);
                                arrayList8.add(qja.c(b23, hashSet.contains(Long.valueOf(b23.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList8.isEmpty()) {
                        int M = an.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        qja qjaVar = new qja(7, false);
                        qjaVar.f = upperCase;
                        arrayList2.add(qjaVar);
                        arrayList2.addAll(arrayList8);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        } else {
            ArrayList arrayList9 = this.Z1;
            int size4 = arrayList9.size();
            i2 = 0;
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList9.get(i7);
                i7++;
                TLRPC.User user = (TLRPC.User) obj4;
                i2 += an.M(56.0f);
                arrayList2.add(qja.c(user, hashSet.contains(Long.valueOf(user.id))));
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new qja(5, false));
            i2 += an.M(150.0f);
        }
        int max = Math.max(0, ((int) (an.q.y * 0.6f)) - i2);
        qja qjaVar2 = new qja(-1, false);
        qjaVar2.k = max;
        arrayList2.add(qjaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            rja rjaVar2 = this.e2;
            if (size5 > 0) {
                nv7 nv7Var = new nv7(this, (byte) 1);
                kh5 kh5Var = rjaVar2.w;
                if (kh5Var != null) {
                    kh5Var.a(oo6.M0(2131743079, null), nv7Var);
                }
            } else {
                kh5 kh5Var2 = rjaVar2.w;
                if (kh5Var2 != null) {
                    kh5Var2.setRightText(null);
                }
            }
        }
        if (!z2 || (rjaVar = this.e2) == null) {
            return;
        }
        if (z) {
            rjaVar.E(arrayList, arrayList2);
        } else {
            rjaVar.f();
        }
    }

    public final void X0(boolean z, boolean z2) {
        int U;
        W0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            pn9 pn9Var = this.m1;
            if (i2 >= pn9Var.getChildCount()) {
                break;
            }
            View childAt = pn9Var.getChildAt(i2);
            if ((childAt instanceof jka) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        jka jkaVar = (jka) childAt;
                        jkaVar.c(((qja) arrayList.get(i4)).j, z);
                        jkaVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            rja rjaVar = this.e2;
            rjaVar.m(i3, rjaVar.b() - i3);
        }
        V0(z);
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        an.x1(this.S1.getEditText());
        super.dismiss();
    }
}
