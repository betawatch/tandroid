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
import org.telegram.tlgen.TLMethod_account_getPaidMessagesRevenue;
import org.telegram.tlgen.TLMethod_account_toggleNoPaidMessagesException;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_messages_getExtendedMedia;
import org.telegram.tlgen.TLMethod_messages_sendInlineBotResult;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGift;
import org.telegram.tlgen.TLMethod_payments_getStarGiftUpgradePreview;
import org.telegram.tlgen.TLMethod_payments_getStarGifts;
import org.telegram.tlgen.TLMethod_payments_getStarsGiftOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsGiveawayOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsStatus;
import org.telegram.tlgen.TLMethod_payments_getStarsSubscriptions;
import org.telegram.tlgen.TLMethod_payments_getStarsTopupOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class a9b {
    public static volatile a9b[][] S = (a9b[][]) Array.newInstance((Class<?>) a9b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public y8b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public v8b N;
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

    public a9b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static k0c F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static a9b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, ik ikVar) {
        return ikVar == null || u(i, ikVar.a).p().b >= ikVar.b;
    }

    public static void c(String str) {
        e R = LaunchActivity.R();
        ((R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R)).Q(R.raw.error, 36, j41.W(str)).j();
    }

    public static void d0(Context context, k0c k0cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        String M0 = wi6.M0(2131744541, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131744542, null);
        o40.v(null, 2131747424, alertDialog$Builder, null);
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
        if (tLObject instanceof TLMethod_messages_sendMultiMedia) {
            return ((TLMethod_messages_sendMultiMedia) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLMethod_messages_sendInlineBotResult) {
            return ((TLMethod_messages_sendInlineBotResult) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLMethod_messages_forwardMessages) {
            return ((TLMethod_messages_forwardMessages) tLObject).allow_paid_stars / r4.id.size();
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
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.L1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static a9b t(int i) {
        return v(i, false);
    }

    public static a9b u(int i, jk jkVar) {
        return v(i, jkVar == jk.b);
    }

    public static a9b v(int i, boolean z) {
        a9b a9bVar;
        a9b a9bVar2 = S[z ? 1 : 0][i];
        if (a9bVar2 != null) {
            return a9bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            a9bVar = S[z ? 1 : 0][i];
            if (a9bVar == null) {
                a9b[] a9bVarArr = S[z ? 1 : 0];
                a9b a9bVar3 = new a9b(i, z);
                a9bVarArr[i] = a9bVar3;
                a9bVar = a9bVar3;
            }
        }
        return a9bVar;
    }

    public final long A(int i, long j) {
        y8b y8bVar = this.B;
        if (y8bVar == null) {
            return 0L;
        }
        t8b t8bVar = y8bVar.a;
        if (t8bVar.a == j && t8bVar.b == i && y8bVar.l) {
            return y8bVar.h;
        }
        return 0L;
    }

    public final long B(fc7 fc7Var) {
        TLRPC.Message message;
        if (fc7Var == null || (message = fc7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || fc7Var.u3()) && fc7Var.k.fwd_from != null) ? A(fc7Var.k.fwd_from.saved_from_msg_id, fc7Var.d1()) : A(fc7Var.i1(), fc7.E0(fc7Var.k));
    }

    public final q8b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        q8b q8bVar = (q8b) longSparseArray.get(j);
        if (q8bVar != null || !z) {
            return q8bVar;
        }
        q8b q8bVar2 = new q8b(this.a, j);
        longSparseArray.put(j, q8bVar2);
        return q8bVar2;
    }

    public final r8b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        r8b r8bVar = (r8b) longSparseArray.get(j);
        if (r8bVar != null || !z) {
            return r8bVar;
        }
        r8b r8bVar2 = new r8b(this.a, j, true);
        longSparseArray.put(j, r8bVar2);
        return r8bVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, cqc cqcVar) {
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        k0c F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new zt0((Object) this, (Object) cqcVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = pk7.u1(this.a).l1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = by0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new nwa(this, cqcVar, (byte) 7));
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

    public final void H(long j, cqc cqcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            cqcVar.a(stargiftupgradepreview);
            return;
        }
        TLMethod_payments_getStarGiftUpgradePreview tLMethod_payments_getStarGiftUpgradePreview = new TLMethod_payments_getStarGiftUpgradePreview();
        tLMethod_payments_getStarGiftUpgradePreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarGiftUpgradePreview, new ig7((Object) this, j, (Object) cqcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, cqc cqcVar) {
        de deVar = new de(3, null, a.b);
        deVar.r(200L);
        TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
        tLMethod_payments_getSavedStarGift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getSavedStarGift, new fv0((Object) this, (Object) deVar, (Object) inputSavedStarGift, (Object) cqcVar, (byte) 23));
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
        r8b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        q8b q8bVar = (q8b) this.K.get(j);
        if (q8bVar != null) {
            q8bVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            r8b D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            q8b q8bVar = (q8b) this.K.get(j);
            if (q8bVar != null) {
                q8bVar.g();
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
            if (((r8b) longSparseArray.valueAt(i)).j(str)) {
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
            q8b q8bVar = (q8b) longSparseArray2.valueAt(i2);
            r8b r8bVar = q8bVar.g;
            boolean z = r8bVar != null && r8bVar.j(str);
            Iterator it = q8bVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((r8b) it.next()).j(str);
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
        pk7.u1(i).m4(arrayList2, true);
        pk7.u1(i).f4(arrayList3, true);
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
        xw7.f(i).k(xw7.L3, new Object[0]);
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
                en7 a0 = en7.a0(i);
                a0.a.b(new ul7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        pk7.u1(i).m4(tL_starGifts.users, false);
        pk7.u1(i).f4(tL_starGifts.chats, false);
        en7.a0(i).q1(tL_starGifts.users, tL_starGifts.chats, true, true);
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
        xw7.f(i).k(xw7.L3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        en7 a02 = en7.a0(i);
        a02.a.b(new ul7(a02, arrayList4, i3, j));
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
                gr9 gr9Var = new gr9(this, (byte) 15);
                TLMethod_payments_getStarGifts tLMethod_payments_getStarGifts = new TLMethod_payments_getStarGifts();
                tLMethod_payments_getStarGifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarGifts, new mca(gr9Var, (byte) 2));
                return;
            }
            eea eeaVar = new eea(this, (byte) 11);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            en7 a0 = en7.a0(i);
            a0.a.b(new y7b(a0, arrayList3, arrayList2, arrayList, eeaVar, (byte) 1));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        TLMethod_payments_getStarsSubscriptions tLMethod_payments_getStarsSubscriptions = new TLMethod_payments_getStarsSubscriptions();
        tLMethod_payments_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
        String str = this.w;
        tLMethod_payments_getStarsSubscriptions.offset = str;
        if (str == null) {
            tLMethod_payments_getStarsSubscriptions.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsSubscriptions, new e8b(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
        tLMethod_payments_getStarsTransactions.ton = this.b;
        tLMethod_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tLMethod_payments_getStarsTransactions.inbound = i == 1;
        tLMethod_payments_getStarsTransactions.outbound = i == 2;
        String str = this.s[i];
        tLMethod_payments_getStarsTransactions.offset = str;
        if (str == null) {
            tLMethod_payments_getStarsTransactions.offset = "";
        }
        tLMethod_payments_getStarsTransactions.limit = 50;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsTransactions, new h32(this, i, (byte) 6));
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
    public final void X(fc7 fc7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, cqc cqcVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        ry0 ry0Var;
        bm9 bm9Var;
        l8b l8bVar;
        fc7 fc7Var2;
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
        TLRPC.User Z1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        TLRPC.Message message2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        mab mabVar;
        ViewGroup viewGroup4;
        gu5 gu5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        pk7.u1(this.a).m4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        k0c F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new f4a(this, runnable, fc7Var, inputInvoice, tL_payments_paymentFormStars, cqcVar, (byte) 10));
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
            if (fc7Var == null || fc7Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = fc7Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? fc7.E0(message3) : qi3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User Z12 = pk7.u1(i8).Z1(Long.valueOf(j4));
                String r = moc.r(Z12);
                z2 = !moc.v(Z12);
                str = r;
                z = false;
                j2 = j3;
            } else {
                pk7 u1 = pk7.u1(i8);
                z = false;
                j2 = j3;
                TLRPC.Chat M02 = u1.M0(Long.valueOf(-j4));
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
            l8b l8bVar2 = new l8b(this, j5, zArr, cqcVar, context2, F, z2, str, fc7Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            bm9 bm9Var2 = new bm9(this, zArr, cqcVar);
            ry0 g = nu9.g(1, F, context2, false);
            TLRPC.User Z13 = pk7.u1(i10).Z1(Long.valueOf(j4));
            LinearLayout i11 = nu9.i(context2, 1);
            i11.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new lab(context2, 40, 0), n6f.c(-1.0f, -1));
            if (fc7Var == null || (message2 = fc7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                ry0Var = g;
                bm9Var = bm9Var2;
                l8bVar = l8bVar2;
                fc7Var2 = fc7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    mf0 mf0Var = new mf0(context2);
                    mf0Var.setRoundRadius(bm.M(18.0f));
                    mf0Var.q(gu5.p(vbd.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(mf0Var, n6f.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, n6f.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(bm.r1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(fbb.V0("XTR ".concat(wi6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(bm.M(5.33f), 0, bm.M(5.33f), 0);
                    textView.setBackground(p0c.Z(bm.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = bm.M(20.0f);
                    int i12 = p0c.b5;
                    ShapeDrawable Z = p0c.Z(M, p0c.u0(i12, F));
                    n1c M2 = r1c.M(i12);
                    frameLayout3.setBackground(Z);
                    r1c.j(frameLayout3, Z, M2, null, F);
                    frameLayout3.setPadding(bm.M(1.33f), bm.M(1.33f), bm.M(1.33f), bm.M(1.33f));
                    frameLayout3.addView(textView, n6f.r(-2, 16, xw7.D1));
                    frameLayout2.addView(frameLayout3, n6f.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    tab tabVar = new tab(i10, F, context2);
                    bdf.a(tabVar);
                    tabVar.setOnClickListener(new z9b(tabVar, r2));
                    viewGroup.addView(tabVar, n6f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    i11.addView(viewGroup, n6f.r(-1, xw7.B1, 7));
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(r2, f);
                    textView2.setTypeface(bm.o());
                    int i13 = p0c.d5;
                    r1c.X(textView2, i13, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = wi6.M0(2131744596, null);
                        }
                        textView2.setText(sy3.m(M0, textView2.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        textView2.setText(sy3.m(webDocument != null ? str4 : wi6.M0(2131744603, null), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    xw7.i(textView2);
                    textView2.setGravity(17);
                    i11.addView(textView2, n6f.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout i14 = nu9.i(context2, 0);
                        int M3 = bm.M(28.0f);
                        int i15 = p0c.U6;
                        Drawable Z2 = p0c.Z(M3, p0c.u0(i15, F));
                        n1c M4 = r1c.M(i15);
                        i14.setBackground(Z2);
                        r1c.j(i14, Z2, M4, null, F);
                        mf0 mf0Var2 = new mf0(context2);
                        mf0Var2.setRoundRadius(bm.M(14.0f));
                        ad0 ad0Var = new ad0((k0c) null);
                        ad0Var.q(Z13);
                        mf0Var2.g(Z13, ad0Var);
                        i14.addView(mf0Var2, n6f.o(28, 28));
                        TextView textView3 = new TextView(context2);
                        textView3.setTextSize(r2, 13.0f);
                        r1c.X(textView3, p0c.A6, F);
                        textView3.setText(moc.r(Z13));
                        i14.addView(textView3, n6f.t(-2, -2, 16, 6, 0, 10, 0));
                        i11.addView(i14, n6f.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView4 = new TextView(context2);
                    textView4.setTextSize(r2, 14.0f);
                    r1c.X(textView4, i13, F);
                    if (fc7Var2 == null && (message = fc7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long E0 = fc7.E0(message);
                        TLRPC.Message message4 = fc7Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            E0 = qi3.n(peer);
                        }
                        if (E0 < 0 && fc7Var2.d1() > 0 && (Z1 = pk7.u1(i10).Z1(Long.valueOf(fc7Var2.d1()))) != null && Z1.bot) {
                            E0 = Z1.id;
                        }
                        if (E0 >= 0) {
                            TLRPC.User Z14 = pk7.u1(i10).Z1(Long.valueOf(E0));
                            str2 = moc.r(Z14);
                            if (Z14 != null && Z14.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) fc7Var2.k.media;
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
                                        G4 = wi6.M0(2131744612, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = wi6.G(i16, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = wi6.G(i17, str3, objArr);
                                } else if (i16 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i18 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = wi6.M0(2131744611, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = wi6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = wi6.G(i18, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i19 = (int) j5;
                                    if (i16 == r2) {
                                        G = wi6.M0(2131744612, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = wi6.G(i16, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M03 = i3 == r2 ? wi6.M0(2131744611, null) : wi6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M03;
                                    objArr3[2] = str2;
                                    G2 = wi6.G(i19, str5, objArr3);
                                }
                                textView4.setText(bm.W2(G2));
                            }
                        } else {
                            TLRPC.Chat M04 = pk7.u1(i10).M0(Long.valueOf(-E0));
                            str2 = M04 != null ? M04.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) fc7Var2.k.media;
                        i3 = 0;
                        int i162 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView4.setText(bm.W2(G2));
                    } else if (i <= 0) {
                        String r3 = moc.r(Z13);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView4.setText(bm.W2(wi6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = moc.r(Z13);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView4.setText(bm.W2(wi6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView4.setMaxWidth(in5.a(textView4.getText(), textView4.getPaint()));
                    textView4.setGravity(17);
                    i11.addView(textView4, n6f.t(-2, -2, 1, 0, 6, 0, 18));
                    l61 l61Var = new l61(F, context2, r2);
                    if (i <= 0) {
                        l61Var.i(fbb.U0(bm.W2(wi6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        l61Var.i(fbb.U0(bm.W2(wi6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    i11.addView(l61Var, n6f.c(48.0f, -1));
                    ud6 ud6Var = new ud6(context2, F);
                    r1c.X(ud6Var, p0c.t6, F);
                    r1c.G(ud6Var, p0c.Rc, F);
                    ud6Var.setTextSize(r2, 14.0f);
                    ud6Var.setText(bm.R2(wi6.M0(i <= 0 ? 2131744600 : 2131744607, null), -1, 0, new gh1(context2, (byte) 20), null));
                    ud6Var.setGravity(17);
                    i11.addView(ud6Var, n6f.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    ry0 ry0Var2 = ry0Var;
                    ry0Var2.N = i11;
                    l61Var.setOnClickListener(new p25(l8bVar, ry0Var2, l61Var, (byte) 23));
                    ry0Var2.setOnDismissListener(new qk8(bm9Var, (byte) 10));
                    ry0Var2.F();
                    ry0Var2.show();
                }
                mf0 mf0Var3 = new mf0(context2);
                mf0Var3.setRoundRadius(bm.M(80.0f));
                ad0 ad0Var2 = new ad0((k0c) null);
                ad0Var2.q(Z13);
                mf0Var3.g(Z13, ad0Var2);
                viewGroup5.addView(mf0Var3, n6f.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                mab mabVar2 = new mab(context2, context2);
                mabVar2.setRoundRadius(bm.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) fc7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    ry0Var = g;
                    bm9Var = bm9Var2;
                    l8bVar = l8bVar2;
                    fc7Var2 = fc7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        gu5Var = gu5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, fc7Var.k);
                        mabVar = mabVar2;
                        bm9Var = bm9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                mabVar = mabVar2;
                                bm9Var = bm9Var2;
                                gu5Var = gu5.i(uf4.y(messageMedia.photo.sizes, bm.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                mabVar = mabVar2;
                                bm9Var = bm9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    gu5Var = gu5.c(uf4.y(messageMedia.document.thumbs, bm.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            mabVar = mabVar2;
                            bm9Var = bm9Var2;
                        }
                        viewGroup4 = frameLayout;
                        gu5Var = null;
                        ry0Var = g;
                        l8bVar = l8bVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        mabVar2 = mabVar;
                        mabVar2.k(gu5Var, "80_80_b2", null, null, null, fc7Var);
                        fc7Var2 = fc7Var;
                    }
                    viewGroup4 = frameLayout;
                    ry0Var = g;
                    l8bVar = l8bVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    mabVar2 = mabVar;
                    mabVar2.k(gu5Var, "80_80_b2", null, null, null, fc7Var);
                    fc7Var2 = fc7Var;
                }
                viewGroup3.addView(mabVar2, n6f.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            tab tabVar2 = new tab(i10, F, context2);
            bdf.a(tabVar2);
            tabVar2.setOnClickListener(new z9b(tabVar2, r2));
            viewGroup.addView(tabVar2, n6f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            i11.addView(viewGroup, n6f.r(-1, xw7.B1, 7));
            TextView textView22 = new TextView(context2);
            textView22.setTextSize(r2, f);
            textView22.setTypeface(bm.o());
            int i132 = p0c.d5;
            r1c.X(textView22, i132, F);
            if (i <= 0) {
            }
            xw7.i(textView22);
            textView22.setGravity(17);
            i11.addView(textView22, n6f.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView42 = new TextView(context2);
            textView42.setTextSize(r2, 14.0f);
            r1c.X(textView42, i132, F);
            if (fc7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView42.setMaxWidth(in5.a(textView42.getText(), textView42.getPaint()));
            textView42.setGravity(17);
            i11.addView(textView42, n6f.t(-2, -2, 1, 0, 6, 0, 18));
            l61 l61Var2 = new l61(F, context2, r2);
            if (i <= 0) {
            }
            i11.addView(l61Var2, n6f.c(48.0f, -1));
            ud6 ud6Var2 = new ud6(context2, F);
            r1c.X(ud6Var2, p0c.t6, F);
            r1c.G(ud6Var2, p0c.Rc, F);
            ud6Var2.setTextSize(r2, 14.0f);
            ud6Var2.setText(bm.R2(wi6.M0(i <= 0 ? 2131744600 : 2131744607, null), -1, 0, new gh1(context2, (byte) 20), null));
            ud6Var2.setGravity(17);
            i11.addView(ud6Var2, n6f.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            ry0 ry0Var22 = ry0Var;
            ry0Var22.N = i11;
            l61Var2.setOnClickListener(new p25(l8bVar, ry0Var22, l61Var2, (byte) 23));
            ry0Var22.setOnDismissListener(new qk8(bm9Var, (byte) 10));
            ry0Var22.F();
            ry0Var22.show();
        }
    }

    public final void Y(final fc7 fc7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final cqc cqcVar) {
        long j;
        String str;
        TLRPC.User Z1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final k0c F = F();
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
            if (fc7Var != null) {
                TLRPC.Message message = fc7Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? fc7.E0(message) : qi3.n(peer);
                if (j < 0 && fc7Var.d1() > 0 && (Z1 = pk7.u1(this.a).Z1(Long.valueOf(fc7Var.d1()))) != null && Z1.bot) {
                    j = Z1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = moc.r(pk7.u1(i2).Z1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j3));
                str = M0 == null ? "" : M0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
            tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tLMethod_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() { // from class: n7b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final a9b a9bVar = a9b.this;
                    final cqc cqcVar2 = cqcVar;
                    final fc7 fc7Var2 = fc7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final k0c k0cVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    bm.g3(new Runnable() { // from class: q7b
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            fc7 fc7Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            d96 d96Var;
                            TLRPC.Message message2;
                            a9b a9bVar2 = a9b.this;
                            TLObject tLObject2 = tLObject;
                            cqc cqcVar3 = cqcVar2;
                            fc7 fc7Var4 = fc7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            k0c k0cVar2 = k0cVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e R = LaunchActivity.R();
                            j41 Y = (R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    fc7Var3 = fc7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!pk7.u1(a9bVar2.a).l5()) {
                                            cqcVar3.a(Boolean.FALSE);
                                            a9b.d0(context3, k0cVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            uab uabVar = new uab(context3, k0cVar2, j6, 0, str6, new f4a(a9bVar2, zArr, fc7Var4, inputInvoice3, tL_payments_paymentFormStars3, cqcVar3, (byte) 9), j7);
                                            uabVar.setOnDismissListener(new yy0(cqcVar3, zArr));
                                            uabVar.show();
                                            return;
                                        }
                                    }
                                    fc7Var3 = fc7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                                        JSONObject u = by0.u(k0cVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                        }
                                        tLMethod_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(a9bVar2.a).sendRequest(tLMethod_payments_getPaymentForm, new po0((Object) a9bVar2, (Object) fc7Var3, (Object) inputInvoice3, (Object) cqcVar3, (Object) Y, (byte) 17));
                                        return;
                                    }
                                }
                                cqcVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (fc7Var3 != null) {
                                    TLMethod_messages_getExtendedMedia tLMethod_messages_getExtendedMedia = new TLMethod_messages_getExtendedMedia();
                                    tLMethod_messages_getExtendedMedia.peer = pk7.u1(a9bVar2.a).l1(j7);
                                    tLMethod_messages_getExtendedMedia.id.add(Integer.valueOf(fc7Var3.i1()));
                                    ConnectionsManager.getInstance(a9bVar2.a).sendRequest(tLMethod_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            cqcVar3.a(Boolean.TRUE);
                            Utilities.d.b(new x7b(a9bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (fc7Var4 != null && (message2 = fc7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = o40.e(context3, R.drawable.star_small_inner);
                                String M02 = wi6.M0(2131744569, null);
                                SpannableStringBuilder W2 = bm.W2(wi6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                y31 y31Var = new y31(Y.X(), Y.c);
                                y31Var.a.setImageDrawable(e);
                                y31Var.b.setText(M02);
                                y31Var.c.setText(W2);
                                Y.b(y31Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, wi6.M0(2131744533, null), bm.W2(wi6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null && (d96Var = launchActivity.w0) != null) {
                                        d96Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        a9bVar2.Q(true);
                                    }
                                    if (fc7Var4 == null) {
                                        TLMethod_messages_getExtendedMedia tLMethod_messages_getExtendedMedia2 = new TLMethod_messages_getExtendedMedia();
                                        tLMethod_messages_getExtendedMedia2.peer = pk7.u1(a9bVar2.a).l1(j7);
                                        tLMethod_messages_getExtendedMedia2.id.add(Integer.valueOf(fc7Var4.i1()));
                                        ConnectionsManager.getInstance(a9bVar2.a).sendRequest(tLMethod_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, wi6.M0(2131744635, null), bm.W2(wi6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.L1;
                            if (launchActivity != null) {
                                d96Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            a9bVar2.Q(true);
                            if (fc7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, vpc vpcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        k0c F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
            tLMethod_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new hh7(this, vpcVar, j, str2, context, F, chatInvite, str));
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
            int i1 = ((fc7) obj).i1();
            hashSet.add(Integer.valueOf(i1));
            if (this.Q.remove(Integer.valueOf(i1))) {
                this.R.put(Integer.valueOf(i1), new dra((Object) this, (Object) hashSet, (Object) runnable, (byte) 19));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        sbc sbcVar = pk7.u1(i).j4;
        TLRPC.TL_forumTopic g = sbcVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            kp6 kp6Var = sbcVar.a;
            if (((ArrayList) kp6Var.f(j)) != null) {
                sbcVar.getMessagesStorage().G1(sbcVar.getConnectionsManager().getCurrentTime(), -j, (List) kp6Var.f(j), true);
            }
            xw7.f(i).k(xw7.U3, Long.valueOf(j2));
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
    public final void b(fc7 fc7Var) {
        boolean z;
        p94 p94Var;
        e T2;
        v8b v8bVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = fc7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || fc7.m3(message)) {
                return;
            }
            v8b v8bVar2 = this.N;
            if (v8bVar2 == null || v8bVar2.g <= 0 || !v8bVar2.m || v8bVar2.n || v8bVar2.o) {
                if (!dk.a0(this.a, fc7.E0(fc7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(fc7.E0(fc7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(fc7.E0(fc7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int i1 = fc7Var.i1();
                if (z) {
                    this.Q.add(Integer.valueOf(i1));
                }
                long E0 = fc7.E0(fc7Var.k);
                va vaVar = new va((byte) 8, this, z);
                p94Var = new p94((Object) this, z, i1, (byte) 5);
                T2 = LaunchActivity.T();
                v8bVar = this.N;
                if (v8bVar != null && (v8bVar.o || v8bVar.n)) {
                    this.N = null;
                    v8bVar = null;
                }
                if (v8bVar == null) {
                    if (T2 == null || T2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        v8b v8bVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (v8bVar3.b == E0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (T2 != null || T2.isRemovingFromStack()) {
                    p94Var.run();
                }
                v8b v8bVar4 = this.N;
                if (v8bVar4 == null) {
                    v8bVar4 = new v8b(T2, E0);
                    this.N = v8bVar4;
                }
                z31 z31Var = v8bVar4.e;
                v31 v31Var = v8bVar4.d;
                u8b u8bVar = v8bVar4.p;
                if (v8bVar4.n || v8bVar4.o) {
                    p94Var.run();
                    return;
                }
                v8bVar4.g += r15;
                v8bVar4.k.add(fc7Var);
                v8bVar4.h += j;
                v8bVar4.i = vaVar;
                v8bVar4.j.add(p94Var);
                if (v8bVar4.m && !z) {
                    v8bVar4.m = false;
                    bm.r(u8bVar);
                    b41 b41Var = v8bVar4.c;
                    b41Var.j = 5000;
                    b41Var.i(r15);
                    if (System.currentTimeMillis() - v8bVar4.l > 500) {
                        z31Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        z31Var.setAlpha(0.0f);
                        z31Var.setVisibility(8);
                    }
                }
                z8b z8bVar = v8bVar4.f;
                if (z8bVar != null && v8bVar4.m) {
                    z8bVar.b = 3000L;
                    bm.r(u8bVar);
                    bm.h3(u8bVar, 3000L);
                }
                jo joVar = v31Var.b;
                int i2 = v8bVar4.g;
                if (i2 == 1) {
                    G = wi6.M0(2131747296, null);
                    i = 0;
                } else {
                    i = 0;
                    G = wi6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                joVar.setText(G);
                v31Var.c.setText(bm.W2(wi6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) v8bVar4.h))));
                v31Var.a.d();
                return;
            }
            z = true;
            int i12 = fc7Var.i1();
            if (z) {
            }
            long E02 = fc7.E0(fc7Var.k);
            va vaVar2 = new va((byte) 8, this, z);
            p94Var = new p94((Object) this, z, i12, (byte) 5);
            T2 = LaunchActivity.T();
            v8bVar = this.N;
            if (v8bVar != null) {
                this.N = null;
                v8bVar = null;
            }
            if (v8bVar == null) {
            }
            if (T2 != null) {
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
            ((r8b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            q8b q8bVar = (q8b) longSparseArray2.valueAt(i);
            r8b r8bVar = q8bVar.g;
            if (r8bVar != null) {
                r8bVar.p(tL_starGiftUnique);
            }
            Iterator it = q8bVar.h.values().iterator();
            while (it.hasNext()) {
                ((r8b) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y8b c0(final fc7 fc7Var, final zv1 zv1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        t8b b = t8b.b(fc7Var);
        int i = this.a;
        a9b v = v(i, false);
        Context q = q(zv1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = zv1Var.a();
            if (a >= 0) {
                str = moc.l(zv1Var.getMessagesController().Z1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = zv1Var.getMessagesController().M0(Long.valueOf(-a));
                if (M0 != null) {
                    str = M0.title;
                }
            }
            final byte b2 = 0;
            new uab(q, zv1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: j8b
                public final /* synthetic */ a9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(fc7Var, zv1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(fc7Var, zv1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        y8b y8bVar = this.B;
        if (y8bVar == null || !y8bVar.a.equals(b)) {
            y8b y8bVar2 = this.B;
            if (y8bVar2 != null) {
                y8bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            y8b y8bVar3 = new y8b(this, b, fc7Var, zv1Var, z);
            this.B = y8bVar3;
            y8bVar3.n = l;
        }
        if (this.B.h + j > pk7.u1(i).n4.N2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new y8b(this, b, fc7Var, zv1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = zv1Var.a();
            if (a2 >= 0) {
                str2 = moc.l(zv1Var.getMessagesController().Z1(Long.valueOf(a2)));
            } else {
                TLRPC.Chat M02 = zv1Var.getMessagesController().M0(Long.valueOf(-a2));
                str2 = M02 != null ? M02.title : "";
            }
            final byte b3 = 1;
            new uab(q, zv1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: j8b
                public final /* synthetic */ a9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(fc7Var, zv1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(fc7Var, zv1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        y8b y8bVar4 = this.B;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = fc7Var.k;
                message2.reactions.reactions_as_tags = fc7.E0(message2) == znc.h(fc7Var.K1).e();
                fc7Var.k.reactions.can_see_list = fc7Var.y3() || fc7Var.z3();
            }
            for (int i2 = 0; i2 < fc7Var.k.reactions.results.size(); i2++) {
                if (!(fc7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            w8b w8bVar = y8bVar4.p;
            a9b a9bVar = y8bVar4.q;
            int i3 = a9bVar.a;
            v31 v31Var = y8bVar4.e;
            fc7 fc7Var2 = y8bVar4.b;
            if (!y8bVar4.i || y8bVar4.j) {
                boolean z4 = l21.a;
            } else {
                y8bVar4.h += j;
                System.currentTimeMillis();
                v31Var.c.a();
                v31Var.c.c(bm.W2(wi6.G((int) y8bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (y8bVar4.m) {
                    y8bVar4.f.b = 5000L;
                    bm.r(w8bVar);
                    bm.h3(w8bVar, 5000L);
                }
                int i4 = xw7.q1;
                if (z3) {
                    y8bVar4.l = true;
                    fc7Var2.f((int) j, y8bVar4.c(), true);
                    a9bVar.g += j;
                    xw7.f(i3).k(i4, Long.valueOf(fc7.E0(fc7Var2.k)), Integer.valueOf(fc7Var2.i1()), fc7Var2.k.reactions);
                    xw7.f(i3).k(xw7.E3, new Object[0]);
                } else {
                    y8bVar4.l = false;
                    TLRPC.Message message3 = fc7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = fc7Var2.k;
                        message4.reactions.reactions_as_tags = fc7.E0(message4) == znc.h(fc7Var2.K1).e();
                        fc7Var2.k.reactions.can_see_list = fc7Var2.y3() || fc7Var2.z3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < fc7Var2.k.reactions.results.size(); i5++) {
                        if (fc7Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = fc7Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        fc7Var2.k.reactions.results.add(0, tL_reactionCount);
                        y8bVar4.k--;
                    }
                    xw7.f(i3).k(i4, Long.valueOf(fc7.E0(fc7Var2.k)), Integer.valueOf(fc7Var2.i1()), fc7Var2.k.reactions);
                    y8bVar4.k += j;
                }
                v31Var.b.setText(y8bVar4.d());
            }
            y8b y8bVar5 = this.B;
            y8bVar5.n = l;
            return y8bVar5;
        }
        if (!z) {
            z3 = false;
            w8b w8bVar2 = y8bVar4.p;
            a9b a9bVar2 = y8bVar4.q;
            int i32 = a9bVar2.a;
            v31 v31Var2 = y8bVar4.e;
            fc7 fc7Var22 = y8bVar4.b;
            if (y8bVar4.i) {
            }
            boolean z42 = l21.a;
            y8b y8bVar52 = this.B;
            y8bVar52.n = l;
            return y8bVar52;
        }
        z3 = true;
        w8b w8bVar22 = y8bVar4.p;
        a9b a9bVar22 = y8bVar4.q;
        int i322 = a9bVar22.a;
        v31 v31Var22 = y8bVar4.e;
        fc7 fc7Var222 = y8bVar4.b;
        if (y8bVar4.i) {
        }
        boolean z422 = l21.a;
        y8b y8bVar522 = this.B;
        y8bVar522.n = l;
        return y8bVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, vpc vpcVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!pk7.u1(i).l5()) {
            e R = LaunchActivity.R();
            if (R == null || R.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(R.getContext(), R.getResourceProvider());
                return;
            }
        }
        boolean z = pk7.u1(this.a).n4.z0.f && inputPeer != null;
        if ((!l21.b() && mj0.h().j()) || z) {
            if (!mj0.h().j()) {
                vpcVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            j5 j5Var = new j5();
            j5Var.b = "inapp";
            j5Var.a = tL_starsTopupOption.store_product;
            lb9 a = j5Var.a();
            zf4.b("StarsController.buy starts queryProductDetails");
            mj0.h().o(Arrays.asList(a), new mu((Object) vpcVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
            return;
        }
        TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
        tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
        tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
        tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
        tL_inputStorePaymentStarsTopup2.spend_purpose_peer = inputPeer;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup2;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = by0.u(F(), false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getPaymentForm, new lc8((Object) this, (Object) vpcVar, (Object) tL_inputInvoiceStars, (byte) 23));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final vpc vpcVar) {
        int i;
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final k0c F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new rh7((Object) this, (Object) vpcVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = qi3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = pk7.u1(this.a).q1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = by0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new RequestDelegate() { // from class: o7b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final a9b a9bVar = a9b.this;
                    final vpc vpcVar2 = vpcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final k0c k0cVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    bm.g3(new Runnable() { // from class: s7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final vpc vpcVar3 = vpcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                a9b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                vpcVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject4;
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                                i2++;
                                j3 += tL_labeledPrice.amount;
                            }
                            final a9b a9bVar2 = a9b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(a9bVar2.a);
                            final Context context4 = context3;
                            final k0c k0cVar2 = k0cVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() { // from class: a8b
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final a9b a9bVar3 = a9b.this;
                                    final vpc vpcVar4 = vpcVar3;
                                    final Context context5 = context4;
                                    final k0c k0cVar3 = k0cVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    bm.g3(new Runnable() { // from class: f8b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            d96 d96Var;
                                            int i3;
                                            a9b a9bVar4 = a9b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            vpc vpcVar5 = vpcVar4;
                                            Context context6 = context5;
                                            k0c k0cVar4 = k0cVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            j41 Y = (R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R);
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!pk7.u1(a9bVar4.a).l5()) {
                                                            vpcVar5.a(Boolean.FALSE, null);
                                                            a9b.d0(context6, k0cVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            uab uabVar = new uab(context6, k0cVar4, j7, 6, str4, new rn1((Object) a9bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) vpcVar5, (byte) 5), 0L);
                                                            uabVar.setOnDismissListener(new z7b((byte) 1, vpcVar5, zArr));
                                                            uabVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        vpcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                vpcVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new x7b(a9bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            a9bVar4.Q(true);
                                            vpcVar5.a(Boolean.TRUE, null);
                                            wk0 b = yk0.a(a9bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                pk7.u1(a9bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            pk7.u1(a9bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.L1;
                                            if (launchActivity == null || (d96Var = launchActivity.w0) == null) {
                                                return;
                                            }
                                            d96Var.c(true);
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
        fc7 fc7Var = (fc7) list.get(0);
        long E0 = fc7.E0(fc7Var.k);
        int i = this.a;
        if (E0 >= 0) {
            pk7.u1(i).h3(pk7.u1(i).Z1(Long.valueOf(E0)), 0, true, null);
        } else {
            pk7.u1(i).g3(0, -E0, true);
        }
        j41.b0(LaunchActivity.T()).Q(R.raw.error, 36, fbb.U0(TextUtils.concat(wi6.G((int) fc7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", wi6.G((int) fc7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final vpc vpcVar) {
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final k0c F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new xt0(this, vpcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = qi3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = pk7.u1(this.a).l1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = by0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
        tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
        tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() { // from class: w7b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final a9b a9bVar = a9b.this;
                final vpc vpcVar2 = vpcVar;
                final Context context3 = context2;
                final k0c k0cVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                bm.g3(new Runnable() { // from class: c8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        d96 d96Var;
                        final a9b a9bVar2 = a9b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final vpc vpcVar3 = vpcVar2;
                        Context context4 = context3;
                        k0c k0cVar2 = k0cVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        j41 Y = (R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R);
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!pk7.u1(a9bVar2.a).l5()) {
                                        vpcVar3.a(Boolean.FALSE, null);
                                        a9b.d0(context4, k0cVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        uab uabVar = new uab(context4, k0cVar2, j6, 6, str2, new Runnable() { // from class: h8b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                a9b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, vpcVar3);
                                            }
                                        }, 0L);
                                        uabVar.setOnDismissListener(new z7b((byte) 2, vpcVar3, zArr));
                                        uabVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    vpcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            vpcVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new x7b(a9bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        a9bVar2.D = false;
                        a9bVar2.E = true;
                        a9bVar2.G = 0L;
                        a9bVar2.U();
                        a9bVar2.M(j7);
                        a9bVar2.Q(true);
                        vpcVar3.a(Boolean.TRUE, null);
                        wk0 b = yk0.a(a9bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            pk7.u1(a9bVar2.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        pk7.u1(a9bVar2.a).a4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity == null || (d96Var = launchActivity.w0) == null) {
                            return;
                        }
                        d96Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new zb9((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final mfa mfaVar) {
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final k0c F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: h7b
                @Override // java.lang.Runnable
                public final void run() {
                    a9b a9bVar = a9b.this;
                    boolean z3 = a9bVar.e;
                    mfa mfaVar2 = mfaVar;
                    if (z3) {
                        a9bVar.g(starGift, z, z2, j, tL_textWithEntities, mfaVar2);
                    } else {
                        a9b.c("NO_BALANCE");
                        mfaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = qi3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = pk7.u1(this.a).l1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = by0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new RequestDelegate() { // from class: i7b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final a9b a9bVar = a9b.this;
                final mfa mfaVar2 = mfaVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final k0c k0cVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                bm.g3(new Runnable() { // from class: v7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final mfa mfaVar3 = mfaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            a9b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            mfaVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject2;
                        TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                        tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
                        tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGift2;
                        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                            i++;
                            j3 += tL_labeledPrice.amount;
                        }
                        final a9b a9bVar2 = a9b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(a9bVar2.a);
                        final Context context4 = context3;
                        final k0c k0cVar2 = k0cVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() { // from class: b8b
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final a9b a9bVar3 = a9b.this;
                                final mfa mfaVar4 = mfaVar3;
                                final Context context5 = context4;
                                final k0c k0cVar3 = k0cVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                bm.g3(new Runnable() { // from class: m7b
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        d96 d96Var;
                                        ?? r10;
                                        a9b a9bVar4 = a9b.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        mfa mfaVar5 = mfaVar4;
                                        Context context6 = context5;
                                        k0c k0cVar4 = k0cVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e R = LaunchActivity.R();
                                        j41 Y = (R == null || R.visibleDialog != null) ? j41.Y() : j41.b0(R);
                                        if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!pk7.u1(a9bVar4.a).l5()) {
                                                        mfaVar5.a(Boolean.FALSE, null);
                                                        a9b.d0(context6, k0cVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        uab uabVar = new uab(context6, k0cVar4, j7, 6, str5, new d8b(a9bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, mfaVar5), 0L);
                                                        uabVar.setOnDismissListener(new bg(mfaVar5, zArr, (byte) 16));
                                                        uabVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    mfaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    mfaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            mfaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new x7b(a9bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        a9bVar4.D = false;
                                        a9bVar4.E = true;
                                        a9bVar4.G = 0L;
                                        a9bVar4.U();
                                        a9bVar4.M(j8);
                                        a9bVar4.Q(true);
                                        mfaVar5.a(Boolean.TRUE, null);
                                        wk0 b = yk0.a(a9bVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            pk7.u1(a9bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = bm.W2(wi6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull N0 = pk7.u1(a9bVar4.a).N0(j9);
                                            if (N0 != null) {
                                                N0.stargifts_count++;
                                                N0.flags2 |= 262144;
                                                pk7.u1(a9bVar4.a).e4(N0);
                                            }
                                            if (R instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) R;
                                                if (profileActivity.a() == j8) {
                                                    o09 o09Var = profileActivity.O;
                                                    if (o09Var != null) {
                                                        o09Var.S1(true);
                                                        profileActivity.O.l1(14);
                                                        r10 = 0;
                                                        profileActivity.x3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    j41 b0 = j41.b0(R);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = wi6.M0(2131744590, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = bm.W2(wi6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new rh7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            R.presentFragment(profileActivity2);
                                        } else if ((R instanceof zv1) && ((zv1) R).a() == j8) {
                                            j41 b02 = j41.b0(R);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = wi6.M0(2131744590, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = bm.W2(wi6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            xw7 f = xw7.f(a9bVar4.a);
                                            int i3 = xw7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            xw7.f(a9bVar4.a).k(xw7.t, Long.valueOf(j8), bool);
                                            zv1 fa = zv1.fa(j8);
                                            fa.whenFullyVisible(new zb9((Object) fa, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            R.presentFragment(fa);
                                        }
                                        pk7.u1(a9bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.L1;
                                        if (launchActivity == null || (d96Var = launchActivity.w0) == null) {
                                            return;
                                        }
                                        d96Var.c(true);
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
            new uab(launchActivity, null, j, 4, str, new vc((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        b41 K = j41.b0(T2).K(R.raw.stars_topup, wi6.M0(2131744445, null), wi6.M0(2131744444, null), new g4b((byte) 3));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TLMethod_account_toggleNoPaidMessagesException tLMethod_account_toggleNoPaidMessagesException = new TLMethod_account_toggleNoPaidMessagesException();
        int i = this.a;
        tLMethod_account_toggleNoPaidMessagesException.user_id = pk7.u1(i).q1(j);
        if (j2 != 0) {
            tLMethod_account_toggleNoPaidMessagesException.parent_peer = pk7.u1(i).l1(j2);
        }
        tLMethod_account_toggleNoPaidMessagesException.refund_charged = z;
        tLMethod_account_toggleNoPaidMessagesException.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_toggleNoPaidMessagesException, new RequestDelegate() { // from class: g8b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.g3(new xl7(a9b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, vpc vpcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        k0c F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = znc.t0;
            byte b = 0;
            boolean[] zArr = {false};
            n8b n8bVar = new n8b(this, j, i, zArr, vpcVar, context2, F, chatInvite, str);
            c7b c7bVar = new c7b(this, zArr, vpcVar);
            ry0 g = nu9.g(1, F, context2, false);
            LinearLayout i2 = nu9.i(context2, 1);
            i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new lab(context2, 40, 0), n6f.c(-1.0f, -1));
            mf0 mf0Var = new mf0(context2);
            mf0Var.setRoundRadius(bm.M(80.0f));
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            ad0Var.A = true;
            ad0Var.n = (byte) 0;
            ad0Var.m = false;
            ad0.a(str2, null, null, ad0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                mf0Var.n(gu5.i(uf4.y(photo.sizes, bm.M(80.0f), false, null, false), chatInvite.photo), "80_80", ad0Var, chatInvite);
            } else {
                mf0Var.setImageDrawable(ad0Var);
            }
            frameLayout.addView(mf0Var, n6f.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i3 = p0c.b5;
            r1c.x(frameLayout, drawable, i3, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, n6f.e(26, 26, 17));
            imageView.setTranslationX(bm.M(26.0f));
            imageView.setTranslationY(bm.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, n6f.e(26, 26, 17));
            imageView2.setTranslationX(bm.M(26.0f));
            imageView2.setTranslationY(bm.M(26.0f));
            tab tabVar = new tab(i, F, context2);
            bdf.a(tabVar);
            tabVar.setOnClickListener(new z9b(tabVar, b));
            frameLayout.addView(tabVar, n6f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            i2.addView(frameLayout, n6f.r(-1, xw7.B1, 7));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(bm.o());
            int i4 = p0c.d5;
            vu8.y(textView, i4, F, null, 2131744493);
            textView.setGravity(17);
            TextView j2 = nu9.j(i2, textView, n6f.t(-2, -2, 1, 0, 8, 0, 0), context2);
            j2.setTextSize(1, 14.0f);
            r1c.X(j2, i4, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i5 = tL_starsSubscriptionPricing.period;
            if (i5 == 2592000) {
                j2.setText(bm.W2(wi6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                j2.setText(bm.W2(wi6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i5 == 300 ? "5 minutes" : "a minute")));
            }
            j2.setMaxWidth(in5.a(j2.getText(), j2.getPaint()));
            j2.setGravity(17);
            i2.addView(j2, n6f.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView2 = new TextView(context2);
                textView2.setTextSize(1, 14.0f);
                r1c.X(textView2, i4, F);
                textView2.setText(sy3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setGravity(17);
                i2.addView(textView2, n6f.t(-2, -2, 1, 0, 6, 0, 22));
            }
            l61 l61Var = new l61(F, context2, true);
            l61Var.i(wi6.M0(2131744502, null), false, true);
            i2.addView(l61Var, n6f.o(-1, 48));
            ud6 ud6Var = new ud6(context2, F);
            ud6Var.setText(bm.R2(wi6.M0(2131744501, null), -1, 0, new gh1(context2, (byte) 19), null));
            ud6Var.setGravity(17);
            ud6Var.setTextSize(1, 13.0f);
            r1c.X(ud6Var, p0c.v6, F);
            r1c.G(ud6Var, p0c.Rc, F);
            i2.addView(ud6Var, n6f.t(-1, -2, 49, 14, 14, 14, 6));
            g.N = i2;
            l61Var.setOnClickListener(new p25(n8bVar, g, l61Var, (byte) 22));
            g.setOnDismissListener(new qk8(c7bVar, (byte) 9));
            g.H(i3);
            e T2 = LaunchActivity.T();
            if (!bm.S1() && T2 != null && !bm.w1(T2)) {
                g.U(T2);
            }
            g.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = xw7.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            xw7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            xw7.f(i2).k(i, new Object[0]);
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
            r8b r8bVar = (r8b) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < r8bVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) r8bVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final fc7 fc7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (fc7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = fc7.E0(fc7Var.k);
        final int i1 = fc7Var.i1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) fc7Var.k.media;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
        int i = this.a;
        tLMethod_messages_editMessage.peer = pk7.u1(i).l1(E0);
        tLMethod_messages_editMessage.flags |= 32768;
        tLMethod_messages_editMessage.schedule_date = fc7Var.k.date;
        tLMethod_messages_editMessage.id = i1;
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
        tLMethod_messages_editMessage.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_editMessage, new RequestDelegate() { // from class: i8b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.g3(new uk7(a9b.this, tLObject, runnable, tL_error, z, E0, i1, fc7Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            TLMethod_payments_getStarsStatus tLMethod_payments_getStarsStatus = new TLMethod_payments_getStarsStatus();
            tLMethod_payments_getStarsStatus.ton = this.b;
            tLMethod_payments_getStarsStatus.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsStatus, new nwa(this, runnable, (byte) 6));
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
        ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsGiftOptions(), new e8b(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsGiveawayOptions(), new e8b(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsTopupOptions(), new e8b(this, (byte) 1));
        return this.j;
    }

    public final long x(fc7 fc7Var) {
        Long l;
        y8b y8bVar = this.B;
        if (y8bVar != null && y8bVar.a.equals(t8b.b(fc7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long D1 = fc7Var == null ? null : fc7Var.D1();
        if (D1 != null) {
            return D1.longValue();
        }
        Long z1 = pk7.u1(this.a).z1();
        if (z1 != null) {
            return z1.longValue();
        }
        return 0L;
    }

    public final long y(t8b t8bVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        y8b y8bVar = this.B;
        if (y8bVar != null && y8bVar.a.equals(t8bVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(qi3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long z1 = pk7.u1(this.a).z1();
        if (z1 != null) {
            return z1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, cqc cqcVar) {
        TLMethod_account_getPaidMessagesRevenue tLMethod_account_getPaidMessagesRevenue = new TLMethod_account_getPaidMessagesRevenue();
        int i = this.a;
        tLMethod_account_getPaidMessagesRevenue.user_id = pk7.u1(i).q1(j);
        if (j2 != 0) {
            tLMethod_account_getPaidMessagesRevenue.parent_peer = pk7.u1(i).l1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPaidMessagesRevenue, new di1(cqcVar, (byte) 2));
    }
}
