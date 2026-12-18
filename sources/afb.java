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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class afb {
    public static volatile afb[][] S = (afb[][]) Array.newInstance((Class<?>) afb.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public yeb B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public veb N;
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

    public afb(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static f6c F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static afb I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, jk jkVar) {
        return jkVar == null || u(i, jkVar.a).p().b >= jkVar.b;
    }

    public static void c(String str) {
        e Q = LaunchActivity.Q();
        ((Q == null || Q.visibleDialog != null) ? d51.Y() : d51.b0(Q)).Q(R.raw.error, 36, d51.W(str)).j();
    }

    public static void d0(Context context, f6c f6cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(2131744584, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131744585, null);
        y40.v(null, 2131747437, alertDialog$Builder, null);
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
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.L1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static afb t(int i) {
        return v(i, false);
    }

    public static afb u(int i, kk kkVar) {
        return v(i, kkVar == kk.b);
    }

    public static afb v(int i, boolean z) {
        afb afbVar;
        afb afbVar2 = S[z ? 1 : 0][i];
        if (afbVar2 != null) {
            return afbVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            afbVar = S[z ? 1 : 0][i];
            if (afbVar == null) {
                afb[] afbVarArr = S[z ? 1 : 0];
                afb afbVar3 = new afb(i, z);
                afbVarArr[i] = afbVar3;
                afbVar = afbVar3;
            }
        }
        return afbVar;
    }

    public final long A(int i, long j) {
        yeb yebVar = this.B;
        if (yebVar == null) {
            return 0L;
        }
        teb tebVar = yebVar.a;
        if (tebVar.a == j && tebVar.b == i && yebVar.l) {
            return yebVar.h;
        }
        return 0L;
    }

    public final long B(ug7 ug7Var) {
        TLRPC.Message message;
        if (ug7Var == null || (message = ug7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || ug7Var.p3()) && ug7Var.k.fwd_from != null) ? A(ug7Var.k.fwd_from.saved_from_msg_id, ug7Var.a1()) : A(ug7Var.f1(), ug7.B0(ug7Var.k));
    }

    public final qeb C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        qeb qebVar = (qeb) longSparseArray.get(j);
        if (qebVar != null || !z) {
            return qebVar;
        }
        qeb qebVar2 = new qeb(this.a, j);
        longSparseArray.put(j, qebVar2);
        return qebVar2;
    }

    public final reb D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        reb rebVar = (reb) longSparseArray.get(j);
        if (rebVar != null || !z) {
            return rebVar;
        }
        reb rebVar2 = new reb(this.a, j, true);
        longSparseArray.put(j, rebVar2);
        return rebVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, yvc yvcVar) {
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        f6c F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new ru0((Object) this, (Object) yvcVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ep7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = ty0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new x9b(this, yvcVar, (byte) 3));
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

    public final void H(long j, yvc yvcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            yvcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new vk7((Object) this, j, (Object) yvcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, yvc yvcVar) {
        ee eeVar = new ee(3, null, a.b);
        eeVar.r(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new xv0((Object) this, (Object) eeVar, (Object) inputSavedStarGift, (Object) yvcVar, (byte) 23));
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
        reb D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        qeb qebVar = (qeb) this.K.get(j);
        if (qebVar != null) {
            qebVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            reb D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            qeb qebVar = (qeb) this.K.get(j);
            if (qebVar != null) {
                qebVar.g();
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
            if (((reb) longSparseArray.valueAt(i)).j(str)) {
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
            qeb qebVar = (qeb) longSparseArray2.valueAt(i2);
            reb rebVar = qebVar.g;
            boolean z = rebVar != null && rebVar.j(str);
            Iterator it = qebVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((reb) it.next()).j(str);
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
        ep7.s1(i).k4(arrayList2, true);
        ep7.s1(i).d4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new in((byte) 14)), new in((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new in((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        v18.f(i).k(v18.I3, new Object[0]);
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
                sr7 a0 = sr7.a0(i);
                a0.a.b(new kq7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        ep7.s1(i).k4(tL_starGifts.users, false);
        ep7.s1(i).d4(tL_starGifts.chats, false);
        sr7.a0(i).q1(tL_starGifts.users, tL_starGifts.chats, true, true);
        arrayList.clear();
        arrayList.addAll(tL_starGifts.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new in((byte) 17)), new in((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new in((byte) 19)));
        this.F = tL_starGifts.hash;
        this.G = System.currentTimeMillis();
        v18.f(i).k(v18.I3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        sr7 a02 = sr7.a0(i);
        a02.a.b(new kq7(a02, arrayList4, i3, j));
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
                nx9 nx9Var = new nx9(this, (byte) 11);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new u2a(nx9Var, (byte) 4));
                return;
            }
            uva uvaVar = new uva(this, (byte) 9);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            sr7 a0 = sr7.a0(i);
            a0.a.b(new uf8((Object) a0, (Object) arrayList3, (Object) arrayList2, (Object) arrayList, (Object) uvaVar, (byte) 29));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new deb(this, (byte) 0));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new q42(this, i, (byte) 6));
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
    public final void X(ug7 ug7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, yvc yvcVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        jz0 jz0Var;
        dr9 dr9Var;
        leb lebVar;
        ug7 ug7Var2;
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
        mgb mgbVar;
        ViewGroup viewGroup4;
        qy5 qy5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        ep7.s1(this.a).k4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        f6c F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new aaa(this, runnable, ug7Var, inputInvoice, tL_payments_paymentFormStars, yvcVar, (byte) 10));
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
            if (ug7Var == null || ug7Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = ug7Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? ug7.B0(message3) : gl3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User X12 = ep7.s1(i8).X1(Long.valueOf(j4));
                String r = muc.r(X12);
                z2 = !muc.v(X12);
                str = r;
                z = false;
                j2 = j3;
            } else {
                ep7 s1 = ep7.s1(i8);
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
            leb lebVar2 = new leb(this, j5, zArr, yvcVar, context2, F, z2, str, ug7Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            dr9 dr9Var2 = new dr9(this, zArr, yvcVar);
            jz0 i11 = le9.i(1, F, context2, false);
            TLRPC.User X13 = ep7.s1(i10).X1(Long.valueOf(j4));
            LinearLayout k = le9.k(context2, 1);
            k.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new lgb(context2, 40, 0), zdf.c(-1.0f, -1));
            if (ug7Var == null || (message2 = ug7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                jz0Var = i11;
                dr9Var = dr9Var2;
                lebVar = lebVar2;
                ug7Var2 = ug7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    xf0 xf0Var = new xf0(context2);
                    xf0Var.setRoundRadius(cm.M(18.0f));
                    xf0Var.q(qy5.p(vid.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(xf0Var, zdf.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, zdf.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(cm.q1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(fhb.c1("XTR ".concat(on6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(cm.M(5.33f), 0, cm.M(5.33f), 0);
                    textView.setBackground(j6c.Y(cm.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = cm.M(20.0f);
                    int i12 = j6c.b5;
                    ShapeDrawable Y = j6c.Y(M, j6c.u0(i12, F));
                    i7c M2 = m7c.M(i12);
                    frameLayout3.setBackground(Y);
                    m7c.j(frameLayout3, Y, M2, null, F);
                    frameLayout3.setPadding(cm.M(1.33f), cm.M(1.33f), cm.M(1.33f), cm.M(1.33f));
                    frameLayout3.addView(textView, zdf.r(-2, 16, v18.D1));
                    frameLayout2.addView(frameLayout3, zdf.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    tgb tgbVar = new tgb(i10, F, context2);
                    nkf.a(tgbVar);
                    tgbVar.setOnClickListener(new zfb(tgbVar, r2));
                    viewGroup.addView(tgbVar, zdf.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    k.addView(viewGroup, zdf.r(-1, v18.B1, 7));
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(r2, f);
                    textView2.setTypeface(cm.o());
                    int i13 = j6c.d5;
                    m7c.X(textView2, i13, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = on6.M0(2131744639, null);
                        }
                        textView2.setText(m14.m(M0, textView2.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        textView2.setText(m14.m(webDocument != null ? str4 : on6.M0(2131744646, null), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    v18.i(textView2);
                    textView2.setGravity(17);
                    k.addView(textView2, zdf.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout k2 = le9.k(context2, 0);
                        int M3 = cm.M(28.0f);
                        int i14 = j6c.U6;
                        Drawable Y2 = j6c.Y(M3, j6c.u0(i14, F));
                        i7c M4 = m7c.M(i14);
                        k2.setBackground(Y2);
                        m7c.j(k2, Y2, M4, null, F);
                        xf0 xf0Var2 = new xf0(context2);
                        xf0Var2.setRoundRadius(cm.M(14.0f));
                        ld0 ld0Var = new ld0((f6c) null);
                        ld0Var.q(X13);
                        xf0Var2.g(X13, ld0Var);
                        k2.addView(xf0Var2, zdf.o(28, 28));
                        TextView textView3 = new TextView(context2);
                        textView3.setTextSize(r2, 13.0f);
                        m7c.X(textView3, j6c.A6, F);
                        textView3.setText(muc.r(X13));
                        k2.addView(textView3, zdf.t(-2, -2, 16, 6, 0, 10, 0));
                        k.addView(k2, zdf.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView4 = new TextView(context2);
                    textView4.setTextSize(r2, 14.0f);
                    m7c.X(textView4, i13, F);
                    if (ug7Var2 == null && (message = ug7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long B0 = ug7.B0(message);
                        TLRPC.Message message4 = ug7Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            B0 = gl3.n(peer);
                        }
                        if (B0 < 0 && ug7Var2.a1() > 0 && (X1 = ep7.s1(i10).X1(Long.valueOf(ug7Var2.a1()))) != null && X1.bot) {
                            B0 = X1.id;
                        }
                        if (B0 >= 0) {
                            TLRPC.User X14 = ep7.s1(i10).X1(Long.valueOf(B0));
                            str2 = muc.r(X14);
                            if (X14 != null && X14.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) ug7Var2.k.media;
                                i3 = 0;
                                int i15 = 0;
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
                                        i15++;
                                    }
                                }
                                if (i3 != 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i15 == r2) {
                                        G4 = on6.M0(2131744655, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = on6.G(i15, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = on6.G(i16, str3, objArr);
                                } else if (i15 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i17 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = on6.M0(2131744654, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = on6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = on6.G(i17, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i18 = (int) j5;
                                    if (i15 == r2) {
                                        G = on6.M0(2131744655, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = on6.G(i15, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M03 = i3 == r2 ? on6.M0(2131744654, null) : on6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M03;
                                    objArr3[2] = str2;
                                    G2 = on6.G(i18, str5, objArr3);
                                }
                                textView4.setText(cm.V2(G2));
                            }
                        } else {
                            TLRPC.Chat M04 = ep7.s1(i10).M0(Long.valueOf(-B0));
                            str2 = M04 != null ? M04.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) ug7Var2.k.media;
                        i3 = 0;
                        int i152 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView4.setText(cm.V2(G2));
                    } else if (i <= 0) {
                        String r3 = muc.r(X13);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView4.setText(cm.V2(on6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = muc.r(X13);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView4.setText(cm.V2(on6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView4.setMaxWidth(pr5.a(textView4.getText(), textView4.getPaint()));
                    textView4.setGravity(17);
                    k.addView(textView4, zdf.t(-2, -2, 1, 0, 6, 0, 18));
                    f71 f71Var = new f71(F, context2, r2);
                    if (i <= 0) {
                        f71Var.i(fhb.b1(cm.V2(on6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        f71Var.i(fhb.b1(cm.V2(on6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    k.addView(f71Var, zdf.c(48.0f, -1));
                    mi6 mi6Var = new mi6(context2, F);
                    m7c.X(mi6Var, j6c.t6, F);
                    m7c.G(mi6Var, j6c.Rc, F);
                    mi6Var.setTextSize(r2, 14.0f);
                    mi6Var.setText(cm.Q2(on6.M0(i <= 0 ? 2131744643 : 2131744650, null), -1, 0, new di1(context2, (byte) 20), null));
                    mi6Var.setGravity(17);
                    k.addView(mi6Var, zdf.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    jz0 jz0Var2 = jz0Var;
                    jz0Var2.Q = k;
                    f71Var.setOnClickListener(new i65(lebVar, jz0Var2, f71Var, (byte) 23));
                    jz0Var2.setOnDismissListener(new rp8(dr9Var, (byte) 10));
                    jz0Var2.D();
                    jz0Var2.show();
                }
                xf0 xf0Var3 = new xf0(context2);
                xf0Var3.setRoundRadius(cm.M(80.0f));
                ld0 ld0Var2 = new ld0((f6c) null);
                ld0Var2.q(X13);
                xf0Var3.g(X13, ld0Var2);
                viewGroup5.addView(xf0Var3, zdf.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                mgb mgbVar2 = new mgb(context2, context2);
                mgbVar2.setRoundRadius(cm.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) ug7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    jz0Var = i11;
                    dr9Var = dr9Var2;
                    lebVar = lebVar2;
                    ug7Var2 = ug7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        qy5Var = qy5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, ug7Var.k);
                        mgbVar = mgbVar2;
                        dr9Var = dr9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                mgbVar = mgbVar2;
                                dr9Var = dr9Var2;
                                qy5Var = qy5.i(kj4.x(messageMedia.photo.sizes, cm.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                mgbVar = mgbVar2;
                                dr9Var = dr9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    qy5Var = qy5.c(kj4.x(messageMedia.document.thumbs, cm.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            mgbVar = mgbVar2;
                            dr9Var = dr9Var2;
                        }
                        viewGroup4 = frameLayout;
                        qy5Var = null;
                        jz0Var = i11;
                        lebVar = lebVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        mgbVar2 = mgbVar;
                        mgbVar2.k(qy5Var, "80_80_b2", null, null, null, ug7Var);
                        ug7Var2 = ug7Var;
                    }
                    viewGroup4 = frameLayout;
                    jz0Var = i11;
                    lebVar = lebVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    mgbVar2 = mgbVar;
                    mgbVar2.k(qy5Var, "80_80_b2", null, null, null, ug7Var);
                    ug7Var2 = ug7Var;
                }
                viewGroup3.addView(mgbVar2, zdf.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            tgb tgbVar2 = new tgb(i10, F, context2);
            nkf.a(tgbVar2);
            tgbVar2.setOnClickListener(new zfb(tgbVar2, r2));
            viewGroup.addView(tgbVar2, zdf.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            k.addView(viewGroup, zdf.r(-1, v18.B1, 7));
            TextView textView22 = new TextView(context2);
            textView22.setTextSize(r2, f);
            textView22.setTypeface(cm.o());
            int i132 = j6c.d5;
            m7c.X(textView22, i132, F);
            if (i <= 0) {
            }
            v18.i(textView22);
            textView22.setGravity(17);
            k.addView(textView22, zdf.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView42 = new TextView(context2);
            textView42.setTextSize(r2, 14.0f);
            m7c.X(textView42, i132, F);
            if (ug7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView42.setMaxWidth(pr5.a(textView42.getText(), textView42.getPaint()));
            textView42.setGravity(17);
            k.addView(textView42, zdf.t(-2, -2, 1, 0, 6, 0, 18));
            f71 f71Var2 = new f71(F, context2, r2);
            if (i <= 0) {
            }
            k.addView(f71Var2, zdf.c(48.0f, -1));
            mi6 mi6Var2 = new mi6(context2, F);
            m7c.X(mi6Var2, j6c.t6, F);
            m7c.G(mi6Var2, j6c.Rc, F);
            mi6Var2.setTextSize(r2, 14.0f);
            mi6Var2.setText(cm.Q2(on6.M0(i <= 0 ? 2131744643 : 2131744650, null), -1, 0, new di1(context2, (byte) 20), null));
            mi6Var2.setGravity(17);
            k.addView(mi6Var2, zdf.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            jz0 jz0Var22 = jz0Var;
            jz0Var22.Q = k;
            f71Var2.setOnClickListener(new i65(lebVar, jz0Var22, f71Var2, (byte) 23));
            jz0Var22.setOnDismissListener(new rp8(dr9Var, (byte) 10));
            jz0Var22.D();
            jz0Var22.show();
        }
    }

    public final void Y(final ug7 ug7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final yvc yvcVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final f6c F = F();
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
            if (ug7Var != null) {
                TLRPC.Message message = ug7Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? ug7.B0(message) : gl3.n(peer);
                if (j < 0 && ug7Var.a1() > 0 && (X1 = ep7.s1(this.a).X1(Long.valueOf(ug7Var.a1()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = muc.r(ep7.s1(i2).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j3));
                str = M0 == null ? "" : M0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tL_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: ndb
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final afb afbVar = afb.this;
                    final yvc yvcVar2 = yvcVar;
                    final ug7 ug7Var2 = ug7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final f6c f6cVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    cm.f3(new Runnable() { // from class: qdb
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            ug7 ug7Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            vd6 vd6Var;
                            TLRPC.Message message2;
                            afb afbVar2 = afb.this;
                            TLObject tLObject2 = tLObject;
                            yvc yvcVar3 = yvcVar2;
                            ug7 ug7Var4 = ug7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            f6c f6cVar2 = f6cVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e Q = LaunchActivity.Q();
                            d51 Y = (Q == null || Q.visibleDialog != null) ? d51.Y() : d51.b0(Q);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    ug7Var3 = ug7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!ep7.s1(afbVar2.a).j5()) {
                                            yvcVar3.a(Boolean.FALSE);
                                            afb.d0(context3, f6cVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            ugb ugbVar = new ugb(context3, f6cVar2, j6, 0, str6, new aaa(afbVar2, zArr, ug7Var4, inputInvoice3, tL_payments_paymentFormStars3, yvcVar3, (byte) 9), j7);
                                            ugbVar.setOnDismissListener(new qz0(yvcVar3, zArr));
                                            ugbVar.show();
                                            return;
                                        }
                                    }
                                    ug7Var3 = ug7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                        JSONObject u = ty0.u(f6cVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                            tL_payments_getPaymentForm.flags |= 1;
                                        }
                                        tL_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(afbVar2.a).sendRequest(tL_payments_getPaymentForm, new hp0((Object) afbVar2, (Object) ug7Var3, (Object) inputInvoice3, (Object) yvcVar3, (Object) Y, (byte) 18));
                                        return;
                                    }
                                }
                                yvcVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, on6.a0(null, null, 2131743400, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (ug7Var3 != null) {
                                    TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                                    tL_messages_getExtendedMedia.peer = ep7.s1(afbVar2.a).j1(j7);
                                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(ug7Var3.f1()));
                                    ConnectionsManager.getInstance(afbVar2.a).sendRequest(tL_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            yvcVar3.a(Boolean.TRUE);
                            Utilities.d.b(new xdb(afbVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (ug7Var4 != null && (message2 = ug7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = y40.e(context3, R.drawable.star_small_inner);
                                String M02 = on6.M0(2131744612, null);
                                SpannableStringBuilder V2 = cm.V2(on6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                t41 t41Var = new t41(Y.X(), Y.c);
                                t41Var.a.setImageDrawable(e);
                                t41Var.b.setText(M02);
                                t41Var.c.setText(V2);
                                Y.b(t41Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, on6.M0(2131744576, null), cm.V2(on6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null && (vd6Var = launchActivity.z0) != null) {
                                        vd6Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        afbVar2.Q(true);
                                    }
                                    if (ug7Var4 == null) {
                                        TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia2 = new TLRPC.TL_messages_getExtendedMedia();
                                        tL_messages_getExtendedMedia2.peer = ep7.s1(afbVar2.a).j1(j7);
                                        tL_messages_getExtendedMedia2.id.add(Integer.valueOf(ug7Var4.f1()));
                                        ConnectionsManager.getInstance(afbVar2.a).sendRequest(tL_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, on6.M0(2131744678, null), cm.V2(on6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.L1;
                            if (launchActivity != null) {
                                vd6Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            afbVar2.Q(true);
                            if (ug7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, rvc rvcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        f6c F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new vl7(this, rvcVar, j, str2, context, F, chatInvite, str));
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
            int f1 = ((ug7) obj).f1();
            hashSet.add(Integer.valueOf(f1));
            if (this.Q.remove(Integer.valueOf(f1))) {
                this.R.put(Integer.valueOf(f1), new eza((Object) this, (Object) hashSet, (Object) runnable, (byte) 14));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        khc khcVar = ep7.s1(i).m4;
        TLRPC.TL_forumTopic f = khcVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            cu6 cu6Var = khcVar.a;
            if (((ArrayList) cu6Var.f(j)) != null) {
                khcVar.getMessagesStorage().G1(khcVar.getConnectionsManager().getCurrentTime(), -j, (List) cu6Var.f(j), true);
            }
            v18.f(i).k(v18.R3, Long.valueOf(j2));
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
    public final void b(ug7 ug7Var) {
        boolean z;
        wc4 wc4Var;
        e S2;
        veb vebVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = ug7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || ug7.h3(message)) {
                return;
            }
            veb vebVar2 = this.N;
            if (vebVar2 == null || vebVar2.g <= 0 || !vebVar2.m || vebVar2.n || vebVar2.o) {
                if (!ek.a0(this.a, ug7.B0(ug7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(ug7.B0(ug7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(ug7.B0(ug7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int f1 = ug7Var.f1();
                if (z) {
                    this.Q.add(Integer.valueOf(f1));
                }
                long B0 = ug7.B0(ug7Var.k);
                va vaVar = new va((byte) 8, this, z);
                wc4Var = new wc4((Object) this, z, f1, (byte) 5);
                S2 = LaunchActivity.S();
                vebVar = this.N;
                if (vebVar != null && (vebVar.o || vebVar.n)) {
                    this.N = null;
                    vebVar = null;
                }
                if (vebVar == null) {
                    if (S2 == null || S2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        veb vebVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (vebVar3.b == B0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (S2 != null || S2.isRemovingFromStack()) {
                    wc4Var.run();
                }
                veb vebVar4 = this.N;
                if (vebVar4 == null) {
                    vebVar4 = new veb(S2, B0);
                    this.N = vebVar4;
                }
                u41 u41Var = vebVar4.e;
                q41 q41Var = vebVar4.d;
                ueb uebVar = vebVar4.p;
                if (vebVar4.n || vebVar4.o) {
                    wc4Var.run();
                    return;
                }
                vebVar4.g += r15;
                vebVar4.k.add(ug7Var);
                vebVar4.h += j;
                vebVar4.i = vaVar;
                vebVar4.j.add(wc4Var);
                if (vebVar4.m && !z) {
                    vebVar4.m = false;
                    cm.r(uebVar);
                    w41 w41Var = vebVar4.c;
                    w41Var.j = 5000;
                    w41Var.i(r15);
                    if (System.currentTimeMillis() - vebVar4.l > 500) {
                        u41Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        u41Var.setAlpha(0.0f);
                        u41Var.setVisibility(8);
                    }
                }
                zeb zebVar = vebVar4.f;
                if (zebVar != null && vebVar4.m) {
                    zebVar.b = 3000L;
                    cm.r(uebVar);
                    cm.g3(uebVar, 3000L);
                }
                ko koVar = q41Var.b;
                int i2 = vebVar4.g;
                if (i2 == 1) {
                    G = on6.M0(2131747309, null);
                    i = 0;
                } else {
                    i = 0;
                    G = on6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                koVar.setText(G);
                q41Var.c.setText(cm.V2(on6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) vebVar4.h))));
                q41Var.a.d();
                return;
            }
            z = true;
            int f12 = ug7Var.f1();
            if (z) {
            }
            long B02 = ug7.B0(ug7Var.k);
            va vaVar2 = new va((byte) 8, this, z);
            wc4Var = new wc4((Object) this, z, f12, (byte) 5);
            S2 = LaunchActivity.S();
            vebVar = this.N;
            if (vebVar != null) {
                this.N = null;
                vebVar = null;
            }
            if (vebVar == null) {
            }
            if (S2 != null) {
            }
            wc4Var.run();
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
            ((reb) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            qeb qebVar = (qeb) longSparseArray2.valueAt(i);
            reb rebVar = qebVar.g;
            if (rebVar != null) {
                rebVar.p(tL_starGiftUnique);
            }
            Iterator it = qebVar.h.values().iterator();
            while (it.hasNext()) {
                ((reb) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yeb c0(final ug7 ug7Var, final zw1 zw1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        teb b = teb.b(ug7Var);
        int i = this.a;
        afb v = v(i, false);
        Context q = q(zw1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = zw1Var.a();
            if (a >= 0) {
                str = muc.l(zw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = zw1Var.getMessagesController().M0(Long.valueOf(-a));
                if (M0 != null) {
                    str = M0.title;
                }
            }
            final byte b2 = 0;
            new ugb(q, zw1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: ieb
                public final /* synthetic */ afb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(ug7Var, zw1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(ug7Var, zw1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        yeb yebVar = this.B;
        if (yebVar == null || !yebVar.a.equals(b)) {
            yeb yebVar2 = this.B;
            if (yebVar2 != null) {
                yebVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            yeb yebVar3 = new yeb(this, b, ug7Var, zw1Var, z);
            this.B = yebVar3;
            yebVar3.n = l;
        }
        if (this.B.h + j > ep7.s1(i).q4.I2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new yeb(this, b, ug7Var, zw1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = zw1Var.a();
            if (a2 >= 0) {
                str2 = muc.l(zw1Var.getMessagesController().X1(Long.valueOf(a2)));
            } else {
                TLRPC.Chat M02 = zw1Var.getMessagesController().M0(Long.valueOf(-a2));
                str2 = M02 != null ? M02.title : "";
            }
            final byte b3 = 1;
            new ugb(q, zw1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: ieb
                public final /* synthetic */ afb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(ug7Var, zw1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(ug7Var, zw1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        yeb yebVar4 = this.B;
        if (ug7Var != null) {
            TLRPC.Message message = ug7Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = ug7Var.k;
                message2.reactions.reactions_as_tags = ug7.B0(message2) == ztc.h(ug7Var.K1).e();
                ug7Var.k.reactions.can_see_list = ug7Var.t3() || ug7Var.u3();
            }
            for (int i2 = 0; i2 < ug7Var.k.reactions.results.size(); i2++) {
                if (!(ug7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            web webVar = yebVar4.p;
            afb afbVar = yebVar4.q;
            int i3 = afbVar.a;
            q41 q41Var = yebVar4.e;
            ug7 ug7Var2 = yebVar4.b;
            if (!yebVar4.i || yebVar4.j) {
                boolean z4 = g31.a;
            } else {
                yebVar4.h += j;
                System.currentTimeMillis();
                q41Var.c.a();
                q41Var.c.c(cm.V2(on6.G((int) yebVar4.h, "StarsSentText", new Object[0])), true, true);
                if (yebVar4.m) {
                    yebVar4.f.b = 5000L;
                    cm.r(webVar);
                    cm.g3(webVar, 5000L);
                }
                int i4 = v18.q1;
                if (z3) {
                    yebVar4.l = true;
                    ug7Var2.f((int) j, yebVar4.c(), true);
                    afbVar.g += j;
                    v18.f(i3).k(i4, Long.valueOf(ug7.B0(ug7Var2.k)), Integer.valueOf(ug7Var2.f1()), ug7Var2.k.reactions);
                    v18.f(i3).k(v18.B3, new Object[0]);
                } else {
                    yebVar4.l = false;
                    TLRPC.Message message3 = ug7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = ug7Var2.k;
                        message4.reactions.reactions_as_tags = ug7.B0(message4) == ztc.h(ug7Var2.K1).e();
                        ug7Var2.k.reactions.can_see_list = ug7Var2.t3() || ug7Var2.u3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < ug7Var2.k.reactions.results.size(); i5++) {
                        if (ug7Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = ug7Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        ug7Var2.k.reactions.results.add(0, tL_reactionCount);
                        yebVar4.k--;
                    }
                    v18.f(i3).k(i4, Long.valueOf(ug7.B0(ug7Var2.k)), Integer.valueOf(ug7Var2.f1()), ug7Var2.k.reactions);
                    yebVar4.k += j;
                }
                q41Var.b.setText(yebVar4.d());
            }
            yeb yebVar5 = this.B;
            yebVar5.n = l;
            return yebVar5;
        }
        if (!z) {
            z3 = false;
            web webVar2 = yebVar4.p;
            afb afbVar2 = yebVar4.q;
            int i32 = afbVar2.a;
            q41 q41Var2 = yebVar4.e;
            ug7 ug7Var22 = yebVar4.b;
            if (yebVar4.i) {
            }
            boolean z42 = g31.a;
            yeb yebVar52 = this.B;
            yebVar52.n = l;
            return yebVar52;
        }
        z3 = true;
        web webVar22 = yebVar4.p;
        afb afbVar22 = yebVar4.q;
        int i322 = afbVar22.a;
        q41 q41Var22 = yebVar4.e;
        ug7 ug7Var222 = yebVar4.b;
        if (yebVar4.i) {
        }
        boolean z422 = g31.a;
        yeb yebVar522 = this.B;
        yebVar522.n = l;
        return yebVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, rvc rvcVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!ep7.s1(i).j5()) {
            e Q = LaunchActivity.Q();
            if (Q == null || Q.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            }
        }
        boolean z = ep7.s1(this.a).q4.v0.f && inputPeer != null;
        if ((!g31.b() && yj0.h().j()) || z) {
            if (!yj0.h().j()) {
                rvcVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            pa5 pa5Var = new pa5();
            pa5Var.c = "inapp";
            pa5Var.b = tL_starsTopupOption.store_product;
            lg9 a = pa5Var.a();
            pj4.b("StarsController.buy starts queryProductDetails");
            yj0.h().o(Arrays.asList(a), new ou((Object) rvcVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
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
        JSONObject u = ty0.u(F(), false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new nh8((Object) this, (Object) rvcVar, (Object) tL_inputInvoiceStars, (byte) 23));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final rvc rvcVar) {
        int i;
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final f6c F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new lm7((Object) this, (Object) rvcVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = gl3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = ep7.s1(this.a).o1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = ty0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: odb
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final afb afbVar = afb.this;
                    final rvc rvcVar2 = rvcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final f6c f6cVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    cm.f3(new Runnable() { // from class: sdb
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final rvc rvcVar3 = rvcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                afb.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                rvcVar3.a(Boolean.FALSE, null);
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
                            final afb afbVar2 = afb.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(afbVar2.a);
                            final Context context4 = context3;
                            final f6c f6cVar2 = f6cVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: zdb
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final afb afbVar3 = afb.this;
                                    final rvc rvcVar4 = rvcVar3;
                                    final Context context5 = context4;
                                    final f6c f6cVar3 = f6cVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    cm.f3(new Runnable() { // from class: eeb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            vd6 vd6Var;
                                            int i3;
                                            afb afbVar4 = afb.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            rvc rvcVar5 = rvcVar4;
                                            Context context6 = context5;
                                            f6c f6cVar4 = f6cVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            d51 Y = (Q == null || Q.visibleDialog != null) ? d51.Y() : d51.b0(Q);
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ep7.s1(afbVar4.a).j5()) {
                                                            rvcVar5.a(Boolean.FALSE, null);
                                                            afb.d0(context6, f6cVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            ugb ugbVar = new ugb(context6, f6cVar4, j7, 6, str4, new qo1((Object) afbVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) rvcVar5, (byte) 5), 0L);
                                                            ugbVar.setOnDismissListener(new ydb((byte) 1, rvcVar5, zArr));
                                                            ugbVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        rvcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                rvcVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, on6.a0(null, null, 2131743400, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new xdb(afbVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            afbVar4.Q(true);
                                            rvcVar5.a(Boolean.TRUE, null);
                                            il0 b = kl0.a(afbVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ep7.s1(afbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            ep7.s1(afbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.L1;
                                            if (launchActivity == null || (vd6Var = launchActivity.z0) == null) {
                                                return;
                                            }
                                            vd6Var.c(true);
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
        ug7 ug7Var = (ug7) list.get(0);
        long B0 = ug7.B0(ug7Var.k);
        int i = this.a;
        if (B0 >= 0) {
            ep7.s1(i).f3(ep7.s1(i).X1(Long.valueOf(B0)), 0, true, null);
        } else {
            ep7.s1(i).e3(0, -B0, true);
        }
        d51.b0(LaunchActivity.S()).Q(R.raw.error, 36, fhb.b1(TextUtils.concat(on6.G((int) ug7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", on6.G((int) ug7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final rvc rvcVar) {
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final f6c F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new pu0(this, rvcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = gl3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ep7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = ty0.u(F, false);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: wdb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final afb afbVar = afb.this;
                final rvc rvcVar2 = rvcVar;
                final Context context3 = context2;
                final f6c f6cVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                cm.f3(new Runnable() { // from class: beb
                    @Override // java.lang.Runnable
                    public final void run() {
                        vd6 vd6Var;
                        final afb afbVar2 = afb.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final rvc rvcVar3 = rvcVar2;
                        Context context4 = context3;
                        f6c f6cVar2 = f6cVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        d51 Y = (Q == null || Q.visibleDialog != null) ? d51.Y() : d51.b0(Q);
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!ep7.s1(afbVar2.a).j5()) {
                                        rvcVar3.a(Boolean.FALSE, null);
                                        afb.d0(context4, f6cVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        ugb ugbVar = new ugb(context4, f6cVar2, j6, 6, str2, new Runnable() { // from class: geb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                afb.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, rvcVar3);
                                            }
                                        }, 0L);
                                        ugbVar.setOnDismissListener(new ydb((byte) 2, rvcVar3, zArr));
                                        ugbVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    rvcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            rvcVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, on6.a0(null, null, 2131743400, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new xdb(afbVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        afbVar2.D = false;
                        afbVar2.E = true;
                        afbVar2.G = 0L;
                        afbVar2.U();
                        afbVar2.M(j7);
                        afbVar2.Q(true);
                        rvcVar3.a(Boolean.TRUE, null);
                        il0 b = kl0.a(afbVar2.a).b();
                        if (b != null && b.a(j7)) {
                            ep7.s1(afbVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        ep7.s1(afbVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity == null || (vd6Var = launchActivity.z0) == null) {
                            return;
                        }
                        vd6Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new zg9((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final lla llaVar) {
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final f6c F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: hdb
                @Override // java.lang.Runnable
                public final void run() {
                    afb afbVar = afb.this;
                    boolean z3 = afbVar.e;
                    lla llaVar2 = llaVar;
                    if (z3) {
                        afbVar.g(starGift, z, z2, j, tL_textWithEntities, llaVar2);
                    } else {
                        afb.c("NO_BALANCE");
                        llaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = gl3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = ep7.s1(this.a).j1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = ty0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: idb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final afb afbVar = afb.this;
                final lla llaVar2 = llaVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final f6c f6cVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                cm.f3(new Runnable() { // from class: vdb
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final lla llaVar3 = llaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            afb.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            llaVar3.a(Boolean.FALSE, null);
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
                        final afb afbVar2 = afb.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(afbVar2.a);
                        final Context context4 = context3;
                        final f6c f6cVar2 = f6cVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: aeb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final afb afbVar3 = afb.this;
                                final lla llaVar4 = llaVar3;
                                final Context context5 = context4;
                                final f6c f6cVar3 = f6cVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                cm.f3(new Runnable() { // from class: mdb
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        vd6 vd6Var;
                                        ?? r10;
                                        afb afbVar4 = afb.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        lla llaVar5 = llaVar4;
                                        Context context6 = context5;
                                        f6c f6cVar4 = f6cVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e Q = LaunchActivity.Q();
                                        d51 Y = (Q == null || Q.visibleDialog != null) ? d51.Y() : d51.b0(Q);
                                        if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!ep7.s1(afbVar4.a).j5()) {
                                                        llaVar5.a(Boolean.FALSE, null);
                                                        afb.d0(context6, f6cVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        ugb ugbVar = new ugb(context6, f6cVar4, j7, 6, str5, new ceb(afbVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, llaVar5), 0L);
                                                        ugbVar.setOnDismissListener(new cg(llaVar5, zArr, (byte) 16));
                                                        ugbVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    llaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    llaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            llaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, on6.a0(null, null, 2131743400, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new xdb(afbVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        afbVar4.D = false;
                                        afbVar4.E = true;
                                        afbVar4.G = 0L;
                                        afbVar4.U();
                                        afbVar4.M(j8);
                                        afbVar4.Q(true);
                                        llaVar5.a(Boolean.TRUE, null);
                                        il0 b = kl0.a(afbVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            ep7.s1(afbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = cm.V2(on6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull N0 = ep7.s1(afbVar4.a).N0(j9);
                                            if (N0 != null) {
                                                N0.stargifts_count++;
                                                N0.flags2 |= 262144;
                                                ep7.s1(afbVar4.a).c4(N0);
                                            }
                                            if (Q instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) Q;
                                                if (profileActivity.a() == j8) {
                                                    s59 s59Var = profileActivity.R;
                                                    if (s59Var != null) {
                                                        s59Var.R1(true);
                                                        profileActivity.R.k1(14);
                                                        r10 = 0;
                                                        profileActivity.C3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    d51 b0 = d51.b0(Q);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = on6.M0(2131744633, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = cm.V2(on6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new lm7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            Q.presentFragment(profileActivity2);
                                        } else if ((Q instanceof zw1) && ((zw1) Q).a() == j8) {
                                            d51 b02 = d51.b0(Q);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = on6.M0(2131744633, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = cm.V2(on6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            v18 f = v18.f(afbVar4.a);
                                            int i3 = v18.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            v18.f(afbVar4.a).k(v18.t, Long.valueOf(j8), bool);
                                            zw1 ka = zw1.ka(j8);
                                            ka.whenFullyVisible(new zg9((Object) ka, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            Q.presentFragment(ka);
                                        }
                                        ep7.s1(afbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.L1;
                                        if (launchActivity == null || (vd6Var = launchActivity.z0) == null) {
                                            return;
                                        }
                                        vd6Var.c(true);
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
            new ugb(launchActivity, null, j, 4, str, new vc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        w41 K = d51.b0(S2).K(R.raw.stars_topup, on6.M0(2131744488, null), on6.M0(2131744487, null), new f5b((byte) 4));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = ep7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = ep7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() { // from class: feb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                cm.f3(new nq7(afb.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, rvc rvcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        f6c F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = ztc.w0;
            byte b = 0;
            boolean[] zArr = {false};
            neb nebVar = new neb(this, j, i, zArr, rvcVar, context2, F, chatInvite, str);
            gab gabVar = new gab(this, zArr, rvcVar);
            jz0 i2 = le9.i(1, F, context2, false);
            LinearLayout k = le9.k(context2, 1);
            k.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new lgb(context2, 40, 0), zdf.c(-1.0f, -1));
            xf0 xf0Var = new xf0(context2);
            xf0Var.setRoundRadius(cm.M(80.0f));
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            ld0Var.A = true;
            ld0Var.n = (byte) 0;
            ld0Var.m = false;
            ld0.a(str2, null, null, ld0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                xf0Var.m(qy5.i(kj4.x(photo.sizes, cm.M(80.0f), false, null, false), chatInvite.photo), "80_80", ld0Var, chatInvite);
            } else {
                xf0Var.setImageDrawable(ld0Var);
            }
            frameLayout.addView(xf0Var, zdf.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i3 = j6c.b5;
            m7c.x(frameLayout, drawable, i3, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, zdf.e(26, 26, 17));
            imageView.setTranslationX(cm.M(26.0f));
            imageView.setTranslationY(cm.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, zdf.e(26, 26, 17));
            imageView2.setTranslationX(cm.M(26.0f));
            imageView2.setTranslationY(cm.M(26.0f));
            tgb tgbVar = new tgb(i, F, context2);
            nkf.a(tgbVar);
            tgbVar.setOnClickListener(new zfb(tgbVar, b));
            frameLayout.addView(tgbVar, zdf.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            k.addView(frameLayout, zdf.r(-1, v18.B1, 7));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(cm.o());
            int i4 = j6c.d5;
            wz8.y(textView, i4, F, null, 2131744536);
            textView.setGravity(17);
            TextView m = wz8.m(k, textView, zdf.t(-2, -2, 1, 0, 8, 0, 0), context2);
            m.setTextSize(1, 14.0f);
            m7c.X(m, i4, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i5 = tL_starsSubscriptionPricing.period;
            if (i5 == 2592000) {
                m.setText(cm.V2(on6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                m.setText(cm.V2(on6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i5 == 300 ? "5 minutes" : "a minute")));
            }
            m.setMaxWidth(pr5.a(m.getText(), m.getPaint()));
            m.setGravity(17);
            k.addView(m, zdf.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView2 = new TextView(context2);
                textView2.setTextSize(1, 14.0f);
                m7c.X(textView2, i4, F);
                textView2.setText(m14.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setGravity(17);
                k.addView(textView2, zdf.t(-2, -2, 1, 0, 6, 0, 22));
            }
            f71 f71Var = new f71(F, context2, true);
            f71Var.i(on6.M0(2131744545, null), false, true);
            k.addView(f71Var, zdf.o(-1, 48));
            mi6 mi6Var = new mi6(context2, F);
            mi6Var.setText(cm.Q2(on6.M0(2131744544, null), -1, 0, new di1(context2, (byte) 19), null));
            mi6Var.setGravity(17);
            mi6Var.setTextSize(1, 13.0f);
            m7c.X(mi6Var, j6c.v6, F);
            m7c.G(mi6Var, j6c.Rc, F);
            k.addView(mi6Var, zdf.t(-1, -2, 49, 14, 14, 14, 6));
            i2.Q = k;
            f71Var.setOnClickListener(new i65(nebVar, i2, f71Var, (byte) 22));
            i2.setOnDismissListener(new rp8(gabVar, (byte) 9));
            i2.G(i3);
            e S2 = LaunchActivity.S();
            if (!cm.R1() && S2 != null && !cm.v1(S2)) {
                i2.T(S2);
            }
            i2.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = v18.B3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            v18.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            v18.f(i2).k(i, new Object[0]);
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
            reb rebVar = (reb) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < rebVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) rebVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final ug7 ug7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (ug7Var == null) {
            runnable.run();
            return;
        }
        final long B0 = ug7.B0(ug7Var.k);
        final int f1 = ug7Var.f1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) ug7Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = ep7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = ug7Var.k.date;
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
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: heb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                cm.f3(new jp7(afb.this, tLObject, runnable, tL_error, z, B0, f1, ug7Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new x9b(this, runnable, (byte) 2));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        jk n = jk.n(this.f);
        return jk.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final jk p() {
        jk m = jk.m(m());
        if (m == null) {
            return jk.j(0L, this.b ? kk.b : kk.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new deb(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new deb(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new deb(this, (byte) 1));
        return this.j;
    }

    public final long x(ug7 ug7Var) {
        Long l;
        yeb yebVar = this.B;
        if (yebVar != null && yebVar.a.equals(teb.b(ug7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long A1 = ug7Var == null ? null : ug7Var.A1();
        if (A1 != null) {
            return A1.longValue();
        }
        Long x1 = ep7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(teb tebVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        yeb yebVar = this.B;
        if (yebVar != null && yebVar.a.equals(tebVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(gl3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = ep7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, yvc yvcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = ep7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = ep7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new aj1(yvcVar, (byte) 2));
    }
}
