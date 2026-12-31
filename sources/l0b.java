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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l0b {
    public static volatile l0b[][] S = (l0b[][]) Array.newInstance((Class<?>) l0b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public j0b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public g0b N;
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
    public xxc f = zbi.b(0);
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

    public l0b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static wue F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static l0b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, wk wkVar) {
        return wkVar == null || u(i, wkVar.a).p().b >= wkVar.b;
    }

    public static void c(String str) {
        e R = LaunchActivity.R();
        ((R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R)).Q(R.raw.error, 36, j41.W(str)).j();
    }

    public static void d0(Context context, wue wueVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(2131744478, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131744479, null);
        c50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static boolean h(etc etcVar, etc etcVar2) {
        int i = etcVar.flags;
        if ((i & 2048) == 0 || (etcVar2.flags & 2048) == 0 || etcVar.saved_id != etcVar2.saved_id) {
            return ((i & 8) == 0 || (etcVar2.flags & 8) == 0 || etcVar.msg_id != etcVar2.msg_id) ? false : true;
        }
        return true;
    }

    public static hwc i(ArrayList arrayList, Class cls) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hwc hwcVar = (hwc) obj;
            if (cls.isInstance(hwcVar)) {
                return (hwc) cls.cast(hwcVar);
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
            hwc hwcVar = (hwc) obj;
            if (cls.isInstance(hwcVar)) {
                arrayList2.add((hwc) cls.cast(hwcVar));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof wee) {
            return ((wee) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof vee) {
            return ((vee) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof c9e) {
            return ((c9e) tLObject).allow_paid_stars / r4.id.size();
        }
        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            return ((TLRPC.TL_messages_sendMedia) tLObject).allow_paid_stars;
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

    public static l0b t(int i) {
        return v(i, false);
    }

    public static l0b u(int i, xk xkVar) {
        return v(i, xkVar == xk.b);
    }

    public static l0b v(int i, boolean z) {
        l0b l0bVar;
        l0b l0bVar2 = S[z ? 1 : 0][i];
        if (l0bVar2 != null) {
            return l0bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            l0bVar = S[z ? 1 : 0][i];
            if (l0bVar == null) {
                l0b[] l0bVarArr = S[z ? 1 : 0];
                l0b l0bVar3 = new l0b(i, z);
                l0bVarArr[i] = l0bVar3;
                l0bVar = l0bVar3;
            }
        }
        return l0bVar;
    }

    public final long A(int i, long j) {
        j0b j0bVar = this.B;
        if (j0bVar == null) {
            return 0L;
        }
        e0b e0bVar = j0bVar.a;
        if (e0bVar.a == j && e0bVar.b == i && j0bVar.l) {
            return j0bVar.h;
        }
        return 0L;
    }

    public final long B(z77 z77Var) {
        fac facVar;
        if (z77Var == null || (facVar = z77Var.k) == null) {
            return 0L;
        }
        return ((facVar.isThreadMessage || z77Var.y3()) && z77Var.k.fwd_from != null) ? A(z77Var.k.fwd_from.saved_from_msg_id, z77Var.d1()) : A(z77Var.j1(), z77.E0(z77Var.k));
    }

    public final b0b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        b0b b0bVar = (b0b) longSparseArray.get(j);
        if (b0bVar != null || !z) {
            return b0bVar;
        }
        b0b b0bVar2 = new b0b(this.a, j);
        longSparseArray.put(j, b0bVar2);
        return b0bVar2;
    }

    public final c0b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        c0b c0bVar = (c0b) longSparseArray.get(j);
        if (c0bVar != null || !z) {
            return c0bVar;
        }
        c0b c0bVar2 = new c0b(this.a, j, true);
        longSparseArray.put(j, c0bVar2);
        return c0bVar2;
    }

    public final void E(fwc fwcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, yjf yjfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        wue F = F();
        if (fwcVar == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new bu0((Object) this, (Object) yjfVar, (Object) fwcVar, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        r2c r2cVar = new r2c();
        r2cVar.slug = fwcVar.slug;
        r2cVar.to_id = gg7.w1(this.a).n1(j);
        r2cVar.ton = this.b;
        r2cVar.message = tL_textWithEntities;
        r2cVar.show_name = !z;
        ohe oheVar = new ohe();
        JSONObject u = cy0.u(F, false);
        if (u != null) {
            nub nubVar = new nub();
            oheVar.theme_params = nubVar;
            nubVar.data = u.toString();
        }
        oheVar.invoice = r2cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(oheVar, new boa(this, yjfVar, (byte) 7));
    }

    public final fwc G(long j) {
        U();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            fwc fwcVar = (fwc) arrayList.get(i);
            if (fwcVar.id == j) {
                return fwcVar;
            }
            i++;
        }
    }

    public final void H(long j, yjf yjfVar) {
        lrd lrdVar = (lrd) this.M.get(Long.valueOf(j));
        if (lrdVar != null) {
            yjfVar.a(lrdVar);
            return;
        }
        aie aieVar = new aie();
        aieVar.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(aieVar, new ec7((Object) this, j, (Object) yjfVar, (byte) 17));
    }

    public final void J(y5c y5cVar, yjf yjfVar) {
        bf bfVar = new bf(3, null, a.b);
        bfVar.r(200L);
        the theVar = new the();
        theVar.stargift.add(y5cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(theVar, new gv0((Object) this, (Object) bfVar, (Object) y5cVar, (Object) yjfVar, (byte) 22));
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
        c0b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        b0b b0bVar = (b0b) this.K.get(j);
        if (b0bVar != null) {
            b0bVar.g();
        }
    }

    public final void N(t8d t8dVar) {
        if (t8dVar != null) {
            long j = t8dVar.id;
            c0b D = D(j, false);
            if (D != null && D.n != t8dVar.stargifts_count) {
                D.k(false);
            }
            b0b b0bVar = (b0b) this.K.get(j);
            if (b0bVar != null) {
                b0bVar.g();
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
            if (((c0b) longSparseArray.valueAt(i)).j(str)) {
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
            b0b b0bVar = (b0b) longSparseArray2.valueAt(i2);
            c0b c0bVar = b0bVar.g;
            boolean z = c0bVar != null && c0bVar.j(str);
            Iterator it = b0bVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((c0b) it.next()).j(str);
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
        gg7.w1(i).o4(arrayList2, true);
        gg7.w1(i).h4(arrayList3, true);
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
        ws7.f(i).k(ws7.L3, new Object[0]);
        U();
    }

    public final void T(nrd nrdVar) {
        this.C = false;
        this.D = true;
        boolean z = nrdVar instanceof ord;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (!z) {
            if (nrdVar instanceof prd) {
                int i2 = this.F;
                long currentTimeMillis = System.currentTimeMillis();
                this.G = currentTimeMillis;
                wi7 c0 = wi7.c0(i);
                c0.a.b(new lh7(c0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        ord ordVar = (ord) nrdVar;
        gg7.w1(i).o4(ordVar.users, false);
        gg7.w1(i).h4(ordVar.chats, false);
        wi7.c0(i).s1(ordVar.users, ordVar.chats, true, true);
        arrayList.clear();
        arrayList.addAll(ordVar.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new vn((byte) 17)), new vn((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new vn((byte) 19)));
        this.F = ordVar.hash;
        this.G = System.currentTimeMillis();
        ws7.f(i).k(ws7.L3, new Object[0]);
        ArrayList<fwc> arrayList4 = ordVar.gifts;
        int i3 = this.F;
        long j = this.G;
        wi7 c02 = wi7.c0(i);
        c02.a.b(new lh7(c02, arrayList4, i3, j));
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
                pk9 pk9Var = new pk9(this, (byte) 14);
                cie cieVar = new cie();
                cieVar.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(cieVar, new oka(pk9Var, b));
                return;
            }
            uv9 uv9Var = new uv9(this, (byte) 19);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            wi7 c0 = wi7.c0(i);
            c0.a.b(new iza(c0, arrayList3, arrayList2, arrayList, uv9Var, (byte) 1));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        jie jieVar = new jie();
        jieVar.peer = new q4c();
        String str = this.w;
        jieVar.offset = str;
        if (str == null) {
            jieVar.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(jieVar, new oza(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        lie lieVar = new lie();
        lieVar.ton = this.b;
        lieVar.peer = new q4c();
        lieVar.inbound = i == 1;
        lieVar.outbound = i == 2;
        String str = this.s[i];
        lieVar.offset = str;
        if (str == null) {
            lieVar.offset = "";
        }
        lieVar.limit = 50;
        ConnectionsManager.getInstance(this.a).sendRequest(lieVar, new f22(this, i, (byte) 6));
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
    public final void X(z77 z77Var, g2c g2cVar, kqd kqdVar, Runnable runnable, yjf yjfVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        sy0 sy0Var;
        sf9 sf9Var;
        xza xzaVar;
        z77 z77Var2;
        int i;
        float f;
        ?? r2;
        ViewGroup viewGroup;
        fac facVar;
        String str2;
        boolean z3;
        egc egcVar;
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
        s8d b2;
        jfc jfcVar;
        bnc bncVar;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        fac facVar2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        u1b u1bVar;
        ViewGroup viewGroup4;
        tq5 tq5Var;
        bnc bncVar2;
        if (kqdVar == null || kqdVar.invoice == null) {
            return;
        }
        gg7.w1(this.a).o4(kqdVar.users, false);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        wue F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new kx9(this, runnable, z77Var, g2cVar, kqdVar, yjfVar, (byte) 12));
                return;
            }
            ArrayList<i9c> arrayList = kqdVar.invoice.prices;
            int size = arrayList.size();
            int i7 = 0;
            long j3 = 0;
            while (i7 < size) {
                i9c i9cVar = arrayList.get(i7);
                i7++;
                j3 += i9cVar.amount;
            }
            if (z77Var == null || z77Var.D != 29) {
                j = kqdVar.bot_id;
            } else {
                fac facVar3 = z77Var.k;
                jfc jfcVar2 = facVar3.fwd_from;
                j = (jfcVar2 == null || (bncVar2 = jfcVar2.from_id) == null) ? z77.E0(facVar3) : nth.n(bncVar2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                s8d b22 = gg7.w1(i8).b2(Long.valueOf(j4));
                String r = iif.r(b22);
                z2 = !iif.v(b22);
                str = r;
                z = false;
                j2 = j3;
            } else {
                gg7 w1 = gg7.w1(i8);
                z = false;
                j2 = j3;
                iqb O0 = w1.O0(Long.valueOf(-j4));
                str = O0 == null ? "" : O0.title;
                z2 = false;
            }
            String str4 = kqdVar.title;
            runnable.run();
            int i9 = kqdVar.invoice.subscription_period;
            boolean[] zArr = new boolean[1];
            zArr[z ? 1 : 0] = z;
            int i10 = this.a;
            ocd ocdVar = kqdVar.photo;
            long j5 = j2;
            xza xzaVar2 = new xza(this, j5, zArr, yjfVar, context2, F, z2, str, z77Var, g2cVar, kqdVar, i9, j4);
            sf9 sf9Var2 = new sf9(this, zArr, yjfVar);
            sy0 g = dd8.g(1, F, context2, false);
            s8d b23 = gg7.w1(i10).b2(Long.valueOf(j4));
            LinearLayout j6 = dd8.j(context2, 1);
            j6.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new t1b(context2, 40, 0), g2i.c(-1.0f, -1));
            if (z77Var == null || (facVar2 = z77Var.k) == null || !(facVar2.media instanceof egc)) {
                sy0Var = g;
                sf9Var = sf9Var2;
                xzaVar = xzaVar2;
                z77Var2 = z77Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (ocdVar != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    wf0 wf0Var = new wf0(context2);
                    wf0Var.setRoundRadius(pm.M(18.0f));
                    wf0Var.q(tq5.p(o6g.c(ocdVar)), "80_80", null, null);
                    frameLayout2.addView(wf0Var, g2i.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, g2i.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(pm.r1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(n2b.d1("XTR ".concat(rf6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(pm.M(5.33f), 0, pm.M(5.33f), 0);
                    textView.setBackground(ave.Z(pm.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = pm.M(20.0f);
                    int i11 = ave.b5;
                    ShapeDrawable Z = ave.Z(M, ave.u0(i11, F));
                    xve M2 = bwe.M(i11);
                    frameLayout3.setBackground(Z);
                    bwe.j(frameLayout3, Z, M2, null, F);
                    frameLayout3.setPadding(pm.M(1.33f), pm.M(1.33f), pm.M(1.33f), pm.M(1.33f));
                    frameLayout3.addView(textView, g2i.r(-2, 16, ws7.D1));
                    frameLayout2.addView(frameLayout3, g2i.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    b2b b2bVar = new b2b(i10, F, context2);
                    u8i.a(b2bVar);
                    b2bVar.setOnClickListener(new k1b(b2bVar, r2));
                    viewGroup.addView(b2bVar, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, g2i.r(-1, ws7.B1, 7));
                    TextView k = dd8.k(context2, r2, f);
                    k.setTypeface(pm.o());
                    int i12 = ave.d5;
                    bwe.X(k, i12, F);
                    if (i <= 0) {
                        if (ocdVar != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = rf6.M0(2131744533, null);
                        }
                        k.setText(wx3.m(M0, k.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        k.setText(wx3.m(ocdVar != null ? str4 : rf6.M0(2131744540, null), k.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    ws7.i(k);
                    k.setGravity(17);
                    j6.addView(k, g2i.t(-2, -2, 1, 0, ocdVar == null ? -8 : 8, 0, 0));
                    if (ocdVar != null) {
                        LinearLayout j7 = dd8.j(context2, 0);
                        int M3 = pm.M(28.0f);
                        int i13 = ave.U6;
                        Drawable Z2 = ave.Z(M3, ave.u0(i13, F));
                        xve M4 = bwe.M(i13);
                        j7.setBackground(Z2);
                        bwe.j(j7, Z2, M4, null, F);
                        wf0 wf0Var2 = new wf0(context2);
                        wf0Var2.setRoundRadius(pm.M(14.0f));
                        nd0 nd0Var = new nd0((wue) null);
                        nd0Var.p(b23);
                        wf0Var2.g(b23, nd0Var);
                        j7.addView(wf0Var2, g2i.o(28, 28));
                        TextView textView2 = new TextView(context2);
                        textView2.setTextSize(r2, 13.0f);
                        bwe.X(textView2, ave.A6, F);
                        textView2.setText(iif.r(b23));
                        j7.addView(textView2, g2i.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, g2i.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(r2, 14.0f);
                    bwe.X(textView3, i12, F);
                    if (z77Var2 == null && (facVar = z77Var2.k) != null && (facVar.media instanceof egc)) {
                        long E0 = z77.E0(facVar);
                        fac facVar4 = z77Var2.k;
                        if (facVar4 != null && (jfcVar = facVar4.fwd_from) != null && (bncVar = jfcVar.from_id) != null) {
                            E0 = nth.n(bncVar);
                        }
                        if (E0 < 0 && z77Var2.d1() > 0 && (b2 = gg7.w1(i10).b2(Long.valueOf(z77Var2.d1()))) != null && b2.bot) {
                            E0 = b2.id;
                        }
                        if (E0 >= 0) {
                            s8d b24 = gg7.w1(i10).b2(Long.valueOf(E0));
                            str2 = iif.r(b24);
                            if (b24 != null && b24.bot) {
                                z3 = r2;
                                egcVar = (egc) z77Var2.k.media;
                                i3 = 0;
                                int i14 = 0;
                                for (i2 = 0; i2 < egcVar.extended_media.size(); i2++) {
                                    gfc gfcVar = egcVar.extended_media.get(i2);
                                    if (gfcVar instanceof ifc) {
                                        if ((((ifc) gfcVar).flags & 4) != 0) {
                                            z4 = r2;
                                        }
                                        z4 = false;
                                    } else {
                                        if (gfcVar instanceof hfc) {
                                            z4 = ((hfc) gfcVar).media instanceof rfc;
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
                                        G4 = rf6.M0(2131744549, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = rf6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = rf6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = rf6.M0(2131744548, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = rf6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = rf6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = rf6.M0(2131744549, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = rf6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M02 = i3 == r2 ? rf6.M0(2131744548, null) : rf6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M02;
                                    objArr3[2] = str2;
                                    G2 = rf6.G(i17, str5, objArr3);
                                }
                                textView3.setText(pm.X2(G2));
                            }
                        } else {
                            iqb O02 = gg7.w1(i10).O0(Long.valueOf(-E0));
                            str2 = O02 != null ? O02.title : "";
                        }
                        z3 = false;
                        egcVar = (egc) z77Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < egcVar.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView3.setText(pm.X2(G2));
                    } else if (i <= 0) {
                        String r3 = iif.r(b23);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView3.setText(pm.X2(rf6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = iif.r(b23);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView3.setText(pm.X2(rf6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView3.setMaxWidth(wj5.a(textView3.getText(), textView3.getPaint()));
                    textView3.setGravity(17);
                    j6.addView(textView3, g2i.t(-2, -2, 1, 0, 6, 0, 18));
                    k61 k61Var = new k61(F, context2, r2);
                    if (i <= 0) {
                        k61Var.i(n2b.c1(pm.X2(rf6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        k61Var.i(n2b.c1(pm.X2(rf6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(k61Var, g2i.c(48.0f, -1));
                    aa6 aa6Var = new aa6(context2, F);
                    bwe.X(aa6Var, ave.t6, F);
                    bwe.G(aa6Var, ave.Rc, F);
                    aa6Var.setTextSize(r2, 14.0f);
                    aa6Var.setText(pm.S2(rf6.M0(i <= 0 ? 2131744537 : 2131744544, null), -1, 0, new ch1(context2, (byte) 20), null));
                    aa6Var.setGravity(17);
                    j6.addView(aa6Var, g2i.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    sy0 sy0Var2 = sy0Var;
                    sy0Var2.Q = j6;
                    k61Var.setOnClickListener(new v05(xzaVar, sy0Var2, k61Var, (byte) 23));
                    sy0Var2.setOnDismissListener(new of8(sf9Var, (byte) 10));
                    sy0Var2.D();
                    sy0Var2.show();
                }
                wf0 wf0Var3 = new wf0(context2);
                wf0Var3.setRoundRadius(pm.M(80.0f));
                nd0 nd0Var2 = new nd0((wue) null);
                nd0Var2.p(b23);
                wf0Var3.g(b23, nd0Var2);
                viewGroup5.addView(wf0Var3, g2i.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                u1b u1bVar2 = new u1b(context2, context2);
                u1bVar2.setRoundRadius(pm.M(24.0f));
                egc egcVar2 = (egc) z77Var.k.media;
                if (egcVar2.extended_media.isEmpty()) {
                    sy0Var = g;
                    sf9Var = sf9Var2;
                    xzaVar = xzaVar2;
                    z77Var2 = z77Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    gfc gfcVar2 = egcVar2.extended_media.get(0);
                    if (gfcVar2 instanceof ifc) {
                        tq5Var = tq5.f(((ifc) gfcVar2).thumb, z77Var.k);
                        u1bVar = u1bVar2;
                        sf9Var = sf9Var2;
                    } else {
                        if (gfcVar2 instanceof hfc) {
                            mfc mfcVar = ((hfc) gfcVar2).media;
                            if (mfcVar instanceof fgc) {
                                u1bVar = u1bVar2;
                                sf9Var = sf9Var2;
                                tq5Var = tq5.j(le4.y(mfcVar.photo.sizes, pm.M(80.0f), true, null, false), mfcVar.photo);
                            } else {
                                u1bVar = u1bVar2;
                                sf9Var = sf9Var2;
                                if (mfcVar instanceof rfc) {
                                    tq5Var = tq5.d(le4.y(mfcVar.document.thumbs, pm.M(80.0f), true, null, false), mfcVar.document);
                                }
                            }
                        } else {
                            u1bVar = u1bVar2;
                            sf9Var = sf9Var2;
                        }
                        viewGroup4 = frameLayout;
                        tq5Var = null;
                        sy0Var = g;
                        xzaVar = xzaVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        u1bVar2 = u1bVar;
                        u1bVar2.k(tq5Var, "80_80_b2", null, null, null, z77Var);
                        z77Var2 = z77Var;
                    }
                    viewGroup4 = frameLayout;
                    sy0Var = g;
                    xzaVar = xzaVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    u1bVar2 = u1bVar;
                    u1bVar2.k(tq5Var, "80_80_b2", null, null, null, z77Var);
                    z77Var2 = z77Var;
                }
                viewGroup3.addView(u1bVar2, g2i.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            b2b b2bVar2 = new b2b(i10, F, context2);
            u8i.a(b2bVar2);
            b2bVar2.setOnClickListener(new k1b(b2bVar2, r2));
            viewGroup.addView(b2bVar2, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, g2i.r(-1, ws7.B1, 7));
            TextView k2 = dd8.k(context2, r2, f);
            k2.setTypeface(pm.o());
            int i122 = ave.d5;
            bwe.X(k2, i122, F);
            if (i <= 0) {
            }
            ws7.i(k2);
            k2.setGravity(17);
            j6.addView(k2, g2i.t(-2, -2, 1, 0, ocdVar == null ? -8 : 8, 0, 0));
            if (ocdVar != null) {
            }
            TextView textView32 = new TextView(context2);
            textView32.setTextSize(r2, 14.0f);
            bwe.X(textView32, i122, F);
            if (z77Var2 == null) {
            }
            if (i <= 0) {
            }
            textView32.setMaxWidth(wj5.a(textView32.getText(), textView32.getPaint()));
            textView32.setGravity(17);
            j6.addView(textView32, g2i.t(-2, -2, 1, 0, 6, 0, 18));
            k61 k61Var2 = new k61(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(k61Var2, g2i.c(48.0f, -1));
            aa6 aa6Var2 = new aa6(context2, F);
            bwe.X(aa6Var2, ave.t6, F);
            bwe.G(aa6Var2, ave.Rc, F);
            aa6Var2.setTextSize(r2, 14.0f);
            aa6Var2.setText(pm.S2(rf6.M0(i <= 0 ? 2131744537 : 2131744544, null), -1, 0, new ch1(context2, (byte) 20), null));
            aa6Var2.setGravity(17);
            j6.addView(aa6Var2, g2i.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            sy0 sy0Var22 = sy0Var;
            sy0Var22.Q = j6;
            k61Var2.setOnClickListener(new v05(xzaVar, sy0Var22, k61Var2, (byte) 23));
            sy0Var22.setOnDismissListener(new of8(sf9Var, (byte) 10));
            sy0Var22.D();
            sy0Var22.show();
        }
    }

    public final void Y(final z77 z77Var, final g2c g2cVar, final kqd kqdVar, final yjf yjfVar) {
        long j;
        String str;
        s8d b2;
        jfc jfcVar;
        bnc bncVar;
        if (kqdVar != null) {
            final Context context = a.b;
            final wue F = F();
            if (context == null) {
                return;
            }
            ArrayList<i9c> arrayList = kqdVar.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                i9c i9cVar = arrayList.get(i);
                i++;
                j2 += i9cVar.amount;
            }
            if (z77Var != null) {
                fac facVar = z77Var.k;
                j = (facVar == null || (jfcVar = facVar.fwd_from) == null || (bncVar = jfcVar.from_id) == null) ? z77.E0(facVar) : nth.n(bncVar);
                if (j < 0 && z77Var.d1() > 0 && (b2 = gg7.w1(this.a).b2(Long.valueOf(z77Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = kqdVar.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = iif.r(gg7.w1(i2).b2(Long.valueOf(j3)));
            } else {
                iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j3));
                str = O0 == null ? "" : O0.title;
            }
            final String str2 = str;
            final String str3 = kqdVar.title;
            final int i3 = kqdVar.invoice.subscription_period;
            xie xieVar = new xie();
            xieVar.form_id = kqdVar.form_id;
            xieVar.invoice = g2cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(xieVar, new RequestDelegate() { // from class: qya
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    final l0b l0bVar = l0b.this;
                    final yjf yjfVar2 = yjfVar;
                    final z77 z77Var2 = z77Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final g2c g2cVar2 = g2cVar;
                    final long j5 = j3;
                    final wue wueVar = F;
                    final kqd kqdVar2 = kqdVar;
                    pm.h3(new Runnable() { // from class: cza
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            z77 z77Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            m56 m56Var;
                            fac facVar2;
                            l0b l0bVar2 = l0b.this;
                            TLObject tLObject2 = tLObject;
                            yjf yjfVar3 = yjfVar2;
                            z77 z77Var4 = z77Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            g2c g2cVar3 = g2cVar2;
                            long j7 = j5;
                            jxb jxbVar2 = jxbVar;
                            wue wueVar2 = wueVar;
                            kqd kqdVar3 = kqdVar2;
                            e R = LaunchActivity.R();
                            j41 Y = (R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R);
                            if (!(tLObject2 instanceof pqd)) {
                                if (jxbVar2 == null) {
                                    z77Var3 = z77Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(jxbVar2.text)) {
                                        if (!gg7.w1(l0bVar2.a).n5()) {
                                            yjfVar3.a(Boolean.FALSE);
                                            l0b.d0(context3, wueVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            c2b c2bVar = new c2b(context3, wueVar2, j6, 0, str6, new kx9(l0bVar2, zArr, z77Var4, g2cVar3, kqdVar3, yjfVar3, (byte) 11), j7);
                                            c2bVar.setOnDismissListener(new yy0(yjfVar3, zArr));
                                            c2bVar.show();
                                            return;
                                        }
                                    }
                                    z77Var3 = z77Var4;
                                    if ("FORM_EXPIRED".equals(jxbVar2.text)) {
                                        ohe oheVar = new ohe();
                                        JSONObject u = cy0.u(wueVar2, false);
                                        if (u != null) {
                                            nub nubVar = new nub();
                                            oheVar.theme_params = nubVar;
                                            nubVar.data = u.toString();
                                        }
                                        oheVar.invoice = g2cVar3;
                                        ConnectionsManager.getInstance(l0bVar2.a).sendRequest(oheVar, new zo0((Object) l0bVar2, (Object) z77Var3, (Object) g2cVar3, (Object) yjfVar3, (Object) Y, (byte) 17));
                                        return;
                                    }
                                }
                                yjfVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, jxbVar2 != null ? jxbVar2.text : "FAILED_SEND_STARS")).j();
                                if (z77Var3 != null) {
                                    iae iaeVar = new iae();
                                    iaeVar.peer = gg7.w1(l0bVar2.a).n1(j7);
                                    iaeVar.id.add(Integer.valueOf(z77Var3.j1()));
                                    ConnectionsManager.getInstance(l0bVar2.a).sendRequest(iaeVar, null);
                                    return;
                                }
                                return;
                            }
                            yjfVar3.a(Boolean.TRUE);
                            Utilities.d.b(new bza(l0bVar2, (pqd) tLObject2, (byte) 2));
                            if (z77Var4 != null && (facVar2 = z77Var4.k) != null && (facVar2.media instanceof egc)) {
                                Drawable e = c50.e(context3, R.drawable.star_small_inner);
                                String M0 = rf6.M0(2131744506, null);
                                SpannableStringBuilder X2 = pm.X2(rf6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                z31 z31Var = new z31(Y.X(), Y.c);
                                z31Var.a.setImageDrawable(e);
                                z31Var.b.setText(M0);
                                z31Var.c.setText(X2);
                                Y.b(z31Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, rf6.M0(2131744470, null), pm.X2(rf6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null && (m56Var = launchActivity.z0) != null) {
                                        m56Var.c(z);
                                    }
                                    if ((g2cVar3 instanceof u2c) || !(((u2c) g2cVar3).purpose instanceof n7c)) {
                                        l0bVar2.Q(true);
                                    }
                                    if (z77Var4 == null) {
                                        iae iaeVar2 = new iae();
                                        iaeVar2.peer = gg7.w1(l0bVar2.a).n1(j7);
                                        iaeVar2.id.add(Integer.valueOf(z77Var4.j1()));
                                        ConnectionsManager.getInstance(l0bVar2.a).sendRequest(iaeVar2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, rf6.M0(2131744572, null), pm.X2(rf6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                m56Var.c(z);
                            }
                            if (g2cVar3 instanceof u2c) {
                            }
                            l0bVar2.Q(true);
                            if (z77Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, bsb bsbVar, rjf rjfVar) {
        if (bsbVar == null || bsbVar.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        wue F = F();
        if (context != null) {
            long j = bsbVar.subscription_pricing.amount;
            String str2 = bsbVar.title;
            h2c h2cVar = new h2c();
            h2cVar.hash = str;
            xie xieVar = new xie();
            xieVar.form_id = bsbVar.subscription_form_id;
            xieVar.invoice = h2cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(xieVar, new zc7(this, rjfVar, j, str2, context, F, bsbVar, str));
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
            int j1 = ((z77) obj).j1();
            hashSet.add(Integer.valueOf(j1));
            if (this.Q.remove(Integer.valueOf(j1))) {
                this.R.put(Integer.valueOf(j1), new lea((Object) this, (Object) hashSet, (Object) runnable, (byte) 22));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        r5f r5fVar = gg7.w1(i).m4;
        fyb g = r5fVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            bm6 bm6Var = r5fVar.a;
            if (((ArrayList) bm6Var.f(j)) != null) {
                r5fVar.getMessagesStorage().I1(r5fVar.getConnectionsManager().getCurrentTime(), -j, (List) bm6Var.f(j), true);
            }
            ws7.f(i).k(ws7.U3, Long.valueOf(j2));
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
    public final void b(z77 z77Var) {
        boolean z;
        f84 f84Var;
        e T2;
        g0b g0bVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        fac facVar = z77Var.k;
        if (facVar != null) {
            long j = facVar.paid_message_stars;
            if (j <= 0 || z77.q3(facVar)) {
                return;
            }
            g0b g0bVar2 = this.N;
            if (g0bVar2 == null || g0bVar2.g <= 0 || !g0bVar2.m || g0bVar2.n || g0bVar2.o) {
                if (!sk.a0(this.a, z77.E0(z77Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(z77.E0(z77Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(z77.E0(z77Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int j1 = z77Var.j1();
                if (z) {
                    this.Q.add(Integer.valueOf(j1));
                }
                long E0 = z77.E0(z77Var.k);
                va vaVar = new va(this, z, (byte) 8);
                f84Var = new f84((Object) this, z, j1, (byte) 6);
                T2 = LaunchActivity.T();
                g0bVar = this.N;
                if (g0bVar != null && (g0bVar.o || g0bVar.n)) {
                    this.N = null;
                    g0bVar = null;
                }
                if (g0bVar == null) {
                    if (T2 == null || T2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        g0b g0bVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (g0bVar3.b == E0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (T2 != null || T2.isRemovingFromStack()) {
                    f84Var.run();
                }
                g0b g0bVar4 = this.N;
                if (g0bVar4 == null) {
                    g0bVar4 = new g0b(T2, E0);
                    this.N = g0bVar4;
                }
                a41 a41Var = g0bVar4.e;
                w31 w31Var = g0bVar4.d;
                f0b f0bVar = g0bVar4.p;
                if (g0bVar4.n || g0bVar4.o) {
                    f84Var.run();
                    return;
                }
                g0bVar4.g += r15;
                g0bVar4.k.add(z77Var);
                g0bVar4.h += j;
                g0bVar4.i = vaVar;
                g0bVar4.j.add(f84Var);
                if (g0bVar4.m && !z) {
                    g0bVar4.m = false;
                    pm.r(f0bVar);
                    c41 c41Var = g0bVar4.c;
                    c41Var.j = 5000;
                    c41Var.i(r15);
                    if (System.currentTimeMillis() - g0bVar4.l > 500) {
                        a41Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        a41Var.setAlpha(0.0f);
                        a41Var.setVisibility(8);
                    }
                }
                k0b k0bVar = g0bVar4.f;
                if (k0bVar != null && g0bVar4.m) {
                    k0bVar.b = 3000L;
                    pm.r(f0bVar);
                    pm.i3(f0bVar, 3000L);
                }
                xo xoVar = w31Var.b;
                int i2 = g0bVar4.g;
                if (i2 == 1) {
                    G = rf6.M0(2131747235, null);
                    i = 0;
                } else {
                    i = 0;
                    G = rf6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                xoVar.setText(G);
                w31Var.c.setText(pm.X2(rf6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) g0bVar4.h))));
                w31Var.a.d();
                return;
            }
            z = true;
            int j12 = z77Var.j1();
            if (z) {
            }
            long E02 = z77.E0(z77Var.k);
            va vaVar2 = new va(this, z, (byte) 8);
            f84Var = new f84((Object) this, z, j12, (byte) 6);
            T2 = LaunchActivity.T();
            g0bVar = this.N;
            if (g0bVar != null) {
                this.N = null;
                g0bVar = null;
            }
            if (g0bVar == null) {
            }
            if (T2 != null) {
            }
            f84Var.run();
        }
    }

    public final void b0(nxc nxcVar) {
        if (nxcVar == null || TextUtils.isEmpty(nxcVar.slug)) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((c0b) longSparseArray.valueAt(i2)).p(nxcVar);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            b0b b0bVar = (b0b) longSparseArray2.valueAt(i);
            c0b c0bVar = b0bVar.g;
            if (c0bVar != null) {
                c0bVar.p(nxcVar);
            }
            Iterator it = b0bVar.h.values().iterator();
            while (it.hasNext()) {
                ((c0b) it.next()).p(nxcVar);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j0b c0(final z77 z77Var, final wu1 wu1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        e0b b = e0b.b(z77Var);
        int i = this.a;
        l0b v = v(i, false);
        Context q = q(wu1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = wu1Var.a();
            if (a >= 0) {
                str = iif.l(wu1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                iqb O0 = wu1Var.getMessagesController().O0(Long.valueOf(-a));
                if (O0 != null) {
                    str = O0.title;
                }
            }
            final byte b2 = 0;
            new c2b(q, wu1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: tza
                public final /* synthetic */ l0b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(z77Var, wu1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(z77Var, wu1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        j0b j0bVar = this.B;
        if (j0bVar == null || !j0bVar.a.equals(b)) {
            j0b j0bVar2 = this.B;
            if (j0bVar2 != null) {
                j0bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            j0b j0bVar3 = new j0b(this, b, z77Var, wu1Var, z);
            this.B = j0bVar3;
            j0bVar3.n = l;
        }
        if (this.B.h + j > gg7.w1(i).r4.Q2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new j0b(this, b, z77Var, wu1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = wu1Var.a();
            if (a2 >= 0) {
                str2 = iif.l(wu1Var.getMessagesController().b2(Long.valueOf(a2)));
            } else {
                iqb O02 = wu1Var.getMessagesController().O0(Long.valueOf(-a2));
                str2 = O02 != null ? O02.title : "";
            }
            final byte b3 = 1;
            new c2b(q, wu1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: tza
                public final /* synthetic */ l0b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(z77Var, wu1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(z77Var, wu1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        j0b j0bVar4 = this.B;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (facVar.reactions == null) {
                facVar.reactions = new ahc();
                fac facVar2 = z77Var.k;
                facVar2.reactions.reactions_as_tags = z77.E0(facVar2) == zhf.h(z77Var.K1).e();
                z77Var.k.reactions.can_see_list = z77Var.C3() || z77Var.D3();
            }
            for (int i2 = 0; i2 < z77Var.k.reactions.results.size(); i2++) {
                if (!(z77Var.k.reactions.results.get(i2).reaction instanceof xqc)) {
                }
            }
            z3 = true;
            h0b h0bVar = j0bVar4.p;
            l0b l0bVar = j0bVar4.q;
            int i3 = l0bVar.a;
            w31 w31Var = j0bVar4.e;
            z77 z77Var2 = j0bVar4.b;
            if (!j0bVar4.i || j0bVar4.j) {
                boolean z4 = n21.a;
            } else {
                j0bVar4.h += j;
                System.currentTimeMillis();
                w31Var.c.a();
                w31Var.c.c(pm.X2(rf6.G((int) j0bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (j0bVar4.m) {
                    j0bVar4.f.b = 5000L;
                    pm.r(h0bVar);
                    pm.i3(h0bVar, 5000L);
                }
                int i4 = ws7.q1;
                if (z3) {
                    j0bVar4.l = true;
                    z77Var2.f((int) j, j0bVar4.c(), true);
                    l0bVar.g += j;
                    ws7.f(i3).k(i4, Long.valueOf(z77.E0(z77Var2.k)), Integer.valueOf(z77Var2.j1()), z77Var2.k.reactions);
                    ws7.f(i3).k(ws7.E3, new Object[0]);
                } else {
                    j0bVar4.l = false;
                    fac facVar3 = z77Var2.k;
                    if (facVar3.reactions == null) {
                        facVar3.reactions = new ahc();
                        fac facVar4 = z77Var2.k;
                        facVar4.reactions.reactions_as_tags = z77.E0(facVar4) == zhf.h(z77Var2.K1).e();
                        z77Var2.k.reactions.can_see_list = z77Var2.C3() || z77Var2.D3();
                    }
                    rqc rqcVar = null;
                    for (int i5 = 0; i5 < z77Var2.k.reactions.results.size(); i5++) {
                        if (z77Var2.k.reactions.results.get(i5).reaction instanceof xqc) {
                            rqcVar = z77Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (rqcVar == null) {
                        sqc sqcVar = new sqc();
                        sqcVar.reaction = new xqc();
                        sqcVar.count = 1;
                        sqcVar.chosen = true;
                        z77Var2.k.reactions.results.add(0, sqcVar);
                        j0bVar4.k--;
                    }
                    ws7.f(i3).k(i4, Long.valueOf(z77.E0(z77Var2.k)), Integer.valueOf(z77Var2.j1()), z77Var2.k.reactions);
                    j0bVar4.k += j;
                }
                w31Var.b.setText(j0bVar4.d());
            }
            j0b j0bVar5 = this.B;
            j0bVar5.n = l;
            return j0bVar5;
        }
        if (!z) {
            z3 = false;
            h0b h0bVar2 = j0bVar4.p;
            l0b l0bVar2 = j0bVar4.q;
            int i32 = l0bVar2.a;
            w31 w31Var2 = j0bVar4.e;
            z77 z77Var22 = j0bVar4.b;
            if (j0bVar4.i) {
            }
            boolean z42 = n21.a;
            j0b j0bVar52 = this.B;
            j0bVar52.n = l;
            return j0bVar52;
        }
        z3 = true;
        h0b h0bVar22 = j0bVar4.p;
        l0b l0bVar22 = j0bVar4.q;
        int i322 = l0bVar22.a;
        w31 w31Var22 = j0bVar4.e;
        z77 z77Var222 = j0bVar4.b;
        if (j0bVar4.i) {
        }
        boolean z422 = n21.a;
        j0b j0bVar522 = this.B;
        j0bVar522.n = l;
        return j0bVar522;
    }

    public final void d(Activity activity, jyc jycVar, rjf rjfVar, h4c h4cVar) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!gg7.w1(i).n5()) {
            e R = LaunchActivity.R();
            if (R == null || R.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(R.getContext(), R.getResourceProvider());
                return;
            }
        }
        boolean z = gg7.w1(this.a).r4.B0.f && h4cVar != null;
        if ((!n21.b() && wj0.h().j()) || z) {
            if (!wj0.h().j()) {
                rjfVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            p7c p7cVar = new p7c();
            p7cVar.stars = jycVar.stars;
            p7cVar.currency = jycVar.currency;
            p7cVar.amount = jycVar.amount;
            k5 k5Var = new k5();
            k5Var.b = "inapp";
            k5Var.a = jycVar.store_product;
            l59 a = k5Var.a();
            qe4.b("StarsController.buy starts queryProductDetails");
            wj0.h().o(Arrays.asList(a), new zu((Object) rjfVar, (Object) p7cVar, (Object) jycVar, (Object) activity, (byte) 25));
            return;
        }
        p7c p7cVar2 = new p7c();
        p7cVar2.stars = jycVar.stars;
        p7cVar2.amount = jycVar.amount;
        p7cVar2.currency = jycVar.currency;
        p7cVar2.spend_purpose_peer = h4cVar;
        u2c u2cVar = new u2c();
        u2cVar.purpose = p7cVar2;
        ohe oheVar = new ohe();
        JSONObject u = cy0.u(F(), false);
        if (u != null) {
            nub nubVar = new nub();
            oheVar.theme_params = nubVar;
            nubVar.data = u.toString();
        }
        oheVar.invoice = u2cVar;
        ConnectionsManager.getInstance(i).sendRequest(oheVar, new z78((Object) this, (Object) rjfVar, (Object) u2cVar, (byte) 23));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final rjf rjfVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wue F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof qpc)) && context2 != null) {
            if (!this.e) {
                o(new fd7((Object) this, (Object) rjfVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof qpc)) {
                return;
            } else {
                i = ((qpc) tLObject).months;
            }
            final String k = nth.k(this.a, j);
            final l2c l2cVar = new l2c();
            l2cVar.user_id = gg7.w1(this.a).s1(j);
            l2cVar.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                l2cVar.flags |= 1;
                l2cVar.message = tL_textWithEntities;
            }
            ohe oheVar = new ohe();
            JSONObject u = cy0.u(F, false);
            if (u != null) {
                nub nubVar = new nub();
                oheVar.theme_params = nubVar;
                nubVar.data = u.toString();
            }
            oheVar.invoice = l2cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(oheVar, new RequestDelegate() { // from class: yya
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final jxb jxbVar) {
                    final l0b l0bVar = l0b.this;
                    final rjf rjfVar2 = rjfVar;
                    final l2c l2cVar2 = l2cVar;
                    final Context context3 = context2;
                    final wue wueVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    pm.h3(new Runnable() { // from class: fza
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof kqd;
                            final rjf rjfVar3 = rjfVar2;
                            if (!z2) {
                                jxb jxbVar2 = jxbVar;
                                l0b.c(jxbVar2 == null ? "NO_PAYMENT_FORM" : jxbVar2.text);
                                rjfVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            kqd kqdVar = (kqd) tLObject4;
                            xie xieVar = new xie();
                            xieVar.form_id = kqdVar.form_id;
                            xieVar.invoice = l2cVar2;
                            ArrayList<i9c> arrayList = kqdVar.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                i9c i9cVar = arrayList.get(i2);
                                i2++;
                                j3 += i9cVar.amount;
                            }
                            final l0b l0bVar2 = l0b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(l0bVar2.a);
                            final Context context4 = context3;
                            final wue wueVar2 = wueVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(xieVar, new RequestDelegate() { // from class: lza
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final jxb jxbVar3) {
                                    final l0b l0bVar3 = l0b.this;
                                    final rjf rjfVar4 = rjfVar3;
                                    final Context context5 = context4;
                                    final wue wueVar3 = wueVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    pm.h3(new Runnable() { // from class: uza
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            m56 m56Var;
                                            l0b l0bVar4 = l0b.this;
                                            TLObject tLObject8 = tLObject6;
                                            jxb jxbVar4 = jxbVar3;
                                            rjf rjfVar5 = rjfVar4;
                                            Context context6 = context5;
                                            wue wueVar4 = wueVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            j41 Y = (R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R);
                                            if (!(tLObject8 instanceof pqd)) {
                                                if (jxbVar4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(jxbVar4.text)) {
                                                        if (!gg7.w1(l0bVar4.a).n5()) {
                                                            rjfVar5.a(Boolean.FALSE, null);
                                                            l0b.d0(context6, wueVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            c2b c2bVar = new c2b(context6, wueVar4, j7, 6, str4, new xn1((Object) l0bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) rjfVar5, (byte) 5), 0L);
                                                            c2bVar.setOnDismissListener(new wya((byte) 2, rjfVar5, zArr));
                                                            c2bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    if ("STARGIFT_USAGE_LIMITED".equals(jxbVar4.text)) {
                                                        rjfVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                rjfVar5.a(Boolean.FALSE, null);
                                                Y.Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, jxbVar4 != null ? jxbVar4.text : "FAILED_SEND_STARS")).j();
                                                return;
                                            }
                                            Utilities.d.b(new bza(l0bVar4, (pqd) tLObject8, (byte) 4));
                                            l0bVar4.Q(true);
                                            rjfVar5.a(Boolean.TRUE, null);
                                            r7g b = gl0.a(l0bVar4.a).b();
                                            if (b != null && b.j(j8)) {
                                                gg7.w1(l0bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            gg7.w1(l0bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity == null || (m56Var = launchActivity.z0) == null) {
                                                return;
                                            }
                                            m56Var.c(true);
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
        z77 z77Var = (z77) list.get(0);
        long E0 = z77.E0(z77Var.k);
        int i = this.a;
        if (E0 >= 0) {
            gg7.w1(i).i3(gg7.w1(i).b2(Long.valueOf(E0)), 0, true, null);
        } else {
            gg7.w1(i).h3(0, -E0, true);
        }
        j41.b0(LaunchActivity.T()).Q(R.raw.error, 36, n2b.c1(TextUtils.concat(rf6.G((int) z77Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", rf6.G((int) z77Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final jqd jqdVar, final fwc fwcVar, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final rjf rjfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wue F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new zt0(this, rjfVar, jqdVar, fwcVar, j, tL_textWithEntities, z));
            return;
        }
        final String k = nth.k(this.a, j);
        r2c r2cVar = new r2c();
        r2cVar.slug = fwcVar.slug;
        r2cVar.to_id = gg7.w1(this.a).n1(j);
        r2cVar.ton = this.b;
        r2cVar.message = tL_textWithEntities;
        r2cVar.show_name = !z;
        ohe oheVar = new ohe();
        JSONObject u = cy0.u(F, false);
        if (u != null) {
            nub nubVar = new nub();
            oheVar.theme_params = nubVar;
            nubVar.data = u.toString();
        }
        oheVar.invoice = r2cVar;
        xie xieVar = new xie();
        xieVar.form_id = jqdVar.form_id;
        xieVar.invoice = r2cVar;
        ArrayList<i9c> arrayList = jqdVar.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(xieVar, new RequestDelegate() { // from class: gza
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final jxb jxbVar) {
                final l0b l0bVar = l0b.this;
                final rjf rjfVar2 = rjfVar;
                final Context context3 = context2;
                final wue wueVar = F;
                final long j4 = j3;
                final String str = k;
                final jqd jqdVar2 = jqdVar;
                final fwc fwcVar2 = fwcVar;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                pm.h3(new Runnable() { // from class: kza
                    @Override // java.lang.Runnable
                    public final void run() {
                        m56 m56Var;
                        char c;
                        final l0b l0bVar2 = l0b.this;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        final rjf rjfVar3 = rjfVar2;
                        Context context4 = context3;
                        wue wueVar2 = wueVar;
                        long j6 = j4;
                        String str2 = str;
                        final jqd jqdVar3 = jqdVar2;
                        final fwc fwcVar3 = fwcVar2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        j41 Y = (R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R);
                        byte b = 0;
                        if (!(tLObject2 instanceof pqd)) {
                            if (jxbVar2 == null) {
                                c = 0;
                            } else {
                                if ("BALANCE_TOO_LOW".equals(jxbVar2.text)) {
                                    if (!gg7.w1(l0bVar2.a).n5()) {
                                        rjfVar3.a(Boolean.FALSE, null);
                                        l0b.d0(context4, wueVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        c2b c2bVar = new c2b(context4, wueVar2, j6, 6, str2, new Runnable() { // from class: sya
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                l0b.this.f(jqdVar3, fwcVar3, j7, tL_textWithEntities3, z3, rjfVar3);
                                            }
                                        }, 0L);
                                        c2bVar.setOnDismissListener(new wya((byte) 0, rjfVar3, zArr));
                                        c2bVar.show();
                                        return;
                                    }
                                }
                                c = 0;
                                if ("STARGIFT_USAGE_LIMITED".equals(jxbVar2.text)) {
                                    rjfVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            rjfVar3.a(Boolean.FALSE, null);
                            String str3 = jxbVar2 != null ? jxbVar2.text : "FAILED_SEND_STARS";
                            Object[] objArr = new Object[1];
                            objArr[c] = str3;
                            Y.Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, objArr)).j();
                            return;
                        }
                        Utilities.d.b(new bza(l0bVar2, (pqd) tLObject2, b));
                        l0bVar2.D = false;
                        l0bVar2.E = true;
                        l0bVar2.G = 0L;
                        l0bVar2.U();
                        l0bVar2.M(j7);
                        l0bVar2.Q(true);
                        rjfVar3.a(Boolean.TRUE, null);
                        r7g b2 = gl0.a(l0bVar2.a).b();
                        if (b2 != null && b2.j(j7)) {
                            gg7.w1(l0bVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        gg7.w1(l0bVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || (m56Var = launchActivity.z0) == null) {
                            return;
                        }
                        m56Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new a69((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final fwc fwcVar, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final k8a k8aVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wue F = F();
        if (fwcVar == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: uya
                @Override // java.lang.Runnable
                public final void run() {
                    l0b l0bVar = l0b.this;
                    boolean z3 = l0bVar.e;
                    k8a k8aVar2 = k8aVar;
                    if (z3) {
                        l0bVar.g(fwcVar, z, z2, j, tL_textWithEntities, k8aVar2);
                    } else {
                        l0b.c("NO_BALANCE");
                        k8aVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = nth.k(this.a, j);
        final n2c n2cVar = new n2c();
        n2cVar.hide_name = z;
        n2cVar.peer = gg7.w1(this.a).n1(j);
        n2cVar.gift_id = fwcVar.id;
        n2cVar.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            n2cVar.flags |= 2;
            n2cVar.message = tL_textWithEntities;
        }
        ohe oheVar = new ohe();
        JSONObject u = cy0.u(F, false);
        if (u != null) {
            nub nubVar = new nub();
            oheVar.theme_params = nubVar;
            nubVar.data = u.toString();
        }
        oheVar.invoice = n2cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(oheVar, new RequestDelegate() { // from class: vya
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final jxb jxbVar) {
                final l0b l0bVar = l0b.this;
                final k8a k8aVar2 = k8aVar;
                final n2c n2cVar2 = n2cVar;
                final Context context3 = context2;
                final wue wueVar = F;
                final String str = k;
                final fwc fwcVar2 = fwcVar;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                pm.h3(new Runnable() { // from class: dza
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof jqd;
                        final k8a k8aVar3 = k8aVar2;
                        if (!z5) {
                            jxb jxbVar2 = jxbVar;
                            l0b.c(jxbVar2 == null ? "NO_PAYMENT_FORM" : jxbVar2.text);
                            k8aVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        jqd jqdVar = (jqd) tLObject2;
                        xie xieVar = new xie();
                        xieVar.form_id = jqdVar.form_id;
                        xieVar.invoice = n2cVar2;
                        ArrayList<i9c> arrayList = jqdVar.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            i9c i9cVar = arrayList.get(i);
                            i++;
                            j3 += i9cVar.amount;
                        }
                        final l0b l0bVar2 = l0b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(l0bVar2.a);
                        final Context context4 = context3;
                        final wue wueVar2 = wueVar;
                        final String str2 = str;
                        final fwc fwcVar3 = fwcVar2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(xieVar, new RequestDelegate() { // from class: jza
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final jxb jxbVar3) {
                                final l0b l0bVar3 = l0b.this;
                                final k8a k8aVar4 = k8aVar3;
                                final Context context5 = context4;
                                final wue wueVar3 = wueVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final fwc fwcVar4 = fwcVar3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                pm.h3(new Runnable() { // from class: yza
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r9v5 */
                                    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r9v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        m56 m56Var;
                                        ?? r9;
                                        l0b l0bVar4 = l0b.this;
                                        TLObject tLObject4 = tLObject3;
                                        jxb jxbVar4 = jxbVar3;
                                        k8a k8aVar5 = k8aVar4;
                                        Context context6 = context5;
                                        wue wueVar4 = wueVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        fwc fwcVar5 = fwcVar4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e R = LaunchActivity.R();
                                        j41 Y = (R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R);
                                        if (!(tLObject4 instanceof pqd)) {
                                            if (jxbVar4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(jxbVar4.text)) {
                                                    if (!gg7.w1(l0bVar4.a).n5()) {
                                                        k8aVar5.a(Boolean.FALSE, null);
                                                        l0b.d0(context6, wueVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        c2b c2bVar = new c2b(context6, wueVar4, j7, 6, str5, new mza(l0bVar4, zArr, fwcVar5, z10, z11, j8, tL_textWithEntities5, k8aVar5), 0L);
                                                        c2bVar.setOnDismissListener(new ah(k8aVar5, zArr, (byte) 16));
                                                        c2bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(jxbVar4.text)) {
                                                    k8aVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(jxbVar4.text)) {
                                                    k8aVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            k8aVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, jxbVar4 != null ? jxbVar4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new bza(l0bVar4, (pqd) tLObject4, (byte) 3));
                                        l0bVar4.D = false;
                                        l0bVar4.E = true;
                                        l0bVar4.G = 0L;
                                        l0bVar4.U();
                                        l0bVar4.M(j8);
                                        l0bVar4.Q(true);
                                        k8aVar5.a(Boolean.TRUE, null);
                                        r7g b = gl0.a(l0bVar4.a).b();
                                        if (b != null && b.j(j8)) {
                                            gg7.w1(l0bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (fwcVar5 == null || !fwcVar5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = fwcVar5.per_user_remains - 1;
                                            fwcVar5.per_user_remains = i2;
                                            spannableStringBuilder = pm.X2(rf6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            lqb P0 = gg7.w1(l0bVar4.a).P0(j9);
                                            if (P0 != null) {
                                                P0.stargifts_count++;
                                                P0.flags2 |= 262144;
                                                gg7.w1(l0bVar4.a).g4(P0);
                                            }
                                            if (R instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) R;
                                                if (profileActivity.a() == j8) {
                                                    dv8 dv8Var = profileActivity.R;
                                                    if (dv8Var != null) {
                                                        dv8Var.T1(true);
                                                        profileActivity.R.m1(14);
                                                        r9 = 0;
                                                        profileActivity.H3(false);
                                                    } else {
                                                        r9 = 0;
                                                    }
                                                    j41 b0 = j41.b0(R);
                                                    TLRPC.Document document = fwcVar5.sticker;
                                                    String M0 = rf6.M0(2131744527, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r9] = str4;
                                                        spannableStringBuilder = pm.X2(rf6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r9);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new fd7((Object) profileActivity2, (Object) fwcVar5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            R.presentFragment(profileActivity2);
                                        } else if ((R instanceof wu1) && ((wu1) R).a() == j8) {
                                            j41 b02 = j41.b0(R);
                                            TLRPC.Document document2 = fwcVar5.sticker;
                                            String M02 = rf6.M0(2131744527, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = pm.X2(rf6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            ws7 f = ws7.f(l0bVar4.a);
                                            int i3 = ws7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            ws7.f(l0bVar4.a).k(ws7.t, Long.valueOf(j8), bool);
                                            wu1 ra = wu1.ra(j8);
                                            ra.whenFullyVisible(new a69((Object) ra, (Object) fwcVar5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            R.presentFragment(ra);
                                        }
                                        gg7.w1(l0bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || (m56Var = launchActivity.z0) == null) {
                                            return;
                                        }
                                        m56Var.c(true);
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
            new c2b(launchActivity, null, j, 4, str, new ud((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        c41 K = j41.b0(T2).K(R.raw.stars_topup, rf6.M0(2131744382, null), rf6.M0(2131744381, null), new doa((byte) 6));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        qyd qydVar = new qyd();
        int i = this.a;
        qydVar.user_id = gg7.w1(i).s1(j);
        if (j2 != 0) {
            qydVar.parent_peer = gg7.w1(i).n1(j2);
        }
        qydVar.refund_charged = z;
        qydVar.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(qydVar, new RequestDelegate() { // from class: pza
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new oh7(l0b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, bsb bsbVar, rjf rjfVar) {
        if (bsbVar == null || bsbVar.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        wue F = F();
        long j = bsbVar.subscription_pricing.amount;
        if (context2 != null) {
            int i = zhf.w0;
            byte b = 0;
            boolean[] zArr = {false};
            wza wzaVar = new wza(this, j, i, zArr, rjfVar, context2, F, bsbVar, str);
            jua juaVar = new jua(this, zArr, rjfVar);
            sy0 g = dd8.g(1, F, context2, false);
            LinearLayout j2 = dd8.j(context2, 1);
            j2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new t1b(context2, 40, 0), g2i.c(-1.0f, -1));
            wf0 wf0Var = new wf0(context2);
            wf0Var.setRoundRadius(pm.M(80.0f));
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.r(bsbVar.color);
            String str2 = bsbVar.title;
            nd0Var.A = true;
            nd0Var.n = (byte) 0;
            nd0Var.m = false;
            nd0.a(str2, null, null, nd0Var.q);
            TLRPC.Photo photo = bsbVar.photo;
            if (photo != null) {
                wf0Var.n(tq5.j(le4.y(photo.sizes, pm.M(80.0f), false, null, false), bsbVar.photo), "80_80", nd0Var, bsbVar);
            } else {
                wf0Var.setImageDrawable(nd0Var);
            }
            frameLayout.addView(wf0Var, g2i.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = ave.b5;
            bwe.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, g2i.e(26, 26, 17));
            imageView.setTranslationX(pm.M(26.0f));
            imageView.setTranslationY(pm.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, g2i.e(26, 26, 17));
            imageView2.setTranslationX(pm.M(26.0f));
            imageView2.setTranslationY(pm.M(26.0f));
            b2b b2bVar = new b2b(i, F, context2);
            u8i.a(b2bVar);
            b2bVar.setOnClickListener(new k1b(b2bVar, b));
            frameLayout.addView(b2bVar, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, g2i.r(-1, ws7.B1, 7));
            TextView k = dd8.k(context2, 1, 20.0f);
            k.setTypeface(pm.o());
            int i3 = ave.d5;
            qp8.y(k, i3, F, null, 2131744430);
            k.setGravity(17);
            TextView l = dd8.l(j2, k, g2i.t(-2, -2, 1, 0, 8, 0, 0), context2);
            l.setTextSize(1, 14.0f);
            bwe.X(l, i3, F);
            gyc gycVar = bsbVar.subscription_pricing;
            int i4 = gycVar.period;
            if (i4 == 2592000) {
                l.setText(pm.X2(rf6.G((int) gycVar.amount, "StarsSubscribeText", bsbVar.title)));
            } else {
                l.setText(pm.X2(rf6.G((int) gycVar.amount, "StarsSubscribeTextTest", bsbVar.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            l.setMaxWidth(wj5.a(l.getText(), l.getPaint()));
            l.setGravity(17);
            j2.addView(l, g2i.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(bsbVar.about)) {
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 14.0f);
                bwe.X(textView, i3, F);
                textView.setText(wx3.m(bsbVar.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setGravity(17);
                j2.addView(textView, g2i.t(-2, -2, 1, 0, 6, 0, 22));
            }
            k61 k61Var = new k61(F, context2, true);
            k61Var.i(rf6.M0(2131744439, null), false, true);
            j2.addView(k61Var, g2i.o(-1, 48));
            aa6 aa6Var = new aa6(context2, F);
            aa6Var.setText(pm.S2(rf6.M0(2131744438, null), -1, 0, new ch1(context2, (byte) 19), null));
            aa6Var.setGravity(17);
            aa6Var.setTextSize(1, 13.0f);
            bwe.X(aa6Var, ave.v6, F);
            bwe.G(aa6Var, ave.Rc, F);
            j2.addView(aa6Var, g2i.t(-1, -2, 49, 14, 14, 14, 6));
            g.Q = j2;
            k61Var.setOnClickListener(new v05(wzaVar, g, k61Var, (byte) 22));
            g.setOnDismissListener(new of8(juaVar, (byte) 9));
            g.F(i2);
            e T2 = LaunchActivity.T();
            if (!pm.S1() && T2 != null && !pm.w1(T2)) {
                g.U(T2);
            }
            g.show();
        }
    }

    public final void j0(xxc xxcVar) {
        xxc xxcVar2 = this.f;
        xxcVar2.getClass();
        int i = ws7.E3;
        int i2 = this.a;
        if (xxcVar == null || xxcVar2.amount != xxcVar.amount || xxcVar2.nanos != xxcVar.nanos) {
            this.f = xxcVar;
            this.g = 0L;
            ws7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            ws7.f(i2).k(i, new Object[0]);
        }
    }

    public final etc k(long j) {
        fwc fwcVar;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i >= longSparseArray.size()) {
                return null;
            }
            c0b c0bVar = (c0b) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < c0bVar.l.size(); i2++) {
                etc etcVar = (etc) c0bVar.l.get(i2);
                if (etcVar != null && (fwcVar = etcVar.gift) != null && fwcVar.id == j) {
                    return etcVar;
                }
            }
            i++;
        }
    }

    public final void k0(final z77 z77Var, final long j, final Runnable runnable, final boolean z) {
        int i;
        if (z77Var == null) {
            runnable.run();
            return;
        }
        final long E0 = z77.E0(z77Var.k);
        final int j1 = z77Var.j1();
        egc egcVar = (egc) z77Var.k.media;
        y8e y8eVar = new y8e();
        int i2 = this.a;
        y8eVar.peer = gg7.w1(i2).n1(E0);
        y8eVar.flags |= 32768;
        y8eVar.schedule_date = z77Var.k.date;
        y8eVar.id = j1;
        d3c d3cVar = new d3c();
        d3cVar.stars_amount = j;
        byte b = 0;
        int i3 = 0;
        while (i3 < egcVar.extended_media.size()) {
            gfc gfcVar = egcVar.extended_media.get(i3);
            if (!(gfcVar instanceof hfc)) {
                runnable.run();
                return;
            }
            mfc mfcVar = ((hfc) gfcVar).media;
            if (mfcVar instanceof fgc) {
                f3c f3cVar = new f3c();
                x4c x4cVar = new x4c(b);
                TLRPC.Photo photo = ((fgc) mfcVar).photo;
                i = i3;
                x4cVar.id = photo.id;
                x4cVar.access_hash = photo.access_hash;
                x4cVar.file_reference = photo.file_reference;
                f3cVar.id = x4cVar;
                d3cVar.extended_media.add(f3cVar);
            } else {
                i = i3;
                if (mfcVar instanceof rfc) {
                    y2c y2cVar = new y2c();
                    d1c d1cVar = new d1c((byte) 0);
                    TLRPC.Document document = ((rfc) mfcVar).document;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    d1cVar.file_reference = document.file_reference;
                    y2cVar.id = d1cVar;
                    d3cVar.extended_media.add(y2cVar);
                }
            }
            i3 = i + 1;
            b = 0;
        }
        y8eVar.media = d3cVar;
        ConnectionsManager.getInstance(i2).sendRequest(y8eVar, new RequestDelegate() { // from class: sza
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new mi7(l0b.this, tLObject, runnable, jxbVar, z, E0, j1, z77Var, j));
            }
        });
    }

    public final xxc m() {
        return n(null, true, false);
    }

    public final xxc n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            iie iieVar = new iie();
            iieVar.ton = this.b;
            iieVar.peer = new q4c();
            ConnectionsManager.getInstance(this.a).sendRequest(iieVar, new boa(this, runnable, (byte) 6));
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
        ConnectionsManager.getInstance(this.a).sendRequest(new die(), new oza(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new eie(), new oza(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new kie(), new oza(this, (byte) 1));
        return this.j;
    }

    public final long x(z77 z77Var) {
        Long l;
        j0b j0bVar = this.B;
        if (j0bVar != null && j0bVar.a.equals(e0b.b(z77Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long E1 = z77Var == null ? null : z77Var.E1();
        if (E1 != null) {
            return E1.longValue();
        }
        Long B1 = gg7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(e0b e0bVar, ygc ygcVar) {
        ArrayList<dhc> arrayList;
        Long l;
        j0b j0bVar = this.B;
        if (j0bVar != null && j0bVar.a.equals(e0bVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (ygcVar != null && (arrayList = ygcVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                dhc dhcVar = arrayList.get(i);
                i++;
                dhc dhcVar2 = dhcVar;
                if (dhcVar2 != null && dhcVar2.my) {
                    if (dhcVar2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    bnc bncVar = dhcVar2.peer_id;
                    if (bncVar != null) {
                        l2 = Long.valueOf(nth.n(bncVar));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = gg7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, yjf yjfVar) {
        swd swdVar = new swd();
        int i = this.a;
        swdVar.user_id = gg7.w1(i).s1(j);
        if (j2 != 0) {
            swdVar.parent_peer = gg7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(swdVar, new th1(yjfVar, (byte) 2));
    }
}
