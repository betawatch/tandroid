// default package

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q6a extends sz0 {
    public final k61 R1;
    public final p6a S1;
    public final qa5 T1;
    public final t6a U1;
    public final Paint V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final HashSet Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final HashMap c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final LinkedHashMap f2;
    public final un g2;
    public String h2;
    public j6a i2;
    public int j2;
    public final iqb k2;
    public byte l2;
    public ro0 m2;
    public int n2;
    public f17 o2;
    public final o6a p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6a(e eVar, long j) {
        super(eVar, false);
        byte b = 0;
        this.V1 = new Paint(1);
        this.W1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        this.Y1 = new HashSet();
        this.Z1 = new HashSet();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new HashMap();
        this.d2 = new ArrayList();
        this.e2 = new ArrayList();
        this.f2 = new LinkedHashMap();
        this.j2 = pm.M(134.0f);
        this.p2 = new o6a(this, b);
        this.v0 = 0;
        this.k2 = gg7.w1(this.a).O0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        t43 t43Var = t43.h;
        this.g2 = new un(viewGroup, 0L, 350L, t43Var);
        t6a t6aVar = new t6a(getContext(), this.K0);
        this.U1 = t6aVar;
        t6aVar.setOnCloseClickListener(new k6a(this, (byte) 7));
        t6aVar.setText(E0());
        t6aVar.setCloseImageVisible(true);
        t6aVar.f.c(false, 0.0f);
        p6a p6aVar = new p6a(this, getContext(), this.K0);
        this.S1 = p6aVar;
        int i = ave.b5;
        bwe.h(i, this.K0, p6aVar);
        p6aVar.setOnSearchTextChange(new m6a(this, b));
        this.T1 = new qa5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(t6aVar, g2i.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(p6aVar, g2i.f(-2.0f, -1, 55, i3, 0, i3, 0));
        os0 os0Var = new os0(getContext(), this.K0, (rb9) null);
        os0Var.setClickable(true);
        os0Var.setOrientation(1);
        os0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        bwe.h(i, this.K0, os0Var);
        k61 k61Var = new k61(this.K0, getContext(), true);
        this.R1 = k61Var;
        k61Var.setOnClickListener(new l6a(this, (byte) 1));
        os0Var.addView(k61Var, g2i.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(os0Var, g2i.f(-2.0f, -1, 87, i4, 0, i4, 0));
        j6a j6aVar = this.i2;
        rb9 rb9Var = this.m1;
        j6aVar.n = arrayList;
        j6aVar.f = rb9Var;
        int i5 = this.v0;
        rb9Var.setPadding(i5, 0, i5, pm.M(60.0f));
        this.m1.l(new q87(this, (byte) 26));
        this.m1.setOnItemClickListener(new uv9(this, (byte) 6));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43Var);
        ad3Var.C = false;
        ad3Var.m = false;
        this.m1.setItemAnimator(ad3Var);
        this.m1.i(new ys(this, (byte) 14));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(qjd qjdVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!qp8.B(qjdVar)) {
            return false;
        }
        String lowerCase = pm.N3(qjdVar.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || dd8.t(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = pm.N3(qjdVar.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || dd8.t(" ", str, lowerCase2);
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        j6a j6aVar = new j6a(this.K0, getContext(), true);
        this.i2 = j6aVar;
        return j6aVar;
    }

    @Override // sy0
    public final void C() {
        super.C();
        pm.r(this.p2);
    }

    @Override // sz0
    public final CharSequence E0() {
        byte b = this.l2;
        return b != 1 ? b != 2 ? b != 3 ? "" : rf6.M0(2131753243, null) : rf6.M0(2131753558, null) : rf6.M0(2131749369, null);
    }

    @Override // sz0
    public final void I0(Canvas canvas, int i) {
        this.n2 = i;
        float f = pm.m;
        t6a t6aVar = this.U1;
        t6aVar.setTranslationY(Math.max(i, (((t6aVar.getMeasuredHeight() - pm.m) - pm.M(40.0f)) / 2.0f) + f));
        float translationY = t6aVar.getTranslationY() + t6aVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((r2.getMeasuredHeight() + t6aVar.getMeasuredHeight()) - pm.M(16.0f));
        int u0 = ave.u0(ave.b5, this.K0);
        Paint paint = this.V1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        boolean z = max < pm.m;
        un unVar = this.g2;
        int Y1 = pm.Y1(unVar.e(z), max, 0);
        RectF rectF = pm.P;
        rectF.set(this.v0, Y1, this.b.getWidth() - this.v0, pm.M(14.0f) + this.b.getHeight());
        float M = (1.0f - unVar.c) * pm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.S1.setText("");
        pm.r(this.p2);
        ArrayList arrayList = this.a2;
        arrayList.clear();
        arrayList.addAll(fp0.f(this.k2.id));
        e1(false, false);
        e1(true, true);
    }

    public final /* synthetic */ void V0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.c2;
            hashMap.putAll(map);
            this.d2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new vy2(this, (byte) 1));
        }
        if (this.l2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    @Override // sy0
    public final void W(Configuration configuration) {
        d1(false, true);
    }

    public final void W0(int i, String str, boolean z) {
        byte b = 2;
        iqb iqbVar = this.k2;
        byte b2 = 1;
        if (i == 1) {
            long j = iqbVar.id;
            n6a n6aVar = new n6a(this, z, (byte) 0);
            gg7 w1 = gg7.w1(zhf.w0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
            w2e w2eVar = new w2e();
            w2eVar.channel = w1.j1(j);
            cqb dqbVar = str == null ? new dqb((byte) 3) : new hqb();
            w2eVar.filter = dqbVar;
            if (str == null) {
                str = "";
            }
            dqbVar.q = str;
            w2eVar.offset = 0;
            w2eVar.limit = 50;
            connectionsManager.sendRequest(w2eVar, new ym(w1, n6aVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            n6a n6aVar2 = new n6a(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(zhf.w0);
            t6e t6eVar = new t6e();
            t6eVar.lang_code = rf6.D0().B != null ? rf6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(t6eVar, new hg(n6aVar2, (byte) 4));
            return;
        }
        long j2 = iqbVar.id;
        m6a m6aVar = new m6a(this, b2);
        gg7 w12 = gg7.w1(zhf.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(zhf.w0);
        o5e o5eVar = new o5e();
        o5eVar.q = str;
        o5eVar.limit = 50;
        connectionsManager3.sendRequest(o5eVar, new ec7((Object) w12, j2, (Object) m6aVar, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0(int i, ArrayList arrayList) {
        this.l2 = i;
        this.h2 = null;
        HashSet hashSet = this.Z1;
        hashSet.clear();
        HashSet hashSet2 = this.Y1;
        hashSet2.clear();
        ArrayList arrayList2 = this.a2;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.f2;
        linkedHashMap.clear();
        if (i == 1) {
            arrayList2.addAll(this.b2);
        } else if (i == 2) {
            arrayList2.addAll(fp0.f(this.k2.id));
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                long j = tLObject instanceof n4c ? -((n4c) tLObject).chat_id : 0L;
                if (tLObject instanceof j4c) {
                    j = -((j4c) tLObject).channel_id;
                }
                if (tLObject instanceof iqb) {
                    j = -((iqb) tLObject).id;
                }
                if (tLObject instanceof s8d) {
                    j = ((s8d) tLObject).id;
                }
                if (tLObject instanceof qjd) {
                    j = ((qjd) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        p6a p6aVar = this.S1;
        p6aVar.setText("");
        p6aVar.d.b(false);
        p6aVar.b(false, hashSet2, new k6a(this, (byte) 5), this.e2);
        f1();
        e1(false, true);
        this.U1.setText(E0());
        c1(false);
        a1(false);
    }

    public final void Z0(boolean z) {
        HashSet hashSet = this.Y1;
        if (hashSet.size() != 0 || z) {
            byte b = this.l2;
            LinkedHashMap linkedHashMap = this.f2;
            if (b == 1) {
                ArrayList arrayList = new ArrayList();
                for (TLObject tLObject : linkedHashMap.values()) {
                    if (tLObject instanceof s8d) {
                        s8d s8dVar = (s8d) tLObject;
                        if (hashSet.contains(Long.valueOf(s8dVar.id))) {
                            arrayList.add(s8dVar);
                        }
                    }
                }
                f17 f17Var = this.o2;
                if (f17Var != null) {
                    ((uo0) f17Var.d).k1.C(0);
                    rp0 rp0Var = (rp0) f17Var.b;
                    ArrayList arrayList2 = rp0Var.X1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = gp0.w;
                        rp0Var.c2 = 0;
                    } else {
                        int i2 = gp0.w;
                        rp0Var.c2 = 1;
                    }
                    rp0Var.h2 = 0;
                    rp0Var.b1(false, true);
                    rp0Var.a1(true);
                    rp0Var.S0();
                    return;
                }
                return;
            }
            if (b == 2) {
                ArrayList arrayList3 = new ArrayList();
                for (TLObject tLObject2 : linkedHashMap.values()) {
                    if (tLObject2 instanceof iqb) {
                        iqb iqbVar = (iqb) tLObject2;
                        if (hashSet.contains(Long.valueOf(-iqbVar.id))) {
                            arrayList3.add(iqbVar);
                        }
                    }
                }
                f17 f17Var2 = this.o2;
                if (f17Var2 != null) {
                    uo0 uo0Var = (uo0) f17Var2.d;
                    uo0Var.k1.C(0);
                    rp0 rp0Var2 = (rp0) f17Var2.b;
                    boolean z2 = !uo0Var.d;
                    ArrayList arrayList4 = rp0Var2.W1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    rp0Var2.b1(z2, true);
                    return;
                }
                return;
            }
            if (b == 3) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = this.e2;
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList6.get(i3);
                    i3++;
                    qjd qjdVar = (qjd) obj;
                    if (hashSet.contains(Long.valueOf(qjdVar.default_name.hashCode()))) {
                        arrayList5.add(qjdVar);
                    }
                }
                f17 f17Var3 = this.o2;
                if (f17Var3 != null) {
                    ((uo0) f17Var3.d).k1.C(0);
                    rp0 rp0Var3 = (rp0) f17Var3.b;
                    ArrayList arrayList7 = rp0Var3.Y1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    rp0Var3.b1(false, true);
                }
            }
        }
    }

    public final void a1(boolean z) {
        rb9 rb9Var = this.m1;
        if (!z) {
            rb9Var.B0(0);
            return;
        }
        n86 n86Var = new n86(getContext(), 2, 0.6f);
        n86Var.a = 1;
        n86Var.p = pm.M(38.0f);
        rb9Var.getLayoutManager().v0(n86Var);
    }

    public final void b1() {
        byte b = this.l2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : rf6.G((int) fp0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : rf6.G((int) fp0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : rf6.M0(2131753227, null);
        f17 f17Var = this.o2;
        if (f17Var != null) {
            new j41(((uo0) f17Var.d).c, (wue) f17Var.c).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void c1(boolean z) {
        k61 k61Var = this.R1;
        k61Var.setShowZero(false);
        byte b = this.l2;
        k61Var.i(b != 1 ? (b == 2 || b == 3) ? rf6.M0(2131745475, null) : "" : rf6.M0(2131753244, null), z, true);
        HashSet hashSet = this.Y1;
        k61Var.c(hashSet.size(), z);
        k61Var.setEnabled(hashSet.size() > 0);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        j6a j6aVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = rf6.M0(2131749211, null);
            i6a i6aVar = new i6a(9, false);
            i6aVar.h = (byte) 1;
            i6aVar.i = R.drawable.menu_random;
            i6aVar.f = M0;
            arrayList2.add(i6aVar);
        }
        i6a i6aVar2 = new i6a(10, false);
        qa5 qa5Var = this.T1;
        i6aVar2.p = qa5Var;
        arrayList2.add(i6aVar2);
        byte b = this.l2;
        HashSet hashSet = this.Y1;
        if (b == 3) {
            ArrayList arrayList3 = this.d2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (qjd qjdVar : (List) this.c2.get(str)) {
                    if (TextUtils.isEmpty(this.h2) || X0(qjdVar, pm.N3(this.h2).toLowerCase())) {
                        i += pm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(qjdVar.default_name.hashCode()));
                        i6a i6aVar3 = new i6a(6, true);
                        i6aVar3.e = qjdVar;
                        i6aVar3.j = contains;
                        arrayList4.add(i6aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = pm.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    i6a i6aVar4 = new i6a(7, false);
                    i6aVar4.f = upperCase;
                    arrayList2.add(i6aVar4);
                    arrayList2.addAll(arrayList4);
                    i = M;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.a2;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            h4c h4cVar = (h4c) obj2;
            i += pm.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(nth.m(h4cVar)));
            i6a i6aVar5 = new i6a(3, true);
            i6aVar5.d = h4cVar;
            i6aVar5.c = null;
            i6aVar5.j = contains2;
            arrayList2.add(i6aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new i6a(5, false));
            i += pm.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (pm.q.y * 0.6f)) - i);
        i6a i6aVar6 = new i6a(-1, false);
        i6aVar6.k = max;
        arrayList2.add(i6aVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            qa5Var.a(rf6.M0(2131743043, null), new l6a(this, b2));
        } else if (z) {
            qa5Var.setRightText(null);
        } else {
            ek ekVar = qa5Var.b;
            ekVar.c(null, false, true);
            ekVar.setOnClickListener(null);
            ekVar.setVisibility(0);
        }
        if (!z2 || (j6aVar = this.i2) == null) {
            return;
        }
        if (z) {
            j6aVar.E(arrayList, arrayList2);
        } else {
            j6aVar.f();
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        ro0 ro0Var = this.m2;
        if (ro0Var != null) {
            ro0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i >= rb9Var.getChildCount()) {
                c1(z);
                return;
            }
            View childAt = rb9Var.getChildAt(i);
            if (childAt instanceof b7a) {
                int U = RecyclerView.U(childAt) - 1;
                if (U >= 0) {
                    ArrayList arrayList = this.X1;
                    if (U < arrayList.size()) {
                        i6a i6aVar = (i6a) arrayList.get(U);
                        b7a b7aVar = (b7a) childAt;
                        b7aVar.c(i6aVar.j, z);
                        b7aVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof s6a) {
                ((s6a) childAt).c(this.Y1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    public final void f1() {
        String H;
        byte b = this.l2;
        qa5 qa5Var = this.T1;
        if (b == 1) {
            iqb iqbVar = this.k2;
            H = rf6.H(',', gd2.V(iqbVar) ? "Subscribers" : "Members", Math.max(0, this.i2.F(iqbVar) - 1));
            qa5Var.setLayerHeight(32);
        } else if (b == 2) {
            H = rf6.G((int) fp0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            qa5Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = rf6.G((int) fp0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            qa5Var.setLayerHeight(1);
        }
        qa5Var.setText(H);
    }
}
