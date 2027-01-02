// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class e7b extends FrameLayout implements View.OnClickListener, fq7 {
    public final u85 H;
    public final l28 I;
    public boolean J;
    public bf K;
    public long L;
    public String M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public float S;
    public ValueAnimator T;
    public boolean U;
    public int V;
    public boolean W;
    public int a;
    public int a0;
    public final xj6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final /* synthetic */ j7b d0;
    public final FrameLayout e;
    public final a89 f;
    public final h66 h;
    public final a7b n;
    public final c7b r;
    public final View s;
    public final e61 w;
    public final e61 x;
    public final y6b y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7b(j7b j7bVar, Context context) {
        super(context);
        this.d0 = j7bVar;
        this.b = new xj6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = j7b.W1;
        u85 u85Var = new u85(context, j7bVar.K0);
        this.H = u85Var;
        byte b = 4;
        y6b y6bVar = new y6b(this, context, j7bVar.K0, new v6b(this, b));
        this.y = y6bVar;
        int i2 = eve.b5;
        fwe.h(i2, j7bVar.K0, y6bVar);
        y6bVar.setOnSearchTextChange(new w6b(this, (byte) 3));
        l28 l28Var = new l28(context, j7bVar.K0);
        this.I = l28Var;
        l28Var.h = new v6b(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pm.M(56.0f) + pm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        a89 a89Var = new a89(context, j7bVar.K0);
        this.f = a89Var;
        a89Var.setClipToPadding(false);
        a89Var.setTranslateSelector(true);
        byte b2 = 2;
        a7b a7bVar = new a7b(this, context, j7bVar.K0, y6bVar, new t88(j7bVar, b2));
        this.n = a7bVar;
        a89Var.setAdapter(a7bVar);
        a7bVar.h = a89Var;
        h66 h66Var = new h66();
        this.h = h66Var;
        a89Var.setLayoutManager(h66Var);
        a89Var.setOnScrollListener(new x91(this, b));
        a89Var.setOnItemClickListener(new qo9((Object) this, (Object) context, (byte) 11));
        frameLayout.addView(a89Var, f2i.c(-1.0f, -1));
        z6b z6bVar = new z6b(this);
        z6bVar.n(350L);
        z6bVar.o(q33.h);
        z6bVar.C = false;
        z6bVar.m = false;
        a89Var.setItemAnimator(z6bVar);
        frameLayout.addView(y6bVar, f2i.e(-1, -2, 55));
        frameLayout.addView(u85Var, f2i.e(-1, 32, 55));
        addView(l28Var, f2i.e(-1, -2, 55));
        c7b c7bVar = new c7b(this, context);
        this.r = c7bVar;
        c7bVar.setClickable(true);
        c7bVar.setOrientation(1);
        c7bVar.setPadding(pm.M(10.0f) + j7bVar.v0, pm.M(10.0f), pm.M(10.0f) + j7bVar.v0, pm.M(10.0f));
        fwe.h(i2, j7bVar.K0, c7bVar);
        e61 e61Var = new e61(j7bVar.K0, context, true);
        this.w = e61Var;
        e61Var.setOnClickListener(new x6b(this, (byte) 1));
        e61Var.f();
        c7bVar.addView(e61Var, f2i.r(-1, 48, 87));
        e61 e61Var2 = new e61(j7bVar.K0, context, false);
        this.x = e61Var2;
        e61Var2.setOnClickListener(new x6b(this, b2));
        e61Var2.f();
        c7bVar.addView(e61Var2, f2i.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        fwe.h(i2, j7bVar.K0, view);
        addView(view, f2i.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(c7bVar, f2i.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof w8d) {
            w8d w8dVar = (w8d) tLObject;
            String lowerCase = pm.N3(hif.r(w8dVar)).toLowerCase();
            if (lowerCase.startsWith(str) || sr2.A(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = pm.N3(hif.p(w8dVar)).toLowerCase();
            if (lowerCase2.startsWith(str) || sr2.A(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<wad> arrayList = w8dVar.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    wad wadVar = arrayList.get(i);
                    if (wadVar.active && pm.N3(wadVar.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof jlb) {
            jlb jlbVar = (jlb) tLObject;
            String lowerCase3 = pm.N3(jlbVar.title).toLowerCase();
            if (lowerCase3.startsWith(str) || sr2.A(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = pm.N3(lc2.K(false, jlbVar)).toLowerCase();
            if (lowerCase4.startsWith(str) || sr2.A(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<wad> arrayList2 = jlbVar.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    wad wadVar2 = arrayList2.get(i2);
                    if (wadVar2.active && pm.N3(wadVar2.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void a(boolean z) {
        if (this.a == 6) {
            ArrayList arrayList = this.c;
            arrayList.clear();
            int i = j7b.W1;
            arrayList.addAll(rd7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                xj6 xj6Var = this.b;
                if (i2 >= xj6Var.m()) {
                    break;
                }
                long j = xj6Var.j(i2);
                if (!((Boolean) xj6Var.n(i2)).booleanValue()) {
                    arrayList.remove(Long.valueOf(j));
                } else if (!arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
                i2++;
            }
            if (z) {
                h(true);
                f(true);
                g(true);
            }
        }
    }

    public final void b(int i) {
        this.a = i;
        this.b.b();
        ArrayList arrayList = this.c;
        arrayList.clear();
        HashMap hashMap = this.d;
        hashMap.clear();
        j7b j7bVar = this.d0;
        if (i == 4) {
            arrayList.addAll(j7bVar.m1);
            hashMap.putAll(j7bVar.n1);
        } else if (i == 5) {
            arrayList.addAll(j7bVar.C1);
        } else if (i == 1) {
            int i2 = j7b.W1;
            ArrayList D0 = j7bVar.D0();
            for (int i3 = 0; i3 < D0.size(); i3 = zlg.f(i3, 1, ((w8d) D0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(j7bVar.p1);
        } else if (i == 3) {
            arrayList.addAll(j7bVar.q1);
            hashMap.putAll(j7bVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        y6b y6bVar = this.y;
        y6bVar.setText("");
        y6bVar.setVisibility(i == 0 ? 8 : 0);
        y6bVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        a89 a89Var = this.f;
        if (i4 != 0) {
            a89Var.B0(0);
        }
        a89Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -b50.d(150.0f, Math.min(pm.M(150.0f), this.y.O), 0);
        while (true) {
            a89 a89Var = this.f;
            if (i >= a89Var.getChildCount()) {
                return f;
            }
            View childAt = a89Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nlb nlbVar;
        bf bfVar;
        if (i != jq7.V || (nlbVar = (nlb) objArr[0]) == null || (bfVar = this.K) == null || this.L != nlbVar.id) {
            return;
        }
        bfVar.b(350L);
        this.K = null;
        this.L = -1L;
        e(nlbVar.id, nlbVar.participants);
    }

    public final void e(long j, xnb xnbVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        boolean z = i == 1 || i == 2;
        j7b j7bVar = this.d0;
        if (xnbVar != null && xnbVar.participants != null) {
            for (int i3 = 0; i3 < xnbVar.participants.size(); i3++) {
                long j2 = xnbVar.participants.get(i3).user_id;
                int i4 = j7b.W1;
                w8d b2 = rd7.w1(j7bVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !hif.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
                    if (!z || b2.contact) {
                        arrayList.add(Long.valueOf(j2));
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    this.c.remove(Long.valueOf(j2));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            this.d.put(Long.valueOf(j), arrayList);
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                this.b.k(((Long) obj).longValue(), Boolean.TRUE);
            }
            j(true);
            f(true);
            g(true);
            this.y.P = true;
            return;
        }
        if (arrayList.isEmpty()) {
            Context context = getContext();
            int i5 = j7b.W1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j7bVar.K0, context);
            alertDialog$Builder.a.X = md6.M0(2131743899, null);
            qm8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = j7b.W1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, j7bVar.K0, context2);
        alertDialog$Builder2.a.X = md6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(md6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new tt0((Object) this, j, (Object) arrayList, (byte) 10));
        qm8.z(null, 2131752532, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        j7b j7bVar = this.d0;
        e61 e61Var = this.x;
        int i2 = 0;
        e61 e61Var2 = this.w;
        if (i == 0) {
            e61Var2.setShowZero(false);
            e61Var2.setEnabled(true);
            e61Var2.c(0, z);
            if (j7bVar.E1) {
                e61Var2.i(md6.M0(2131743915, null), z, true);
            } else if (j7bVar.S1) {
                e61Var2.i(md6.M0(2131743915, null), z, true);
            } else {
                int i3 = j7bVar.B1;
                if (i3 == 1) {
                    e61Var2.i(md6.M0(j7bVar.D1 ? 2131743998 : 2131743919, null), z, true);
                } else {
                    e61Var2.i(md6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            e61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            e61Var2.setShowZero(false);
            e61Var2.setEnabled(true);
            e61Var2.i(md6.M0(2131743914, null), z, true);
            e61Var2.c(arrayList.size(), z);
            e61Var.setVisibility(8);
            return;
        }
        c7b c7bVar = this.r;
        if (i == 3) {
            int size = j7b.I0(arrayList, this.d).size();
            j7bVar.s1 = size;
            e61Var2.i(md6.M0(2131743915, null), z, true);
            e61Var2.setShowZero(false);
            c7bVar.a(size <= 0, z);
            e61Var2.c(size, z);
            e61Var2.setEnabled(size > 0);
            e61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            e61Var2.setShowZero(false);
            e61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                e61Var2.i(md6.M0(2131743915, null), z, true);
                e61Var2.c(0, z);
            } else {
                e61Var2.i(md6.M0(2131743920, null), z, true);
                e61Var2.c(arrayList.size(), z);
            }
            e61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            e61Var2.setShowZero(true);
            e61Var2.setEnabled(!arrayList.isEmpty());
            e61Var2.c(arrayList.size(), z);
            e61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = j7b.I0(j7bVar.m1, j7bVar.n1).size();
                j7bVar.o1 = size2;
                e61Var2.i(md6.M0(2131743915, null), z, true);
                e61Var2.setShowZero(false);
                c7bVar.a(false, z);
                e61Var2.c(size2, z);
                e61Var2.setEnabled(true);
                e61Var.setVisibility(8);
                return;
            }
            return;
        }
        e61Var2.setShowZero(false);
        e61Var2.setEnabled(true);
        e61Var2.i(md6.M0(2131743914, null), z, true);
        int i4 = j7b.W1;
        o3b S1 = rd7.w1(j7bVar.a).S1();
        if (!S1.O) {
            while (true) {
                xj6 xj6Var = this.b;
                if (i2 >= xj6Var.m()) {
                    break;
                }
                long j = xj6Var.j(i2);
                ((Boolean) xj6Var.n(i2)).getClass();
                S1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            e61Var2.c(arrayList.size(), z);
        }
        e61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        j7b j7bVar = this.d0;
        ArrayList arrayList2 = j7bVar.C1;
        HashMap hashMap = j7bVar.r1;
        ArrayList arrayList3 = j7bVar.q1;
        ArrayList arrayList4 = j7bVar.p1;
        HashMap hashMap2 = j7bVar.n1;
        ArrayList arrayList5 = j7bVar.m1;
        int i = this.a;
        HashMap hashMap3 = this.d;
        ArrayList arrayList6 = this.c;
        if (i == 4) {
            arrayList5.clear();
            hashMap2.clear();
            arrayList5.addAll(arrayList6);
            hashMap2.putAll(hashMap3);
        } else if (i == 2) {
            arrayList4.clear();
            arrayList4.addAll(arrayList6);
        } else if (i == 3) {
            arrayList3.clear();
            hashMap.clear();
            arrayList3.addAll(arrayList6);
            hashMap.putAll(hashMap3);
        } else if (i == 0) {
            arrayList2.clear();
            arrayList2.addAll(arrayList6);
        }
        if (this.a == 3 && (j7bVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    j7bVar.G1 = i2;
                }
            } else {
                this.V = j7bVar.G1;
                j7bVar.G1 = 3;
            }
        }
        HashSet I0 = j7b.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            if (i3 >= arrayList.size()) {
                break;
            }
            u6b u6bVar = (u6b) arrayList.get(i3);
            if (u6bVar != null) {
                byte b = u6bVar.i;
                if (b > 0) {
                    u6bVar.k = j7bVar.G1 == b;
                    u6bVar.l = false;
                } else {
                    w8d w8dVar = u6bVar.g;
                    if (w8dVar != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(w8dVar.id));
                        u6bVar.k = contains;
                        u6bVar.l = !contains && I0.contains(Long.valueOf(u6bVar.g.id));
                    } else {
                        jlb jlbVar = u6bVar.h;
                        if (jlbVar != null) {
                            u6bVar.k = hashMap3.containsKey(Long.valueOf(jlbVar.id));
                            u6bVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            a89 a89Var = this.f;
            if (i4 >= a89Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = a89Var.getChildAt(i4);
            if ((childAt instanceof i7b) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                u6b u6bVar2 = (u6b) arrayList.get(U);
                i7b i7bVar = (i7b) childAt;
                i7bVar.c(u6bVar2.k || u6bVar2.l, z);
                jlb jlbVar2 = u6bVar2.h;
                if (jlbVar2 != null) {
                    i7bVar.b(z, j7bVar.F0(jlbVar2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (u6bVar2.l && !u6bVar2.k) {
                        r8 = 0.5f;
                    }
                    i7bVar.b(z, r8);
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0ca6  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0cad  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x049c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(boolean z) {
        float M;
        float M2;
        a7b a7bVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        w8d b2;
        jlb O0;
        int i;
        ArrayList arrayList2;
        int i2;
        jlb O02;
        boolean z4;
        boolean z5;
        String G;
        float f2;
        boolean z6;
        boolean z7;
        boolean z8;
        String G2;
        String G3;
        ArrayList arrayList3 = this.O;
        arrayList3.clear();
        ArrayList arrayList4 = this.P;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        int i3 = this.a;
        u85 u85Var = this.H;
        j7b j7bVar = this.d0;
        if (i3 != 0) {
            l28 l28Var = this.I;
            if (i3 == 1) {
                l28Var.f(md6.M0(2131743934, null));
                l28Var.e(true);
                ((ye0) l28Var.e).c(false, 0.0f);
                arrayList4.add(u6b.d());
                arrayList4.add(u6b.c());
                arrayList4.size();
                arrayList4.add(u6b.e());
                arrayList4.add(u6b.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                u85Var.setText(md6.M0(2131743935, null));
                i(z);
                this.J = true;
            } else if (i3 == 2) {
                l28Var.f(md6.M0(2131743929, null));
                l28Var.e(true);
                ((ye0) l28Var.e).c(false, 0.0f);
                arrayList4.add(u6b.d());
                arrayList4.add(u6b.c());
                arrayList4.size();
                arrayList4.add(u6b.e());
                arrayList4.add(u6b.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                u85Var.setText(md6.M0(2131743930, null));
                i(z);
                this.J = true;
            } else if (i3 == 3) {
                l28Var.f(md6.M0(2131743927, null));
                l28Var.e(true);
                ((ye0) l28Var.e).c(false, 0.0f);
                arrayList4.add(u6b.d());
                arrayList4.add(u6b.c());
                arrayList4.size();
                arrayList4.add(u6b.e());
                arrayList4.add(u6b.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                u85Var.setText(md6.M0(2131743928, null));
                i(z);
                this.J = true;
            } else if (i3 == 5) {
                l28Var.f(md6.M0(2131743938, null));
                l28Var.e(j7bVar.H1);
                ((ye0) l28Var.e).c(false, 0.0f);
                arrayList4.add(u6b.d());
                arrayList4.add(u6b.c());
                arrayList4.size();
                arrayList4.add(u6b.e());
                arrayList4.add(u6b.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                u85Var.setText(md6.M0(2131743939, null));
                i(z);
                this.J = true;
            } else if (i3 == 6) {
                l28Var.f(md6.M0(2131743936, null));
                l28Var.e(true);
                ((ye0) l28Var.e).c(false, 0.0f);
                arrayList4.add(u6b.d());
                arrayList4.add(u6b.c());
                arrayList4.size();
                arrayList4.add(u6b.e());
                arrayList4.add(u6b.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                u85Var.setText(md6.M0(2131743937, null));
                i(z);
                this.J = true;
            } else if (i3 == 4) {
                l28Var.f(md6.M0(2131743931, null));
                l28Var.e(true);
                ((ye0) l28Var.e).c(false, 0.0f);
                arrayList4.add(u6b.d());
                arrayList4.add(u6b.c());
                arrayList4.size();
                arrayList4.add(u6b.e());
                arrayList4.add(u6b.f());
                M = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                u85Var.setText(md6.M0(2131743932, null));
                i(z);
                this.J = true;
                boolean isEmpty = TextUtils.isEmpty(this.M);
                if (this.a != 0) {
                    String lowerCase = pm.N3(this.M).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = j7b.W1;
                        arrayList = new ArrayList();
                        rd7 w1 = rd7.w1(j7bVar.a);
                        ArrayList arrayList5 = w1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            krb krbVar = (krb) arrayList5.get(i6);
                            if (w1.x(krbVar)) {
                                boolean D = pth.D(krbVar.id);
                                long j = krbVar.id;
                                if (D) {
                                    w8d b22 = w1.b2(Long.valueOf(j));
                                    if (b22 != null && !b22.bot && b22.id != 777000 && !hif.D(b22)) {
                                        arrayList.add(b22);
                                    }
                                } else if (pth.y(j) && (O02 = w1.O0(Long.valueOf(-krbVar.id))) != null && !lc2.c0(O02)) {
                                    arrayList.add(O02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = j7bVar.R1 && (i4 == 3 || i4 == 6);
                        rd7 w12 = rd7.w1(j7bVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = w12.y;
                        ConcurrentHashMap concurrentHashMap = wu2.r(j7bVar.a).j0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (j7bVar.T1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                wu2.r(j7bVar.a).A(0L, false);
                            }
                            j7bVar.T1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            krb krbVar2 = (krb) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (pth.D(krbVar2.id)) {
                                w8d b23 = w12.b2(Long.valueOf(krbVar2.id));
                                if (b23 != null && !b23.bot && b23.id != 777000 && !hif.D(b23) && !b23.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(b23.id)) != null))) {
                                    hashMap.put(Long.valueOf(b23.id), Boolean.TRUE);
                                    arrayList6.add(b23);
                                }
                            } else if (z3 && pth.y(krbVar2.id) && (O0 = w12.O0(Long.valueOf(-krbVar2.id))) != null && !lc2.V(O0)) {
                                hashMap.put(Long.valueOf(-O0.id), Boolean.TRUE);
                                arrayList6.add(O0);
                            }
                            i7++;
                            z9 = z11;
                        }
                        if (concurrentHashMap != null) {
                            Iterator it = concurrentHashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                Long l = (Long) ((Map.Entry) it.next()).getKey();
                                l.getClass();
                                if (!hashMap.containsKey(l) && (b2 = w12.b2(l)) != null && !b2.bot && b2.id != 777000 && !hif.D(b2)) {
                                    arrayList6.add(b2);
                                    hashMap.put(Long.valueOf(b2.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet I0 = j7b.I0(arrayList8, hashMap2);
                    ArrayList arrayList9 = this.N;
                    if (z2) {
                        if (!z) {
                            arrayList9.clear();
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                TLObject tLObject = (TLObject) arrayList.get(i8);
                                if (tLObject instanceof w8d ? arrayList8.contains(Long.valueOf(((w8d) tLObject).id)) : tLObject instanceof jlb ? hashMap2.containsKey(Long.valueOf(((jlb) tLObject).id)) : false) {
                                    arrayList9.add(tLObject);
                                }
                            }
                        }
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < arrayList9.size()) {
                            TLObject tLObject2 = (TLObject) arrayList9.get(i9);
                            if (tLObject2 instanceof w8d) {
                                w8d w8dVar = (w8d) tLObject2;
                                boolean contains = arrayList8.contains(Long.valueOf(w8dVar.id));
                                int i11 = i9;
                                int i12 = i10;
                                u6b i13 = u6b.i(w8dVar, contains, !contains && I0.contains(Long.valueOf(w8dVar.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += pm.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof jlb) {
                                    jlb jlbVar = (jlb) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(jlbVar.id));
                                    i2 = i15;
                                    u6b u6bVar = new u6b(3, true);
                                    u6bVar.h = jlbVar;
                                    u6bVar.k = containsKey;
                                    int i17 = this.a;
                                    u6bVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(u6bVar);
                                    f += pm.M(56.0f);
                                    i10 = i16 + 1;
                                } else {
                                    i2 = i15;
                                    i10 = i16;
                                }
                            }
                            i9 = i2 + 1;
                        }
                        i = i10;
                    } else {
                        i = 0;
                    }
                    int i18 = 0;
                    while (i18 < arrayList.size()) {
                        TLObject tLObject3 = (TLObject) arrayList.get(i18);
                        if ((!z2 || !arrayList9.contains(tLObject3)) && d(lowerCase, tLObject3)) {
                            if (tLObject3 instanceof w8d) {
                                w8d w8dVar2 = (w8d) tLObject3;
                                boolean contains2 = arrayList8.contains(Long.valueOf(w8dVar2.id));
                                u6b i19 = u6b.i(w8dVar2, contains2, !contains2 && I0.contains(Long.valueOf(w8dVar2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += pm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof jlb) {
                                jlb jlbVar2 = (jlb) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(jlbVar2.id));
                                arrayList2 = arrayList8;
                                u6b u6bVar2 = new u6b(3, true);
                                u6bVar2.h = jlbVar2;
                                u6bVar2.k = containsKey2;
                                int i21 = this.a;
                                u6bVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(u6bVar2);
                                f += pm.M(56.0f);
                                i++;
                                i18++;
                                arrayList8 = arrayList2;
                            }
                        }
                        arrayList2 = arrayList8;
                        i18++;
                        arrayList8 = arrayList2;
                    }
                    if (!z2) {
                        if (i == 0) {
                            arrayList4.add(new u6b(5, false));
                            f += pm.M(150.0f);
                        }
                        a89 a89Var = this.f;
                        float measuredHeight = (a89Var != null ? ((a89Var.getMeasuredHeight() - a89Var.getPaddingTop()) - a89Var.getPaddingBottom()) + (j7bVar.d ? this.a0 : 0) : ((pm.q.y - pm.M(56.0f)) - pm.n) - pm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            u6b u6bVar3 = new u6b(-1, false);
                            u6bVar3.p = (int) measuredHeight;
                            arrayList4.add(u6bVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                a7bVar = this.n;
                if (a7bVar != null) {
                    if (!z || j7bVar.G1 == 0) {
                        a7bVar.f();
                    } else {
                        a7bVar.E(arrayList3, arrayList4);
                    }
                }
                this.e.invalidate();
            }
            M = M2;
            boolean isEmpty2 = TextUtils.isEmpty(this.M);
            if (this.a != 0) {
            }
            if (this.h.t) {
            }
            a7bVar = this.n;
            if (a7bVar != null) {
            }
            this.e.invalidate();
        }
        this.J = false;
        u85Var.setVisibility(8);
        int i22 = j7b.W1;
        int i23 = j7bVar.a;
        ArrayList arrayList10 = j7bVar.q1;
        ArrayList arrayList11 = j7bVar.m1;
        HashSet hashSet = j7bVar.t1;
        ArrayList arrayList12 = j7bVar.p1;
        ArrayList arrayList13 = rd7.w1(i23).S1().T;
        u6b u6bVar4 = new u6b(-1, false);
        u6bVar4.o = 24;
        arrayList4.add(u6bVar4);
        if (j7bVar.E1) {
            String M0 = md6.M0(2131748425, null);
            u6b u6bVar5 = new u6b(11, false);
            u6bVar5.e = M0;
            arrayList4.add(u6bVar5);
            u6bVar4.o = pm.M(72.0f) + u6bVar4.o;
        } else if (j7bVar.y1 && (j7bVar.S1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M02 = j7bVar.S1 ? md6.M0(2131743933, null) : md6.M0(j7bVar.D1 ? 2131743999 : 2131743922, null);
            if (j7bVar.D1) {
                G = md6.M0(2131744000, null);
            } else {
                int i24 = j7bVar.J1;
                G = i24 != Integer.MAX_VALUE ? md6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : md6.M0(2131743925, null);
            }
            u6b u6bVar6 = new u6b(4, false);
            u6bVar6.e = M02;
            u6bVar6.f = G;
            arrayList4.add(u6bVar6);
            u6bVar4.o = pm.M(72.0f) + u6bVar4.o;
        } else {
            String M03 = md6.M0(j7bVar.D1 ? 2131743997 : 2131743879, null);
            u6b u6bVar7 = new u6b(8, false);
            u6bVar7.e = M03;
            arrayList4.add(u6bVar7);
            u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
            r2c r2cVar = j7bVar.l1;
            if (r2cVar == null || (r2cVar instanceof a3c)) {
                u6b i25 = u6b.i(yhf.h(j7bVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                u6bVar4.o = pm.M(62.0f) + u6bVar4.o;
            } else if (r2cVar instanceof b3c) {
                u6b i26 = u6b.i(rd7.w1(j7bVar.a).b2(Long.valueOf(j7bVar.l1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                u6bVar4.o = pm.M(62.0f) + u6bVar4.o;
            } else {
                if (r2cVar instanceof t2c) {
                    jlb O03 = rd7.w1(j7bVar.a).O0(Long.valueOf(j7bVar.l1.channel_id));
                    u6b u6bVar8 = new u6b(3, true);
                    u6bVar8.h = O03;
                    u6bVar8.k = false;
                    u6bVar8.n = true;
                    arrayList4.add(u6bVar8);
                    z5 = lc2.V(O03);
                    u6bVar4.o = pm.M(104.0f) + u6bVar4.o;
                    z4 = false;
                } else if (r2cVar instanceof x2c) {
                    jlb O04 = rd7.w1(j7bVar.a).O0(Long.valueOf(j7bVar.l1.chat_id));
                    u6b u6bVar9 = new u6b(3, true);
                    u6bVar9.h = O04;
                    u6bVar9.k = false;
                    u6bVar9.n = true;
                    arrayList4.add(u6bVar9);
                    u6bVar4.o = pm.M(104.0f) + u6bVar4.o;
                    z5 = false;
                    z4 = false;
                }
                u6b g = u6b.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                u6bVar4.o = pm.M(12.0f) + u6bVar4.o;
                if (z4) {
                    String M04 = md6.M0(j7bVar.D1 ? 2131743996 : 2131743874, null);
                    u6b u6bVar10 = new u6b(8, false);
                    u6bVar10.e = M04;
                    arrayList4.add(u6bVar10);
                    u6bVar4.o = pm.M(40.0f) + u6bVar4.o;
                }
                if (z4 || j7bVar.E1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    u6b h = u6b.h(4, j7bVar.o1, j7bVar.G1 == 4);
                    arrayList4.add(h);
                    u6bVar4.o = pm.M(56.0f) + u6bVar4.o;
                    if (j7bVar.o1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = j7bVar.n1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = rd7.w1(j7bVar.a).b2((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = rd7.w1(j7bVar.a).b2((Long) arrayList11.get(0));
                        }
                    }
                    u6b h2 = u6b.h(2, arrayList12.size(), j7bVar.G1 == 2);
                    arrayList4.add(h2);
                    u6bVar4.o = pm.M(56.0f) + u6bVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = rd7.w1(j7bVar.a).b2((Long) arrayList12.get(0));
                    }
                    ArrayList D0 = j7bVar.D0();
                    u6b h3 = u6b.h(1, D0.size(), j7bVar.G1 == 1);
                    arrayList4.add(h3);
                    u6bVar4.o = pm.M(56.0f) + u6bVar4.o;
                    if (D0.size() == 1 && (D0.get(0) instanceof w8d)) {
                        h3.g = (w8d) D0.get(0);
                    }
                    u6b h4 = u6b.h(3, j7bVar.s1, j7bVar.G1 == 3);
                    arrayList4.add(h4);
                    u6bVar4.o = pm.M(56.0f) + u6bVar4.o;
                    if (j7bVar.s1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = j7bVar.r1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = rd7.w1(j7bVar.a).b2((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = rd7.w1(j7bVar.a).b2((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = rd7.w1(j7bVar.a).S1().N;
                    boolean z12 = j7bVar.D1;
                    arrayList4.add(u6b.g(pm.S2(i27 <= 0 ? md6.M0(z12 ? 2131744007 : 2131744099, null) : md6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), eve.Rc, 0, new v6b(this, (byte) 3), j7bVar.K0)));
                    u6bVar4.o = pm.M(80.0f) + u6bVar4.o;
                }
                if (!j7bVar.S1) {
                    if (j7bVar.D1 && !j7bVar.E1) {
                        if (j7bVar.z1) {
                            arrayList4.add(u6b.b(md6.M0(2131748433, null), "", 5));
                            u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                            arrayList4.add(u6b.b(md6.M0(2131748439, null), "", 6));
                            u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                            arrayList4.add(u6b.g(null));
                            u6bVar4.o = pm.M(12.0f) + u6bVar4.o;
                        } else {
                            arrayList4.add(u6b.b(md6.M0(2131748438, null), "", 5));
                            u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                            arrayList4.add(u6b.g(md6.M0(2131748437, null)));
                            u6bVar4.o = pm.M(30.0f) + u6bVar4.o;
                        }
                    }
                    if (j7bVar.D1) {
                        String M05 = md6.M0(2131744009, null);
                        boolean z13 = j7bVar.u1;
                        u6b u6bVar11 = new u6b(7, false);
                        u6bVar11.c = (byte) 2;
                        u6bVar11.e = M05;
                        u6bVar11.k = z13;
                        arrayList4.add(u6bVar11);
                        u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                    }
                    if (!j7bVar.E1) {
                        String M06 = md6.M0(2131744112, null);
                        boolean z14 = j7bVar.v1;
                        u6b u6bVar12 = new u6b(7, false);
                        u6bVar12.c = (byte) 0;
                        u6bVar12.e = M06;
                        u6bVar12.k = z14;
                        arrayList4.add(u6bVar12);
                        u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                    }
                    if (!j7bVar.D1 && !j7bVar.E1) {
                        String M07 = md6.M0(z4 ? 2131744037 : z5 ? 2131744036 : 2131744031, null);
                        boolean z15 = j7bVar.w1;
                        u6b u6bVar13 = new u6b(7, false);
                        u6bVar13.c = (byte) 1;
                        u6bVar13.e = M07;
                        u6bVar13.k = z15;
                        arrayList4.add(u6bVar13);
                        u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                    }
                }
                z6 = j7bVar.D1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || j7bVar.E1) {
                    arrayList4.add(u6b.g(null));
                    u6bVar4.o = pm.M(12.0f) + u6bVar4.o;
                } else if (!j7bVar.S1 && j7bVar.x1 && j7bVar.V1 != null) {
                    if (z6) {
                        G3 = md6.M0(z4 ? 2131744002 : z5 ? 2131744004 : 2131744003, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = j7bVar.J1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = md6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(u6b.g(G3));
                    u6bVar4.o = pm.M(f2) + u6bVar4.o;
                }
                if (j7bVar.w1 || j7bVar.D1 || j7bVar.E1) {
                    z7 = z5;
                } else {
                    r2c r2cVar2 = j7bVar.l1;
                    long m = r2cVar2 != null ? pth.m(r2cVar2) : yhf.h(j7bVar.a).e();
                    rd7.w1(j7bVar.a).S1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(md6.M0(2131744169, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                h3b b = rd7.w1(j7bVar.a).S1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(md6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(u6b.b(md6.M0(2131744191, null), sb, 1));
                    u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                }
                if (!j7bVar.S1 && ((!j7bVar.x1 || j7bVar.V1 == null) && !(z8 = j7bVar.D1) && !j7bVar.E1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = j7bVar.J1;
                        G2 = md6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = md6.M0(z4 ? 2131744002 : z7 ? 2131744004 : 2131744003, null);
                    }
                    arrayList4.add(u6b.g(G2));
                    u6bVar4.o = pm.M(f2) + u6bVar4.o;
                }
                if (j7bVar.w1 && j7bVar.x1 && j7bVar.V1 != null) {
                    String M08 = md6.M0(2131744055, null);
                    BitmapDrawable bitmapDrawable = j7bVar.U1;
                    u6b u6bVar14 = new u6b(9, false);
                    u6bVar14.e = M08;
                    u6bVar14.d = bitmapDrawable;
                    u6bVar14.q = (byte) 0;
                    arrayList4.add(u6bVar14);
                    u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                    arrayList4.add(u6b.g(md6.M0(2131744054, null)));
                    u6bVar4.o = pm.M(72.0f) + u6bVar4.o;
                }
                if (j7bVar.E1) {
                    arrayList4.add(u6b.b(md6.M0(2131748433, null), "", 5));
                    u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                    arrayList4.add(u6b.g(null));
                    u6bVar4.o = pm.M(52.0f) + u6bVar4.o;
                }
                if (j7bVar.D1 && j7bVar.u1) {
                    String M09 = md6.M0(2131748442, null);
                    u6b u6bVar15 = new u6b(8, false);
                    u6bVar15.e = M09;
                    arrayList4.add(u6bVar15);
                    u6bVar4.o = pm.M(40.0f) + u6bVar4.o;
                    u6b u6bVar16 = new u6b(10, false);
                    u6bVar16.q = (byte) 8;
                    arrayList4.add(u6bVar16);
                    u6bVar4.o = pm.M(75.0f) + u6bVar4.o;
                    arrayList4.add(u6b.g(md6.M0(2131748440, null)));
                    u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            u6b g2 = u6b.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            u6bVar4.o = pm.M(12.0f) + u6bVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!j7bVar.S1) {
            }
            z6 = j7bVar.D1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(u6b.g(null));
            u6bVar4.o = pm.M(12.0f) + u6bVar4.o;
            if (j7bVar.w1) {
            }
            z7 = z5;
            if (!j7bVar.S1) {
                if (z8) {
                }
                arrayList4.add(u6b.g(G2));
                u6bVar4.o = pm.M(f2) + u6bVar4.o;
            }
            if (j7bVar.w1) {
                String M082 = md6.M0(2131744055, null);
                BitmapDrawable bitmapDrawable2 = j7bVar.U1;
                u6b u6bVar142 = new u6b(9, false);
                u6bVar142.e = M082;
                u6bVar142.d = bitmapDrawable2;
                u6bVar142.q = (byte) 0;
                arrayList4.add(u6bVar142);
                u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
                arrayList4.add(u6b.g(md6.M0(2131744054, null)));
                u6bVar4.o = pm.M(72.0f) + u6bVar4.o;
            }
            if (j7bVar.E1) {
            }
            if (j7bVar.D1) {
                String M092 = md6.M0(2131748442, null);
                u6b u6bVar152 = new u6b(8, false);
                u6bVar152.e = M092;
                arrayList4.add(u6bVar152);
                u6bVar4.o = pm.M(40.0f) + u6bVar4.o;
                u6b u6bVar162 = new u6b(10, false);
                u6bVar162.q = (byte) 8;
                arrayList4.add(u6bVar162);
                u6bVar4.o = pm.M(75.0f) + u6bVar4.o;
                arrayList4.add(u6b.g(md6.M0(2131748440, null)));
                u6bVar4.o = pm.M(50.0f) + u6bVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!j7bVar.S1) {
        }
        z6 = j7bVar.D1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(u6b.g(null));
        u6bVar4.o = pm.M(12.0f) + u6bVar4.o;
        if (j7bVar.w1) {
        }
        z7 = z5;
        if (!j7bVar.S1) {
        }
        if (j7bVar.w1) {
        }
        if (j7bVar.E1) {
        }
        if (j7bVar.D1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.M);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        a7bVar = this.n;
        if (a7bVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        u85 u85Var = this.H;
        if (u85Var == null) {
            return;
        }
        byte b = 0;
        if (j7b.I0(this.c, this.d).size() > 0) {
            u85Var.a(md6.M0(2131742981, null), new x6b(this, b));
            return;
        }
        if (z) {
            u85Var.setRightText(null);
            return;
        }
        ek ekVar = u85Var.b;
        ekVar.c(null, false, true);
        ekVar.setOnClickListener(null);
        ekVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        y6b y6bVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet I0 = j7b.I0(this.c, this.d);
        int i = this.a;
        j7b j7bVar = this.d0;
        if (i == 3) {
            j7bVar.s1 = I0.size();
        } else if (i == 4) {
            j7bVar.o1 = I0.size();
        }
        rd7 w1 = rd7.w1(j7bVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            y6bVar = this.y;
            ArrayList arrayList4 = y6bVar.e;
            arrayList = y6bVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            we5 we5Var = (we5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(we5Var.getUid()))) {
                arrayList2.add(we5Var);
            }
            i2++;
        }
        Iterator it = I0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    Object b2 = longValue >= 0 ? w1.b2(l) : w1.O0(l);
                    if (b2 != null) {
                        we5 we5Var2 = new we5(getContext(), b2, null, true, j7bVar.K0);
                        we5Var2.setOnClickListener(this);
                        arrayList3.add(we5Var2);
                    }
                } else if (((we5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        l2a l2aVar = y6bVar.d;
        ArrayList arrayList5 = l2aVar.e;
        ArrayList arrayList6 = l2aVar.d;
        ArrayList arrayList7 = l2aVar.f;
        g7b g7bVar = (g7b) l2aVar.n;
        g7bVar.L = true;
        ArrayList arrayList8 = g7bVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = l2aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((we5) arrayList2.get(i4)).setOnClickListener(null);
        }
        l2aVar.c();
        if (z) {
            l2aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l2aVar.b = animatorSet;
            animatorSet.addListener(new f7b(l2aVar, arrayList2, objArr == true ? 1 : 0));
            arrayList7.clear();
            arrayList6.clear();
            arrayList5.clear();
            int i5 = 0;
            while (true) {
                int size = arrayList2.size();
                property = View.ALPHA;
                property2 = View.SCALE_Y;
                property3 = View.SCALE_X;
                if (i5 >= size) {
                    break;
                }
                we5 we5Var3 = (we5) arrayList2.get(i5);
                arrayList5.add(we5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(we5Var3, (Property<we5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(we5Var3, (Property<we5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(we5Var3, (Property<we5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                we5 we5Var4 = (we5) arrayList3.get(i6);
                arrayList6.add(we5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(we5Var4, (Property<we5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(we5Var4, (Property<we5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(we5Var4, (Property<we5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                l2aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            l2aVar.b = null;
            l2aVar.c = false;
            g7bVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            l2aVar.addView((View) arrayList3.get(i8));
        }
        l2aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        y6b y6bVar = this.y;
        if (z || this.b0 || getTranslationX() != 0.0f) {
            this.R = false;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            y6bVar.setTranslationY(c);
        } else if (!this.R || Math.abs(this.S - c) > 1.0f) {
            this.R = true;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            float translationY = y6bVar.getTranslationY();
            this.S = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new w5b(this, (byte) 2));
            this.T.addListener(new qna(this, (byte) 10));
            this.T.setInterpolator(new LinearInterpolator());
            this.T.setDuration(180L);
            this.T.start();
        }
        boolean z3 = this.J;
        l28 l28Var = this.I;
        if (!z3) {
            l28Var.setVisibility(8);
            return;
        }
        l28Var.setVisibility(0);
        float f = -l28Var.getHeight();
        int i = 0;
        while (true) {
            a89 a89Var = this.f;
            if (i >= a89Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = a89Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.U != z2) {
            this.U = z2;
            ((ye0) l28Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        l28Var.setTranslationY(Math.max(pm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = j7b.W1;
        jq7.f(this.d0.a).b(this, jq7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y6b y6bVar = this.y;
        if (!y6bVar.e.contains(view)) {
            return;
        }
        we5 we5Var = (we5) view;
        if (!we5Var.H) {
            we5 we5Var2 = y6bVar.f;
            if (we5Var2 != null) {
                we5Var2.a();
                y6bVar.f = null;
            }
            y6bVar.f = we5Var;
            we5Var.b();
            return;
        }
        y6bVar.f = null;
        l2a l2aVar = y6bVar.d;
        g7b g7bVar = (g7b) l2aVar.n;
        g7bVar.L = true;
        g7bVar.e.remove(we5Var);
        we5Var.setOnClickListener(null);
        l2aVar.c();
        l2aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        l2aVar.b = animatorSet;
        animatorSet.addListener(new t38((Object) l2aVar, (Object) we5Var, (byte) 21));
        ArrayList arrayList = l2aVar.h;
        arrayList.clear();
        arrayList.add(we5Var);
        ArrayList arrayList2 = l2aVar.d;
        arrayList2.clear();
        l2aVar.e.clear();
        arrayList2.add(we5Var);
        ArrayList arrayList3 = l2aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.ALPHA, 1.0f, 0.0f));
        l2aVar.requestLayout();
        long uid = we5Var.getUid();
        Iterator it = this.d.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            ArrayList arrayList4 = this.c;
            if (!hasNext) {
                arrayList4.remove(Long.valueOf(uid));
                g(true);
                f(true);
                return;
            } else {
                Map.Entry entry = (Map.Entry) it.next();
                if (((ArrayList) entry.getValue()).contains(Long.valueOf(uid))) {
                    it.remove();
                    arrayList4.addAll((Collection) entry.getValue());
                    arrayList4.remove(Long.valueOf(uid));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = j7b.W1;
        jq7.f(this.d0.a).n(this, jq7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = j7b.W1;
        j7b j7bVar = this.d0;
        int i4 = j7bVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, pm.m + (this.a == 0 ? 0 : pm.M(56.0f)), 0, 0);
        boolean z = this.c0;
        boolean z2 = j7bVar.d;
        c7b c7bVar = this.r;
        a89 a89Var = this.f;
        if (z != z2) {
            float c = c();
            if (j7bVar.d && c + Math.min(pm.M(150.0f), this.y.O) > a89Var.getPaddingTop()) {
                j66 j66Var = new j66(getContext(), 2, 0.7f);
                j66Var.a = 1;
                j66Var.p = -pm.M(56.0f);
                this.h.v0(j66Var);
            }
            int i5 = this.a;
            boolean z3 = j7bVar.d;
            View view = this.s;
            if (i5 == 0) {
                c7bVar.setTranslationY(z3 ? this.a0 : 0.0f);
                view.setTranslationY(j7bVar.d ? this.a0 : 0.0f);
            } else {
                int i6 = this.a0;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = c7bVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    c7bVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                c7bVar.d = ofFloat;
                ofFloat.addUpdateListener(new b7b(c7bVar, (byte) 1));
                c7bVar.d.addListener(new qna(c7bVar, (byte) 11));
                c7bVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = c7bVar.d;
                q33 q33Var = kb.w;
                valueAnimator2.setInterpolator(q33Var);
                c7bVar.d.start();
                view.setTranslationY(j7bVar.d ? this.a0 : -r5);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(q33Var).withEndAction(new v6b(this, b)).start();
            }
            this.c0 = j7bVar.d;
        }
        a89Var.setPadding(0, 0, 0, c7bVar.getMeasuredHeight());
    }
}
