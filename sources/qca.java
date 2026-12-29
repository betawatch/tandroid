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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qca extends d01 {
    public final w61 R1;
    public final pca S1;
    public final kd5 T1;
    public final tca U1;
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
    public final sn g2;
    public String h2;
    public jca i2;
    public int j2;
    public final bxb k2;
    public byte l2;
    public yo0 m2;
    public int n2;
    public d57 o2;
    public final oca p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qca(e eVar, long j) {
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
        this.j2 = nm.M(134.0f);
        this.p2 = new oca(this, b);
        this.v0 = 0;
        this.k2 = mk7.w1(this.a).O0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        i63 i63Var = i63.h;
        this.g2 = new sn(viewGroup, 0L, 350L, i63Var);
        tca tcaVar = new tca(getContext(), this.K0);
        this.U1 = tcaVar;
        tcaVar.setOnCloseClickListener(new kca(this, (byte) 7));
        tcaVar.setText(F0());
        tcaVar.setCloseImageVisible(true);
        tcaVar.f.c(false, 0.0f);
        pca pcaVar = new pca(this, getContext(), this.K0);
        this.S1 = pcaVar;
        int i = yle.b5;
        ane.h(i, this.K0, pcaVar);
        pcaVar.setOnSearchTextChange(new mca(this, b));
        this.T1 = new kd5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(tcaVar, euh.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(pcaVar, euh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ys0 ys0Var = new ys0(getContext(), this.K0, (ch9) null);
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        ane.h(i, this.K0, ys0Var);
        w61 w61Var = new w61(this.K0, getContext(), true);
        this.R1 = w61Var;
        w61Var.setOnClickListener(new lca(this, (byte) 1));
        ys0Var.addView(w61Var, euh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(ys0Var, euh.f(-2.0f, -1, 87, i4, 0, i4, 0));
        jca jcaVar = this.i2;
        ch9 ch9Var = this.m1;
        jcaVar.n = arrayList;
        jcaVar.f = ch9Var;
        int i5 = this.v0;
        ch9Var.setPadding(i5, 0, i5, nm.M(60.0f));
        this.m1.l(new xd7(this, (byte) 25));
        this.m1.setOnItemClickListener(new w6a(this, (byte) 4));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63Var);
        re3Var.C = false;
        re3Var.m = false;
        this.m1.setItemAnimator(re3Var);
        this.m1.i(new ws(this, (byte) 13));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(nbd nbdVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!nu8.B(nbdVar)) {
            return false;
        }
        String lowerCase = nm.N3(nbdVar.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || y69.s(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = nm.N3(nbdVar.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || y69.s(" ", str, lowerCase2);
    }

    @Override // dz0
    public final void C() {
        super.C();
        nm.r(this.p2);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        jca jcaVar = new jca(this.K0, getContext(), true);
        this.i2 = jcaVar;
        return jcaVar;
    }

    @Override // d01
    public final CharSequence F0() {
        byte b = this.l2;
        return b != 1 ? b != 2 ? b != 3 ? "" : fj6.M0(2131753243, null) : fj6.M0(2131753558, null) : fj6.M0(2131749369, null);
    }

    @Override // d01
    public final void I0(Canvas canvas, int i) {
        this.n2 = i;
        float f = nm.m;
        tca tcaVar = this.U1;
        tcaVar.setTranslationY(Math.max(i, (((tcaVar.getMeasuredHeight() - nm.m) - nm.M(40.0f)) / 2.0f) + f));
        float translationY = tcaVar.getTranslationY() + tcaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((r2.getMeasuredHeight() + tcaVar.getMeasuredHeight()) - nm.M(16.0f));
        int u0 = yle.u0(yle.b5, this.K0);
        Paint paint = this.V1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        boolean z = max < nm.m;
        sn snVar = this.g2;
        int Y1 = nm.Y1(snVar.e(z), max, 0);
        RectF rectF = nm.P;
        rectF.set(this.v0, Y1, this.b.getWidth() - this.v0, nm.M(14.0f) + this.b.getHeight());
        float M = (1.0f - snVar.c) * nm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.S1.setText("");
        nm.r(this.p2);
        ArrayList arrayList = this.a2;
        arrayList.clear();
        arrayList.addAll(mp0.f(this.k2.id));
        e1(false, false);
        e1(true, true);
    }

    public final /* synthetic */ void V0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.c2;
            hashMap.putAll(map);
            this.d2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new k03(this, (byte) 1));
        }
        if (this.l2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    public final void W0(int i, String str, boolean z) {
        byte b = 2;
        bxb bxbVar = this.k2;
        byte b2 = 1;
        if (i == 1) {
            long j = bxbVar.id;
            nca ncaVar = new nca(this, z, (byte) 0);
            mk7 w1 = mk7.w1(t9f.w0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
            utd utdVar = new utd();
            utdVar.channel = w1.j1(j);
            vwb wwbVar = str == null ? new wwb((byte) 3) : new axb();
            utdVar.filter = wwbVar;
            if (str == null) {
                str = "";
            }
            wwbVar.q = str;
            utdVar.offset = 0;
            utdVar.limit = 50;
            connectionsManager.sendRequest(utdVar, new wm(w1, ncaVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            nca ncaVar2 = new nca(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(t9f.w0);
            rxd rxdVar = new rxd();
            rxdVar.lang_code = fj6.D0().B != null ? fj6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(rxdVar, new fg(ncaVar2, (byte) 4));
            return;
        }
        long j2 = bxbVar.id;
        mca mcaVar = new mca(this, b2);
        mk7 w12 = mk7.w1(t9f.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(t9f.w0);
        mwd mwdVar = new mwd();
        mwdVar.q = str;
        mwdVar.limit = 50;
        connectionsManager3.sendRequest(mwdVar, new eg7((Object) w12, j2, (Object) mcaVar, (byte) 1));
    }

    @Override // dz0
    public final void X(Configuration configuration) {
        d1(false, true);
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
            arrayList2.addAll(mp0.f(this.k2.id));
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                long j = tLObject instanceof m8c ? -((m8c) tLObject).chat_id : 0L;
                if (tLObject instanceof i8c) {
                    j = -((i8c) tLObject).channel_id;
                }
                if (tLObject instanceof bxb) {
                    j = -((bxb) tLObject).id;
                }
                if (tLObject instanceof k2d) {
                    j = ((k2d) tLObject).id;
                }
                if (tLObject instanceof nbd) {
                    j = ((nbd) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        pca pcaVar = this.S1;
        pcaVar.setText("");
        pcaVar.d.b(false);
        pcaVar.b(false, hashSet2, new kca(this, (byte) 5), this.e2);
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
                    if (tLObject instanceof k2d) {
                        k2d k2dVar = (k2d) tLObject;
                        if (hashSet.contains(Long.valueOf(k2dVar.id))) {
                            arrayList.add(k2dVar);
                        }
                    }
                }
                d57 d57Var = this.o2;
                if (d57Var != null) {
                    ((bp0) d57Var.d).k1.E(0);
                    yp0 yp0Var = (yp0) d57Var.b;
                    ArrayList arrayList2 = yp0Var.X1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = np0.w;
                        yp0Var.c2 = 0;
                    } else {
                        int i2 = np0.w;
                        yp0Var.c2 = 1;
                    }
                    yp0Var.h2 = 0;
                    yp0Var.b1(false, true);
                    yp0Var.a1(true);
                    yp0Var.S0();
                    return;
                }
                return;
            }
            if (b == 2) {
                ArrayList arrayList3 = new ArrayList();
                for (TLObject tLObject2 : linkedHashMap.values()) {
                    if (tLObject2 instanceof bxb) {
                        bxb bxbVar = (bxb) tLObject2;
                        if (hashSet.contains(Long.valueOf(-bxbVar.id))) {
                            arrayList3.add(bxbVar);
                        }
                    }
                }
                d57 d57Var2 = this.o2;
                if (d57Var2 != null) {
                    bp0 bp0Var = (bp0) d57Var2.d;
                    bp0Var.k1.E(0);
                    yp0 yp0Var2 = (yp0) d57Var2.b;
                    boolean z2 = !bp0Var.d;
                    ArrayList arrayList4 = yp0Var2.W1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    yp0Var2.b1(z2, true);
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
                    nbd nbdVar = (nbd) obj;
                    if (hashSet.contains(Long.valueOf(nbdVar.default_name.hashCode()))) {
                        arrayList5.add(nbdVar);
                    }
                }
                d57 d57Var3 = this.o2;
                if (d57Var3 != null) {
                    ((bp0) d57Var3.d).k1.E(0);
                    yp0 yp0Var3 = (yp0) d57Var3.b;
                    ArrayList arrayList7 = yp0Var3.Y1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    yp0Var3.b1(false, true);
                }
            }
        }
    }

    public final void a1(boolean z) {
        ch9 ch9Var = this.m1;
        if (!z) {
            ch9Var.B0(0);
            return;
        }
        zb6 zb6Var = new zb6(getContext(), 2, 0.6f);
        zb6Var.a = 1;
        zb6Var.p = nm.M(38.0f);
        ch9Var.getLayoutManager().v0(zb6Var);
    }

    public final void b1() {
        byte b = this.l2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : fj6.G((int) mp0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : fj6.G((int) mp0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : fj6.M0(2131753227, null);
        d57 d57Var = this.o2;
        if (d57Var != null) {
            new v41(((bp0) d57Var.d).c, (ule) d57Var.c).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void c1(boolean z) {
        w61 w61Var = this.R1;
        w61Var.setShowZero(false);
        byte b = this.l2;
        w61Var.i(b != 1 ? (b == 2 || b == 3) ? fj6.M0(2131745475, null) : "" : fj6.M0(2131753244, null), z, true);
        HashSet hashSet = this.Y1;
        w61Var.c(hashSet.size(), z);
        w61Var.setEnabled(hashSet.size() > 0);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        jca jcaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = fj6.M0(2131749211, null);
            ica icaVar = new ica(9, false);
            icaVar.h = (byte) 1;
            icaVar.i = R.drawable.menu_random;
            icaVar.f = M0;
            arrayList2.add(icaVar);
        }
        ica icaVar2 = new ica(10, false);
        kd5 kd5Var = this.T1;
        icaVar2.p = kd5Var;
        arrayList2.add(icaVar2);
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
                for (nbd nbdVar : (List) this.c2.get(str)) {
                    if (TextUtils.isEmpty(this.h2) || X0(nbdVar, nm.N3(this.h2).toLowerCase())) {
                        i += nm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(nbdVar.default_name.hashCode()));
                        ica icaVar3 = new ica(6, true);
                        icaVar3.e = nbdVar;
                        icaVar3.j = contains;
                        arrayList4.add(icaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = nm.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    ica icaVar4 = new ica(7, false);
                    icaVar4.f = upperCase;
                    arrayList2.add(icaVar4);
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
            g8c g8cVar = (g8c) obj2;
            i += nm.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(gj3.m(g8cVar)));
            ica icaVar5 = new ica(3, true);
            icaVar5.d = g8cVar;
            icaVar5.c = null;
            icaVar5.j = contains2;
            arrayList2.add(icaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ica(5, false));
            i += nm.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (nm.q.y * 0.6f)) - i);
        ica icaVar6 = new ica(-1, false);
        icaVar6.k = max;
        arrayList2.add(icaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            kd5Var.a(fj6.M0(2131743045, null), new lca(this, b2));
        } else if (z) {
            kd5Var.setRightText(null);
        } else {
            ck ckVar = kd5Var.b;
            ckVar.c(null, false, true);
            ckVar.setOnClickListener(null);
            ckVar.setVisibility(0);
        }
        if (!z2 || (jcaVar = this.i2) == null) {
            return;
        }
        if (z) {
            jcaVar.E(arrayList, arrayList2);
        } else {
            jcaVar.f();
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        yo0 yo0Var = this.m2;
        if (yo0Var != null) {
            yo0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i >= ch9Var.getChildCount()) {
                c1(z);
                return;
            }
            View childAt = ch9Var.getChildAt(i);
            if (childAt instanceof bda) {
                int U = RecyclerView.U(childAt) - 1;
                if (U >= 0) {
                    ArrayList arrayList = this.X1;
                    if (U < arrayList.size()) {
                        ica icaVar = (ica) arrayList.get(U);
                        bda bdaVar = (bda) childAt;
                        bdaVar.c(icaVar.j, z);
                        bdaVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof sca) {
                ((sca) childAt).c(this.Y1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    public final void f1() {
        String H;
        byte b = this.l2;
        kd5 kd5Var = this.T1;
        if (b == 1) {
            bxb bxbVar = this.k2;
            H = fj6.H(',', qe2.V(bxbVar) ? "Subscribers" : "Members", Math.max(0, this.i2.F(bxbVar) - 1));
            kd5Var.setLayerHeight(32);
        } else if (b == 2) {
            H = fj6.G((int) mp0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            kd5Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = fj6.G((int) mp0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            kd5Var.setLayerHeight(1);
        }
        kd5Var.setText(H);
    }
}
