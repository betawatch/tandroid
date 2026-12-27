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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class sgb {
    public static volatile sgb[][] S = (sgb[][]) Array.newInstance((Class<?>) sgb.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public qgb B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public ngb N;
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

    public sgb(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static krd F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static sgb I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, hl hlVar) {
        return hlVar == null || u(i, hlVar.a).p().b >= hlVar.b;
    }

    public static void c(String str) {
        e R = LaunchActivity.R();
        ((R == null || R.visibleDialog != null) ? x51.Y() : x51.b0(R)).Q(R.raw.error, 36, x51.W(str)).j();
    }

    public static void d0(Context context, krd krdVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131744513, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131744514, null);
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public static boolean h(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
        int i = savedStarGift.flags;
        if ((i & 2048) == 0 || (savedStarGift2.flags & 2048) == 0 || savedStarGift.saved_id != savedStarGift2.saved_id) {
            return ((i & 8) == 0 || (savedStarGift2.flags & 8) == 0 || savedStarGift.msg_id != savedStarGift2.msg_id) ? false : true;
        }
        return true;
    }

    public static TL_stars.StarGiftAttribute i(ArrayList arrayList, Class cls) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
            if (cls.isInstance(starGiftAttribute)) {
                return (TL_stars.StarGiftAttribute) cls.cast(starGiftAttribute);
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
            TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
            if (cls.isInstance(starGiftAttribute)) {
                arrayList2.add((TL_stars.StarGiftAttribute) cls.cast(starGiftAttribute));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof abd) {
            return ((abd) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof zad) {
            return ((zad) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof e5d) {
            return ((e5d) tLObject).allow_paid_stars / r4.id.size();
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

    public static sgb t(int i) {
        return v(i, false);
    }

    public static sgb u(int i, il ilVar) {
        return v(i, ilVar == il.b);
    }

    public static sgb v(int i, boolean z) {
        sgb sgbVar;
        sgb sgbVar2 = S[z ? 1 : 0][i];
        if (sgbVar2 != null) {
            return sgbVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            sgbVar = S[z ? 1 : 0][i];
            if (sgbVar == null) {
                sgb[] sgbVarArr = S[z ? 1 : 0];
                sgb sgbVar3 = new sgb(i, z);
                sgbVarArr[i] = sgbVar3;
                sgbVar = sgbVar3;
            }
        }
        return sgbVar;
    }

    public final long A(int i, long j) {
        qgb qgbVar = this.B;
        if (qgbVar == null) {
            return 0L;
        }
        lgb lgbVar = qgbVar.a;
        if (lgbVar.a == j && lgbVar.b == i && qgbVar.l) {
            return qgbVar.h;
        }
        return 0L;
    }

    public final long B(vh7 vh7Var) {
        TLRPC.Message message;
        if (vh7Var == null || (message = vh7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || vh7Var.w3()) && vh7Var.k.fwd_from != null) ? A(vh7Var.k.fwd_from.saved_from_msg_id, vh7Var.d1()) : A(vh7Var.i1(), vh7.E0(vh7Var.k));
    }

    public final igb C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        igb igbVar = (igb) longSparseArray.get(j);
        if (igbVar != null || !z) {
            return igbVar;
        }
        igb igbVar2 = new igb(this.a, j);
        longSparseArray.put(j, igbVar2);
        return igbVar2;
    }

    public final jgb D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        jgb jgbVar = (jgb) longSparseArray.get(j);
        if (jgbVar != null || !z) {
            return jgbVar;
        }
        jgb jgbVar2 = new jgb(this.a, j, true);
        longSparseArray.put(j, jgbVar2);
        return jgbVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, qhe qheVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        krd F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new mv0((Object) this, (Object) qheVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = kq7.w1(this.a).n1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        sdd sddVar = new sdd();
        JSONObject u = nz0.u(F, false);
        if (u != null) {
            l2c l2cVar = new l2c();
            sddVar.theme_params = l2cVar;
            l2cVar.data = u.toString();
        }
        sddVar.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(sddVar, new x3b(this, qheVar, (byte) 7));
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

    public final void H(long j, qhe qheVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            qheVar.a(stargiftupgradepreview);
            return;
        }
        eed eedVar = new eed();
        eedVar.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(eedVar, new zl7((Object) this, j, (Object) qheVar, (byte) 17));
    }

    public final void J(t4c t4cVar, qhe qheVar) {
        df dfVar = new df(3, null, a.b);
        dfVar.r(200L);
        xdd xddVar = new xdd();
        xddVar.stargift.add(t4cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(xddVar, new rw0((Object) this, (Object) dfVar, (Object) t4cVar, (Object) qheVar, (byte) 22));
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
        jgb D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        igb igbVar = (igb) this.K.get(j);
        if (igbVar != null) {
            igbVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            jgb D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            igb igbVar = (igb) this.K.get(j);
            if (igbVar != null) {
                igbVar.g();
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
            if (((jgb) longSparseArray.valueAt(i)).j(str)) {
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
            igb igbVar = (igb) longSparseArray2.valueAt(i2);
            jgb jgbVar = igbVar.g;
            boolean z = jgbVar != null && jgbVar.j(str);
            Iterator it = igbVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((jgb) it.next()).j(str);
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
        kq7.w1(i).q4(arrayList2, true);
        kq7.w1(i).j4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new ho((byte) 14)), new ho((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new ho((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        e38.f(i).k(e38.L3, new Object[0]);
        U();
    }

    public final void T(yoc yocVar) {
        this.C = false;
        this.D = true;
        boolean z = yocVar instanceof zoc;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (!z) {
            if (yocVar instanceof apc) {
                int i2 = this.F;
                long currentTimeMillis = System.currentTimeMillis();
                this.G = currentTimeMillis;
                at7 b0 = at7.b0(i);
                b0.a.b(new pr7(b0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        zoc zocVar = (zoc) yocVar;
        kq7.w1(i).q4(zocVar.users, false);
        kq7.w1(i).j4(zocVar.chats, false);
        at7.b0(i).r1(zocVar.users, zocVar.chats, true, true);
        arrayList.clear();
        arrayList.addAll(zocVar.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new ho((byte) 17)), new ho((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new ho((byte) 19)));
        this.F = zocVar.hash;
        this.G = System.currentTimeMillis();
        e38.f(i).k(e38.L3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = zocVar.gifts;
        int i3 = this.F;
        long j = this.G;
        at7 b02 = at7.b0(i);
        b02.a.b(new pr7(b02, arrayList4, i3, j));
    }

    public final void U() {
        if (this.C) {
            return;
        }
        if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
            this.C = true;
            boolean z = this.E;
            byte b = 14;
            int i = this.a;
            if (z) {
                int i2 = this.F;
                rx9 rx9Var = new rx9(this, b);
                ged gedVar = new ged();
                gedVar.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(gedVar, new sja(rx9Var, (byte) 2));
                return;
            }
            qha qhaVar = new qha(this, b);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            at7 b0 = at7.b0(i);
            b0.a.b(new pfb(b0, arrayList3, arrayList2, arrayList, qhaVar, (byte) 1));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        ned nedVar = new ned();
        nedVar.peer = new TLRPC.TL_inputPeerSelf();
        String str = this.w;
        nedVar.offset = str;
        if (str == null) {
            nedVar.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(nedVar, new wfb(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        ped pedVar = new ped();
        pedVar.ton = this.b;
        pedVar.peer = new TLRPC.TL_inputPeerSelf();
        pedVar.inbound = i == 1;
        pedVar.outbound = i == 2;
        String str = this.s[i];
        pedVar.offset = str;
        if (str == null) {
            pedVar.offset = "";
        }
        pedVar.limit = 50;
        ConnectionsManager.getInstance(this.a).sendRequest(pedVar, new g52(this, i, (byte) 6));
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
    public final void X(vh7 vh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, qhe qheVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        d01 d01Var;
        ps9 ps9Var;
        dgb dgbVar;
        vh7 vh7Var2;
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
        TLRPC.User b2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        TLRPC.Message message2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        dib dibVar;
        ViewGroup viewGroup4;
        oz5 oz5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        kq7.w1(this.a).q4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        krd F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new fba(this, runnable, vh7Var, inputInvoice, tL_payments_paymentFormStars, qheVar, (byte) 11));
                return;
            }
            ArrayList<u5c> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            int i7 = 0;
            long j3 = 0;
            while (i7 < size) {
                u5c u5cVar = arrayList.get(i7);
                i7++;
                j3 += u5cVar.amount;
            }
            if (vh7Var == null || vh7Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = vh7Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? vh7.E0(message3) : dm3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User b22 = kq7.w1(i8).b2(Long.valueOf(j4));
                String r = zfe.r(b22);
                z2 = !zfe.v(b22);
                str = r;
                z = false;
                j2 = j3;
            } else {
                kq7 w1 = kq7.w1(i8);
                z = false;
                j2 = j3;
                TLRPC.Chat O0 = w1.O0(Long.valueOf(-j4));
                str = O0 == null ? "" : O0.title;
                z2 = false;
            }
            String str4 = tL_payments_paymentFormStars.title;
            runnable.run();
            int i9 = tL_payments_paymentFormStars.invoice.subscription_period;
            boolean[] zArr = new boolean[1];
            zArr[z ? 1 : 0] = z;
            int i10 = this.a;
            TLRPC.WebDocument webDocument = tL_payments_paymentFormStars.photo;
            long j5 = j2;
            dgb dgbVar2 = new dgb(this, j5, zArr, qheVar, context2, F, z2, str, vh7Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            ps9 ps9Var2 = new ps9(this, zArr, qheVar);
            d01 h = de9.h(1, F, context2, false);
            TLRPC.User b23 = kq7.w1(i10).b2(Long.valueOf(j4));
            LinearLayout j6 = de9.j(context2, 1);
            j6.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new cib(context2, 40, 0), tzg.c(-1.0f, -1));
            if (vh7Var == null || (message2 = vh7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                d01Var = h;
                ps9Var = ps9Var2;
                dgbVar = dgbVar2;
                vh7Var2 = vh7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    vg0 vg0Var = new vg0(context2);
                    vg0Var.setRoundRadius(an.M(18.0f));
                    vg0Var.q(oz5.p(r4f.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(vg0Var, tzg.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, tzg.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(an.r1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(wib.c1("XTR ".concat(qo6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(an.M(5.33f), 0, an.M(5.33f), 0);
                    textView.setBackground(ord.Z(an.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = an.M(20.0f);
                    int i11 = ord.b5;
                    ShapeDrawable Z = ord.Z(M, ord.u0(i11, F));
                    msd M2 = qsd.M(i11);
                    frameLayout3.setBackground(Z);
                    qsd.j(frameLayout3, Z, M2, null, F);
                    frameLayout3.setPadding(an.M(1.33f), an.M(1.33f), an.M(1.33f), an.M(1.33f));
                    frameLayout3.addView(textView, tzg.r(-2, 16, e38.D1));
                    frameLayout2.addView(frameLayout3, tzg.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    kib kibVar = new kib(i10, F, context2);
                    m6h.a(kibVar);
                    kibVar.setOnClickListener(new rhb(kibVar, r2));
                    viewGroup.addView(kibVar, tzg.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, tzg.r(-1, e38.B1, 7));
                    TextView k = de9.k(context2, r2, f);
                    k.setTypeface(an.o());
                    int i12 = ord.d5;
                    qsd.X(k, i12, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = qo6.M0(2131744568, null);
                        }
                        k.setText(p24.m(M0, k.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        k.setText(p24.m(webDocument != null ? str4 : qo6.M0(2131744575, null), k.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    e38.i(k);
                    k.setGravity(17);
                    j6.addView(k, tzg.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout j7 = de9.j(context2, 0);
                        int M3 = an.M(28.0f);
                        int i13 = ord.U6;
                        Drawable Z2 = ord.Z(M3, ord.u0(i13, F));
                        msd M4 = qsd.M(i13);
                        j7.setBackground(Z2);
                        qsd.j(j7, Z2, M4, null, F);
                        vg0 vg0Var2 = new vg0(context2);
                        vg0Var2.setRoundRadius(an.M(14.0f));
                        je0 je0Var = new je0((krd) null);
                        je0Var.q(b23);
                        vg0Var2.g(b23, je0Var);
                        j7.addView(vg0Var2, tzg.o(28, 28));
                        TextView textView2 = new TextView(context2);
                        textView2.setTextSize(r2, 13.0f);
                        qsd.X(textView2, ord.A6, F);
                        textView2.setText(zfe.r(b23));
                        j7.addView(textView2, tzg.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, tzg.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(r2, 14.0f);
                    qsd.X(textView3, i12, F);
                    if (vh7Var2 == null && (message = vh7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long E0 = vh7.E0(message);
                        TLRPC.Message message4 = vh7Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            E0 = dm3.n(peer);
                        }
                        if (E0 < 0 && vh7Var2.d1() > 0 && (b2 = kq7.w1(i10).b2(Long.valueOf(vh7Var2.d1()))) != null && b2.bot) {
                            E0 = b2.id;
                        }
                        if (E0 >= 0) {
                            TLRPC.User b24 = kq7.w1(i10).b2(Long.valueOf(E0));
                            str2 = zfe.r(b24);
                            if (b24 != null && b24.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) vh7Var2.k.media;
                                i3 = 0;
                                int i14 = 0;
                                for (i2 = 0; i2 < tL_messageMediaPaidMedia.extended_media.size(); i2++) {
                                    TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i2);
                                    if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
                                        if ((((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).flags & 4) != 0) {
                                            z4 = r2;
                                        }
                                        z4 = false;
                                    } else {
                                        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                                            z4 = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media instanceof TLRPC.TL_messageMediaDocument;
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
                                        G4 = qo6.M0(2131744584, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = qo6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = qo6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = qo6.M0(2131744583, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = qo6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = qo6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = qo6.M0(2131744584, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = qo6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M02 = i3 == r2 ? qo6.M0(2131744583, null) : qo6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M02;
                                    objArr3[2] = str2;
                                    G2 = qo6.G(i17, str5, objArr3);
                                }
                                textView3.setText(an.X2(G2));
                            }
                        } else {
                            TLRPC.Chat O02 = kq7.w1(i10).O0(Long.valueOf(-E0));
                            str2 = O02 != null ? O02.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) vh7Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView3.setText(an.X2(G2));
                    } else if (i <= 0) {
                        String r3 = zfe.r(b23);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView3.setText(an.X2(qo6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = zfe.r(b23);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView3.setText(an.X2(qo6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView3.setMaxWidth(ns5.a(textView3.getText(), textView3.getPaint()));
                    textView3.setGravity(17);
                    j6.addView(textView3, tzg.t(-2, -2, 1, 0, 6, 0, 18));
                    z71 z71Var = new z71(F, context2, r2);
                    if (i <= 0) {
                        z71Var.i(wib.b1(an.X2(qo6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        z71Var.i(wib.b1(an.X2(qo6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(z71Var, tzg.c(48.0f, -1));
                    pj6 pj6Var = new pj6(context2, F);
                    qsd.X(pj6Var, ord.t6, F);
                    qsd.G(pj6Var, ord.Rc, F);
                    pj6Var.setTextSize(r2, 14.0f);
                    pj6Var.setText(an.S2(qo6.M0(i <= 0 ? 2131744572 : 2131744579, null), -1, 0, new cj1(context2, (byte) 20), null));
                    pj6Var.setGravity(17);
                    j6.addView(pj6Var, tzg.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    d01 d01Var2 = d01Var;
                    d01Var2.Q = j6;
                    z71Var.setOnClickListener(new l75(dgbVar, d01Var2, z71Var, (byte) 23));
                    d01Var2.setOnDismissListener(new ar8(ps9Var, (byte) 10));
                    d01Var2.D();
                    d01Var2.show();
                }
                vg0 vg0Var3 = new vg0(context2);
                vg0Var3.setRoundRadius(an.M(80.0f));
                je0 je0Var2 = new je0((krd) null);
                je0Var2.q(b23);
                vg0Var3.g(b23, je0Var2);
                viewGroup5.addView(vg0Var3, tzg.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                dib dibVar2 = new dib(context2, context2);
                dibVar2.setRoundRadius(an.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) vh7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    d01Var = h;
                    ps9Var = ps9Var2;
                    dgbVar = dgbVar2;
                    vh7Var2 = vh7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        oz5Var = oz5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, vh7Var.k);
                        dibVar = dibVar2;
                        ps9Var = ps9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                dibVar = dibVar2;
                                ps9Var = ps9Var2;
                                oz5Var = oz5.i(hk4.y(messageMedia.photo.sizes, an.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                dibVar = dibVar2;
                                ps9Var = ps9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    oz5Var = oz5.c(hk4.y(messageMedia.document.thumbs, an.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            dibVar = dibVar2;
                            ps9Var = ps9Var2;
                        }
                        viewGroup4 = frameLayout;
                        oz5Var = null;
                        d01Var = h;
                        dgbVar = dgbVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        dibVar2 = dibVar;
                        dibVar2.k(oz5Var, "80_80_b2", null, null, null, vh7Var);
                        vh7Var2 = vh7Var;
                    }
                    viewGroup4 = frameLayout;
                    d01Var = h;
                    dgbVar = dgbVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    dibVar2 = dibVar;
                    dibVar2.k(oz5Var, "80_80_b2", null, null, null, vh7Var);
                    vh7Var2 = vh7Var;
                }
                viewGroup3.addView(dibVar2, tzg.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            kib kibVar2 = new kib(i10, F, context2);
            m6h.a(kibVar2);
            kibVar2.setOnClickListener(new rhb(kibVar2, r2));
            viewGroup.addView(kibVar2, tzg.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, tzg.r(-1, e38.B1, 7));
            TextView k2 = de9.k(context2, r2, f);
            k2.setTypeface(an.o());
            int i122 = ord.d5;
            qsd.X(k2, i122, F);
            if (i <= 0) {
            }
            e38.i(k2);
            k2.setGravity(17);
            j6.addView(k2, tzg.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView32 = new TextView(context2);
            textView32.setTextSize(r2, 14.0f);
            qsd.X(textView32, i122, F);
            if (vh7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView32.setMaxWidth(ns5.a(textView32.getText(), textView32.getPaint()));
            textView32.setGravity(17);
            j6.addView(textView32, tzg.t(-2, -2, 1, 0, 6, 0, 18));
            z71 z71Var2 = new z71(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(z71Var2, tzg.c(48.0f, -1));
            pj6 pj6Var2 = new pj6(context2, F);
            qsd.X(pj6Var2, ord.t6, F);
            qsd.G(pj6Var2, ord.Rc, F);
            pj6Var2.setTextSize(r2, 14.0f);
            pj6Var2.setText(an.S2(qo6.M0(i <= 0 ? 2131744572 : 2131744579, null), -1, 0, new cj1(context2, (byte) 20), null));
            pj6Var2.setGravity(17);
            j6.addView(pj6Var2, tzg.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            d01 d01Var22 = d01Var;
            d01Var22.Q = j6;
            z71Var2.setOnClickListener(new l75(dgbVar, d01Var22, z71Var2, (byte) 23));
            d01Var22.setOnDismissListener(new ar8(ps9Var, (byte) 10));
            d01Var22.D();
            d01Var22.show();
        }
    }

    public final void Y(final vh7 vh7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final qhe qheVar) {
        long j;
        String str;
        TLRPC.User b2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final krd F = F();
            if (context == null) {
                return;
            }
            ArrayList<u5c> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                u5c u5cVar = arrayList.get(i);
                i++;
                j2 += u5cVar.amount;
            }
            if (vh7Var != null) {
                TLRPC.Message message = vh7Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? vh7.E0(message) : dm3.n(peer);
                if (j < 0 && vh7Var.d1() > 0 && (b2 = kq7.w1(this.a).b2(Long.valueOf(vh7Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = zfe.r(kq7.w1(i2).b2(Long.valueOf(j3)));
            } else {
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j3));
                str = O0 == null ? "" : O0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            bfd bfdVar = new bfd();
            bfdVar.form_id = tL_payments_paymentFormStars.form_id;
            bfdVar.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(bfdVar, new RequestDelegate() { // from class: efb
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final sgb sgbVar = sgb.this;
                    final qhe qheVar2 = qheVar;
                    final vh7 vh7Var2 = vh7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final krd krdVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    an.h3(new Runnable() { // from class: hfb
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            vh7 vh7Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            ve6 ve6Var;
                            TLRPC.Message message2;
                            sgb sgbVar2 = sgb.this;
                            TLObject tLObject2 = tLObject;
                            qhe qheVar3 = qheVar2;
                            vh7 vh7Var4 = vh7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            krd krdVar2 = krdVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e R = LaunchActivity.R();
                            x51 Y = (R == null || R.visibleDialog != null) ? x51.Y() : x51.b0(R);
                            byte b = 0;
                            if (!(tLObject2 instanceof hoc)) {
                                if (tL_error2 == null) {
                                    vh7Var3 = vh7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!kq7.w1(sgbVar2.a).p5()) {
                                            qheVar3.a(Boolean.FALSE);
                                            sgb.d0(context3, krdVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            lib libVar = new lib(context3, krdVar2, j6, 0, str6, new fba(sgbVar2, zArr, vh7Var4, inputInvoice3, tL_payments_paymentFormStars3, qheVar3, (byte) 10), j7);
                                            libVar.setOnDismissListener(new j01(qheVar3, zArr));
                                            libVar.show();
                                            return;
                                        }
                                    }
                                    vh7Var3 = vh7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        sdd sddVar = new sdd();
                                        JSONObject u = nz0.u(krdVar2, false);
                                        if (u != null) {
                                            l2c l2cVar = new l2c();
                                            sddVar.theme_params = l2cVar;
                                            l2cVar.data = u.toString();
                                        }
                                        sddVar.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(sgbVar2.a).sendRequest(sddVar, new dq0((Object) sgbVar2, (Object) vh7Var3, (Object) inputInvoice3, (Object) qheVar3, (Object) Y, (byte) 17));
                                        return;
                                    }
                                }
                                qheVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (vh7Var3 != null) {
                                    l6d l6dVar = new l6d();
                                    l6dVar.peer = kq7.w1(sgbVar2.a).n1(j7);
                                    l6dVar.id.add(Integer.valueOf(vh7Var3.i1()));
                                    ConnectionsManager.getInstance(sgbVar2.a).sendRequest(l6dVar, null);
                                    return;
                                }
                                return;
                            }
                            qheVar3.a(Boolean.TRUE);
                            Utilities.d.b(new ofb(sgbVar2, (hoc) tLObject2, b));
                            if (vh7Var4 != null && (message2 = vh7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = w50.e(context3, R.drawable.star_small_inner);
                                String M0 = qo6.M0(2131744541, null);
                                SpannableStringBuilder X2 = an.X2(qo6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                n51 n51Var = new n51(Y.X(), Y.c);
                                n51Var.a.setImageDrawable(e);
                                n51Var.b.setText(M0);
                                n51Var.c.setText(X2);
                                Y.b(n51Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, qo6.M0(2131744505, null), an.X2(qo6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null && (ve6Var = launchActivity.z0) != null) {
                                        ve6Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        sgbVar2.Q(true);
                                    }
                                    if (vh7Var4 == null) {
                                        l6d l6dVar2 = new l6d();
                                        l6dVar2.peer = kq7.w1(sgbVar2.a).n1(j7);
                                        l6dVar2.id.add(Integer.valueOf(vh7Var4.i1()));
                                        ConnectionsManager.getInstance(sgbVar2.a).sendRequest(l6dVar2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, qo6.M0(2131744607, null), an.X2(qo6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                ve6Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            sgbVar2.Q(true);
                            if (vh7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, jhe jheVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        krd F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            bfd bfdVar = new bfd();
            bfdVar.form_id = chatInvite.subscription_form_id;
            bfdVar.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(bfdVar, new ym7(this, jheVar, j, str2, context, F, chatInvite, str));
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
            int i1 = ((vh7) obj).i1();
            hashSet.add(Integer.valueOf(i1));
            if (this.Q.remove(Integer.valueOf(i1))) {
                this.R.put(Integer.valueOf(i1), new kta((Object) this, (Object) hashSet, (Object) runnable, (byte) 21));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        u2e u2eVar = kq7.w1(i).m4;
        TLRPC.TL_forumTopic g = u2eVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            fv6 fv6Var = u2eVar.a;
            if (((ArrayList) fv6Var.f(j)) != null) {
                u2eVar.getMessagesStorage().H1(u2eVar.getConnectionsManager().getCurrentTime(), -j, (List) fv6Var.f(j), true);
            }
            e38.f(i).k(e38.U3, Long.valueOf(j2));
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
    public final void b(vh7 vh7Var) {
        boolean z;
        ud4 ud4Var;
        e T2;
        ngb ngbVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = vh7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || vh7.o3(message)) {
                return;
            }
            ngb ngbVar2 = this.N;
            if (ngbVar2 == null || ngbVar2.g <= 0 || !ngbVar2.m || ngbVar2.n || ngbVar2.o) {
                if (!dl.a0(this.a, vh7.E0(vh7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(vh7.E0(vh7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(vh7.E0(vh7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int i1 = vh7Var.i1();
                if (z) {
                    this.Q.add(Integer.valueOf(i1));
                }
                long E0 = vh7.E0(vh7Var.k);
                va vaVar = new va((byte) 8, this, z);
                ud4Var = new ud4((Object) this, z, i1, (byte) 6);
                T2 = LaunchActivity.T();
                ngbVar = this.N;
                if (ngbVar != null && (ngbVar.o || ngbVar.n)) {
                    this.N = null;
                    ngbVar = null;
                }
                if (ngbVar == null) {
                    if (T2 == null || T2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        ngb ngbVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (ngbVar3.b == E0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (T2 != null || T2.isRemovingFromStack()) {
                    ud4Var.run();
                }
                ngb ngbVar4 = this.N;
                if (ngbVar4 == null) {
                    ngbVar4 = new ngb(T2, E0);
                    this.N = ngbVar4;
                }
                o51 o51Var = ngbVar4.e;
                k51 k51Var = ngbVar4.d;
                mgb mgbVar = ngbVar4.p;
                if (ngbVar4.n || ngbVar4.o) {
                    ud4Var.run();
                    return;
                }
                ngbVar4.g += r15;
                ngbVar4.k.add(vh7Var);
                ngbVar4.h += j;
                ngbVar4.i = vaVar;
                ngbVar4.j.add(ud4Var);
                if (ngbVar4.m && !z) {
                    ngbVar4.m = false;
                    an.r(mgbVar);
                    q51 q51Var = ngbVar4.c;
                    q51Var.j = 5000;
                    q51Var.i(r15);
                    if (System.currentTimeMillis() - ngbVar4.l > 500) {
                        o51Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        o51Var.setAlpha(0.0f);
                        o51Var.setVisibility(8);
                    }
                }
                rgb rgbVar = ngbVar4.f;
                if (rgbVar != null && ngbVar4.m) {
                    rgbVar.b = 3000L;
                    an.r(mgbVar);
                    an.i3(mgbVar, 3000L);
                }
                ip ipVar = k51Var.b;
                int i2 = ngbVar4.g;
                if (i2 == 1) {
                    G = qo6.M0(2131747268, null);
                    i = 0;
                } else {
                    i = 0;
                    G = qo6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                ipVar.setText(G);
                k51Var.c.setText(an.X2(qo6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) ngbVar4.h))));
                k51Var.a.d();
                return;
            }
            z = true;
            int i12 = vh7Var.i1();
            if (z) {
            }
            long E02 = vh7.E0(vh7Var.k);
            va vaVar2 = new va((byte) 8, this, z);
            ud4Var = new ud4((Object) this, z, i12, (byte) 6);
            T2 = LaunchActivity.T();
            ngbVar = this.N;
            if (ngbVar != null) {
                this.N = null;
                ngbVar = null;
            }
            if (ngbVar == null) {
            }
            if (T2 != null) {
            }
            ud4Var.run();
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
            ((jgb) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            igb igbVar = (igb) longSparseArray2.valueAt(i);
            jgb jgbVar = igbVar.g;
            if (jgbVar != null) {
                jgbVar.p(tL_starGiftUnique);
            }
            Iterator it = igbVar.h.values().iterator();
            while (it.hasNext()) {
                ((jgb) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qgb c0(final vh7 vh7Var, final rx1 rx1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        lgb b = lgb.b(vh7Var);
        int i = this.a;
        sgb v = v(i, false);
        Context q = q(rx1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = rx1Var.a();
            if (a >= 0) {
                str = zfe.l(rx1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                TLRPC.Chat O0 = rx1Var.getMessagesController().O0(Long.valueOf(-a));
                if (O0 != null) {
                    str = O0.title;
                }
            }
            final byte b2 = 0;
            new lib(q, rx1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: bgb
                public final /* synthetic */ sgb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(vh7Var, rx1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(vh7Var, rx1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        qgb qgbVar = this.B;
        if (qgbVar == null || !qgbVar.a.equals(b)) {
            qgb qgbVar2 = this.B;
            if (qgbVar2 != null) {
                qgbVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            qgb qgbVar3 = new qgb(this, b, vh7Var, rx1Var, z);
            this.B = qgbVar3;
            qgbVar3.n = l;
        }
        if (this.B.h + j > kq7.w1(i).r4.P2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new qgb(this, b, vh7Var, rx1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = rx1Var.a();
            if (a2 >= 0) {
                str2 = zfe.l(rx1Var.getMessagesController().b2(Long.valueOf(a2)));
            } else {
                TLRPC.Chat O02 = rx1Var.getMessagesController().O0(Long.valueOf(-a2));
                str2 = O02 != null ? O02.title : "";
            }
            final byte b3 = 1;
            new lib(q, rx1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: bgb
                public final /* synthetic */ sgb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(vh7Var, rx1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(vh7Var, rx1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        qgb qgbVar4 = this.B;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = vh7Var.k;
                message2.reactions.reactions_as_tags = vh7.E0(message2) == mfe.h(vh7Var.K1).e();
                vh7Var.k.reactions.can_see_list = vh7Var.A3() || vh7Var.B3();
            }
            for (int i2 = 0; i2 < vh7Var.k.reactions.results.size(); i2++) {
                if (!(vh7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            ogb ogbVar = qgbVar4.p;
            sgb sgbVar = qgbVar4.q;
            int i3 = sgbVar.a;
            k51 k51Var = qgbVar4.e;
            vh7 vh7Var2 = qgbVar4.b;
            if (!qgbVar4.i || qgbVar4.j) {
                boolean z4 = a41.a;
            } else {
                qgbVar4.h += j;
                System.currentTimeMillis();
                k51Var.c.a();
                k51Var.c.c(an.X2(qo6.G((int) qgbVar4.h, "StarsSentText", new Object[0])), true, true);
                if (qgbVar4.m) {
                    qgbVar4.f.b = 5000L;
                    an.r(ogbVar);
                    an.i3(ogbVar, 5000L);
                }
                int i4 = e38.q1;
                if (z3) {
                    qgbVar4.l = true;
                    vh7Var2.f((int) j, qgbVar4.c(), true);
                    sgbVar.g += j;
                    e38.f(i3).k(i4, Long.valueOf(vh7.E0(vh7Var2.k)), Integer.valueOf(vh7Var2.i1()), vh7Var2.k.reactions);
                    e38.f(i3).k(e38.E3, new Object[0]);
                } else {
                    qgbVar4.l = false;
                    TLRPC.Message message3 = vh7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = vh7Var2.k;
                        message4.reactions.reactions_as_tags = vh7.E0(message4) == mfe.h(vh7Var2.K1).e();
                        vh7Var2.k.reactions.can_see_list = vh7Var2.A3() || vh7Var2.B3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < vh7Var2.k.reactions.results.size(); i5++) {
                        if (vh7Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = vh7Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        vh7Var2.k.reactions.results.add(0, tL_reactionCount);
                        qgbVar4.k--;
                    }
                    e38.f(i3).k(i4, Long.valueOf(vh7.E0(vh7Var2.k)), Integer.valueOf(vh7Var2.i1()), vh7Var2.k.reactions);
                    qgbVar4.k += j;
                }
                k51Var.b.setText(qgbVar4.d());
            }
            qgb qgbVar5 = this.B;
            qgbVar5.n = l;
            return qgbVar5;
        }
        if (!z) {
            z3 = false;
            ogb ogbVar2 = qgbVar4.p;
            sgb sgbVar2 = qgbVar4.q;
            int i32 = sgbVar2.a;
            k51 k51Var2 = qgbVar4.e;
            vh7 vh7Var22 = qgbVar4.b;
            if (qgbVar4.i) {
            }
            boolean z42 = a41.a;
            qgb qgbVar52 = this.B;
            qgbVar52.n = l;
            return qgbVar52;
        }
        z3 = true;
        ogb ogbVar22 = qgbVar4.p;
        sgb sgbVar22 = qgbVar4.q;
        int i322 = sgbVar22.a;
        k51 k51Var22 = qgbVar4.e;
        vh7 vh7Var222 = qgbVar4.b;
        if (qgbVar4.i) {
        }
        boolean z422 = a41.a;
        qgb qgbVar522 = this.B;
        qgbVar522.n = l;
        return qgbVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, jhe jheVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!kq7.w1(i).p5()) {
            e R = LaunchActivity.R();
            if (R == null || R.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(R.getContext(), R.getResourceProvider());
                return;
            }
        }
        boolean z = kq7.w1(this.a).r4.B0.f && inputPeer != null;
        if ((!a41.b() && vk0.h().j()) || z) {
            if (!vk0.h().j()) {
                jheVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            r53 r53Var = new r53();
            r53Var.c = "inapp";
            r53Var.b = tL_starsTopupOption.store_product;
            zh9 a = r53Var.a();
            mk4.b("StarsController.buy starts queryProductDetails");
            vk0.h().o(Arrays.asList(a), new mv((Object) jheVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
            return;
        }
        TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
        tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
        tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
        tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
        tL_inputStorePaymentStarsTopup2.spend_purpose_peer = inputPeer;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup2;
        sdd sddVar = new sdd();
        JSONObject u = nz0.u(F(), false);
        if (u != null) {
            l2c l2cVar = new l2c();
            sddVar.theme_params = l2cVar;
            l2cVar.data = u.toString();
        }
        sddVar.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(sddVar, new ui8((Object) this, (Object) jheVar, (Object) tL_inputInvoiceStars, (byte) 22));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final jhe jheVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final krd F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new un7((Object) this, (Object) jheVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = dm3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = kq7.w1(this.a).s1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            sdd sddVar = new sdd();
            JSONObject u = nz0.u(F, false);
            if (u != null) {
                l2c l2cVar = new l2c();
                sddVar.theme_params = l2cVar;
                l2cVar.data = u.toString();
            }
            sddVar.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(sddVar, new RequestDelegate() { // from class: ffb
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final sgb sgbVar = sgb.this;
                    final jhe jheVar2 = jheVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final krd krdVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    an.h3(new Runnable() { // from class: jfb
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final jhe jheVar3 = jheVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                sgb.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                jheVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject4;
                            bfd bfdVar = new bfd();
                            bfdVar.form_id = tL_payments_paymentFormStars.form_id;
                            bfdVar.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<u5c> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                u5c u5cVar = arrayList.get(i2);
                                i2++;
                                j3 += u5cVar.amount;
                            }
                            final sgb sgbVar2 = sgb.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(sgbVar2.a);
                            final Context context4 = context3;
                            final krd krdVar2 = krdVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(bfdVar, new RequestDelegate() { // from class: rfb
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final sgb sgbVar3 = sgb.this;
                                    final jhe jheVar4 = jheVar3;
                                    final Context context5 = context4;
                                    final krd krdVar3 = krdVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    an.h3(new Runnable() { // from class: xfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ve6 ve6Var;
                                            int i3;
                                            sgb sgbVar4 = sgb.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            jhe jheVar5 = jheVar4;
                                            Context context6 = context5;
                                            krd krdVar4 = krdVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            x51 Y = (R == null || R.visibleDialog != null) ? x51.Y() : x51.b0(R);
                                            if (!(tLObject8 instanceof hoc)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!kq7.w1(sgbVar4.a).p5()) {
                                                            jheVar5.a(Boolean.FALSE, null);
                                                            sgb.d0(context6, krdVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            lib libVar = new lib(context6, krdVar4, j7, 6, str4, new ip1((Object) sgbVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) jheVar5, (byte) 5), 0L);
                                                            libVar.setOnDismissListener(new qfb((byte) 1, jheVar5, zArr));
                                                            libVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        jheVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                jheVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new ofb(sgbVar4, (hoc) tLObject8, (byte) 3));
                                            sgbVar4.Q(true);
                                            jheVar5.a(Boolean.TRUE, null);
                                            fm0 b = hm0.a(sgbVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                kq7.w1(sgbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            kq7.w1(sgbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity == null || (ve6Var = launchActivity.z0) == null) {
                                                return;
                                            }
                                            ve6Var.c(true);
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
        vh7 vh7Var = (vh7) list.get(0);
        long E0 = vh7.E0(vh7Var.k);
        int i = this.a;
        if (E0 >= 0) {
            kq7.w1(i).k3(kq7.w1(i).b2(Long.valueOf(E0)), 0, true, null);
        } else {
            kq7.w1(i).j3(0, -E0, true);
        }
        x51.b0(LaunchActivity.T()).Q(R.raw.error, 36, wib.b1(TextUtils.concat(qo6.G((int) vh7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", qo6.G((int) vh7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final jhe jheVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final krd F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new kv0(this, jheVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = dm3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = kq7.w1(this.a).n1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        sdd sddVar = new sdd();
        JSONObject u = nz0.u(F, false);
        if (u != null) {
            l2c l2cVar = new l2c();
            sddVar.theme_params = l2cVar;
            l2cVar.data = u.toString();
        }
        sddVar.invoice = tL_inputInvoiceStarGiftResale;
        bfd bfdVar = new bfd();
        bfdVar.form_id = tL_payments_paymentFormStarGift.form_id;
        bfdVar.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<u5c> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(bfdVar, new RequestDelegate() { // from class: nfb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final sgb sgbVar = sgb.this;
                final jhe jheVar2 = jheVar;
                final Context context3 = context2;
                final krd krdVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                an.h3(new Runnable() { // from class: tfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        ve6 ve6Var;
                        final sgb sgbVar2 = sgb.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final jhe jheVar3 = jheVar2;
                        Context context4 = context3;
                        krd krdVar2 = krdVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        x51 Y = (R == null || R.visibleDialog != null) ? x51.Y() : x51.b0(R);
                        if (!(tLObject2 instanceof hoc)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!kq7.w1(sgbVar2.a).p5()) {
                                        jheVar3.a(Boolean.FALSE, null);
                                        sgb.d0(context4, krdVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        lib libVar = new lib(context4, krdVar2, j6, 6, str2, new Runnable() { // from class: zfb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                sgb.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, jheVar3);
                                            }
                                        }, 0L);
                                        libVar.setOnDismissListener(new qfb((byte) 2, jheVar3, zArr));
                                        libVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    jheVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            jheVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new ofb(sgbVar2, (hoc) tLObject2, (byte) 4));
                        sgbVar2.D = false;
                        sgbVar2.E = true;
                        sgbVar2.G = 0L;
                        sgbVar2.U();
                        sgbVar2.M(j7);
                        sgbVar2.Q(true);
                        jheVar3.a(Boolean.TRUE, null);
                        fm0 b = hm0.a(sgbVar2.a).b();
                        if (b != null && b.a(j7)) {
                            kq7.w1(sgbVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        kq7.w1(sgbVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || (ve6Var = launchActivity.z0) == null) {
                            return;
                        }
                        ve6Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new ni9((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final uma umaVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final krd F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: yeb
                @Override // java.lang.Runnable
                public final void run() {
                    sgb sgbVar = sgb.this;
                    boolean z3 = sgbVar.e;
                    uma umaVar2 = umaVar;
                    if (z3) {
                        sgbVar.g(starGift, z, z2, j, tL_textWithEntities, umaVar2);
                    } else {
                        sgb.c("NO_BALANCE");
                        umaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = dm3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = kq7.w1(this.a).n1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        sdd sddVar = new sdd();
        JSONObject u = nz0.u(F, false);
        if (u != null) {
            l2c l2cVar = new l2c();
            sddVar.theme_params = l2cVar;
            l2cVar.data = u.toString();
        }
        sddVar.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(sddVar, new RequestDelegate() { // from class: zeb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final sgb sgbVar = sgb.this;
                final uma umaVar2 = umaVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final krd krdVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                an.h3(new Runnable() { // from class: mfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final uma umaVar3 = umaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            sgb.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            umaVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject2;
                        bfd bfdVar = new bfd();
                        bfdVar.form_id = tL_payments_paymentFormStarGift.form_id;
                        bfdVar.invoice = tL_inputInvoiceStarGift2;
                        ArrayList<u5c> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            u5c u5cVar = arrayList.get(i);
                            i++;
                            j3 += u5cVar.amount;
                        }
                        final sgb sgbVar2 = sgb.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(sgbVar2.a);
                        final Context context4 = context3;
                        final krd krdVar2 = krdVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(bfdVar, new RequestDelegate() { // from class: sfb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final sgb sgbVar3 = sgb.this;
                                final uma umaVar4 = umaVar3;
                                final Context context5 = context4;
                                final krd krdVar3 = krdVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                an.h3(new Runnable() { // from class: dfb
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        ve6 ve6Var;
                                        ?? r10;
                                        sgb sgbVar4 = sgb.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        uma umaVar5 = umaVar4;
                                        Context context6 = context5;
                                        krd krdVar4 = krdVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e R = LaunchActivity.R();
                                        x51 Y = (R == null || R.visibleDialog != null) ? x51.Y() : x51.b0(R);
                                        if (!(tLObject4 instanceof hoc)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!kq7.w1(sgbVar4.a).p5()) {
                                                        umaVar5.a(Boolean.FALSE, null);
                                                        sgb.d0(context6, krdVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        lib libVar = new lib(context6, krdVar4, j7, 6, str5, new ufb(sgbVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, umaVar5), 0L);
                                                        libVar.setOnDismissListener(new bh(umaVar5, zArr, (byte) 16));
                                                        libVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    umaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    umaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            umaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new ofb(sgbVar4, (hoc) tLObject4, (byte) 2));
                                        sgbVar4.D = false;
                                        sgbVar4.E = true;
                                        sgbVar4.G = 0L;
                                        sgbVar4.U();
                                        sgbVar4.M(j8);
                                        sgbVar4.Q(true);
                                        umaVar5.a(Boolean.TRUE, null);
                                        fm0 b = hm0.a(sgbVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            kq7.w1(sgbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = an.X2(qo6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull P0 = kq7.w1(sgbVar4.a).P0(j9);
                                            if (P0 != null) {
                                                P0.stargifts_count++;
                                                P0.flags2 |= 262144;
                                                kq7.w1(sgbVar4.a).i4(P0);
                                            }
                                            if (R instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) R;
                                                if (profileActivity.a() == j8) {
                                                    a79 a79Var = profileActivity.R;
                                                    if (a79Var != null) {
                                                        a79Var.S1(true);
                                                        profileActivity.R.l1(14);
                                                        r10 = 0;
                                                        profileActivity.H3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    x51 b0 = x51.b0(R);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = qo6.M0(2131744562, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = an.X2(qo6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new un7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            R.presentFragment(profileActivity2);
                                        } else if ((R instanceof rx1) && ((rx1) R).a() == j8) {
                                            x51 b02 = x51.b0(R);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = qo6.M0(2131744562, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = an.X2(qo6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            e38 f = e38.f(sgbVar4.a);
                                            int i3 = e38.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            e38.f(sgbVar4.a).k(e38.t, Long.valueOf(j8), bool);
                                            rx1 ra = rx1.ra(j8);
                                            ra.whenFullyVisible(new ni9((Object) ra, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            R.presentFragment(ra);
                                        }
                                        kq7.w1(sgbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || (ve6Var = launchActivity.z0) == null) {
                                            return;
                                        }
                                        ve6Var.c(true);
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
            new lib(launchActivity, null, j, 4, str, new wd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        q51 K = x51.b0(T2).K(R.raw.stars_topup, qo6.M0(2131744417, null), qo6.M0(2131744416, null), new wbb((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        ouc oucVar = new ouc();
        int i = this.a;
        oucVar.user_id = kq7.w1(i).s1(j);
        if (j2 != 0) {
            oucVar.parent_peer = kq7.w1(i).n1(j2);
        }
        oucVar.refund_charged = z;
        oucVar.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(oucVar, new RequestDelegate() { // from class: yfb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new sr7(sgb.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, jhe jheVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        krd F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = mfe.w0;
            byte b = 0;
            boolean[] zArr = {false};
            fgb fgbVar = new fgb(this, j, i, zArr, jheVar, context2, F, chatInvite, str);
            jbb jbbVar = new jbb(this, zArr, jheVar);
            d01 h = de9.h(1, F, context2, false);
            LinearLayout j2 = de9.j(context2, 1);
            j2.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new cib(context2, 40, 0), tzg.c(-1.0f, -1));
            vg0 vg0Var = new vg0(context2);
            vg0Var.setRoundRadius(an.M(80.0f));
            je0 je0Var = new je0((krd) null);
            je0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            je0Var.A = true;
            je0Var.n = (byte) 0;
            je0Var.m = false;
            je0.a(str2, null, null, je0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                vg0Var.m(oz5.i(hk4.y(photo.sizes, an.M(80.0f), false, null, false), chatInvite.photo), "80_80", je0Var, chatInvite);
            } else {
                vg0Var.setImageDrawable(je0Var);
            }
            frameLayout.addView(vg0Var, tzg.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = ord.b5;
            qsd.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, tzg.e(26, 26, 17));
            imageView.setTranslationX(an.M(26.0f));
            imageView.setTranslationY(an.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, tzg.e(26, 26, 17));
            imageView2.setTranslationX(an.M(26.0f));
            imageView2.setTranslationY(an.M(26.0f));
            kib kibVar = new kib(i, F, context2);
            m6h.a(kibVar);
            kibVar.setOnClickListener(new rhb(kibVar, b));
            frameLayout.addView(kibVar, tzg.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, tzg.r(-1, e38.B1, 7));
            TextView k = de9.k(context2, 1, 20.0f);
            k.setTypeface(an.o());
            int i3 = ord.d5;
            g19.y(k, i3, F, null, 2131744465);
            k.setGravity(17);
            TextView l = de9.l(j2, k, tzg.t(-2, -2, 1, 0, 8, 0, 0), context2);
            l.setTextSize(1, 14.0f);
            qsd.X(l, i3, F);
            i9c i9cVar = chatInvite.subscription_pricing;
            int i4 = i9cVar.period;
            if (i4 == 2592000) {
                l.setText(an.X2(qo6.G((int) i9cVar.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                l.setText(an.X2(qo6.G((int) i9cVar.amount, "StarsSubscribeTextTest", chatInvite.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            l.setMaxWidth(ns5.a(l.getText(), l.getPaint()));
            l.setGravity(17);
            j2.addView(l, tzg.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 14.0f);
                qsd.X(textView, i3, F);
                textView.setText(p24.m(chatInvite.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setGravity(17);
                j2.addView(textView, tzg.t(-2, -2, 1, 0, 6, 0, 22));
            }
            z71 z71Var = new z71(F, context2, true);
            z71Var.i(qo6.M0(2131744474, null), false, true);
            j2.addView(z71Var, tzg.o(-1, 48));
            pj6 pj6Var = new pj6(context2, F);
            pj6Var.setText(an.S2(qo6.M0(2131744473, null), -1, 0, new cj1(context2, (byte) 19), null));
            pj6Var.setGravity(17);
            pj6Var.setTextSize(1, 13.0f);
            qsd.X(pj6Var, ord.v6, F);
            qsd.G(pj6Var, ord.Rc, F);
            j2.addView(pj6Var, tzg.t(-1, -2, 49, 14, 14, 14, 6));
            h.Q = j2;
            z71Var.setOnClickListener(new l75(fgbVar, h, z71Var, (byte) 22));
            h.setOnDismissListener(new ar8(jbbVar, (byte) 9));
            h.G(i2);
            e T2 = LaunchActivity.T();
            if (!an.S1() && T2 != null && !an.w1(T2)) {
                h.U(T2);
            }
            h.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = e38.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            e38.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            e38.f(i2).k(i, new Object[0]);
        }
    }

    public final TL_stars.SavedStarGift k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i >= longSparseArray.size()) {
                return null;
            }
            jgb jgbVar = (jgb) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < jgbVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) jgbVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final vh7 vh7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (vh7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = vh7.E0(vh7Var.k);
        final int i1 = vh7Var.i1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) vh7Var.k.media;
        a5d a5dVar = new a5d();
        int i = this.a;
        a5dVar.peer = kq7.w1(i).n1(E0);
        a5dVar.flags |= 32768;
        a5dVar.schedule_date = vh7Var.k.date;
        a5dVar.id = i1;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        int i2 = 0;
        while (i2 < tL_messageMediaPaidMedia2.extended_media.size()) {
            TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia2.extended_media.get(i2);
            if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
                runnable.run();
                return;
            }
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.access_hash = photo.access_hash;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputMediaPhoto.id = tL_inputPhoto;
                tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaPhoto);
            } else {
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) messageMedia).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = tL_inputDocument;
                    tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaDocument);
                }
            }
            i2++;
            tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
        }
        a5dVar.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(a5dVar, new RequestDelegate() { // from class: agb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new pq7(sgb.this, tLObject, runnable, tL_error, z, E0, i1, vh7Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            med medVar = new med();
            medVar.ton = this.b;
            medVar.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(medVar, new x3b(this, runnable, (byte) 6));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        hl n = hl.n(this.f);
        return hl.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final hl p() {
        hl m = hl.m(m());
        if (m == null) {
            return hl.j(0L, this.b ? il.b : il.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new hed(), new wfb(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new ied(), new wfb(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new oed(), new wfb(this, (byte) 1));
        return this.j;
    }

    public final long x(vh7 vh7Var) {
        Long l;
        qgb qgbVar = this.B;
        if (qgbVar != null && qgbVar.a.equals(lgb.b(vh7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long D1 = vh7Var == null ? null : vh7Var.D1();
        if (D1 != null) {
            return D1.longValue();
        }
        Long B1 = kq7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(lgb lgbVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        qgb qgbVar = this.B;
        if (qgbVar != null && qgbVar.a.equals(lgbVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (tL_messageReactions != null && (arrayList = tL_messageReactions.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                TLRPC.MessageReactor messageReactor = arrayList.get(i);
                i++;
                TLRPC.MessageReactor messageReactor2 = messageReactor;
                if (messageReactor2 != null && messageReactor2.my) {
                    if (messageReactor2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    TLRPC.Peer peer = messageReactor2.peer_id;
                    if (peer != null) {
                        l2 = Long.valueOf(dm3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = kq7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, qhe qheVar) {
        osc oscVar = new osc();
        int i = this.a;
        oscVar.user_id = kq7.w1(i).s1(j);
        if (j2 != 0) {
            oscVar.parent_peer = kq7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(oscVar, new sj1(qheVar, (byte) 2));
    }
}
