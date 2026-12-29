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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class sjb extends FrameLayout implements View.OnClickListener, ax7 {
    public final kd5 H;
    public final m98 I;
    public boolean J;
    public ze K;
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
    public final sp6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final /* synthetic */ xjb d0;
    public final FrameLayout e;
    public final ch9 f;
    public final xb6 h;
    public final ojb n;
    public final qjb r;
    public final View s;
    public final w61 w;
    public final w61 x;
    public final mjb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjb(xjb xjbVar, Context context) {
        super(context);
        this.d0 = xjbVar;
        this.b = new sp6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = xjb.W1;
        kd5 kd5Var = new kd5(context, xjbVar.K0);
        this.H = kd5Var;
        mjb mjbVar = new mjb(this, context, xjbVar.K0, new jjb(this, (byte) 4));
        this.y = mjbVar;
        int i2 = yle.b5;
        ane.h(i2, xjbVar.K0, mjbVar);
        mjbVar.setOnSearchTextChange(new kjb(this, (byte) 3));
        m98 m98Var = new m98(context, xjbVar.K0);
        this.I = m98Var;
        m98Var.h = new jjb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, nm.M(56.0f) + nm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, euh.e(-1, -1, ex7.D1));
        ch9 ch9Var = new ch9(context, xjbVar.K0);
        this.f = ch9Var;
        ch9Var.setClipToPadding(false);
        ch9Var.setTranslateSelector(true);
        byte b = 2;
        ojb ojbVar = new ojb(this, context, xjbVar.K0, mjbVar, new hg8(xjbVar, b));
        this.n = ojbVar;
        ch9Var.setAdapter(ojbVar);
        ojbVar.h = ch9Var;
        xb6 xb6Var = new xb6();
        this.h = xb6Var;
        ch9Var.setLayoutManager(xb6Var);
        ch9Var.setOnScrollListener(new y62(this, b));
        ch9Var.setOnItemClickListener(new hv9((Object) this, (Object) context, (byte) 12));
        frameLayout.addView(ch9Var, euh.c(-1.0f, -1));
        njb njbVar = new njb(this);
        njbVar.n(350L);
        njbVar.o(i63.h);
        njbVar.C = false;
        njbVar.m = false;
        ch9Var.setItemAnimator(njbVar);
        frameLayout.addView(mjbVar, euh.e(-1, -2, 55));
        frameLayout.addView(kd5Var, euh.e(-1, 32, 55));
        addView(m98Var, euh.e(-1, -2, 55));
        qjb qjbVar = new qjb(this, context);
        this.r = qjbVar;
        qjbVar.setClickable(true);
        qjbVar.setOrientation(1);
        qjbVar.setPadding(nm.M(10.0f) + xjbVar.v0, nm.M(10.0f), nm.M(10.0f) + xjbVar.v0, nm.M(10.0f));
        ane.h(i2, xjbVar.K0, qjbVar);
        w61 w61Var = new w61(xjbVar.K0, context, true);
        this.w = w61Var;
        w61Var.setOnClickListener(new ljb(this, (byte) 1));
        w61Var.f();
        qjbVar.addView(w61Var, euh.r(-1, 48, 87));
        w61 w61Var2 = new w61(xjbVar.K0, context, false);
        this.x = w61Var2;
        w61Var2.setOnClickListener(new ljb(this, b));
        w61Var2.f();
        qjbVar.addView(w61Var2, euh.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        ane.h(i2, xjbVar.K0, view);
        addView(view, euh.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(qjbVar, euh.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            String lowerCase = nm.N3(faf.r(k2dVar)).toLowerCase();
            if (lowerCase.startsWith(str) || y69.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = nm.N3(faf.p(k2dVar)).toLowerCase();
            if (lowerCase2.startsWith(str) || y69.s(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<a4d> arrayList = k2dVar.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    a4d a4dVar = arrayList.get(i);
                    if (a4dVar.active && nm.N3(a4dVar.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            String lowerCase3 = nm.N3(bxbVar.title).toLowerCase();
            if (lowerCase3.startsWith(str) || y69.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = nm.N3(qe2.K(bxbVar, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || y69.s(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<a4d> arrayList2 = bxbVar.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    a4d a4dVar2 = arrayList2.get(i2);
                    if (a4dVar2.active && nm.N3(a4dVar2.username).toLowerCase().startsWith(str)) {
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
            int i = xjb.W1;
            arrayList.addAll(mk7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                sp6 sp6Var = this.b;
                if (i2 >= sp6Var.m()) {
                    break;
                }
                long j = sp6Var.j(i2);
                if (!((Boolean) sp6Var.n(i2)).booleanValue()) {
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
        xjb xjbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(xjbVar.m1);
            hashMap.putAll(xjbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(xjbVar.C1);
        } else if (i == 1) {
            int i2 = xjb.W1;
            ArrayList D0 = xjbVar.D0();
            for (int i3 = 0; i3 < D0.size(); i3 = zkg.f(i3, 1, ((k2d) D0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(xjbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(xjbVar.q1);
            hashMap.putAll(xjbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        mjb mjbVar = this.y;
        mjbVar.setText("");
        mjbVar.setVisibility(i == 0 ? 8 : 0);
        mjbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        ch9 ch9Var = this.f;
        if (i4 != 0) {
            ch9Var.B0(0);
        }
        ch9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -h50.d(150.0f, Math.min(nm.M(150.0f), this.y.O), 0);
        while (true) {
            ch9 ch9Var = this.f;
            if (i >= ch9Var.getChildCount()) {
                return f;
            }
            View childAt = ch9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dxb dxbVar;
        ze zeVar;
        if (i != ex7.V || (dxbVar = (dxb) objArr[0]) == null || (zeVar = this.K) == null || this.L != dxbVar.id) {
            return;
        }
        zeVar.b(350L);
        this.K = null;
        this.L = -1L;
        e(dxbVar.id, dxbVar.participants);
    }

    public final void e(long j, tyb tybVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        boolean z = i == 1 || i == 2;
        xjb xjbVar = this.d0;
        if (tybVar != null && tybVar.participants != null) {
            for (int i3 = 0; i3 < tybVar.participants.size(); i3++) {
                long j2 = tybVar.participants.get(i3).user_id;
                int i4 = xjb.W1;
                k2d b2 = mk7.w1(xjbVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !faf.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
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
            int i5 = xjb.W1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xjbVar.K0, context);
            alertDialog$Builder.a.X = fj6.M0(2131743954, null);
            nu8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = xjb.W1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, xjbVar.K0, context2);
        alertDialog$Builder2.a.X = fj6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(fj6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new hu0((Object) this, j, (Object) arrayList, (byte) 10));
        nu8.z(null, 2131752532, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        xjb xjbVar = this.d0;
        w61 w61Var = this.x;
        int i2 = 0;
        w61 w61Var2 = this.w;
        if (i == 0) {
            w61Var2.setShowZero(false);
            w61Var2.setEnabled(true);
            w61Var2.c(0, z);
            if (xjbVar.E1) {
                w61Var2.i(fj6.M0(2131743970, null), z, true);
            } else if (xjbVar.S1) {
                w61Var2.i(fj6.M0(2131743970, null), z, true);
            } else {
                int i3 = xjbVar.B1;
                if (i3 == 1) {
                    w61Var2.i(fj6.M0(xjbVar.D1 ? 2131744035 : 2131743974, null), z, true);
                } else {
                    w61Var2.i(fj6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            w61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            w61Var2.setShowZero(false);
            w61Var2.setEnabled(true);
            w61Var2.i(fj6.M0(2131743969, null), z, true);
            w61Var2.c(arrayList.size(), z);
            w61Var.setVisibility(8);
            return;
        }
        qjb qjbVar = this.r;
        if (i == 3) {
            int size = xjb.I0(arrayList, this.d).size();
            xjbVar.s1 = size;
            w61Var2.i(fj6.M0(2131743970, null), z, true);
            w61Var2.setShowZero(false);
            qjbVar.a(size <= 0, z);
            w61Var2.c(size, z);
            w61Var2.setEnabled(size > 0);
            w61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            w61Var2.setShowZero(false);
            w61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                w61Var2.i(fj6.M0(2131743970, null), z, true);
                w61Var2.c(0, z);
            } else {
                w61Var2.i(fj6.M0(2131743975, null), z, true);
                w61Var2.c(arrayList.size(), z);
            }
            w61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            w61Var2.setShowZero(true);
            w61Var2.setEnabled(!arrayList.isEmpty());
            w61Var2.c(arrayList.size(), z);
            w61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = xjb.I0(xjbVar.m1, xjbVar.n1).size();
                xjbVar.o1 = size2;
                w61Var2.i(fj6.M0(2131743970, null), z, true);
                w61Var2.setShowZero(false);
                qjbVar.a(false, z);
                w61Var2.c(size2, z);
                w61Var2.setEnabled(true);
                w61Var.setVisibility(8);
                return;
            }
            return;
        }
        w61Var2.setShowZero(false);
        w61Var2.setEnabled(true);
        w61Var2.i(fj6.M0(2131743969, null), z, true);
        int i4 = xjb.W1;
        xfb S1 = mk7.w1(xjbVar.a).S1();
        if (!S1.O) {
            while (true) {
                sp6 sp6Var = this.b;
                if (i2 >= sp6Var.m()) {
                    break;
                }
                long j = sp6Var.j(i2);
                ((Boolean) sp6Var.n(i2)).getClass();
                S1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            w61Var2.c(arrayList.size(), z);
        }
        w61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        xjb xjbVar = this.d0;
        ArrayList arrayList2 = xjbVar.C1;
        HashMap hashMap = xjbVar.r1;
        ArrayList arrayList3 = xjbVar.q1;
        ArrayList arrayList4 = xjbVar.p1;
        HashMap hashMap2 = xjbVar.n1;
        ArrayList arrayList5 = xjbVar.m1;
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
        if (this.a == 3 && (xjbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    xjbVar.G1 = i2;
                }
            } else {
                this.V = xjbVar.G1;
                xjbVar.G1 = 3;
            }
        }
        HashSet I0 = xjb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            if (i3 >= arrayList.size()) {
                break;
            }
            ijb ijbVar = (ijb) arrayList.get(i3);
            if (ijbVar != null) {
                byte b = ijbVar.i;
                if (b > 0) {
                    ijbVar.k = xjbVar.G1 == b;
                    ijbVar.l = false;
                } else {
                    k2d k2dVar = ijbVar.g;
                    if (k2dVar != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(k2dVar.id));
                        ijbVar.k = contains;
                        ijbVar.l = !contains && I0.contains(Long.valueOf(ijbVar.g.id));
                    } else {
                        bxb bxbVar = ijbVar.h;
                        if (bxbVar != null) {
                            ijbVar.k = hashMap3.containsKey(Long.valueOf(bxbVar.id));
                            ijbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ch9 ch9Var = this.f;
            if (i4 >= ch9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = ch9Var.getChildAt(i4);
            if ((childAt instanceof wjb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ijb ijbVar2 = (ijb) arrayList.get(U);
                wjb wjbVar = (wjb) childAt;
                wjbVar.c(ijbVar2.k || ijbVar2.l, z);
                bxb bxbVar2 = ijbVar2.h;
                if (bxbVar2 != null) {
                    wjbVar.b(z, xjbVar.F0(bxbVar2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (ijbVar2.l && !ijbVar2.k) {
                        r8 = 0.5f;
                    }
                    wjbVar.b(z, r8);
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
        ojb ojbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        k2d b2;
        bxb O0;
        int i;
        ArrayList arrayList2;
        int i2;
        bxb O02;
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
        kd5 kd5Var = this.H;
        xjb xjbVar = this.d0;
        if (i3 != 0) {
            m98 m98Var = this.I;
            if (i3 == 1) {
                m98Var.e(fj6.M0(2131743989, null));
                m98Var.d(true);
                ((ff0) m98Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                kd5Var.setText(fj6.M0(2131743990, null));
                i(z);
                this.J = true;
            } else if (i3 == 2) {
                m98Var.e(fj6.M0(2131743984, null));
                m98Var.d(true);
                ((ff0) m98Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                kd5Var.setText(fj6.M0(2131743985, null));
                i(z);
                this.J = true;
            } else if (i3 == 3) {
                m98Var.e(fj6.M0(2131743982, null));
                m98Var.d(true);
                ((ff0) m98Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                kd5Var.setText(fj6.M0(2131743983, null));
                i(z);
                this.J = true;
            } else if (i3 == 5) {
                m98Var.e(fj6.M0(2131743993, null));
                m98Var.d(xjbVar.H1);
                ((ff0) m98Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                kd5Var.setText(fj6.M0(2131743994, null));
                i(z);
                this.J = true;
            } else if (i3 == 6) {
                m98Var.e(fj6.M0(2131743991, null));
                m98Var.d(true);
                ((ff0) m98Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                kd5Var.setText(fj6.M0(2131743992, null));
                i(z);
                this.J = true;
            } else if (i3 == 4) {
                m98Var.e(fj6.M0(2131743986, null));
                m98Var.d(true);
                ((ff0) m98Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                kd5Var.setText(fj6.M0(2131743987, null));
                i(z);
                this.J = true;
                boolean isEmpty = TextUtils.isEmpty(this.M);
                if (this.a != 0) {
                    String lowerCase = nm.N3(this.M).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = xjb.W1;
                        arrayList = new ArrayList();
                        mk7 w1 = mk7.w1(xjbVar.a);
                        ArrayList arrayList5 = w1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            g0c g0cVar = (g0c) arrayList5.get(i6);
                            if (w1.x(g0cVar)) {
                                boolean D = gj3.D(g0cVar.id);
                                long j = g0cVar.id;
                                if (D) {
                                    k2d b22 = w1.b2(Long.valueOf(j));
                                    if (b22 != null && !b22.bot && b22.id != 777000 && !faf.D(b22)) {
                                        arrayList.add(b22);
                                    }
                                } else if (gj3.y(j) && (O02 = w1.O0(Long.valueOf(-g0cVar.id))) != null && !qe2.c0(O02)) {
                                    arrayList.add(O02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = xjbVar.R1 && (i4 == 3 || i4 == 6);
                        mk7 w12 = mk7.w1(xjbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = w12.y;
                        ConcurrentHashMap concurrentHashMap = jx2.r(xjbVar.a).j0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (xjbVar.T1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                jx2.r(xjbVar.a).A(0L, false);
                            }
                            xjbVar.T1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            g0c g0cVar2 = (g0c) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (gj3.D(g0cVar2.id)) {
                                k2d b23 = w12.b2(Long.valueOf(g0cVar2.id));
                                if (b23 != null && !b23.bot && b23.id != 777000 && !faf.D(b23) && !b23.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(b23.id)) != null))) {
                                    hashMap.put(Long.valueOf(b23.id), Boolean.TRUE);
                                    arrayList6.add(b23);
                                }
                            } else if (z3 && gj3.y(g0cVar2.id) && (O0 = w12.O0(Long.valueOf(-g0cVar2.id))) != null && !qe2.V(O0)) {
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
                                if (!hashMap.containsKey(l) && (b2 = w12.b2(l)) != null && !b2.bot && b2.id != 777000 && !faf.D(b2)) {
                                    arrayList6.add(b2);
                                    hashMap.put(Long.valueOf(b2.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet I0 = xjb.I0(arrayList8, hashMap2);
                    ArrayList arrayList9 = this.N;
                    if (z2) {
                        if (!z) {
                            arrayList9.clear();
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                TLObject tLObject = (TLObject) arrayList.get(i8);
                                if (tLObject instanceof k2d ? arrayList8.contains(Long.valueOf(((k2d) tLObject).id)) : tLObject instanceof bxb ? hashMap2.containsKey(Long.valueOf(((bxb) tLObject).id)) : false) {
                                    arrayList9.add(tLObject);
                                }
                            }
                        }
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < arrayList9.size()) {
                            TLObject tLObject2 = (TLObject) arrayList9.get(i9);
                            if (tLObject2 instanceof k2d) {
                                k2d k2dVar = (k2d) tLObject2;
                                boolean contains = arrayList8.contains(Long.valueOf(k2dVar.id));
                                int i11 = i9;
                                int i12 = i10;
                                ijb i13 = ijb.i(k2dVar, contains, !contains && I0.contains(Long.valueOf(k2dVar.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += nm.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof bxb) {
                                    bxb bxbVar = (bxb) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(bxbVar.id));
                                    i2 = i15;
                                    ijb ijbVar = new ijb(3, true);
                                    ijbVar.h = bxbVar;
                                    ijbVar.k = containsKey;
                                    int i17 = this.a;
                                    ijbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(ijbVar);
                                    f += nm.M(56.0f);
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
                            if (tLObject3 instanceof k2d) {
                                k2d k2dVar2 = (k2d) tLObject3;
                                boolean contains2 = arrayList8.contains(Long.valueOf(k2dVar2.id));
                                ijb i19 = ijb.i(k2dVar2, contains2, !contains2 && I0.contains(Long.valueOf(k2dVar2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += nm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof bxb) {
                                bxb bxbVar2 = (bxb) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(bxbVar2.id));
                                arrayList2 = arrayList8;
                                ijb ijbVar2 = new ijb(3, true);
                                ijbVar2.h = bxbVar2;
                                ijbVar2.k = containsKey2;
                                int i21 = this.a;
                                ijbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(ijbVar2);
                                f += nm.M(56.0f);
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
                            arrayList4.add(new ijb(5, false));
                            f += nm.M(150.0f);
                        }
                        ch9 ch9Var = this.f;
                        float measuredHeight = (ch9Var != null ? ((ch9Var.getMeasuredHeight() - ch9Var.getPaddingTop()) - ch9Var.getPaddingBottom()) + (xjbVar.d ? this.a0 : 0) : ((nm.q.y - nm.M(56.0f)) - nm.n) - nm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            ijb ijbVar3 = new ijb(-1, false);
                            ijbVar3.p = (int) measuredHeight;
                            arrayList4.add(ijbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                ojbVar = this.n;
                if (ojbVar != null) {
                    if (!z || xjbVar.G1 == 0) {
                        ojbVar.f();
                    } else {
                        ojbVar.E(arrayList3, arrayList4);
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
            ojbVar = this.n;
            if (ojbVar != null) {
            }
            this.e.invalidate();
        }
        this.J = false;
        kd5Var.setVisibility(8);
        int i22 = xjb.W1;
        int i23 = xjbVar.a;
        ArrayList arrayList10 = xjbVar.q1;
        ArrayList arrayList11 = xjbVar.m1;
        HashSet hashSet = xjbVar.t1;
        ArrayList arrayList12 = xjbVar.p1;
        ArrayList arrayList13 = mk7.w1(i23).S1().T;
        ijb ijbVar4 = new ijb(-1, false);
        ijbVar4.o = 24;
        arrayList4.add(ijbVar4);
        if (xjbVar.E1) {
            String M0 = fj6.M0(2131748425, null);
            ijb ijbVar5 = new ijb(11, false);
            ijbVar5.e = M0;
            arrayList4.add(ijbVar5);
            ijbVar4.o = nm.M(72.0f) + ijbVar4.o;
        } else if (xjbVar.y1 && (xjbVar.S1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M02 = xjbVar.S1 ? fj6.M0(2131743988, null) : fj6.M0(xjbVar.D1 ? 2131744036 : 2131743977, null);
            if (xjbVar.D1) {
                G = fj6.M0(2131744037, null);
            } else {
                int i24 = xjbVar.J1;
                G = i24 != Integer.MAX_VALUE ? fj6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : fj6.M0(2131743980, null);
            }
            ijb ijbVar6 = new ijb(4, false);
            ijbVar6.e = M02;
            ijbVar6.f = G;
            arrayList4.add(ijbVar6);
            ijbVar4.o = nm.M(72.0f) + ijbVar4.o;
        } else {
            String M03 = fj6.M0(xjbVar.D1 ? 2131744034 : 2131743934, null);
            ijb ijbVar7 = new ijb(8, false);
            ijbVar7.e = M03;
            arrayList4.add(ijbVar7);
            ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
            g8c g8cVar = xjbVar.l1;
            if (g8cVar == null || (g8cVar instanceof p8c)) {
                ijb i25 = ijb.i(t9f.h(xjbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                ijbVar4.o = nm.M(62.0f) + ijbVar4.o;
            } else if (g8cVar instanceof q8c) {
                ijb i26 = ijb.i(mk7.w1(xjbVar.a).b2(Long.valueOf(xjbVar.l1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                ijbVar4.o = nm.M(62.0f) + ijbVar4.o;
            } else {
                if (g8cVar instanceof i8c) {
                    bxb O03 = mk7.w1(xjbVar.a).O0(Long.valueOf(xjbVar.l1.channel_id));
                    ijb ijbVar8 = new ijb(3, true);
                    ijbVar8.h = O03;
                    ijbVar8.k = false;
                    ijbVar8.n = true;
                    arrayList4.add(ijbVar8);
                    z5 = qe2.V(O03);
                    ijbVar4.o = nm.M(104.0f) + ijbVar4.o;
                    z4 = false;
                } else if (g8cVar instanceof m8c) {
                    bxb O04 = mk7.w1(xjbVar.a).O0(Long.valueOf(xjbVar.l1.chat_id));
                    ijb ijbVar9 = new ijb(3, true);
                    ijbVar9.h = O04;
                    ijbVar9.k = false;
                    ijbVar9.n = true;
                    arrayList4.add(ijbVar9);
                    ijbVar4.o = nm.M(104.0f) + ijbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                ijb g = ijb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                ijbVar4.o = nm.M(12.0f) + ijbVar4.o;
                if (z4) {
                    String M04 = fj6.M0(xjbVar.D1 ? 2131744033 : 2131743929, null);
                    ijb ijbVar10 = new ijb(8, false);
                    ijbVar10.e = M04;
                    arrayList4.add(ijbVar10);
                    ijbVar4.o = nm.M(40.0f) + ijbVar4.o;
                }
                if (z4 || xjbVar.E1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    ijb h = ijb.h(4, xjbVar.o1, xjbVar.G1 == 4);
                    arrayList4.add(h);
                    ijbVar4.o = nm.M(56.0f) + ijbVar4.o;
                    if (xjbVar.o1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = xjbVar.n1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = mk7.w1(xjbVar.a).b2((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = mk7.w1(xjbVar.a).b2((Long) arrayList11.get(0));
                        }
                    }
                    ijb h2 = ijb.h(2, arrayList12.size(), xjbVar.G1 == 2);
                    arrayList4.add(h2);
                    ijbVar4.o = nm.M(56.0f) + ijbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = mk7.w1(xjbVar.a).b2((Long) arrayList12.get(0));
                    }
                    ArrayList D0 = xjbVar.D0();
                    ijb h3 = ijb.h(1, D0.size(), xjbVar.G1 == 1);
                    arrayList4.add(h3);
                    ijbVar4.o = nm.M(56.0f) + ijbVar4.o;
                    if (D0.size() == 1 && (D0.get(0) instanceof k2d)) {
                        h3.g = (k2d) D0.get(0);
                    }
                    ijb h4 = ijb.h(3, xjbVar.s1, xjbVar.G1 == 3);
                    arrayList4.add(h4);
                    ijbVar4.o = nm.M(56.0f) + ijbVar4.o;
                    if (xjbVar.s1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = xjbVar.r1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = mk7.w1(xjbVar.a).b2((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = mk7.w1(xjbVar.a).b2((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = mk7.w1(xjbVar.a).S1().N;
                    boolean z12 = xjbVar.D1;
                    arrayList4.add(ijb.g(nm.S2(i27 <= 0 ? fj6.M0(z12 ? 2131744044 : 2131744136, null) : fj6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), yle.Rc, 0, new jjb(this, (byte) 3), xjbVar.K0)));
                    ijbVar4.o = nm.M(80.0f) + ijbVar4.o;
                }
                if (!xjbVar.S1) {
                    if (xjbVar.D1 && !xjbVar.E1) {
                        if (xjbVar.z1) {
                            arrayList4.add(ijb.b(fj6.M0(2131748433, null), "", 5));
                            ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                            arrayList4.add(ijb.b(fj6.M0(2131748439, null), "", 6));
                            ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                            arrayList4.add(ijb.g(null));
                            ijbVar4.o = nm.M(12.0f) + ijbVar4.o;
                        } else {
                            arrayList4.add(ijb.b(fj6.M0(2131748438, null), "", 5));
                            ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                            arrayList4.add(ijb.g(fj6.M0(2131748437, null)));
                            ijbVar4.o = nm.M(30.0f) + ijbVar4.o;
                        }
                    }
                    if (xjbVar.D1) {
                        String M05 = fj6.M0(2131744046, null);
                        boolean z13 = xjbVar.u1;
                        ijb ijbVar11 = new ijb(7, false);
                        ijbVar11.c = (byte) 2;
                        ijbVar11.e = M05;
                        ijbVar11.k = z13;
                        arrayList4.add(ijbVar11);
                        ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                    }
                    if (!xjbVar.E1) {
                        String M06 = fj6.M0(2131744149, null);
                        boolean z14 = xjbVar.v1;
                        ijb ijbVar12 = new ijb(7, false);
                        ijbVar12.c = (byte) 0;
                        ijbVar12.e = M06;
                        ijbVar12.k = z14;
                        arrayList4.add(ijbVar12);
                        ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                    }
                    if (!xjbVar.D1 && !xjbVar.E1) {
                        String M07 = fj6.M0(z4 ? 2131744074 : z5 ? 2131744073 : 2131744068, null);
                        boolean z15 = xjbVar.w1;
                        ijb ijbVar13 = new ijb(7, false);
                        ijbVar13.c = (byte) 1;
                        ijbVar13.e = M07;
                        ijbVar13.k = z15;
                        arrayList4.add(ijbVar13);
                        ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                    }
                }
                z6 = xjbVar.D1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || xjbVar.E1) {
                    arrayList4.add(ijb.g(null));
                    ijbVar4.o = nm.M(12.0f) + ijbVar4.o;
                } else if (!xjbVar.S1 && xjbVar.x1 && xjbVar.V1 != null) {
                    if (z6) {
                        G3 = fj6.M0(z4 ? 2131744039 : z5 ? 2131744041 : 2131744040, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = xjbVar.J1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = fj6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(ijb.g(G3));
                    ijbVar4.o = nm.M(f2) + ijbVar4.o;
                }
                if (xjbVar.w1 || xjbVar.D1 || xjbVar.E1) {
                    z7 = z5;
                } else {
                    g8c g8cVar2 = xjbVar.l1;
                    long m = g8cVar2 != null ? gj3.m(g8cVar2) : t9f.h(xjbVar.a).e();
                    mk7.w1(xjbVar.a).S1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(fj6.M0(2131744206, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                qfb b = mk7.w1(xjbVar.a).S1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(fj6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(ijb.b(fj6.M0(2131744228, null), sb, 1));
                    ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                }
                if (!xjbVar.S1 && ((!xjbVar.x1 || xjbVar.V1 == null) && !(z8 = xjbVar.D1) && !xjbVar.E1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = xjbVar.J1;
                        G2 = fj6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = fj6.M0(z4 ? 2131744039 : z7 ? 2131744041 : 2131744040, null);
                    }
                    arrayList4.add(ijb.g(G2));
                    ijbVar4.o = nm.M(f2) + ijbVar4.o;
                }
                if (xjbVar.w1 && xjbVar.x1 && xjbVar.V1 != null) {
                    String M08 = fj6.M0(2131744092, null);
                    BitmapDrawable bitmapDrawable = xjbVar.U1;
                    ijb ijbVar14 = new ijb(9, false);
                    ijbVar14.e = M08;
                    ijbVar14.d = bitmapDrawable;
                    ijbVar14.q = (byte) 0;
                    arrayList4.add(ijbVar14);
                    ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                    arrayList4.add(ijb.g(fj6.M0(2131744091, null)));
                    ijbVar4.o = nm.M(72.0f) + ijbVar4.o;
                }
                if (xjbVar.E1) {
                    arrayList4.add(ijb.b(fj6.M0(2131748433, null), "", 5));
                    ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                    arrayList4.add(ijb.g(null));
                    ijbVar4.o = nm.M(52.0f) + ijbVar4.o;
                }
                if (xjbVar.D1 && xjbVar.u1) {
                    String M09 = fj6.M0(2131748442, null);
                    ijb ijbVar15 = new ijb(8, false);
                    ijbVar15.e = M09;
                    arrayList4.add(ijbVar15);
                    ijbVar4.o = nm.M(40.0f) + ijbVar4.o;
                    ijb ijbVar16 = new ijb(10, false);
                    ijbVar16.q = (byte) 8;
                    arrayList4.add(ijbVar16);
                    ijbVar4.o = nm.M(75.0f) + ijbVar4.o;
                    arrayList4.add(ijb.g(fj6.M0(2131748440, null)));
                    ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            ijb g2 = ijb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            ijbVar4.o = nm.M(12.0f) + ijbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!xjbVar.S1) {
            }
            z6 = xjbVar.D1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(ijb.g(null));
            ijbVar4.o = nm.M(12.0f) + ijbVar4.o;
            if (xjbVar.w1) {
            }
            z7 = z5;
            if (!xjbVar.S1) {
                if (z8) {
                }
                arrayList4.add(ijb.g(G2));
                ijbVar4.o = nm.M(f2) + ijbVar4.o;
            }
            if (xjbVar.w1) {
                String M082 = fj6.M0(2131744092, null);
                BitmapDrawable bitmapDrawable2 = xjbVar.U1;
                ijb ijbVar142 = new ijb(9, false);
                ijbVar142.e = M082;
                ijbVar142.d = bitmapDrawable2;
                ijbVar142.q = (byte) 0;
                arrayList4.add(ijbVar142);
                ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
                arrayList4.add(ijb.g(fj6.M0(2131744091, null)));
                ijbVar4.o = nm.M(72.0f) + ijbVar4.o;
            }
            if (xjbVar.E1) {
            }
            if (xjbVar.D1) {
                String M092 = fj6.M0(2131748442, null);
                ijb ijbVar152 = new ijb(8, false);
                ijbVar152.e = M092;
                arrayList4.add(ijbVar152);
                ijbVar4.o = nm.M(40.0f) + ijbVar4.o;
                ijb ijbVar162 = new ijb(10, false);
                ijbVar162.q = (byte) 8;
                arrayList4.add(ijbVar162);
                ijbVar4.o = nm.M(75.0f) + ijbVar4.o;
                arrayList4.add(ijb.g(fj6.M0(2131748440, null)));
                ijbVar4.o = nm.M(50.0f) + ijbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!xjbVar.S1) {
        }
        z6 = xjbVar.D1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(ijb.g(null));
        ijbVar4.o = nm.M(12.0f) + ijbVar4.o;
        if (xjbVar.w1) {
        }
        z7 = z5;
        if (!xjbVar.S1) {
        }
        if (xjbVar.w1) {
        }
        if (xjbVar.E1) {
        }
        if (xjbVar.D1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.M);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        ojbVar = this.n;
        if (ojbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        kd5 kd5Var = this.H;
        if (kd5Var == null) {
            return;
        }
        byte b = 0;
        if (xjb.I0(this.c, this.d).size() > 0) {
            kd5Var.a(fj6.M0(2131743045, null), new ljb(this, b));
            return;
        }
        if (z) {
            kd5Var.setRightText(null);
            return;
        }
        ck ckVar = kd5Var.b;
        ckVar.c(null, false, true);
        ckVar.setOnClickListener(null);
        ckVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        mjb mjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet I0 = xjb.I0(this.c, this.d);
        int i = this.a;
        xjb xjbVar = this.d0;
        if (i == 3) {
            xjbVar.s1 = I0.size();
        } else if (i == 4) {
            xjbVar.o1 = I0.size();
        }
        mk7 w1 = mk7.w1(xjbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            mjbVar = this.y;
            ArrayList arrayList4 = mjbVar.e;
            arrayList = mjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            rj5 rj5Var = (rj5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(rj5Var.getUid()))) {
                arrayList2.add(rj5Var);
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
                        rj5 rj5Var2 = new rj5(getContext(), b2, null, true, xjbVar.K0);
                        rj5Var2.setOnClickListener(this);
                        arrayList3.add(rj5Var2);
                    }
                } else if (((rj5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        xca xcaVar = mjbVar.d;
        ArrayList arrayList5 = xcaVar.e;
        ArrayList arrayList6 = xcaVar.d;
        ArrayList arrayList7 = xcaVar.f;
        ujb ujbVar = (ujb) xcaVar.n;
        ujbVar.L = true;
        ArrayList arrayList8 = ujbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = xcaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((rj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        xcaVar.c();
        if (z) {
            xcaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            xcaVar.b = animatorSet;
            animatorSet.addListener(new tjb(xcaVar, arrayList2, objArr == true ? 1 : 0));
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
                rj5 rj5Var3 = (rj5) arrayList2.get(i5);
                arrayList5.add(rj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var3, (Property<rj5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var3, (Property<rj5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var3, (Property<rj5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                rj5 rj5Var4 = (rj5) arrayList3.get(i6);
                arrayList6.add(rj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var4, (Property<rj5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var4, (Property<rj5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var4, (Property<rj5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                xcaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            xcaVar.b = null;
            xcaVar.c = false;
            ujbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            xcaVar.addView((View) arrayList3.get(i8));
        }
        xcaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        mjb mjbVar = this.y;
        if (z || this.b0 || getTranslationX() != 0.0f) {
            this.R = false;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            mjbVar.setTranslationY(c);
        } else if (!this.R || Math.abs(this.S - c) > 1.0f) {
            this.R = true;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            float translationY = mjbVar.getTranslationY();
            this.S = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new jib(this, (byte) 2));
            this.T.addListener(new eza(this, (byte) 10));
            this.T.setInterpolator(new LinearInterpolator());
            this.T.setDuration(180L);
            this.T.start();
        }
        boolean z3 = this.J;
        m98 m98Var = this.I;
        if (!z3) {
            m98Var.setVisibility(8);
            return;
        }
        m98Var.setVisibility(0);
        float f = -m98Var.getHeight();
        int i = 0;
        while (true) {
            ch9 ch9Var = this.f;
            if (i >= ch9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = ch9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.U != z2) {
            this.U = z2;
            ((ff0) m98Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        m98Var.setTranslationY(Math.max(nm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = xjb.W1;
        ex7.f(this.d0.a).b(this, ex7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mjb mjbVar = this.y;
        if (!mjbVar.e.contains(view)) {
            return;
        }
        rj5 rj5Var = (rj5) view;
        if (!rj5Var.H) {
            rj5 rj5Var2 = mjbVar.f;
            if (rj5Var2 != null) {
                rj5Var2.a();
                mjbVar.f = null;
            }
            mjbVar.f = rj5Var;
            rj5Var.b();
            return;
        }
        mjbVar.f = null;
        xca xcaVar = mjbVar.d;
        ujb ujbVar = (ujb) xcaVar.n;
        ujbVar.L = true;
        ujbVar.e.remove(rj5Var);
        rj5Var.setOnClickListener(null);
        xcaVar.c();
        xcaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        xcaVar.b = animatorSet;
        animatorSet.addListener(new wa8((Object) xcaVar, (Object) rj5Var, (byte) 21));
        ArrayList arrayList = xcaVar.h;
        arrayList.clear();
        arrayList.add(rj5Var);
        ArrayList arrayList2 = xcaVar.d;
        arrayList2.clear();
        xcaVar.e.clear();
        arrayList2.add(rj5Var);
        ArrayList arrayList3 = xcaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(rj5Var, (Property<rj5, Float>) View.ALPHA, 1.0f, 0.0f));
        xcaVar.requestLayout();
        long uid = rj5Var.getUid();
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
        int i = xjb.W1;
        ex7.f(this.d0.a).n(this, ex7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = xjb.W1;
        xjb xjbVar = this.d0;
        int i4 = xjbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, nm.m + (this.a == 0 ? 0 : nm.M(56.0f)), 0, 0);
        boolean z = this.c0;
        boolean z2 = xjbVar.d;
        qjb qjbVar = this.r;
        ch9 ch9Var = this.f;
        if (z != z2) {
            float c = c();
            if (xjbVar.d && c + Math.min(nm.M(150.0f), this.y.O) > ch9Var.getPaddingTop()) {
                zb6 zb6Var = new zb6(getContext(), 2, 0.7f);
                zb6Var.a = 1;
                zb6Var.p = -nm.M(56.0f);
                this.h.v0(zb6Var);
            }
            int i5 = this.a;
            boolean z3 = xjbVar.d;
            View view = this.s;
            if (i5 == 0) {
                qjbVar.setTranslationY(z3 ? this.a0 : 0.0f);
                view.setTranslationY(xjbVar.d ? this.a0 : 0.0f);
            } else {
                int i6 = this.a0;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = qjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    qjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                qjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new pjb(qjbVar, (byte) 1));
                qjbVar.d.addListener(new eza(qjbVar, (byte) 11));
                qjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = qjbVar.d;
                i63 i63Var = ib.w;
                valueAnimator2.setInterpolator(i63Var);
                qjbVar.d.start();
                view.setTranslationY(xjbVar.d ? this.a0 : -r5);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(i63Var).withEndAction(new jjb(this, b)).start();
            }
            this.c0 = xjbVar.d;
        }
        ch9Var.setPadding(0, 0, 0, qjbVar.getMeasuredHeight());
    }
}
