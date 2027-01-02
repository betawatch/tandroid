// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import j$.util.Comparator$-EL;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nva {
    public static volatile nva[][] S = (nva[][]) Array.newInstance((Class<?>) nva.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public lva B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public iva N;
    public final int a;
    public final boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public long g;
    public boolean h;
    public boolean i;
    public ArrayList j;
    public boolean k;
    public boolean l;
    public ArrayList m;
    public boolean n;
    public boolean o;
    public ArrayList p;
    public String w;
    public boolean x;
    public boolean y;
    public ayc f = xci.b(0);
    public final ArrayList[] q = {new ArrayList(), new ArrayList(), new ArrayList()};
    public final boolean[] r = new boolean[3];
    public final String[] s = new String[3];
    public final boolean[] t = new boolean[3];
    public final boolean[] u = new boolean[3];
    public final ArrayList v = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public final LongSparseArray K = new LongSparseArray();
    public final LongSparseArray L = new LongSparseArray();
    public final ConcurrentHashMap M = new ConcurrentHashMap();
    public final ConcurrentHashMap O = new ConcurrentHashMap();
    public final ConcurrentHashMap P = new ConcurrentHashMap();
    public final Set Q = Collections.newSetFromMap(new ConcurrentHashMap());
    public final ConcurrentHashMap R = new ConcurrentHashMap();

    static {
        for (int i = 0; i < 2; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                T[i][i2] = new Object();
            }
        }
    }

    public nva(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static ave F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static nva I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, wk wkVar) {
        return wkVar == null || u(i, wkVar.a).p().b >= wkVar.b;
    }

    public static void c(String str) {
        e R = LaunchActivity.R();
        ((R == null || R.visibleDialog != null) ? d41.Y() : d41.b0(R)).Q(R.raw.error, 36, d41.W(str)).j();
    }

    public static void d0(Context context, ave aveVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        String M0 = md6.M0(2131744474, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131744475, null);
        b50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static boolean h(btc btcVar, btc btcVar2) {
        int i = btcVar.flags;
        if ((i & 2048) == 0 || (btcVar2.flags & 2048) == 0 || btcVar.saved_id != btcVar2.saved_id) {
            return ((i & 8) == 0 || (btcVar2.flags & 8) == 0 || btcVar.msg_id != btcVar2.msg_id) ? false : true;
        }
        return true;
    }

    public static ewc i(ArrayList arrayList, Class cls) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ewc ewcVar = (ewc) obj;
            if (cls.isInstance(ewcVar)) {
                return (ewc) cls.cast(ewcVar);
            }
        }
        return null;
    }

    public static ArrayList j(ArrayList arrayList, Class cls) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ewc ewcVar = (ewc) obj;
            if (cls.isInstance(ewcVar)) {
                arrayList2.add((ewc) cls.cast(ewcVar));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof dfe) {
            return ((dfe) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof efe) {
            return ((efe) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof bfe) {
            return ((bfe) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof h9e) {
            return ((h9e) tLObject).allow_paid_stars / r4.id.size();
        }
        if (tLObject instanceof cfe) {
            return ((cfe) tLObject).allow_paid_stars;
        }
        return 0L;
    }

    public static Context q(e eVar) {
        if (eVar != null && eVar.getContext() != null) {
            return eVar.getContext();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.N1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static nva t(int i) {
        return v(i, false);
    }

    public static nva u(int i, xk xkVar) {
        return v(i, xkVar == xk.b);
    }

    public static nva v(int i, boolean z) {
        nva nvaVar;
        nva nvaVar2 = S[z ? 1 : 0][i];
        if (nvaVar2 != null) {
            return nvaVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            nvaVar = S[z ? 1 : 0][i];
            if (nvaVar == null) {
                nva[] nvaVarArr = S[z ? 1 : 0];
                nva nvaVar3 = new nva(i, z);
                nvaVarArr[i] = nvaVar3;
                nvaVar = nvaVar3;
            }
        }
        return nvaVar;
    }

    public final long A(int i, long j) {
        lva lvaVar = this.B;
        if (lvaVar == null) {
            return 0L;
        }
        gva gvaVar = lvaVar.a;
        if (gvaVar.a == j && gvaVar.b == i && lvaVar.l) {
            return lvaVar.h;
        }
        return 0L;
    }

    public final long B(n57 n57Var) {
        a9c a9cVar;
        if (n57Var == null || (a9cVar = n57Var.k) == null) {
            return 0L;
        }
        return ((a9cVar.isThreadMessage || n57Var.y3()) && n57Var.k.fwd_from != null) ? A(n57Var.k.fwd_from.saved_from_msg_id, n57Var.d1()) : A(n57Var.j1(), n57.E0(n57Var.k));
    }

    public final dva C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        dva dvaVar = (dva) longSparseArray.get(j);
        if (dvaVar != null || !z) {
            return dvaVar;
        }
        dva dvaVar2 = new dva(this.a, j);
        longSparseArray.put(j, dvaVar2);
        return dvaVar2;
    }

    public final eva D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        eva evaVar = (eva) longSparseArray.get(j);
        if (evaVar != null || !z) {
            return evaVar;
        }
        eva evaVar2 = new eva(this.a, j, true);
        longSparseArray.put(j, evaVar2);
        return evaVar2;
    }

    public final void E(cwc cwcVar, long j, h1d h1dVar, boolean z, xjf xjfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        ave F = F();
        if (cwcVar == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new yt0((Object) this, (Object) xjfVar, (Object) cwcVar, j, (Object) h1dVar, z, (byte) 8));
            return;
        }
        y0c y0cVar = new y0c();
        y0cVar.slug = cwcVar.slug;
        y0cVar.to_id = rd7.w1(this.a).n1(j);
        y0cVar.ton = this.b;
        y0cVar.message = h1dVar;
        y0cVar.show_name = !z;
        whe wheVar = new whe();
        JSONObject u = xx0.u(F, false);
        if (u != null) {
            vpb vpbVar = new vpb();
            wheVar.theme_params = vpbVar;
            vpbVar.data = u.toString();
        }
        wheVar.invoice = y0cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(wheVar, new fja(this, xjfVar, (byte) 6));
    }

    public final cwc G(long j) {
        U();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            cwc cwcVar = (cwc) arrayList.get(i);
            if (cwcVar.id == j) {
                return cwcVar;
            }
            i++;
        }
    }

    public final void H(long j, xjf xjfVar) {
        qrd qrdVar = (qrd) this.M.get(Long.valueOf(j));
        if (qrdVar != null) {
            xjfVar.a(qrdVar);
            return;
        }
        iie iieVar = new iie();
        iieVar.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(iieVar, new r97((Object) this, j, (Object) xjfVar, (byte) 17));
    }

    public final void J(i4c i4cVar, xjf xjfVar) {
        bf bfVar = new bf(3, null, a.b);
        bfVar.r(200L);
        bie bieVar = new bie();
        bieVar.stargift.add(i4cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(bieVar, new cv0((Object) this, (Object) bfVar, (Object) i4cVar, (Object) xjfVar, (byte) 21));
    }

    public final boolean K(int i) {
        return this.e && !this.q[i].isEmpty();
    }

    public final void L() {
        this.e = false;
        m();
        this.e = true;
    }

    public final void M(long j) {
        eva D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        dva dvaVar = (dva) this.K.get(j);
        if (dvaVar != null) {
            dvaVar.g();
        }
    }

    public final void N(x8d x8dVar) {
        if (x8dVar != null) {
            long j = x8dVar.id;
            eva D = D(j, false);
            if (D != null && D.n != x8dVar.stargifts_count) {
                D.k(false);
            }
            dva dvaVar = (dva) this.K.get(j);
            if (dvaVar != null) {
                dvaVar.g();
            }
        }
    }

    public final void O(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i >= longSparseArray.size()) {
                break;
            }
            if (((eva) longSparseArray.valueAt(i)).j(str)) {
                arrayList.add(Long.valueOf(longSparseArray.keyAt(i)));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i2 >= longSparseArray2.size()) {
                break;
            }
            dva dvaVar = (dva) longSparseArray2.valueAt(i2);
            eva evaVar = dvaVar.g;
            boolean z = evaVar != null && evaVar.j(str);
            Iterator it = dvaVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((eva) it.next()).j(str);
            }
            if (z && !arrayList.contains(Long.valueOf(longSparseArray2.keyAt(i2)))) {
                arrayList.add(Long.valueOf(longSparseArray2.keyAt(i2)));
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            M(((Long) arrayList.get(i3)).longValue());
        }
    }

    public final void P() {
        if (this.x) {
            return;
        }
        this.v.clear();
        this.w = null;
        this.x = false;
        this.y = false;
        V();
    }

    public final void Q(boolean z) {
        for (int i = 0; i < 3; i++) {
            boolean[] zArr = this.t;
            if (!zArr[i]) {
                this.q[i].clear();
                this.s[i] = null;
                zArr[i] = false;
                this.u[i] = false;
                if (z) {
                    W(i);
                }
            }
        }
    }

    public final /* synthetic */ void S(ArrayList arrayList, Integer num, Long l, ArrayList arrayList2, ArrayList arrayList3) {
        int i = this.a;
        rd7.w1(i).o4(arrayList2, true);
        rd7.w1(i).h4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new vn((byte) 14)), new vn((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new vn((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        jq7.f(i).k(jq7.L3, new Object[0]);
        U();
    }

    public final void T(srd srdVar) {
        this.C = false;
        this.D = true;
        boolean z = srdVar instanceof trd;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (!z) {
            if (srdVar instanceof urd) {
                int i2 = this.F;
                long currentTimeMillis = System.currentTimeMillis();
                this.G = currentTimeMillis;
                hg7 c0 = hg7.c0(i);
                c0.a.b(new we7(c0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        trd trdVar = (trd) srdVar;
        rd7.w1(i).o4(trdVar.users, false);
        rd7.w1(i).h4(trdVar.chats, false);
        hg7.c0(i).s1(trdVar.users, trdVar.chats, true, true);
        arrayList.clear();
        arrayList.addAll(trdVar.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new vn((byte) 17)), new vn((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new vn((byte) 19)));
        this.F = trdVar.hash;
        this.G = System.currentTimeMillis();
        jq7.f(i).k(jq7.L3, new Object[0]);
        ArrayList<cwc> arrayList4 = trdVar.gifts;
        int i3 = this.F;
        long j = this.G;
        hg7 c02 = hg7.c0(i);
        c02.a.b(new we7(c02, arrayList4, i3, j));
    }

    public final void U() {
        if (this.C) {
            return;
        }
        if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
            byte b = 1;
            this.C = true;
            boolean z = this.E;
            int i = this.a;
            if (z) {
                int i2 = this.F;
                tg9 tg9Var = new tg9(this, (byte) 14);
                kie kieVar = new kie();
                kieVar.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(kieVar, new xfa(tg9Var, b));
                return;
            }
            mr9 mr9Var = new mr9(this, (byte) 19);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            hg7 c0 = hg7.c0(i);
            c0.a.b(new jua(c0, arrayList3, arrayList2, arrayList, mr9Var, (byte) 1));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        rie rieVar = new rie();
        rieVar.peer = new a3c();
        String str = this.w;
        rieVar.offset = str;
        if (str == null) {
            rieVar.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(rieVar, new qua(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        tie tieVar = new tie();
        tieVar.ton = this.b;
        tieVar.peer = new a3c();
        tieVar.inbound = i == 1;
        tieVar.outbound = i == 2;
        String str = this.s[i];
        tieVar.offset = str;
        if (str == null) {
            tieVar.offset = "";
        }
        tieVar.limit = 50;
        ConnectionsManager.getInstance(this.a).sendRequest(tieVar, new s12(this, i, (byte) 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04a7  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(n57 n57Var, n0c n0cVar, pqd pqdVar, Runnable runnable, xjf xjfVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        ny0 ny0Var;
        zb9 zb9Var;
        zua zuaVar;
        n57 n57Var2;
        int i;
        float f;
        ?? r2;
        ViewGroup viewGroup;
        a9c a9cVar;
        String str2;
        boolean z3;
        yec yecVar;
        int i2;
        int i3;
        int i4;
        String G;
        String G2;
        String str3;
        char c;
        String G3;
        char c2;
        String G4;
        boolean z4;
        w8d b2;
        cec cecVar;
        ylc ylcVar;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        a9c a9cVar2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        vwa vwaVar;
        ViewGroup viewGroup4;
        vo5 vo5Var;
        ylc ylcVar2;
        if (pqdVar == null || pqdVar.invoice == null) {
            return;
        }
        rd7.w1(this.a).o4(pqdVar.users, false);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        ave F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new ct9(this, runnable, n57Var, n0cVar, pqdVar, xjfVar, (byte) 12));
                return;
            }
            ArrayList<d8c> arrayList = pqdVar.invoice.prices;
            int size = arrayList.size();
            int i7 = 0;
            long j3 = 0;
            while (i7 < size) {
                d8c d8cVar = arrayList.get(i7);
                i7++;
                j3 += d8cVar.amount;
            }
            if (n57Var == null || n57Var.D != 29) {
                j = pqdVar.bot_id;
            } else {
                a9c a9cVar3 = n57Var.k;
                cec cecVar2 = a9cVar3.fwd_from;
                j = (cecVar2 == null || (ylcVar2 = cecVar2.from_id) == null) ? n57.E0(a9cVar3) : pth.n(ylcVar2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                w8d b22 = rd7.w1(i8).b2(Long.valueOf(j4));
                String r = hif.r(b22);
                z2 = !hif.v(b22);
                str = r;
                z = false;
                j2 = j3;
            } else {
                rd7 w1 = rd7.w1(i8);
                z = false;
                j2 = j3;
                jlb O0 = w1.O0(Long.valueOf(-j4));
                str = O0 == null ? "" : O0.title;
                z2 = false;
            }
            String str4 = pqdVar.title;
            runnable.run();
            int i9 = pqdVar.invoice.subscription_period;
            boolean[] zArr = new boolean[1];
            zArr[z ? 1 : 0] = z;
            int i10 = this.a;
            scd scdVar = pqdVar.photo;
            long j5 = j2;
            zua zuaVar2 = new zua(this, j5, zArr, xjfVar, context2, F, z2, str, n57Var, n0cVar, pqdVar, i9, j4);
            zb9 zb9Var2 = new zb9(this, zArr, xjfVar);
            ny0 g = s98.g(1, F, context2, false);
            w8d b23 = rd7.w1(i10).b2(Long.valueOf(j4));
            LinearLayout j6 = s98.j(context2, 1);
            j6.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new uwa(context2, 40, 0), f2i.c(-1.0f, -1));
            if (n57Var == null || (a9cVar2 = n57Var.k) == null || !(a9cVar2.media instanceof yec)) {
                ny0Var = g;
                zb9Var = zb9Var2;
                zuaVar = zuaVar2;
                n57Var2 = n57Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (scdVar != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    vf0 vf0Var = new vf0(context2);
                    vf0Var.setRoundRadius(pm.M(18.0f));
                    vf0Var.q(vo5.p(k6g.c(scdVar)), "80_80", null, null);
                    frameLayout2.addView(vf0Var, f2i.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, f2i.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(pm.r1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(oxa.d1("XTR ".concat(md6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(pm.M(5.33f), 0, pm.M(5.33f), 0);
                    textView.setBackground(eve.Z(pm.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = pm.M(20.0f);
                    int i11 = eve.b5;
                    ShapeDrawable Z = eve.Z(M, eve.u0(i11, F));
                    bwe M2 = fwe.M(i11);
                    frameLayout3.setBackground(Z);
                    fwe.j(frameLayout3, Z, M2, null, F);
                    frameLayout3.setPadding(pm.M(1.33f), pm.M(1.33f), pm.M(1.33f), pm.M(1.33f));
                    frameLayout3.addView(textView, f2i.r(-2, 16, jq7.D1));
                    frameLayout2.addView(frameLayout3, f2i.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    cxa cxaVar = new cxa(i10, F, context2);
                    bai.a(cxaVar);
                    cxaVar.setOnClickListener(new mwa(cxaVar, r2));
                    viewGroup.addView(cxaVar, f2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, f2i.r(-1, jq7.B1, 7));
                    TextView k = s98.k(context2, r2, f);
                    k.setTypeface(pm.o());
                    int i12 = eve.d5;
                    fwe.X(k, i12, F);
                    if (i <= 0) {
                        if (scdVar != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = md6.M0(2131744532, null);
                        }
                        k.setText(lw3.m(M0, k.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        k.setText(lw3.m(scdVar != null ? str4 : md6.M0(2131744539, null), k.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    jq7.i(k);
                    k.setGravity(17);
                    j6.addView(k, f2i.t(-2, -2, 1, 0, scdVar == null ? -8 : 8, 0, 0));
                    if (scdVar != null) {
                        LinearLayout j7 = s98.j(context2, 0);
                        int M3 = pm.M(28.0f);
                        int i13 = eve.U6;
                        Drawable Z2 = eve.Z(M3, eve.u0(i13, F));
                        bwe M4 = fwe.M(i13);
                        j7.setBackground(Z2);
                        fwe.j(j7, Z2, M4, null, F);
                        vf0 vf0Var2 = new vf0(context2);
                        vf0Var2.setRoundRadius(pm.M(14.0f));
                        md0 md0Var = new md0((ave) null);
                        md0Var.p(b23);
                        vf0Var2.h(b23, md0Var);
                        j7.addView(vf0Var2, f2i.o(28, 28));
                        TextView textView2 = new TextView(context2);
                        textView2.setTextSize(r2, 13.0f);
                        fwe.X(textView2, eve.A6, F);
                        textView2.setText(hif.r(b23));
                        j7.addView(textView2, f2i.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, f2i.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(r2, 14.0f);
                    fwe.X(textView3, i12, F);
                    if (n57Var2 == null && (a9cVar = n57Var2.k) != null && (a9cVar.media instanceof yec)) {
                        long E0 = n57.E0(a9cVar);
                        a9c a9cVar4 = n57Var2.k;
                        if (a9cVar4 != null && (cecVar = a9cVar4.fwd_from) != null && (ylcVar = cecVar.from_id) != null) {
                            E0 = pth.n(ylcVar);
                        }
                        if (E0 < 0 && n57Var2.d1() > 0 && (b2 = rd7.w1(i10).b2(Long.valueOf(n57Var2.d1()))) != null && b2.bot) {
                            E0 = b2.id;
                        }
                        if (E0 >= 0) {
                            w8d b24 = rd7.w1(i10).b2(Long.valueOf(E0));
                            str2 = hif.r(b24);
                            if (b24 != null && b24.bot) {
                                z3 = r2;
                                yecVar = (yec) n57Var2.k.media;
                                i3 = 0;
                                int i14 = 0;
                                for (i2 = 0; i2 < yecVar.extended_media.size(); i2++) {
                                    zdc zdcVar = yecVar.extended_media.get(i2);
                                    if (zdcVar instanceof bec) {
                                        if ((((bec) zdcVar).flags & 4) != 0) {
                                            z4 = r2;
                                        }
                                        z4 = false;
                                    } else {
                                        if (zdcVar instanceof aec) {
                                            z4 = ((aec) zdcVar).media instanceof kec;
                                        }
                                        z4 = false;
                                    }
                                    if (z4) {
                                        i3++;
                                    } else {
                                        i14++;
                                    }
                                }
                                if (i3 != 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i15 = (int) j5;
                                    if (i14 == r2) {
                                        G4 = md6.M0(2131744548, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = md6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = md6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = md6.M0(2131744547, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = md6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = md6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = md6.M0(2131744548, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = md6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M02 = i3 == r2 ? md6.M0(2131744547, null) : md6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M02;
                                    objArr3[2] = str2;
                                    G2 = md6.G(i17, str5, objArr3);
                                }
                                textView3.setText(pm.X2(G2));
                            }
                        } else {
                            jlb O02 = rd7.w1(i10).O0(Long.valueOf(-E0));
                            str2 = O02 != null ? O02.title : "";
                        }
                        z3 = false;
                        yecVar = (yec) n57Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < yecVar.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView3.setText(pm.X2(G2));
                    } else if (i <= 0) {
                        String r3 = hif.r(b23);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView3.setText(pm.X2(md6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = hif.r(b23);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView3.setText(pm.X2(md6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView3.setMaxWidth(yh5.a(textView3.getText(), textView3.getPaint()));
                    textView3.setGravity(17);
                    j6.addView(textView3, f2i.t(-2, -2, 1, 0, 6, 0, 18));
                    e61 e61Var = new e61(F, context2, r2);
                    if (i <= 0) {
                        e61Var.i(oxa.c1(pm.X2(md6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        e61Var.i(oxa.c1(pm.X2(md6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(e61Var, f2i.c(48.0f, -1));
                    x76 x76Var = new x76(context2, F);
                    fwe.X(x76Var, eve.t6, F);
                    fwe.G(x76Var, eve.Rc, F);
                    x76Var.setTextSize(r2, 14.0f);
                    x76Var.setText(pm.S2(md6.M0(i <= 0 ? 2131744536 : 2131744543, null), -1, 0, new wg1(context2, (byte) 20), null));
                    x76Var.setGravity(17);
                    j6.addView(x76Var, f2i.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    ny0 ny0Var2 = ny0Var;
                    ny0Var2.Q = j6;
                    e61Var.setOnClickListener(new zy4(zuaVar, ny0Var2, e61Var, (byte) 23));
                    ny0Var2.setOnDismissListener(new vc8(zb9Var, (byte) 10));
                    ny0Var2.D();
                    ny0Var2.show();
                }
                vf0 vf0Var3 = new vf0(context2);
                vf0Var3.setRoundRadius(pm.M(80.0f));
                md0 md0Var2 = new md0((ave) null);
                md0Var2.p(b23);
                vf0Var3.h(b23, md0Var2);
                viewGroup5.addView(vf0Var3, f2i.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                vwa vwaVar2 = new vwa(context2, context2);
                vwaVar2.setRoundRadius(pm.M(24.0f));
                yec yecVar2 = (yec) n57Var.k.media;
                if (yecVar2.extended_media.isEmpty()) {
                    ny0Var = g;
                    zb9Var = zb9Var2;
                    zuaVar = zuaVar2;
                    n57Var2 = n57Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    zdc zdcVar2 = yecVar2.extended_media.get(0);
                    if (zdcVar2 instanceof bec) {
                        vo5Var = vo5.f(((bec) zdcVar2).thumb, n57Var.k);
                        vwaVar = vwaVar2;
                        zb9Var = zb9Var2;
                    } else {
                        if (zdcVar2 instanceof aec) {
                            fec fecVar = ((aec) zdcVar2).media;
                            if (fecVar instanceof zec) {
                                vwaVar = vwaVar2;
                                zb9Var = zb9Var2;
                                vo5Var = vo5.h(sc4.y(fecVar.photo.sizes, pm.M(80.0f), true, null, false), fecVar.photo);
                            } else {
                                vwaVar = vwaVar2;
                                zb9Var = zb9Var2;
                                if (fecVar instanceof kec) {
                                    vo5Var = vo5.c(sc4.y(fecVar.document.thumbs, pm.M(80.0f), true, null, false), fecVar.document);
                                }
                            }
                        } else {
                            vwaVar = vwaVar2;
                            zb9Var = zb9Var2;
                        }
                        viewGroup4 = frameLayout;
                        vo5Var = null;
                        ny0Var = g;
                        zuaVar = zuaVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        vwaVar2 = vwaVar;
                        vwaVar2.k(vo5Var, "80_80_b2", null, null, null, n57Var);
                        n57Var2 = n57Var;
                    }
                    viewGroup4 = frameLayout;
                    ny0Var = g;
                    zuaVar = zuaVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    vwaVar2 = vwaVar;
                    vwaVar2.k(vo5Var, "80_80_b2", null, null, null, n57Var);
                    n57Var2 = n57Var;
                }
                viewGroup3.addView(vwaVar2, f2i.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            cxa cxaVar2 = new cxa(i10, F, context2);
            bai.a(cxaVar2);
            cxaVar2.setOnClickListener(new mwa(cxaVar2, r2));
            viewGroup.addView(cxaVar2, f2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, f2i.r(-1, jq7.B1, 7));
            TextView k2 = s98.k(context2, r2, f);
            k2.setTypeface(pm.o());
            int i122 = eve.d5;
            fwe.X(k2, i122, F);
            if (i <= 0) {
            }
            jq7.i(k2);
            k2.setGravity(17);
            j6.addView(k2, f2i.t(-2, -2, 1, 0, scdVar == null ? -8 : 8, 0, 0));
            if (scdVar != null) {
            }
            TextView textView32 = new TextView(context2);
            textView32.setTextSize(r2, 14.0f);
            fwe.X(textView32, i122, F);
            if (n57Var2 == null) {
            }
            if (i <= 0) {
            }
            textView32.setMaxWidth(yh5.a(textView32.getText(), textView32.getPaint()));
            textView32.setGravity(17);
            j6.addView(textView32, f2i.t(-2, -2, 1, 0, 6, 0, 18));
            e61 e61Var2 = new e61(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(e61Var2, f2i.c(48.0f, -1));
            x76 x76Var2 = new x76(context2, F);
            fwe.X(x76Var2, eve.t6, F);
            fwe.G(x76Var2, eve.Rc, F);
            x76Var2.setTextSize(r2, 14.0f);
            x76Var2.setText(pm.S2(md6.M0(i <= 0 ? 2131744536 : 2131744543, null), -1, 0, new wg1(context2, (byte) 20), null));
            x76Var2.setGravity(17);
            j6.addView(x76Var2, f2i.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            ny0 ny0Var22 = ny0Var;
            ny0Var22.Q = j6;
            e61Var2.setOnClickListener(new zy4(zuaVar, ny0Var22, e61Var2, (byte) 23));
            ny0Var22.setOnDismissListener(new vc8(zb9Var, (byte) 10));
            ny0Var22.D();
            ny0Var22.show();
        }
    }

    public final void Y(final n57 n57Var, final n0c n0cVar, final pqd pqdVar, final xjf xjfVar) {
        long j;
        String str;
        w8d b2;
        cec cecVar;
        ylc ylcVar;
        if (pqdVar != null) {
            final Context context = a.b;
            final ave F = F();
            if (context == null) {
                return;
            }
            ArrayList<d8c> arrayList = pqdVar.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                d8c d8cVar = arrayList.get(i);
                i++;
                j2 += d8cVar.amount;
            }
            if (n57Var != null) {
                a9c a9cVar = n57Var.k;
                j = (a9cVar == null || (cecVar = a9cVar.fwd_from) == null || (ylcVar = cecVar.from_id) == null) ? n57.E0(a9cVar) : pth.n(ylcVar);
                if (j < 0 && n57Var.d1() > 0 && (b2 = rd7.w1(this.a).b2(Long.valueOf(n57Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = pqdVar.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = hif.r(rd7.w1(i2).b2(Long.valueOf(j3)));
            } else {
                jlb O0 = rd7.w1(i2).O0(Long.valueOf(-j3));
                str = O0 == null ? "" : O0.title;
            }
            final String str2 = str;
            final String str3 = pqdVar.title;
            final int i3 = pqdVar.invoice.subscription_period;
            fje fjeVar = new fje();
            fjeVar.form_id = pqdVar.form_id;
            fjeVar.invoice = n0cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(fjeVar, new RequestDelegate() { // from class: rta
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final bvb bvbVar) {
                    final nva nvaVar = nva.this;
                    final xjf xjfVar2 = xjfVar;
                    final n57 n57Var2 = n57Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final n0c n0cVar2 = n0cVar;
                    final long j5 = j3;
                    final ave aveVar = F;
                    final pqd pqdVar2 = pqdVar;
                    pm.h3(new Runnable() { // from class: cua
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            n57 n57Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            h36 h36Var;
                            a9c a9cVar2;
                            nva nvaVar2 = nva.this;
                            TLObject tLObject2 = tLObject;
                            xjf xjfVar3 = xjfVar2;
                            n57 n57Var4 = n57Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            n0c n0cVar3 = n0cVar2;
                            long j7 = j5;
                            bvb bvbVar2 = bvbVar;
                            ave aveVar2 = aveVar;
                            pqd pqdVar3 = pqdVar2;
                            e R = LaunchActivity.R();
                            d41 Y = (R == null || R.visibleDialog != null) ? d41.Y() : d41.b0(R);
                            if (!(tLObject2 instanceof uqd)) {
                                if (bvbVar2 == null) {
                                    n57Var3 = n57Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(bvbVar2.text)) {
                                        if (!rd7.w1(nvaVar2.a).n5()) {
                                            xjfVar3.a(Boolean.FALSE);
                                            nva.d0(context3, aveVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            dxa dxaVar = new dxa(context3, aveVar2, j6, 0, str6, new ct9(nvaVar2, zArr, n57Var4, n0cVar3, pqdVar3, xjfVar3, (byte) 11), j7);
                                            dxaVar.setOnDismissListener(new ty0(xjfVar3, zArr));
                                            dxaVar.show();
                                            return;
                                        }
                                    }
                                    n57Var3 = n57Var4;
                                    if ("FORM_EXPIRED".equals(bvbVar2.text)) {
                                        whe wheVar = new whe();
                                        JSONObject u = xx0.u(aveVar2, false);
                                        if (u != null) {
                                            vpb vpbVar = new vpb();
                                            wheVar.theme_params = vpbVar;
                                            vpbVar.data = u.toString();
                                        }
                                        wheVar.invoice = n0cVar3;
                                        ConnectionsManager.getInstance(nvaVar2.a).sendRequest(wheVar, new wo0((Object) nvaVar2, (Object) n57Var3, (Object) n0cVar3, (Object) xjfVar3, (Object) Y, (byte) 18));
                                        return;
                                    }
                                }
                                xjfVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, md6.a0(null, null, 2131743229, bvbVar2 != null ? bvbVar2.text : "FAILED_SEND_STARS")).j();
                                if (n57Var3 != null) {
                                    nae naeVar = new nae();
                                    naeVar.peer = rd7.w1(nvaVar2.a).n1(j7);
                                    naeVar.id.add(Integer.valueOf(n57Var3.j1()));
                                    ConnectionsManager.getInstance(nvaVar2.a).sendRequest(naeVar, null);
                                    return;
                                }
                                return;
                            }
                            xjfVar3.a(Boolean.TRUE);
                            Utilities.d.b(new tta(nvaVar2, (uqd) tLObject2, (byte) 2));
                            if (n57Var4 != null && (a9cVar2 = n57Var4.k) != null && (a9cVar2.media instanceof yec)) {
                                Drawable e = b50.e(context3, R.drawable.star_small_inner);
                                String M0 = md6.M0(2131744505, null);
                                SpannableStringBuilder X2 = pm.X2(md6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                t31 t31Var = new t31(Y.X(), Y.c);
                                t31Var.a.setImageDrawable(e);
                                t31Var.b.setText(M0);
                                t31Var.c.setText(X2);
                                Y.b(t31Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, md6.M0(2131744466, null), pm.X2(md6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null && (h36Var = launchActivity.z0) != null) {
                                        h36Var.c(z);
                                    }
                                    if ((n0cVar3 instanceof b1c) || !(((b1c) n0cVar3).purpose instanceof x5c)) {
                                        nvaVar2.Q(true);
                                    }
                                    if (n57Var4 == null) {
                                        nae naeVar2 = new nae();
                                        naeVar2.peer = rd7.w1(nvaVar2.a).n1(j7);
                                        naeVar2.id.add(Integer.valueOf(n57Var4.j1()));
                                        ConnectionsManager.getInstance(nvaVar2.a).sendRequest(naeVar2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, md6.M0(2131744571, null), pm.X2(md6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                h36Var.c(z);
                            }
                            if (n0cVar3 instanceof b1c) {
                            }
                            nvaVar2.Q(true);
                            if (n57Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, hnb hnbVar, qjf qjfVar) {
        if (hnbVar == null || hnbVar.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        ave F = F();
        if (context != null) {
            long j = hnbVar.subscription_pricing.amount;
            String str2 = hnbVar.title;
            o0c o0cVar = new o0c();
            o0cVar.hash = str;
            fje fjeVar = new fje();
            fjeVar.form_id = hnbVar.subscription_form_id;
            fjeVar.invoice = o0cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(fjeVar, new ma7(this, qjfVar, j, str2, context, F, hnbVar, str));
        }
    }

    public final boolean a(TLMethod tLMethod, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null || arrayList.isEmpty() || l(tLMethod) <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int j1 = ((n57) obj).j1();
            hashSet.add(Integer.valueOf(j1));
            if (this.Q.remove(Integer.valueOf(j1))) {
                this.R.put(Integer.valueOf(j1), new y9a((Object) this, (Object) hashSet, (Object) runnable, (byte) 22));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        t5f t5fVar = rd7.w1(i).m4;
        xvb g = t5fVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            xj6 xj6Var = t5fVar.a;
            if (((ArrayList) xj6Var.f(j)) != null) {
                t5fVar.getMessagesStorage().I1(t5fVar.getConnectionsManager().getCurrentTime(), -j, (List) xj6Var.f(j), true);
            }
            jq7.f(i).k(jq7.U3, Long.valueOf(j2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ca, code lost:
    
        if (r13.a == r7) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0074, code lost:
    
        if (r2.intValue() >= 3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x007a, code lost:
    
        if (r3 >= 100) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(n57 n57Var) {
        boolean z;
        n64 n64Var;
        e T2;
        iva ivaVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        a9c a9cVar = n57Var.k;
        if (a9cVar != null) {
            long j = a9cVar.paid_message_stars;
            if (j <= 0 || n57.q3(a9cVar)) {
                return;
            }
            iva ivaVar2 = this.N;
            if (ivaVar2 == null || ivaVar2.g <= 0 || !ivaVar2.m || ivaVar2.n || ivaVar2.o) {
                if (!sk.a0(this.a, n57.E0(n57Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(n57.E0(n57Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(n57.E0(n57Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int j1 = n57Var.j1();
                if (z) {
                    this.Q.add(Integer.valueOf(j1));
                }
                long E0 = n57.E0(n57Var.k);
                va vaVar = new va(this, z, (byte) 8);
                n64Var = new n64((Object) this, z, j1, (byte) 6);
                T2 = LaunchActivity.T();
                ivaVar = this.N;
                if (ivaVar != null && (ivaVar.o || ivaVar.n)) {
                    this.N = null;
                    ivaVar = null;
                }
                if (ivaVar == null) {
                    if (T2 == null || T2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        iva ivaVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (ivaVar3.b == E0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (T2 != null || T2.isRemovingFromStack()) {
                    n64Var.run();
                }
                iva ivaVar4 = this.N;
                if (ivaVar4 == null) {
                    ivaVar4 = new iva(T2, E0);
                    this.N = ivaVar4;
                }
                u31 u31Var = ivaVar4.e;
                q31 q31Var = ivaVar4.d;
                hva hvaVar = ivaVar4.p;
                if (ivaVar4.n || ivaVar4.o) {
                    n64Var.run();
                    return;
                }
                ivaVar4.g += r15;
                ivaVar4.k.add(n57Var);
                ivaVar4.h += j;
                ivaVar4.i = vaVar;
                ivaVar4.j.add(n64Var);
                if (ivaVar4.m && !z) {
                    ivaVar4.m = false;
                    pm.r(hvaVar);
                    w31 w31Var = ivaVar4.c;
                    w31Var.j = 5000;
                    w31Var.i(r15);
                    if (System.currentTimeMillis() - ivaVar4.l > 500) {
                        u31Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        u31Var.setAlpha(0.0f);
                        u31Var.setVisibility(8);
                    }
                }
                mva mvaVar = ivaVar4.f;
                if (mvaVar != null && ivaVar4.m) {
                    mvaVar.b = 3000L;
                    pm.r(hvaVar);
                    pm.i3(hvaVar, 3000L);
                }
                xo xoVar = q31Var.b;
                int i2 = ivaVar4.g;
                if (i2 == 1) {
                    G = md6.M0(2131747235, null);
                    i = 0;
                } else {
                    i = 0;
                    G = md6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                xoVar.setText(G);
                q31Var.c.setText(pm.X2(md6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) ivaVar4.h))));
                q31Var.a.d();
                return;
            }
            z = true;
            int j12 = n57Var.j1();
            if (z) {
            }
            long E02 = n57.E0(n57Var.k);
            va vaVar2 = new va(this, z, (byte) 8);
            n64Var = new n64((Object) this, z, j12, (byte) 6);
            T2 = LaunchActivity.T();
            ivaVar = this.N;
            if (ivaVar != null) {
                this.N = null;
                ivaVar = null;
            }
            if (ivaVar == null) {
            }
            if (T2 != null) {
            }
            n64Var.run();
        }
    }

    public final void b0(kxc kxcVar) {
        if (kxcVar == null || TextUtils.isEmpty(kxcVar.slug)) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((eva) longSparseArray.valueAt(i2)).p(kxcVar);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            dva dvaVar = (dva) longSparseArray2.valueAt(i);
            eva evaVar = dvaVar.g;
            if (evaVar != null) {
                evaVar.p(kxcVar);
            }
            Iterator it = dvaVar.h.values().iterator();
            while (it.hasNext()) {
                ((eva) it.next()).p(kxcVar);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lva c0(final n57 n57Var, final ku1 ku1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        gva b = gva.b(n57Var);
        int i = this.a;
        nva v = v(i, false);
        Context q = q(ku1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = ku1Var.a();
            if (a >= 0) {
                str = hif.l(ku1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                jlb O0 = ku1Var.getMessagesController().O0(Long.valueOf(-a));
                if (O0 != null) {
                    str = O0.title;
                }
            }
            final byte b2 = 0;
            new dxa(q, ku1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: vua
                public final /* synthetic */ nva b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(n57Var, ku1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(n57Var, ku1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        lva lvaVar = this.B;
        if (lvaVar == null || !lvaVar.a.equals(b)) {
            lva lvaVar2 = this.B;
            if (lvaVar2 != null) {
                lvaVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            lva lvaVar3 = new lva(this, b, n57Var, ku1Var, z);
            this.B = lvaVar3;
            lvaVar3.n = l;
        }
        if (this.B.h + j > rd7.w1(i).r4.Q2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new lva(this, b, n57Var, ku1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = ku1Var.a();
            if (a2 >= 0) {
                str2 = hif.l(ku1Var.getMessagesController().b2(Long.valueOf(a2)));
            } else {
                jlb O02 = ku1Var.getMessagesController().O0(Long.valueOf(-a2));
                str2 = O02 != null ? O02.title : "";
            }
            final byte b3 = 1;
            new dxa(q, ku1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: vua
                public final /* synthetic */ nva b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(n57Var, ku1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(n57Var, ku1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        lva lvaVar4 = this.B;
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            if (a9cVar.reactions == null) {
                a9cVar.reactions = new tfc();
                a9c a9cVar2 = n57Var.k;
                a9cVar2.reactions.reactions_as_tags = n57.E0(a9cVar2) == yhf.h(n57Var.K1).e();
                n57Var.k.reactions.can_see_list = n57Var.C3() || n57Var.D3();
            }
            for (int i2 = 0; i2 < n57Var.k.reactions.results.size(); i2++) {
                if (!(n57Var.k.reactions.results.get(i2).reaction instanceof gqc)) {
                }
            }
            z3 = true;
            jva jvaVar = lvaVar4.p;
            nva nvaVar = lvaVar4.q;
            int i3 = nvaVar.a;
            q31 q31Var = lvaVar4.e;
            n57 n57Var2 = lvaVar4.b;
            if (!lvaVar4.i || lvaVar4.j) {
                boolean z4 = i21.a;
            } else {
                lvaVar4.h += j;
                System.currentTimeMillis();
                q31Var.c.a();
                q31Var.c.c(pm.X2(md6.G((int) lvaVar4.h, "StarsSentText", new Object[0])), true, true);
                if (lvaVar4.m) {
                    lvaVar4.f.b = 5000L;
                    pm.r(jvaVar);
                    pm.i3(jvaVar, 5000L);
                }
                int i4 = jq7.q1;
                if (z3) {
                    lvaVar4.l = true;
                    n57Var2.f((int) j, lvaVar4.c(), true);
                    nvaVar.g += j;
                    jq7.f(i3).k(i4, Long.valueOf(n57.E0(n57Var2.k)), Integer.valueOf(n57Var2.j1()), n57Var2.k.reactions);
                    jq7.f(i3).k(jq7.E3, new Object[0]);
                } else {
                    lvaVar4.l = false;
                    a9c a9cVar3 = n57Var2.k;
                    if (a9cVar3.reactions == null) {
                        a9cVar3.reactions = new tfc();
                        a9c a9cVar4 = n57Var2.k;
                        a9cVar4.reactions.reactions_as_tags = n57.E0(a9cVar4) == yhf.h(n57Var2.K1).e();
                        n57Var2.k.reactions.can_see_list = n57Var2.C3() || n57Var2.D3();
                    }
                    aqc aqcVar = null;
                    for (int i5 = 0; i5 < n57Var2.k.reactions.results.size(); i5++) {
                        if (n57Var2.k.reactions.results.get(i5).reaction instanceof gqc) {
                            aqcVar = n57Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (aqcVar == null) {
                        bqc bqcVar = new bqc();
                        bqcVar.reaction = new gqc();
                        bqcVar.count = 1;
                        bqcVar.chosen = true;
                        n57Var2.k.reactions.results.add(0, bqcVar);
                        lvaVar4.k--;
                    }
                    jq7.f(i3).k(i4, Long.valueOf(n57.E0(n57Var2.k)), Integer.valueOf(n57Var2.j1()), n57Var2.k.reactions);
                    lvaVar4.k += j;
                }
                q31Var.b.setText(lvaVar4.d());
            }
            lva lvaVar5 = this.B;
            lvaVar5.n = l;
            return lvaVar5;
        }
        if (!z) {
            z3 = false;
            jva jvaVar2 = lvaVar4.p;
            nva nvaVar2 = lvaVar4.q;
            int i32 = nvaVar2.a;
            q31 q31Var2 = lvaVar4.e;
            n57 n57Var22 = lvaVar4.b;
            if (lvaVar4.i) {
            }
            boolean z42 = i21.a;
            lva lvaVar52 = this.B;
            lvaVar52.n = l;
            return lvaVar52;
        }
        z3 = true;
        jva jvaVar22 = lvaVar4.p;
        nva nvaVar22 = lvaVar4.q;
        int i322 = nvaVar22.a;
        q31 q31Var22 = lvaVar4.e;
        n57 n57Var222 = lvaVar4.b;
        if (lvaVar4.i) {
        }
        boolean z422 = i21.a;
        lva lvaVar522 = this.B;
        lvaVar522.n = l;
        return lvaVar522;
    }

    public final void d(Activity activity, myc mycVar, qjf qjfVar, r2c r2cVar) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!rd7.w1(i).n5()) {
            e R = LaunchActivity.R();
            if (R == null || R.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(R.getContext(), R.getResourceProvider());
                return;
            }
        }
        boolean z = rd7.w1(this.a).r4.B0.f && r2cVar != null;
        if ((!i21.b() && vj0.h().j()) || z) {
            if (!vj0.h().j()) {
                qjfVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            z5c z5cVar = new z5c();
            z5cVar.stars = mycVar.stars;
            z5cVar.currency = mycVar.currency;
            z5cVar.amount = mycVar.amount;
            k5 k5Var = new k5();
            k5Var.b = "inapp";
            k5Var.a = mycVar.store_product;
            z19 a = k5Var.a();
            xc4.b("StarsController.buy starts queryProductDetails");
            vj0.h().o(Arrays.asList(a), new zu((Object) qjfVar, (Object) z5cVar, (Object) mycVar, (Object) activity, (byte) 25));
            return;
        }
        z5c z5cVar2 = new z5c();
        z5cVar2.stars = mycVar.stars;
        z5cVar2.amount = mycVar.amount;
        z5cVar2.currency = mycVar.currency;
        z5cVar2.spend_purpose_peer = r2cVar;
        b1c b1cVar = new b1c();
        b1cVar.purpose = z5cVar2;
        whe wheVar = new whe();
        JSONObject u = xx0.u(F(), false);
        if (u != null) {
            vpb vpbVar = new vpb();
            wheVar.theme_params = vpbVar;
            vpbVar.data = u.toString();
        }
        wheVar.invoice = b1cVar;
        ConnectionsManager.getInstance(i).sendRequest(wheVar, new k58((Object) this, (Object) qjfVar, (Object) b1cVar, (byte) 23));
    }

    public final void e(final long j, final TLObject tLObject, final h1d h1dVar, final qjf qjfVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ave F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof zoc)) && context2 != null) {
            if (!this.e) {
                o(new sa7((Object) this, (Object) qjfVar, j, (Object) tLObject, (Object) h1dVar, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof zoc)) {
                return;
            } else {
                i = ((zoc) tLObject).months;
            }
            final String k = pth.k(this.a, j);
            final s0c s0cVar = new s0c();
            s0cVar.user_id = rd7.w1(this.a).s1(j);
            s0cVar.months = i;
            if (h1dVar != null && !TextUtils.isEmpty(h1dVar.text)) {
                s0cVar.message = h1dVar;
            }
            whe wheVar = new whe();
            JSONObject u = xx0.u(F, false);
            if (u != null) {
                vpb vpbVar = new vpb();
                wheVar.theme_params = vpbVar;
                vpbVar.data = u.toString();
            }
            wheVar.invoice = s0cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(wheVar, new RequestDelegate() { // from class: uta
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final bvb bvbVar) {
                    final nva nvaVar = nva.this;
                    final qjf qjfVar2 = qjfVar;
                    final s0c s0cVar2 = s0cVar;
                    final Context context3 = context2;
                    final ave aveVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final h1d h1dVar2 = h1dVar;
                    pm.h3(new Runnable() { // from class: eua
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof pqd;
                            final qjf qjfVar3 = qjfVar2;
                            if (!z2) {
                                bvb bvbVar2 = bvbVar;
                                nva.c(bvbVar2 == null ? "NO_PAYMENT_FORM" : bvbVar2.text);
                                qjfVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            pqd pqdVar = (pqd) tLObject4;
                            fje fjeVar = new fje();
                            fjeVar.form_id = pqdVar.form_id;
                            fjeVar.invoice = s0cVar2;
                            ArrayList<d8c> arrayList = pqdVar.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                d8c d8cVar = arrayList.get(i2);
                                i2++;
                                j3 += d8cVar.amount;
                            }
                            final nva nvaVar2 = nva.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nvaVar2.a);
                            final Context context4 = context3;
                            final ave aveVar2 = aveVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final h1d h1dVar3 = h1dVar2;
                            connectionsManager.sendRequest(fjeVar, new RequestDelegate() { // from class: mua
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final bvb bvbVar3) {
                                    final nva nvaVar3 = nva.this;
                                    final qjf qjfVar4 = qjfVar3;
                                    final Context context5 = context4;
                                    final ave aveVar3 = aveVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final h1d h1dVar4 = h1dVar3;
                                    pm.h3(new Runnable() { // from class: yua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            h36 h36Var;
                                            int i3;
                                            nva nvaVar4 = nva.this;
                                            TLObject tLObject8 = tLObject6;
                                            bvb bvbVar4 = bvbVar3;
                                            qjf qjfVar5 = qjfVar4;
                                            Context context6 = context5;
                                            ave aveVar4 = aveVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            h1d h1dVar5 = h1dVar4;
                                            e R = LaunchActivity.R();
                                            d41 Y = (R == null || R.visibleDialog != null) ? d41.Y() : d41.b0(R);
                                            if (!(tLObject8 instanceof uqd)) {
                                                if (bvbVar4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(bvbVar4.text)) {
                                                        if (!rd7.w1(nvaVar4.a).n5()) {
                                                            qjfVar5.a(Boolean.FALSE, null);
                                                            nva.d0(context6, aveVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            dxa dxaVar = new dxa(context6, aveVar4, j7, 6, str4, new qn1((Object) nvaVar4, (Object) zArr, j8, (Object) tLObject9, (Object) h1dVar5, (Object) qjfVar5, (byte) 5), 0L);
                                                            dxaVar.setOnDismissListener(new kua((byte) 1, qjfVar5, zArr));
                                                            dxaVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(bvbVar4.text)) {
                                                        qjfVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                qjfVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = bvbVar4 != null ? bvbVar4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, md6.a0(null, null, 2131743229, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new tta(nvaVar4, (uqd) tLObject8, (byte) 4));
                                            nvaVar4.Q(true);
                                            qjfVar5.a(Boolean.TRUE, null);
                                            m7g b = el0.a(nvaVar4.a).b();
                                            if (b != null && b.q(j8)) {
                                                rd7.w1(nvaVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            rd7.w1(nvaVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity == null || (h36Var = launchActivity.z0) == null) {
                                                return;
                                            }
                                            h36Var.c(true);
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
            });
        }
    }

    public final void e0(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n57 n57Var = (n57) list.get(0);
        long E0 = n57.E0(n57Var.k);
        int i = this.a;
        if (E0 >= 0) {
            rd7.w1(i).i3(rd7.w1(i).b2(Long.valueOf(E0)), 0, true, null);
        } else {
            rd7.w1(i).h3(0, -E0, true);
        }
        d41.b0(LaunchActivity.T()).Q(R.raw.error, 36, oxa.c1(TextUtils.concat(md6.G((int) n57Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", md6.G((int) n57Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final oqd oqdVar, final cwc cwcVar, final long j, final h1d h1dVar, final boolean z, final qjf qjfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ave F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new wt0(this, qjfVar, oqdVar, cwcVar, j, h1dVar, z));
            return;
        }
        final String k = pth.k(this.a, j);
        y0c y0cVar = new y0c();
        y0cVar.slug = cwcVar.slug;
        y0cVar.to_id = rd7.w1(this.a).n1(j);
        y0cVar.ton = this.b;
        y0cVar.message = h1dVar;
        y0cVar.show_name = !z;
        whe wheVar = new whe();
        JSONObject u = xx0.u(F, false);
        if (u != null) {
            vpb vpbVar = new vpb();
            wheVar.theme_params = vpbVar;
            vpbVar.data = u.toString();
        }
        wheVar.invoice = y0cVar;
        fje fjeVar = new fje();
        fjeVar.form_id = oqdVar.form_id;
        fjeVar.invoice = y0cVar;
        ArrayList<d8c> arrayList = oqdVar.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(fjeVar, new RequestDelegate() { // from class: dua
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final bvb bvbVar) {
                final nva nvaVar = nva.this;
                final qjf qjfVar2 = qjfVar;
                final Context context3 = context2;
                final ave aveVar = F;
                final long j4 = j3;
                final String str = k;
                final oqd oqdVar2 = oqdVar;
                final cwc cwcVar2 = cwcVar;
                final long j5 = j;
                final h1d h1dVar2 = h1dVar;
                final boolean z2 = z;
                pm.h3(new Runnable() { // from class: lua
                    @Override // java.lang.Runnable
                    public final void run() {
                        h36 h36Var;
                        final nva nvaVar2 = nva.this;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        final qjf qjfVar3 = qjfVar2;
                        Context context4 = context3;
                        ave aveVar2 = aveVar;
                        long j6 = j4;
                        String str2 = str;
                        final oqd oqdVar3 = oqdVar2;
                        final cwc cwcVar3 = cwcVar2;
                        final long j7 = j5;
                        final h1d h1dVar3 = h1dVar2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        d41 Y = (R == null || R.visibleDialog != null) ? d41.Y() : d41.b0(R);
                        byte b = 0;
                        if (!(tLObject2 instanceof uqd)) {
                            if (bvbVar2 != null) {
                                if ("BALANCE_TOO_LOW".equals(bvbVar2.text)) {
                                    if (!rd7.w1(nvaVar2.a).n5()) {
                                        qjfVar3.a(Boolean.FALSE, null);
                                        nva.d0(context4, aveVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        dxa dxaVar = new dxa(context4, aveVar2, j6, 6, str2, new Runnable() { // from class: ava
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                nva.this.f(oqdVar3, cwcVar3, j7, h1dVar3, z3, qjfVar3);
                                            }
                                        }, 0L);
                                        dxaVar.setOnDismissListener(new kua((byte) 2, qjfVar3, zArr));
                                        dxaVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(bvbVar2.text)) {
                                    qjfVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            qjfVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, md6.a0(null, null, 2131743229, bvbVar2 != null ? bvbVar2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new tta(nvaVar2, (uqd) tLObject2, b));
                        nvaVar2.D = false;
                        nvaVar2.E = true;
                        nvaVar2.G = 0L;
                        nvaVar2.U();
                        nvaVar2.M(j7);
                        nvaVar2.Q(true);
                        qjfVar3.a(Boolean.TRUE, null);
                        m7g b2 = el0.a(nvaVar2.a).b();
                        if (b2 != null && b2.q(j7)) {
                            rd7.w1(nvaVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        rd7.w1(nvaVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || (h36Var = launchActivity.z0) == null) {
                            return;
                        }
                        h36Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new n29((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final cwc cwcVar, final boolean z, final boolean z2, final long j, final h1d h1dVar, final y3a y3aVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ave F = F();
        if (cwcVar == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: yta
                @Override // java.lang.Runnable
                public final void run() {
                    nva nvaVar = nva.this;
                    boolean z3 = nvaVar.e;
                    y3a y3aVar2 = y3aVar;
                    if (z3) {
                        nvaVar.g(cwcVar, z, z2, j, h1dVar, y3aVar2);
                    } else {
                        nva.c("NO_BALANCE");
                        y3aVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = pth.k(this.a, j);
        final u0c u0cVar = new u0c();
        u0cVar.hide_name = z;
        u0cVar.peer = rd7.w1(this.a).n1(j);
        u0cVar.gift_id = cwcVar.id;
        u0cVar.include_upgrade = z2;
        if (h1dVar != null && !TextUtils.isEmpty(h1dVar.text)) {
            u0cVar.message = h1dVar;
        }
        whe wheVar = new whe();
        JSONObject u = xx0.u(F, false);
        if (u != null) {
            vpb vpbVar = new vpb();
            wheVar.theme_params = vpbVar;
            vpbVar.data = u.toString();
        }
        wheVar.invoice = u0cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(wheVar, new RequestDelegate() { // from class: zta
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final bvb bvbVar) {
                final nva nvaVar = nva.this;
                final y3a y3aVar2 = y3aVar;
                final u0c u0cVar2 = u0cVar;
                final Context context3 = context2;
                final ave aveVar = F;
                final String str = k;
                final cwc cwcVar2 = cwcVar;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final h1d h1dVar2 = h1dVar;
                pm.h3(new Runnable() { // from class: gua
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof oqd;
                        final y3a y3aVar3 = y3aVar2;
                        if (!z5) {
                            bvb bvbVar2 = bvbVar;
                            nva.c(bvbVar2 == null ? "NO_PAYMENT_FORM" : bvbVar2.text);
                            y3aVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        oqd oqdVar = (oqd) tLObject2;
                        fje fjeVar = new fje();
                        fjeVar.form_id = oqdVar.form_id;
                        fjeVar.invoice = u0cVar2;
                        ArrayList<d8c> arrayList = oqdVar.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            d8c d8cVar = arrayList.get(i);
                            i++;
                            j3 += d8cVar.amount;
                        }
                        final nva nvaVar2 = nva.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nvaVar2.a);
                        final Context context4 = context3;
                        final ave aveVar2 = aveVar;
                        final String str2 = str;
                        final cwc cwcVar3 = cwcVar2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final h1d h1dVar3 = h1dVar2;
                        connectionsManager.sendRequest(fjeVar, new RequestDelegate() { // from class: nua
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final bvb bvbVar3) {
                                final nva nvaVar3 = nva.this;
                                final y3a y3aVar4 = y3aVar3;
                                final Context context5 = context4;
                                final ave aveVar3 = aveVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final cwc cwcVar4 = cwcVar3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final h1d h1dVar4 = h1dVar3;
                                pm.h3(new Runnable() { // from class: iua
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r9v5 */
                                    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r9v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        h36 h36Var;
                                        ?? r9;
                                        nva nvaVar4 = nva.this;
                                        TLObject tLObject4 = tLObject3;
                                        bvb bvbVar4 = bvbVar3;
                                        y3a y3aVar5 = y3aVar4;
                                        Context context6 = context5;
                                        ave aveVar4 = aveVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        cwc cwcVar5 = cwcVar4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        h1d h1dVar5 = h1dVar4;
                                        e R = LaunchActivity.R();
                                        d41 Y = (R == null || R.visibleDialog != null) ? d41.Y() : d41.b0(R);
                                        if (!(tLObject4 instanceof uqd)) {
                                            if (bvbVar4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(bvbVar4.text)) {
                                                    if (!rd7.w1(nvaVar4.a).n5()) {
                                                        y3aVar5.a(Boolean.FALSE, null);
                                                        nva.d0(context6, aveVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        dxa dxaVar = new dxa(context6, aveVar4, j7, 6, str5, new oua(nvaVar4, zArr, cwcVar5, z10, z11, j8, h1dVar5, y3aVar5), 0L);
                                                        dxaVar.setOnDismissListener(new ch(y3aVar5, zArr, (byte) 16));
                                                        dxaVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(bvbVar4.text)) {
                                                    y3aVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(bvbVar4.text)) {
                                                    y3aVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            y3aVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, md6.a0(null, null, 2131743229, bvbVar4 != null ? bvbVar4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new tta(nvaVar4, (uqd) tLObject4, (byte) 3));
                                        nvaVar4.D = false;
                                        nvaVar4.E = true;
                                        nvaVar4.G = 0L;
                                        nvaVar4.U();
                                        nvaVar4.M(j8);
                                        nvaVar4.Q(true);
                                        y3aVar5.a(Boolean.TRUE, null);
                                        m7g b = el0.a(nvaVar4.a).b();
                                        if (b != null && b.q(j8)) {
                                            rd7.w1(nvaVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (cwcVar5 == null || !cwcVar5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = cwcVar5.per_user_remains - 1;
                                            cwcVar5.per_user_remains = i2;
                                            spannableStringBuilder = pm.X2(md6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            nlb P0 = rd7.w1(nvaVar4.a).P0(j9);
                                            if (P0 != null) {
                                                P0.stargifts_count++;
                                                P0.flags2 |= 262144;
                                                rd7.w1(nvaVar4.a).g4(P0);
                                            }
                                            if (R instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) R;
                                                if (profileActivity.a() == j8) {
                                                    as8 as8Var = profileActivity.R;
                                                    if (as8Var != null) {
                                                        as8Var.T1(true);
                                                        profileActivity.R.m1(14);
                                                        r9 = 0;
                                                        profileActivity.H3(false);
                                                    } else {
                                                        r9 = 0;
                                                    }
                                                    d41 b0 = d41.b0(R);
                                                    dsb dsbVar = cwcVar5.sticker;
                                                    String M0 = md6.M0(2131744526, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r9] = str4;
                                                        spannableStringBuilder = pm.X2(md6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(dsbVar, M0, spannableStringBuilder).k(r9);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new sa7((Object) profileActivity2, (Object) cwcVar5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            R.presentFragment(profileActivity2);
                                        } else if ((R instanceof ku1) && ((ku1) R).a() == j8) {
                                            d41 b02 = d41.b0(R);
                                            dsb dsbVar2 = cwcVar5.sticker;
                                            String M02 = md6.M0(2131744526, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = pm.X2(md6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(dsbVar2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            jq7 f = jq7.f(nvaVar4.a);
                                            int i3 = jq7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            jq7.f(nvaVar4.a).k(jq7.t, Long.valueOf(j8), bool);
                                            ku1 ra = ku1.ra(j8);
                                            ra.whenFullyVisible(new n29((Object) ra, (Object) cwcVar5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            R.presentFragment(ra);
                                        }
                                        rd7.w1(nvaVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || (h36Var = launchActivity.z0) == null) {
                                            return;
                                        }
                                        h36Var.c(true);
                                    }
                                });
                            }
                        });
                    }
                });
            }
        });
    }

    public final void g0(LaunchActivity launchActivity, long j, String str) {
        if (m().amount < j && j > 0) {
            new dxa(launchActivity, null, j, 4, str, new ud((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        w31 K = d41.b0(T2).K(R.raw.stars_topup, md6.M0(2131744378, null), md6.M0(2131744377, null), new hja((byte) 6));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        vyd vydVar = new vyd();
        int i = this.a;
        vydVar.user_id = rd7.w1(i).s1(j);
        if (j2 != 0) {
            vydVar.parent_peer = rd7.w1(i).n1(j2);
        }
        vydVar.refund_charged = z;
        vydVar.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(vydVar, new RequestDelegate() { // from class: rua
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                pm.h3(new ze7(nva.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, hnb hnbVar, qjf qjfVar) {
        if (hnbVar == null || hnbVar.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        ave F = F();
        long j = hnbVar.subscription_pricing.amount;
        if (context2 != null) {
            int i = yhf.w0;
            byte b = 0;
            boolean[] zArr = {false};
            xua xuaVar = new xua(this, j, i, zArr, qjfVar, context2, F, hnbVar, str);
            npa npaVar = new npa(this, zArr, qjfVar);
            ny0 g = s98.g(1, F, context2, false);
            LinearLayout j2 = s98.j(context2, 1);
            j2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new uwa(context2, 40, 0), f2i.c(-1.0f, -1));
            vf0 vf0Var = new vf0(context2);
            vf0Var.setRoundRadius(pm.M(80.0f));
            md0 md0Var = new md0((ave) null);
            md0Var.r(hnbVar.color);
            String str2 = hnbVar.title;
            md0Var.A = true;
            md0Var.n = (byte) 0;
            md0Var.m = false;
            md0.a(str2, null, null, md0Var.q);
            TLRPC.Photo photo = hnbVar.photo;
            if (photo != null) {
                vf0Var.m(vo5.h(sc4.y(photo.sizes, pm.M(80.0f), false, null, false), hnbVar.photo), "80_80", md0Var, hnbVar);
            } else {
                vf0Var.setImageDrawable(md0Var);
            }
            frameLayout.addView(vf0Var, f2i.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = eve.b5;
            fwe.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, f2i.e(26, 26, 17));
            imageView.setTranslationX(pm.M(26.0f));
            imageView.setTranslationY(pm.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, f2i.e(26, 26, 17));
            imageView2.setTranslationX(pm.M(26.0f));
            imageView2.setTranslationY(pm.M(26.0f));
            cxa cxaVar = new cxa(i, F, context2);
            bai.a(cxaVar);
            cxaVar.setOnClickListener(new mwa(cxaVar, b));
            frameLayout.addView(cxaVar, f2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, f2i.r(-1, jq7.B1, 7));
            TextView k = s98.k(context2, 1, 20.0f);
            k.setTypeface(pm.o());
            int i3 = eve.d5;
            qm8.y(k, i3, F, null, 2131744426);
            k.setGravity(17);
            TextView i4 = dja.i(j2, k, f2i.t(-2, -2, 1, 0, 8, 0, 0), context2);
            i4.setTextSize(1, 14.0f);
            fwe.X(i4, i3, F);
            jyc jycVar = hnbVar.subscription_pricing;
            int i5 = jycVar.period;
            if (i5 == 2592000) {
                i4.setText(pm.X2(md6.G((int) jycVar.amount, "StarsSubscribeText", hnbVar.title)));
            } else {
                i4.setText(pm.X2(md6.G((int) jycVar.amount, "StarsSubscribeTextTest", hnbVar.title, i5 == 300 ? "5 minutes" : "a minute")));
            }
            i4.setMaxWidth(yh5.a(i4.getText(), i4.getPaint()));
            i4.setGravity(17);
            j2.addView(i4, f2i.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(hnbVar.about)) {
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 14.0f);
                fwe.X(textView, i3, F);
                textView.setText(lw3.m(hnbVar.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setGravity(17);
                j2.addView(textView, f2i.t(-2, -2, 1, 0, 6, 0, 22));
            }
            e61 e61Var = new e61(F, context2, true);
            e61Var.i(md6.M0(2131744435, null), false, true);
            j2.addView(e61Var, f2i.o(-1, 48));
            x76 x76Var = new x76(context2, F);
            x76Var.setText(pm.S2(md6.M0(2131744434, null), -1, 0, new wg1(context2, (byte) 19), null));
            x76Var.setGravity(17);
            x76Var.setTextSize(1, 13.0f);
            fwe.X(x76Var, eve.v6, F);
            fwe.G(x76Var, eve.Rc, F);
            j2.addView(x76Var, f2i.t(-1, -2, 49, 14, 14, 14, 6));
            g.Q = j2;
            e61Var.setOnClickListener(new zy4(xuaVar, g, e61Var, (byte) 22));
            g.setOnDismissListener(new vc8(npaVar, (byte) 9));
            g.G(i2);
            e T2 = LaunchActivity.T();
            if (!pm.S1() && T2 != null && !pm.w1(T2)) {
                g.U(T2);
            }
            g.show();
        }
    }

    public final void j0(ayc aycVar) {
        ayc aycVar2 = this.f;
        aycVar2.getClass();
        int i = jq7.E3;
        int i2 = this.a;
        if (aycVar == null || aycVar2.amount != aycVar.amount || aycVar2.nanos != aycVar.nanos) {
            this.f = aycVar;
            this.g = 0L;
            jq7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            jq7.f(i2).k(i, new Object[0]);
        }
    }

    public final btc k(long j) {
        cwc cwcVar;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i >= longSparseArray.size()) {
                return null;
            }
            eva evaVar = (eva) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < evaVar.l.size(); i2++) {
                btc btcVar = (btc) evaVar.l.get(i2);
                if (btcVar != null && (cwcVar = btcVar.gift) != null && cwcVar.id == j) {
                    return btcVar;
                }
            }
            i++;
        }
    }

    public final void k0(final n57 n57Var, final long j, final Runnable runnable, final boolean z) {
        int i;
        if (n57Var == null) {
            runnable.run();
            return;
        }
        final long E0 = n57.E0(n57Var.k);
        final int j1 = n57Var.j1();
        yec yecVar = (yec) n57Var.k.media;
        d9e d9eVar = new d9e();
        int i2 = this.a;
        d9eVar.peer = rd7.w1(i2).n1(E0);
        d9eVar.flags |= 32768;
        d9eVar.schedule_date = n57Var.k.date;
        d9eVar.id = j1;
        m1c m1cVar = new m1c();
        m1cVar.stars_amount = j;
        byte b = 0;
        int i3 = 0;
        while (i3 < yecVar.extended_media.size()) {
            zdc zdcVar = yecVar.extended_media.get(i3);
            if (!(zdcVar instanceof aec)) {
                runnable.run();
                return;
            }
            fec fecVar = ((aec) zdcVar).media;
            if (fecVar instanceof zec) {
                o1c o1cVar = new o1c();
                h3c h3cVar = new h3c(b);
                TLRPC.Photo photo = ((zec) fecVar).photo;
                i = i3;
                h3cVar.id = photo.id;
                h3cVar.access_hash = photo.access_hash;
                h3cVar.file_reference = photo.file_reference;
                o1cVar.id = h3cVar;
                m1cVar.extended_media.add(o1cVar);
            } else {
                i = i3;
                if (fecVar instanceof kec) {
                    f1c f1cVar = new f1c();
                    izb izbVar = new izb((byte) 0);
                    dsb dsbVar = ((kec) fecVar).document;
                    izbVar.id = dsbVar.id;
                    izbVar.access_hash = dsbVar.access_hash;
                    izbVar.file_reference = dsbVar.file_reference;
                    f1cVar.id = izbVar;
                    m1cVar.extended_media.add(f1cVar);
                }
            }
            i3 = i + 1;
            b = 0;
        }
        d9eVar.media = m1cVar;
        ConnectionsManager.getInstance(i2).sendRequest(d9eVar, new RequestDelegate() { // from class: uua
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                pm.h3(new xf7(nva.this, tLObject, runnable, bvbVar, z, E0, j1, n57Var, j));
            }
        });
    }

    public final ayc m() {
        return n(null, true, false);
    }

    public final ayc n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            qie qieVar = new qie();
            qieVar.ton = this.b;
            qieVar.peer = new a3c();
            ConnectionsManager.getInstance(this.a).sendRequest(qieVar, new fja(this, runnable, (byte) 7));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        wk n = wk.n(this.f);
        return wk.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final wk p() {
        wk m = wk.m(m());
        if (m == null) {
            return wk.j(0L, this.b ? xk.b : xk.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new lie(), new qua(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new mie(), new qua(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new sie(), new qua(this, (byte) 1));
        return this.j;
    }

    public final long x(n57 n57Var) {
        Long l;
        lva lvaVar = this.B;
        if (lvaVar != null && lvaVar.a.equals(gva.b(n57Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long E1 = n57Var == null ? null : n57Var.E1();
        if (E1 != null) {
            return E1.longValue();
        }
        Long B1 = rd7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(gva gvaVar, sfc sfcVar) {
        ArrayList<wfc> arrayList;
        Long l;
        lva lvaVar = this.B;
        if (lvaVar != null && lvaVar.a.equals(gvaVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (sfcVar != null && (arrayList = sfcVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                wfc wfcVar = arrayList.get(i);
                i++;
                wfc wfcVar2 = wfcVar;
                if (wfcVar2 != null && wfcVar2.my) {
                    if (wfcVar2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    ylc ylcVar = wfcVar2.peer_id;
                    if (ylcVar != null) {
                        l2 = Long.valueOf(pth.n(ylcVar));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = rd7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, xjf xjfVar) {
        xwd xwdVar = new xwd();
        int i = this.a;
        xwdVar.user_id = rd7.w1(i).s1(j);
        if (j2 != 0) {
            xwdVar.parent_peer = rd7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(xwdVar, new nh1(xjfVar, (byte) 2));
    }
}
