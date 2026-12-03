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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class c3b {
    public static volatile c3b[][] S = (c3b[][]) Array.newInstance((Class<?>) c3b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public a3b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public x2b N;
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

    public c3b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static stb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static c3b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, wj wjVar) {
        return wjVar == null || u(i, wjVar.a).p().b >= wjVar.b;
    }

    public static void c(String str) {
        e Q = LaunchActivity.Q();
        ((Q == null || Q.visibleDialog != null) ? c41.Y() : c41.b0(Q)).Q(R.raw.error, 36, c41.W(str)).j();
    }

    public static void d0(Context context, stb stbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(2131744701, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131744702, null);
        a10.u(null, 2131747545, alertDialog$Builder, null);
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
        if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
            return ((TLRPC.TL_messages_sendMultiMedia) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
            return ((TLRPC.TL_messages_sendInlineBotResult) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
            return ((TLRPC.TL_messages_forwardMessages) tLObject).allow_paid_stars / r4.id.size();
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
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.H1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static c3b t(int i) {
        return v(i, false);
    }

    public static c3b u(int i, xj xjVar) {
        return v(i, xjVar == xj.b);
    }

    public static c3b v(int i, boolean z) {
        c3b c3bVar;
        c3b c3bVar2 = S[z ? 1 : 0][i];
        if (c3bVar2 != null) {
            return c3bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            c3bVar = S[z ? 1 : 0][i];
            if (c3bVar == null) {
                c3b[] c3bVarArr = S[z ? 1 : 0];
                c3b c3bVar3 = new c3b(i, z);
                c3bVarArr[i] = c3bVar3;
                c3bVar = c3bVar3;
            }
        }
        return c3bVar;
    }

    public final long A(int i, long j) {
        a3b a3bVar = this.B;
        if (a3bVar == null) {
            return 0L;
        }
        v2b v2bVar = a3bVar.a;
        if (v2bVar.a == j && v2bVar.b == i && a3bVar.l) {
            return a3bVar.h;
        }
        return 0L;
    }

    public final long B(u87 u87Var) {
        TLRPC.Message message;
        if (u87Var == null || (message = u87Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || u87Var.l3()) && u87Var.k.fwd_from != null) ? A(u87Var.k.fwd_from.saved_from_msg_id, u87Var.a1()) : A(u87Var.f1(), u87.B0(u87Var.k));
    }

    public final s2b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        s2b s2bVar = (s2b) longSparseArray.get(j);
        if (s2bVar != null || !z) {
            return s2bVar;
        }
        s2b s2bVar2 = new s2b(this.a, j);
        longSparseArray.put(j, s2bVar2);
        return s2bVar2;
    }

    public final t2b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        t2b t2bVar = (t2b) longSparseArray.get(j);
        if (t2bVar != null || !z) {
            return t2bVar;
        }
        t2b t2bVar2 = new t2b(this.a, j, true);
        longSparseArray.put(j, t2bVar2);
        return t2bVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, qic qicVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        stb F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new tt0((Object) this, (Object) qicVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ah7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = vx0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new zxa(this, qicVar, (byte) 3));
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

    public final void H(long j, qic qicVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            qicVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new qc7((Object) this, j, (Object) qicVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, qic qicVar) {
        qd qdVar = new qd(3, null, a.b);
        qdVar.q(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new zu0((Object) this, (Object) qdVar, (Object) inputSavedStarGift, (Object) qicVar, (byte) 21));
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
        t2b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        s2b s2bVar = (s2b) this.K.get(j);
        if (s2bVar != null) {
            s2bVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            t2b D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            s2b s2bVar = (s2b) this.K.get(j);
            if (s2bVar != null) {
                s2bVar.g();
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
            if (((t2b) longSparseArray.valueAt(i)).j(str)) {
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
            s2b s2bVar = (s2b) longSparseArray2.valueAt(i2);
            t2b t2bVar = s2bVar.g;
            boolean z = t2bVar != null && t2bVar.j(str);
            Iterator it = s2bVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((t2b) it.next()).j(str);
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
        ah7.s1(i).k4(arrayList2, true);
        ah7.s1(i).d4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new vm((byte) 14)), new vm((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new vm((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        es7.f(i).k(es7.G3, new Object[0]);
        U();
    }

    public final void T(TL_stars.StarGifts starGifts) {
        this.C = false;
        this.D = true;
        boolean z = starGifts instanceof TL_stars.TL_starGifts;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (!z) {
            if (starGifts instanceof TL_stars.TL_starGiftsNotModified) {
                int i2 = this.F;
                long currentTimeMillis = System.currentTimeMillis();
                this.G = currentTimeMillis;
                pj7 a0 = pj7.a0(i);
                a0.a.b(new ci7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        ah7.s1(i).k4(tL_starGifts.users, false);
        ah7.s1(i).d4(tL_starGifts.chats, false);
        pj7.a0(i).o1(tL_starGifts.users, tL_starGifts.chats, true, true);
        arrayList.clear();
        arrayList.addAll(tL_starGifts.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new vm((byte) 17)), new vm((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new vm((byte) 19)));
        this.F = tL_starGifts.hash;
        this.G = System.currentTimeMillis();
        es7.f(i).k(es7.G3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        pj7 a02 = pj7.a0(i);
        a02.a.b(new ci7(a02, arrayList4, i3, j));
    }

    public final void U() {
        if (this.C) {
            return;
        }
        if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
            this.C = true;
            boolean z = this.E;
            int i = this.a;
            if (z) {
                int i2 = this.F;
                bn9 bn9Var = new bn9(this, (byte) 10);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new iv9(bn9Var, (byte) 3));
                return;
            }
            xoa xoaVar = new xoa(this, (byte) 6);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            pj7 a0 = pj7.a0(i);
            a0.a.b(new zt7(a0, arrayList3, arrayList2, arrayList, xoaVar, (byte) 28));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
        String str = this.w;
        tL_getStarsSubscriptions.offset = str;
        if (str == null) {
            tL_getStarsSubscriptions.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new e2b(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = this.b;
        tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tL_payments_getStarsTransactions.inbound = i == 1;
        tL_payments_getStarsTransactions.outbound = i == 2;
        String str = this.s[i];
        tL_payments_getStarsTransactions.offset = str;
        if (str == null) {
            tL_payments_getStarsTransactions.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new k32(this, i, (byte) 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04ab  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(u87 u87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, qic qicVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        ly0 ly0Var;
        ng9 ng9Var;
        l2b l2bVar;
        u87 u87Var2;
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
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        TLRPC.Message message2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        n4b n4bVar;
        ViewGroup viewGroup4;
        er5 er5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        ah7.s1(this.a).k4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        stb F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new d7a((Object) this, (Object) runnable, (Object) u87Var, (Object) inputInvoice, (Object) tL_payments_paymentFormStars, (Object) qicVar, (byte) 8));
                return;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            int i7 = 0;
            long j3 = 0;
            while (i7 < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i7);
                i7++;
                j3 += tL_labeledPrice.amount;
            }
            if (u87Var == null || u87Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = u87Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? u87.B0(message3) : vh3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User X12 = ah7.s1(i8).X1(Long.valueOf(j4));
                String r = mhc.r(X12);
                z2 = !mhc.v(X12);
                str = r;
                z = false;
                j2 = j3;
            } else {
                ah7 s1 = ah7.s1(i8);
                z = false;
                j2 = j3;
                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j4));
                str = M02 == null ? "" : M02.title;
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
            l2b l2bVar2 = new l2b(this, j5, zArr, qicVar, context2, F, z2, str, u87Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            ng9 ng9Var2 = new ng9(this, zArr, qicVar);
            ly0 g = ep9.g(1, F, context2, false);
            TLRPC.User X13 = ah7.s1(i10).X1(Long.valueOf(j4));
            LinearLayout i11 = ep9.i(context2, 1);
            i11.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new m4b(context2, 40, 0), sye.c(-1.0f, -1));
            if (u87Var == null || (message2 = u87Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                ly0Var = g;
                ng9Var = ng9Var2;
                l2bVar = l2bVar2;
                u87Var2 = u87Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    bf0 bf0Var = new bf0(context2);
                    bf0Var.setRoundRadius(pl.M(18.0f));
                    bf0Var.q(er5.p(b4d.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(bf0Var, sye.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, sye.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(pl.p1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(f5b.U0("XTR ".concat(qf6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(pl.M(5.33f), 0, pl.M(5.33f), 0);
                    textView.setBackground(wtb.b0(pl.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = pl.M(20.0f);
                    int i12 = wtb.h5;
                    ShapeDrawable b0 = wtb.b0(M, wtb.v0(i12, F));
                    qub M2 = uub.M(i12);
                    frameLayout3.setBackground(b0);
                    uub.j(frameLayout3, b0, M2, null, F);
                    frameLayout3.setPadding(pl.M(1.33f), pl.M(1.33f), pl.M(1.33f), pl.M(1.33f));
                    frameLayout3.addView(textView, sye.r(-2, 16, es7.D1));
                    frameLayout2.addView(frameLayout3, sye.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    u4b u4bVar = new u4b(i10, F, context2);
                    d5f.a(u4bVar);
                    u4bVar.setOnClickListener(new b4b(u4bVar, r2));
                    viewGroup.addView(u4bVar, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    i11.addView(viewGroup, sye.r(-1, es7.B1, 7));
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(r2, f);
                    textView2.setTypeface(pl.o());
                    int i13 = wtb.j5;
                    uub.X(textView2, i13, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = qf6.M0(2131744756, null);
                        }
                        textView2.setText(tx3.m(M0, textView2.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        textView2.setText(tx3.m(webDocument != null ? str4 : qf6.M0(2131744763, null), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    es7.i(textView2);
                    textView2.setGravity(17);
                    i11.addView(textView2, sye.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout i14 = ep9.i(context2, 0);
                        int M3 = pl.M(28.0f);
                        int i15 = wtb.a7;
                        Drawable b02 = wtb.b0(M3, wtb.v0(i15, F));
                        qub M4 = uub.M(i15);
                        i14.setBackground(b02);
                        uub.j(i14, b02, M4, null, F);
                        bf0 bf0Var2 = new bf0(context2);
                        bf0Var2.setRoundRadius(pl.M(14.0f));
                        pc0 pc0Var = new pc0((stb) null);
                        pc0Var.q(X13);
                        bf0Var2.g(X13, pc0Var);
                        i14.addView(bf0Var2, sye.o(28, 28));
                        TextView textView3 = new TextView(context2);
                        textView3.setTextSize(r2, 13.0f);
                        uub.X(textView3, wtb.G6, F);
                        textView3.setText(mhc.r(X13));
                        i14.addView(textView3, sye.t(-2, -2, 16, 6, 0, 10, 0));
                        i11.addView(i14, sye.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView4 = new TextView(context2);
                    textView4.setTextSize(r2, 14.0f);
                    uub.X(textView4, i13, F);
                    if (u87Var2 == null && (message = u87Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long B0 = u87.B0(message);
                        TLRPC.Message message4 = u87Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            B0 = vh3.n(peer);
                        }
                        if (B0 < 0 && u87Var2.a1() > 0 && (X1 = ah7.s1(i10).X1(Long.valueOf(u87Var2.a1()))) != null && X1.bot) {
                            B0 = X1.id;
                        }
                        if (B0 >= 0) {
                            TLRPC.User X14 = ah7.s1(i10).X1(Long.valueOf(B0));
                            str2 = mhc.r(X14);
                            if (X14 != null && X14.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) u87Var2.k.media;
                                i3 = 0;
                                int i16 = 0;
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
                                        i16++;
                                    }
                                }
                                if (i3 != 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i17 = (int) j5;
                                    if (i16 == r2) {
                                        G4 = qf6.M0(2131744772, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = qf6.G(i16, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = qf6.G(i17, str3, objArr);
                                } else if (i16 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i18 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = qf6.M0(2131744771, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = qf6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = qf6.G(i18, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i19 = (int) j5;
                                    if (i16 == r2) {
                                        G = qf6.M0(2131744772, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = qf6.G(i16, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M03 = i3 == r2 ? qf6.M0(2131744771, null) : qf6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M03;
                                    objArr3[2] = str2;
                                    G2 = qf6.G(i19, str5, objArr3);
                                }
                                textView4.setText(pl.U2(G2));
                            }
                        } else {
                            TLRPC.Chat M04 = ah7.s1(i10).M0(Long.valueOf(-B0));
                            str2 = M04 != null ? M04.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) u87Var2.k.media;
                        i3 = 0;
                        int i162 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView4.setText(pl.U2(G2));
                    } else if (i <= 0) {
                        String r3 = mhc.r(X13);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView4.setText(pl.U2(qf6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = mhc.r(X13);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView4.setText(pl.U2(qf6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView4.setMaxWidth(gk5.a(textView4.getText(), textView4.getPaint()));
                    textView4.setGravity(17);
                    i11.addView(textView4, sye.t(-2, -2, 1, 0, 6, 0, 18));
                    b61 b61Var = new b61(F, context2, r2);
                    if (i <= 0) {
                        b61Var.i(f5b.T0(pl.U2(qf6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        b61Var.i(f5b.T0(pl.U2(qf6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    i11.addView(b61Var, sye.c(48.0f, -1));
                    oa6 oa6Var = new oa6(context2, F);
                    uub.X(oa6Var, wtb.z6, F);
                    uub.G(oa6Var, wtb.Xc, F);
                    oa6Var.setTextSize(r2, 14.0f);
                    oa6Var.setText(pl.P2(qf6.M0(i <= 0 ? 2131744760 : 2131744767, null), -1, 0, new zg1(context2, (byte) 20), null));
                    oa6Var.setGravity(17);
                    i11.addView(oa6Var, sye.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    ly0 ly0Var2 = ly0Var;
                    ly0Var2.N = i11;
                    b61Var.setOnClickListener(new vz4(l2bVar, ly0Var2, b61Var, (byte) 23));
                    ly0Var2.setOnDismissListener(new jf8(ng9Var, (byte) 10));
                    ly0Var2.F();
                    ly0Var2.show();
                }
                bf0 bf0Var3 = new bf0(context2);
                bf0Var3.setRoundRadius(pl.M(80.0f));
                pc0 pc0Var2 = new pc0((stb) null);
                pc0Var2.q(X13);
                bf0Var3.g(X13, pc0Var2);
                viewGroup5.addView(bf0Var3, sye.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                n4b n4bVar2 = new n4b(context2, context2);
                n4bVar2.setRoundRadius(pl.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) u87Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    ly0Var = g;
                    ng9Var = ng9Var2;
                    l2bVar = l2bVar2;
                    u87Var2 = u87Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        er5Var = er5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, u87Var.k);
                        n4bVar = n4bVar2;
                        ng9Var = ng9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                n4bVar = n4bVar2;
                                ng9Var = ng9Var2;
                                er5Var = er5.i(qe4.x(messageMedia.photo.sizes, pl.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                n4bVar = n4bVar2;
                                ng9Var = ng9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    er5Var = er5.c(qe4.x(messageMedia.document.thumbs, pl.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            n4bVar = n4bVar2;
                            ng9Var = ng9Var2;
                        }
                        viewGroup4 = frameLayout;
                        er5Var = null;
                        ly0Var = g;
                        l2bVar = l2bVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        n4bVar2 = n4bVar;
                        n4bVar2.k(er5Var, "80_80_b2", null, null, null, u87Var);
                        u87Var2 = u87Var;
                    }
                    viewGroup4 = frameLayout;
                    ly0Var = g;
                    l2bVar = l2bVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    n4bVar2 = n4bVar;
                    n4bVar2.k(er5Var, "80_80_b2", null, null, null, u87Var);
                    u87Var2 = u87Var;
                }
                viewGroup3.addView(n4bVar2, sye.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            u4b u4bVar2 = new u4b(i10, F, context2);
            d5f.a(u4bVar2);
            u4bVar2.setOnClickListener(new b4b(u4bVar2, r2));
            viewGroup.addView(u4bVar2, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            i11.addView(viewGroup, sye.r(-1, es7.B1, 7));
            TextView textView22 = new TextView(context2);
            textView22.setTextSize(r2, f);
            textView22.setTypeface(pl.o());
            int i132 = wtb.j5;
            uub.X(textView22, i132, F);
            if (i <= 0) {
            }
            es7.i(textView22);
            textView22.setGravity(17);
            i11.addView(textView22, sye.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView42 = new TextView(context2);
            textView42.setTextSize(r2, 14.0f);
            uub.X(textView42, i132, F);
            if (u87Var2 == null) {
            }
            if (i <= 0) {
            }
            textView42.setMaxWidth(gk5.a(textView42.getText(), textView42.getPaint()));
            textView42.setGravity(17);
            i11.addView(textView42, sye.t(-2, -2, 1, 0, 6, 0, 18));
            b61 b61Var2 = new b61(F, context2, r2);
            if (i <= 0) {
            }
            i11.addView(b61Var2, sye.c(48.0f, -1));
            oa6 oa6Var2 = new oa6(context2, F);
            uub.X(oa6Var2, wtb.z6, F);
            uub.G(oa6Var2, wtb.Xc, F);
            oa6Var2.setTextSize(r2, 14.0f);
            oa6Var2.setText(pl.P2(qf6.M0(i <= 0 ? 2131744760 : 2131744767, null), -1, 0, new zg1(context2, (byte) 20), null));
            oa6Var2.setGravity(17);
            i11.addView(oa6Var2, sye.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            ly0 ly0Var22 = ly0Var;
            ly0Var22.N = i11;
            b61Var2.setOnClickListener(new vz4(l2bVar, ly0Var22, b61Var2, (byte) 23));
            ly0Var22.setOnDismissListener(new jf8(ng9Var, (byte) 10));
            ly0Var22.F();
            ly0Var22.show();
        }
    }

    public final void Y(final u87 u87Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final qic qicVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final stb F = F();
            if (context == null) {
                return;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            if (u87Var != null) {
                TLRPC.Message message = u87Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? u87.B0(message) : vh3.n(peer);
                if (j < 0 && u87Var.a1() > 0 && (X1 = ah7.s1(this.a).X1(Long.valueOf(u87Var.a1()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = mhc.r(ah7.s1(i2).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-j3));
                str = M0 == null ? "" : M0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tL_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: o1b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final c3b c3bVar = c3b.this;
                    final qic qicVar2 = qicVar;
                    final u87 u87Var2 = u87Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final stb stbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    pl.e3(new Runnable() { // from class: r1b
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            u87 u87Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            w56 w56Var;
                            TLRPC.Message message2;
                            c3b c3bVar2 = c3b.this;
                            TLObject tLObject2 = tLObject;
                            qic qicVar3 = qicVar2;
                            u87 u87Var4 = u87Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            stb stbVar2 = stbVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e Q = LaunchActivity.Q();
                            c41 Y = (Q == null || Q.visibleDialog != null) ? c41.Y() : c41.b0(Q);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    u87Var3 = u87Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!ah7.s1(c3bVar2.a).j5()) {
                                            qicVar3.a(Boolean.FALSE);
                                            c3b.d0(context3, stbVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            v4b v4bVar = new v4b(context3, stbVar2, j6, 0, str6, new d7a((Object) c3bVar2, (Object) zArr, (Object) u87Var4, (Object) inputInvoice3, (Object) tL_payments_paymentFormStars3, (Object) qicVar3, (byte) 7), j7);
                                            v4bVar.setOnDismissListener(new sy0(qicVar3, zArr));
                                            v4bVar.show();
                                            return;
                                        }
                                    }
                                    u87Var3 = u87Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                        JSONObject u = vx0.u(stbVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                            tL_payments_getPaymentForm.flags |= 1;
                                        }
                                        tL_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(c3bVar2.a).sendRequest(tL_payments_getPaymentForm, new go0((Object) c3bVar2, (Object) u87Var3, (Object) inputInvoice3, (Object) qicVar3, (Object) Y, (byte) 18));
                                        return;
                                    }
                                }
                                qicVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (u87Var3 != null) {
                                    TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                                    tL_messages_getExtendedMedia.peer = ah7.s1(c3bVar2.a).j1(j7);
                                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(u87Var3.f1()));
                                    ConnectionsManager.getInstance(c3bVar2.a).sendRequest(tL_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            qicVar3.a(Boolean.TRUE);
                            Utilities.d.b(new y1b(c3bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (u87Var4 != null && (message2 = u87Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = a10.e(context3, R.drawable.star_small_inner);
                                String M02 = qf6.M0(2131744729, null);
                                SpannableStringBuilder U2 = pl.U2(qf6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                r31 r31Var = new r31(Y.X(), Y.c);
                                r31Var.a.setImageDrawable(e);
                                r31Var.b.setText(M02);
                                r31Var.c.setText(U2);
                                Y.b(r31Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, qf6.M0(2131744693, null), pl.U2(qf6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null && (w56Var = launchActivity.w0) != null) {
                                        w56Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        c3bVar2.Q(true);
                                    }
                                    if (u87Var4 == null) {
                                        TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia2 = new TLRPC.TL_messages_getExtendedMedia();
                                        tL_messages_getExtendedMedia2.peer = ah7.s1(c3bVar2.a).j1(j7);
                                        tL_messages_getExtendedMedia2.id.add(Integer.valueOf(u87Var4.f1()));
                                        ConnectionsManager.getInstance(c3bVar2.a).sendRequest(tL_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, qf6.M0(2131744795, null), pl.U2(qf6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                w56Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            c3bVar2.Q(true);
                            if (u87Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, jic jicVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        stb F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new sd7(this, jicVar, j, str2, context, F, chatInvite, str));
        }
    }

    public final boolean a(TLObject tLObject, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null || arrayList.isEmpty() || l(tLObject) <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int f1 = ((u87) obj).f1();
            hashSet.add(Integer.valueOf(f1));
            if (this.Q.remove(Integer.valueOf(f1))) {
                this.R.put(Integer.valueOf(f1), new jya((Object) this, (Object) hashSet, runnable, (byte) 6));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        q4c q4cVar = ah7.s1(i).j4;
        TLRPC.TL_forumTopic f = q4cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            bm6 bm6Var = q4cVar.a;
            if (((ArrayList) bm6Var.f(j)) != null) {
                q4cVar.getMessagesStorage().E1(q4cVar.getConnectionsManager().getCurrentTime(), -j, (List) bm6Var.f(j), true);
            }
            es7.f(i).k(es7.P3, Long.valueOf(j2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c6, code lost:
    
        if (r10.a == r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0072, code lost:
    
        if (r0.intValue() >= 3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0078, code lost:
    
        if (r1 >= 100) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(u87 u87Var) {
        boolean z;
        v84 v84Var;
        e S2;
        x2b x2bVar;
        TLRPC.Message message = u87Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || u87.d3(message)) {
                return;
            }
            x2b x2bVar2 = this.N;
            if (x2bVar2 == null || x2bVar2.g <= 0 || !x2bVar2.m || x2bVar2.n || x2bVar2.o) {
                if (!rj.a0(this.a, u87.B0(u87Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(u87.B0(u87Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(u87.B0(u87Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int f1 = u87Var.f1();
                if (z) {
                    this.Q.add(Integer.valueOf(f1));
                }
                long B0 = u87.B0(u87Var.k);
                sa saVar = new sa((byte) 7, this, z);
                v84Var = new v84((Object) this, z, f1, (byte) 5);
                S2 = LaunchActivity.S();
                x2bVar = this.N;
                if (x2bVar != null && (x2bVar.o || x2bVar.n)) {
                    this.N = null;
                    x2bVar = null;
                }
                if (x2bVar != null) {
                    if (S2 != null && !S2.isRemovingFromStack()) {
                        x2b x2bVar3 = this.N;
                        if (x2bVar3.b == B0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                }
                if (S2 != null || S2.isRemovingFromStack()) {
                    v84Var.run();
                }
                x2b x2bVar4 = this.N;
                if (x2bVar4 == null) {
                    x2bVar4 = new x2b(S2, B0);
                    this.N = x2bVar4;
                }
                s31 s31Var = x2bVar4.e;
                o31 o31Var = x2bVar4.d;
                w2b w2bVar = x2bVar4.p;
                if (x2bVar4.n || x2bVar4.o) {
                    v84Var.run();
                    return;
                }
                x2bVar4.g++;
                x2bVar4.k.add(u87Var);
                x2bVar4.h += j;
                x2bVar4.i = saVar;
                x2bVar4.j.add(v84Var);
                if (x2bVar4.m && !z) {
                    x2bVar4.m = false;
                    pl.r(w2bVar);
                    u31 u31Var = x2bVar4.c;
                    u31Var.j = 5000;
                    u31Var.i(true);
                    if (System.currentTimeMillis() - x2bVar4.l > 500) {
                        s31Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        s31Var.setAlpha(0.0f);
                        s31Var.setVisibility(8);
                    }
                }
                b3b b3bVar = x2bVar4.f;
                if (b3bVar != null && x2bVar4.m) {
                    b3bVar.b = 3000L;
                    pl.r(w2bVar);
                    pl.f3(w2bVar, 3000L);
                }
                vn vnVar = o31Var.b;
                int i = x2bVar4.g;
                vnVar.setText(i == 1 ? qf6.M0(2131747417, null) : qf6.G(i, "PaidMessageSentTitle", new Object[0]));
                o31Var.c.setText(pl.U2(qf6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) x2bVar4.h))));
                o31Var.a.d();
                return;
            }
            z = true;
            int f12 = u87Var.f1();
            if (z) {
            }
            long B02 = u87.B0(u87Var.k);
            sa saVar2 = new sa((byte) 7, this, z);
            v84Var = new v84((Object) this, z, f12, (byte) 5);
            S2 = LaunchActivity.S();
            x2bVar = this.N;
            if (x2bVar != null) {
                this.N = null;
                x2bVar = null;
            }
            if (x2bVar != null) {
            }
            if (S2 != null) {
            }
            v84Var.run();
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
            ((t2b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            s2b s2bVar = (s2b) longSparseArray2.valueAt(i);
            t2b t2bVar = s2bVar.g;
            if (t2bVar != null) {
                t2bVar.p(tL_starGiftUnique);
            }
            Iterator it = s2bVar.h.values().iterator();
            while (it.hasNext()) {
                ((t2b) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a3b c0(final u87 u87Var, final cw1 cw1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        v2b b = v2b.b(u87Var);
        int i = this.a;
        c3b v = v(i, false);
        Context q = q(cw1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = cw1Var.a();
            if (a >= 0) {
                str = mhc.l(cw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = cw1Var.getMessagesController().M0(Long.valueOf(-a));
                if (M0 != null) {
                    str = M0.title;
                }
            }
            final byte b2 = 0;
            new v4b(q, cw1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: j2b
                public final /* synthetic */ c3b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(u87Var, cw1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(u87Var, cw1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        a3b a3bVar = this.B;
        if (a3bVar == null || !a3bVar.a.equals(b)) {
            a3b a3bVar2 = this.B;
            if (a3bVar2 != null) {
                a3bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            a3b a3bVar3 = new a3b(this, b, u87Var, cw1Var, z);
            this.B = a3bVar3;
            a3bVar3.n = l;
        }
        if (this.B.h + j > ah7.s1(i).n4.I2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new a3b(this, b, u87Var, cw1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = cw1Var.a();
            if (a2 >= 0) {
                str2 = mhc.l(cw1Var.getMessagesController().X1(Long.valueOf(a2)));
            } else {
                TLRPC.Chat M02 = cw1Var.getMessagesController().M0(Long.valueOf(-a2));
                str2 = M02 != null ? M02.title : "";
            }
            final byte b3 = 1;
            new v4b(q, cw1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: j2b
                public final /* synthetic */ c3b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(u87Var, cw1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(u87Var, cw1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        a3b a3bVar4 = this.B;
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = u87Var.k;
                message2.reactions.reactions_as_tags = u87.B0(message2) == ygc.h(u87Var.K1).e();
                u87Var.k.reactions.can_see_list = u87Var.p3() || u87Var.q3();
            }
            for (int i2 = 0; i2 < u87Var.k.reactions.results.size(); i2++) {
                if (!(u87Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            y2b y2bVar = a3bVar4.p;
            c3b c3bVar = a3bVar4.q;
            int i3 = c3bVar.a;
            o31 o31Var = a3bVar4.e;
            u87 u87Var2 = a3bVar4.b;
            if (!a3bVar4.i || a3bVar4.j) {
                boolean z4 = e21.a;
            } else {
                a3bVar4.h += j;
                System.currentTimeMillis();
                o31Var.c.a();
                o31Var.c.c(pl.U2(qf6.G((int) a3bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (a3bVar4.m) {
                    a3bVar4.f.b = 5000L;
                    pl.r(y2bVar);
                    pl.f3(y2bVar, 5000L);
                }
                int i4 = es7.o1;
                if (z3) {
                    a3bVar4.l = true;
                    u87Var2.f((int) j, a3bVar4.c(), true);
                    c3bVar.g += j;
                    es7.f(i3).k(i4, Long.valueOf(u87.B0(u87Var2.k)), Integer.valueOf(u87Var2.f1()), u87Var2.k.reactions);
                    es7.f(i3).k(es7.z3, new Object[0]);
                } else {
                    a3bVar4.l = false;
                    TLRPC.Message message3 = u87Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = u87Var2.k;
                        message4.reactions.reactions_as_tags = u87.B0(message4) == ygc.h(u87Var2.K1).e();
                        u87Var2.k.reactions.can_see_list = u87Var2.p3() || u87Var2.q3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < u87Var2.k.reactions.results.size(); i5++) {
                        if (u87Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = u87Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        u87Var2.k.reactions.results.add(0, tL_reactionCount);
                        a3bVar4.k--;
                    }
                    es7.f(i3).k(i4, Long.valueOf(u87.B0(u87Var2.k)), Integer.valueOf(u87Var2.f1()), u87Var2.k.reactions);
                    a3bVar4.k += j;
                }
                o31Var.b.setText(a3bVar4.d());
            }
            a3b a3bVar5 = this.B;
            a3bVar5.n = l;
            return a3bVar5;
        }
        if (!z) {
            z3 = false;
            y2b y2bVar2 = a3bVar4.p;
            c3b c3bVar2 = a3bVar4.q;
            int i32 = c3bVar2.a;
            o31 o31Var2 = a3bVar4.e;
            u87 u87Var22 = a3bVar4.b;
            if (a3bVar4.i) {
            }
            boolean z42 = e21.a;
            a3b a3bVar52 = this.B;
            a3bVar52.n = l;
            return a3bVar52;
        }
        z3 = true;
        y2b y2bVar22 = a3bVar4.p;
        c3b c3bVar22 = a3bVar4.q;
        int i322 = c3bVar22.a;
        o31 o31Var22 = a3bVar4.e;
        u87 u87Var222 = a3bVar4.b;
        if (a3bVar4.i) {
        }
        boolean z422 = e21.a;
        a3b a3bVar522 = this.B;
        a3bVar522.n = l;
        return a3bVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, jic jicVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!ah7.s1(i).j5()) {
            e Q = LaunchActivity.Q();
            if (Q == null || Q.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            }
        }
        boolean z = ah7.s1(this.a).n4.u0.f && inputPeer != null;
        if ((!e21.b() && bj0.h().j()) || z) {
            if (!bj0.h().j()) {
                jicVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            j5 j5Var = new j5();
            j5Var.b = "inapp";
            j5Var.a = tL_starsTopupOption.store_product;
            u59 a = j5Var.a();
            ve4.b("StarsController.buy starts queryProductDetails");
            bj0.h().o(Arrays.asList(a), new bu((Object) jicVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
            return;
        }
        TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
        tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
        tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
        tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
        tL_inputStorePaymentStarsTopup2.spend_purpose_peer = inputPeer;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup2;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = vx0.u(F(), false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new ts8(this, jicVar, tL_inputInvoiceStars, (byte) 18));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final jic jicVar) {
        int i;
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final stb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new ce7((Object) this, (Object) jicVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = vh3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = ah7.s1(this.a).o1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = vx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: p1b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final c3b c3bVar = c3b.this;
                    final jic jicVar2 = jicVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final stb stbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    pl.e3(new Runnable() { // from class: t1b
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final jic jicVar3 = jicVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                c3b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                jicVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject4;
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                                i2++;
                                j3 += tL_labeledPrice.amount;
                            }
                            final c3b c3bVar2 = c3b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c3bVar2.a);
                            final Context context4 = context3;
                            final stb stbVar2 = stbVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: a2b
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final c3b c3bVar3 = c3b.this;
                                    final jic jicVar4 = jicVar3;
                                    final Context context5 = context4;
                                    final stb stbVar3 = stbVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    pl.e3(new Runnable() { // from class: f2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            w56 w56Var;
                                            int i3;
                                            c3b c3bVar4 = c3b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            jic jicVar5 = jicVar4;
                                            Context context6 = context5;
                                            stb stbVar4 = stbVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            c41 Y = (Q == null || Q.visibleDialog != null) ? c41.Y() : c41.b0(Q);
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ah7.s1(c3bVar4.a).j5()) {
                                                            jicVar5.a(Boolean.FALSE, null);
                                                            c3b.d0(context6, stbVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            v4b v4bVar = new v4b(context6, stbVar4, j7, 6, str4, new pn1((Object) c3bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) jicVar5, (byte) 5), 0L);
                                                            v4bVar.setOnDismissListener(new z1b((byte) 1, jicVar5, zArr));
                                                            v4bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        jicVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                jicVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new y1b(c3bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            c3bVar4.Q(true);
                                            jicVar5.a(Boolean.TRUE, null);
                                            mk0 b = ok0.a(c3bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ah7.s1(c3bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            ah7.s1(c3bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity == null || (w56Var = launchActivity.w0) == null) {
                                                return;
                                            }
                                            w56Var.c(true);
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
        u87 u87Var = (u87) list.get(0);
        long B0 = u87.B0(u87Var.k);
        int i = this.a;
        if (B0 >= 0) {
            ah7.s1(i).f3(ah7.s1(i).X1(Long.valueOf(B0)), 0, true, null);
        } else {
            ah7.s1(i).e3(0, -B0, true);
        }
        c41.b0(LaunchActivity.S()).Q(R.raw.error, 36, f5b.T0(TextUtils.concat(qf6.G((int) u87Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", qf6.G((int) u87Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final jic jicVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final stb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new rt0(this, jicVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = vh3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ah7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = vx0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
        tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
        tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: x1b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final c3b c3bVar = c3b.this;
                final jic jicVar2 = jicVar;
                final Context context3 = context2;
                final stb stbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                pl.e3(new Runnable() { // from class: c2b
                    @Override // java.lang.Runnable
                    public final void run() {
                        w56 w56Var;
                        final c3b c3bVar2 = c3b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final jic jicVar3 = jicVar2;
                        Context context4 = context3;
                        stb stbVar2 = stbVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        c41 Y = (Q == null || Q.visibleDialog != null) ? c41.Y() : c41.b0(Q);
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!ah7.s1(c3bVar2.a).j5()) {
                                        jicVar3.a(Boolean.FALSE, null);
                                        c3b.d0(context4, stbVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        v4b v4bVar = new v4b(context4, stbVar2, j6, 6, str2, new Runnable() { // from class: h2b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                c3b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, jicVar3);
                                            }
                                        }, 0L);
                                        v4bVar.setOnDismissListener(new z1b((byte) 2, jicVar3, zArr));
                                        v4bVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    jicVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            jicVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new y1b(c3bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        c3bVar2.D = false;
                        c3bVar2.E = true;
                        c3bVar2.G = 0L;
                        c3bVar2.U();
                        c3bVar2.M(j7);
                        c3bVar2.Q(true);
                        jicVar3.a(Boolean.TRUE, null);
                        mk0 b = ok0.a(c3bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            ah7.s1(c3bVar2.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        ah7.s1(c3bVar2.a).a4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || (w56Var = launchActivity.w0) == null) {
                            return;
                        }
                        w56Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new j69((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final aaa aaaVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final stb F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: i1b
                @Override // java.lang.Runnable
                public final void run() {
                    c3b c3bVar = c3b.this;
                    boolean z3 = c3bVar.e;
                    aaa aaaVar2 = aaaVar;
                    if (z3) {
                        c3bVar.g(starGift, z, z2, j, tL_textWithEntities, aaaVar2);
                    } else {
                        c3b.c("NO_BALANCE");
                        aaaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = vh3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = ah7.s1(this.a).j1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = vx0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: j1b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final c3b c3bVar = c3b.this;
                final aaa aaaVar2 = aaaVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final stb stbVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                pl.e3(new Runnable() { // from class: w1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final aaa aaaVar3 = aaaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            c3b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            aaaVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject2;
                        TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                        tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
                        tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGift2;
                        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                            i++;
                            j3 += tL_labeledPrice.amount;
                        }
                        final c3b c3bVar2 = c3b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c3bVar2.a);
                        final Context context4 = context3;
                        final stb stbVar2 = stbVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: b2b
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final c3b c3bVar3 = c3b.this;
                                final aaa aaaVar4 = aaaVar3;
                                final Context context5 = context4;
                                final stb stbVar3 = stbVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                pl.e3(new Runnable() { // from class: n1b
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        w56 w56Var;
                                        ?? r10;
                                        c3b c3bVar4 = c3b.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        aaa aaaVar5 = aaaVar4;
                                        Context context6 = context5;
                                        stb stbVar4 = stbVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e Q = LaunchActivity.Q();
                                        c41 Y = (Q == null || Q.visibleDialog != null) ? c41.Y() : c41.b0(Q);
                                        if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!ah7.s1(c3bVar4.a).j5()) {
                                                        aaaVar5.a(Boolean.FALSE, null);
                                                        c3b.d0(context6, stbVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        v4b v4bVar = new v4b(context6, stbVar4, j7, 6, str5, new d2b(c3bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, aaaVar5), 0L);
                                                        v4bVar.setOnDismissListener(new pf(aaaVar5, zArr, (byte) 16));
                                                        v4bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    aaaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    aaaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            aaaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new y1b(c3bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        c3bVar4.D = false;
                                        c3bVar4.E = true;
                                        c3bVar4.G = 0L;
                                        c3bVar4.U();
                                        c3bVar4.M(j8);
                                        c3bVar4.Q(true);
                                        aaaVar5.a(Boolean.TRUE, null);
                                        mk0 b = ok0.a(c3bVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            ah7.s1(c3bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = pl.U2(qf6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull N0 = ah7.s1(c3bVar4.a).N0(j9);
                                            if (N0 != null) {
                                                N0.stargifts_count++;
                                                N0.flags2 |= 262144;
                                                ah7.s1(c3bVar4.a).c4(N0);
                                            }
                                            if (Q instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) Q;
                                                if (profileActivity.a() == j8) {
                                                    qw8 qw8Var = profileActivity.O;
                                                    if (qw8Var != null) {
                                                        qw8Var.S1(true);
                                                        profileActivity.O.j1(14);
                                                        r10 = 0;
                                                        profileActivity.k3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    c41 b0 = c41.b0(Q);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = qf6.M0(2131744750, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = pl.U2(qf6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new ce7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            Q.presentFragment(profileActivity2);
                                        } else if ((Q instanceof cw1) && ((cw1) Q).a() == j8) {
                                            c41 b02 = c41.b0(Q);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = qf6.M0(2131744750, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = pl.U2(qf6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            es7 f = es7.f(c3bVar4.a);
                                            int i3 = es7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            es7.f(c3bVar4.a).k(es7.t, Long.valueOf(j8), bool);
                                            cw1 ga = cw1.ga(j8);
                                            ga.whenFullyVisible(new j69((Object) ga, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            Q.presentFragment(ga);
                                        }
                                        ah7.s1(c3bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || (w56Var = launchActivity.w0) == null) {
                                            return;
                                        }
                                        w56Var.c(true);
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
            new v4b(launchActivity, null, j, 4, str, new sc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        u31 K = c41.b0(S2).K(R.raw.stars_topup, qf6.M0(2131744605, null), qf6.M0(2131744604, null), new hya((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = ah7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = ah7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() { // from class: g2b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                pl.e3(new ei7(c3b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, jic jicVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        stb F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = ygc.t0;
            byte b = 0;
            boolean[] zArr = {false};
            o2b o2bVar = new o2b(this, j, i, zArr, jicVar, context2, F, chatInvite, str);
            p2b p2bVar = new p2b(this, zArr, jicVar);
            ly0 g = ep9.g(1, F, context2, false);
            LinearLayout i2 = ep9.i(context2, 1);
            i2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new m4b(context2, 40, 0), sye.c(-1.0f, -1));
            bf0 bf0Var = new bf0(context2);
            bf0Var.setRoundRadius(pl.M(80.0f));
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            pc0Var.A = true;
            pc0Var.n = (byte) 0;
            pc0Var.m = false;
            pc0.a(str2, null, null, pc0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                bf0Var.n(er5.i(qe4.x(photo.sizes, pl.M(80.0f), false, null, false), chatInvite.photo), "80_80", pc0Var, chatInvite);
            } else {
                bf0Var.setImageDrawable(pc0Var);
            }
            frameLayout.addView(bf0Var, sye.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i3 = wtb.h5;
            uub.x(frameLayout, drawable, i3, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, sye.e(26, 26, 17));
            imageView.setTranslationX(pl.M(26.0f));
            imageView.setTranslationY(pl.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, sye.e(26, 26, 17));
            imageView2.setTranslationX(pl.M(26.0f));
            imageView2.setTranslationY(pl.M(26.0f));
            u4b u4bVar = new u4b(i, F, context2);
            d5f.a(u4bVar);
            u4bVar.setOnClickListener(new b4b(u4bVar, b));
            frameLayout.addView(u4bVar, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            i2.addView(frameLayout, sye.r(-1, es7.B1, 7));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(pl.o());
            int i4 = wtb.j5;
            op8.x(textView, i4, F, null, 2131744653);
            textView.setGravity(17);
            TextView m = op8.m(i2, textView, sye.t(-2, -2, 1, 0, 8, 0, 0), context2);
            m.setTextSize(1, 14.0f);
            uub.X(m, i4, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i5 = tL_starsSubscriptionPricing.period;
            if (i5 == 2592000) {
                m.setText(pl.U2(qf6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                m.setText(pl.U2(qf6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i5 == 300 ? "5 minutes" : "a minute")));
            }
            m.setMaxWidth(gk5.a(m.getText(), m.getPaint()));
            m.setGravity(17);
            i2.addView(m, sye.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView2 = new TextView(context2);
                textView2.setTextSize(1, 14.0f);
                uub.X(textView2, i4, F);
                textView2.setText(tx3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setGravity(17);
                i2.addView(textView2, sye.t(-2, -2, 1, 0, 6, 0, 22));
            }
            b61 b61Var = new b61(F, context2, true);
            b61Var.i(qf6.M0(2131744662, null), false, true);
            i2.addView(b61Var, sye.o(-1, 48));
            oa6 oa6Var = new oa6(context2, F);
            oa6Var.setText(pl.P2(qf6.M0(2131744661, null), -1, 0, new zg1(context2, (byte) 19), null));
            oa6Var.setGravity(17);
            oa6Var.setTextSize(1, 13.0f);
            uub.X(oa6Var, wtb.B6, F);
            uub.G(oa6Var, wtb.Xc, F);
            i2.addView(oa6Var, sye.t(-1, -2, 49, 14, 14, 14, 6));
            g.N = i2;
            b61Var.setOnClickListener(new vz4(o2bVar, g, b61Var, (byte) 22));
            g.setOnDismissListener(new jf8(p2bVar, (byte) 9));
            g.I(i3);
            e S2 = LaunchActivity.S();
            if (!pl.Q1() && S2 != null && !pl.u1(S2)) {
                g.U(S2);
            }
            g.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = es7.z3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            es7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            es7.f(i2).k(i, new Object[0]);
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
            t2b t2bVar = (t2b) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < t2bVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) t2bVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final u87 u87Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (u87Var == null) {
            runnable.run();
            return;
        }
        final long B0 = u87.B0(u87Var.k);
        final int f1 = u87Var.f1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) u87Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = ah7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = u87Var.k.date;
        tL_messages_editMessage.id = f1;
        tL_messages_editMessage.flags = i2 | 49152;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        int i3 = 0;
        while (i3 < tL_messageMediaPaidMedia2.extended_media.size()) {
            TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia2.extended_media.get(i3);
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
            i3++;
            tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
        }
        tL_messages_editMessage.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: i2b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                pl.e3(new gh7(c3b.this, tLObject, runnable, tL_error, z, B0, f1, u87Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            TL_stars.TL_payments_getStarsStatus tL_payments_getStarsStatus = new TL_stars.TL_payments_getStarsStatus();
            tL_payments_getStarsStatus.ton = this.b;
            tL_payments_getStarsStatus.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new zxa(this, runnable, (byte) 2));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        wj n = wj.n(this.f);
        return wj.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final wj p() {
        wj m = wj.m(m());
        if (m == null) {
            return wj.j(0L, this.b ? xj.b : xj.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new e2b(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new e2b(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new e2b(this, (byte) 1));
        return this.j;
    }

    public final long x(u87 u87Var) {
        Long l;
        a3b a3bVar = this.B;
        if (a3bVar != null && a3bVar.a.equals(v2b.b(u87Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long A1 = u87Var == null ? null : u87Var.A1();
        if (A1 != null) {
            return A1.longValue();
        }
        Long x1 = ah7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(v2b v2bVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        a3b a3bVar = this.B;
        if (a3bVar != null && a3bVar.a.equals(v2bVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(vh3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = ah7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, qic qicVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = ah7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = ah7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new wh1(qicVar, (byte) 2));
    }
}
