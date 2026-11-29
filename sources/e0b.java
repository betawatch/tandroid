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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e0b {
    public static volatile e0b[][] S = (e0b[][]) Array.newInstance((Class<?>) e0b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public c0b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public zza N;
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

    public e0b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static wqb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static e0b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, ok okVar) {
        return okVar == null || u(i, okVar.a).p().b >= okVar.b;
    }

    public static void c(String str) {
        e Q = LaunchActivity.Q();
        ((Q == null || Q.visibleDialog != null) ? d41.Y() : d41.b0(Q)).Q(R.raw.error, 36, d41.W(str)).j();
    }

    public static void d0(Context context, wqb wqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131744685, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131744686, null);
        b10.u(null, 2131747526, alertDialog$Builder, null);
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

    public static e0b t(int i) {
        return v(i, false);
    }

    public static e0b u(int i, pk pkVar) {
        return v(i, pkVar == pk.b);
    }

    public static e0b v(int i, boolean z) {
        e0b e0bVar;
        e0b e0bVar2 = S[z ? 1 : 0][i];
        if (e0bVar2 != null) {
            return e0bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            e0bVar = S[z ? 1 : 0][i];
            if (e0bVar == null) {
                e0b[] e0bVarArr = S[z ? 1 : 0];
                e0b e0bVar3 = new e0b(i, z);
                e0bVarArr[i] = e0bVar3;
                e0bVar = e0bVar3;
            }
        }
        return e0bVar;
    }

    public final long A(int i, long j) {
        c0b c0bVar = this.B;
        if (c0bVar == null) {
            return 0L;
        }
        xza xzaVar = c0bVar.a;
        if (xzaVar.a == j && xzaVar.b == i && c0bVar.l) {
            return c0bVar.h;
        }
        return 0L;
    }

    public final long B(s67 s67Var) {
        TLRPC.Message message;
        if (s67Var == null || (message = s67Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || s67Var.k3()) && s67Var.k.fwd_from != null) ? A(s67Var.k.fwd_from.saved_from_msg_id, s67Var.Z0()) : A(s67Var.e1(), s67.B0(s67Var.k));
    }

    public final uza C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        uza uzaVar = (uza) longSparseArray.get(j);
        if (uzaVar != null || !z) {
            return uzaVar;
        }
        uza uzaVar2 = new uza(this.a, j);
        longSparseArray.put(j, uzaVar2);
        return uzaVar2;
    }

    public final vza D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        vza vzaVar = (vza) longSparseArray.get(j);
        if (vzaVar != null || !z) {
            return vzaVar;
        }
        vza vzaVar2 = new vza(this.a, j, true);
        longSparseArray.put(j, vzaVar2);
        return vzaVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, rfc rfcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        wqb F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new vt0((Object) this, (Object) rfcVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ye7.t1(this.a).k1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = wx0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new dva(this, rfcVar, (byte) 3));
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

    public final void H(long j, rfc rfcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            rfcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new ta7((Object) this, j, (Object) rfcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, rfc rfcVar) {
        ie ieVar = new ie(3, null, a.b);
        ieVar.q(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new av0((Object) this, (Object) ieVar, (Object) inputSavedStarGift, (Object) rfcVar, (byte) 21));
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
        vza D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        uza uzaVar = (uza) this.K.get(j);
        if (uzaVar != null) {
            uzaVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            vza D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            uza uzaVar = (uza) this.K.get(j);
            if (uzaVar != null) {
                uzaVar.g();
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
            if (((vza) longSparseArray.valueAt(i)).j(str)) {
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
            uza uzaVar = (uza) longSparseArray2.valueAt(i2);
            vza vzaVar = uzaVar.g;
            boolean z = vzaVar != null && vzaVar.j(str);
            Iterator it = uzaVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((vza) it.next()).j(str);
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
        ye7.t1(i).k4(arrayList2, true);
        ye7.t1(i).d4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new nn((byte) 14)), new nn((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new nn((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        op7.f(i).k(op7.G3, new Object[0]);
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
                nh7 a0 = nh7.a0(i);
                a0.a.c(new xf7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        ye7.t1(i).k4(tL_starGifts.users, false);
        ye7.t1(i).d4(tL_starGifts.chats, false);
        nh7.a0(i).n1(tL_starGifts.users, tL_starGifts.chats, true, true);
        arrayList.clear();
        arrayList.addAll(tL_starGifts.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new nn((byte) 17)), new nn((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new nn((byte) 19)));
        this.F = tL_starGifts.hash;
        this.G = System.currentTimeMillis();
        op7.f(i).k(op7.G3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        nh7 a02 = nh7.a0(i);
        a02.a.c(new xf7(a02, arrayList4, i3, j));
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
                kk9 kk9Var = new kk9(this, (byte) 10);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new qs9(kk9Var, (byte) 3));
                return;
            }
            eha ehaVar = new eha(this, (byte) 9);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            nh7 a0 = nh7.a0(i);
            a0.a.c(new hr7(a0, arrayList3, arrayList2, arrayList, ehaVar, (byte) 28));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new gza(this, (byte) 0));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new c32(this, i, (byte) 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04aa  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(s67 s67Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, rfc rfcVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        my0 my0Var;
        wd9 wd9Var;
        oza ozaVar;
        s67 s67Var2;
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
        TLRPC.User Y1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        TLRPC.Message message2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        p1b p1bVar;
        ViewGroup viewGroup4;
        ep5 ep5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        ye7.t1(this.a).k4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        wqb F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new zua(this, runnable, s67Var, inputInvoice, tL_payments_paymentFormStars, rfcVar, (byte) 4));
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
            if (s67Var == null || s67Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = s67Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? s67.B0(message3) : fh3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User Y12 = ye7.t1(i8).Y1(Long.valueOf(j4));
                String r = nec.r(Y12);
                z2 = !nec.v(Y12);
                str = r;
                z = false;
                j2 = j3;
            } else {
                ye7 t1 = ye7.t1(i8);
                z = false;
                j2 = j3;
                TLRPC.Chat N0 = t1.N0(Long.valueOf(-j4));
                str = N0 == null ? "" : N0.title;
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
            oza ozaVar2 = new oza(this, j5, zArr, rfcVar, context2, F, z2, str, s67Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            wd9 wd9Var2 = new wd9(this, zArr, rfcVar);
            my0 h = mk9.h(1, F, context2, false);
            TLRPC.User Y13 = ye7.t1(i10).Y1(Long.valueOf(j4));
            LinearLayout j6 = mk9.j(context2, 1);
            j6.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new o1b(context2, 40, 0), dve.c(-1.0f, -1));
            if (s67Var == null || (message2 = s67Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                my0Var = h;
                wd9Var = wd9Var2;
                ozaVar = ozaVar2;
                s67Var2 = s67Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    df0 df0Var = new df0(context2);
                    df0Var.setRoundRadius(hm.L(18.0f));
                    df0Var.q(ep5.p(r0d.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(df0Var, dve.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, dve.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(hm.n1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(h2b.U0("XTR ".concat(nd6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(hm.L(5.33f), 0, hm.L(5.33f), 0);
                    textView.setBackground(brb.b0(hm.L(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int L = hm.L(20.0f);
                    int i11 = brb.h5;
                    ShapeDrawable b0 = brb.b0(L, brb.v0(i11, F));
                    wrb M = asb.M(i11);
                    frameLayout3.setBackground(b0);
                    asb.j(frameLayout3, b0, M, null, F);
                    frameLayout3.setPadding(hm.L(1.33f), hm.L(1.33f), hm.L(1.33f), hm.L(1.33f));
                    frameLayout3.addView(textView, dve.r(-2, 16, op7.D1));
                    frameLayout2.addView(frameLayout3, dve.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    w1b w1bVar = new w1b(i10, F, context2);
                    s1f.a(w1bVar);
                    w1bVar.setOnClickListener(new d1b(w1bVar, r2));
                    viewGroup.addView(w1bVar, dve.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, dve.r(-1, op7.B1, 7));
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(r2, f);
                    textView2.setTypeface(hm.o());
                    int i12 = brb.j5;
                    asb.X(textView2, i12, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = nd6.M0(2131744740, null);
                        }
                        textView2.setText(uw3.m(M0, textView2.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        textView2.setText(uw3.m(webDocument != null ? str4 : nd6.M0(2131744747, null), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    op7.i(textView2);
                    textView2.setGravity(17);
                    j6.addView(textView2, dve.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout j7 = mk9.j(context2, 0);
                        int L2 = hm.L(28.0f);
                        int i13 = brb.a7;
                        Drawable b02 = brb.b0(L2, brb.v0(i13, F));
                        wrb M2 = asb.M(i13);
                        j7.setBackground(b02);
                        asb.j(j7, b02, M2, null, F);
                        df0 df0Var2 = new df0(context2);
                        df0Var2.setRoundRadius(hm.L(14.0f));
                        rc0 rc0Var = new rc0((wqb) null);
                        rc0Var.q(Y13);
                        df0Var2.g(Y13, rc0Var);
                        j7.addView(df0Var2, dve.o(28, 28));
                        TextView textView3 = new TextView(context2);
                        textView3.setTextSize(r2, 13.0f);
                        asb.X(textView3, brb.G6, F);
                        textView3.setText(nec.r(Y13));
                        j7.addView(textView3, dve.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, dve.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView4 = new TextView(context2);
                    textView4.setTextSize(r2, 14.0f);
                    asb.X(textView4, i12, F);
                    if (s67Var2 == null && (message = s67Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long B0 = s67.B0(message);
                        TLRPC.Message message4 = s67Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            B0 = fh3.n(peer);
                        }
                        if (B0 < 0 && s67Var2.Z0() > 0 && (Y1 = ye7.t1(i10).Y1(Long.valueOf(s67Var2.Z0()))) != null && Y1.bot) {
                            B0 = Y1.id;
                        }
                        if (B0 >= 0) {
                            TLRPC.User Y14 = ye7.t1(i10).Y1(Long.valueOf(B0));
                            str2 = nec.r(Y14);
                            if (Y14 != null && Y14.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s67Var2.k.media;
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
                                        G4 = nd6.M0(2131744756, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = nd6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = nd6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = nd6.M0(2131744755, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = nd6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = nd6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = nd6.M0(2131744756, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = nd6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M02 = i3 == r2 ? nd6.M0(2131744755, null) : nd6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M02;
                                    objArr3[2] = str2;
                                    G2 = nd6.G(i17, str5, objArr3);
                                }
                                textView4.setText(hm.S2(G2));
                            }
                        } else {
                            TLRPC.Chat N02 = ye7.t1(i10).N0(Long.valueOf(-B0));
                            str2 = N02 != null ? N02.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s67Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView4.setText(hm.S2(G2));
                    } else if (i <= 0) {
                        String r3 = nec.r(Y13);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView4.setText(hm.S2(nd6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = nec.r(Y13);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView4.setText(hm.S2(nd6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView4.setMaxWidth(ei5.a(textView4.getText(), textView4.getPaint()));
                    textView4.setGravity(17);
                    j6.addView(textView4, dve.t(-2, -2, 1, 0, 6, 0, 18));
                    c61 c61Var = new c61(F, context2, r2);
                    if (i <= 0) {
                        c61Var.i(h2b.T0(hm.S2(nd6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        c61Var.i(h2b.T0(hm.S2(nd6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(c61Var, dve.c(48.0f, -1));
                    n86 n86Var = new n86(context2, F);
                    asb.X(n86Var, brb.z6, F);
                    asb.G(n86Var, brb.Xc, F);
                    n86Var.setTextSize(r2, 14.0f);
                    n86Var.setText(hm.N2(nd6.M0(i <= 0 ? 2131744744 : 2131744751, null), -1, 0, new xg1(context2, (byte) 20), null));
                    n86Var.setGravity(17);
                    j6.addView(n86Var, dve.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    my0 my0Var2 = my0Var;
                    my0Var2.O = j6;
                    c61Var.setOnClickListener(new ey4(ozaVar, my0Var2, c61Var, (byte) 23));
                    my0Var2.setOnDismissListener(new pn8(wd9Var, (byte) 9));
                    my0Var2.J();
                    my0Var2.show();
                }
                df0 df0Var3 = new df0(context2);
                df0Var3.setRoundRadius(hm.L(80.0f));
                rc0 rc0Var2 = new rc0((wqb) null);
                rc0Var2.q(Y13);
                df0Var3.g(Y13, rc0Var2);
                viewGroup5.addView(df0Var3, dve.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                p1b p1bVar2 = new p1b(context2, context2);
                p1bVar2.setRoundRadius(hm.L(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) s67Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    my0Var = h;
                    wd9Var = wd9Var2;
                    ozaVar = ozaVar2;
                    s67Var2 = s67Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        ep5Var = ep5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, s67Var.k);
                        p1bVar = p1bVar2;
                        wd9Var = wd9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                p1bVar = p1bVar2;
                                wd9Var = wd9Var2;
                                ep5Var = ep5.i(ad4.w(messageMedia.photo.sizes, hm.L(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                p1bVar = p1bVar2;
                                wd9Var = wd9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    ep5Var = ep5.c(ad4.w(messageMedia.document.thumbs, hm.L(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            p1bVar = p1bVar2;
                            wd9Var = wd9Var2;
                        }
                        viewGroup4 = frameLayout;
                        ep5Var = null;
                        my0Var = h;
                        ozaVar = ozaVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        p1bVar2 = p1bVar;
                        p1bVar2.k(ep5Var, "80_80_b2", null, null, null, s67Var);
                        s67Var2 = s67Var;
                    }
                    viewGroup4 = frameLayout;
                    my0Var = h;
                    ozaVar = ozaVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    p1bVar2 = p1bVar;
                    p1bVar2.k(ep5Var, "80_80_b2", null, null, null, s67Var);
                    s67Var2 = s67Var;
                }
                viewGroup3.addView(p1bVar2, dve.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            w1b w1bVar2 = new w1b(i10, F, context2);
            s1f.a(w1bVar2);
            w1bVar2.setOnClickListener(new d1b(w1bVar2, r2));
            viewGroup.addView(w1bVar2, dve.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, dve.r(-1, op7.B1, 7));
            TextView textView22 = new TextView(context2);
            textView22.setTextSize(r2, f);
            textView22.setTypeface(hm.o());
            int i122 = brb.j5;
            asb.X(textView22, i122, F);
            if (i <= 0) {
            }
            op7.i(textView22);
            textView22.setGravity(17);
            j6.addView(textView22, dve.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView42 = new TextView(context2);
            textView42.setTextSize(r2, 14.0f);
            asb.X(textView42, i122, F);
            if (s67Var2 == null) {
            }
            if (i <= 0) {
            }
            textView42.setMaxWidth(ei5.a(textView42.getText(), textView42.getPaint()));
            textView42.setGravity(17);
            j6.addView(textView42, dve.t(-2, -2, 1, 0, 6, 0, 18));
            c61 c61Var2 = new c61(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(c61Var2, dve.c(48.0f, -1));
            n86 n86Var2 = new n86(context2, F);
            asb.X(n86Var2, brb.z6, F);
            asb.G(n86Var2, brb.Xc, F);
            n86Var2.setTextSize(r2, 14.0f);
            n86Var2.setText(hm.N2(nd6.M0(i <= 0 ? 2131744744 : 2131744751, null), -1, 0, new xg1(context2, (byte) 20), null));
            n86Var2.setGravity(17);
            j6.addView(n86Var2, dve.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            my0 my0Var22 = my0Var;
            my0Var22.O = j6;
            c61Var2.setOnClickListener(new ey4(ozaVar, my0Var22, c61Var2, (byte) 23));
            my0Var22.setOnDismissListener(new pn8(wd9Var, (byte) 9));
            my0Var22.J();
            my0Var22.show();
        }
    }

    public final void Y(final s67 s67Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final rfc rfcVar) {
        long j;
        String str;
        TLRPC.User Y1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final wqb F = F();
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
            if (s67Var != null) {
                TLRPC.Message message = s67Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? s67.B0(message) : fh3.n(peer);
                if (j < 0 && s67Var.Z0() > 0 && (Y1 = ye7.t1(this.a).Y1(Long.valueOf(s67Var.Z0()))) != null && Y1.bot) {
                    j = Y1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = nec.r(ye7.t1(i2).Y1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j3));
                str = N0 == null ? "" : N0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tL_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: qya
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final e0b e0bVar = e0b.this;
                    final rfc rfcVar2 = rfcVar;
                    final s67 s67Var2 = s67Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final wqb wqbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    hm.c3(new Runnable() { // from class: tya
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            s67 s67Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            v36 v36Var;
                            TLRPC.Message message2;
                            e0b e0bVar2 = e0b.this;
                            TLObject tLObject2 = tLObject;
                            rfc rfcVar3 = rfcVar2;
                            s67 s67Var4 = s67Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            wqb wqbVar2 = wqbVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e Q = LaunchActivity.Q();
                            d41 Y = (Q == null || Q.visibleDialog != null) ? d41.Y() : d41.b0(Q);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    s67Var3 = s67Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!ye7.t1(e0bVar2.a).j5()) {
                                            rfcVar3.a(Boolean.FALSE);
                                            e0b.d0(context3, wqbVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            x1b x1bVar = new x1b(context3, wqbVar2, j6, 0, str6, new zua(e0bVar2, zArr, s67Var4, inputInvoice3, tL_payments_paymentFormStars3, rfcVar3, (byte) 3), j7);
                                            x1bVar.setOnDismissListener(new ty0(rfcVar3, zArr));
                                            x1bVar.show();
                                            return;
                                        }
                                    }
                                    s67Var3 = s67Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                        JSONObject u = wx0.u(wqbVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                            tL_payments_getPaymentForm.flags |= 1;
                                        }
                                        tL_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(e0bVar2.a).sendRequest(tL_payments_getPaymentForm, new io0((Object) e0bVar2, (Object) s67Var3, (Object) inputInvoice3, (Object) rfcVar3, (Object) Y, (byte) 17));
                                        return;
                                    }
                                }
                                rfcVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (s67Var3 != null) {
                                    TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                                    tL_messages_getExtendedMedia.peer = ye7.t1(e0bVar2.a).k1(j7);
                                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(s67Var3.e1()));
                                    ConnectionsManager.getInstance(e0bVar2.a).sendRequest(tL_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            rfcVar3.a(Boolean.TRUE);
                            Utilities.d.c(new aza(e0bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (s67Var4 != null && (message2 = s67Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = b10.e(context3, R.drawable.star_small_inner);
                                String M0 = nd6.M0(2131744713, null);
                                SpannableStringBuilder S2 = hm.S2(nd6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                s31 s31Var = new s31(Y.X(), Y.c);
                                s31Var.a.setImageDrawable(e);
                                s31Var.b.setText(M0);
                                s31Var.c.setText(S2);
                                Y.b(s31Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, nd6.M0(2131744677, null), hm.S2(nd6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null && (v36Var = launchActivity.w0) != null) {
                                        v36Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        e0bVar2.Q(true);
                                    }
                                    if (s67Var4 == null) {
                                        TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia2 = new TLRPC.TL_messages_getExtendedMedia();
                                        tL_messages_getExtendedMedia2.peer = ye7.t1(e0bVar2.a).k1(j7);
                                        tL_messages_getExtendedMedia2.id.add(Integer.valueOf(s67Var4.e1()));
                                        ConnectionsManager.getInstance(e0bVar2.a).sendRequest(tL_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, nd6.M0(2131744779, null), hm.S2(nd6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                v36Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            e0bVar2.Q(true);
                            if (s67Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, kfc kfcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        wqb F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new sb7(this, kfcVar, j, str2, context, F, chatInvite, str));
        }
    }

    public final boolean a(TLObject tLObject, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null || arrayList.isEmpty() || l(tLObject) <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        byte b = 0;
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int e1 = ((s67) obj).e1();
            hashSet.add(Integer.valueOf(e1));
            if (this.Q.remove(Integer.valueOf(e1))) {
                this.R.put(Integer.valueOf(e1), new kza(this, hashSet, runnable, b));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        s1c s1cVar = ye7.t1(i).h4;
        TLRPC.TL_forumTopic f = s1cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            zj6 zj6Var = s1cVar.a;
            if (((ArrayList) zj6Var.f(j)) != null) {
                s1cVar.getMessagesStorage().D1(s1cVar.getConnectionsManager().getCurrentTime(), -j, (List) zj6Var.f(j), true);
            }
            op7.f(i).k(op7.P3, Long.valueOf(j2));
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
    public final void b(s67 s67Var) {
        boolean z;
        w74 w74Var;
        e S2;
        zza zzaVar;
        TLRPC.Message message = s67Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || s67.c3(message)) {
                return;
            }
            zza zzaVar2 = this.N;
            if (zzaVar2 == null || zzaVar2.g <= 0 || !zzaVar2.m || zzaVar2.n || zzaVar2.o) {
                if (!jk.a0(this.a, s67.B0(s67Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(s67.B0(s67Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(s67.B0(s67Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int e1 = s67Var.e1();
                if (z) {
                    this.Q.add(Integer.valueOf(e1));
                }
                long B0 = s67.B0(s67Var.k);
                sa saVar = new sa((byte) 7, this, z);
                w74Var = new w74((Object) this, z, e1, (byte) 5);
                S2 = LaunchActivity.S();
                zzaVar = this.N;
                if (zzaVar != null && (zzaVar.o || zzaVar.n)) {
                    this.N = null;
                    zzaVar = null;
                }
                if (zzaVar != null) {
                    if (S2 != null && !S2.isRemovingFromStack()) {
                        zza zzaVar3 = this.N;
                        if (zzaVar3.b == B0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                }
                if (S2 != null || S2.isRemovingFromStack()) {
                    w74Var.run();
                }
                zza zzaVar4 = this.N;
                if (zzaVar4 == null) {
                    zzaVar4 = new zza(S2, B0);
                    this.N = zzaVar4;
                }
                t31 t31Var = zzaVar4.e;
                p31 p31Var = zzaVar4.d;
                yza yzaVar = zzaVar4.p;
                if (zzaVar4.n || zzaVar4.o) {
                    w74Var.run();
                    return;
                }
                zzaVar4.g++;
                zzaVar4.k.add(s67Var);
                zzaVar4.h += j;
                zzaVar4.i = saVar;
                zzaVar4.j.add(w74Var);
                if (zzaVar4.m && !z) {
                    zzaVar4.m = false;
                    hm.r(yzaVar);
                    v31 v31Var = zzaVar4.c;
                    v31Var.j = 5000;
                    v31Var.i(true);
                    if (System.currentTimeMillis() - zzaVar4.l > 500) {
                        t31Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        t31Var.setAlpha(0.0f);
                        t31Var.setVisibility(8);
                    }
                }
                d0b d0bVar = zzaVar4.f;
                if (d0bVar != null && zzaVar4.m) {
                    d0bVar.b = 3000L;
                    hm.r(yzaVar);
                    hm.d3(yzaVar, 3000L);
                }
                jo joVar = p31Var.b;
                int i = zzaVar4.g;
                joVar.setText(i == 1 ? nd6.M0(2131747398, null) : nd6.G(i, "PaidMessageSentTitle", new Object[0]));
                p31Var.c.setText(hm.S2(nd6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) zzaVar4.h))));
                p31Var.a.d();
                return;
            }
            z = true;
            int e12 = s67Var.e1();
            if (z) {
            }
            long B02 = s67.B0(s67Var.k);
            sa saVar2 = new sa((byte) 7, this, z);
            w74Var = new w74((Object) this, z, e12, (byte) 5);
            S2 = LaunchActivity.S();
            zzaVar = this.N;
            if (zzaVar != null) {
                this.N = null;
                zzaVar = null;
            }
            if (zzaVar != null) {
            }
            if (S2 != null) {
            }
            w74Var.run();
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
            ((vza) longSparseArray.valueAt(i2)).o(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            uza uzaVar = (uza) longSparseArray2.valueAt(i);
            vza vzaVar = uzaVar.g;
            if (vzaVar != null) {
                vzaVar.o(tL_starGiftUnique);
            }
            Iterator it = uzaVar.h.values().iterator();
            while (it.hasNext()) {
                ((vza) it.next()).o(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c0b c0(final s67 s67Var, final zv1 zv1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        xza b = xza.b(s67Var);
        int i = this.a;
        e0b v = v(i, false);
        Context q = q(zv1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = zv1Var.a();
            if (a >= 0) {
                str = nec.l(zv1Var.getMessagesController().Y1(Long.valueOf(a)));
            } else {
                TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-a));
                if (N0 != null) {
                    str = N0.title;
                }
            }
            final byte b2 = 0;
            new x1b(q, zv1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: mza
                public final /* synthetic */ e0b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(s67Var, zv1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(s67Var, zv1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        c0b c0bVar = this.B;
        if (c0bVar == null || !c0bVar.a.equals(b)) {
            c0b c0bVar2 = this.B;
            if (c0bVar2 != null) {
                c0bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            c0b c0bVar3 = new c0b(this, b, s67Var, zv1Var, z);
            this.B = c0bVar3;
            c0bVar3.n = l;
        }
        if (this.B.h + j > ye7.t1(i).m4.G2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new c0b(this, b, s67Var, zv1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = zv1Var.a();
            if (a2 >= 0) {
                str2 = nec.l(zv1Var.getMessagesController().Y1(Long.valueOf(a2)));
            } else {
                TLRPC.Chat N02 = zv1Var.getMessagesController().N0(Long.valueOf(-a2));
                str2 = N02 != null ? N02.title : "";
            }
            final byte b3 = 1;
            new x1b(q, zv1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: mza
                public final /* synthetic */ e0b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(s67Var, zv1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(s67Var, zv1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        c0b c0bVar4 = this.B;
        if (s67Var != null) {
            TLRPC.Message message = s67Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = s67Var.k;
                message2.reactions.reactions_as_tags = s67.B0(message2) == aec.h(s67Var.K1).e();
                s67Var.k.reactions.can_see_list = s67Var.o3() || s67Var.p3();
            }
            for (int i2 = 0; i2 < s67Var.k.reactions.results.size(); i2++) {
                if (!(s67Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            a0b a0bVar = c0bVar4.p;
            e0b e0bVar = c0bVar4.q;
            int i3 = e0bVar.a;
            p31 p31Var = c0bVar4.e;
            s67 s67Var2 = c0bVar4.b;
            if (!c0bVar4.i || c0bVar4.j) {
                boolean z4 = f21.a;
            } else {
                c0bVar4.h += j;
                System.currentTimeMillis();
                p31Var.c.a();
                p31Var.c.c(hm.S2(nd6.G((int) c0bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (c0bVar4.m) {
                    c0bVar4.f.b = 5000L;
                    hm.r(a0bVar);
                    hm.d3(a0bVar, 5000L);
                }
                int i4 = op7.o1;
                if (z3) {
                    c0bVar4.l = true;
                    s67Var2.f((int) j, c0bVar4.c(), true);
                    e0bVar.g += j;
                    op7.f(i3).k(i4, Long.valueOf(s67.B0(s67Var2.k)), Integer.valueOf(s67Var2.e1()), s67Var2.k.reactions);
                    op7.f(i3).k(op7.z3, new Object[0]);
                } else {
                    c0bVar4.l = false;
                    TLRPC.Message message3 = s67Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = s67Var2.k;
                        message4.reactions.reactions_as_tags = s67.B0(message4) == aec.h(s67Var2.K1).e();
                        s67Var2.k.reactions.can_see_list = s67Var2.o3() || s67Var2.p3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < s67Var2.k.reactions.results.size(); i5++) {
                        if (s67Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = s67Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        s67Var2.k.reactions.results.add(0, tL_reactionCount);
                        c0bVar4.k--;
                    }
                    op7.f(i3).k(i4, Long.valueOf(s67.B0(s67Var2.k)), Integer.valueOf(s67Var2.e1()), s67Var2.k.reactions);
                    c0bVar4.k += j;
                }
                p31Var.b.setText(c0bVar4.d());
            }
            c0b c0bVar5 = this.B;
            c0bVar5.n = l;
            return c0bVar5;
        }
        if (!z) {
            z3 = false;
            a0b a0bVar2 = c0bVar4.p;
            e0b e0bVar2 = c0bVar4.q;
            int i32 = e0bVar2.a;
            p31 p31Var2 = c0bVar4.e;
            s67 s67Var22 = c0bVar4.b;
            if (c0bVar4.i) {
            }
            boolean z42 = f21.a;
            c0b c0bVar52 = this.B;
            c0bVar52.n = l;
            return c0bVar52;
        }
        z3 = true;
        a0b a0bVar22 = c0bVar4.p;
        e0b e0bVar22 = c0bVar4.q;
        int i322 = e0bVar22.a;
        p31 p31Var22 = c0bVar4.e;
        s67 s67Var222 = c0bVar4.b;
        if (c0bVar4.i) {
        }
        boolean z422 = f21.a;
        c0b c0bVar522 = this.B;
        c0bVar522.n = l;
        return c0bVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, kfc kfcVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!ye7.t1(i).j5()) {
            e Q = LaunchActivity.Q();
            if (Q == null || Q.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            }
        }
        boolean z = ye7.t1(this.a).m4.t0.f && inputPeer != null;
        if ((!f21.b() && dj0.h().j()) || z) {
            if (!dj0.h().j()) {
                kfcVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            j5 j5Var = new j5();
            j5Var.b = "inapp";
            j5Var.a = tL_starsTopupOption.store_product;
            a39 a = j5Var.a();
            fd4.b("StarsController.buy starts queryProductDetails");
            dj0.h().o(Arrays.asList(a), new ou((Object) kfcVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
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
        JSONObject u = wx0.u(F(), false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new dq8((Object) this, (Object) kfcVar, (Object) tL_inputInvoiceStars, (byte) 17));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final kfc kfcVar) {
        int i;
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wqb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new ic7((Object) this, (Object) kfcVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = fh3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = ye7.t1(this.a).p1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = wx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: rya
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final e0b e0bVar = e0b.this;
                    final kfc kfcVar2 = kfcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final wqb wqbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    hm.c3(new Runnable() { // from class: vya
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final kfc kfcVar3 = kfcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                e0b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                kfcVar3.a(Boolean.FALSE, null);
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
                            final e0b e0bVar2 = e0b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0bVar2.a);
                            final Context context4 = context3;
                            final wqb wqbVar2 = wqbVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: cza
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final e0b e0bVar3 = e0b.this;
                                    final kfc kfcVar4 = kfcVar3;
                                    final Context context5 = context4;
                                    final wqb wqbVar3 = wqbVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    hm.c3(new Runnable() { // from class: hza
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            v36 v36Var;
                                            int i3;
                                            e0b e0bVar4 = e0b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            kfc kfcVar5 = kfcVar4;
                                            Context context6 = context5;
                                            wqb wqbVar4 = wqbVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            d41 Y = (Q == null || Q.visibleDialog != null) ? d41.Y() : d41.b0(Q);
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ye7.t1(e0bVar4.a).j5()) {
                                                            kfcVar5.a(Boolean.FALSE, null);
                                                            e0b.d0(context6, wqbVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            x1b x1bVar = new x1b(context6, wqbVar4, j7, 6, str4, new nn1((Object) e0bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) kfcVar5, (byte) 4), 0L);
                                                            x1bVar.setOnDismissListener(new bza((byte) 1, kfcVar5, zArr));
                                                            x1bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        kfcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                kfcVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.c(new aza(e0bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            e0bVar4.Q(true);
                                            kfcVar5.a(Boolean.TRUE, null);
                                            nk0 b = pk0.a(e0bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ye7.t1(e0bVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            ye7.t1(e0bVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity == null || (v36Var = launchActivity.w0) == null) {
                                                return;
                                            }
                                            v36Var.c(true);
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
        s67 s67Var = (s67) list.get(0);
        long B0 = s67.B0(s67Var.k);
        int i = this.a;
        if (B0 >= 0) {
            ye7.t1(i).g3(ye7.t1(i).Y1(Long.valueOf(B0)), 0, true, null);
        } else {
            ye7.t1(i).f3(0, -B0, true);
        }
        d41.b0(LaunchActivity.S()).Q(R.raw.error, 36, h2b.T0(TextUtils.concat(nd6.G((int) s67Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", nd6.G((int) s67Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final kfc kfcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wqb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new tt0(this, kfcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = fh3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ye7.t1(this.a).k1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = wx0.u(F, false);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: zya
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final e0b e0bVar = e0b.this;
                final kfc kfcVar2 = kfcVar;
                final Context context3 = context2;
                final wqb wqbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                hm.c3(new Runnable() { // from class: eza
                    @Override // java.lang.Runnable
                    public final void run() {
                        v36 v36Var;
                        final e0b e0bVar2 = e0b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final kfc kfcVar3 = kfcVar2;
                        Context context4 = context3;
                        wqb wqbVar2 = wqbVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        d41 Y = (Q == null || Q.visibleDialog != null) ? d41.Y() : d41.b0(Q);
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!ye7.t1(e0bVar2.a).j5()) {
                                        kfcVar3.a(Boolean.FALSE, null);
                                        e0b.d0(context4, wqbVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        x1b x1bVar = new x1b(context4, wqbVar2, j6, 6, str2, new Runnable() { // from class: jza
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                e0b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, kfcVar3);
                                            }
                                        }, 0L);
                                        x1bVar.setOnDismissListener(new bza((byte) 2, kfcVar3, zArr));
                                        x1bVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    kfcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            kfcVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.c(new aza(e0bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        e0bVar2.D = false;
                        e0bVar2.E = true;
                        e0bVar2.G = 0L;
                        e0bVar2.U();
                        e0bVar2.M(j7);
                        e0bVar2.Q(true);
                        kfcVar3.a(Boolean.TRUE, null);
                        nk0 b = pk0.a(e0bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            ye7.t1(e0bVar2.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        ye7.t1(e0bVar2.a).Y3.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || (v36Var = launchActivity.w0) == null) {
                            return;
                        }
                        v36Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new o39((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final h7a h7aVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wqb F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: kya
                @Override // java.lang.Runnable
                public final void run() {
                    e0b e0bVar = e0b.this;
                    boolean z3 = e0bVar.e;
                    h7a h7aVar2 = h7aVar;
                    if (z3) {
                        e0bVar.g(starGift, z, z2, j, tL_textWithEntities, h7aVar2);
                    } else {
                        e0b.c("NO_BALANCE");
                        h7aVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = fh3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = ye7.t1(this.a).k1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = wx0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: lya
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final e0b e0bVar = e0b.this;
                final h7a h7aVar2 = h7aVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final wqb wqbVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                hm.c3(new Runnable() { // from class: yya
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final h7a h7aVar3 = h7aVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            e0b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            h7aVar3.a(Boolean.FALSE, null);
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
                        final e0b e0bVar2 = e0b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0bVar2.a);
                        final Context context4 = context3;
                        final wqb wqbVar2 = wqbVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: dza
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final e0b e0bVar3 = e0b.this;
                                final h7a h7aVar4 = h7aVar3;
                                final Context context5 = context4;
                                final wqb wqbVar3 = wqbVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                hm.c3(new Runnable() { // from class: pya
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        v36 v36Var;
                                        ?? r10;
                                        e0b e0bVar4 = e0b.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        h7a h7aVar5 = h7aVar4;
                                        Context context6 = context5;
                                        wqb wqbVar4 = wqbVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e Q = LaunchActivity.Q();
                                        d41 Y = (Q == null || Q.visibleDialog != null) ? d41.Y() : d41.b0(Q);
                                        if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!ye7.t1(e0bVar4.a).j5()) {
                                                        h7aVar5.a(Boolean.FALSE, null);
                                                        e0b.d0(context6, wqbVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        x1b x1bVar = new x1b(context6, wqbVar4, j7, 6, str5, new fza(e0bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, h7aVar5), 0L);
                                                        x1bVar.setOnDismissListener(new hg(h7aVar5, zArr, (byte) 16));
                                                        x1bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    h7aVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    h7aVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            h7aVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.c(new aza(e0bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        e0bVar4.D = false;
                                        e0bVar4.E = true;
                                        e0bVar4.G = 0L;
                                        e0bVar4.U();
                                        e0bVar4.M(j8);
                                        e0bVar4.Q(true);
                                        h7aVar5.a(Boolean.TRUE, null);
                                        nk0 b = pk0.a(e0bVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            ye7.t1(e0bVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = hm.S2(nd6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull O0 = ye7.t1(e0bVar4.a).O0(j9);
                                            if (O0 != null) {
                                                O0.stargifts_count++;
                                                O0.flags2 |= 262144;
                                                ye7.t1(e0bVar4.a).c4(O0);
                                            }
                                            if (Q instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) Q;
                                                if (profileActivity.a() == j8) {
                                                    vt8 vt8Var = profileActivity.O;
                                                    if (vt8Var != null) {
                                                        vt8Var.N1(true);
                                                        profileActivity.O.f1(14);
                                                        r10 = 0;
                                                        profileActivity.n3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    d41 b0 = d41.b0(Q);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = nd6.M0(2131744734, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = hm.S2(nd6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new ic7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            Q.presentFragment(profileActivity2);
                                        } else if ((Q instanceof zv1) && ((zv1) Q).a() == j8) {
                                            d41 b02 = d41.b0(Q);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = nd6.M0(2131744734, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = hm.S2(nd6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            op7 f = op7.f(e0bVar4.a);
                                            int i3 = op7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            op7.f(e0bVar4.a).k(op7.t, Long.valueOf(j8), bool);
                                            zv1 ha = zv1.ha(j8);
                                            ha.whenFullyVisible(new o39((Object) ha, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            Q.presentFragment(ha);
                                        }
                                        ye7.t1(e0bVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || (v36Var = launchActivity.w0) == null) {
                                            return;
                                        }
                                        v36Var.c(true);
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
            new x1b(launchActivity, null, j, 4, str, new kd((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        v31 K = d41.b0(S2).K(R.raw.stars_topup, nd6.M0(2131744589, null), nd6.M0(2131744588, null), new jva((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = ye7.t1(i).p1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = ye7.t1(i).k1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() { // from class: iza
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                hm.c3(new zf7(e0b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, kfc kfcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        wqb F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = aec.t0;
            byte b = 0;
            boolean[] zArr = {false};
            rza rzaVar = new rza(this, j, i, zArr, kfcVar, context2, F, chatInvite, str);
            naa naaVar = new naa(this, zArr, kfcVar);
            my0 h = mk9.h(1, F, context2, false);
            LinearLayout j2 = mk9.j(context2, 1);
            j2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new o1b(context2, 40, 0), dve.c(-1.0f, -1));
            df0 df0Var = new df0(context2);
            df0Var.setRoundRadius(hm.L(80.0f));
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            rc0Var.A = true;
            rc0Var.n = (byte) 0;
            rc0Var.m = false;
            rc0.a(str2, null, null, rc0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                df0Var.n(ep5.i(ad4.w(photo.sizes, hm.L(80.0f), false, null, false), chatInvite.photo), "80_80", rc0Var, chatInvite);
            } else {
                df0Var.setImageDrawable(rc0Var);
            }
            frameLayout.addView(df0Var, dve.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = brb.h5;
            asb.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, dve.e(26, 26, 17));
            imageView.setTranslationX(hm.L(26.0f));
            imageView.setTranslationY(hm.L(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, dve.e(26, 26, 17));
            imageView2.setTranslationX(hm.L(26.0f));
            imageView2.setTranslationY(hm.L(26.0f));
            w1b w1bVar = new w1b(i, F, context2);
            s1f.a(w1bVar);
            w1bVar.setOnClickListener(new d1b(w1bVar, b));
            frameLayout.addView(w1bVar, dve.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, dve.r(-1, op7.B1, 7));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(hm.o());
            int i3 = brb.j5;
            um8.x(textView, i3, F, null, 2131744637);
            textView.setGravity(17);
            TextView m = um8.m(j2, textView, dve.t(-2, -2, 1, 0, 8, 0, 0), context2);
            m.setTextSize(1, 14.0f);
            asb.X(m, i3, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i4 = tL_starsSubscriptionPricing.period;
            if (i4 == 2592000) {
                m.setText(hm.S2(nd6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                m.setText(hm.S2(nd6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            m.setMaxWidth(ei5.a(m.getText(), m.getPaint()));
            m.setGravity(17);
            j2.addView(m, dve.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView2 = new TextView(context2);
                textView2.setTextSize(1, 14.0f);
                asb.X(textView2, i3, F);
                textView2.setText(uw3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setGravity(17);
                j2.addView(textView2, dve.t(-2, -2, 1, 0, 6, 0, 22));
            }
            c61 c61Var = new c61(F, context2, true);
            c61Var.i(nd6.M0(2131744646, null), false, true);
            j2.addView(c61Var, dve.o(-1, 48));
            n86 n86Var = new n86(context2, F);
            n86Var.setText(hm.N2(nd6.M0(2131744645, null), -1, 0, new xg1(context2, (byte) 19), null));
            n86Var.setGravity(17);
            n86Var.setTextSize(1, 13.0f);
            asb.X(n86Var, brb.B6, F);
            asb.G(n86Var, brb.Xc, F);
            j2.addView(n86Var, dve.t(-1, -2, 49, 14, 14, 14, 6));
            h.O = j2;
            c61Var.setOnClickListener(new ey4(rzaVar, h, c61Var, (byte) 22));
            h.setOnDismissListener(new pn8(naaVar, (byte) 8));
            h.L(i2);
            e S2 = LaunchActivity.S();
            if (!hm.O1() && S2 != null && !hm.s1(S2)) {
                h.Y(S2);
            }
            h.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = op7.z3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            op7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            op7.f(i2).k(i, new Object[0]);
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
            vza vzaVar = (vza) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < vzaVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) vzaVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final s67 s67Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (s67Var == null) {
            runnable.run();
            return;
        }
        final long B0 = s67.B0(s67Var.k);
        final int e1 = s67Var.e1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) s67Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = ye7.t1(i).k1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = s67Var.k.date;
        tL_messages_editMessage.id = e1;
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
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: lza
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                hm.c3(new df7(e0b.this, tLObject, runnable, tL_error, z, B0, e1, s67Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new dva(this, runnable, (byte) 2));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        ok n = ok.n(this.f);
        return ok.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final ok p() {
        ok m = ok.m(m());
        if (m == null) {
            return ok.j(0L, this.b ? pk.b : pk.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new gza(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new gza(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new gza(this, (byte) 1));
        return this.j;
    }

    public final long x(s67 s67Var) {
        Long l;
        c0b c0bVar = this.B;
        if (c0bVar != null && c0bVar.a.equals(xza.b(s67Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long z1 = s67Var == null ? null : s67Var.z1();
        if (z1 != null) {
            return z1.longValue();
        }
        Long y1 = ye7.t1(this.a).y1();
        if (y1 != null) {
            return y1.longValue();
        }
        return 0L;
    }

    public final long y(xza xzaVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        c0b c0bVar = this.B;
        if (c0bVar != null && c0bVar.a.equals(xzaVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(fh3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long y1 = ye7.t1(this.a).y1();
        if (y1 != null) {
            return y1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, rfc rfcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = ye7.t1(i).p1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = ye7.t1(i).k1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new uh1(rfcVar, (byte) 2));
    }
}
