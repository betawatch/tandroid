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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class j2b {
    public static volatile j2b[][] S = (j2b[][]) Array.newInstance((Class<?>) j2b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public h2b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public e2b N;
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

    public j2b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static atb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static j2b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, nj njVar) {
        return njVar == null || u(i, njVar.a).p().b >= njVar.b;
    }

    public static void c(String str) {
        e Q = LaunchActivity.Q();
        ((Q == null || Q.visibleDialog != null) ? p31.Y() : p31.b0(Q)).Q(R.raw.error, 36, p31.W(str)).j();
    }

    public static void d0(Context context, atb atbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        String M0 = ue6.M0(2131744704, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131744705, null);
        m00.u(null, 2131747545, alertDialog$Builder, null);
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

    public static j2b t(int i) {
        return v(i, false);
    }

    public static j2b u(int i, oj ojVar) {
        return v(i, ojVar == oj.b);
    }

    public static j2b v(int i, boolean z) {
        j2b j2bVar;
        j2b j2bVar2 = S[z ? 1 : 0][i];
        if (j2bVar2 != null) {
            return j2bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            j2bVar = S[z ? 1 : 0][i];
            if (j2bVar == null) {
                j2b[] j2bVarArr = S[z ? 1 : 0];
                j2b j2bVar3 = new j2b(i, z);
                j2bVarArr[i] = j2bVar3;
                j2bVar = j2bVar3;
            }
        }
        return j2bVar;
    }

    public final long A(int i, long j) {
        h2b h2bVar = this.B;
        if (h2bVar == null) {
            return 0L;
        }
        c2b c2bVar = h2bVar.a;
        if (c2bVar.a == j && c2bVar.b == i && h2bVar.l) {
            return h2bVar.h;
        }
        return 0L;
    }

    public final long B(z77 z77Var) {
        TLRPC.Message message;
        if (z77Var == null || (message = z77Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || z77Var.k3()) && z77Var.k.fwd_from != null) ? A(z77Var.k.fwd_from.saved_from_msg_id, z77Var.Z0()) : A(z77Var.e1(), z77.B0(z77Var.k));
    }

    public final z1b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        z1b z1bVar = (z1b) longSparseArray.get(j);
        if (z1bVar != null || !z) {
            return z1bVar;
        }
        z1b z1bVar2 = new z1b(this.a, j);
        longSparseArray.put(j, z1bVar2);
        return z1bVar2;
    }

    public final a2b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        a2b a2bVar = (a2b) longSparseArray.get(j);
        if (a2bVar != null || !z) {
            return a2bVar;
        }
        a2b a2bVar2 = new a2b(this.a, j, true);
        longSparseArray.put(j, a2bVar2);
        return a2bVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, vhc vhcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        atb F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new gt0((Object) this, (Object) vhcVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = fg7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = ix0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new gxa(this, vhcVar, (byte) 3));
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

    public final void H(long j, vhc vhcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            vhcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new zb7((Object) this, j, (Object) vhcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, vhc vhcVar) {
        hd hdVar = new hd(3, null, a.b);
        hdVar.q(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new mu0((Object) this, (Object) hdVar, (Object) inputSavedStarGift, (Object) vhcVar, (byte) 21));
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
        a2b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        z1b z1bVar = (z1b) this.K.get(j);
        if (z1bVar != null) {
            z1bVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            a2b D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            z1b z1bVar = (z1b) this.K.get(j);
            if (z1bVar != null) {
                z1bVar.g();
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
            if (((a2b) longSparseArray.valueAt(i)).j(str)) {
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
            z1b z1bVar = (z1b) longSparseArray2.valueAt(i2);
            a2b a2bVar = z1bVar.g;
            boolean z = a2bVar != null && a2bVar.j(str);
            Iterator it = z1bVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((a2b) it.next()).j(str);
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
        fg7.s1(i).j4(arrayList2, true);
        fg7.s1(i).c4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new mm((byte) 14)), new mm((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new mm((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        or7.f(i).k(or7.G3, new Object[0]);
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
                vi7 a0 = vi7.a0(i);
                a0.a.c(new gh7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        fg7.s1(i).j4(tL_starGifts.users, false);
        fg7.s1(i).c4(tL_starGifts.chats, false);
        vi7.a0(i).n1(tL_starGifts.users, tL_starGifts.chats, true, true);
        arrayList.clear();
        arrayList.addAll(tL_starGifts.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new mm((byte) 17)), new mm((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new mm((byte) 19)));
        this.F = tL_starGifts.hash;
        this.G = System.currentTimeMillis();
        or7.f(i).k(or7.G3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        vi7 a02 = vi7.a0(i);
        a02.a.c(new gh7(a02, arrayList4, i3, j));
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
                lm9 lm9Var = new lm9(this, (byte) 10);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new su9(lm9Var, (byte) 3));
                return;
            }
            ioa ioaVar = new ioa(this, (byte) 6);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            vi7 a0 = vi7.a0(i);
            a0.a.c(new jt7(a0, arrayList3, arrayList2, arrayList, ioaVar, (byte) 28));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new l1b(this, (byte) 0));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new w22(this, i, (byte) 6));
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
    public final void X(z77 z77Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, vhc vhcVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        yx0 yx0Var;
        xf9 xf9Var;
        s1b s1bVar;
        z77 z77Var2;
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
        u3b u3bVar;
        ViewGroup viewGroup4;
        iq5 iq5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        fg7.s1(this.a).j4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        atb F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new n6a((Object) this, (Object) runnable, (Object) z77Var, (Object) inputInvoice, (Object) tL_payments_paymentFormStars, (Object) vhcVar, (byte) 8));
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
            if (z77Var == null || z77Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = z77Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? z77.B0(message3) : bh3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User X12 = fg7.s1(i8).X1(Long.valueOf(j4));
                String r = rgc.r(X12);
                z2 = !rgc.v(X12);
                str = r;
                z = false;
                j2 = j3;
            } else {
                fg7 s1 = fg7.s1(i8);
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
            s1b s1bVar2 = new s1b(this, j5, zArr, vhcVar, context2, F, z2, str, z77Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            xf9 xf9Var2 = new xf9(this, zArr, vhcVar);
            yx0 h = nm9.h(1, F, context2, false);
            TLRPC.User X13 = fg7.s1(i10).X1(Long.valueOf(j4));
            LinearLayout i11 = nm9.i(context2, 1);
            i11.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new t3b(context2, 40, 0), vxe.c(-1.0f, -1));
            if (z77Var == null || (message2 = z77Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                yx0Var = h;
                xf9Var = xf9Var2;
                s1bVar = s1bVar2;
                z77Var2 = z77Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    ne0 ne0Var = new ne0(context2);
                    ne0Var.setRoundRadius(gl.M(18.0f));
                    ne0Var.q(iq5.p(c3d.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(ne0Var, vxe.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, vxe.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(gl.o1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(m4b.U0("XTR ".concat(ue6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(gl.M(5.33f), 0, gl.M(5.33f), 0);
                    textView.setBackground(etb.b0(gl.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = gl.M(20.0f);
                    int i12 = etb.h5;
                    ShapeDrawable b0 = etb.b0(M, etb.v0(i12, F));
                    ytb M2 = cub.M(i12);
                    frameLayout3.setBackground(b0);
                    cub.j(frameLayout3, b0, M2, null, F);
                    frameLayout3.setPadding(gl.M(1.33f), gl.M(1.33f), gl.M(1.33f), gl.M(1.33f));
                    frameLayout3.addView(textView, vxe.r(-2, 16, or7.D1));
                    frameLayout2.addView(frameLayout3, vxe.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    b4b b4bVar = new b4b(i10, F, context2);
                    g4f.a(b4bVar);
                    b4bVar.setOnClickListener(new i3b(b4bVar, r2));
                    viewGroup.addView(b4bVar, vxe.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    i11.addView(viewGroup, vxe.r(-1, or7.B1, 7));
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(r2, f);
                    textView2.setTypeface(gl.o());
                    int i13 = etb.j5;
                    cub.X(textView2, i13, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = ue6.M0(2131744759, null);
                        }
                        textView2.setText(yw3.m(M0, textView2.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        textView2.setText(yw3.m(webDocument != null ? str4 : ue6.M0(2131744766, null), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    or7.i(textView2);
                    textView2.setGravity(17);
                    i11.addView(textView2, vxe.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout i14 = nm9.i(context2, 0);
                        int M3 = gl.M(28.0f);
                        int i15 = etb.a7;
                        Drawable b02 = etb.b0(M3, etb.v0(i15, F));
                        ytb M4 = cub.M(i15);
                        i14.setBackground(b02);
                        cub.j(i14, b02, M4, null, F);
                        ne0 ne0Var2 = new ne0(context2);
                        ne0Var2.setRoundRadius(gl.M(14.0f));
                        bc0 bc0Var = new bc0((atb) null);
                        bc0Var.q(X13);
                        ne0Var2.g(X13, bc0Var);
                        i14.addView(ne0Var2, vxe.o(28, 28));
                        TextView textView3 = new TextView(context2);
                        textView3.setTextSize(r2, 13.0f);
                        cub.X(textView3, etb.G6, F);
                        textView3.setText(rgc.r(X13));
                        i14.addView(textView3, vxe.t(-2, -2, 16, 6, 0, 10, 0));
                        i11.addView(i14, vxe.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView4 = new TextView(context2);
                    textView4.setTextSize(r2, 14.0f);
                    cub.X(textView4, i13, F);
                    if (z77Var2 == null && (message = z77Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long B0 = z77.B0(message);
                        TLRPC.Message message4 = z77Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            B0 = bh3.n(peer);
                        }
                        if (B0 < 0 && z77Var2.Z0() > 0 && (X1 = fg7.s1(i10).X1(Long.valueOf(z77Var2.Z0()))) != null && X1.bot) {
                            B0 = X1.id;
                        }
                        if (B0 >= 0) {
                            TLRPC.User X14 = fg7.s1(i10).X1(Long.valueOf(B0));
                            str2 = rgc.r(X14);
                            if (X14 != null && X14.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) z77Var2.k.media;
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
                                        G4 = ue6.M0(2131744775, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = ue6.G(i16, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = ue6.G(i17, str3, objArr);
                                } else if (i16 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i18 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = ue6.M0(2131744774, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = ue6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = ue6.G(i18, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i19 = (int) j5;
                                    if (i16 == r2) {
                                        G = ue6.M0(2131744775, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = ue6.G(i16, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M03 = i3 == r2 ? ue6.M0(2131744774, null) : ue6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M03;
                                    objArr3[2] = str2;
                                    G2 = ue6.G(i19, str5, objArr3);
                                }
                                textView4.setText(gl.T2(G2));
                            }
                        } else {
                            TLRPC.Chat M04 = fg7.s1(i10).M0(Long.valueOf(-B0));
                            str2 = M04 != null ? M04.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) z77Var2.k.media;
                        i3 = 0;
                        int i162 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView4.setText(gl.T2(G2));
                    } else if (i <= 0) {
                        String r3 = rgc.r(X13);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView4.setText(gl.T2(ue6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = rgc.r(X13);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView4.setText(gl.T2(ue6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView4.setMaxWidth(kj5.a(textView4.getText(), textView4.getPaint()));
                    textView4.setGravity(17);
                    i11.addView(textView4, vxe.t(-2, -2, 1, 0, 6, 0, 18));
                    o51 o51Var = new o51(F, context2, r2);
                    if (i <= 0) {
                        o51Var.i(m4b.T0(gl.T2(ue6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        o51Var.i(m4b.T0(gl.T2(ue6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    i11.addView(o51Var, vxe.c(48.0f, -1));
                    t96 t96Var = new t96(context2, F);
                    cub.X(t96Var, etb.z6, F);
                    cub.G(t96Var, etb.Xc, F);
                    t96Var.setTextSize(r2, 14.0f);
                    t96Var.setText(gl.O2(ue6.M0(i <= 0 ? 2131744763 : 2131744770, null), -1, 0, new lg1(context2, (byte) 20), null));
                    t96Var.setGravity(17);
                    i11.addView(t96Var, vxe.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    yx0 yx0Var2 = yx0Var;
                    yx0Var2.N = i11;
                    o51Var.setOnClickListener(new zy4(s1bVar, yx0Var2, o51Var, (byte) 23));
                    yx0Var2.setOnDismissListener(new te8(xf9Var, (byte) 10));
                    yx0Var2.G();
                    yx0Var2.show();
                }
                ne0 ne0Var3 = new ne0(context2);
                ne0Var3.setRoundRadius(gl.M(80.0f));
                bc0 bc0Var2 = new bc0((atb) null);
                bc0Var2.q(X13);
                ne0Var3.g(X13, bc0Var2);
                viewGroup5.addView(ne0Var3, vxe.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                u3b u3bVar2 = new u3b(context2, context2);
                u3bVar2.setRoundRadius(gl.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) z77Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    yx0Var = h;
                    xf9Var = xf9Var2;
                    s1bVar = s1bVar2;
                    z77Var2 = z77Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        iq5Var = iq5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, z77Var.k);
                        u3bVar = u3bVar2;
                        xf9Var = xf9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                u3bVar = u3bVar2;
                                xf9Var = xf9Var2;
                                iq5Var = iq5.i(ud4.x(messageMedia.photo.sizes, gl.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                u3bVar = u3bVar2;
                                xf9Var = xf9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    iq5Var = iq5.c(ud4.x(messageMedia.document.thumbs, gl.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            u3bVar = u3bVar2;
                            xf9Var = xf9Var2;
                        }
                        viewGroup4 = frameLayout;
                        iq5Var = null;
                        yx0Var = h;
                        s1bVar = s1bVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        u3bVar2 = u3bVar;
                        u3bVar2.k(iq5Var, "80_80_b2", null, null, null, z77Var);
                        z77Var2 = z77Var;
                    }
                    viewGroup4 = frameLayout;
                    yx0Var = h;
                    s1bVar = s1bVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    u3bVar2 = u3bVar;
                    u3bVar2.k(iq5Var, "80_80_b2", null, null, null, z77Var);
                    z77Var2 = z77Var;
                }
                viewGroup3.addView(u3bVar2, vxe.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            b4b b4bVar2 = new b4b(i10, F, context2);
            g4f.a(b4bVar2);
            b4bVar2.setOnClickListener(new i3b(b4bVar2, r2));
            viewGroup.addView(b4bVar2, vxe.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            i11.addView(viewGroup, vxe.r(-1, or7.B1, 7));
            TextView textView22 = new TextView(context2);
            textView22.setTextSize(r2, f);
            textView22.setTypeface(gl.o());
            int i132 = etb.j5;
            cub.X(textView22, i132, F);
            if (i <= 0) {
            }
            or7.i(textView22);
            textView22.setGravity(17);
            i11.addView(textView22, vxe.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView42 = new TextView(context2);
            textView42.setTextSize(r2, 14.0f);
            cub.X(textView42, i132, F);
            if (z77Var2 == null) {
            }
            if (i <= 0) {
            }
            textView42.setMaxWidth(kj5.a(textView42.getText(), textView42.getPaint()));
            textView42.setGravity(17);
            i11.addView(textView42, vxe.t(-2, -2, 1, 0, 6, 0, 18));
            o51 o51Var2 = new o51(F, context2, r2);
            if (i <= 0) {
            }
            i11.addView(o51Var2, vxe.c(48.0f, -1));
            t96 t96Var2 = new t96(context2, F);
            cub.X(t96Var2, etb.z6, F);
            cub.G(t96Var2, etb.Xc, F);
            t96Var2.setTextSize(r2, 14.0f);
            t96Var2.setText(gl.O2(ue6.M0(i <= 0 ? 2131744763 : 2131744770, null), -1, 0, new lg1(context2, (byte) 20), null));
            t96Var2.setGravity(17);
            i11.addView(t96Var2, vxe.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            yx0 yx0Var22 = yx0Var;
            yx0Var22.N = i11;
            o51Var2.setOnClickListener(new zy4(s1bVar, yx0Var22, o51Var2, (byte) 23));
            yx0Var22.setOnDismissListener(new te8(xf9Var, (byte) 10));
            yx0Var22.G();
            yx0Var22.show();
        }
    }

    public final void Y(final z77 z77Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final vhc vhcVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final atb F = F();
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
            if (z77Var != null) {
                TLRPC.Message message = z77Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? z77.B0(message) : bh3.n(peer);
                if (j < 0 && z77Var.Z0() > 0 && (X1 = fg7.s1(this.a).X1(Long.valueOf(z77Var.Z0()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = rgc.r(fg7.s1(i2).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j3));
                str = M0 == null ? "" : M0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tL_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: v0b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final j2b j2bVar = j2b.this;
                    final vhc vhcVar2 = vhcVar;
                    final z77 z77Var2 = z77Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final atb atbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    gl.d3(new Runnable() { // from class: y0b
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
                            a56 a56Var;
                            TLRPC.Message message2;
                            j2b j2bVar2 = j2b.this;
                            TLObject tLObject2 = tLObject;
                            vhc vhcVar3 = vhcVar2;
                            z77 z77Var4 = z77Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            atb atbVar2 = atbVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e Q = LaunchActivity.Q();
                            p31 Y = (Q == null || Q.visibleDialog != null) ? p31.Y() : p31.b0(Q);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    z77Var3 = z77Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!fg7.s1(j2bVar2.a).i5()) {
                                            vhcVar3.a(Boolean.FALSE);
                                            j2b.d0(context3, atbVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            c4b c4bVar = new c4b(context3, atbVar2, j6, 0, str6, new n6a((Object) j2bVar2, (Object) zArr, (Object) z77Var4, (Object) inputInvoice3, (Object) tL_payments_paymentFormStars3, (Object) vhcVar3, (byte) 7), j7);
                                            c4bVar.setOnDismissListener(new fy0(vhcVar3, zArr));
                                            c4bVar.show();
                                            return;
                                        }
                                    }
                                    z77Var3 = z77Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                        JSONObject u = ix0.u(atbVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                            tL_payments_getPaymentForm.flags |= 1;
                                        }
                                        tL_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(j2bVar2.a).sendRequest(tL_payments_getPaymentForm, new tn0((Object) j2bVar2, (Object) z77Var3, (Object) inputInvoice3, (Object) vhcVar3, (Object) Y, (byte) 18));
                                        return;
                                    }
                                }
                                vhcVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (z77Var3 != null) {
                                    TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                                    tL_messages_getExtendedMedia.peer = fg7.s1(j2bVar2.a).j1(j7);
                                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(z77Var3.e1()));
                                    ConnectionsManager.getInstance(j2bVar2.a).sendRequest(tL_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            vhcVar3.a(Boolean.TRUE);
                            Utilities.d.c(new f1b(j2bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (z77Var4 != null && (message2 = z77Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = m00.e(context3, R.drawable.star_small_inner);
                                String M02 = ue6.M0(2131744732, null);
                                SpannableStringBuilder T2 = gl.T2(ue6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                e31 e31Var = new e31(Y.X(), Y.c);
                                e31Var.a.setImageDrawable(e);
                                e31Var.b.setText(M02);
                                e31Var.c.setText(T2);
                                Y.b(e31Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, ue6.M0(2131744696, null), gl.T2(ue6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null && (a56Var = launchActivity.w0) != null) {
                                        a56Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        j2bVar2.Q(true);
                                    }
                                    if (z77Var4 == null) {
                                        TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia2 = new TLRPC.TL_messages_getExtendedMedia();
                                        tL_messages_getExtendedMedia2.peer = fg7.s1(j2bVar2.a).j1(j7);
                                        tL_messages_getExtendedMedia2.id.add(Integer.valueOf(z77Var4.e1()));
                                        ConnectionsManager.getInstance(j2bVar2.a).sendRequest(tL_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, ue6.M0(2131744798, null), gl.T2(ue6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                a56Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            j2bVar2.Q(true);
                            if (z77Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, ohc ohcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        atb F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new zc7(this, ohcVar, j, str2, context, F, chatInvite, str));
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
            int e1 = ((z77) obj).e1();
            hashSet.add(Integer.valueOf(e1));
            if (this.Q.remove(Integer.valueOf(e1))) {
                this.R.put(Integer.valueOf(e1), new qxa((Object) this, (Object) hashSet, runnable, (byte) 6));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        x3c x3cVar = fg7.s1(i).h4;
        TLRPC.TL_forumTopic f = x3cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            fl6 fl6Var = x3cVar.a;
            if (((ArrayList) fl6Var.f(j)) != null) {
                x3cVar.getMessagesStorage().D1(x3cVar.getConnectionsManager().getCurrentTime(), -j, (List) fl6Var.f(j), true);
            }
            or7.f(i).k(or7.P3, Long.valueOf(j2));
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
    public final void b(z77 z77Var) {
        boolean z;
        z74 z74Var;
        e S2;
        e2b e2bVar;
        TLRPC.Message message = z77Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || z77.c3(message)) {
                return;
            }
            e2b e2bVar2 = this.N;
            if (e2bVar2 == null || e2bVar2.g <= 0 || !e2bVar2.m || e2bVar2.n || e2bVar2.o) {
                if (!ij.a0(this.a, z77.B0(z77Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(z77.B0(z77Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(z77.B0(z77Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int e1 = z77Var.e1();
                if (z) {
                    this.Q.add(Integer.valueOf(e1));
                }
                long B0 = z77.B0(z77Var.k);
                ra raVar = new ra((byte) 7, this, z);
                z74Var = new z74((Object) this, z, e1, (byte) 5);
                S2 = LaunchActivity.S();
                e2bVar = this.N;
                if (e2bVar != null && (e2bVar.o || e2bVar.n)) {
                    this.N = null;
                    e2bVar = null;
                }
                if (e2bVar != null) {
                    if (S2 != null && !S2.isRemovingFromStack()) {
                        e2b e2bVar3 = this.N;
                        if (e2bVar3.b == B0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                }
                if (S2 != null || S2.isRemovingFromStack()) {
                    z74Var.run();
                }
                e2b e2bVar4 = this.N;
                if (e2bVar4 == null) {
                    e2bVar4 = new e2b(S2, B0);
                    this.N = e2bVar4;
                }
                f31 f31Var = e2bVar4.e;
                b31 b31Var = e2bVar4.d;
                d2b d2bVar = e2bVar4.p;
                if (e2bVar4.n || e2bVar4.o) {
                    z74Var.run();
                    return;
                }
                e2bVar4.g++;
                e2bVar4.k.add(z77Var);
                e2bVar4.h += j;
                e2bVar4.i = raVar;
                e2bVar4.j.add(z74Var);
                if (e2bVar4.m && !z) {
                    e2bVar4.m = false;
                    gl.r(d2bVar);
                    h31 h31Var = e2bVar4.c;
                    h31Var.j = 5000;
                    h31Var.i(true);
                    if (System.currentTimeMillis() - e2bVar4.l > 500) {
                        f31Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        f31Var.setAlpha(0.0f);
                        f31Var.setVisibility(8);
                    }
                }
                i2b i2bVar = e2bVar4.f;
                if (i2bVar != null && e2bVar4.m) {
                    i2bVar.b = 3000L;
                    gl.r(d2bVar);
                    gl.e3(d2bVar, 3000L);
                }
                hn hnVar = b31Var.b;
                int i = e2bVar4.g;
                hnVar.setText(i == 1 ? ue6.M0(2131747417, null) : ue6.G(i, "PaidMessageSentTitle", new Object[0]));
                b31Var.c.setText(gl.T2(ue6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) e2bVar4.h))));
                b31Var.a.d();
                return;
            }
            z = true;
            int e12 = z77Var.e1();
            if (z) {
            }
            long B02 = z77.B0(z77Var.k);
            ra raVar2 = new ra((byte) 7, this, z);
            z74Var = new z74((Object) this, z, e12, (byte) 5);
            S2 = LaunchActivity.S();
            e2bVar = this.N;
            if (e2bVar != null) {
                this.N = null;
                e2bVar = null;
            }
            if (e2bVar != null) {
            }
            if (S2 != null) {
            }
            z74Var.run();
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
            ((a2b) longSparseArray.valueAt(i2)).o(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            z1b z1bVar = (z1b) longSparseArray2.valueAt(i);
            a2b a2bVar = z1bVar.g;
            if (a2bVar != null) {
                a2bVar.o(tL_starGiftUnique);
            }
            Iterator it = z1bVar.h.values().iterator();
            while (it.hasNext()) {
                ((a2b) it.next()).o(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h2b c0(final z77 z77Var, final ov1 ov1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        c2b b = c2b.b(z77Var);
        int i = this.a;
        j2b v = v(i, false);
        Context q = q(ov1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = ov1Var.a();
            if (a >= 0) {
                str = rgc.l(ov1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(-a));
                if (M0 != null) {
                    str = M0.title;
                }
            }
            final byte b2 = 0;
            new c4b(q, ov1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: q1b
                public final /* synthetic */ j2b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(z77Var, ov1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(z77Var, ov1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        h2b h2bVar = this.B;
        if (h2bVar == null || !h2bVar.a.equals(b)) {
            h2b h2bVar2 = this.B;
            if (h2bVar2 != null) {
                h2bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            h2b h2bVar3 = new h2b(this, b, z77Var, ov1Var, z);
            this.B = h2bVar3;
            h2bVar3.n = l;
        }
        if (this.B.h + j > fg7.s1(i).l4.H2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new h2b(this, b, z77Var, ov1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = ov1Var.a();
            if (a2 >= 0) {
                str2 = rgc.l(ov1Var.getMessagesController().X1(Long.valueOf(a2)));
            } else {
                TLRPC.Chat M02 = ov1Var.getMessagesController().M0(Long.valueOf(-a2));
                str2 = M02 != null ? M02.title : "";
            }
            final byte b3 = 1;
            new c4b(q, ov1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: q1b
                public final /* synthetic */ j2b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(z77Var, ov1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(z77Var, ov1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        h2b h2bVar4 = this.B;
        if (z77Var != null) {
            TLRPC.Message message = z77Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = z77Var.k;
                message2.reactions.reactions_as_tags = z77.B0(message2) == dgc.h(z77Var.K1).e();
                z77Var.k.reactions.can_see_list = z77Var.o3() || z77Var.p3();
            }
            for (int i2 = 0; i2 < z77Var.k.reactions.results.size(); i2++) {
                if (!(z77Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            f2b f2bVar = h2bVar4.p;
            j2b j2bVar = h2bVar4.q;
            int i3 = j2bVar.a;
            b31 b31Var = h2bVar4.e;
            z77 z77Var2 = h2bVar4.b;
            if (!h2bVar4.i || h2bVar4.j) {
                boolean z4 = r11.a;
            } else {
                h2bVar4.h += j;
                System.currentTimeMillis();
                b31Var.c.a();
                b31Var.c.c(gl.T2(ue6.G((int) h2bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (h2bVar4.m) {
                    h2bVar4.f.b = 5000L;
                    gl.r(f2bVar);
                    gl.e3(f2bVar, 5000L);
                }
                int i4 = or7.o1;
                if (z3) {
                    h2bVar4.l = true;
                    z77Var2.f((int) j, h2bVar4.c(), true);
                    j2bVar.g += j;
                    or7.f(i3).k(i4, Long.valueOf(z77.B0(z77Var2.k)), Integer.valueOf(z77Var2.e1()), z77Var2.k.reactions);
                    or7.f(i3).k(or7.z3, new Object[0]);
                } else {
                    h2bVar4.l = false;
                    TLRPC.Message message3 = z77Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = z77Var2.k;
                        message4.reactions.reactions_as_tags = z77.B0(message4) == dgc.h(z77Var2.K1).e();
                        z77Var2.k.reactions.can_see_list = z77Var2.o3() || z77Var2.p3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < z77Var2.k.reactions.results.size(); i5++) {
                        if (z77Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = z77Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        z77Var2.k.reactions.results.add(0, tL_reactionCount);
                        h2bVar4.k--;
                    }
                    or7.f(i3).k(i4, Long.valueOf(z77.B0(z77Var2.k)), Integer.valueOf(z77Var2.e1()), z77Var2.k.reactions);
                    h2bVar4.k += j;
                }
                b31Var.b.setText(h2bVar4.d());
            }
            h2b h2bVar5 = this.B;
            h2bVar5.n = l;
            return h2bVar5;
        }
        if (!z) {
            z3 = false;
            f2b f2bVar2 = h2bVar4.p;
            j2b j2bVar2 = h2bVar4.q;
            int i32 = j2bVar2.a;
            b31 b31Var2 = h2bVar4.e;
            z77 z77Var22 = h2bVar4.b;
            if (h2bVar4.i) {
            }
            boolean z42 = r11.a;
            h2b h2bVar52 = this.B;
            h2bVar52.n = l;
            return h2bVar52;
        }
        z3 = true;
        f2b f2bVar22 = h2bVar4.p;
        j2b j2bVar22 = h2bVar4.q;
        int i322 = j2bVar22.a;
        b31 b31Var22 = h2bVar4.e;
        z77 z77Var222 = h2bVar4.b;
        if (h2bVar4.i) {
        }
        boolean z422 = r11.a;
        h2b h2bVar522 = this.B;
        h2bVar522.n = l;
        return h2bVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, ohc ohcVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!fg7.s1(i).i5()) {
            e Q = LaunchActivity.Q();
            if (Q == null || Q.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            }
        }
        boolean z = fg7.s1(this.a).l4.t0.f && inputPeer != null;
        if ((!r11.b() && ni0.h().j()) || z) {
            if (!ni0.h().j()) {
                ohcVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            j5 j5Var = new j5();
            j5Var.b = "inapp";
            j5Var.a = tL_starsTopupOption.store_product;
            d59 a = j5Var.a();
            zd4.b("StarsController.buy starts queryProductDetails");
            ni0.h().o(Arrays.asList(a), new nt((Object) ohcVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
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
        JSONObject u = ix0.u(F(), false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new es8(this, ohcVar, tL_inputInvoiceStars, (byte) 18));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final ohc ohcVar) {
        int i;
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final atb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new od7((Object) this, (Object) ohcVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = bh3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = fg7.s1(this.a).o1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = ix0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: w0b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final j2b j2bVar = j2b.this;
                    final ohc ohcVar2 = ohcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final atb atbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    gl.d3(new Runnable() { // from class: a1b
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final ohc ohcVar3 = ohcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                j2b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                ohcVar3.a(Boolean.FALSE, null);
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
                            final j2b j2bVar2 = j2b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(j2bVar2.a);
                            final Context context4 = context3;
                            final atb atbVar2 = atbVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: h1b
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final j2b j2bVar3 = j2b.this;
                                    final ohc ohcVar4 = ohcVar3;
                                    final Context context5 = context4;
                                    final atb atbVar3 = atbVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    gl.d3(new Runnable() { // from class: m1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            a56 a56Var;
                                            int i3;
                                            j2b j2bVar4 = j2b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            ohc ohcVar5 = ohcVar4;
                                            Context context6 = context5;
                                            atb atbVar4 = atbVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            p31 Y = (Q == null || Q.visibleDialog != null) ? p31.Y() : p31.b0(Q);
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!fg7.s1(j2bVar4.a).i5()) {
                                                            ohcVar5.a(Boolean.FALSE, null);
                                                            j2b.d0(context6, atbVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            c4b c4bVar = new c4b(context6, atbVar4, j7, 6, str4, new bn1((Object) j2bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) ohcVar5, (byte) 5), 0L);
                                                            c4bVar.setOnDismissListener(new g1b((byte) 1, ohcVar5, zArr));
                                                            c4bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        ohcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                ohcVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.c(new f1b(j2bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            j2bVar4.Q(true);
                                            ohcVar5.a(Boolean.TRUE, null);
                                            yj0 b = ak0.a(j2bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                fg7.s1(j2bVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            fg7.s1(j2bVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity == null || (a56Var = launchActivity.w0) == null) {
                                                return;
                                            }
                                            a56Var.c(true);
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
        long B0 = z77.B0(z77Var.k);
        int i = this.a;
        if (B0 >= 0) {
            fg7.s1(i).f3(fg7.s1(i).X1(Long.valueOf(B0)), 0, true, null);
        } else {
            fg7.s1(i).e3(0, -B0, true);
        }
        p31.b0(LaunchActivity.S()).Q(R.raw.error, 36, m4b.T0(TextUtils.concat(ue6.G((int) z77Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", ue6.G((int) z77Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ohc ohcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final atb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new et0(this, ohcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = bh3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = fg7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = ix0.u(F, false);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: e1b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final j2b j2bVar = j2b.this;
                final ohc ohcVar2 = ohcVar;
                final Context context3 = context2;
                final atb atbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                gl.d3(new Runnable() { // from class: j1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        a56 a56Var;
                        final j2b j2bVar2 = j2b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final ohc ohcVar3 = ohcVar2;
                        Context context4 = context3;
                        atb atbVar2 = atbVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        p31 Y = (Q == null || Q.visibleDialog != null) ? p31.Y() : p31.b0(Q);
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!fg7.s1(j2bVar2.a).i5()) {
                                        ohcVar3.a(Boolean.FALSE, null);
                                        j2b.d0(context4, atbVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        c4b c4bVar = new c4b(context4, atbVar2, j6, 6, str2, new Runnable() { // from class: o1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                j2b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, ohcVar3);
                                            }
                                        }, 0L);
                                        c4bVar.setOnDismissListener(new g1b((byte) 2, ohcVar3, zArr));
                                        c4bVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    ohcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            ohcVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.c(new f1b(j2bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        j2bVar2.D = false;
                        j2bVar2.E = true;
                        j2bVar2.G = 0L;
                        j2bVar2.U();
                        j2bVar2.M(j7);
                        j2bVar2.Q(true);
                        ohcVar3.a(Boolean.TRUE, null);
                        yj0 b = ak0.a(j2bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            fg7.s1(j2bVar2.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        fg7.s1(j2bVar2.a).Y3.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || (a56Var = launchActivity.w0) == null) {
                            return;
                        }
                        a56Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new r59((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final l9a l9aVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final atb F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: p0b
                @Override // java.lang.Runnable
                public final void run() {
                    j2b j2bVar = j2b.this;
                    boolean z3 = j2bVar.e;
                    l9a l9aVar2 = l9aVar;
                    if (z3) {
                        j2bVar.g(starGift, z, z2, j, tL_textWithEntities, l9aVar2);
                    } else {
                        j2b.c("NO_BALANCE");
                        l9aVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = bh3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = fg7.s1(this.a).j1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = ix0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: q0b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final j2b j2bVar = j2b.this;
                final l9a l9aVar2 = l9aVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final atb atbVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                gl.d3(new Runnable() { // from class: d1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final l9a l9aVar3 = l9aVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            j2b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            l9aVar3.a(Boolean.FALSE, null);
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
                        final j2b j2bVar2 = j2b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(j2bVar2.a);
                        final Context context4 = context3;
                        final atb atbVar2 = atbVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: i1b
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final j2b j2bVar3 = j2b.this;
                                final l9a l9aVar4 = l9aVar3;
                                final Context context5 = context4;
                                final atb atbVar3 = atbVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                gl.d3(new Runnable() { // from class: u0b
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        a56 a56Var;
                                        ?? r10;
                                        j2b j2bVar4 = j2b.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        l9a l9aVar5 = l9aVar4;
                                        Context context6 = context5;
                                        atb atbVar4 = atbVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e Q = LaunchActivity.Q();
                                        p31 Y = (Q == null || Q.visibleDialog != null) ? p31.Y() : p31.b0(Q);
                                        if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!fg7.s1(j2bVar4.a).i5()) {
                                                        l9aVar5.a(Boolean.FALSE, null);
                                                        j2b.d0(context6, atbVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        c4b c4bVar = new c4b(context6, atbVar4, j7, 6, str5, new k1b(j2bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, l9aVar5), 0L);
                                                        c4bVar.setOnDismissListener(new ff(l9aVar5, zArr, (byte) 16));
                                                        c4bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    l9aVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    l9aVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            l9aVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.c(new f1b(j2bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        j2bVar4.D = false;
                                        j2bVar4.E = true;
                                        j2bVar4.G = 0L;
                                        j2bVar4.U();
                                        j2bVar4.M(j8);
                                        j2bVar4.Q(true);
                                        l9aVar5.a(Boolean.TRUE, null);
                                        yj0 b = ak0.a(j2bVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            fg7.s1(j2bVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = gl.T2(ue6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull N0 = fg7.s1(j2bVar4.a).N0(j9);
                                            if (N0 != null) {
                                                N0.stargifts_count++;
                                                N0.flags2 |= 262144;
                                                fg7.s1(j2bVar4.a).b4(N0);
                                            }
                                            if (Q instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) Q;
                                                if (profileActivity.a() == j8) {
                                                    zv8 zv8Var = profileActivity.O;
                                                    if (zv8Var != null) {
                                                        zv8Var.N1(true);
                                                        profileActivity.O.f1(14);
                                                        r10 = 0;
                                                        profileActivity.k3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    p31 b0 = p31.b0(Q);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = ue6.M0(2131744753, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = gl.T2(ue6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new od7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            Q.presentFragment(profileActivity2);
                                        } else if ((Q instanceof ov1) && ((ov1) Q).a() == j8) {
                                            p31 b02 = p31.b0(Q);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = ue6.M0(2131744753, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = gl.T2(ue6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            or7 f = or7.f(j2bVar4.a);
                                            int i3 = or7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            or7.f(j2bVar4.a).k(or7.t, Long.valueOf(j8), bool);
                                            ov1 ga = ov1.ga(j8);
                                            ga.whenFullyVisible(new r59((Object) ga, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            Q.presentFragment(ga);
                                        }
                                        fg7.s1(j2bVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || (a56Var = launchActivity.w0) == null) {
                                            return;
                                        }
                                        a56Var.c(true);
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
            new c4b(launchActivity, null, j, 4, str, new jc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        h31 K = p31.b0(S2).K(R.raw.stars_topup, ue6.M0(2131744608, null), ue6.M0(2131744607, null), new oxa((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = fg7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = fg7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() { // from class: n1b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                gl.d3(new ih7(j2b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, ohc ohcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        atb F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = dgc.t0;
            byte b = 0;
            boolean[] zArr = {false};
            v1b v1bVar = new v1b(this, j, i, zArr, ohcVar, context2, F, chatInvite, str);
            w1b w1bVar = new w1b(this, zArr, ohcVar);
            yx0 h = nm9.h(1, F, context2, false);
            LinearLayout i2 = nm9.i(context2, 1);
            i2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new t3b(context2, 40, 0), vxe.c(-1.0f, -1));
            ne0 ne0Var = new ne0(context2);
            ne0Var.setRoundRadius(gl.M(80.0f));
            bc0 bc0Var = new bc0((atb) null);
            bc0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            bc0Var.A = true;
            bc0Var.n = (byte) 0;
            bc0Var.m = false;
            bc0.a(str2, null, null, bc0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                ne0Var.n(iq5.i(ud4.x(photo.sizes, gl.M(80.0f), false, null, false), chatInvite.photo), "80_80", bc0Var, chatInvite);
            } else {
                ne0Var.setImageDrawable(bc0Var);
            }
            frameLayout.addView(ne0Var, vxe.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i3 = etb.h5;
            cub.x(frameLayout, drawable, i3, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, vxe.e(26, 26, 17));
            imageView.setTranslationX(gl.M(26.0f));
            imageView.setTranslationY(gl.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, vxe.e(26, 26, 17));
            imageView2.setTranslationX(gl.M(26.0f));
            imageView2.setTranslationY(gl.M(26.0f));
            b4b b4bVar = new b4b(i, F, context2);
            g4f.a(b4bVar);
            b4bVar.setOnClickListener(new i3b(b4bVar, b));
            frameLayout.addView(b4bVar, vxe.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            i2.addView(frameLayout, vxe.r(-1, or7.B1, 7));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(gl.o());
            int i4 = etb.j5;
            zo8.x(textView, i4, F, null, 2131744656);
            textView.setGravity(17);
            TextView m = zo8.m(i2, textView, vxe.t(-2, -2, 1, 0, 8, 0, 0), context2);
            m.setTextSize(1, 14.0f);
            cub.X(m, i4, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i5 = tL_starsSubscriptionPricing.period;
            if (i5 == 2592000) {
                m.setText(gl.T2(ue6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                m.setText(gl.T2(ue6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i5 == 300 ? "5 minutes" : "a minute")));
            }
            m.setMaxWidth(kj5.a(m.getText(), m.getPaint()));
            m.setGravity(17);
            i2.addView(m, vxe.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView2 = new TextView(context2);
                textView2.setTextSize(1, 14.0f);
                cub.X(textView2, i4, F);
                textView2.setText(yw3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setGravity(17);
                i2.addView(textView2, vxe.t(-2, -2, 1, 0, 6, 0, 22));
            }
            o51 o51Var = new o51(F, context2, true);
            o51Var.i(ue6.M0(2131744665, null), false, true);
            i2.addView(o51Var, vxe.o(-1, 48));
            t96 t96Var = new t96(context2, F);
            t96Var.setText(gl.O2(ue6.M0(2131744664, null), -1, 0, new lg1(context2, (byte) 19), null));
            t96Var.setGravity(17);
            t96Var.setTextSize(1, 13.0f);
            cub.X(t96Var, etb.B6, F);
            cub.G(t96Var, etb.Xc, F);
            i2.addView(t96Var, vxe.t(-1, -2, 49, 14, 14, 14, 6));
            h.N = i2;
            o51Var.setOnClickListener(new zy4(v1bVar, h, o51Var, (byte) 22));
            h.setOnDismissListener(new te8(w1bVar, (byte) 9));
            h.I(i3);
            e S2 = LaunchActivity.S();
            if (!gl.P1() && S2 != null && !gl.t1(S2)) {
                h.U(S2);
            }
            h.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = or7.z3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            or7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            or7.f(i2).k(i, new Object[0]);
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
            a2b a2bVar = (a2b) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < a2bVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) a2bVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final z77 z77Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (z77Var == null) {
            runnable.run();
            return;
        }
        final long B0 = z77.B0(z77Var.k);
        final int e1 = z77Var.e1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) z77Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = fg7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = z77Var.k.date;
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
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: p1b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                gl.d3(new lg7(j2b.this, tLObject, runnable, tL_error, z, B0, e1, z77Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new gxa(this, runnable, (byte) 2));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        nj n = nj.n(this.f);
        return nj.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final nj p() {
        nj m = nj.m(m());
        if (m == null) {
            return nj.j(0L, this.b ? oj.b : oj.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new l1b(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new l1b(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new l1b(this, (byte) 1));
        return this.j;
    }

    public final long x(z77 z77Var) {
        Long l;
        h2b h2bVar = this.B;
        if (h2bVar != null && h2bVar.a.equals(c2b.b(z77Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long z1 = z77Var == null ? null : z77Var.z1();
        if (z1 != null) {
            return z1.longValue();
        }
        Long x1 = fg7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(c2b c2bVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        h2b h2bVar = this.B;
        if (h2bVar != null && h2bVar.a.equals(c2bVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(bh3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = fg7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, vhc vhcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = fg7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = fg7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new ih1(vhcVar, (byte) 2));
    }
}
