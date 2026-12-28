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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o5b {
    public static volatile o5b[][] S = (o5b[][]) Array.newInstance((Class<?>) o5b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public m5b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public j5b N;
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
    public TL_stars.StarsAmount f = TL_stars.StarsAmount.ofStars(0);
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

    public o5b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static wie F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static o5b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, uk ukVar) {
        return ukVar == null || u(i, ukVar.a).p().b >= ukVar.b;
    }

    public static void c(String str) {
        e R = LaunchActivity.R();
        ((R == null || R.visibleDialog != null) ? u41.Y() : u41.b0(R)).Q(R.raw.error, 36, u41.W(str)).j();
    }

    public static void d0(Context context, wie wieVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        String M0 = ki6.M0(2131744513, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131744514, null);
        h50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public static boolean h(dmc dmcVar, dmc dmcVar2) {
        int i = dmcVar.flags;
        if ((i & 2048) == 0 || (dmcVar2.flags & 2048) == 0 || dmcVar.saved_id != dmcVar2.saved_id) {
            return ((i & 8) == 0 || (dmcVar2.flags & 8) == 0 || dmcVar.msg_id != dmcVar2.msg_id) ? false : true;
        }
        return true;
    }

    public static fpc i(ArrayList arrayList, Class cls) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fpc fpcVar = (fpc) obj;
            if (cls.isInstance(fpcVar)) {
                return (fpc) cls.cast(fpcVar);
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
            fpc fpcVar = (fpc) obj;
            if (cls.isInstance(fpcVar)) {
                arrayList2.add((fpc) cls.cast(fpcVar));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof y2e) {
            return ((y2e) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof x2e) {
            return ((x2e) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof gxd) {
            return ((gxd) tLObject).allow_paid_stars / r4.id.size();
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

    public static o5b t(int i) {
        return v(i, false);
    }

    public static o5b u(int i, vk vkVar) {
        return v(i, vkVar == vk.b);
    }

    public static o5b v(int i, boolean z) {
        o5b o5bVar;
        o5b o5bVar2 = S[z ? 1 : 0][i];
        if (o5bVar2 != null) {
            return o5bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            o5bVar = S[z ? 1 : 0][i];
            if (o5bVar == null) {
                o5b[] o5bVarArr = S[z ? 1 : 0];
                o5b o5bVar3 = new o5b(i, z);
                o5bVarArr[i] = o5bVar3;
                o5bVar = o5bVar3;
            }
        }
        return o5bVar;
    }

    public final long A(int i, long j) {
        m5b m5bVar = this.B;
        if (m5bVar == null) {
            return 0L;
        }
        h5b h5bVar = m5bVar.a;
        if (h5bVar.a == j && h5bVar.b == i && m5bVar.l) {
            return m5bVar.h;
        }
        return 0L;
    }

    public final long B(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || xa7Var.x3()) && xa7Var.k.fwd_from != null) ? A(xa7Var.k.fwd_from.saved_from_msg_id, xa7Var.d1()) : A(xa7Var.j1(), xa7.E0(xa7Var.k));
    }

    public final e5b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        e5b e5bVar = (e5b) longSparseArray.get(j);
        if (e5bVar != null || !z) {
            return e5bVar;
        }
        e5b e5bVar2 = new e5b(this.a, j);
        longSparseArray.put(j, e5bVar2);
        return e5bVar2;
    }

    public final f5b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        f5b f5bVar = (f5b) longSparseArray.get(j);
        if (f5bVar != null || !z) {
            return f5bVar;
        }
        f5b f5bVar2 = new f5b(this.a, j, true);
        longSparseArray.put(j, f5bVar2);
        return f5bVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, d8f d8fVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        wie F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new mu0((Object) this, (Object) d8fVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        w4c w4cVar = new w4c();
        w4cVar.slug = starGift.slug;
        w4cVar.to_id = gj7.w1(this.a).n1(j);
        w4cVar.ton = this.b;
        w4cVar.message = tL_textWithEntities;
        w4cVar.show_name = !z;
        q5e q5eVar = new q5e();
        JSONObject u = ny0.u(F, false);
        if (u != null) {
            vxb vxbVar = new vxb();
            q5eVar.theme_params = vxbVar;
            vxbVar.data = u.toString();
        }
        q5eVar.invoice = w4cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(q5eVar, new ata(this, d8fVar, (byte) 6));
    }

    public final TL_stars.StarGift G(long j) {
        U();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList.get(i);
            if (starGift.id == j) {
                return starGift;
            }
            i++;
        }
    }

    public final void H(long j, d8f d8fVar) {
        yfd yfdVar = (yfd) this.M.get(Long.valueOf(j));
        if (yfdVar != null) {
            d8fVar.a(yfdVar);
            return;
        }
        c6e c6eVar = new c6e();
        c6eVar.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(c6eVar, new xe7((Object) this, j, (Object) d8fVar, (byte) 17));
    }

    public final void J(f7c f7cVar, d8f d8fVar) {
        ze zeVar = new ze(3, null, a.b);
        zeVar.r(200L);
        v5e v5eVar = new v5e();
        v5eVar.stargift.add(f7cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(v5eVar, new rv0((Object) this, (Object) zeVar, (Object) f7cVar, (Object) d8fVar, (byte) 22));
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
        f5b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        e5b e5bVar = (e5b) this.K.get(j);
        if (e5bVar != null) {
            e5bVar.g();
        }
    }

    public final void N(rzc rzcVar) {
        if (rzcVar != null) {
            long j = rzcVar.id;
            f5b D = D(j, false);
            if (D != null && D.n != rzcVar.stargifts_count) {
                D.k(false);
            }
            e5b e5bVar = (e5b) this.K.get(j);
            if (e5bVar != null) {
                e5bVar.g();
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
            if (((f5b) longSparseArray.valueAt(i)).j(str)) {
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
            e5b e5bVar = (e5b) longSparseArray2.valueAt(i2);
            f5b f5bVar = e5bVar.g;
            boolean z = f5bVar != null && f5bVar.j(str);
            Iterator it = e5bVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((f5b) it.next()).j(str);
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
        gj7.w1(i).q4(arrayList2, true);
        gj7.w1(i).j4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new tn((byte) 14)), new tn((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new tn((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        yv7.f(i).k(yv7.L3, new Object[0]);
        U();
    }

    public final void T(agd agdVar) {
        this.C = false;
        this.D = true;
        boolean z = agdVar instanceof bgd;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (!z) {
            if (agdVar instanceof cgd) {
                int i2 = this.F;
                long currentTimeMillis = System.currentTimeMillis();
                this.G = currentTimeMillis;
                xl7 b0 = xl7.b0(i);
                b0.a.b(new kk7(b0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        bgd bgdVar = (bgd) agdVar;
        gj7.w1(i).q4(bgdVar.users, false);
        gj7.w1(i).j4(bgdVar.chats, false);
        xl7.b0(i).r1(bgdVar.users, bgdVar.chats, true, true);
        arrayList.clear();
        arrayList.addAll(bgdVar.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new tn((byte) 17)), new tn((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new tn((byte) 19)));
        this.F = bgdVar.hash;
        this.G = System.currentTimeMillis();
        yv7.f(i).k(yv7.L3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = bgdVar.gifts;
        int i3 = this.F;
        long j = this.G;
        xl7 b02 = xl7.b0(i);
        b02.a.b(new kk7(b02, arrayList4, i3, j));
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
                mo9 mo9Var = new mo9(this, (byte) 14);
                e6e e6eVar = new e6e();
                e6eVar.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(e6eVar, new kpa(mo9Var, b));
                return;
            }
            saa saaVar = new saa(this, (byte) 12);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            xl7 b0 = xl7.b0(i);
            b0.a.b(new n4b(b0, arrayList3, arrayList2, arrayList, saaVar, (byte) 1));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        l6e l6eVar = new l6e();
        l6eVar.peer = new y5c();
        String str = this.w;
        l6eVar.offset = str;
        if (str == null) {
            l6eVar.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(l6eVar, new t4b(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        n6e n6eVar = new n6e();
        n6eVar.ton = this.b;
        n6eVar.peer = new y5c();
        n6eVar.inbound = i == 1;
        n6eVar.outbound = i == 2;
        String str = this.s[i];
        n6eVar.offset = str;
        if (str == null) {
            n6eVar.offset = "";
        }
        n6eVar.limit = 50;
        ConnectionsManager.getInstance(this.a).sendRequest(n6eVar, new i32(this, i, (byte) 6));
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
    public final void X(xa7 xa7Var, l4c l4cVar, bfd bfdVar, Runnable runnable, d8f d8fVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        dz0 dz0Var;
        lj9 lj9Var;
        b5b b5bVar;
        xa7 xa7Var2;
        int i;
        float f;
        ?? r2;
        ViewGroup viewGroup;
        TLRPC.Message message;
        String str2;
        boolean z3;
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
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
        qzc b2;
        hfc hfcVar;
        cic cicVar;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        TLRPC.Message message2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        z6b z6bVar;
        ViewGroup viewGroup4;
        yt5 yt5Var;
        cic cicVar2;
        if (bfdVar == null || bfdVar.invoice == null) {
            return;
        }
        gj7.w1(this.a).q4(bfdVar.users, false);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        wie F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new p1a(this, runnable, xa7Var, l4cVar, bfdVar, d8fVar, (byte) 12));
                return;
            }
            ArrayList<mac> arrayList = bfdVar.invoice.prices;
            int size = arrayList.size();
            int i7 = 0;
            long j3 = 0;
            while (i7 < size) {
                mac macVar = arrayList.get(i7);
                i7++;
                j3 += macVar.amount;
            }
            if (xa7Var == null || xa7Var.D != 29) {
                j = bfdVar.bot_id;
            } else {
                TLRPC.Message message3 = xa7Var.k;
                hfc hfcVar2 = message3.fwd_from;
                j = (hfcVar2 == null || (cicVar2 = hfcVar2.from_id) == null) ? xa7.E0(message3) : fj3.n(cicVar2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                qzc b22 = gj7.w1(i8).b2(Long.valueOf(j4));
                String r = n6f.r(b22);
                z2 = !n6f.v(b22);
                str = r;
                z = false;
                j2 = j3;
            } else {
                gj7 w1 = gj7.w1(i8);
                z = false;
                j2 = j3;
                tub O0 = w1.O0(Long.valueOf(-j4));
                str = O0 == null ? "" : O0.title;
                z2 = false;
            }
            String str4 = bfdVar.title;
            runnable.run();
            int i9 = bfdVar.invoice.subscription_period;
            boolean[] zArr = new boolean[1];
            zArr[z ? 1 : 0] = z;
            int i10 = this.a;
            f2d f2dVar = bfdVar.photo;
            long j5 = j2;
            b5b b5bVar2 = new b5b(this, j5, zArr, d8fVar, context2, F, z2, str, xa7Var, l4cVar, bfdVar, i9, j4);
            lj9 lj9Var2 = new lj9(this, zArr, d8fVar);
            dz0 h = g59.h(1, F, context2, false);
            qzc b23 = gj7.w1(i10).b2(Long.valueOf(j4));
            LinearLayout j6 = g59.j(context2, 1);
            j6.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new y6b(context2, 40, 0), nqh.c(-1.0f, -1));
            if (xa7Var == null || (message2 = xa7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                dz0Var = h;
                lj9Var = lj9Var2;
                b5bVar = b5bVar2;
                xa7Var2 = xa7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (f2dVar != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    cg0 cg0Var = new cg0(context2);
                    cg0Var.setRoundRadius(nm.M(18.0f));
                    cg0Var.q(yt5.p(zuf.c(f2dVar)), "80_80", null, null);
                    frameLayout2.addView(cg0Var, nqh.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, nqh.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(nm.r1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(s7b.c1("XTR ".concat(ki6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(nm.M(5.33f), 0, nm.M(5.33f), 0);
                    textView.setBackground(aje.Z(nm.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = nm.M(20.0f);
                    int i11 = aje.b5;
                    ShapeDrawable Z = aje.Z(M, aje.u0(i11, F));
                    yje M2 = cke.M(i11);
                    frameLayout3.setBackground(Z);
                    cke.j(frameLayout3, Z, M2, null, F);
                    frameLayout3.setPadding(nm.M(1.33f), nm.M(1.33f), nm.M(1.33f), nm.M(1.33f));
                    frameLayout3.addView(textView, nqh.r(-2, 16, yv7.D1));
                    frameLayout2.addView(frameLayout3, nqh.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    g7b g7bVar = new g7b(i10, F, context2);
                    cxh.a(g7bVar);
                    g7bVar.setOnClickListener(new n6b(g7bVar, r2));
                    viewGroup.addView(g7bVar, nqh.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, nqh.r(-1, yv7.B1, 7));
                    TextView k = g59.k(context2, r2, f);
                    k.setTypeface(nm.o());
                    int i12 = aje.d5;
                    cke.X(k, i12, F);
                    if (i <= 0) {
                        if (f2dVar != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = ki6.M0(2131744568, null);
                        }
                        k.setText(nz3.m(M0, k.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        k.setText(nz3.m(f2dVar != null ? str4 : ki6.M0(2131744575, null), k.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    yv7.i(k);
                    k.setGravity(17);
                    j6.addView(k, nqh.t(-2, -2, 1, 0, f2dVar == null ? -8 : 8, 0, 0));
                    if (f2dVar != null) {
                        LinearLayout j7 = g59.j(context2, 0);
                        int M3 = nm.M(28.0f);
                        int i13 = aje.U6;
                        Drawable Z2 = aje.Z(M3, aje.u0(i13, F));
                        yje M4 = cke.M(i13);
                        j7.setBackground(Z2);
                        cke.j(j7, Z2, M4, null, F);
                        cg0 cg0Var2 = new cg0(context2);
                        cg0Var2.setRoundRadius(nm.M(14.0f));
                        sd0 sd0Var = new sd0((wie) null);
                        sd0Var.p(b23);
                        cg0Var2.g(b23, sd0Var);
                        j7.addView(cg0Var2, nqh.o(28, 28));
                        TextView textView2 = new TextView(context2);
                        textView2.setTextSize(r2, 13.0f);
                        cke.X(textView2, aje.A6, F);
                        textView2.setText(n6f.r(b23));
                        j7.addView(textView2, nqh.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, nqh.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(r2, 14.0f);
                    cke.X(textView3, i12, F);
                    if (xa7Var2 == null && (message = xa7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long E0 = xa7.E0(message);
                        TLRPC.Message message4 = xa7Var2.k;
                        if (message4 != null && (hfcVar = message4.fwd_from) != null && (cicVar = hfcVar.from_id) != null) {
                            E0 = fj3.n(cicVar);
                        }
                        if (E0 < 0 && xa7Var2.d1() > 0 && (b2 = gj7.w1(i10).b2(Long.valueOf(xa7Var2.d1()))) != null && b2.bot) {
                            E0 = b2.id;
                        }
                        if (E0 >= 0) {
                            qzc b24 = gj7.w1(i10).b2(Long.valueOf(E0));
                            str2 = n6f.r(b24);
                            if (b24 != null && b24.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7Var2.k.media;
                                i3 = 0;
                                int i14 = 0;
                                for (i2 = 0; i2 < tL_messageMediaPaidMedia.extended_media.size(); i2++) {
                                    efc efcVar = tL_messageMediaPaidMedia.extended_media.get(i2);
                                    if (efcVar instanceof gfc) {
                                        if ((((gfc) efcVar).flags & 4) != 0) {
                                            z4 = r2;
                                        }
                                        z4 = false;
                                    } else {
                                        if (efcVar instanceof ffc) {
                                            z4 = ((ffc) efcVar).media instanceof TLRPC.TL_messageMediaDocument;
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
                                        G4 = ki6.M0(2131744584, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = ki6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = ki6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = ki6.M0(2131744583, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = ki6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = ki6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = ki6.M0(2131744584, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = ki6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M02 = i3 == r2 ? ki6.M0(2131744583, null) : ki6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M02;
                                    objArr3[2] = str2;
                                    G2 = ki6.G(i17, str5, objArr3);
                                }
                                textView3.setText(nm.X2(G2));
                            }
                        } else {
                            tub O02 = gj7.w1(i10).O0(Long.valueOf(-E0));
                            str2 = O02 != null ? O02.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView3.setText(nm.X2(G2));
                    } else if (i <= 0) {
                        String r3 = n6f.r(b23);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView3.setText(nm.X2(ki6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = n6f.r(b23);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView3.setText(nm.X2(ki6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView3.setMaxWidth(ym5.a(textView3.getText(), textView3.getPaint()));
                    textView3.setGravity(17);
                    j6.addView(textView3, nqh.t(-2, -2, 1, 0, 6, 0, 18));
                    v61 v61Var = new v61(F, context2, r2);
                    if (i <= 0) {
                        v61Var.i(s7b.b1(nm.X2(ki6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        v61Var.i(s7b.b1(nm.X2(ki6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(v61Var, nqh.c(48.0f, -1));
                    kd6 kd6Var = new kd6(context2, F);
                    cke.X(kd6Var, aje.t6, F);
                    cke.G(kd6Var, aje.Rc, F);
                    kd6Var.setTextSize(r2, 14.0f);
                    kd6Var.setText(nm.S2(ki6.M0(i <= 0 ? 2131744572 : 2131744579, null), -1, 0, new qh1(context2, (byte) 20), null));
                    kd6Var.setGravity(17);
                    j6.addView(kd6Var, nqh.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    dz0 dz0Var2 = dz0Var;
                    dz0Var2.Q = j6;
                    v61Var.setOnClickListener(new k35(b5bVar, dz0Var2, v61Var, (byte) 23));
                    dz0Var2.setOnDismissListener(new ri8(lj9Var, (byte) 10));
                    dz0Var2.D();
                    dz0Var2.show();
                }
                cg0 cg0Var3 = new cg0(context2);
                cg0Var3.setRoundRadius(nm.M(80.0f));
                sd0 sd0Var2 = new sd0((wie) null);
                sd0Var2.p(b23);
                cg0Var3.g(b23, sd0Var2);
                viewGroup5.addView(cg0Var3, nqh.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                z6b z6bVar2 = new z6b(context2, context2);
                z6bVar2.setRoundRadius(nm.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) xa7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    dz0Var = h;
                    lj9Var = lj9Var2;
                    b5bVar = b5bVar2;
                    xa7Var2 = xa7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    efc efcVar2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (efcVar2 instanceof gfc) {
                        yt5Var = yt5.f(((gfc) efcVar2).thumb, xa7Var.k);
                        z6bVar = z6bVar2;
                        lj9Var = lj9Var2;
                    } else {
                        if (efcVar2 instanceof ffc) {
                            TLRPC.MessageMedia messageMedia = ((ffc) efcVar2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                z6bVar = z6bVar2;
                                lj9Var = lj9Var2;
                                yt5Var = yt5.i(og4.y(messageMedia.photo.sizes, nm.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                z6bVar = z6bVar2;
                                lj9Var = lj9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    yt5Var = yt5.c(og4.y(messageMedia.document.thumbs, nm.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            z6bVar = z6bVar2;
                            lj9Var = lj9Var2;
                        }
                        viewGroup4 = frameLayout;
                        yt5Var = null;
                        dz0Var = h;
                        b5bVar = b5bVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        z6bVar2 = z6bVar;
                        z6bVar2.k(yt5Var, "80_80_b2", null, null, null, xa7Var);
                        xa7Var2 = xa7Var;
                    }
                    viewGroup4 = frameLayout;
                    dz0Var = h;
                    b5bVar = b5bVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    z6bVar2 = z6bVar;
                    z6bVar2.k(yt5Var, "80_80_b2", null, null, null, xa7Var);
                    xa7Var2 = xa7Var;
                }
                viewGroup3.addView(z6bVar2, nqh.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            g7b g7bVar2 = new g7b(i10, F, context2);
            cxh.a(g7bVar2);
            g7bVar2.setOnClickListener(new n6b(g7bVar2, r2));
            viewGroup.addView(g7bVar2, nqh.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, nqh.r(-1, yv7.B1, 7));
            TextView k2 = g59.k(context2, r2, f);
            k2.setTypeface(nm.o());
            int i122 = aje.d5;
            cke.X(k2, i122, F);
            if (i <= 0) {
            }
            yv7.i(k2);
            k2.setGravity(17);
            j6.addView(k2, nqh.t(-2, -2, 1, 0, f2dVar == null ? -8 : 8, 0, 0));
            if (f2dVar != null) {
            }
            TextView textView32 = new TextView(context2);
            textView32.setTextSize(r2, 14.0f);
            cke.X(textView32, i122, F);
            if (xa7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView32.setMaxWidth(ym5.a(textView32.getText(), textView32.getPaint()));
            textView32.setGravity(17);
            j6.addView(textView32, nqh.t(-2, -2, 1, 0, 6, 0, 18));
            v61 v61Var2 = new v61(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(v61Var2, nqh.c(48.0f, -1));
            kd6 kd6Var2 = new kd6(context2, F);
            cke.X(kd6Var2, aje.t6, F);
            cke.G(kd6Var2, aje.Rc, F);
            kd6Var2.setTextSize(r2, 14.0f);
            kd6Var2.setText(nm.S2(ki6.M0(i <= 0 ? 2131744572 : 2131744579, null), -1, 0, new qh1(context2, (byte) 20), null));
            kd6Var2.setGravity(17);
            j6.addView(kd6Var2, nqh.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            dz0 dz0Var22 = dz0Var;
            dz0Var22.Q = j6;
            v61Var2.setOnClickListener(new k35(b5bVar, dz0Var22, v61Var2, (byte) 23));
            dz0Var22.setOnDismissListener(new ri8(lj9Var, (byte) 10));
            dz0Var22.D();
            dz0Var22.show();
        }
    }

    public final void Y(final xa7 xa7Var, final l4c l4cVar, final bfd bfdVar, final d8f d8fVar) {
        long j;
        String str;
        qzc b2;
        hfc hfcVar;
        cic cicVar;
        if (bfdVar != null) {
            final Context context = a.b;
            final wie F = F();
            if (context == null) {
                return;
            }
            ArrayList<mac> arrayList = bfdVar.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                mac macVar = arrayList.get(i);
                i++;
                j2 += macVar.amount;
            }
            if (xa7Var != null) {
                TLRPC.Message message = xa7Var.k;
                j = (message == null || (hfcVar = message.fwd_from) == null || (cicVar = hfcVar.from_id) == null) ? xa7.E0(message) : fj3.n(cicVar);
                if (j < 0 && xa7Var.d1() > 0 && (b2 = gj7.w1(this.a).b2(Long.valueOf(xa7Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = bfdVar.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = n6f.r(gj7.w1(i2).b2(Long.valueOf(j3)));
            } else {
                tub O0 = gj7.w1(i2).O0(Long.valueOf(-j3));
                str = O0 == null ? "" : O0.title;
            }
            final String str2 = str;
            final String str3 = bfdVar.title;
            final int i3 = bfdVar.invoice.subscription_period;
            z6e z6eVar = new z6e();
            z6eVar.form_id = bfdVar.form_id;
            z6eVar.invoice = l4cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(z6eVar, new RequestDelegate() { // from class: u3b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final o5b o5bVar = o5b.this;
                    final d8f d8fVar2 = d8fVar;
                    final xa7 xa7Var2 = xa7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final l4c l4cVar2 = l4cVar;
                    final long j5 = j3;
                    final wie wieVar = F;
                    final bfd bfdVar2 = bfdVar;
                    nm.h3(new Runnable() { // from class: h4b
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            xa7 xa7Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            u86 u86Var;
                            TLRPC.Message message2;
                            o5b o5bVar2 = o5b.this;
                            TLObject tLObject2 = tLObject;
                            d8f d8fVar3 = d8fVar2;
                            xa7 xa7Var4 = xa7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            l4c l4cVar3 = l4cVar2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            wie wieVar2 = wieVar;
                            bfd bfdVar3 = bfdVar2;
                            e R = LaunchActivity.R();
                            u41 Y = (R == null || R.visibleDialog != null) ? u41.Y() : u41.b0(R);
                            if (!(tLObject2 instanceof gfd)) {
                                if (tL_error2 == null) {
                                    xa7Var3 = xa7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!gj7.w1(o5bVar2.a).p5()) {
                                            d8fVar3.a(Boolean.FALSE);
                                            o5b.d0(context3, wieVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            h7b h7bVar = new h7b(context3, wieVar2, j6, 0, str6, new p1a(o5bVar2, zArr, xa7Var4, l4cVar3, bfdVar3, d8fVar3, (byte) 11), j7);
                                            h7bVar.setOnDismissListener(new jz0(d8fVar3, zArr));
                                            h7bVar.show();
                                            return;
                                        }
                                    }
                                    xa7Var3 = xa7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        q5e q5eVar = new q5e();
                                        JSONObject u = ny0.u(wieVar2, false);
                                        if (u != null) {
                                            vxb vxbVar = new vxb();
                                            q5eVar.theme_params = vxbVar;
                                            vxbVar.data = u.toString();
                                        }
                                        q5eVar.invoice = l4cVar3;
                                        ConnectionsManager.getInstance(o5bVar2.a).sendRequest(q5eVar, new hp0((Object) o5bVar2, (Object) xa7Var3, (Object) l4cVar3, (Object) d8fVar3, (Object) Y, (byte) 17));
                                        return;
                                    }
                                }
                                d8fVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (xa7Var3 != null) {
                                    myd mydVar = new myd();
                                    mydVar.peer = gj7.w1(o5bVar2.a).n1(j7);
                                    mydVar.id.add(Integer.valueOf(xa7Var3.j1()));
                                    ConnectionsManager.getInstance(o5bVar2.a).sendRequest(mydVar, null);
                                    return;
                                }
                                return;
                            }
                            d8fVar3.a(Boolean.TRUE);
                            Utilities.d.b(new m4b(o5bVar2, (gfd) tLObject2, (byte) 2));
                            if (xa7Var4 != null && (message2 = xa7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = h50.e(context3, R.drawable.star_small_inner);
                                String M0 = ki6.M0(2131744541, null);
                                SpannableStringBuilder X2 = nm.X2(ki6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                k41 k41Var = new k41(Y.X(), Y.c);
                                k41Var.a.setImageDrawable(e);
                                k41Var.b.setText(M0);
                                k41Var.c.setText(X2);
                                Y.b(k41Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, ki6.M0(2131744505, null), nm.X2(ki6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null && (u86Var = launchActivity.z0) != null) {
                                        u86Var.c(z);
                                    }
                                    if ((l4cVar3 instanceof z4c) || !(((z4c) l4cVar3).purpose instanceof s8c)) {
                                        o5bVar2.Q(true);
                                    }
                                    if (xa7Var4 == null) {
                                        myd mydVar2 = new myd();
                                        mydVar2.peer = gj7.w1(o5bVar2.a).n1(j7);
                                        mydVar2.id.add(Integer.valueOf(xa7Var4.j1()));
                                        ConnectionsManager.getInstance(o5bVar2.a).sendRequest(mydVar2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, ki6.M0(2131744607, null), nm.X2(ki6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                u86Var.c(z);
                            }
                            if (l4cVar3 instanceof z4c) {
                            }
                            o5bVar2.Q(true);
                            if (xa7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, dwb dwbVar, w7f w7fVar) {
        if (dwbVar == null || dwbVar.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        wie F = F();
        if (context != null) {
            long j = dwbVar.subscription_pricing.amount;
            String str2 = dwbVar.title;
            m4c m4cVar = new m4c();
            m4cVar.hash = str;
            z6e z6eVar = new z6e();
            z6eVar.form_id = dwbVar.subscription_form_id;
            z6eVar.invoice = m4cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(z6eVar, new vf7(this, w7fVar, j, str2, context, F, dwbVar, str));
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
            int j1 = ((xa7) obj).j1();
            hashSet.add(Integer.valueOf(j1));
            if (this.Q.remove(Integer.valueOf(j1))) {
                this.R.put(Integer.valueOf(j1), new xna((Object) this, (Object) hashSet, (Object) runnable, (byte) 20));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        tte tteVar = gj7.w1(i).m4;
        TLRPC.TL_forumTopic g = tteVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            xo6 xo6Var = tteVar.a;
            if (((ArrayList) xo6Var.f(j)) != null) {
                tteVar.getMessagesStorage().H1(tteVar.getConnectionsManager().getCurrentTime(), -j, (List) xo6Var.f(j), true);
            }
            yv7.f(i).k(yv7.U3, Long.valueOf(j2));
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
    public final void b(xa7 xa7Var) {
        boolean z;
        fa4 fa4Var;
        e T2;
        j5b j5bVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = xa7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || xa7.p3(message)) {
                return;
            }
            j5b j5bVar2 = this.N;
            if (j5bVar2 == null || j5bVar2.g <= 0 || !j5bVar2.m || j5bVar2.n || j5bVar2.o) {
                if (!qk.a0(this.a, xa7.E0(xa7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(xa7.E0(xa7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(xa7.E0(xa7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int j1 = xa7Var.j1();
                if (z) {
                    this.Q.add(Integer.valueOf(j1));
                }
                long E0 = xa7.E0(xa7Var.k);
                ta taVar = new ta(this, z, (byte) 8);
                fa4Var = new fa4((Object) this, z, j1, (byte) 6);
                T2 = LaunchActivity.T();
                j5bVar = this.N;
                if (j5bVar != null && (j5bVar.o || j5bVar.n)) {
                    this.N = null;
                    j5bVar = null;
                }
                if (j5bVar == null) {
                    if (T2 == null || T2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        j5b j5bVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (j5bVar3.b == E0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (T2 != null || T2.isRemovingFromStack()) {
                    fa4Var.run();
                }
                j5b j5bVar4 = this.N;
                if (j5bVar4 == null) {
                    j5bVar4 = new j5b(T2, E0);
                    this.N = j5bVar4;
                }
                l41 l41Var = j5bVar4.e;
                h41 h41Var = j5bVar4.d;
                i5b i5bVar = j5bVar4.p;
                if (j5bVar4.n || j5bVar4.o) {
                    fa4Var.run();
                    return;
                }
                j5bVar4.g += r15;
                j5bVar4.k.add(xa7Var);
                j5bVar4.h += j;
                j5bVar4.i = taVar;
                j5bVar4.j.add(fa4Var);
                if (j5bVar4.m && !z) {
                    j5bVar4.m = false;
                    nm.r(i5bVar);
                    n41 n41Var = j5bVar4.c;
                    n41Var.j = 5000;
                    n41Var.i(r15);
                    if (System.currentTimeMillis() - j5bVar4.l > 500) {
                        l41Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        l41Var.setAlpha(0.0f);
                        l41Var.setVisibility(8);
                    }
                }
                n5b n5bVar = j5bVar4.f;
                if (n5bVar != null && j5bVar4.m) {
                    n5bVar.b = 3000L;
                    nm.r(i5bVar);
                    nm.i3(i5bVar, 3000L);
                }
                vo voVar = h41Var.b;
                int i2 = j5bVar4.g;
                if (i2 == 1) {
                    G = ki6.M0(2131747268, null);
                    i = 0;
                } else {
                    i = 0;
                    G = ki6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                voVar.setText(G);
                h41Var.c.setText(nm.X2(ki6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) j5bVar4.h))));
                h41Var.a.d();
                return;
            }
            z = true;
            int j12 = xa7Var.j1();
            if (z) {
            }
            long E02 = xa7.E0(xa7Var.k);
            ta taVar2 = new ta(this, z, (byte) 8);
            fa4Var = new fa4((Object) this, z, j12, (byte) 6);
            T2 = LaunchActivity.T();
            j5bVar = this.N;
            if (j5bVar != null) {
                this.N = null;
                j5bVar = null;
            }
            if (j5bVar == null) {
            }
            if (T2 != null) {
            }
            fa4Var.run();
        }
    }

    public final void b0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((f5b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            e5b e5bVar = (e5b) longSparseArray2.valueAt(i);
            f5b f5bVar = e5bVar.g;
            if (f5bVar != null) {
                f5bVar.p(tL_starGiftUnique);
            }
            Iterator it = e5bVar.h.values().iterator();
            while (it.hasNext()) {
                ((f5b) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m5b c0(final xa7 xa7Var, final yv1 yv1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        h5b b = h5b.b(xa7Var);
        int i = this.a;
        o5b v = v(i, false);
        Context q = q(yv1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = yv1Var.a();
            if (a >= 0) {
                str = n6f.l(yv1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(-a));
                if (O0 != null) {
                    str = O0.title;
                }
            }
            final byte b2 = 0;
            new h7b(q, yv1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: w4b
                public final /* synthetic */ o5b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(xa7Var, yv1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(xa7Var, yv1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        m5b m5bVar = this.B;
        if (m5bVar == null || !m5bVar.a.equals(b)) {
            m5b m5bVar2 = this.B;
            if (m5bVar2 != null) {
                m5bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            m5b m5bVar3 = new m5b(this, b, xa7Var, yv1Var, z);
            this.B = m5bVar3;
            m5bVar3.n = l;
        }
        if (this.B.h + j > gj7.w1(i).r4.O2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new m5b(this, b, xa7Var, yv1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = yv1Var.a();
            if (a2 >= 0) {
                str2 = n6f.l(yv1Var.getMessagesController().b2(Long.valueOf(a2)));
            } else {
                tub O02 = yv1Var.getMessagesController().O0(Long.valueOf(-a2));
                str2 = O02 != null ? O02.title : "";
            }
            final byte b3 = 1;
            new h7b(q, yv1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: w4b
                public final /* synthetic */ o5b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(xa7Var, yv1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(xa7Var, yv1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        m5b m5bVar4 = this.B;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message.reactions == null) {
                message.reactions = new rfc();
                TLRPC.Message message2 = xa7Var.k;
                message2.reactions.reactions_as_tags = xa7.E0(message2) == b6f.h(xa7Var.K1).e();
                xa7Var.k.reactions.can_see_list = xa7Var.B3() || xa7Var.C3();
            }
            for (int i2 = 0; i2 < xa7Var.k.reactions.results.size(); i2++) {
                if (!(xa7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            k5b k5bVar = m5bVar4.p;
            o5b o5bVar = m5bVar4.q;
            int i3 = o5bVar.a;
            h41 h41Var = m5bVar4.e;
            xa7 xa7Var2 = m5bVar4.b;
            if (!m5bVar4.i || m5bVar4.j) {
                boolean z4 = y21.a;
            } else {
                m5bVar4.h += j;
                System.currentTimeMillis();
                h41Var.c.a();
                h41Var.c.c(nm.X2(ki6.G((int) m5bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (m5bVar4.m) {
                    m5bVar4.f.b = 5000L;
                    nm.r(k5bVar);
                    nm.i3(k5bVar, 5000L);
                }
                int i4 = yv7.q1;
                if (z3) {
                    m5bVar4.l = true;
                    xa7Var2.f((int) j, m5bVar4.c(), true);
                    o5bVar.g += j;
                    yv7.f(i3).k(i4, Long.valueOf(xa7.E0(xa7Var2.k)), Integer.valueOf(xa7Var2.j1()), xa7Var2.k.reactions);
                    yv7.f(i3).k(yv7.E3, new Object[0]);
                } else {
                    m5bVar4.l = false;
                    TLRPC.Message message3 = xa7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new rfc();
                        TLRPC.Message message4 = xa7Var2.k;
                        message4.reactions.reactions_as_tags = xa7.E0(message4) == b6f.h(xa7Var2.K1).e();
                        xa7Var2.k.reactions.can_see_list = xa7Var2.B3() || xa7Var2.C3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < xa7Var2.k.reactions.results.size(); i5++) {
                        if (xa7Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = xa7Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        xa7Var2.k.reactions.results.add(0, tL_reactionCount);
                        m5bVar4.k--;
                    }
                    yv7.f(i3).k(i4, Long.valueOf(xa7.E0(xa7Var2.k)), Integer.valueOf(xa7Var2.j1()), xa7Var2.k.reactions);
                    m5bVar4.k += j;
                }
                h41Var.b.setText(m5bVar4.d());
            }
            m5b m5bVar5 = this.B;
            m5bVar5.n = l;
            return m5bVar5;
        }
        if (!z) {
            z3 = false;
            k5b k5bVar2 = m5bVar4.p;
            o5b o5bVar2 = m5bVar4.q;
            int i32 = o5bVar2.a;
            h41 h41Var2 = m5bVar4.e;
            xa7 xa7Var22 = m5bVar4.b;
            if (m5bVar4.i) {
            }
            boolean z42 = y21.a;
            m5b m5bVar52 = this.B;
            m5bVar52.n = l;
            return m5bVar52;
        }
        z3 = true;
        k5b k5bVar22 = m5bVar4.p;
        o5b o5bVar22 = m5bVar4.q;
        int i322 = o5bVar22.a;
        h41 h41Var22 = m5bVar4.e;
        xa7 xa7Var222 = m5bVar4.b;
        if (m5bVar4.i) {
        }
        boolean z422 = y21.a;
        m5b m5bVar522 = this.B;
        m5bVar522.n = l;
        return m5bVar522;
    }

    public final void d(Activity activity, uqc uqcVar, w7f w7fVar, p5c p5cVar) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!gj7.w1(i).p5()) {
            e R = LaunchActivity.R();
            if (R == null || R.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(R.getContext(), R.getResourceProvider());
                return;
            }
        }
        boolean z = gj7.w1(this.a).r4.A0.f && p5cVar != null;
        if ((!y21.b() && ck0.h().j()) || z) {
            if (!ck0.h().j()) {
                w7fVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            u8c u8cVar = new u8c();
            u8cVar.stars = uqcVar.stars;
            u8cVar.currency = uqcVar.currency;
            u8cVar.amount = uqcVar.amount;
            q75 q75Var = new q75();
            q75Var.b = "inapp";
            q75Var.a = uqcVar.store_product;
            a99 a = q75Var.a();
            tg4.b("StarsController.buy starts queryProductDetails");
            ck0.h().o(Arrays.asList(a), new yu((Object) w7fVar, (Object) u8cVar, (Object) uqcVar, (Object) activity, (byte) 25));
            return;
        }
        u8c u8cVar2 = new u8c();
        u8cVar2.stars = uqcVar.stars;
        u8cVar2.amount = uqcVar.amount;
        u8cVar2.currency = uqcVar.currency;
        u8cVar2.spend_purpose_peer = p5cVar;
        z4c z4cVar = new z4c();
        z4cVar.purpose = u8cVar2;
        q5e q5eVar = new q5e();
        JSONObject u = ny0.u(F(), false);
        if (u != null) {
            vxb vxbVar = new vxb();
            q5eVar.theme_params = vxbVar;
            vxbVar.data = u.toString();
        }
        q5eVar.invoice = z4cVar;
        ConnectionsManager.getInstance(i).sendRequest(q5eVar, new zv8(this, w7fVar, z4cVar, (byte) 20));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final w7f w7fVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wie F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof ckc)) && context2 != null) {
            if (!this.e) {
                o(new mg7((Object) this, (Object) w7fVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof ckc)) {
                return;
            } else {
                i = ((ckc) tLObject).months;
            }
            final String k = fj3.k(this.a, j);
            final q4c q4cVar = new q4c();
            q4cVar.user_id = gj7.w1(this.a).s1(j);
            q4cVar.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                q4cVar.flags |= 1;
                q4cVar.message = tL_textWithEntities;
            }
            q5e q5eVar = new q5e();
            JSONObject u = ny0.u(F, false);
            if (u != null) {
                vxb vxbVar = new vxb();
                q5eVar.theme_params = vxbVar;
                vxbVar.data = u.toString();
            }
            q5eVar.invoice = q4cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(q5eVar, new RequestDelegate() { // from class: c4b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final o5b o5bVar = o5b.this;
                    final w7f w7fVar2 = w7fVar;
                    final q4c q4cVar2 = q4cVar;
                    final Context context3 = context2;
                    final wie wieVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    nm.h3(new Runnable() { // from class: k4b
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof bfd;
                            final w7f w7fVar3 = w7fVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                o5b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                w7fVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            bfd bfdVar = (bfd) tLObject4;
                            z6e z6eVar = new z6e();
                            z6eVar.form_id = bfdVar.form_id;
                            z6eVar.invoice = q4cVar2;
                            ArrayList<mac> arrayList = bfdVar.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                mac macVar = arrayList.get(i2);
                                i2++;
                                j3 += macVar.amount;
                            }
                            final o5b o5bVar2 = o5b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o5bVar2.a);
                            final Context context4 = context3;
                            final wie wieVar2 = wieVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(z6eVar, new RequestDelegate() { // from class: q4b
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final o5b o5bVar3 = o5b.this;
                                    final w7f w7fVar4 = w7fVar3;
                                    final Context context5 = context4;
                                    final wie wieVar3 = wieVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    nm.h3(new Runnable() { // from class: y4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            u86 u86Var;
                                            o5b o5bVar4 = o5b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            w7f w7fVar5 = w7fVar4;
                                            Context context6 = context5;
                                            wie wieVar4 = wieVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            u41 Y = (R == null || R.visibleDialog != null) ? u41.Y() : u41.b0(R);
                                            if (!(tLObject8 instanceof gfd)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!gj7.w1(o5bVar4.a).p5()) {
                                                            w7fVar5.a(Boolean.FALSE, null);
                                                            o5b.d0(context6, wieVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            h7b h7bVar = new h7b(context6, wieVar4, j7, 6, str4, new xn1((Object) o5bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) w7fVar5, (byte) 5), 0L);
                                                            h7bVar.setOnDismissListener(new g4b((byte) 2, w7fVar5, zArr));
                                                            h7bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        w7fVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                w7fVar5.a(Boolean.FALSE, null);
                                                Y.Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                                return;
                                            }
                                            Utilities.d.b(new m4b(o5bVar4, (gfd) tLObject8, (byte) 4));
                                            o5bVar4.Q(true);
                                            w7fVar5.a(Boolean.TRUE, null);
                                            ewf b = ml0.a(o5bVar4.a).b();
                                            if (b != null && b.e(j8)) {
                                                gj7.w1(o5bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            gj7.w1(o5bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity == null || (u86Var = launchActivity.z0) == null) {
                                                return;
                                            }
                                            u86Var.c(true);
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
        xa7 xa7Var = (xa7) list.get(0);
        long E0 = xa7.E0(xa7Var.k);
        int i = this.a;
        if (E0 >= 0) {
            gj7.w1(i).k3(gj7.w1(i).b2(Long.valueOf(E0)), 0, true, null);
        } else {
            gj7.w1(i).j3(0, -E0, true);
        }
        u41.b0(LaunchActivity.T()).Q(R.raw.error, 36, s7b.b1(TextUtils.concat(ki6.G((int) xa7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", ki6.G((int) xa7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final afd afdVar, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final w7f w7fVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wie F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new ku0(this, w7fVar, afdVar, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = fj3.k(this.a, j);
        w4c w4cVar = new w4c();
        w4cVar.slug = starGift.slug;
        w4cVar.to_id = gj7.w1(this.a).n1(j);
        w4cVar.ton = this.b;
        w4cVar.message = tL_textWithEntities;
        w4cVar.show_name = !z;
        q5e q5eVar = new q5e();
        JSONObject u = ny0.u(F, false);
        if (u != null) {
            vxb vxbVar = new vxb();
            q5eVar.theme_params = vxbVar;
            vxbVar.data = u.toString();
        }
        q5eVar.invoice = w4cVar;
        z6e z6eVar = new z6e();
        z6eVar.form_id = afdVar.form_id;
        z6eVar.invoice = w4cVar;
        ArrayList<mac> arrayList = afdVar.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(z6eVar, new RequestDelegate() { // from class: l4b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final o5b o5bVar = o5b.this;
                final w7f w7fVar2 = w7fVar;
                final Context context3 = context2;
                final wie wieVar = F;
                final long j4 = j3;
                final String str = k;
                final afd afdVar2 = afdVar;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                nm.h3(new Runnable() { // from class: p4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        u86 u86Var;
                        char c;
                        final o5b o5bVar2 = o5b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final w7f w7fVar3 = w7fVar2;
                        Context context4 = context3;
                        wie wieVar2 = wieVar;
                        long j6 = j4;
                        String str2 = str;
                        final afd afdVar3 = afdVar2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        u41 Y = (R == null || R.visibleDialog != null) ? u41.Y() : u41.b0(R);
                        byte b = 0;
                        if (!(tLObject2 instanceof gfd)) {
                            if (tL_error2 == null) {
                                c = 0;
                            } else {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!gj7.w1(o5bVar2.a).p5()) {
                                        w7fVar3.a(Boolean.FALSE, null);
                                        o5b.d0(context4, wieVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        h7b h7bVar = new h7b(context4, wieVar2, j6, 6, str2, new Runnable() { // from class: a4b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                o5b.this.f(afdVar3, starGift3, j7, tL_textWithEntities3, z3, w7fVar3);
                                            }
                                        }, 0L);
                                        h7bVar.setOnDismissListener(new g4b((byte) 0, w7fVar3, zArr));
                                        h7bVar.show();
                                        return;
                                    }
                                }
                                c = 0;
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    w7fVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            w7fVar3.a(Boolean.FALSE, null);
                            String str3 = tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS";
                            Object[] objArr = new Object[1];
                            objArr[c] = str3;
                            Y.Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, objArr)).j();
                            return;
                        }
                        Utilities.d.b(new m4b(o5bVar2, (gfd) tLObject2, b));
                        o5bVar2.D = false;
                        o5bVar2.E = true;
                        o5bVar2.G = 0L;
                        o5bVar2.U();
                        o5bVar2.M(j7);
                        o5bVar2.Q(true);
                        w7fVar3.a(Boolean.TRUE, null);
                        ewf b2 = ml0.a(o5bVar2.a).b();
                        if (b2 != null && b2.e(j7)) {
                            gj7.w1(o5bVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        gj7.w1(o5bVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || (u86Var = launchActivity.z0) == null) {
                            return;
                        }
                        u86Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new o99((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final sca scaVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wie F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: v3b
                @Override // java.lang.Runnable
                public final void run() {
                    o5b o5bVar = o5b.this;
                    boolean z3 = o5bVar.e;
                    sca scaVar2 = scaVar;
                    if (z3) {
                        o5bVar.g(starGift, z, z2, j, tL_textWithEntities, scaVar2);
                    } else {
                        o5b.c("NO_BALANCE");
                        scaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = fj3.k(this.a, j);
        final s4c s4cVar = new s4c();
        s4cVar.hide_name = z;
        s4cVar.peer = gj7.w1(this.a).n1(j);
        s4cVar.gift_id = starGift.id;
        s4cVar.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            s4cVar.flags |= 2;
            s4cVar.message = tL_textWithEntities;
        }
        q5e q5eVar = new q5e();
        JSONObject u = ny0.u(F, false);
        if (u != null) {
            vxb vxbVar = new vxb();
            q5eVar.theme_params = vxbVar;
            vxbVar.data = u.toString();
        }
        q5eVar.invoice = s4cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(q5eVar, new RequestDelegate() { // from class: w3b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final o5b o5bVar = o5b.this;
                final sca scaVar2 = scaVar;
                final s4c s4cVar2 = s4cVar;
                final Context context3 = context2;
                final wie wieVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                nm.h3(new Runnable() { // from class: j4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof afd;
                        final sca scaVar3 = scaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            o5b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            scaVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        afd afdVar = (afd) tLObject2;
                        z6e z6eVar = new z6e();
                        z6eVar.form_id = afdVar.form_id;
                        z6eVar.invoice = s4cVar2;
                        ArrayList<mac> arrayList = afdVar.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            mac macVar = arrayList.get(i);
                            i++;
                            j3 += macVar.amount;
                        }
                        final o5b o5bVar2 = o5b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o5bVar2.a);
                        final Context context4 = context3;
                        final wie wieVar2 = wieVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(z6eVar, new RequestDelegate() { // from class: o4b
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final o5b o5bVar3 = o5b.this;
                                final sca scaVar4 = scaVar3;
                                final Context context5 = context4;
                                final wie wieVar3 = wieVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                nm.h3(new Runnable() { // from class: x3b
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r9v5 */
                                    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r9v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        u86 u86Var;
                                        ?? r9;
                                        o5b o5bVar4 = o5b.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        sca scaVar5 = scaVar4;
                                        Context context6 = context5;
                                        wie wieVar4 = wieVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e R = LaunchActivity.R();
                                        u41 Y = (R == null || R.visibleDialog != null) ? u41.Y() : u41.b0(R);
                                        if (!(tLObject4 instanceof gfd)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!gj7.w1(o5bVar4.a).p5()) {
                                                        scaVar5.a(Boolean.FALSE, null);
                                                        o5b.d0(context6, wieVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        h7b h7bVar = new h7b(context6, wieVar4, j7, 6, str5, new r4b(o5bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, scaVar5), 0L);
                                                        h7bVar.setOnDismissListener(new yg(scaVar5, zArr, (byte) 16));
                                                        h7bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    scaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    scaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            scaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new m4b(o5bVar4, (gfd) tLObject4, (byte) 3));
                                        o5bVar4.D = false;
                                        o5bVar4.E = true;
                                        o5bVar4.G = 0L;
                                        o5bVar4.U();
                                        o5bVar4.M(j8);
                                        o5bVar4.Q(true);
                                        scaVar5.a(Boolean.TRUE, null);
                                        ewf b = ml0.a(o5bVar4.a).b();
                                        if (b != null && b.e(j8)) {
                                            gj7.w1(o5bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = nm.X2(ki6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            vub P0 = gj7.w1(o5bVar4.a).P0(j9);
                                            if (P0 != null) {
                                                P0.stargifts_count++;
                                                P0.flags2 |= 262144;
                                                gj7.w1(o5bVar4.a).i4(P0);
                                            }
                                            if (R instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) R;
                                                if (profileActivity.a() == j8) {
                                                    my8 my8Var = profileActivity.R;
                                                    if (my8Var != null) {
                                                        my8Var.T1(true);
                                                        profileActivity.R.m1(14);
                                                        r9 = 0;
                                                        profileActivity.H3(false);
                                                    } else {
                                                        r9 = 0;
                                                    }
                                                    u41 b0 = u41.b0(R);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = ki6.M0(2131744562, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r9] = str4;
                                                        spannableStringBuilder = nm.X2(ki6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r9);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new mg7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            R.presentFragment(profileActivity2);
                                        } else if ((R instanceof yv1) && ((yv1) R).a() == j8) {
                                            u41 b02 = u41.b0(R);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = ki6.M0(2131744562, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = nm.X2(ki6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            yv7 f = yv7.f(o5bVar4.a);
                                            int i3 = yv7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            yv7.f(o5bVar4.a).k(yv7.t, Long.valueOf(j8), bool);
                                            yv1 ra = yv1.ra(j8);
                                            ra.whenFullyVisible(new o99((Object) ra, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            R.presentFragment(ra);
                                        }
                                        gj7.w1(o5bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || (u86Var = launchActivity.z0) == null) {
                                            return;
                                        }
                                        u86Var.c(true);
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
            new h7b(launchActivity, null, j, 4, str, new sd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        n41 K = u41.b0(T2).K(R.raw.stars_topup, ki6.M0(2131744417, null), ki6.M0(2131744416, null), new u0b((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        tmd tmdVar = new tmd();
        int i = this.a;
        tmdVar.user_id = gj7.w1(i).s1(j);
        if (j2 != 0) {
            tmdVar.parent_peer = gj7.w1(i).n1(j2);
        }
        tmdVar.refund_charged = z;
        tmdVar.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(tmdVar, new RequestDelegate() { // from class: u4b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new nk7(o5b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, dwb dwbVar, w7f w7fVar) {
        if (dwbVar == null || dwbVar.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        wie F = F();
        long j = dwbVar.subscription_pricing.amount;
        if (context2 != null) {
            int i = b6f.w0;
            byte b = 0;
            boolean[] zArr = {false};
            a5b a5bVar = new a5b(this, j, i, zArr, w7fVar, context2, F, dwbVar, str);
            r0b r0bVar = new r0b(this, zArr, w7fVar);
            dz0 h = g59.h(1, F, context2, false);
            LinearLayout j2 = g59.j(context2, 1);
            j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new y6b(context2, 40, 0), nqh.c(-1.0f, -1));
            cg0 cg0Var = new cg0(context2);
            cg0Var.setRoundRadius(nm.M(80.0f));
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.r(dwbVar.color);
            String str2 = dwbVar.title;
            sd0Var.A = true;
            sd0Var.n = (byte) 0;
            sd0Var.m = false;
            sd0.a(str2, null, null, sd0Var.q);
            TLRPC.Photo photo = dwbVar.photo;
            if (photo != null) {
                cg0Var.m(yt5.i(og4.y(photo.sizes, nm.M(80.0f), false, null, false), dwbVar.photo), "80_80", sd0Var, dwbVar);
            } else {
                cg0Var.setImageDrawable(sd0Var);
            }
            frameLayout.addView(cg0Var, nqh.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = aje.b5;
            cke.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, nqh.e(26, 26, 17));
            imageView.setTranslationX(nm.M(26.0f));
            imageView.setTranslationY(nm.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, nqh.e(26, 26, 17));
            imageView2.setTranslationX(nm.M(26.0f));
            imageView2.setTranslationY(nm.M(26.0f));
            g7b g7bVar = new g7b(i, F, context2);
            cxh.a(g7bVar);
            g7bVar.setOnClickListener(new n6b(g7bVar, b));
            frameLayout.addView(g7bVar, nqh.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, nqh.r(-1, yv7.B1, 7));
            TextView k = g59.k(context2, 1, 20.0f);
            k.setTypeface(nm.o());
            int i3 = aje.d5;
            vs8.y(k, i3, F, null, 2131744465);
            k.setGravity(17);
            TextView l = g59.l(j2, k, nqh.t(-2, -2, 1, 0, 8, 0, 0), context2);
            l.setTextSize(1, 14.0f);
            cke.X(l, i3, F);
            rqc rqcVar = dwbVar.subscription_pricing;
            int i4 = rqcVar.period;
            if (i4 == 2592000) {
                l.setText(nm.X2(ki6.G((int) rqcVar.amount, "StarsSubscribeText", dwbVar.title)));
            } else {
                l.setText(nm.X2(ki6.G((int) rqcVar.amount, "StarsSubscribeTextTest", dwbVar.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            l.setMaxWidth(ym5.a(l.getText(), l.getPaint()));
            l.setGravity(17);
            j2.addView(l, nqh.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(dwbVar.about)) {
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 14.0f);
                cke.X(textView, i3, F);
                textView.setText(nz3.m(dwbVar.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setGravity(17);
                j2.addView(textView, nqh.t(-2, -2, 1, 0, 6, 0, 22));
            }
            v61 v61Var = new v61(F, context2, true);
            v61Var.i(ki6.M0(2131744474, null), false, true);
            j2.addView(v61Var, nqh.o(-1, 48));
            kd6 kd6Var = new kd6(context2, F);
            kd6Var.setText(nm.S2(ki6.M0(2131744473, null), -1, 0, new qh1(context2, (byte) 19), null));
            kd6Var.setGravity(17);
            kd6Var.setTextSize(1, 13.0f);
            cke.X(kd6Var, aje.v6, F);
            cke.G(kd6Var, aje.Rc, F);
            j2.addView(kd6Var, nqh.t(-1, -2, 49, 14, 14, 14, 6));
            h.Q = j2;
            v61Var.setOnClickListener(new k35(a5bVar, h, v61Var, (byte) 22));
            h.setOnDismissListener(new ri8(r0bVar, (byte) 9));
            h.F(i2);
            e T2 = LaunchActivity.T();
            if (!nm.S1() && T2 != null && !nm.w1(T2)) {
                h.U(T2);
            }
            h.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = yv7.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            yv7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            yv7.f(i2).k(i, new Object[0]);
        }
    }

    public final dmc k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i >= longSparseArray.size()) {
                return null;
            }
            f5b f5bVar = (f5b) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < f5bVar.l.size(); i2++) {
                dmc dmcVar = (dmc) f5bVar.l.get(i2);
                if (dmcVar != null && (starGift = dmcVar.gift) != null && starGift.id == j) {
                    return dmcVar;
                }
            }
            i++;
        }
    }

    public final void k0(final xa7 xa7Var, final long j, final Runnable runnable, final boolean z) {
        int i;
        if (xa7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = xa7.E0(xa7Var.k);
        final int j1 = xa7Var.j1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7Var.k.media;
        cxd cxdVar = new cxd();
        int i2 = this.a;
        cxdVar.peer = gj7.w1(i2).n1(E0);
        cxdVar.flags |= 32768;
        cxdVar.schedule_date = xa7Var.k.date;
        cxdVar.id = j1;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        byte b = 0;
        int i3 = 0;
        while (i3 < tL_messageMediaPaidMedia.extended_media.size()) {
            efc efcVar = tL_messageMediaPaidMedia.extended_media.get(i3);
            if (!(efcVar instanceof ffc)) {
                runnable.run();
                return;
            }
            TLRPC.MessageMedia messageMedia = ((ffc) efcVar).media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                f6c f6cVar = new f6c(b);
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                i = i3;
                f6cVar.id = photo.id;
                f6cVar.access_hash = photo.access_hash;
                f6cVar.file_reference = photo.file_reference;
                tL_inputMediaPhoto.id = f6cVar;
                tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaPhoto);
            } else {
                i = i3;
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    i3c i3cVar = new i3c((byte) 0);
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) messageMedia).document;
                    i3cVar.id = document.id;
                    i3cVar.access_hash = document.access_hash;
                    i3cVar.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = i3cVar;
                    tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaDocument);
                }
            }
            i3 = i + 1;
            b = 0;
        }
        cxdVar.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i2).sendRequest(cxdVar, new RequestDelegate() { // from class: v4b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new nl7(o5b.this, tLObject, runnable, tL_error, z, E0, j1, xa7Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            k6e k6eVar = new k6e();
            k6eVar.ton = this.b;
            k6eVar.peer = new y5c();
            ConnectionsManager.getInstance(this.a).sendRequest(k6eVar, new ata(this, runnable, (byte) 5));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        uk n = uk.n(this.f);
        return uk.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final uk p() {
        uk m = uk.m(m());
        if (m == null) {
            return uk.j(0L, this.b ? vk.b : vk.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new f6e(), new t4b(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new g6e(), new t4b(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new m6e(), new t4b(this, (byte) 1));
        return this.j;
    }

    public final long x(xa7 xa7Var) {
        Long l;
        m5b m5bVar = this.B;
        if (m5bVar != null && m5bVar.a.equals(h5b.b(xa7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long E1 = xa7Var == null ? null : xa7Var.E1();
        if (E1 != null) {
            return E1.longValue();
        }
        Long B1 = gj7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(h5b h5bVar, qfc qfcVar) {
        ArrayList<tfc> arrayList;
        Long l;
        m5b m5bVar = this.B;
        if (m5bVar != null && m5bVar.a.equals(h5bVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (qfcVar != null && (arrayList = qfcVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                tfc tfcVar = arrayList.get(i);
                i++;
                tfc tfcVar2 = tfcVar;
                if (tfcVar2 != null && tfcVar2.my) {
                    if (tfcVar2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    cic cicVar = tfcVar2.peer_id;
                    if (cicVar != null) {
                        l2 = Long.valueOf(fj3.n(cicVar));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = gj7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, d8f d8fVar) {
        vkd vkdVar = new vkd();
        int i = this.a;
        vkdVar.user_id = gj7.w1(i).s1(j);
        if (j2 != 0) {
            vkdVar.parent_peer = gj7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(vkdVar, new hi1(d8fVar, (byte) 2));
    }
}
