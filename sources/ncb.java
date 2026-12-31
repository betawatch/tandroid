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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ncb extends FrameLayout implements View.OnClickListener, ss7 {
    public final qa5 H;
    public final b58 I;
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
    public final bm6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final /* synthetic */ tcb d0;
    public final FrameLayout e;
    public final rb9 f;
    public final l86 h;
    public final jcb n;
    public final lcb r;
    public final View s;
    public final k61 w;
    public final k61 x;
    public final hcb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ncb(tcb tcbVar, Context context) {
        super(context);
        this.d0 = tcbVar;
        this.b = new bm6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = tcb.W1;
        qa5 qa5Var = new qa5(context, tcbVar.K0);
        this.H = qa5Var;
        byte b = 4;
        hcb hcbVar = new hcb(this, context, tcbVar.K0, new ecb(this, b));
        this.y = hcbVar;
        int i2 = ave.b5;
        bwe.h(i2, tcbVar.K0, hcbVar);
        hcbVar.setOnSearchTextChange(new fcb(this, (byte) 3));
        b58 b58Var = new b58(context, tcbVar.K0);
        this.I = b58Var;
        b58Var.h = new ecb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pm.M(56.0f) + pm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, g2i.e(-1, -1, ws7.D1));
        rb9 rb9Var = new rb9(context, tcbVar.K0);
        this.f = rb9Var;
        rb9Var.setClipToPadding(false);
        rb9Var.setTranslateSelector(true);
        byte b2 = 2;
        jcb jcbVar = new jcb(this, context, tcbVar.K0, hcbVar, new lb8(tcbVar, b2));
        this.n = jcbVar;
        rb9Var.setAdapter(jcbVar);
        jcbVar.h = rb9Var;
        l86 l86Var = new l86();
        this.h = l86Var;
        rb9Var.setLayoutManager(l86Var);
        rb9Var.setOnScrollListener(new da1(this, b));
        rb9Var.setOnItemClickListener(new zs9((Object) this, (Object) context, (byte) 11));
        frameLayout.addView(rb9Var, g2i.c(-1.0f, -1));
        icb icbVar = new icb(this);
        icbVar.n(350L);
        icbVar.o(t43.h);
        icbVar.C = false;
        icbVar.m = false;
        rb9Var.setItemAnimator(icbVar);
        frameLayout.addView(hcbVar, g2i.e(-1, -2, 55));
        frameLayout.addView(qa5Var, g2i.e(-1, 32, 55));
        addView(b58Var, g2i.e(-1, -2, 55));
        lcb lcbVar = new lcb(this, context);
        this.r = lcbVar;
        lcbVar.setClickable(true);
        lcbVar.setOrientation(1);
        lcbVar.setPadding(pm.M(10.0f) + tcbVar.v0, pm.M(10.0f), pm.M(10.0f) + tcbVar.v0, pm.M(10.0f));
        bwe.h(i2, tcbVar.K0, lcbVar);
        k61 k61Var = new k61(tcbVar.K0, context, true);
        this.w = k61Var;
        k61Var.setOnClickListener(new gcb(this, (byte) 1));
        k61Var.f();
        lcbVar.addView(k61Var, g2i.r(-1, 48, 87));
        k61 k61Var2 = new k61(tcbVar.K0, context, false);
        this.x = k61Var2;
        k61Var2.setOnClickListener(new gcb(this, b2));
        k61Var2.f();
        lcbVar.addView(k61Var2, g2i.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        bwe.h(i2, tcbVar.K0, view);
        addView(view, g2i.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(lcbVar, g2i.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof s8d) {
            s8d s8dVar = (s8d) tLObject;
            String lowerCase = pm.N3(iif.r(s8dVar)).toLowerCase();
            if (lowerCase.startsWith(str) || dd8.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = pm.N3(iif.p(s8dVar)).toLowerCase();
            if (lowerCase2.startsWith(str) || dd8.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<sad> arrayList = s8dVar.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    sad sadVar = arrayList.get(i);
                    if (sadVar.active && pm.N3(sadVar.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof iqb) {
            iqb iqbVar = (iqb) tLObject;
            String lowerCase3 = pm.N3(iqbVar.title).toLowerCase();
            if (lowerCase3.startsWith(str) || dd8.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = pm.N3(gd2.K(false, iqbVar)).toLowerCase();
            if (lowerCase4.startsWith(str) || dd8.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<sad> arrayList2 = iqbVar.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    sad sadVar2 = arrayList2.get(i2);
                    if (sadVar2.active && pm.N3(sadVar2.username).toLowerCase().startsWith(str)) {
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
            int i = tcb.W1;
            arrayList.addAll(gg7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                bm6 bm6Var = this.b;
                if (i2 >= bm6Var.m()) {
                    break;
                }
                long j = bm6Var.j(i2);
                if (!((Boolean) bm6Var.n(i2)).booleanValue()) {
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
        tcb tcbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(tcbVar.m1);
            hashMap.putAll(tcbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(tcbVar.C1);
        } else if (i == 1) {
            int i2 = tcb.W1;
            ArrayList C0 = tcbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = emg.f(i3, 1, ((s8d) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(tcbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(tcbVar.q1);
            hashMap.putAll(tcbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        hcb hcbVar = this.y;
        hcbVar.setText("");
        hcbVar.setVisibility(i == 0 ? 8 : 0);
        hcbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        rb9 rb9Var = this.f;
        if (i4 != 0) {
            rb9Var.B0(0);
        }
        rb9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -c50.d(150.0f, Math.min(pm.M(150.0f), this.y.O), 0);
        while (true) {
            rb9 rb9Var = this.f;
            if (i >= rb9Var.getChildCount()) {
                return f;
            }
            View childAt = rb9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lqb lqbVar;
        bf bfVar;
        if (i != ws7.V || (lqbVar = (lqb) objArr[0]) == null || (bfVar = this.K) == null || this.L != lqbVar.id) {
            return;
        }
        bfVar.b(350L);
        this.K = null;
        this.L = -1L;
        e(lqbVar.id, lqbVar.participants);
    }

    public final void e(long j, rsb rsbVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        boolean z = i == 1 || i == 2;
        tcb tcbVar = this.d0;
        if (rsbVar != null && rsbVar.participants != null) {
            for (int i3 = 0; i3 < rsbVar.participants.size(); i3++) {
                long j2 = rsbVar.participants.get(i3).user_id;
                int i4 = tcb.W1;
                s8d b2 = gg7.w1(tcbVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !iif.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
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
            int i5 = tcb.W1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tcbVar.K0, context);
            alertDialog$Builder.a.X = rf6.M0(2131743952, null);
            qp8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = tcb.W1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, tcbVar.K0, context2);
        alertDialog$Builder2.a.X = rf6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(rf6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new wt0((Object) this, j, (Object) arrayList, (byte) 10));
        qp8.z(null, 2131752532, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        tcb tcbVar = this.d0;
        k61 k61Var = this.x;
        int i2 = 0;
        k61 k61Var2 = this.w;
        if (i == 0) {
            k61Var2.setShowZero(false);
            k61Var2.setEnabled(true);
            k61Var2.c(0, z);
            if (tcbVar.E1) {
                k61Var2.i(rf6.M0(2131743968, null), z, true);
            } else if (tcbVar.S1) {
                k61Var2.i(rf6.M0(2131743968, null), z, true);
            } else {
                int i3 = tcbVar.B1;
                if (i3 == 1) {
                    k61Var2.i(rf6.M0(tcbVar.D1 ? 2131744033 : 2131743972, null), z, true);
                } else {
                    k61Var2.i(rf6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            k61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            k61Var2.setShowZero(false);
            k61Var2.setEnabled(true);
            k61Var2.i(rf6.M0(2131743967, null), z, true);
            k61Var2.c(arrayList.size(), z);
            k61Var.setVisibility(8);
            return;
        }
        lcb lcbVar = this.r;
        if (i == 3) {
            int size = tcb.I0(arrayList, this.d).size();
            tcbVar.s1 = size;
            k61Var2.i(rf6.M0(2131743968, null), z, true);
            k61Var2.setShowZero(false);
            lcbVar.a(size <= 0, z);
            k61Var2.c(size, z);
            k61Var2.setEnabled(size > 0);
            k61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            k61Var2.setShowZero(false);
            k61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                k61Var2.i(rf6.M0(2131743968, null), z, true);
                k61Var2.c(0, z);
            } else {
                k61Var2.i(rf6.M0(2131743973, null), z, true);
                k61Var2.c(arrayList.size(), z);
            }
            k61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            k61Var2.setShowZero(true);
            k61Var2.setEnabled(!arrayList.isEmpty());
            k61Var2.c(arrayList.size(), z);
            k61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = tcb.I0(tcbVar.m1, tcbVar.n1).size();
                tcbVar.o1 = size2;
                k61Var2.i(rf6.M0(2131743968, null), z, true);
                k61Var2.setShowZero(false);
                lcbVar.a(false, z);
                k61Var2.c(size2, z);
                k61Var2.setEnabled(true);
                k61Var.setVisibility(8);
                return;
            }
            return;
        }
        k61Var2.setShowZero(false);
        k61Var2.setEnabled(true);
        k61Var2.i(rf6.M0(2131743967, null), z, true);
        int i4 = tcb.W1;
        t8b S1 = gg7.w1(tcbVar.a).S1();
        if (!S1.O) {
            while (true) {
                bm6 bm6Var = this.b;
                if (i2 >= bm6Var.m()) {
                    break;
                }
                long j = bm6Var.j(i2);
                ((Boolean) bm6Var.n(i2)).getClass();
                S1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            k61Var2.c(arrayList.size(), z);
        }
        k61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        tcb tcbVar = this.d0;
        ArrayList arrayList2 = tcbVar.C1;
        HashMap hashMap = tcbVar.r1;
        ArrayList arrayList3 = tcbVar.q1;
        ArrayList arrayList4 = tcbVar.p1;
        HashMap hashMap2 = tcbVar.n1;
        ArrayList arrayList5 = tcbVar.m1;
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
        if (this.a == 3 && (tcbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    tcbVar.G1 = i2;
                }
            } else {
                this.V = tcbVar.G1;
                tcbVar.G1 = 3;
            }
        }
        HashSet I0 = tcb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            if (i3 >= arrayList.size()) {
                break;
            }
            dcb dcbVar = (dcb) arrayList.get(i3);
            if (dcbVar != null) {
                byte b = dcbVar.i;
                if (b > 0) {
                    dcbVar.k = tcbVar.G1 == b;
                    dcbVar.l = false;
                } else {
                    s8d s8dVar = dcbVar.g;
                    if (s8dVar != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(s8dVar.id));
                        dcbVar.k = contains;
                        dcbVar.l = !contains && I0.contains(Long.valueOf(dcbVar.g.id));
                    } else {
                        iqb iqbVar = dcbVar.h;
                        if (iqbVar != null) {
                            dcbVar.k = hashMap3.containsKey(Long.valueOf(iqbVar.id));
                            dcbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            rb9 rb9Var = this.f;
            if (i4 >= rb9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = rb9Var.getChildAt(i4);
            if ((childAt instanceof scb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                dcb dcbVar2 = (dcb) arrayList.get(U);
                scb scbVar = (scb) childAt;
                scbVar.c(dcbVar2.k || dcbVar2.l, z);
                iqb iqbVar2 = dcbVar2.h;
                if (iqbVar2 != null) {
                    scbVar.b(z, tcbVar.E0(iqbVar2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (dcbVar2.l && !dcbVar2.k) {
                        r8 = 0.5f;
                    }
                    scbVar.b(z, r8);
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
        jcb jcbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        s8d b2;
        iqb O0;
        int i;
        ArrayList arrayList2;
        int i2;
        iqb O02;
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
        qa5 qa5Var = this.H;
        tcb tcbVar = this.d0;
        if (i3 != 0) {
            b58 b58Var = this.I;
            if (i3 == 1) {
                b58Var.f(rf6.M0(2131743987, null));
                b58Var.e(true);
                ((ze0) b58Var.e).c(false, 0.0f);
                arrayList4.add(dcb.d());
                arrayList4.add(dcb.c());
                arrayList4.size();
                arrayList4.add(dcb.e());
                arrayList4.add(dcb.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                qa5Var.setText(rf6.M0(2131743988, null));
                i(z);
                this.J = true;
            } else if (i3 == 2) {
                b58Var.f(rf6.M0(2131743982, null));
                b58Var.e(true);
                ((ze0) b58Var.e).c(false, 0.0f);
                arrayList4.add(dcb.d());
                arrayList4.add(dcb.c());
                arrayList4.size();
                arrayList4.add(dcb.e());
                arrayList4.add(dcb.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                qa5Var.setText(rf6.M0(2131743983, null));
                i(z);
                this.J = true;
            } else if (i3 == 3) {
                b58Var.f(rf6.M0(2131743980, null));
                b58Var.e(true);
                ((ze0) b58Var.e).c(false, 0.0f);
                arrayList4.add(dcb.d());
                arrayList4.add(dcb.c());
                arrayList4.size();
                arrayList4.add(dcb.e());
                arrayList4.add(dcb.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                qa5Var.setText(rf6.M0(2131743981, null));
                i(z);
                this.J = true;
            } else if (i3 == 5) {
                b58Var.f(rf6.M0(2131743991, null));
                b58Var.e(tcbVar.H1);
                ((ze0) b58Var.e).c(false, 0.0f);
                arrayList4.add(dcb.d());
                arrayList4.add(dcb.c());
                arrayList4.size();
                arrayList4.add(dcb.e());
                arrayList4.add(dcb.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                qa5Var.setText(rf6.M0(2131743992, null));
                i(z);
                this.J = true;
            } else if (i3 == 6) {
                b58Var.f(rf6.M0(2131743989, null));
                b58Var.e(true);
                ((ze0) b58Var.e).c(false, 0.0f);
                arrayList4.add(dcb.d());
                arrayList4.add(dcb.c());
                arrayList4.size();
                arrayList4.add(dcb.e());
                arrayList4.add(dcb.f());
                M2 = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                qa5Var.setText(rf6.M0(2131743990, null));
                i(z);
                this.J = true;
            } else if (i3 == 4) {
                b58Var.f(rf6.M0(2131743984, null));
                b58Var.e(true);
                ((ze0) b58Var.e).c(false, 0.0f);
                arrayList4.add(dcb.d());
                arrayList4.add(dcb.c());
                arrayList4.size();
                arrayList4.add(dcb.e());
                arrayList4.add(dcb.f());
                M = pm.M(56.0f) + 0.0f + pm.M(150.0f) + pm.M(32.0f);
                qa5Var.setText(rf6.M0(2131743985, null));
                i(z);
                this.J = true;
                boolean isEmpty = TextUtils.isEmpty(this.M);
                if (this.a != 0) {
                    String lowerCase = pm.N3(this.M).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = tcb.W1;
                        arrayList = new ArrayList();
                        gg7 w1 = gg7.w1(tcbVar.a);
                        ArrayList arrayList5 = w1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            qub qubVar = (qub) arrayList5.get(i6);
                            if (w1.x(qubVar)) {
                                boolean D = nth.D(qubVar.id);
                                long j = qubVar.id;
                                if (D) {
                                    s8d b22 = w1.b2(Long.valueOf(j));
                                    if (b22 != null && !b22.bot && b22.id != 777000 && !iif.D(b22)) {
                                        arrayList.add(b22);
                                    }
                                } else if (nth.y(j) && (O02 = w1.O0(Long.valueOf(-qubVar.id))) != null && !gd2.c0(O02)) {
                                    arrayList.add(O02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = tcbVar.R1 && (i4 == 3 || i4 == 6);
                        gg7 w12 = gg7.w1(tcbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = w12.y;
                        ConcurrentHashMap concurrentHashMap = uv2.r(tcbVar.a).j0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (tcbVar.T1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                uv2.r(tcbVar.a).A(0L, false);
                            }
                            tcbVar.T1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            qub qubVar2 = (qub) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (nth.D(qubVar2.id)) {
                                s8d b23 = w12.b2(Long.valueOf(qubVar2.id));
                                if (b23 != null && !b23.bot && b23.id != 777000 && !iif.D(b23) && !b23.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(b23.id)) != null))) {
                                    hashMap.put(Long.valueOf(b23.id), Boolean.TRUE);
                                    arrayList6.add(b23);
                                }
                            } else if (z3 && nth.y(qubVar2.id) && (O0 = w12.O0(Long.valueOf(-qubVar2.id))) != null && !gd2.V(O0)) {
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
                                if (!hashMap.containsKey(l) && (b2 = w12.b2(l)) != null && !b2.bot && b2.id != 777000 && !iif.D(b2)) {
                                    arrayList6.add(b2);
                                    hashMap.put(Long.valueOf(b2.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet I0 = tcb.I0(arrayList8, hashMap2);
                    ArrayList arrayList9 = this.N;
                    if (z2) {
                        if (!z) {
                            arrayList9.clear();
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                TLObject tLObject = (TLObject) arrayList.get(i8);
                                if (tLObject instanceof s8d ? arrayList8.contains(Long.valueOf(((s8d) tLObject).id)) : tLObject instanceof iqb ? hashMap2.containsKey(Long.valueOf(((iqb) tLObject).id)) : false) {
                                    arrayList9.add(tLObject);
                                }
                            }
                        }
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < arrayList9.size()) {
                            TLObject tLObject2 = (TLObject) arrayList9.get(i9);
                            if (tLObject2 instanceof s8d) {
                                s8d s8dVar = (s8d) tLObject2;
                                boolean contains = arrayList8.contains(Long.valueOf(s8dVar.id));
                                int i11 = i9;
                                int i12 = i10;
                                dcb i13 = dcb.i(s8dVar, contains, !contains && I0.contains(Long.valueOf(s8dVar.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += pm.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof iqb) {
                                    iqb iqbVar = (iqb) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(iqbVar.id));
                                    i2 = i15;
                                    dcb dcbVar = new dcb(3, true);
                                    dcbVar.h = iqbVar;
                                    dcbVar.k = containsKey;
                                    int i17 = this.a;
                                    dcbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(dcbVar);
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
                            if (tLObject3 instanceof s8d) {
                                s8d s8dVar2 = (s8d) tLObject3;
                                boolean contains2 = arrayList8.contains(Long.valueOf(s8dVar2.id));
                                dcb i19 = dcb.i(s8dVar2, contains2, !contains2 && I0.contains(Long.valueOf(s8dVar2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += pm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof iqb) {
                                iqb iqbVar2 = (iqb) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(iqbVar2.id));
                                arrayList2 = arrayList8;
                                dcb dcbVar2 = new dcb(3, true);
                                dcbVar2.h = iqbVar2;
                                dcbVar2.k = containsKey2;
                                int i21 = this.a;
                                dcbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(dcbVar2);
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
                            arrayList4.add(new dcb(5, false));
                            f += pm.M(150.0f);
                        }
                        rb9 rb9Var = this.f;
                        float measuredHeight = (rb9Var != null ? ((rb9Var.getMeasuredHeight() - rb9Var.getPaddingTop()) - rb9Var.getPaddingBottom()) + (tcbVar.d ? this.a0 : 0) : ((pm.q.y - pm.M(56.0f)) - pm.n) - pm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            dcb dcbVar3 = new dcb(-1, false);
                            dcbVar3.p = (int) measuredHeight;
                            arrayList4.add(dcbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                jcbVar = this.n;
                if (jcbVar != null) {
                    if (!z || tcbVar.G1 == 0) {
                        jcbVar.f();
                    } else {
                        jcbVar.E(arrayList3, arrayList4);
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
            jcbVar = this.n;
            if (jcbVar != null) {
            }
            this.e.invalidate();
        }
        this.J = false;
        qa5Var.setVisibility(8);
        int i22 = tcb.W1;
        int i23 = tcbVar.a;
        ArrayList arrayList10 = tcbVar.q1;
        ArrayList arrayList11 = tcbVar.m1;
        HashSet hashSet = tcbVar.t1;
        ArrayList arrayList12 = tcbVar.p1;
        ArrayList arrayList13 = gg7.w1(i23).S1().T;
        dcb dcbVar4 = new dcb(-1, false);
        dcbVar4.o = 24;
        arrayList4.add(dcbVar4);
        if (tcbVar.E1) {
            String M0 = rf6.M0(2131748425, null);
            dcb dcbVar5 = new dcb(11, false);
            dcbVar5.e = M0;
            arrayList4.add(dcbVar5);
            dcbVar4.o = pm.M(72.0f) + dcbVar4.o;
        } else if (tcbVar.y1 && (tcbVar.S1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M02 = tcbVar.S1 ? rf6.M0(2131743986, null) : rf6.M0(tcbVar.D1 ? 2131744034 : 2131743975, null);
            if (tcbVar.D1) {
                G = rf6.M0(2131744035, null);
            } else {
                int i24 = tcbVar.J1;
                G = i24 != Integer.MAX_VALUE ? rf6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : rf6.M0(2131743978, null);
            }
            dcb dcbVar6 = new dcb(4, false);
            dcbVar6.e = M02;
            dcbVar6.f = G;
            arrayList4.add(dcbVar6);
            dcbVar4.o = pm.M(72.0f) + dcbVar4.o;
        } else {
            String M03 = rf6.M0(tcbVar.D1 ? 2131744032 : 2131743932, null);
            dcb dcbVar7 = new dcb(8, false);
            dcbVar7.e = M03;
            arrayList4.add(dcbVar7);
            dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
            h4c h4cVar = tcbVar.l1;
            if (h4cVar == null || (h4cVar instanceof q4c)) {
                dcb i25 = dcb.i(zhf.h(tcbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                dcbVar4.o = pm.M(62.0f) + dcbVar4.o;
            } else if (h4cVar instanceof r4c) {
                dcb i26 = dcb.i(gg7.w1(tcbVar.a).b2(Long.valueOf(tcbVar.l1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                dcbVar4.o = pm.M(62.0f) + dcbVar4.o;
            } else {
                if (h4cVar instanceof j4c) {
                    iqb O03 = gg7.w1(tcbVar.a).O0(Long.valueOf(tcbVar.l1.channel_id));
                    dcb dcbVar8 = new dcb(3, true);
                    dcbVar8.h = O03;
                    dcbVar8.k = false;
                    dcbVar8.n = true;
                    arrayList4.add(dcbVar8);
                    z5 = gd2.V(O03);
                    dcbVar4.o = pm.M(104.0f) + dcbVar4.o;
                    z4 = false;
                } else if (h4cVar instanceof n4c) {
                    iqb O04 = gg7.w1(tcbVar.a).O0(Long.valueOf(tcbVar.l1.chat_id));
                    dcb dcbVar9 = new dcb(3, true);
                    dcbVar9.h = O04;
                    dcbVar9.k = false;
                    dcbVar9.n = true;
                    arrayList4.add(dcbVar9);
                    dcbVar4.o = pm.M(104.0f) + dcbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                dcb g = dcb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                dcbVar4.o = pm.M(12.0f) + dcbVar4.o;
                if (z4) {
                    String M04 = rf6.M0(tcbVar.D1 ? 2131744031 : 2131743927, null);
                    dcb dcbVar10 = new dcb(8, false);
                    dcbVar10.e = M04;
                    arrayList4.add(dcbVar10);
                    dcbVar4.o = pm.M(40.0f) + dcbVar4.o;
                }
                if (z4 || tcbVar.E1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    dcb h = dcb.h(4, tcbVar.o1, tcbVar.G1 == 4);
                    arrayList4.add(h);
                    dcbVar4.o = pm.M(56.0f) + dcbVar4.o;
                    if (tcbVar.o1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = tcbVar.n1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = gg7.w1(tcbVar.a).b2((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = gg7.w1(tcbVar.a).b2((Long) arrayList11.get(0));
                        }
                    }
                    dcb h2 = dcb.h(2, arrayList12.size(), tcbVar.G1 == 2);
                    arrayList4.add(h2);
                    dcbVar4.o = pm.M(56.0f) + dcbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = gg7.w1(tcbVar.a).b2((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = tcbVar.C0();
                    dcb h3 = dcb.h(1, C0.size(), tcbVar.G1 == 1);
                    arrayList4.add(h3);
                    dcbVar4.o = pm.M(56.0f) + dcbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof s8d)) {
                        h3.g = (s8d) C0.get(0);
                    }
                    dcb h4 = dcb.h(3, tcbVar.s1, tcbVar.G1 == 3);
                    arrayList4.add(h4);
                    dcbVar4.o = pm.M(56.0f) + dcbVar4.o;
                    if (tcbVar.s1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = tcbVar.r1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = gg7.w1(tcbVar.a).b2((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = gg7.w1(tcbVar.a).b2((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = gg7.w1(tcbVar.a).S1().N;
                    boolean z12 = tcbVar.D1;
                    arrayList4.add(dcb.g(pm.S2(i27 <= 0 ? rf6.M0(z12 ? 2131744042 : 2131744134, null) : rf6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), ave.Rc, 0, new ecb(this, (byte) 3), tcbVar.K0)));
                    dcbVar4.o = pm.M(80.0f) + dcbVar4.o;
                }
                if (!tcbVar.S1) {
                    if (tcbVar.D1 && !tcbVar.E1) {
                        if (tcbVar.z1) {
                            arrayList4.add(dcb.b(rf6.M0(2131748433, null), "", 5));
                            dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                            arrayList4.add(dcb.b(rf6.M0(2131748439, null), "", 6));
                            dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                            arrayList4.add(dcb.g(null));
                            dcbVar4.o = pm.M(12.0f) + dcbVar4.o;
                        } else {
                            arrayList4.add(dcb.b(rf6.M0(2131748438, null), "", 5));
                            dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                            arrayList4.add(dcb.g(rf6.M0(2131748437, null)));
                            dcbVar4.o = pm.M(30.0f) + dcbVar4.o;
                        }
                    }
                    if (tcbVar.D1) {
                        String M05 = rf6.M0(2131744044, null);
                        boolean z13 = tcbVar.u1;
                        dcb dcbVar11 = new dcb(7, false);
                        dcbVar11.c = (byte) 2;
                        dcbVar11.e = M05;
                        dcbVar11.k = z13;
                        arrayList4.add(dcbVar11);
                        dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                    }
                    if (!tcbVar.E1) {
                        String M06 = rf6.M0(2131744147, null);
                        boolean z14 = tcbVar.v1;
                        dcb dcbVar12 = new dcb(7, false);
                        dcbVar12.c = (byte) 0;
                        dcbVar12.e = M06;
                        dcbVar12.k = z14;
                        arrayList4.add(dcbVar12);
                        dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                    }
                    if (!tcbVar.D1 && !tcbVar.E1) {
                        String M07 = rf6.M0(z4 ? 2131744072 : z5 ? 2131744071 : 2131744066, null);
                        boolean z15 = tcbVar.w1;
                        dcb dcbVar13 = new dcb(7, false);
                        dcbVar13.c = (byte) 1;
                        dcbVar13.e = M07;
                        dcbVar13.k = z15;
                        arrayList4.add(dcbVar13);
                        dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                    }
                }
                z6 = tcbVar.D1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || tcbVar.E1) {
                    arrayList4.add(dcb.g(null));
                    dcbVar4.o = pm.M(12.0f) + dcbVar4.o;
                } else if (!tcbVar.S1 && tcbVar.x1 && tcbVar.V1 != null) {
                    if (z6) {
                        G3 = rf6.M0(z4 ? 2131744037 : z5 ? 2131744039 : 2131744038, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = tcbVar.J1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = rf6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(dcb.g(G3));
                    dcbVar4.o = pm.M(f2) + dcbVar4.o;
                }
                if (tcbVar.w1 || tcbVar.D1 || tcbVar.E1) {
                    z7 = z5;
                } else {
                    h4c h4cVar2 = tcbVar.l1;
                    long m = h4cVar2 != null ? nth.m(h4cVar2) : zhf.h(tcbVar.a).e();
                    gg7.w1(tcbVar.a).S1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(rf6.M0(2131744204, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                m8b b = gg7.w1(tcbVar.a).S1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(rf6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(dcb.b(rf6.M0(2131744226, null), sb, 1));
                    dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                }
                if (!tcbVar.S1 && ((!tcbVar.x1 || tcbVar.V1 == null) && !(z8 = tcbVar.D1) && !tcbVar.E1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = tcbVar.J1;
                        G2 = rf6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = rf6.M0(z4 ? 2131744037 : z7 ? 2131744039 : 2131744038, null);
                    }
                    arrayList4.add(dcb.g(G2));
                    dcbVar4.o = pm.M(f2) + dcbVar4.o;
                }
                if (tcbVar.w1 && tcbVar.x1 && tcbVar.V1 != null) {
                    String M08 = rf6.M0(2131744090, null);
                    BitmapDrawable bitmapDrawable = tcbVar.U1;
                    dcb dcbVar14 = new dcb(9, false);
                    dcbVar14.e = M08;
                    dcbVar14.d = bitmapDrawable;
                    dcbVar14.q = (byte) 0;
                    arrayList4.add(dcbVar14);
                    dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                    arrayList4.add(dcb.g(rf6.M0(2131744089, null)));
                    dcbVar4.o = pm.M(72.0f) + dcbVar4.o;
                }
                if (tcbVar.E1) {
                    arrayList4.add(dcb.b(rf6.M0(2131748433, null), "", 5));
                    dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                    arrayList4.add(dcb.g(null));
                    dcbVar4.o = pm.M(52.0f) + dcbVar4.o;
                }
                if (tcbVar.D1 && tcbVar.u1) {
                    String M09 = rf6.M0(2131748442, null);
                    dcb dcbVar15 = new dcb(8, false);
                    dcbVar15.e = M09;
                    arrayList4.add(dcbVar15);
                    dcbVar4.o = pm.M(40.0f) + dcbVar4.o;
                    dcb dcbVar16 = new dcb(10, false);
                    dcbVar16.q = (byte) 8;
                    arrayList4.add(dcbVar16);
                    dcbVar4.o = pm.M(75.0f) + dcbVar4.o;
                    arrayList4.add(dcb.g(rf6.M0(2131748440, null)));
                    dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            dcb g2 = dcb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            dcbVar4.o = pm.M(12.0f) + dcbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!tcbVar.S1) {
            }
            z6 = tcbVar.D1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(dcb.g(null));
            dcbVar4.o = pm.M(12.0f) + dcbVar4.o;
            if (tcbVar.w1) {
            }
            z7 = z5;
            if (!tcbVar.S1) {
                if (z8) {
                }
                arrayList4.add(dcb.g(G2));
                dcbVar4.o = pm.M(f2) + dcbVar4.o;
            }
            if (tcbVar.w1) {
                String M082 = rf6.M0(2131744090, null);
                BitmapDrawable bitmapDrawable2 = tcbVar.U1;
                dcb dcbVar142 = new dcb(9, false);
                dcbVar142.e = M082;
                dcbVar142.d = bitmapDrawable2;
                dcbVar142.q = (byte) 0;
                arrayList4.add(dcbVar142);
                dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
                arrayList4.add(dcb.g(rf6.M0(2131744089, null)));
                dcbVar4.o = pm.M(72.0f) + dcbVar4.o;
            }
            if (tcbVar.E1) {
            }
            if (tcbVar.D1) {
                String M092 = rf6.M0(2131748442, null);
                dcb dcbVar152 = new dcb(8, false);
                dcbVar152.e = M092;
                arrayList4.add(dcbVar152);
                dcbVar4.o = pm.M(40.0f) + dcbVar4.o;
                dcb dcbVar162 = new dcb(10, false);
                dcbVar162.q = (byte) 8;
                arrayList4.add(dcbVar162);
                dcbVar4.o = pm.M(75.0f) + dcbVar4.o;
                arrayList4.add(dcb.g(rf6.M0(2131748440, null)));
                dcbVar4.o = pm.M(50.0f) + dcbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!tcbVar.S1) {
        }
        z6 = tcbVar.D1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(dcb.g(null));
        dcbVar4.o = pm.M(12.0f) + dcbVar4.o;
        if (tcbVar.w1) {
        }
        z7 = z5;
        if (!tcbVar.S1) {
        }
        if (tcbVar.w1) {
        }
        if (tcbVar.E1) {
        }
        if (tcbVar.D1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.M);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        jcbVar = this.n;
        if (jcbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        qa5 qa5Var = this.H;
        if (qa5Var == null) {
            return;
        }
        byte b = 0;
        if (tcb.I0(this.c, this.d).size() > 0) {
            qa5Var.a(rf6.M0(2131743043, null), new gcb(this, b));
            return;
        }
        if (z) {
            qa5Var.setRightText(null);
            return;
        }
        ek ekVar = qa5Var.b;
        ekVar.c(null, false, true);
        ekVar.setOnClickListener(null);
        ekVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        hcb hcbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet I0 = tcb.I0(this.c, this.d);
        int i = this.a;
        tcb tcbVar = this.d0;
        if (i == 3) {
            tcbVar.s1 = I0.size();
        } else if (i == 4) {
            tcbVar.o1 = I0.size();
        }
        gg7 w1 = gg7.w1(tcbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            hcbVar = this.y;
            ArrayList arrayList4 = hcbVar.e;
            arrayList = hcbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            sg5 sg5Var = (sg5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(sg5Var.getUid()))) {
                arrayList2.add(sg5Var);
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
                        sg5 sg5Var2 = new sg5(getContext(), b2, null, true, tcbVar.K0);
                        sg5Var2.setOnClickListener(this);
                        arrayList3.add(sg5Var2);
                    }
                } else if (((sg5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        x6a x6aVar = hcbVar.d;
        ArrayList arrayList5 = x6aVar.e;
        ArrayList arrayList6 = x6aVar.d;
        ArrayList arrayList7 = x6aVar.f;
        qcb qcbVar = (qcb) x6aVar.n;
        qcbVar.L = true;
        ArrayList arrayList8 = qcbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = x6aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((sg5) arrayList2.get(i4)).setOnClickListener(null);
        }
        x6aVar.c();
        if (z) {
            x6aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            x6aVar.b = animatorSet;
            animatorSet.addListener(new pcb(x6aVar, arrayList2, objArr == true ? 1 : 0));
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
                sg5 sg5Var3 = (sg5) arrayList2.get(i5);
                arrayList5.add(sg5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var3, (Property<sg5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var3, (Property<sg5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var3, (Property<sg5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                sg5 sg5Var4 = (sg5) arrayList3.get(i6);
                arrayList6.add(sg5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var4, (Property<sg5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var4, (Property<sg5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var4, (Property<sg5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                x6aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            x6aVar.b = null;
            x6aVar.c = false;
            qcbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            x6aVar.addView((View) arrayList3.get(i8));
        }
        x6aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        hcb hcbVar = this.y;
        if (z || this.b0 || getTranslationX() != 0.0f) {
            this.R = false;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            hcbVar.setTranslationY(c);
        } else if (!this.R || Math.abs(this.S - c) > 1.0f) {
            this.R = true;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            float translationY = hcbVar.getTranslationY();
            this.S = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new fbb(this, (byte) 2));
            this.T.addListener(new msa(this, (byte) 10));
            this.T.setInterpolator(new LinearInterpolator());
            this.T.setDuration(180L);
            this.T.start();
        }
        boolean z3 = this.J;
        b58 b58Var = this.I;
        if (!z3) {
            b58Var.setVisibility(8);
            return;
        }
        b58Var.setVisibility(0);
        float f = -b58Var.getHeight();
        int i = 0;
        while (true) {
            rb9 rb9Var = this.f;
            if (i >= rb9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = rb9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.U != z2) {
            this.U = z2;
            ((ze0) b58Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        b58Var.setTranslationY(Math.max(pm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = tcb.W1;
        ws7.f(this.d0.a).b(this, ws7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        hcb hcbVar = this.y;
        if (!hcbVar.e.contains(view)) {
            return;
        }
        sg5 sg5Var = (sg5) view;
        if (!sg5Var.H) {
            sg5 sg5Var2 = hcbVar.f;
            if (sg5Var2 != null) {
                sg5Var2.a();
                hcbVar.f = null;
            }
            hcbVar.f = sg5Var;
            sg5Var.b();
            return;
        }
        hcbVar.f = null;
        x6a x6aVar = hcbVar.d;
        qcb qcbVar = (qcb) x6aVar.n;
        qcbVar.L = true;
        qcbVar.e.remove(sg5Var);
        sg5Var.setOnClickListener(null);
        x6aVar.c();
        x6aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        x6aVar.b = animatorSet;
        animatorSet.addListener(new j68((Object) x6aVar, (Object) sg5Var, (byte) 21));
        ArrayList arrayList = x6aVar.h;
        arrayList.clear();
        arrayList.add(sg5Var);
        ArrayList arrayList2 = x6aVar.d;
        arrayList2.clear();
        x6aVar.e.clear();
        arrayList2.add(sg5Var);
        ArrayList arrayList3 = x6aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.ALPHA, 1.0f, 0.0f));
        x6aVar.requestLayout();
        long uid = sg5Var.getUid();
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
        int i = tcb.W1;
        ws7.f(this.d0.a).n(this, ws7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = tcb.W1;
        tcb tcbVar = this.d0;
        int i4 = tcbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, pm.m + (this.a == 0 ? 0 : pm.M(56.0f)), 0, 0);
        boolean z = this.c0;
        boolean z2 = tcbVar.d;
        lcb lcbVar = this.r;
        rb9 rb9Var = this.f;
        if (z != z2) {
            float c = c();
            if (tcbVar.d && c + Math.min(pm.M(150.0f), this.y.O) > rb9Var.getPaddingTop()) {
                n86 n86Var = new n86(getContext(), 2, 0.7f);
                n86Var.a = 1;
                n86Var.p = -pm.M(56.0f);
                this.h.v0(n86Var);
            }
            int i5 = this.a;
            boolean z3 = tcbVar.d;
            View view = this.s;
            if (i5 == 0) {
                lcbVar.setTranslationY(z3 ? this.a0 : 0.0f);
                view.setTranslationY(tcbVar.d ? this.a0 : 0.0f);
            } else {
                int i6 = this.a0;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = lcbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    lcbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                lcbVar.d = ofFloat;
                ofFloat.addUpdateListener(new kcb(lcbVar, (byte) 1));
                lcbVar.d.addListener(new msa(lcbVar, (byte) 11));
                lcbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = lcbVar.d;
                t43 t43Var = kb.w;
                valueAnimator2.setInterpolator(t43Var);
                lcbVar.d.start();
                view.setTranslationY(tcbVar.d ? this.a0 : -r5);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(t43Var).withEndAction(new ecb(this, b)).start();
            }
            this.c0 = tcbVar.d;
        }
        rb9Var.setPadding(0, 0, 0, lcbVar.getMeasuredHeight());
    }
}
