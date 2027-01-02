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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e2a extends nz0 {
    public final e61 R1;
    public final d2a S1;
    public final u85 T1;
    public final h2a U1;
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
    public y1a i2;
    public int j2;
    public final jlb k2;
    public byte l2;
    public oo0 m2;
    public int n2;
    public yy6 o2;
    public final wq9 p2;

    public e2a(e eVar, long j) {
        super(eVar, false);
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
        this.p2 = new wq9(this, (byte) 3);
        this.v0 = 0;
        this.k2 = rd7.w1(this.a).O0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        q33 q33Var = q33.h;
        this.g2 = new un(viewGroup, 0L, 350L, q33Var);
        h2a h2aVar = new h2a(getContext(), this.K0);
        this.U1 = h2aVar;
        h2aVar.setOnCloseClickListener(new z1a(this, (byte) 7));
        h2aVar.setText(F0());
        h2aVar.setCloseImageVisible(true);
        h2aVar.f.c(false, 0.0f);
        d2a d2aVar = new d2a(this, getContext(), this.K0);
        this.S1 = d2aVar;
        int i = eve.b5;
        fwe.h(i, this.K0, d2aVar);
        d2aVar.setOnSearchTextChange(new b2a(this, (byte) 0));
        this.T1 = new u85(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(h2aVar, f2i.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(d2aVar, f2i.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ls0 ls0Var = new ls0(getContext(), this.K0, (a89) null);
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        fwe.h(i, this.K0, ls0Var);
        e61 e61Var = new e61(this.K0, getContext(), true);
        this.R1 = e61Var;
        e61Var.setOnClickListener(new a2a(this, (byte) 1));
        ls0Var.addView(e61Var, f2i.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(ls0Var, f2i.f(-2.0f, -1, 87, i4, 0, i4, 0));
        y1a y1aVar = this.i2;
        a89 a89Var = this.m1;
        y1aVar.n = arrayList;
        y1aVar.f = a89Var;
        int i5 = this.v0;
        a89Var.setPadding(i5, 0, i5, pm.M(60.0f));
        this.m1.l(new d67(this, (byte) 26));
        this.m1.setOnItemClickListener(new mr9(this, (byte) 6));
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33Var);
        wb3Var.C = false;
        wb3Var.m = false;
        this.m1.setItemAnimator(wb3Var);
        this.m1.i(new ys(this, (byte) 14));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(ujd ujdVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!qm8.B(ujdVar)) {
            return false;
        }
        String lowerCase = pm.N3(ujdVar.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || sr2.A(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = pm.N3(ujdVar.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || sr2.A(" ", str, lowerCase2);
    }

    @Override // ny0
    public final void C() {
        super.C();
        pm.r(this.p2);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        y1a y1aVar = new y1a(this.K0, getContext(), true);
        this.i2 = y1aVar;
        return y1aVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        byte b = this.l2;
        return b != 1 ? b != 2 ? b != 3 ? "" : md6.M0(2131753243, null) : md6.M0(2131753558, null) : md6.M0(2131749369, null);
    }

    @Override // nz0
    public final void I0(Canvas canvas, int i) {
        this.n2 = i;
        float f = pm.m;
        h2a h2aVar = this.U1;
        h2aVar.setTranslationY(Math.max(i, (((h2aVar.getMeasuredHeight() - pm.m) - pm.M(40.0f)) / 2.0f) + f));
        float translationY = h2aVar.getTranslationY() + h2aVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((r2.getMeasuredHeight() + h2aVar.getMeasuredHeight()) - pm.M(16.0f));
        int u0 = eve.u0(eve.b5, this.K0);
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
        arrayList.addAll(cp0.f(this.k2.id));
        e1(false, false);
        e1(true, true);
    }

    public final /* synthetic */ void V0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.c2;
            hashMap.putAll(map);
            this.d2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new vx2(this, (byte) 1));
        }
        if (this.l2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    @Override // ny0
    public final void W(Configuration configuration) {
        d1(false, true);
    }

    public final void W0(int i, String str, boolean z) {
        byte b = 2;
        jlb jlbVar = this.k2;
        byte b2 = 1;
        if (i == 1) {
            long j = jlbVar.id;
            c2a c2aVar = new c2a(this, z, (byte) 0);
            rd7 w1 = rd7.w1(yhf.w0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
            b3e b3eVar = new b3e();
            b3eVar.channel = w1.j1(j);
            dlb elbVar = str == null ? new elb((byte) 3) : new ilb();
            b3eVar.filter = elbVar;
            if (str == null) {
                str = "";
            }
            elbVar.q = str;
            b3eVar.offset = 0;
            b3eVar.limit = 50;
            connectionsManager.sendRequest(b3eVar, new ym(w1, c2aVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            c2a c2aVar2 = new c2a(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(yhf.w0);
            y6e y6eVar = new y6e();
            y6eVar.lang_code = md6.D0().B != null ? md6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(y6eVar, new jg(c2aVar2, (byte) 4));
            return;
        }
        long j2 = jlbVar.id;
        b2a b2aVar = new b2a(this, b2);
        rd7 w12 = rd7.w1(yhf.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(yhf.w0);
        t5e t5eVar = new t5e();
        t5eVar.q = str;
        t5eVar.limit = 50;
        connectionsManager3.sendRequest(t5eVar, new r97((Object) w12, j2, (Object) b2aVar, (byte) 1));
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
            arrayList2.addAll(cp0.f(this.k2.id));
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                long j = tLObject instanceof x2c ? -((x2c) tLObject).chat_id : 0L;
                if (tLObject instanceof t2c) {
                    j = -((t2c) tLObject).channel_id;
                }
                if (tLObject instanceof jlb) {
                    j = -((jlb) tLObject).id;
                }
                if (tLObject instanceof w8d) {
                    j = ((w8d) tLObject).id;
                }
                if (tLObject instanceof ujd) {
                    j = ((ujd) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        d2a d2aVar = this.S1;
        d2aVar.setText("");
        d2aVar.d.b(false);
        d2aVar.b(false, hashSet2, new z1a(this, (byte) 5), this.e2);
        f1();
        e1(false, true);
        this.U1.setText(F0());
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
                    if (tLObject instanceof w8d) {
                        w8d w8dVar = (w8d) tLObject;
                        if (hashSet.contains(Long.valueOf(w8dVar.id))) {
                            arrayList.add(w8dVar);
                        }
                    }
                }
                yy6 yy6Var = this.o2;
                if (yy6Var != null) {
                    ((ro0) yy6Var.d).k1.E(0);
                    op0 op0Var = (op0) yy6Var.b;
                    ArrayList arrayList2 = op0Var.X1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = dp0.w;
                        op0Var.c2 = 0;
                    } else {
                        int i2 = dp0.w;
                        op0Var.c2 = 1;
                    }
                    op0Var.h2 = 0;
                    op0Var.b1(false, true);
                    op0Var.a1(true);
                    op0Var.S0();
                    return;
                }
                return;
            }
            if (b == 2) {
                ArrayList arrayList3 = new ArrayList();
                for (TLObject tLObject2 : linkedHashMap.values()) {
                    if (tLObject2 instanceof jlb) {
                        jlb jlbVar = (jlb) tLObject2;
                        if (hashSet.contains(Long.valueOf(-jlbVar.id))) {
                            arrayList3.add(jlbVar);
                        }
                    }
                }
                yy6 yy6Var2 = this.o2;
                if (yy6Var2 != null) {
                    ro0 ro0Var = (ro0) yy6Var2.d;
                    ro0Var.k1.E(0);
                    op0 op0Var2 = (op0) yy6Var2.b;
                    boolean z2 = !ro0Var.d;
                    ArrayList arrayList4 = op0Var2.W1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    op0Var2.b1(z2, true);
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
                    ujd ujdVar = (ujd) obj;
                    if (hashSet.contains(Long.valueOf(ujdVar.default_name.hashCode()))) {
                        arrayList5.add(ujdVar);
                    }
                }
                yy6 yy6Var3 = this.o2;
                if (yy6Var3 != null) {
                    ((ro0) yy6Var3.d).k1.E(0);
                    op0 op0Var3 = (op0) yy6Var3.b;
                    ArrayList arrayList7 = op0Var3.Y1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    op0Var3.b1(false, true);
                }
            }
        }
    }

    public final void a1(boolean z) {
        a89 a89Var = this.m1;
        if (!z) {
            a89Var.B0(0);
            return;
        }
        j66 j66Var = new j66(getContext(), 2, 0.6f);
        j66Var.a = 1;
        j66Var.p = pm.M(38.0f);
        a89Var.getLayoutManager().v0(j66Var);
    }

    public final void b1() {
        byte b = this.l2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : md6.G((int) cp0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : md6.G((int) cp0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : md6.M0(2131753227, null);
        yy6 yy6Var = this.o2;
        if (yy6Var != null) {
            new d41(((ro0) yy6Var.d).c, (ave) yy6Var.c).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void c1(boolean z) {
        e61 e61Var = this.R1;
        e61Var.setShowZero(false);
        byte b = this.l2;
        e61Var.i(b != 1 ? (b == 2 || b == 3) ? md6.M0(2131745475, null) : "" : md6.M0(2131753244, null), z, true);
        HashSet hashSet = this.Y1;
        e61Var.c(hashSet.size(), z);
        e61Var.setEnabled(hashSet.size() > 0);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        y1a y1aVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = md6.M0(2131749211, null);
            x1a x1aVar = new x1a(9, false);
            x1aVar.h = (byte) 1;
            x1aVar.i = R.drawable.menu_random;
            x1aVar.f = M0;
            arrayList2.add(x1aVar);
        }
        x1a x1aVar2 = new x1a(10, false);
        u85 u85Var = this.T1;
        x1aVar2.p = u85Var;
        arrayList2.add(x1aVar2);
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
                for (ujd ujdVar : (List) this.c2.get(str)) {
                    if (TextUtils.isEmpty(this.h2) || X0(ujdVar, pm.N3(this.h2).toLowerCase())) {
                        i += pm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(ujdVar.default_name.hashCode()));
                        x1a x1aVar3 = new x1a(6, true);
                        x1aVar3.e = ujdVar;
                        x1aVar3.j = contains;
                        arrayList4.add(x1aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = pm.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    x1a x1aVar4 = new x1a(7, false);
                    x1aVar4.f = upperCase;
                    arrayList2.add(x1aVar4);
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
            r2c r2cVar = (r2c) obj2;
            i += pm.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(pth.m(r2cVar)));
            x1a x1aVar5 = new x1a(3, true);
            x1aVar5.d = r2cVar;
            x1aVar5.c = null;
            x1aVar5.j = contains2;
            arrayList2.add(x1aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new x1a(5, false));
            i += pm.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (pm.q.y * 0.6f)) - i);
        x1a x1aVar6 = new x1a(-1, false);
        x1aVar6.k = max;
        arrayList2.add(x1aVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            u85Var.a(md6.M0(2131742981, null), new a2a(this, b2));
        } else if (z) {
            u85Var.setRightText(null);
        } else {
            ek ekVar = u85Var.b;
            ekVar.c(null, false, true);
            ekVar.setOnClickListener(null);
            ekVar.setVisibility(0);
        }
        if (!z2 || (y1aVar = this.i2) == null) {
            return;
        }
        if (z) {
            y1aVar.E(arrayList, arrayList2);
        } else {
            y1aVar.f();
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        oo0 oo0Var = this.m2;
        if (oo0Var != null) {
            oo0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            a89 a89Var = this.m1;
            if (i >= a89Var.getChildCount()) {
                c1(z);
                return;
            }
            View childAt = a89Var.getChildAt(i);
            if (childAt instanceof p2a) {
                int U = RecyclerView.U(childAt) - 1;
                if (U >= 0) {
                    ArrayList arrayList = this.X1;
                    if (U < arrayList.size()) {
                        x1a x1aVar = (x1a) arrayList.get(U);
                        p2a p2aVar = (p2a) childAt;
                        p2aVar.c(x1aVar.j, z);
                        p2aVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof g2a) {
                ((g2a) childAt).c(this.Y1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    public final void f1() {
        String H;
        byte b = this.l2;
        u85 u85Var = this.T1;
        if (b == 1) {
            jlb jlbVar = this.k2;
            H = md6.H(',', lc2.V(jlbVar) ? "Subscribers" : "Members", Math.max(0, this.i2.F(jlbVar) - 1));
            u85Var.setLayerHeight(32);
        } else if (b == 2) {
            H = md6.G((int) cp0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            u85Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = md6.G((int) cp0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            u85Var.setLayerHeight(1);
        }
        u85Var.setText(H);
    }
}
