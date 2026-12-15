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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a7b {
    public static volatile a7b[][] S = (a7b[][]) Array.newInstance((Class<?>) a7b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public y6b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public v6b N;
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

    public a7b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static rxb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static a7b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, ik ikVar) {
        return ikVar == null || u(i, ikVar.a).p().b >= ikVar.b;
    }

    public static void c(String str) {
        e Q = LaunchActivity.Q();
        ((Q == null || Q.visibleDialog != null) ? m41.Y() : m41.b0(Q)).Q(R.raw.error, 36, m41.W(str)).j();
    }

    public static void d0(Context context, rxb rxbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        String M0 = fi6.M0(2131744620, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131744621, null);
        o40.v(null, 2131747473, alertDialog$Builder, null);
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
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.I1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static a7b t(int i) {
        return v(i, false);
    }

    public static a7b u(int i, jk jkVar) {
        return v(i, jkVar == jk.b);
    }

    public static a7b v(int i, boolean z) {
        a7b a7bVar;
        a7b a7bVar2 = S[z ? 1 : 0][i];
        if (a7bVar2 != null) {
            return a7bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            a7bVar = S[z ? 1 : 0][i];
            if (a7bVar == null) {
                a7b[] a7bVarArr = S[z ? 1 : 0];
                a7b a7bVar3 = new a7b(i, z);
                a7bVarArr[i] = a7bVar3;
                a7bVar = a7bVar3;
            }
        }
        return a7bVar;
    }

    public final long A(int i, long j) {
        y6b y6bVar = this.B;
        if (y6bVar == null) {
            return 0L;
        }
        t6b t6bVar = y6bVar.a;
        if (t6bVar.a == j && t6bVar.b == i && y6bVar.l) {
            return y6bVar.h;
        }
        return 0L;
    }

    public final long B(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || xa7Var.m3()) && xa7Var.k.fwd_from != null) ? A(xa7Var.k.fwd_from.saved_from_msg_id, xa7Var.a1()) : A(xa7Var.f1(), xa7.B0(xa7Var.k));
    }

    public final q6b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        q6b q6bVar = (q6b) longSparseArray.get(j);
        if (q6bVar != null || !z) {
            return q6bVar;
        }
        q6b q6bVar2 = new q6b(this.a, j);
        longSparseArray.put(j, q6bVar2);
        return q6bVar2;
    }

    public final r6b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        r6b r6bVar = (r6b) longSparseArray.get(j);
        if (r6bVar != null || !z) {
            return r6bVar;
        }
        r6b r6bVar2 = new r6b(this.a, j, true);
        longSparseArray.put(j, r6bVar2);
        return r6bVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, qmc qmcVar) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        rxb F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new du0((Object) this, (Object) qmcVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ij7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = fy0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new q2b(this, qmcVar, (byte) 2));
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

    public final void H(long j, qmc qmcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            qmcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new af7((Object) this, j, (Object) qmcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, qmc qmcVar) {
        de deVar = new de(3, null, a.b);
        deVar.r(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new jv0((Object) this, (Object) deVar, (Object) inputSavedStarGift, (Object) qmcVar, (byte) 23));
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
        r6b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        q6b q6bVar = (q6b) this.K.get(j);
        if (q6bVar != null) {
            q6bVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            r6b D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            q6b q6bVar = (q6b) this.K.get(j);
            if (q6bVar != null) {
                q6bVar.g();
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
            if (((r6b) longSparseArray.valueAt(i)).j(str)) {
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
            q6b q6bVar = (q6b) longSparseArray2.valueAt(i2);
            r6b r6bVar = q6bVar.g;
            boolean z = r6bVar != null && r6bVar.j(str);
            Iterator it = q6bVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((r6b) it.next()).j(str);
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
        ij7.s1(i).k4(arrayList2, true);
        ij7.s1(i).d4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new hn((byte) 14)), new hn((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new hn((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        ov7.f(i).k(ov7.I3, new Object[0]);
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
                wl7 a0 = wl7.a0(i);
                a0.a.b(new ik7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        ij7.s1(i).k4(tL_starGifts.users, false);
        ij7.s1(i).d4(tL_starGifts.chats, false);
        wl7.a0(i).p1(tL_starGifts.users, tL_starGifts.chats, true, true);
        arrayList.clear();
        arrayList.addAll(tL_starGifts.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new hn((byte) 17)), new hn((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new hn((byte) 19)));
        this.F = tL_starGifts.hash;
        this.G = System.currentTimeMillis();
        ov7.f(i).k(ov7.I3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        wl7 a02 = wl7.a0(i);
        a02.a.b(new ik7(a02, arrayList4, i3, j));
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
                kq9 kq9Var = new kq9(this, (byte) 11);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new rv9(kq9Var, (byte) 4));
                return;
            }
            jpa jpaVar = new jpa(this, (byte) 7);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            wl7 a0 = wl7.a0(i);
            a0.a.b(new y88((Object) a0, (Object) arrayList3, (Object) arrayList2, (Object) arrayList, (Object) jpaVar, (byte) 29));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new d6b(this, (byte) 0));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new o32(this, i, (byte) 6));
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
    public final void X(xa7 xa7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, qmc qmcVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        vy0 vy0Var;
        zj9 zj9Var;
        l6b l6bVar;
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
        m8b m8bVar;
        ViewGroup viewGroup4;
        qt5 qt5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        ij7.s1(this.a).k4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        rxb F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new m6a((Object) this, (Object) runnable, (Object) xa7Var, (Object) inputInvoice, (Object) tL_payments_paymentFormStars, (Object) qmcVar, (byte) 9));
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
            if (xa7Var == null || xa7Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = xa7Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? xa7.B0(message3) : ri3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User X12 = ij7.s1(i8).X1(Long.valueOf(j4));
                String r = klc.r(X12);
                z2 = !klc.v(X12);
                str = r;
                z = false;
                j2 = j3;
            } else {
                ij7 s1 = ij7.s1(i8);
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
            l6b l6bVar2 = new l6b(this, j5, zArr, qmcVar, context2, F, z2, str, xa7Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            zj9 zj9Var2 = new zj9(this, zArr, qmcVar);
            vy0 g = ms9.g(1, F, context2, false);
            TLRPC.User X13 = ij7.s1(i10).X1(Long.valueOf(j4));
            LinearLayout i11 = ms9.i(context2, 1);
            i11.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new l8b(context2, 40, 0), x2f.c(-1.0f, -1));
            if (xa7Var == null || (message2 = xa7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                vy0Var = g;
                zj9Var = zj9Var2;
                l6bVar = l6bVar2;
                xa7Var2 = xa7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    mf0 mf0Var = new mf0(context2);
                    mf0Var.setRoundRadius(bm.M(18.0f));
                    mf0Var.q(qt5.p(b8d.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(mf0Var, x2f.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, x2f.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(bm.q1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(g9b.V0("XTR ".concat(fi6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(bm.M(5.33f), 0, bm.M(5.33f), 0);
                    textView.setBackground(vxb.Y(bm.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = bm.M(20.0f);
                    int i12 = vxb.b5;
                    ShapeDrawable Y = vxb.Y(M, vxb.u0(i12, F));
                    tyb M2 = xyb.M(i12);
                    frameLayout3.setBackground(Y);
                    xyb.j(frameLayout3, Y, M2, null, F);
                    frameLayout3.setPadding(bm.M(1.33f), bm.M(1.33f), bm.M(1.33f), bm.M(1.33f));
                    frameLayout3.addView(textView, x2f.r(-2, 16, ov7.D1));
                    frameLayout2.addView(frameLayout3, x2f.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    t8b t8bVar = new t8b(i10, F, context2);
                    h9f.a(t8bVar);
                    t8bVar.setOnClickListener(new z7b(t8bVar, r2));
                    viewGroup.addView(t8bVar, x2f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    i11.addView(viewGroup, x2f.r(-1, ov7.B1, 7));
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(r2, f);
                    textView2.setTypeface(bm.o());
                    int i13 = vxb.d5;
                    xyb.X(textView2, i13, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = fi6.M0(2131744675, null);
                        }
                        textView2.setText(oy3.m(M0, textView2.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        textView2.setText(oy3.m(webDocument != null ? str4 : fi6.M0(2131744682, null), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    ov7.i(textView2);
                    textView2.setGravity(17);
                    i11.addView(textView2, x2f.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout i14 = ms9.i(context2, 0);
                        int M3 = bm.M(28.0f);
                        int i15 = vxb.U6;
                        Drawable Y2 = vxb.Y(M3, vxb.u0(i15, F));
                        tyb M4 = xyb.M(i15);
                        i14.setBackground(Y2);
                        xyb.j(i14, Y2, M4, null, F);
                        mf0 mf0Var2 = new mf0(context2);
                        mf0Var2.setRoundRadius(bm.M(14.0f));
                        ad0 ad0Var = new ad0((rxb) null);
                        ad0Var.q(X13);
                        mf0Var2.g(X13, ad0Var);
                        i14.addView(mf0Var2, x2f.o(28, 28));
                        TextView textView3 = new TextView(context2);
                        textView3.setTextSize(r2, 13.0f);
                        xyb.X(textView3, vxb.A6, F);
                        textView3.setText(klc.r(X13));
                        i14.addView(textView3, x2f.t(-2, -2, 16, 6, 0, 10, 0));
                        i11.addView(i14, x2f.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView4 = new TextView(context2);
                    textView4.setTextSize(r2, 14.0f);
                    xyb.X(textView4, i13, F);
                    if (xa7Var2 == null && (message = xa7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long B0 = xa7.B0(message);
                        TLRPC.Message message4 = xa7Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            B0 = ri3.n(peer);
                        }
                        if (B0 < 0 && xa7Var2.a1() > 0 && (X1 = ij7.s1(i10).X1(Long.valueOf(xa7Var2.a1()))) != null && X1.bot) {
                            B0 = X1.id;
                        }
                        if (B0 >= 0) {
                            TLRPC.User X14 = ij7.s1(i10).X1(Long.valueOf(B0));
                            str2 = klc.r(X14);
                            if (X14 != null && X14.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7Var2.k.media;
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
                                        G4 = fi6.M0(2131744691, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = fi6.G(i16, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = fi6.G(i17, str3, objArr);
                                } else if (i16 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i18 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = fi6.M0(2131744690, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = fi6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = fi6.G(i18, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i19 = (int) j5;
                                    if (i16 == r2) {
                                        G = fi6.M0(2131744691, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = fi6.G(i16, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M03 = i3 == r2 ? fi6.M0(2131744690, null) : fi6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M03;
                                    objArr3[2] = str2;
                                    G2 = fi6.G(i19, str5, objArr3);
                                }
                                textView4.setText(bm.V2(G2));
                            }
                        } else {
                            TLRPC.Chat M04 = ij7.s1(i10).M0(Long.valueOf(-B0));
                            str2 = M04 != null ? M04.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7Var2.k.media;
                        i3 = 0;
                        int i162 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView4.setText(bm.V2(G2));
                    } else if (i <= 0) {
                        String r3 = klc.r(X13);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView4.setText(bm.V2(fi6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = klc.r(X13);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView4.setText(bm.V2(fi6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView4.setMaxWidth(sm5.a(textView4.getText(), textView4.getPaint()));
                    textView4.setGravity(17);
                    i11.addView(textView4, x2f.t(-2, -2, 1, 0, 6, 0, 18));
                    o61 o61Var = new o61(F, context2, r2);
                    if (i <= 0) {
                        o61Var.i(g9b.U0(bm.V2(fi6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        o61Var.i(g9b.U0(bm.V2(fi6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    i11.addView(o61Var, x2f.c(48.0f, -1));
                    dd6 dd6Var = new dd6(context2, F);
                    xyb.X(dd6Var, vxb.t6, F);
                    xyb.G(dd6Var, vxb.Rc, F);
                    dd6Var.setTextSize(r2, 14.0f);
                    dd6Var.setText(bm.Q2(fi6.M0(i <= 0 ? 2131744679 : 2131744686, null), -1, 0, new jh1(context2, (byte) 20), null));
                    dd6Var.setGravity(17);
                    i11.addView(dd6Var, x2f.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    vy0 vy0Var2 = vy0Var;
                    vy0Var2.N = i11;
                    o61Var.setOnClickListener(new rx4(l6bVar, vy0Var2, o61Var, (byte) 24));
                    vy0Var2.setOnDismissListener(new vi8(zj9Var, (byte) 10));
                    vy0Var2.G();
                    vy0Var2.show();
                }
                mf0 mf0Var3 = new mf0(context2);
                mf0Var3.setRoundRadius(bm.M(80.0f));
                ad0 ad0Var2 = new ad0((rxb) null);
                ad0Var2.q(X13);
                mf0Var3.g(X13, ad0Var2);
                viewGroup5.addView(mf0Var3, x2f.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                m8b m8bVar2 = new m8b(context2, context2);
                m8bVar2.setRoundRadius(bm.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) xa7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    vy0Var = g;
                    zj9Var = zj9Var2;
                    l6bVar = l6bVar2;
                    xa7Var2 = xa7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        qt5Var = qt5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, xa7Var.k);
                        m8bVar = m8bVar2;
                        zj9Var = zj9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                m8bVar = m8bVar2;
                                zj9Var = zj9Var2;
                                qt5Var = qt5.i(uf4.x(messageMedia.photo.sizes, bm.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                m8bVar = m8bVar2;
                                zj9Var = zj9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    qt5Var = qt5.c(uf4.x(messageMedia.document.thumbs, bm.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            m8bVar = m8bVar2;
                            zj9Var = zj9Var2;
                        }
                        viewGroup4 = frameLayout;
                        qt5Var = null;
                        vy0Var = g;
                        l6bVar = l6bVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        m8bVar2 = m8bVar;
                        m8bVar2.k(qt5Var, "80_80_b2", null, null, null, xa7Var);
                        xa7Var2 = xa7Var;
                    }
                    viewGroup4 = frameLayout;
                    vy0Var = g;
                    l6bVar = l6bVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    m8bVar2 = m8bVar;
                    m8bVar2.k(qt5Var, "80_80_b2", null, null, null, xa7Var);
                    xa7Var2 = xa7Var;
                }
                viewGroup3.addView(m8bVar2, x2f.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            t8b t8bVar2 = new t8b(i10, F, context2);
            h9f.a(t8bVar2);
            t8bVar2.setOnClickListener(new z7b(t8bVar2, r2));
            viewGroup.addView(t8bVar2, x2f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            i11.addView(viewGroup, x2f.r(-1, ov7.B1, 7));
            TextView textView22 = new TextView(context2);
            textView22.setTextSize(r2, f);
            textView22.setTypeface(bm.o());
            int i132 = vxb.d5;
            xyb.X(textView22, i132, F);
            if (i <= 0) {
            }
            ov7.i(textView22);
            textView22.setGravity(17);
            i11.addView(textView22, x2f.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView42 = new TextView(context2);
            textView42.setTextSize(r2, 14.0f);
            xyb.X(textView42, i132, F);
            if (xa7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView42.setMaxWidth(sm5.a(textView42.getText(), textView42.getPaint()));
            textView42.setGravity(17);
            i11.addView(textView42, x2f.t(-2, -2, 1, 0, 6, 0, 18));
            o61 o61Var2 = new o61(F, context2, r2);
            if (i <= 0) {
            }
            i11.addView(o61Var2, x2f.c(48.0f, -1));
            dd6 dd6Var2 = new dd6(context2, F);
            xyb.X(dd6Var2, vxb.t6, F);
            xyb.G(dd6Var2, vxb.Rc, F);
            dd6Var2.setTextSize(r2, 14.0f);
            dd6Var2.setText(bm.Q2(fi6.M0(i <= 0 ? 2131744679 : 2131744686, null), -1, 0, new jh1(context2, (byte) 20), null));
            dd6Var2.setGravity(17);
            i11.addView(dd6Var2, x2f.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            vy0 vy0Var22 = vy0Var;
            vy0Var22.N = i11;
            o61Var2.setOnClickListener(new rx4(l6bVar, vy0Var22, o61Var2, (byte) 24));
            vy0Var22.setOnDismissListener(new vi8(zj9Var, (byte) 10));
            vy0Var22.G();
            vy0Var22.show();
        }
    }

    public final void Y(final xa7 xa7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final qmc qmcVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final rxb F = F();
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
            if (xa7Var != null) {
                TLRPC.Message message = xa7Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? xa7.B0(message) : ri3.n(peer);
                if (j < 0 && xa7Var.a1() > 0 && (X1 = ij7.s1(this.a).X1(Long.valueOf(xa7Var.a1()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = klc.r(ij7.s1(i2).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-j3));
                str = M0 == null ? "" : M0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tL_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: n5b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final a7b a7bVar = a7b.this;
                    final qmc qmcVar2 = qmcVar;
                    final xa7 xa7Var2 = xa7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final rxb rxbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    bm.f3(new Runnable() { // from class: q5b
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
                            l86 l86Var;
                            TLRPC.Message message2;
                            a7b a7bVar2 = a7b.this;
                            TLObject tLObject2 = tLObject;
                            qmc qmcVar3 = qmcVar2;
                            xa7 xa7Var4 = xa7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            rxb rxbVar2 = rxbVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e Q = LaunchActivity.Q();
                            m41 Y = (Q == null || Q.visibleDialog != null) ? m41.Y() : m41.b0(Q);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    xa7Var3 = xa7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!ij7.s1(a7bVar2.a).j5()) {
                                            qmcVar3.a(Boolean.FALSE);
                                            a7b.d0(context3, rxbVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            v8b v8bVar = new v8b(context3, rxbVar2, j6, 0, str6, new m6a((Object) a7bVar2, (Object) zArr, (Object) xa7Var4, (Object) inputInvoice3, (Object) tL_payments_paymentFormStars3, (Object) qmcVar3, (byte) 8), j7);
                                            v8bVar.setOnDismissListener(new cz0(qmcVar3, zArr));
                                            v8bVar.show();
                                            return;
                                        }
                                    }
                                    xa7Var3 = xa7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                        JSONObject u = fy0.u(rxbVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                            tL_payments_getPaymentForm.flags |= 1;
                                        }
                                        tL_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(a7bVar2.a).sendRequest(tL_payments_getPaymentForm, new ro0((Object) a7bVar2, (Object) xa7Var3, (Object) inputInvoice3, (Object) qmcVar3, (Object) Y, (byte) 18));
                                        return;
                                    }
                                }
                                qmcVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (xa7Var3 != null) {
                                    TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                                    tL_messages_getExtendedMedia.peer = ij7.s1(a7bVar2.a).j1(j7);
                                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(xa7Var3.f1()));
                                    ConnectionsManager.getInstance(a7bVar2.a).sendRequest(tL_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            qmcVar3.a(Boolean.TRUE);
                            Utilities.d.b(new x5b(a7bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (xa7Var4 != null && (message2 = xa7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = o40.e(context3, R.drawable.star_small_inner);
                                String M02 = fi6.M0(2131744648, null);
                                SpannableStringBuilder V2 = bm.V2(fi6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                b41 b41Var = new b41(Y.X(), Y.c);
                                b41Var.a.setImageDrawable(e);
                                b41Var.b.setText(M02);
                                b41Var.c.setText(V2);
                                Y.b(b41Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, fi6.M0(2131744612, null), bm.V2(fi6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null && (l86Var = launchActivity.w0) != null) {
                                        l86Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        a7bVar2.Q(true);
                                    }
                                    if (xa7Var4 == null) {
                                        TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia2 = new TLRPC.TL_messages_getExtendedMedia();
                                        tL_messages_getExtendedMedia2.peer = ij7.s1(a7bVar2.a).j1(j7);
                                        tL_messages_getExtendedMedia2.id.add(Integer.valueOf(xa7Var4.f1()));
                                        ConnectionsManager.getInstance(a7bVar2.a).sendRequest(tL_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, fi6.M0(2131744714, null), bm.V2(fi6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.I1;
                            if (launchActivity != null) {
                                l86Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            a7bVar2.Q(true);
                            if (xa7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, jmc jmcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        rxb F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ag7(this, jmcVar, j, str2, context, F, chatInvite, str));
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
            int f1 = ((xa7) obj).f1();
            hashSet.add(Integer.valueOf(f1));
            if (this.Q.remove(Integer.valueOf(f1))) {
                this.R.put(Integer.valueOf(f1), new gza((Object) this, (Object) hashSet, (Object) runnable, (byte) 11));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        s8c s8cVar = ij7.s1(i).j4;
        TLRPC.TL_forumTopic f = s8cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            ro6 ro6Var = s8cVar.a;
            if (((ArrayList) ro6Var.f(j)) != null) {
                s8cVar.getMessagesStorage().F1(s8cVar.getConnectionsManager().getCurrentTime(), -j, (List) ro6Var.f(j), true);
            }
            ov7.f(i).k(ov7.R3, Long.valueOf(j2));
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
        p94 p94Var;
        e S2;
        v6b v6bVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = xa7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || xa7.e3(message)) {
                return;
            }
            v6b v6bVar2 = this.N;
            if (v6bVar2 == null || v6bVar2.g <= 0 || !v6bVar2.m || v6bVar2.n || v6bVar2.o) {
                if (!dk.a0(this.a, xa7.B0(xa7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(xa7.B0(xa7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(xa7.B0(xa7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int f1 = xa7Var.f1();
                if (z) {
                    this.Q.add(Integer.valueOf(f1));
                }
                long B0 = xa7.B0(xa7Var.k);
                va vaVar = new va((byte) 8, this, z);
                p94Var = new p94((Object) this, z, f1, (byte) 5);
                S2 = LaunchActivity.S();
                v6bVar = this.N;
                if (v6bVar != null && (v6bVar.o || v6bVar.n)) {
                    this.N = null;
                    v6bVar = null;
                }
                if (v6bVar == null) {
                    if (S2 == null || S2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        v6b v6bVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (v6bVar3.b == B0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (S2 != null || S2.isRemovingFromStack()) {
                    p94Var.run();
                }
                v6b v6bVar4 = this.N;
                if (v6bVar4 == null) {
                    v6bVar4 = new v6b(S2, B0);
                    this.N = v6bVar4;
                }
                c41 c41Var = v6bVar4.e;
                y31 y31Var = v6bVar4.d;
                u6b u6bVar = v6bVar4.p;
                if (v6bVar4.n || v6bVar4.o) {
                    p94Var.run();
                    return;
                }
                v6bVar4.g += r15;
                v6bVar4.k.add(xa7Var);
                v6bVar4.h += j;
                v6bVar4.i = vaVar;
                v6bVar4.j.add(p94Var);
                if (v6bVar4.m && !z) {
                    v6bVar4.m = false;
                    bm.r(u6bVar);
                    e41 e41Var = v6bVar4.c;
                    e41Var.j = 5000;
                    e41Var.i(r15);
                    if (System.currentTimeMillis() - v6bVar4.l > 500) {
                        c41Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        c41Var.setAlpha(0.0f);
                        c41Var.setVisibility(8);
                    }
                }
                z6b z6bVar = v6bVar4.f;
                if (z6bVar != null && v6bVar4.m) {
                    z6bVar.b = 3000L;
                    bm.r(u6bVar);
                    bm.g3(u6bVar, 3000L);
                }
                jo joVar = y31Var.b;
                int i2 = v6bVar4.g;
                if (i2 == 1) {
                    G = fi6.M0(2131747345, null);
                    i = 0;
                } else {
                    i = 0;
                    G = fi6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                joVar.setText(G);
                y31Var.c.setText(bm.V2(fi6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) v6bVar4.h))));
                y31Var.a.d();
                return;
            }
            z = true;
            int f12 = xa7Var.f1();
            if (z) {
            }
            long B02 = xa7.B0(xa7Var.k);
            va vaVar2 = new va((byte) 8, this, z);
            p94Var = new p94((Object) this, z, f12, (byte) 5);
            S2 = LaunchActivity.S();
            v6bVar = this.N;
            if (v6bVar != null) {
                this.N = null;
                v6bVar = null;
            }
            if (v6bVar == null) {
            }
            if (S2 != null) {
            }
            p94Var.run();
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
            ((r6b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            q6b q6bVar = (q6b) longSparseArray2.valueAt(i);
            r6b r6bVar = q6bVar.g;
            if (r6bVar != null) {
                r6bVar.p(tL_starGiftUnique);
            }
            Iterator it = q6bVar.h.values().iterator();
            while (it.hasNext()) {
                ((r6b) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y6b c0(final xa7 xa7Var, final gw1 gw1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        t6b b = t6b.b(xa7Var);
        int i = this.a;
        a7b v = v(i, false);
        Context q = q(gw1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = gw1Var.a();
            if (a >= 0) {
                str = klc.l(gw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-a));
                if (M0 != null) {
                    str = M0.title;
                }
            }
            final byte b2 = 0;
            new v8b(q, gw1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: i6b
                public final /* synthetic */ a7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(xa7Var, gw1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(xa7Var, gw1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        y6b y6bVar = this.B;
        if (y6bVar == null || !y6bVar.a.equals(b)) {
            y6b y6bVar2 = this.B;
            if (y6bVar2 != null) {
                y6bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            y6b y6bVar3 = new y6b(this, b, xa7Var, gw1Var, z);
            this.B = y6bVar3;
            y6bVar3.n = l;
        }
        if (this.B.h + j > ij7.s1(i).n4.H2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new y6b(this, b, xa7Var, gw1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = gw1Var.a();
            if (a2 >= 0) {
                str2 = klc.l(gw1Var.getMessagesController().X1(Long.valueOf(a2)));
            } else {
                TLRPC.Chat M02 = gw1Var.getMessagesController().M0(Long.valueOf(-a2));
                str2 = M02 != null ? M02.title : "";
            }
            final byte b3 = 1;
            new v8b(q, gw1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: i6b
                public final /* synthetic */ a7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(xa7Var, gw1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(xa7Var, gw1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        y6b y6bVar4 = this.B;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = xa7Var.k;
                message2.reactions.reactions_as_tags = xa7.B0(message2) == wkc.h(xa7Var.K1).e();
                xa7Var.k.reactions.can_see_list = xa7Var.q3() || xa7Var.r3();
            }
            for (int i2 = 0; i2 < xa7Var.k.reactions.results.size(); i2++) {
                if (!(xa7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            w6b w6bVar = y6bVar4.p;
            a7b a7bVar = y6bVar4.q;
            int i3 = a7bVar.a;
            y31 y31Var = y6bVar4.e;
            xa7 xa7Var2 = y6bVar4.b;
            if (!y6bVar4.i || y6bVar4.j) {
                boolean z4 = o21.a;
            } else {
                y6bVar4.h += j;
                System.currentTimeMillis();
                y31Var.c.a();
                y31Var.c.c(bm.V2(fi6.G((int) y6bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (y6bVar4.m) {
                    y6bVar4.f.b = 5000L;
                    bm.r(w6bVar);
                    bm.g3(w6bVar, 5000L);
                }
                int i4 = ov7.q1;
                if (z3) {
                    y6bVar4.l = true;
                    xa7Var2.f((int) j, y6bVar4.c(), true);
                    a7bVar.g += j;
                    ov7.f(i3).k(i4, Long.valueOf(xa7.B0(xa7Var2.k)), Integer.valueOf(xa7Var2.f1()), xa7Var2.k.reactions);
                    ov7.f(i3).k(ov7.B3, new Object[0]);
                } else {
                    y6bVar4.l = false;
                    TLRPC.Message message3 = xa7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = xa7Var2.k;
                        message4.reactions.reactions_as_tags = xa7.B0(message4) == wkc.h(xa7Var2.K1).e();
                        xa7Var2.k.reactions.can_see_list = xa7Var2.q3() || xa7Var2.r3();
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
                        y6bVar4.k--;
                    }
                    ov7.f(i3).k(i4, Long.valueOf(xa7.B0(xa7Var2.k)), Integer.valueOf(xa7Var2.f1()), xa7Var2.k.reactions);
                    y6bVar4.k += j;
                }
                y31Var.b.setText(y6bVar4.d());
            }
            y6b y6bVar5 = this.B;
            y6bVar5.n = l;
            return y6bVar5;
        }
        if (!z) {
            z3 = false;
            w6b w6bVar2 = y6bVar4.p;
            a7b a7bVar2 = y6bVar4.q;
            int i32 = a7bVar2.a;
            y31 y31Var2 = y6bVar4.e;
            xa7 xa7Var22 = y6bVar4.b;
            if (y6bVar4.i) {
            }
            boolean z42 = o21.a;
            y6b y6bVar52 = this.B;
            y6bVar52.n = l;
            return y6bVar52;
        }
        z3 = true;
        w6b w6bVar22 = y6bVar4.p;
        a7b a7bVar22 = y6bVar4.q;
        int i322 = a7bVar22.a;
        y31 y31Var22 = y6bVar4.e;
        xa7 xa7Var222 = y6bVar4.b;
        if (y6bVar4.i) {
        }
        boolean z422 = o21.a;
        y6b y6bVar522 = this.B;
        y6bVar522.n = l;
        return y6bVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, jmc jmcVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!ij7.s1(i).j5()) {
            e Q = LaunchActivity.Q();
            if (Q == null || Q.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            }
        }
        boolean z = ij7.s1(this.a).n4.u0.f && inputPeer != null;
        if ((!o21.b() && mj0.h().j()) || z) {
            if (!mj0.h().j()) {
                jmcVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            s33 s33Var = new s33();
            s33Var.b = "inapp";
            s33Var.a = tL_starsTopupOption.store_product;
            k99 a = s33Var.a();
            zf4.b("StarsController.buy starts queryProductDetails");
            mj0.h().o(Arrays.asList(a), new mu((Object) jmcVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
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
        JSONObject u = fy0.u(F(), false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new ew8(this, jmcVar, tL_inputInvoiceStars, (byte) 20));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final jmc jmcVar) {
        int i;
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final rxb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new qg7((Object) this, (Object) jmcVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = ri3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = ij7.s1(this.a).o1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = fy0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: o5b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final a7b a7bVar = a7b.this;
                    final jmc jmcVar2 = jmcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final rxb rxbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    bm.f3(new Runnable() { // from class: s5b
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final jmc jmcVar3 = jmcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                a7b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                jmcVar3.a(Boolean.FALSE, null);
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
                            final a7b a7bVar2 = a7b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(a7bVar2.a);
                            final Context context4 = context3;
                            final rxb rxbVar2 = rxbVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: z5b
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final a7b a7bVar3 = a7b.this;
                                    final jmc jmcVar4 = jmcVar3;
                                    final Context context5 = context4;
                                    final rxb rxbVar3 = rxbVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    bm.f3(new Runnable() { // from class: e6b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            l86 l86Var;
                                            int i3;
                                            a7b a7bVar4 = a7b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            jmc jmcVar5 = jmcVar4;
                                            Context context6 = context5;
                                            rxb rxbVar4 = rxbVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            m41 Y = (Q == null || Q.visibleDialog != null) ? m41.Y() : m41.b0(Q);
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ij7.s1(a7bVar4.a).j5()) {
                                                            jmcVar5.a(Boolean.FALSE, null);
                                                            a7b.d0(context6, rxbVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            v8b v8bVar = new v8b(context6, rxbVar4, j7, 6, str4, new vn1((Object) a7bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) jmcVar5, (byte) 5), 0L);
                                                            v8bVar.setOnDismissListener(new y5b((byte) 1, jmcVar5, zArr));
                                                            v8bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        jmcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                jmcVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new x5b(a7bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            a7bVar4.Q(true);
                                            jmcVar5.a(Boolean.TRUE, null);
                                            xk0 b = zk0.a(a7bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ij7.s1(a7bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            ij7.s1(a7bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.I1;
                                            if (launchActivity == null || (l86Var = launchActivity.w0) == null) {
                                                return;
                                            }
                                            l86Var.c(true);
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
        long B0 = xa7.B0(xa7Var.k);
        int i = this.a;
        if (B0 >= 0) {
            ij7.s1(i).f3(ij7.s1(i).X1(Long.valueOf(B0)), 0, true, null);
        } else {
            ij7.s1(i).e3(0, -B0, true);
        }
        m41.b0(LaunchActivity.S()).Q(R.raw.error, 36, g9b.U0(TextUtils.concat(fi6.G((int) xa7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", fi6.G((int) xa7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final jmc jmcVar) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final rxb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new bu0(this, jmcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = ri3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ij7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = fy0.u(F, false);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: w5b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final a7b a7bVar = a7b.this;
                final jmc jmcVar2 = jmcVar;
                final Context context3 = context2;
                final rxb rxbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                bm.f3(new Runnable() { // from class: b6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        l86 l86Var;
                        final a7b a7bVar2 = a7b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final jmc jmcVar3 = jmcVar2;
                        Context context4 = context3;
                        rxb rxbVar2 = rxbVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        m41 Y = (Q == null || Q.visibleDialog != null) ? m41.Y() : m41.b0(Q);
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!ij7.s1(a7bVar2.a).j5()) {
                                        jmcVar3.a(Boolean.FALSE, null);
                                        a7b.d0(context4, rxbVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        v8b v8bVar = new v8b(context4, rxbVar2, j6, 6, str2, new Runnable() { // from class: g6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                a7b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, jmcVar3);
                                            }
                                        }, 0L);
                                        v8bVar.setOnDismissListener(new y5b((byte) 2, jmcVar3, zArr));
                                        v8bVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    jmcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            jmcVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new x5b(a7bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        a7bVar2.D = false;
                        a7bVar2.E = true;
                        a7bVar2.G = 0L;
                        a7bVar2.U();
                        a7bVar2.M(j7);
                        a7bVar2.Q(true);
                        jmcVar3.a(Boolean.TRUE, null);
                        xk0 b = zk0.a(a7bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            ij7.s1(a7bVar2.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        ij7.s1(a7bVar2.a).a4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity == null || (l86Var = launchActivity.w0) == null) {
                            return;
                        }
                        l86Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new y99((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final kda kdaVar) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final rxb F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: h5b
                @Override // java.lang.Runnable
                public final void run() {
                    a7b a7bVar = a7b.this;
                    boolean z3 = a7bVar.e;
                    kda kdaVar2 = kdaVar;
                    if (z3) {
                        a7bVar.g(starGift, z, z2, j, tL_textWithEntities, kdaVar2);
                    } else {
                        a7b.c("NO_BALANCE");
                        kdaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = ri3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = ij7.s1(this.a).j1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = fy0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: i5b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final a7b a7bVar = a7b.this;
                final kda kdaVar2 = kdaVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final rxb rxbVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                bm.f3(new Runnable() { // from class: v5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final kda kdaVar3 = kdaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            a7b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            kdaVar3.a(Boolean.FALSE, null);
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
                        final a7b a7bVar2 = a7b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(a7bVar2.a);
                        final Context context4 = context3;
                        final rxb rxbVar2 = rxbVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: a6b
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final a7b a7bVar3 = a7b.this;
                                final kda kdaVar4 = kdaVar3;
                                final Context context5 = context4;
                                final rxb rxbVar3 = rxbVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                bm.f3(new Runnable() { // from class: m5b
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        l86 l86Var;
                                        ?? r10;
                                        a7b a7bVar4 = a7b.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        kda kdaVar5 = kdaVar4;
                                        Context context6 = context5;
                                        rxb rxbVar4 = rxbVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e Q = LaunchActivity.Q();
                                        m41 Y = (Q == null || Q.visibleDialog != null) ? m41.Y() : m41.b0(Q);
                                        if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!ij7.s1(a7bVar4.a).j5()) {
                                                        kdaVar5.a(Boolean.FALSE, null);
                                                        a7b.d0(context6, rxbVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        v8b v8bVar = new v8b(context6, rxbVar4, j7, 6, str5, new c6b(a7bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, kdaVar5), 0L);
                                                        v8bVar.setOnDismissListener(new bg(kdaVar5, zArr, (byte) 16));
                                                        v8bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    kdaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    kdaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            kdaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new x5b(a7bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        a7bVar4.D = false;
                                        a7bVar4.E = true;
                                        a7bVar4.G = 0L;
                                        a7bVar4.U();
                                        a7bVar4.M(j8);
                                        a7bVar4.Q(true);
                                        kdaVar5.a(Boolean.TRUE, null);
                                        xk0 b = zk0.a(a7bVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            ij7.s1(a7bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = bm.V2(fi6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull N0 = ij7.s1(a7bVar4.a).N0(j9);
                                            if (N0 != null) {
                                                N0.stargifts_count++;
                                                N0.flags2 |= 262144;
                                                ij7.s1(a7bVar4.a).c4(N0);
                                            }
                                            if (Q instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) Q;
                                                if (profileActivity.a() == j8) {
                                                    sy8 sy8Var = profileActivity.O;
                                                    if (sy8Var != null) {
                                                        sy8Var.S1(true);
                                                        profileActivity.O.j1(14);
                                                        r10 = 0;
                                                        profileActivity.v3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    m41 b0 = m41.b0(Q);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = fi6.M0(2131744669, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = bm.V2(fi6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new qg7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            Q.presentFragment(profileActivity2);
                                        } else if ((Q instanceof gw1) && ((gw1) Q).a() == j8) {
                                            m41 b02 = m41.b0(Q);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = fi6.M0(2131744669, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = bm.V2(fi6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            ov7 f = ov7.f(a7bVar4.a);
                                            int i3 = ov7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            ov7.f(a7bVar4.a).k(ov7.t, Long.valueOf(j8), bool);
                                            gw1 da = gw1.da(j8);
                                            da.whenFullyVisible(new y99((Object) da, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            Q.presentFragment(da);
                                        }
                                        ij7.s1(a7bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.I1;
                                        if (launchActivity == null || (l86Var = launchActivity.w0) == null) {
                                            return;
                                        }
                                        l86Var.c(true);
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
            new v8b(launchActivity, null, j, 4, str, new vc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        e41 K = m41.b0(S2).K(R.raw.stars_topup, fi6.M0(2131744524, null), fi6.M0(2131744523, null), new dxa((byte) 4));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = ij7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = ij7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() { // from class: f6b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.f3(new lk7(a7b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, jmc jmcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        rxb F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = wkc.t0;
            byte b = 0;
            boolean[] zArr = {false};
            n6b n6bVar = new n6b(this, j, i, zArr, jmcVar, context2, F, chatInvite, str);
            hra hraVar = new hra(this, zArr, jmcVar);
            vy0 g = ms9.g(1, F, context2, false);
            LinearLayout i2 = ms9.i(context2, 1);
            i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new l8b(context2, 40, 0), x2f.c(-1.0f, -1));
            mf0 mf0Var = new mf0(context2);
            mf0Var.setRoundRadius(bm.M(80.0f));
            ad0 ad0Var = new ad0((rxb) null);
            ad0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            ad0Var.A = true;
            ad0Var.n = (byte) 0;
            ad0Var.m = false;
            ad0.a(str2, null, null, ad0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                mf0Var.n(qt5.i(uf4.x(photo.sizes, bm.M(80.0f), false, null, false), chatInvite.photo), "80_80", ad0Var, chatInvite);
            } else {
                mf0Var.setImageDrawable(ad0Var);
            }
            frameLayout.addView(mf0Var, x2f.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i3 = vxb.b5;
            xyb.x(frameLayout, drawable, i3, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, x2f.e(26, 26, 17));
            imageView.setTranslationX(bm.M(26.0f));
            imageView.setTranslationY(bm.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, x2f.e(26, 26, 17));
            imageView2.setTranslationX(bm.M(26.0f));
            imageView2.setTranslationY(bm.M(26.0f));
            t8b t8bVar = new t8b(i, F, context2);
            h9f.a(t8bVar);
            t8bVar.setOnClickListener(new z7b(t8bVar, b));
            frameLayout.addView(t8bVar, x2f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            i2.addView(frameLayout, x2f.r(-1, ov7.B1, 7));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(bm.o());
            int i4 = vxb.d5;
            zs8.y(textView, i4, F, null, 2131744572);
            textView.setGravity(17);
            TextView m = zs8.m(i2, textView, x2f.t(-2, -2, 1, 0, 8, 0, 0), context2);
            m.setTextSize(1, 14.0f);
            xyb.X(m, i4, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i5 = tL_starsSubscriptionPricing.period;
            if (i5 == 2592000) {
                m.setText(bm.V2(fi6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                m.setText(bm.V2(fi6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i5 == 300 ? "5 minutes" : "a minute")));
            }
            m.setMaxWidth(sm5.a(m.getText(), m.getPaint()));
            m.setGravity(17);
            i2.addView(m, x2f.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView2 = new TextView(context2);
                textView2.setTextSize(1, 14.0f);
                xyb.X(textView2, i4, F);
                textView2.setText(oy3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setGravity(17);
                i2.addView(textView2, x2f.t(-2, -2, 1, 0, 6, 0, 22));
            }
            o61 o61Var = new o61(F, context2, true);
            o61Var.i(fi6.M0(2131744581, null), false, true);
            i2.addView(o61Var, x2f.o(-1, 48));
            dd6 dd6Var = new dd6(context2, F);
            dd6Var.setText(bm.Q2(fi6.M0(2131744580, null), -1, 0, new jh1(context2, (byte) 19), null));
            dd6Var.setGravity(17);
            dd6Var.setTextSize(1, 13.0f);
            xyb.X(dd6Var, vxb.v6, F);
            xyb.G(dd6Var, vxb.Rc, F);
            i2.addView(dd6Var, x2f.t(-1, -2, 49, 14, 14, 14, 6));
            g.N = i2;
            o61Var.setOnClickListener(new rx4(n6bVar, g, o61Var, (byte) 23));
            g.setOnDismissListener(new vi8(hraVar, (byte) 9));
            g.I(i3);
            e S2 = LaunchActivity.S();
            if (!bm.R1() && S2 != null && !bm.v1(S2)) {
                g.U(S2);
            }
            g.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = ov7.B3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            ov7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            ov7.f(i2).k(i, new Object[0]);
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
            r6b r6bVar = (r6b) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < r6bVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) r6bVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final xa7 xa7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (xa7Var == null) {
            runnable.run();
            return;
        }
        final long B0 = xa7.B0(xa7Var.k);
        final int f1 = xa7Var.f1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) xa7Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = ij7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = xa7Var.k.date;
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
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: h6b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.f3(new oj7(a7b.this, tLObject, runnable, tL_error, z, B0, f1, xa7Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new q2b(this, runnable, (byte) 1));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        ik n = ik.n(this.f);
        return ik.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final ik p() {
        ik m = ik.m(m());
        if (m == null) {
            return ik.j(0L, this.b ? jk.b : jk.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new d6b(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new d6b(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new d6b(this, (byte) 1));
        return this.j;
    }

    public final long x(xa7 xa7Var) {
        Long l;
        y6b y6bVar = this.B;
        if (y6bVar != null && y6bVar.a.equals(t6b.b(xa7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long A1 = xa7Var == null ? null : xa7Var.A1();
        if (A1 != null) {
            return A1.longValue();
        }
        Long x1 = ij7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(t6b t6bVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        y6b y6bVar = this.B;
        if (y6bVar != null && y6bVar.a.equals(t6bVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(ri3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = ij7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, qmc qmcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = ij7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = ij7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new gi1(qmcVar, (byte) 2));
    }
}
