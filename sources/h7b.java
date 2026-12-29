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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h7b {
    public static volatile h7b[][] S = (h7b[][]) Array.newInstance((Class<?>) h7b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public f7b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public c7b N;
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

    public h7b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static ule F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static h7b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, uk ukVar) {
        return ukVar == null || u(i, ukVar.a).p().b >= ukVar.b;
    }

    public static void c(String str) {
        e R = LaunchActivity.R();
        ((R == null || R.visibleDialog != null) ? v41.Y() : v41.b0(R)).Q(R.raw.error, 36, v41.W(str)).j();
    }

    public static void d0(Context context, ule uleVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String M0 = fj6.M0(2131744480, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131744481, null);
        h50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static boolean h(voc vocVar, voc vocVar2) {
        int i = vocVar.flags;
        if ((i & 2048) == 0 || (vocVar2.flags & 2048) == 0 || vocVar.saved_id != vocVar2.saved_id) {
            return ((i & 8) == 0 || (vocVar2.flags & 8) == 0 || vocVar.msg_id != vocVar2.msg_id) ? false : true;
        }
        return true;
    }

    public static xrc i(ArrayList arrayList, Class cls) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xrc xrcVar = (xrc) obj;
            if (cls.isInstance(xrcVar)) {
                return (xrc) cls.cast(xrcVar);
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
            xrc xrcVar = (xrc) obj;
            if (cls.isInstance(xrcVar)) {
                arrayList2.add((xrc) cls.cast(xrcVar));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof v5e) {
            return ((v5e) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof u5e) {
            return ((u5e) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof b0e) {
            return ((b0e) tLObject).allow_paid_stars / r4.id.size();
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

    public static h7b t(int i) {
        return v(i, false);
    }

    public static h7b u(int i, vk vkVar) {
        return v(i, vkVar == vk.b);
    }

    public static h7b v(int i, boolean z) {
        h7b h7bVar;
        h7b h7bVar2 = S[z ? 1 : 0][i];
        if (h7bVar2 != null) {
            return h7bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            h7bVar = S[z ? 1 : 0][i];
            if (h7bVar == null) {
                h7b[] h7bVarArr = S[z ? 1 : 0];
                h7b h7bVar3 = new h7b(i, z);
                h7bVarArr[i] = h7bVar3;
                h7bVar = h7bVar3;
            }
        }
        return h7bVar;
    }

    public final long A(int i, long j) {
        f7b f7bVar = this.B;
        if (f7bVar == null) {
            return 0L;
        }
        a7b a7bVar = f7bVar.a;
        if (a7bVar.a == j && a7bVar.b == i && f7bVar.l) {
            return f7bVar.h;
        }
        return 0L;
    }

    public final long B(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || dc7Var.y3()) && dc7Var.k.fwd_from != null) ? A(dc7Var.k.fwd_from.saved_from_msg_id, dc7Var.d1()) : A(dc7Var.j1(), dc7.E0(dc7Var.k));
    }

    public final x6b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        x6b x6bVar = (x6b) longSparseArray.get(j);
        if (x6bVar != null || !z) {
            return x6bVar;
        }
        x6b x6bVar2 = new x6b(this.a, j);
        longSparseArray.put(j, x6bVar2);
        return x6bVar2;
    }

    public final y6b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        y6b y6bVar = (y6b) longSparseArray.get(j);
        if (y6bVar != null || !z) {
            return y6bVar;
        }
        y6b y6bVar2 = new y6b(this.a, j, true);
        longSparseArray.put(j, y6bVar2);
        return y6bVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ubf ubfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        ule F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new mu0((Object) this, (Object) ubfVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        n7c n7cVar = new n7c();
        n7cVar.slug = starGift.slug;
        n7cVar.to_id = mk7.w1(this.a).n1(j);
        n7cVar.ton = this.b;
        n7cVar.message = tL_textWithEntities;
        n7cVar.show_name = !z;
        n8e n8eVar = new n8e();
        JSONObject u = ny0.u(F, false);
        if (u != null) {
            d0c d0cVar = new d0c();
            n8eVar.theme_params = d0cVar;
            d0cVar.data = u.toString();
        }
        n8eVar.invoice = n7cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(n8eVar, new sua(this, ubfVar, (byte) 7));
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

    public final void H(long j, ubf ubfVar) {
        sid sidVar = (sid) this.M.get(Long.valueOf(j));
        if (sidVar != null) {
            ubfVar.a(sidVar);
            return;
        }
        z8e z8eVar = new z8e();
        z8eVar.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(z8eVar, new eg7((Object) this, j, (Object) ubfVar, (byte) 17));
    }

    public final void J(w9c w9cVar, ubf ubfVar) {
        ze zeVar = new ze(3, null, a.b);
        zeVar.r(200L);
        s8e s8eVar = new s8e();
        s8eVar.stargift.add(w9cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(s8eVar, new rv0((Object) this, (Object) zeVar, (Object) w9cVar, (Object) ubfVar, (byte) 22));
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
        y6b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        x6b x6bVar = (x6b) this.K.get(j);
        if (x6bVar != null) {
            x6bVar.g();
        }
    }

    public final void N(l2d l2dVar) {
        if (l2dVar != null) {
            long j = l2dVar.id;
            y6b D = D(j, false);
            if (D != null && D.n != l2dVar.stargifts_count) {
                D.k(false);
            }
            x6b x6bVar = (x6b) this.K.get(j);
            if (x6bVar != null) {
                x6bVar.g();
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
            if (((y6b) longSparseArray.valueAt(i)).j(str)) {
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
            x6b x6bVar = (x6b) longSparseArray2.valueAt(i2);
            y6b y6bVar = x6bVar.g;
            boolean z = y6bVar != null && y6bVar.j(str);
            Iterator it = x6bVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((y6b) it.next()).j(str);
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
        mk7.w1(i).o4(arrayList2, true);
        mk7.w1(i).h4(arrayList3, true);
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
        ex7.f(i).k(ex7.L3, new Object[0]);
        U();
    }

    public final void T(uid uidVar) {
        this.C = false;
        this.D = true;
        boolean z = uidVar instanceof vid;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (!z) {
            if (uidVar instanceof wid) {
                int i2 = this.F;
                long currentTimeMillis = System.currentTimeMillis();
                this.G = currentTimeMillis;
                cn7 c0 = cn7.c0(i);
                c0.a.b(new rl7(c0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        vid vidVar = (vid) uidVar;
        mk7.w1(i).o4(vidVar.users, false);
        mk7.w1(i).h4(vidVar.chats, false);
        cn7.c0(i).s1(vidVar.users, vidVar.chats, true, true);
        arrayList.clear();
        arrayList.addAll(vidVar.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new tn((byte) 17)), new tn((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new tn((byte) 19)));
        this.F = vidVar.hash;
        this.G = System.currentTimeMillis();
        ex7.f(i).k(ex7.L3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = vidVar.gifts;
        int i3 = this.F;
        long j = this.G;
        cn7 c02 = cn7.c0(i);
        c02.a.b(new rl7(c02, arrayList4, i3, j));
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
                fq9 fq9Var = new fq9(this, (byte) 14);
                b9e b9eVar = new b9e();
                b9eVar.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(b9eVar, new dra(fq9Var, b));
                return;
            }
            w6a w6aVar = new w6a(this, (byte) 16);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            cn7 c0 = cn7.c0(i);
            c0.a.b(new g6b(c0, arrayList3, arrayList2, arrayList, w6aVar, (byte) 1));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        i9e i9eVar = new i9e();
        i9eVar.peer = new p8c();
        String str = this.w;
        i9eVar.offset = str;
        if (str == null) {
            i9eVar.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(i9eVar, new m6b(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        k9e k9eVar = new k9e();
        k9eVar.ton = this.b;
        k9eVar.peer = new p8c();
        k9eVar.inbound = i == 1;
        k9eVar.outbound = i == 2;
        String str = this.s[i];
        k9eVar.offset = str;
        if (str == null) {
            k9eVar.offset = "";
        }
        k9eVar.limit = 50;
        ConnectionsManager.getInstance(this.a).sendRequest(k9eVar, new j32(this, i, (byte) 6));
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
    public final void X(dc7 dc7Var, c7c c7cVar, vhd vhdVar, Runnable runnable, ubf ubfVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        dz0 dz0Var;
        dl9 dl9Var;
        u6b u6bVar;
        dc7 dc7Var2;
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
        k2d b2;
        zhc zhcVar;
        ukc ukcVar;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        TLRPC.Message message2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        s8b s8bVar;
        ViewGroup viewGroup4;
        au5 au5Var;
        ukc ukcVar2;
        if (vhdVar == null || vhdVar.invoice == null) {
            return;
        }
        mk7.w1(this.a).o4(vhdVar.users, false);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        ule F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new i3a(this, runnable, dc7Var, c7cVar, vhdVar, ubfVar, (byte) 12));
                return;
            }
            ArrayList<ddc> arrayList = vhdVar.invoice.prices;
            int size = arrayList.size();
            int i7 = 0;
            long j3 = 0;
            while (i7 < size) {
                ddc ddcVar = arrayList.get(i7);
                i7++;
                j3 += ddcVar.amount;
            }
            if (dc7Var == null || dc7Var.D != 29) {
                j = vhdVar.bot_id;
            } else {
                TLRPC.Message message3 = dc7Var.k;
                zhc zhcVar2 = message3.fwd_from;
                j = (zhcVar2 == null || (ukcVar2 = zhcVar2.from_id) == null) ? dc7.E0(message3) : gj3.n(ukcVar2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                k2d b22 = mk7.w1(i8).b2(Long.valueOf(j4));
                String r = faf.r(b22);
                z2 = !faf.v(b22);
                str = r;
                z = false;
                j2 = j3;
            } else {
                mk7 w1 = mk7.w1(i8);
                z = false;
                j2 = j3;
                bxb O0 = w1.O0(Long.valueOf(-j4));
                str = O0 == null ? "" : O0.title;
                z2 = false;
            }
            String str4 = vhdVar.title;
            runnable.run();
            int i9 = vhdVar.invoice.subscription_period;
            boolean[] zArr = new boolean[1];
            zArr[z ? 1 : 0] = z;
            int i10 = this.a;
            z4d z4dVar = vhdVar.photo;
            long j5 = j2;
            u6b u6bVar2 = new u6b(this, j5, zArr, ubfVar, context2, F, z2, str, dc7Var, c7cVar, vhdVar, i9, j4);
            dl9 dl9Var2 = new dl9(this, zArr, ubfVar);
            dz0 h = y69.h(1, F, context2, false);
            k2d b23 = mk7.w1(i10).b2(Long.valueOf(j4));
            LinearLayout j6 = y69.j(context2, 1);
            j6.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new r8b(context2, 40, 0), euh.c(-1.0f, -1));
            if (dc7Var == null || (message2 = dc7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                dz0Var = h;
                dl9Var = dl9Var2;
                u6bVar = u6bVar2;
                dc7Var2 = dc7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (z4dVar != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    cg0 cg0Var = new cg0(context2);
                    cg0Var.setRoundRadius(nm.M(18.0f));
                    cg0Var.q(au5.p(wyf.c(z4dVar)), "80_80", null, null);
                    frameLayout2.addView(cg0Var, euh.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, euh.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(nm.r1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(l9b.c1("XTR ".concat(fj6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(nm.M(5.33f), 0, nm.M(5.33f), 0);
                    textView.setBackground(yle.Z(nm.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = nm.M(20.0f);
                    int i11 = yle.b5;
                    ShapeDrawable Z = yle.Z(M, yle.u0(i11, F));
                    wme M2 = ane.M(i11);
                    frameLayout3.setBackground(Z);
                    ane.j(frameLayout3, Z, M2, null, F);
                    frameLayout3.setPadding(nm.M(1.33f), nm.M(1.33f), nm.M(1.33f), nm.M(1.33f));
                    frameLayout3.addView(textView, euh.r(-2, 16, ex7.D1));
                    frameLayout2.addView(frameLayout3, euh.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    z8b z8bVar = new z8b(i10, F, context2);
                    u0i.a(z8bVar);
                    z8bVar.setOnClickListener(new g8b(z8bVar, r2));
                    viewGroup.addView(z8bVar, euh.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, euh.r(-1, ex7.B1, 7));
                    TextView k = y69.k(context2, r2, f);
                    k.setTypeface(nm.o());
                    int i12 = yle.d5;
                    ane.X(k, i12, F);
                    if (i <= 0) {
                        if (z4dVar != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = fj6.M0(2131744535, null);
                        }
                        k.setText(oz3.m(M0, k.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        k.setText(oz3.m(z4dVar != null ? str4 : fj6.M0(2131744542, null), k.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    ex7.i(k);
                    k.setGravity(17);
                    j6.addView(k, euh.t(-2, -2, 1, 0, z4dVar == null ? -8 : 8, 0, 0));
                    if (z4dVar != null) {
                        LinearLayout j7 = y69.j(context2, 0);
                        int M3 = nm.M(28.0f);
                        int i13 = yle.U6;
                        Drawable Z2 = yle.Z(M3, yle.u0(i13, F));
                        wme M4 = ane.M(i13);
                        j7.setBackground(Z2);
                        ane.j(j7, Z2, M4, null, F);
                        cg0 cg0Var2 = new cg0(context2);
                        cg0Var2.setRoundRadius(nm.M(14.0f));
                        sd0 sd0Var = new sd0((ule) null);
                        sd0Var.p(b23);
                        cg0Var2.g(b23, sd0Var);
                        j7.addView(cg0Var2, euh.o(28, 28));
                        TextView textView2 = new TextView(context2);
                        textView2.setTextSize(r2, 13.0f);
                        ane.X(textView2, yle.A6, F);
                        textView2.setText(faf.r(b23));
                        j7.addView(textView2, euh.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, euh.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(r2, 14.0f);
                    ane.X(textView3, i12, F);
                    if (dc7Var2 == null && (message = dc7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long E0 = dc7.E0(message);
                        TLRPC.Message message4 = dc7Var2.k;
                        if (message4 != null && (zhcVar = message4.fwd_from) != null && (ukcVar = zhcVar.from_id) != null) {
                            E0 = gj3.n(ukcVar);
                        }
                        if (E0 < 0 && dc7Var2.d1() > 0 && (b2 = mk7.w1(i10).b2(Long.valueOf(dc7Var2.d1()))) != null && b2.bot) {
                            E0 = b2.id;
                        }
                        if (E0 >= 0) {
                            k2d b24 = mk7.w1(i10).b2(Long.valueOf(E0));
                            str2 = faf.r(b24);
                            if (b24 != null && b24.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) dc7Var2.k.media;
                                i3 = 0;
                                int i14 = 0;
                                for (i2 = 0; i2 < tL_messageMediaPaidMedia.extended_media.size(); i2++) {
                                    whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i2);
                                    if (whcVar instanceof yhc) {
                                        if ((((yhc) whcVar).flags & 4) != 0) {
                                            z4 = r2;
                                        }
                                        z4 = false;
                                    } else {
                                        if (whcVar instanceof xhc) {
                                            z4 = ((xhc) whcVar).media instanceof TLRPC.TL_messageMediaDocument;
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
                                        G4 = fj6.M0(2131744551, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = fj6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = fj6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = fj6.M0(2131744550, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = fj6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = fj6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = fj6.M0(2131744551, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = fj6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M02 = i3 == r2 ? fj6.M0(2131744550, null) : fj6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M02;
                                    objArr3[2] = str2;
                                    G2 = fj6.G(i17, str5, objArr3);
                                }
                                textView3.setText(nm.X2(G2));
                            }
                        } else {
                            bxb O02 = mk7.w1(i10).O0(Long.valueOf(-E0));
                            str2 = O02 != null ? O02.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) dc7Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView3.setText(nm.X2(G2));
                    } else if (i <= 0) {
                        String r3 = faf.r(b23);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView3.setText(nm.X2(fj6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = faf.r(b23);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView3.setText(nm.X2(fj6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView3.setMaxWidth(an5.a(textView3.getText(), textView3.getPaint()));
                    textView3.setGravity(17);
                    j6.addView(textView3, euh.t(-2, -2, 1, 0, 6, 0, 18));
                    w61 w61Var = new w61(F, context2, r2);
                    if (i <= 0) {
                        w61Var.i(l9b.b1(nm.X2(fj6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        w61Var.i(l9b.b1(nm.X2(fj6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(w61Var, euh.c(48.0f, -1));
                    od6 od6Var = new od6(context2, F);
                    ane.X(od6Var, yle.t6, F);
                    ane.G(od6Var, yle.Rc, F);
                    od6Var.setTextSize(r2, 14.0f);
                    od6Var.setText(nm.S2(fj6.M0(i <= 0 ? 2131744539 : 2131744546, null), -1, 0, new rh1(context2, (byte) 20), null));
                    od6Var.setGravity(17);
                    j6.addView(od6Var, euh.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    dz0 dz0Var2 = dz0Var;
                    dz0Var2.Q = j6;
                    w61Var.setOnClickListener(new l35(u6bVar, dz0Var2, w61Var, (byte) 23));
                    dz0Var2.setOnDismissListener(new jk8(dl9Var, (byte) 10));
                    dz0Var2.D();
                    dz0Var2.show();
                }
                cg0 cg0Var3 = new cg0(context2);
                cg0Var3.setRoundRadius(nm.M(80.0f));
                sd0 sd0Var2 = new sd0((ule) null);
                sd0Var2.p(b23);
                cg0Var3.g(b23, sd0Var2);
                viewGroup5.addView(cg0Var3, euh.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                s8b s8bVar2 = new s8b(context2, context2);
                s8bVar2.setRoundRadius(nm.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) dc7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    dz0Var = h;
                    dl9Var = dl9Var2;
                    u6bVar = u6bVar2;
                    dc7Var2 = dc7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    whc whcVar2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (whcVar2 instanceof yhc) {
                        au5Var = au5.f(((yhc) whcVar2).thumb, dc7Var.k);
                        s8bVar = s8bVar2;
                        dl9Var = dl9Var2;
                    } else {
                        if (whcVar2 instanceof xhc) {
                            TLRPC.MessageMedia messageMedia = ((xhc) whcVar2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                s8bVar = s8bVar2;
                                dl9Var = dl9Var2;
                                au5Var = au5.i(pg4.y(messageMedia.photo.sizes, nm.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                s8bVar = s8bVar2;
                                dl9Var = dl9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    au5Var = au5.c(pg4.y(messageMedia.document.thumbs, nm.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            s8bVar = s8bVar2;
                            dl9Var = dl9Var2;
                        }
                        viewGroup4 = frameLayout;
                        au5Var = null;
                        dz0Var = h;
                        u6bVar = u6bVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        s8bVar2 = s8bVar;
                        s8bVar2.k(au5Var, "80_80_b2", null, null, null, dc7Var);
                        dc7Var2 = dc7Var;
                    }
                    viewGroup4 = frameLayout;
                    dz0Var = h;
                    u6bVar = u6bVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    s8bVar2 = s8bVar;
                    s8bVar2.k(au5Var, "80_80_b2", null, null, null, dc7Var);
                    dc7Var2 = dc7Var;
                }
                viewGroup3.addView(s8bVar2, euh.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            z8b z8bVar2 = new z8b(i10, F, context2);
            u0i.a(z8bVar2);
            z8bVar2.setOnClickListener(new g8b(z8bVar2, r2));
            viewGroup.addView(z8bVar2, euh.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, euh.r(-1, ex7.B1, 7));
            TextView k2 = y69.k(context2, r2, f);
            k2.setTypeface(nm.o());
            int i122 = yle.d5;
            ane.X(k2, i122, F);
            if (i <= 0) {
            }
            ex7.i(k2);
            k2.setGravity(17);
            j6.addView(k2, euh.t(-2, -2, 1, 0, z4dVar == null ? -8 : 8, 0, 0));
            if (z4dVar != null) {
            }
            TextView textView32 = new TextView(context2);
            textView32.setTextSize(r2, 14.0f);
            ane.X(textView32, i122, F);
            if (dc7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView32.setMaxWidth(an5.a(textView32.getText(), textView32.getPaint()));
            textView32.setGravity(17);
            j6.addView(textView32, euh.t(-2, -2, 1, 0, 6, 0, 18));
            w61 w61Var2 = new w61(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(w61Var2, euh.c(48.0f, -1));
            od6 od6Var2 = new od6(context2, F);
            ane.X(od6Var2, yle.t6, F);
            ane.G(od6Var2, yle.Rc, F);
            od6Var2.setTextSize(r2, 14.0f);
            od6Var2.setText(nm.S2(fj6.M0(i <= 0 ? 2131744539 : 2131744546, null), -1, 0, new rh1(context2, (byte) 20), null));
            od6Var2.setGravity(17);
            j6.addView(od6Var2, euh.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            dz0 dz0Var22 = dz0Var;
            dz0Var22.Q = j6;
            w61Var2.setOnClickListener(new l35(u6bVar, dz0Var22, w61Var2, (byte) 23));
            dz0Var22.setOnDismissListener(new jk8(dl9Var, (byte) 10));
            dz0Var22.D();
            dz0Var22.show();
        }
    }

    public final void Y(final dc7 dc7Var, final c7c c7cVar, final vhd vhdVar, final ubf ubfVar) {
        long j;
        String str;
        k2d b2;
        zhc zhcVar;
        ukc ukcVar;
        if (vhdVar != null) {
            final Context context = a.b;
            final ule F = F();
            if (context == null) {
                return;
            }
            ArrayList<ddc> arrayList = vhdVar.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                ddc ddcVar = arrayList.get(i);
                i++;
                j2 += ddcVar.amount;
            }
            if (dc7Var != null) {
                TLRPC.Message message = dc7Var.k;
                j = (message == null || (zhcVar = message.fwd_from) == null || (ukcVar = zhcVar.from_id) == null) ? dc7.E0(message) : gj3.n(ukcVar);
                if (j < 0 && dc7Var.d1() > 0 && (b2 = mk7.w1(this.a).b2(Long.valueOf(dc7Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = vhdVar.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = faf.r(mk7.w1(i2).b2(Long.valueOf(j3)));
            } else {
                bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j3));
                str = O0 == null ? "" : O0.title;
            }
            final String str2 = str;
            final String str3 = vhdVar.title;
            final int i3 = vhdVar.invoice.subscription_period;
            w9e w9eVar = new w9e();
            w9eVar.form_id = vhdVar.form_id;
            w9eVar.invoice = c7cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(w9eVar, new RequestDelegate() { // from class: n5b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final h7b h7bVar = h7b.this;
                    final ubf ubfVar2 = ubfVar;
                    final dc7 dc7Var2 = dc7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final c7c c7cVar2 = c7cVar;
                    final long j5 = j3;
                    final ule uleVar = F;
                    final vhd vhdVar2 = vhdVar;
                    nm.h3(new Runnable() { // from class: a6b
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            dc7 dc7Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            x86 x86Var;
                            TLRPC.Message message2;
                            h7b h7bVar2 = h7b.this;
                            TLObject tLObject2 = tLObject;
                            ubf ubfVar3 = ubfVar2;
                            dc7 dc7Var4 = dc7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            c7c c7cVar3 = c7cVar2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            ule uleVar2 = uleVar;
                            vhd vhdVar3 = vhdVar2;
                            e R = LaunchActivity.R();
                            v41 Y = (R == null || R.visibleDialog != null) ? v41.Y() : v41.b0(R);
                            if (!(tLObject2 instanceof aid)) {
                                if (tL_error2 == null) {
                                    dc7Var3 = dc7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!mk7.w1(h7bVar2.a).n5()) {
                                            ubfVar3.a(Boolean.FALSE);
                                            h7b.d0(context3, uleVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            a9b a9bVar = new a9b(context3, uleVar2, j6, 0, str6, new i3a(h7bVar2, zArr, dc7Var4, c7cVar3, vhdVar3, ubfVar3, (byte) 11), j7);
                                            a9bVar.setOnDismissListener(new jz0(ubfVar3, zArr));
                                            a9bVar.show();
                                            return;
                                        }
                                    }
                                    dc7Var3 = dc7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        n8e n8eVar = new n8e();
                                        JSONObject u = ny0.u(uleVar2, false);
                                        if (u != null) {
                                            d0c d0cVar = new d0c();
                                            n8eVar.theme_params = d0cVar;
                                            d0cVar.data = u.toString();
                                        }
                                        n8eVar.invoice = c7cVar3;
                                        ConnectionsManager.getInstance(h7bVar2.a).sendRequest(n8eVar, new hp0((Object) h7bVar2, (Object) dc7Var3, (Object) c7cVar3, (Object) ubfVar3, (Object) Y, (byte) 17));
                                        return;
                                    }
                                }
                                ubfVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (dc7Var3 != null) {
                                    h1e h1eVar = new h1e();
                                    h1eVar.peer = mk7.w1(h7bVar2.a).n1(j7);
                                    h1eVar.id.add(Integer.valueOf(dc7Var3.j1()));
                                    ConnectionsManager.getInstance(h7bVar2.a).sendRequest(h1eVar, null);
                                    return;
                                }
                                return;
                            }
                            ubfVar3.a(Boolean.TRUE);
                            Utilities.d.b(new f6b(h7bVar2, (aid) tLObject2, (byte) 2));
                            if (dc7Var4 != null && (message2 = dc7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = h50.e(context3, R.drawable.star_small_inner);
                                String M0 = fj6.M0(2131744508, null);
                                SpannableStringBuilder X2 = nm.X2(fj6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                l41 l41Var = new l41(Y.X(), Y.c);
                                l41Var.a.setImageDrawable(e);
                                l41Var.b.setText(M0);
                                l41Var.c.setText(X2);
                                Y.b(l41Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, fj6.M0(2131744472, null), nm.X2(fj6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null && (x86Var = launchActivity.z0) != null) {
                                        x86Var.c(z);
                                    }
                                    if ((c7cVar3 instanceof q7c) || !(((q7c) c7cVar3).purpose instanceof jbc)) {
                                        h7bVar2.Q(true);
                                    }
                                    if (dc7Var4 == null) {
                                        h1e h1eVar2 = new h1e();
                                        h1eVar2.peer = mk7.w1(h7bVar2.a).n1(j7);
                                        h1eVar2.id.add(Integer.valueOf(dc7Var4.j1()));
                                        ConnectionsManager.getInstance(h7bVar2.a).sendRequest(h1eVar2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, fj6.M0(2131744574, null), nm.X2(fj6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                x86Var.c(z);
                            }
                            if (c7cVar3 instanceof q7c) {
                            }
                            h7bVar2.Q(true);
                            if (dc7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, lyb lybVar, nbf nbfVar) {
        if (lybVar == null || lybVar.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        ule F = F();
        if (context != null) {
            long j = lybVar.subscription_pricing.amount;
            String str2 = lybVar.title;
            d7c d7cVar = new d7c();
            d7cVar.hash = str;
            w9e w9eVar = new w9e();
            w9eVar.form_id = lybVar.subscription_form_id;
            w9eVar.invoice = d7cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(w9eVar, new ch7(this, nbfVar, j, str2, context, F, lybVar, str));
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
            int j1 = ((dc7) obj).j1();
            hashSet.add(Integer.valueOf(j1));
            if (this.Q.remove(Integer.valueOf(j1))) {
                this.R.put(Integer.valueOf(j1), new uka((Object) this, (Object) hashSet, (Object) runnable, (byte) 22));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        wwe wweVar = mk7.w1(i).m4;
        TLRPC.TL_forumTopic g = wweVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            sp6 sp6Var = wweVar.a;
            if (((ArrayList) sp6Var.f(j)) != null) {
                wweVar.getMessagesStorage().I1(wweVar.getConnectionsManager().getCurrentTime(), -j, (List) sp6Var.f(j), true);
            }
            ex7.f(i).k(ex7.U3, Long.valueOf(j2));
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
    public final void b(dc7 dc7Var) {
        boolean z;
        ga4 ga4Var;
        e T2;
        c7b c7bVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = dc7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || dc7.q3(message)) {
                return;
            }
            c7b c7bVar2 = this.N;
            if (c7bVar2 == null || c7bVar2.g <= 0 || !c7bVar2.m || c7bVar2.n || c7bVar2.o) {
                if (!qk.a0(this.a, dc7.E0(dc7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(dc7.E0(dc7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(dc7.E0(dc7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int j1 = dc7Var.j1();
                if (z) {
                    this.Q.add(Integer.valueOf(j1));
                }
                long E0 = dc7.E0(dc7Var.k);
                ta taVar = new ta(this, z, (byte) 8);
                ga4Var = new ga4((Object) this, z, j1, (byte) 6);
                T2 = LaunchActivity.T();
                c7bVar = this.N;
                if (c7bVar != null && (c7bVar.o || c7bVar.n)) {
                    this.N = null;
                    c7bVar = null;
                }
                if (c7bVar == null) {
                    if (T2 == null || T2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        c7b c7bVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (c7bVar3.b == E0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (T2 != null || T2.isRemovingFromStack()) {
                    ga4Var.run();
                }
                c7b c7bVar4 = this.N;
                if (c7bVar4 == null) {
                    c7bVar4 = new c7b(T2, E0);
                    this.N = c7bVar4;
                }
                m41 m41Var = c7bVar4.e;
                i41 i41Var = c7bVar4.d;
                b7b b7bVar = c7bVar4.p;
                if (c7bVar4.n || c7bVar4.o) {
                    ga4Var.run();
                    return;
                }
                c7bVar4.g += r15;
                c7bVar4.k.add(dc7Var);
                c7bVar4.h += j;
                c7bVar4.i = taVar;
                c7bVar4.j.add(ga4Var);
                if (c7bVar4.m && !z) {
                    c7bVar4.m = false;
                    nm.r(b7bVar);
                    o41 o41Var = c7bVar4.c;
                    o41Var.j = 5000;
                    o41Var.i(r15);
                    if (System.currentTimeMillis() - c7bVar4.l > 500) {
                        m41Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        m41Var.setAlpha(0.0f);
                        m41Var.setVisibility(8);
                    }
                }
                g7b g7bVar = c7bVar4.f;
                if (g7bVar != null && c7bVar4.m) {
                    g7bVar.b = 3000L;
                    nm.r(b7bVar);
                    nm.i3(b7bVar, 3000L);
                }
                vo voVar = i41Var.b;
                int i2 = c7bVar4.g;
                if (i2 == 1) {
                    G = fj6.M0(2131747235, null);
                    i = 0;
                } else {
                    i = 0;
                    G = fj6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                voVar.setText(G);
                i41Var.c.setText(nm.X2(fj6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) c7bVar4.h))));
                i41Var.a.d();
                return;
            }
            z = true;
            int j12 = dc7Var.j1();
            if (z) {
            }
            long E02 = dc7.E0(dc7Var.k);
            ta taVar2 = new ta(this, z, (byte) 8);
            ga4Var = new ga4((Object) this, z, j12, (byte) 6);
            T2 = LaunchActivity.T();
            c7bVar = this.N;
            if (c7bVar != null) {
                this.N = null;
                c7bVar = null;
            }
            if (c7bVar == null) {
            }
            if (T2 != null) {
            }
            ga4Var.run();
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
            ((y6b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            x6b x6bVar = (x6b) longSparseArray2.valueAt(i);
            y6b y6bVar = x6bVar.g;
            if (y6bVar != null) {
                y6bVar.p(tL_starGiftUnique);
            }
            Iterator it = x6bVar.h.values().iterator();
            while (it.hasNext()) {
                ((y6b) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final f7b c0(final dc7 dc7Var, final yv1 yv1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        a7b b = a7b.b(dc7Var);
        int i = this.a;
        h7b v = v(i, false);
        Context q = q(yv1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = yv1Var.a();
            if (a >= 0) {
                str = faf.l(yv1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                bxb O0 = yv1Var.getMessagesController().O0(Long.valueOf(-a));
                if (O0 != null) {
                    str = O0.title;
                }
            }
            final byte b2 = 0;
            new a9b(q, yv1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: p6b
                public final /* synthetic */ h7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(dc7Var, yv1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(dc7Var, yv1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        f7b f7bVar = this.B;
        if (f7bVar == null || !f7bVar.a.equals(b)) {
            f7b f7bVar2 = this.B;
            if (f7bVar2 != null) {
                f7bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            f7b f7bVar3 = new f7b(this, b, dc7Var, yv1Var, z);
            this.B = f7bVar3;
            f7bVar3.n = l;
        }
        if (this.B.h + j > mk7.w1(i).r4.Q2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new f7b(this, b, dc7Var, yv1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = yv1Var.a();
            if (a2 >= 0) {
                str2 = faf.l(yv1Var.getMessagesController().b2(Long.valueOf(a2)));
            } else {
                bxb O02 = yv1Var.getMessagesController().O0(Long.valueOf(-a2));
                str2 = O02 != null ? O02.title : "";
            }
            final byte b3 = 1;
            new a9b(q, yv1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: p6b
                public final /* synthetic */ h7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(dc7Var, yv1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(dc7Var, yv1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        f7b f7bVar4 = this.B;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (message.reactions == null) {
                message.reactions = new jic();
                TLRPC.Message message2 = dc7Var.k;
                message2.reactions.reactions_as_tags = dc7.E0(message2) == t9f.h(dc7Var.K1).e();
                dc7Var.k.reactions.can_see_list = dc7Var.C3() || dc7Var.D3();
            }
            for (int i2 = 0; i2 < dc7Var.k.reactions.results.size(); i2++) {
                if (!(dc7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            d7b d7bVar = f7bVar4.p;
            h7b h7bVar = f7bVar4.q;
            int i3 = h7bVar.a;
            i41 i41Var = f7bVar4.e;
            dc7 dc7Var2 = f7bVar4.b;
            if (!f7bVar4.i || f7bVar4.j) {
                boolean z4 = z21.a;
            } else {
                f7bVar4.h += j;
                System.currentTimeMillis();
                i41Var.c.a();
                i41Var.c.c(nm.X2(fj6.G((int) f7bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (f7bVar4.m) {
                    f7bVar4.f.b = 5000L;
                    nm.r(d7bVar);
                    nm.i3(d7bVar, 5000L);
                }
                int i4 = ex7.q1;
                if (z3) {
                    f7bVar4.l = true;
                    dc7Var2.f((int) j, f7bVar4.c(), true);
                    h7bVar.g += j;
                    ex7.f(i3).k(i4, Long.valueOf(dc7.E0(dc7Var2.k)), Integer.valueOf(dc7Var2.j1()), dc7Var2.k.reactions);
                    ex7.f(i3).k(ex7.E3, new Object[0]);
                } else {
                    f7bVar4.l = false;
                    TLRPC.Message message3 = dc7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new jic();
                        TLRPC.Message message4 = dc7Var2.k;
                        message4.reactions.reactions_as_tags = dc7.E0(message4) == t9f.h(dc7Var2.K1).e();
                        dc7Var2.k.reactions.can_see_list = dc7Var2.C3() || dc7Var2.D3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < dc7Var2.k.reactions.results.size(); i5++) {
                        if (dc7Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = dc7Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        dc7Var2.k.reactions.results.add(0, tL_reactionCount);
                        f7bVar4.k--;
                    }
                    ex7.f(i3).k(i4, Long.valueOf(dc7.E0(dc7Var2.k)), Integer.valueOf(dc7Var2.j1()), dc7Var2.k.reactions);
                    f7bVar4.k += j;
                }
                i41Var.b.setText(f7bVar4.d());
            }
            f7b f7bVar5 = this.B;
            f7bVar5.n = l;
            return f7bVar5;
        }
        if (!z) {
            z3 = false;
            d7b d7bVar2 = f7bVar4.p;
            h7b h7bVar2 = f7bVar4.q;
            int i32 = h7bVar2.a;
            i41 i41Var2 = f7bVar4.e;
            dc7 dc7Var22 = f7bVar4.b;
            if (f7bVar4.i) {
            }
            boolean z42 = z21.a;
            f7b f7bVar52 = this.B;
            f7bVar52.n = l;
            return f7bVar52;
        }
        z3 = true;
        d7b d7bVar22 = f7bVar4.p;
        h7b h7bVar22 = f7bVar4.q;
        int i322 = h7bVar22.a;
        i41 i41Var22 = f7bVar4.e;
        dc7 dc7Var222 = f7bVar4.b;
        if (f7bVar4.i) {
        }
        boolean z422 = z21.a;
        f7b f7bVar522 = this.B;
        f7bVar522.n = l;
        return f7bVar522;
    }

    public final void d(Activity activity, mtc mtcVar, nbf nbfVar, g8c g8cVar) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!mk7.w1(i).n5()) {
            e R = LaunchActivity.R();
            if (R == null || R.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(R.getContext(), R.getResourceProvider());
                return;
            }
        }
        boolean z = mk7.w1(this.a).r4.B0.f && g8cVar != null;
        if ((!z21.b() && ck0.h().j()) || z) {
            if (!ck0.h().j()) {
                nbfVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            lbc lbcVar = new lbc();
            lbcVar.stars = mtcVar.stars;
            lbcVar.currency = mtcVar.currency;
            lbcVar.amount = mtcVar.amount;
            r75 r75Var = new r75();
            r75Var.b = "inapp";
            r75Var.a = mtcVar.store_product;
            ta9 a = r75Var.a();
            ug4.b("StarsController.buy starts queryProductDetails");
            ck0.h().o(Arrays.asList(a), new yu((Object) nbfVar, (Object) lbcVar, (Object) mtcVar, (Object) activity, (byte) 25));
            return;
        }
        lbc lbcVar2 = new lbc();
        lbcVar2.stars = mtcVar.stars;
        lbcVar2.amount = mtcVar.amount;
        lbcVar2.currency = mtcVar.currency;
        lbcVar2.spend_purpose_peer = g8cVar;
        q7c q7cVar = new q7c();
        q7cVar.purpose = lbcVar2;
        n8e n8eVar = new n8e();
        JSONObject u = ny0.u(F(), false);
        if (u != null) {
            d0c d0cVar = new d0c();
            n8eVar.theme_params = d0cVar;
            d0cVar.data = u.toString();
        }
        n8eVar.invoice = q7cVar;
        ConnectionsManager.getInstance(i).sendRequest(n8eVar, new pc8((Object) this, (Object) nbfVar, (Object) q7cVar, (byte) 23));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final nbf nbfVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ule F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof umc)) && context2 != null) {
            if (!this.e) {
                o(new sh7((Object) this, (Object) nbfVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof umc)) {
                return;
            } else {
                i = ((umc) tLObject).months;
            }
            final String k = gj3.k(this.a, j);
            final h7c h7cVar = new h7c();
            h7cVar.user_id = mk7.w1(this.a).s1(j);
            h7cVar.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                h7cVar.flags |= 1;
                h7cVar.message = tL_textWithEntities;
            }
            n8e n8eVar = new n8e();
            JSONObject u = ny0.u(F, false);
            if (u != null) {
                d0c d0cVar = new d0c();
                n8eVar.theme_params = d0cVar;
                d0cVar.data = u.toString();
            }
            n8eVar.invoice = h7cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(n8eVar, new RequestDelegate() { // from class: v5b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final h7b h7bVar = h7b.this;
                    final nbf nbfVar2 = nbfVar;
                    final h7c h7cVar2 = h7cVar;
                    final Context context3 = context2;
                    final ule uleVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    nm.h3(new Runnable() { // from class: d6b
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof vhd;
                            final nbf nbfVar3 = nbfVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                h7b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                nbfVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            vhd vhdVar = (vhd) tLObject4;
                            w9e w9eVar = new w9e();
                            w9eVar.form_id = vhdVar.form_id;
                            w9eVar.invoice = h7cVar2;
                            ArrayList<ddc> arrayList = vhdVar.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                ddc ddcVar = arrayList.get(i2);
                                i2++;
                                j3 += ddcVar.amount;
                            }
                            final h7b h7bVar2 = h7b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h7bVar2.a);
                            final Context context4 = context3;
                            final ule uleVar2 = uleVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(w9eVar, new RequestDelegate() { // from class: j6b
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final h7b h7bVar3 = h7b.this;
                                    final nbf nbfVar4 = nbfVar3;
                                    final Context context5 = context4;
                                    final ule uleVar3 = uleVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    nm.h3(new Runnable() { // from class: r6b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            x86 x86Var;
                                            h7b h7bVar4 = h7b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            nbf nbfVar5 = nbfVar4;
                                            Context context6 = context5;
                                            ule uleVar4 = uleVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            v41 Y = (R == null || R.visibleDialog != null) ? v41.Y() : v41.b0(R);
                                            if (!(tLObject8 instanceof aid)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!mk7.w1(h7bVar4.a).n5()) {
                                                            nbfVar5.a(Boolean.FALSE, null);
                                                            h7b.d0(context6, uleVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            a9b a9bVar = new a9b(context6, uleVar4, j7, 6, str4, new yn1((Object) h7bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) nbfVar5, (byte) 5), 0L);
                                                            a9bVar.setOnDismissListener(new z5b((byte) 2, nbfVar5, zArr));
                                                            a9bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        nbfVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                nbfVar5.a(Boolean.FALSE, null);
                                                Y.Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                                return;
                                            }
                                            Utilities.d.b(new f6b(h7bVar4, (aid) tLObject8, (byte) 4));
                                            h7bVar4.Q(true);
                                            nbfVar5.a(Boolean.TRUE, null);
                                            zzf b = ml0.a(h7bVar4.a).b();
                                            if (b != null && b.e(j8)) {
                                                mk7.w1(h7bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            mk7.w1(h7bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity == null || (x86Var = launchActivity.z0) == null) {
                                                return;
                                            }
                                            x86Var.c(true);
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
        dc7 dc7Var = (dc7) list.get(0);
        long E0 = dc7.E0(dc7Var.k);
        int i = this.a;
        if (E0 >= 0) {
            mk7.w1(i).i3(mk7.w1(i).b2(Long.valueOf(E0)), 0, true, null);
        } else {
            mk7.w1(i).h3(0, -E0, true);
        }
        v41.b0(LaunchActivity.T()).Q(R.raw.error, 36, l9b.b1(TextUtils.concat(fj6.G((int) dc7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", fj6.G((int) dc7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final uhd uhdVar, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final nbf nbfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ule F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new ku0(this, nbfVar, uhdVar, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = gj3.k(this.a, j);
        n7c n7cVar = new n7c();
        n7cVar.slug = starGift.slug;
        n7cVar.to_id = mk7.w1(this.a).n1(j);
        n7cVar.ton = this.b;
        n7cVar.message = tL_textWithEntities;
        n7cVar.show_name = !z;
        n8e n8eVar = new n8e();
        JSONObject u = ny0.u(F, false);
        if (u != null) {
            d0c d0cVar = new d0c();
            n8eVar.theme_params = d0cVar;
            d0cVar.data = u.toString();
        }
        n8eVar.invoice = n7cVar;
        w9e w9eVar = new w9e();
        w9eVar.form_id = uhdVar.form_id;
        w9eVar.invoice = n7cVar;
        ArrayList<ddc> arrayList = uhdVar.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(w9eVar, new RequestDelegate() { // from class: e6b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final h7b h7bVar = h7b.this;
                final nbf nbfVar2 = nbfVar;
                final Context context3 = context2;
                final ule uleVar = F;
                final long j4 = j3;
                final String str = k;
                final uhd uhdVar2 = uhdVar;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                nm.h3(new Runnable() { // from class: i6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        x86 x86Var;
                        char c;
                        final h7b h7bVar2 = h7b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final nbf nbfVar3 = nbfVar2;
                        Context context4 = context3;
                        ule uleVar2 = uleVar;
                        long j6 = j4;
                        String str2 = str;
                        final uhd uhdVar3 = uhdVar2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        v41 Y = (R == null || R.visibleDialog != null) ? v41.Y() : v41.b0(R);
                        byte b = 0;
                        if (!(tLObject2 instanceof aid)) {
                            if (tL_error2 == null) {
                                c = 0;
                            } else {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!mk7.w1(h7bVar2.a).n5()) {
                                        nbfVar3.a(Boolean.FALSE, null);
                                        h7b.d0(context4, uleVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        a9b a9bVar = new a9b(context4, uleVar2, j6, 6, str2, new Runnable() { // from class: t5b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                h7b.this.f(uhdVar3, starGift3, j7, tL_textWithEntities3, z3, nbfVar3);
                                            }
                                        }, 0L);
                                        a9bVar.setOnDismissListener(new z5b((byte) 0, nbfVar3, zArr));
                                        a9bVar.show();
                                        return;
                                    }
                                }
                                c = 0;
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    nbfVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            nbfVar3.a(Boolean.FALSE, null);
                            String str3 = tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS";
                            Object[] objArr = new Object[1];
                            objArr[c] = str3;
                            Y.Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, objArr)).j();
                            return;
                        }
                        Utilities.d.b(new f6b(h7bVar2, (aid) tLObject2, b));
                        h7bVar2.D = false;
                        h7bVar2.E = true;
                        h7bVar2.G = 0L;
                        h7bVar2.U();
                        h7bVar2.M(j7);
                        h7bVar2.Q(true);
                        nbfVar3.a(Boolean.TRUE, null);
                        zzf b2 = ml0.a(h7bVar2.a).b();
                        if (b2 != null && b2.e(j7)) {
                            mk7.w1(h7bVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        mk7.w1(h7bVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || (x86Var = launchActivity.z0) == null) {
                            return;
                        }
                        x86Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new hb9((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final mea meaVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ule F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: o5b
                @Override // java.lang.Runnable
                public final void run() {
                    h7b h7bVar = h7b.this;
                    boolean z3 = h7bVar.e;
                    mea meaVar2 = meaVar;
                    if (z3) {
                        h7bVar.g(starGift, z, z2, j, tL_textWithEntities, meaVar2);
                    } else {
                        h7b.c("NO_BALANCE");
                        meaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = gj3.k(this.a, j);
        final j7c j7cVar = new j7c();
        j7cVar.hide_name = z;
        j7cVar.peer = mk7.w1(this.a).n1(j);
        j7cVar.gift_id = starGift.id;
        j7cVar.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            j7cVar.flags |= 2;
            j7cVar.message = tL_textWithEntities;
        }
        n8e n8eVar = new n8e();
        JSONObject u = ny0.u(F, false);
        if (u != null) {
            d0c d0cVar = new d0c();
            n8eVar.theme_params = d0cVar;
            d0cVar.data = u.toString();
        }
        n8eVar.invoice = j7cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(n8eVar, new RequestDelegate() { // from class: p5b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final h7b h7bVar = h7b.this;
                final mea meaVar2 = meaVar;
                final j7c j7cVar2 = j7cVar;
                final Context context3 = context2;
                final ule uleVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                nm.h3(new Runnable() { // from class: c6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof uhd;
                        final mea meaVar3 = meaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            h7b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            meaVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        uhd uhdVar = (uhd) tLObject2;
                        w9e w9eVar = new w9e();
                        w9eVar.form_id = uhdVar.form_id;
                        w9eVar.invoice = j7cVar2;
                        ArrayList<ddc> arrayList = uhdVar.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            ddc ddcVar = arrayList.get(i);
                            i++;
                            j3 += ddcVar.amount;
                        }
                        final h7b h7bVar2 = h7b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h7bVar2.a);
                        final Context context4 = context3;
                        final ule uleVar2 = uleVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(w9eVar, new RequestDelegate() { // from class: h6b
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final h7b h7bVar3 = h7b.this;
                                final mea meaVar4 = meaVar3;
                                final Context context5 = context4;
                                final ule uleVar3 = uleVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                nm.h3(new Runnable() { // from class: q5b
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r9v5 */
                                    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r9v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        x86 x86Var;
                                        ?? r9;
                                        h7b h7bVar4 = h7b.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        mea meaVar5 = meaVar4;
                                        Context context6 = context5;
                                        ule uleVar4 = uleVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e R = LaunchActivity.R();
                                        v41 Y = (R == null || R.visibleDialog != null) ? v41.Y() : v41.b0(R);
                                        if (!(tLObject4 instanceof aid)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!mk7.w1(h7bVar4.a).n5()) {
                                                        meaVar5.a(Boolean.FALSE, null);
                                                        h7b.d0(context6, uleVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        a9b a9bVar = new a9b(context6, uleVar4, j7, 6, str5, new k6b(h7bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, meaVar5), 0L);
                                                        a9bVar.setOnDismissListener(new yg(meaVar5, zArr, (byte) 16));
                                                        a9bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    meaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    meaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            meaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new f6b(h7bVar4, (aid) tLObject4, (byte) 3));
                                        h7bVar4.D = false;
                                        h7bVar4.E = true;
                                        h7bVar4.G = 0L;
                                        h7bVar4.U();
                                        h7bVar4.M(j8);
                                        h7bVar4.Q(true);
                                        meaVar5.a(Boolean.TRUE, null);
                                        zzf b = ml0.a(h7bVar4.a).b();
                                        if (b != null && b.e(j8)) {
                                            mk7.w1(h7bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = nm.X2(fj6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            dxb P0 = mk7.w1(h7bVar4.a).P0(j9);
                                            if (P0 != null) {
                                                P0.stargifts_count++;
                                                P0.flags2 |= 262144;
                                                mk7.w1(h7bVar4.a).g4(P0);
                                            }
                                            if (R instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) R;
                                                if (profileActivity.a() == j8) {
                                                    e09 e09Var = profileActivity.R;
                                                    if (e09Var != null) {
                                                        e09Var.T1(true);
                                                        profileActivity.R.m1(14);
                                                        r9 = 0;
                                                        profileActivity.H3(false);
                                                    } else {
                                                        r9 = 0;
                                                    }
                                                    v41 b0 = v41.b0(R);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = fj6.M0(2131744529, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r9] = str4;
                                                        spannableStringBuilder = nm.X2(fj6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r9);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new sh7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            R.presentFragment(profileActivity2);
                                        } else if ((R instanceof yv1) && ((yv1) R).a() == j8) {
                                            v41 b02 = v41.b0(R);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = fj6.M0(2131744529, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = nm.X2(fj6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            ex7 f = ex7.f(h7bVar4.a);
                                            int i3 = ex7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            ex7.f(h7bVar4.a).k(ex7.t, Long.valueOf(j8), bool);
                                            yv1 ra = yv1.ra(j8);
                                            ra.whenFullyVisible(new hb9((Object) ra, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            R.presentFragment(ra);
                                        }
                                        mk7.w1(h7bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || (x86Var = launchActivity.z0) == null) {
                                            return;
                                        }
                                        x86Var.c(true);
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
            new a9b(launchActivity, null, j, 4, str, new sd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        o41 K = v41.b0(T2).K(R.raw.stars_topup, fj6.M0(2131744384, null), fj6.M0(2131744383, null), new uua((byte) 6));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        opd opdVar = new opd();
        int i = this.a;
        opdVar.user_id = mk7.w1(i).s1(j);
        if (j2 != 0) {
            opdVar.parent_peer = mk7.w1(i).n1(j2);
        }
        opdVar.refund_charged = z;
        opdVar.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(opdVar, new RequestDelegate() { // from class: n6b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new tl7(h7b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, lyb lybVar, nbf nbfVar) {
        if (lybVar == null || lybVar.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        ule F = F();
        long j = lybVar.subscription_pricing.amount;
        if (context2 != null) {
            int i = t9f.w0;
            byte b = 0;
            boolean[] zArr = {false};
            t6b t6bVar = new t6b(this, j, i, zArr, nbfVar, context2, F, lybVar, str);
            o1b o1bVar = new o1b(this, zArr, nbfVar);
            dz0 h = y69.h(1, F, context2, false);
            LinearLayout j2 = y69.j(context2, 1);
            j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new r8b(context2, 40, 0), euh.c(-1.0f, -1));
            cg0 cg0Var = new cg0(context2);
            cg0Var.setRoundRadius(nm.M(80.0f));
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.r(lybVar.color);
            String str2 = lybVar.title;
            sd0Var.A = true;
            sd0Var.n = (byte) 0;
            sd0Var.m = false;
            sd0.a(str2, null, null, sd0Var.q);
            TLRPC.Photo photo = lybVar.photo;
            if (photo != null) {
                cg0Var.m(au5.i(pg4.y(photo.sizes, nm.M(80.0f), false, null, false), lybVar.photo), "80_80", sd0Var, lybVar);
            } else {
                cg0Var.setImageDrawable(sd0Var);
            }
            frameLayout.addView(cg0Var, euh.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = yle.b5;
            ane.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, euh.e(26, 26, 17));
            imageView.setTranslationX(nm.M(26.0f));
            imageView.setTranslationY(nm.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, euh.e(26, 26, 17));
            imageView2.setTranslationX(nm.M(26.0f));
            imageView2.setTranslationY(nm.M(26.0f));
            z8b z8bVar = new z8b(i, F, context2);
            u0i.a(z8bVar);
            z8bVar.setOnClickListener(new g8b(z8bVar, b));
            frameLayout.addView(z8bVar, euh.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, euh.r(-1, ex7.B1, 7));
            TextView k = y69.k(context2, 1, 20.0f);
            k.setTypeface(nm.o());
            int i3 = yle.d5;
            nu8.y(k, i3, F, null, 2131744432);
            k.setGravity(17);
            TextView l = y69.l(j2, k, euh.t(-2, -2, 1, 0, 8, 0, 0), context2);
            l.setTextSize(1, 14.0f);
            ane.X(l, i3, F);
            jtc jtcVar = lybVar.subscription_pricing;
            int i4 = jtcVar.period;
            if (i4 == 2592000) {
                l.setText(nm.X2(fj6.G((int) jtcVar.amount, "StarsSubscribeText", lybVar.title)));
            } else {
                l.setText(nm.X2(fj6.G((int) jtcVar.amount, "StarsSubscribeTextTest", lybVar.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            l.setMaxWidth(an5.a(l.getText(), l.getPaint()));
            l.setGravity(17);
            j2.addView(l, euh.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(lybVar.about)) {
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 14.0f);
                ane.X(textView, i3, F);
                textView.setText(oz3.m(lybVar.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setGravity(17);
                j2.addView(textView, euh.t(-2, -2, 1, 0, 6, 0, 22));
            }
            w61 w61Var = new w61(F, context2, true);
            w61Var.i(fj6.M0(2131744441, null), false, true);
            j2.addView(w61Var, euh.o(-1, 48));
            od6 od6Var = new od6(context2, F);
            od6Var.setText(nm.S2(fj6.M0(2131744440, null), -1, 0, new rh1(context2, (byte) 19), null));
            od6Var.setGravity(17);
            od6Var.setTextSize(1, 13.0f);
            ane.X(od6Var, yle.v6, F);
            ane.G(od6Var, yle.Rc, F);
            j2.addView(od6Var, euh.t(-1, -2, 49, 14, 14, 14, 6));
            h.Q = j2;
            w61Var.setOnClickListener(new l35(t6bVar, h, w61Var, (byte) 22));
            h.setOnDismissListener(new jk8(o1bVar, (byte) 9));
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
        int i = ex7.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            ex7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            ex7.f(i2).k(i, new Object[0]);
        }
    }

    public final voc k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i >= longSparseArray.size()) {
                return null;
            }
            y6b y6bVar = (y6b) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < y6bVar.l.size(); i2++) {
                voc vocVar = (voc) y6bVar.l.get(i2);
                if (vocVar != null && (starGift = vocVar.gift) != null && starGift.id == j) {
                    return vocVar;
                }
            }
            i++;
        }
    }

    public final void k0(final dc7 dc7Var, final long j, final Runnable runnable, final boolean z) {
        int i;
        if (dc7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = dc7.E0(dc7Var.k);
        final int j1 = dc7Var.j1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) dc7Var.k.media;
        xzd xzdVar = new xzd();
        int i2 = this.a;
        xzdVar.peer = mk7.w1(i2).n1(E0);
        xzdVar.flags |= 32768;
        xzdVar.schedule_date = dc7Var.k.date;
        xzdVar.id = j1;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        byte b = 0;
        int i3 = 0;
        while (i3 < tL_messageMediaPaidMedia.extended_media.size()) {
            whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i3);
            if (!(whcVar instanceof xhc)) {
                runnable.run();
                return;
            }
            TLRPC.MessageMedia messageMedia = ((xhc) whcVar).media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                w8c w8cVar = new w8c(b);
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                i = i3;
                w8cVar.id = photo.id;
                w8cVar.access_hash = photo.access_hash;
                w8cVar.file_reference = photo.file_reference;
                tL_inputMediaPhoto.id = w8cVar;
                tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaPhoto);
            } else {
                i = i3;
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    z5c z5cVar = new z5c((byte) 0);
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) messageMedia).document;
                    z5cVar.id = document.id;
                    z5cVar.access_hash = document.access_hash;
                    z5cVar.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = z5cVar;
                    tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaDocument);
                }
            }
            i3 = i + 1;
            b = 0;
        }
        xzdVar.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i2).sendRequest(xzdVar, new RequestDelegate() { // from class: o6b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new sm7(h7b.this, tLObject, runnable, tL_error, z, E0, j1, dc7Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            h9e h9eVar = new h9e();
            h9eVar.ton = this.b;
            h9eVar.peer = new p8c();
            ConnectionsManager.getInstance(this.a).sendRequest(h9eVar, new sua(this, runnable, (byte) 6));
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
        ConnectionsManager.getInstance(this.a).sendRequest(new c9e(), new m6b(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new d9e(), new m6b(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new j9e(), new m6b(this, (byte) 1));
        return this.j;
    }

    public final long x(dc7 dc7Var) {
        Long l;
        f7b f7bVar = this.B;
        if (f7bVar != null && f7bVar.a.equals(a7b.b(dc7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long E1 = dc7Var == null ? null : dc7Var.E1();
        if (E1 != null) {
            return E1.longValue();
        }
        Long B1 = mk7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(a7b a7bVar, iic iicVar) {
        ArrayList<lic> arrayList;
        Long l;
        f7b f7bVar = this.B;
        if (f7bVar != null && f7bVar.a.equals(a7bVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (iicVar != null && (arrayList = iicVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                lic licVar = arrayList.get(i);
                i++;
                lic licVar2 = licVar;
                if (licVar2 != null && licVar2.my) {
                    if (licVar2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    ukc ukcVar = licVar2.peer_id;
                    if (ukcVar != null) {
                        l2 = Long.valueOf(gj3.n(ukcVar));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = mk7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, ubf ubfVar) {
        qnd qndVar = new qnd();
        int i = this.a;
        qndVar.user_id = mk7.w1(i).s1(j);
        if (j2 != 0) {
            qndVar.parent_peer = mk7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(qndVar, new ii1(ubfVar, (byte) 2));
    }
}
