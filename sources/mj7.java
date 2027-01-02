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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mj7 extends nz0 {
    public static mj7 o2;
    public final kj7 R1;
    public final jj7 S1;
    public final wb T1;
    public final ij7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public y1a e2;
    public int f2;
    public int g2;
    public float h2;
    public hg2 i2;
    public final int j2;
    public final lj7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final ci6 n2;

    public mj7(e eVar, int i, Boolean bool, Boolean bool2, lj7 lj7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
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
        this.f2 = pm.M(120.0f);
        this.g2 = -1;
        this.n2 = new ci6(this, (byte) 8);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = lj7Var;
        this.n1.setTitle(F0());
        ij7 ij7Var = new ij7(getContext(), this.K0, (byte) 0);
        this.U1 = ij7Var;
        ij7Var.setOnCloseClickListener(new gj7(this, (byte) 0));
        ij7Var.setText(F0());
        ij7Var.setCloseImageVisible(false);
        ij7Var.f.c(false, 0.0f);
        this.i2 = new hg2(this, (byte) 2);
        jj7 jj7Var = new jj7(this, getContext(), this.K0, (byte) 0);
        this.S1 = jj7Var;
        int i2 = eve.b5;
        fwe.h(i2, this.K0, jj7Var);
        jj7Var.setOnSearchTextChange(new w57(this, (byte) 2));
        jj7Var.b.s(md6.M0(2131745365, null), false);
        wb wbVar = new wb((byte) 23, getContext(), this);
        this.T1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(ij7Var, 0, f2i.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(jj7Var, f2i.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(wbVar, f2i.f(1.0f, -1, 55, i5, 0, i5, 0));
        ls0 ls0Var = new ls0(getContext(), this.K0, (a89) null);
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        fwe.h(i2, this.K0, ls0Var);
        kj7 kj7Var = new kj7(this, getContext(), this.K0, (byte) 0);
        this.R1 = kj7Var;
        kj7Var.setOnClickListener(new hj7(this, (byte) 0));
        ls0Var.addView(kj7Var, f2i.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(ls0Var, f2i.f(-2.0f, -1, 87, i6, 0, i6, 0));
        y1a y1aVar = this.e2;
        a89 a89Var = this.m1;
        y1aVar.n = arrayList;
        y1aVar.f = a89Var;
        int i7 = this.v0;
        a89Var.setPadding(i7, 0, i7, pm.M(60.0f));
        this.m1.l(new d67(this, (byte) 3));
        this.m1.setOnItemClickListener(new ri((Object) this, i, (byte) 15));
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.m1.setItemAnimator(wb3Var);
        this.m1.i(new ys(this, (byte) 12));
        jj7Var.setText("");
        jj7Var.d.b(false);
        jj7Var.b(false, hashSet, new gj7(this, (byte) 1), null);
        ij7Var.setText(F0());
        V0(false);
        arrayList2.addAll(wu2.r(this.a).i0);
        hashMap.putAll(wu2.r(this.a).k0);
        arrayList4.addAll(wu2.r(this.a).l0);
        arrayList3.addAll(ut6.e0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(ut6.e0(this.a).p1);
        }
        X0(false, true);
        D();
    }

    @Override // ny0
    public final void C() {
        super.C();
        o2 = null;
        pm.r(this.n2);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        y1a y1aVar = new y1a(this.K0, getContext(), true);
        this.e2 = y1aVar;
        y1aVar.s = true;
        return y1aVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        Boolean bool = this.l2;
        if (bool == null || !bool.booleanValue()) {
            return md6.M0(2131752032, null);
        }
        return md6.M0(this.j2 > 1 ? 2131752059 : 2131752060, null);
    }

    @Override // nz0
    public final void I0(Canvas canvas, int i) {
        float f = pm.m;
        ij7 ij7Var = this.U1;
        ij7Var.setTranslationY(Math.max(i, (((ij7Var.getMeasuredHeight() - pm.m) - pm.M(40.0f)) / 2.0f) + f) + pm.M(8.0f));
        float translationY = ij7Var.getTranslationY() + ij7Var.getMeasuredHeight();
        jj7 jj7Var = this.S1;
        jj7Var.setTranslationY(translationY);
        float translationY2 = jj7Var.getTranslationY() + jj7Var.getMeasuredHeight();
        this.T1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (jj7Var.getMeasuredHeight() + ij7Var.getMeasuredHeight())) - pm.M(8.0f));
    }

    public final boolean U0(w8d w8dVar) {
        if (w8dVar == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && hif.v(w8dVar) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.m2;
        return bool2 == null || w8dVar.premium == bool2.booleanValue();
    }

    public final void V0(boolean z) {
        kj7 kj7Var = this.R1;
        kj7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.X1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.i2, 0, 1, 33);
            Boolean bool = this.l2;
            if (bool == null || !bool.booleanValue()) {
                spannableStringBuilder.append((CharSequence) md6.M0(2131752032, null));
            } else {
                spannableStringBuilder.append((CharSequence) md6.M0(this.j2 > 1 ? 2131752059 : 2131752060, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) md6.M0(2131749350, null));
        }
        kj7Var.c(hashSet.size(), true);
        kj7Var.i(spannableStringBuilder, z, false);
        kj7Var.setEnabled(true);
    }

    @Override // ny0
    public final void W(Configuration configuration) {
        W0(false, true);
    }

    public final void W0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        y1a y1aVar;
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
                    w8d b2 = rd7.w1(this.a).b2(Long.valueOf(((z1d) obj).peer.user_id));
                    if (!b2.self && !b2.bot && !hif.C(b2.id) && !hif.z(b2) && U0(b2)) {
                        i += pm.M(56.0f);
                        arrayList4.add(x1a.c(b2, hashSet.contains(Long.valueOf(b2.id))));
                    }
                    size = i4;
                }
                f = 32.0f;
                if (!arrayList4.isEmpty()) {
                    i += pm.M(32.0f);
                    arrayList2.add(x1a.b(md6.M0(2131749361, null)));
                    arrayList2.addAll(arrayList4);
                }
            }
            long e = yhf.h(this.a).e();
            Boolean bool = this.l2;
            if (bool == null || !bool.booleanValue()) {
                j = e;
            } else {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = rd7.w1(this.a).y;
                int size2 = arrayList6.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList6.get(i5);
                    i5++;
                    krb krbVar = (krb) obj2;
                    long j2 = e;
                    if (krbVar.id >= 0) {
                        w8d b22 = rd7.w1(this.a).b2(Long.valueOf(krbVar.id));
                        if (U0(b22)) {
                            i += pm.M(56.0f);
                            arrayList5.add(x1a.c(b22, hashSet.contains(Long.valueOf(b22.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList5.isEmpty()) {
                    i += pm.M(f);
                    arrayList2.add(x1a.b(md6.M0(2131745351, null)));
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
                List<ppb> list = (List) this.a2.get(str);
                if (list != null) {
                    for (ppb ppbVar : list) {
                        float f4 = f3;
                        if (ppbVar.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            w8d b23 = rd7.w1(this.a).b2(Long.valueOf(ppbVar.user_id));
                            if (U0(b23)) {
                                i2 += pm.M(f4);
                                arrayList8.add(x1a.c(b23, hashSet.contains(Long.valueOf(b23.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList8.isEmpty()) {
                        int M = pm.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        x1a x1aVar = new x1a(7, false);
                        x1aVar.f = upperCase;
                        arrayList2.add(x1aVar);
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
                w8d w8dVar = (w8d) obj4;
                i2 += pm.M(56.0f);
                arrayList2.add(x1a.c(w8dVar, hashSet.contains(Long.valueOf(w8dVar.id))));
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new x1a(5, false));
            i2 += pm.M(150.0f);
        }
        int max = Math.max(0, ((int) (pm.q.y * 0.6f)) - i2);
        x1a x1aVar2 = new x1a(-1, false);
        x1aVar2.k = max;
        arrayList2.add(x1aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            y1a y1aVar2 = this.e2;
            if (size5 > 0) {
                hj7 hj7Var = new hj7(this, (byte) 1);
                u85 u85Var = y1aVar2.w;
                if (u85Var != null) {
                    u85Var.a(md6.M0(2131742981, null), hj7Var);
                }
            } else {
                u85 u85Var2 = y1aVar2.w;
                if (u85Var2 != null) {
                    u85Var2.setRightText(null);
                }
            }
        }
        if (!z2 || (y1aVar = this.e2) == null) {
            return;
        }
        if (z) {
            y1aVar.E(arrayList, arrayList2);
        } else {
            y1aVar.f();
        }
    }

    public final void X0(boolean z, boolean z2) {
        int U;
        W0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            a89 a89Var = this.m1;
            if (i2 >= a89Var.getChildCount()) {
                break;
            }
            View childAt = a89Var.getChildAt(i2);
            if ((childAt instanceof p2a) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        p2a p2aVar = (p2a) childAt;
                        p2aVar.c(((x1a) arrayList.get(i4)).j, z);
                        p2aVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            y1a y1aVar = this.e2;
            y1aVar.m(i3, y1aVar.b() - i3);
        }
        V0(z);
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        pm.x1(this.S1.getEditText());
        super.dismiss();
    }
}
