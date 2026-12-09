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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s5b {
    public static volatile s5b[][] S = (s5b[][]) Array.newInstance((Class<?>) s5b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public q5b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public n5b N;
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

    public s5b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static iwb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static s5b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, ik ikVar) {
        return ikVar == null || u(i, ikVar.a).p().b >= ikVar.b;
    }

    public static void c(String str) {
        e Q = LaunchActivity.Q();
        ((Q == null || Q.visibleDialog != null) ? m41.Y() : m41.b0(Q)).Q(R.raw.error, 36, m41.W(str)).j();
    }

    public static void d0(Context context, iwb iwbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131744650, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131744651, null);
        k10.u(null, 2131747497, alertDialog$Builder, null);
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

    public static s5b t(int i) {
        return v(i, false);
    }

    public static s5b u(int i, jk jkVar) {
        return v(i, jkVar == jk.b);
    }

    public static s5b v(int i, boolean z) {
        s5b s5bVar;
        s5b s5bVar2 = S[z ? 1 : 0][i];
        if (s5bVar2 != null) {
            return s5bVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            s5bVar = S[z ? 1 : 0][i];
            if (s5bVar == null) {
                s5b[] s5bVarArr = S[z ? 1 : 0];
                s5b s5bVar3 = new s5b(i, z);
                s5bVarArr[i] = s5bVar3;
                s5bVar = s5bVar3;
            }
        }
        return s5bVar;
    }

    public final long A(int i, long j) {
        q5b q5bVar = this.B;
        if (q5bVar == null) {
            return 0L;
        }
        l5b l5bVar = q5bVar.a;
        if (l5bVar.a == j && l5bVar.b == i && q5bVar.l) {
            return q5bVar.h;
        }
        return 0L;
    }

    public final long B(pa7 pa7Var) {
        TLRPC.Message message;
        if (pa7Var == null || (message = pa7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || pa7Var.l3()) && pa7Var.k.fwd_from != null) ? A(pa7Var.k.fwd_from.saved_from_msg_id, pa7Var.a1()) : A(pa7Var.f1(), pa7.B0(pa7Var.k));
    }

    public final i5b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        i5b i5bVar = (i5b) longSparseArray.get(j);
        if (i5bVar != null || !z) {
            return i5bVar;
        }
        i5b i5bVar2 = new i5b(this.a, j);
        longSparseArray.put(j, i5bVar2);
        return i5bVar2;
    }

    public final j5b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        j5b j5bVar = (j5b) longSparseArray.get(j);
        if (j5bVar != null || !z) {
            return j5bVar;
        }
        j5b j5bVar2 = new j5b(this.a, j, true);
        longSparseArray.put(j, j5bVar2);
        return j5bVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, glc glcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        iwb F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new du0((Object) this, (Object) glcVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = xi7.s1(this.a).j1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new u0b(this, glcVar, (byte) 3));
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

    public final void H(long j, glc glcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            glcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new pe7((Object) this, j, (Object) glcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, glc glcVar) {
        de deVar = new de(3, null, a.b);
        deVar.r(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new jv0((Object) this, (Object) deVar, (Object) inputSavedStarGift, (Object) glcVar, (byte) 24));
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
        j5b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        i5b i5bVar = (i5b) this.K.get(j);
        if (i5bVar != null) {
            i5bVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            j5b D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            i5b i5bVar = (i5b) this.K.get(j);
            if (i5bVar != null) {
                i5bVar.g();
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
            if (((j5b) longSparseArray.valueAt(i)).j(str)) {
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
            i5b i5bVar = (i5b) longSparseArray2.valueAt(i2);
            j5b j5bVar = i5bVar.g;
            boolean z = j5bVar != null && j5bVar.j(str);
            Iterator it = i5bVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((j5b) it.next()).j(str);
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
        xi7.s1(i).k4(arrayList2, true);
        xi7.s1(i).d4(arrayList3, true);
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
        dv7.f(i).k(dv7.I3, new Object[0]);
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
                ml7 a0 = ml7.a0(i);
                a0.a.b(new zj7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        xi7.s1(i).k4(tL_starGifts.users, false);
        xi7.s1(i).d4(tL_starGifts.chats, false);
        ml7.a0(i).o1(tL_starGifts.users, tL_starGifts.chats, true, true);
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
        dv7.f(i).k(dv7.I3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        ml7 a02 = ml7.a0(i);
        a02.a.b(new zj7(a02, arrayList4, i3, j));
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
                xx9 xx9Var = new xx9(this, (byte) 10);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new uu9(xx9Var, (byte) 4));
                return;
            }
            hoa hoaVar = new hoa(this, (byte) 7);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ml7 a0 = ml7.a0(i);
            a0.a.b(new q4b(a0, arrayList3, arrayList2, arrayList, hoaVar, (byte) 1));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new w4b(this, (byte) 0));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new s32(this, i, (byte) 6));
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
    public final void X(pa7 pa7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, glc glcVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        vy0 vy0Var;
        gj9 gj9Var;
        d5b d5bVar;
        pa7 pa7Var2;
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
        e7b e7bVar;
        ViewGroup viewGroup4;
        ws5 ws5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        xi7.s1(this.a).k4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        iwb F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new q5a((Object) this, (Object) runnable, (Object) pa7Var, (Object) inputInvoice, (Object) tL_payments_paymentFormStars, (Object) glcVar, (byte) 9));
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
            if (pa7Var == null || pa7Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = pa7Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? pa7.B0(message3) : gi3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User X12 = xi7.s1(i8).X1(Long.valueOf(j4));
                String r = bkc.r(X12);
                z2 = !bkc.v(X12);
                str = r;
                z = false;
                j2 = j3;
            } else {
                xi7 s1 = xi7.s1(i8);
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
            d5b d5bVar2 = new d5b(this, j5, zArr, glcVar, context2, F, z2, str, pa7Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            gj9 gj9Var2 = new gj9(this, zArr, glcVar);
            vy0 h = op9.h(1, F, context2, false);
            TLRPC.User X13 = xi7.s1(i10).X1(Long.valueOf(j4));
            LinearLayout j6 = op9.j(context2, 1);
            j6.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new d7b(context2, 40, 0), k1f.c(-1.0f, -1));
            if (pa7Var == null || (message2 = pa7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                vy0Var = h;
                gj9Var = gj9Var2;
                d5bVar = d5bVar2;
                pa7Var2 = pa7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    lf0 lf0Var = new lf0(context2);
                    lf0Var.setRoundRadius(bm.M(18.0f));
                    lf0Var.q(ws5.p(q6d.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(lf0Var, k1f.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, k1f.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(bm.q1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(y7b.U0("XTR ".concat(kh6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(bm.M(5.33f), 0, bm.M(5.33f), 0);
                    textView.setBackground(nwb.b0(bm.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = bm.M(20.0f);
                    int i11 = nwb.h5;
                    ShapeDrawable b0 = nwb.b0(M, nwb.w0(i11, F));
                    hxb M2 = lxb.M(i11);
                    frameLayout3.setBackground(b0);
                    lxb.j(frameLayout3, b0, M2, null, F);
                    frameLayout3.setPadding(bm.M(1.33f), bm.M(1.33f), bm.M(1.33f), bm.M(1.33f));
                    frameLayout3.addView(textView, k1f.r(-2, 16, dv7.D1));
                    frameLayout2.addView(frameLayout3, k1f.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    l7b l7bVar = new l7b(i10, F, context2);
                    w7f.a(l7bVar);
                    l7bVar.setOnClickListener(new r6b(l7bVar, r2));
                    viewGroup.addView(l7bVar, k1f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, k1f.r(-1, dv7.B1, 7));
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(r2, f);
                    textView2.setTypeface(bm.o());
                    int i12 = nwb.j5;
                    lxb.X(textView2, i12, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = kh6.M0(2131744705, null);
                        }
                        textView2.setText(dy3.m(M0, textView2.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        textView2.setText(dy3.m(webDocument != null ? str4 : kh6.M0(2131744712, null), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    dv7.i(textView2);
                    textView2.setGravity(17);
                    j6.addView(textView2, k1f.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout j7 = op9.j(context2, 0);
                        int M3 = bm.M(28.0f);
                        int i13 = nwb.a7;
                        Drawable b02 = nwb.b0(M3, nwb.w0(i13, F));
                        hxb M4 = lxb.M(i13);
                        j7.setBackground(b02);
                        lxb.j(j7, b02, M4, null, F);
                        lf0 lf0Var2 = new lf0(context2);
                        lf0Var2.setRoundRadius(bm.M(14.0f));
                        zc0 zc0Var = new zc0((iwb) null);
                        zc0Var.q(X13);
                        lf0Var2.g(X13, zc0Var);
                        j7.addView(lf0Var2, k1f.o(28, 28));
                        TextView textView3 = new TextView(context2);
                        textView3.setTextSize(r2, 13.0f);
                        lxb.X(textView3, nwb.G6, F);
                        textView3.setText(bkc.r(X13));
                        j7.addView(textView3, k1f.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, k1f.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView4 = new TextView(context2);
                    textView4.setTextSize(r2, 14.0f);
                    lxb.X(textView4, i12, F);
                    if (pa7Var2 == null && (message = pa7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long B0 = pa7.B0(message);
                        TLRPC.Message message4 = pa7Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            B0 = gi3.n(peer);
                        }
                        if (B0 < 0 && pa7Var2.a1() > 0 && (X1 = xi7.s1(i10).X1(Long.valueOf(pa7Var2.a1()))) != null && X1.bot) {
                            B0 = X1.id;
                        }
                        if (B0 >= 0) {
                            TLRPC.User X14 = xi7.s1(i10).X1(Long.valueOf(B0));
                            str2 = bkc.r(X14);
                            if (X14 != null && X14.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) pa7Var2.k.media;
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
                                        G4 = kh6.M0(2131744721, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = kh6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = kh6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = kh6.M0(2131744720, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = kh6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = kh6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = kh6.M0(2131744721, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = kh6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M03 = i3 == r2 ? kh6.M0(2131744720, null) : kh6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M03;
                                    objArr3[2] = str2;
                                    G2 = kh6.G(i17, str5, objArr3);
                                }
                                textView4.setText(bm.V2(G2));
                            }
                        } else {
                            TLRPC.Chat M04 = xi7.s1(i10).M0(Long.valueOf(-B0));
                            str2 = M04 != null ? M04.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) pa7Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView4.setText(bm.V2(G2));
                    } else if (i <= 0) {
                        String r3 = bkc.r(X13);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView4.setText(bm.V2(kh6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = bkc.r(X13);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView4.setText(bm.V2(kh6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView4.setMaxWidth(yl5.a(textView4.getText(), textView4.getPaint()));
                    textView4.setGravity(17);
                    j6.addView(textView4, k1f.t(-2, -2, 1, 0, 6, 0, 18));
                    l61 l61Var = new l61(F, context2, r2);
                    if (i <= 0) {
                        l61Var.i(y7b.T0(bm.V2(kh6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        l61Var.i(y7b.T0(bm.V2(kh6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(l61Var, k1f.c(48.0f, -1));
                    ic6 ic6Var = new ic6(context2, F);
                    lxb.X(ic6Var, nwb.z6, F);
                    lxb.G(ic6Var, nwb.Xc, F);
                    ic6Var.setTextSize(r2, 14.0f);
                    ic6Var.setText(bm.Q2(kh6.M0(i <= 0 ? 2131744709 : 2131744716, null), -1, 0, new ih1(context2, (byte) 20), null));
                    ic6Var.setGravity(17);
                    j6.addView(ic6Var, k1f.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    vy0 vy0Var2 = vy0Var;
                    vy0Var2.N = j6;
                    l61Var.setOnClickListener(new n15(d5bVar, vy0Var2, l61Var, (byte) 23));
                    vy0Var2.setOnDismissListener(new di8(gj9Var, (byte) 10));
                    vy0Var2.G();
                    vy0Var2.show();
                }
                lf0 lf0Var3 = new lf0(context2);
                lf0Var3.setRoundRadius(bm.M(80.0f));
                zc0 zc0Var2 = new zc0((iwb) null);
                zc0Var2.q(X13);
                lf0Var3.g(X13, zc0Var2);
                viewGroup5.addView(lf0Var3, k1f.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                e7b e7bVar2 = new e7b(context2, context2);
                e7bVar2.setRoundRadius(bm.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) pa7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    vy0Var = h;
                    gj9Var = gj9Var2;
                    d5bVar = d5bVar2;
                    pa7Var2 = pa7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        ws5Var = ws5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, pa7Var.k);
                        e7bVar = e7bVar2;
                        gj9Var = gj9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                e7bVar = e7bVar2;
                                gj9Var = gj9Var2;
                                ws5Var = ws5.i(hf4.x(messageMedia.photo.sizes, bm.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                e7bVar = e7bVar2;
                                gj9Var = gj9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    ws5Var = ws5.c(hf4.x(messageMedia.document.thumbs, bm.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            e7bVar = e7bVar2;
                            gj9Var = gj9Var2;
                        }
                        viewGroup4 = frameLayout;
                        ws5Var = null;
                        vy0Var = h;
                        d5bVar = d5bVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        e7bVar2 = e7bVar;
                        e7bVar2.k(ws5Var, "80_80_b2", null, null, null, pa7Var);
                        pa7Var2 = pa7Var;
                    }
                    viewGroup4 = frameLayout;
                    vy0Var = h;
                    d5bVar = d5bVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    e7bVar2 = e7bVar;
                    e7bVar2.k(ws5Var, "80_80_b2", null, null, null, pa7Var);
                    pa7Var2 = pa7Var;
                }
                viewGroup3.addView(e7bVar2, k1f.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            l7b l7bVar2 = new l7b(i10, F, context2);
            w7f.a(l7bVar2);
            l7bVar2.setOnClickListener(new r6b(l7bVar2, r2));
            viewGroup.addView(l7bVar2, k1f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, k1f.r(-1, dv7.B1, 7));
            TextView textView22 = new TextView(context2);
            textView22.setTextSize(r2, f);
            textView22.setTypeface(bm.o());
            int i122 = nwb.j5;
            lxb.X(textView22, i122, F);
            if (i <= 0) {
            }
            dv7.i(textView22);
            textView22.setGravity(17);
            j6.addView(textView22, k1f.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView42 = new TextView(context2);
            textView42.setTextSize(r2, 14.0f);
            lxb.X(textView42, i122, F);
            if (pa7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView42.setMaxWidth(yl5.a(textView42.getText(), textView42.getPaint()));
            textView42.setGravity(17);
            j6.addView(textView42, k1f.t(-2, -2, 1, 0, 6, 0, 18));
            l61 l61Var2 = new l61(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(l61Var2, k1f.c(48.0f, -1));
            ic6 ic6Var2 = new ic6(context2, F);
            lxb.X(ic6Var2, nwb.z6, F);
            lxb.G(ic6Var2, nwb.Xc, F);
            ic6Var2.setTextSize(r2, 14.0f);
            ic6Var2.setText(bm.Q2(kh6.M0(i <= 0 ? 2131744709 : 2131744716, null), -1, 0, new ih1(context2, (byte) 20), null));
            ic6Var2.setGravity(17);
            j6.addView(ic6Var2, k1f.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            vy0 vy0Var22 = vy0Var;
            vy0Var22.N = j6;
            l61Var2.setOnClickListener(new n15(d5bVar, vy0Var22, l61Var2, (byte) 23));
            vy0Var22.setOnDismissListener(new di8(gj9Var, (byte) 10));
            vy0Var22.G();
            vy0Var22.show();
        }
    }

    public final void Y(final pa7 pa7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final glc glcVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final iwb F = F();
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
            if (pa7Var != null) {
                TLRPC.Message message = pa7Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? pa7.B0(message) : gi3.n(peer);
                if (j < 0 && pa7Var.a1() > 0 && (X1 = xi7.s1(this.a).X1(Long.valueOf(pa7Var.a1()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = bkc.r(xi7.s1(i2).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j3));
                str = M0 == null ? "" : M0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tL_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: f4b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final s5b s5bVar = s5b.this;
                    final glc glcVar2 = glcVar;
                    final pa7 pa7Var2 = pa7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final iwb iwbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    bm.f3(new Runnable() { // from class: i4b
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            pa7 pa7Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            s76 s76Var;
                            TLRPC.Message message2;
                            s5b s5bVar2 = s5b.this;
                            TLObject tLObject2 = tLObject;
                            glc glcVar3 = glcVar2;
                            pa7 pa7Var4 = pa7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            iwb iwbVar2 = iwbVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e Q = LaunchActivity.Q();
                            m41 Y = (Q == null || Q.visibleDialog != null) ? m41.Y() : m41.b0(Q);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    pa7Var3 = pa7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!xi7.s1(s5bVar2.a).j5()) {
                                            glcVar3.a(Boolean.FALSE);
                                            s5b.d0(context3, iwbVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            m7b m7bVar = new m7b(context3, iwbVar2, j6, 0, str6, new q5a((Object) s5bVar2, (Object) zArr, (Object) pa7Var4, (Object) inputInvoice3, (Object) tL_payments_paymentFormStars3, (Object) glcVar3, (byte) 8), j7);
                                            m7bVar.setOnDismissListener(new cz0(glcVar3, zArr));
                                            m7bVar.show();
                                            return;
                                        }
                                    }
                                    pa7Var3 = pa7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                        JSONObject u = fy0.u(iwbVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                            tL_payments_getPaymentForm.flags |= 1;
                                        }
                                        tL_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(s5bVar2.a).sendRequest(tL_payments_getPaymentForm, new qo0((Object) s5bVar2, (Object) pa7Var3, (Object) inputInvoice3, (Object) glcVar3, (Object) Y, (byte) 18));
                                        return;
                                    }
                                }
                                glcVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (pa7Var3 != null) {
                                    TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                                    tL_messages_getExtendedMedia.peer = xi7.s1(s5bVar2.a).j1(j7);
                                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(pa7Var3.f1()));
                                    ConnectionsManager.getInstance(s5bVar2.a).sendRequest(tL_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            glcVar3.a(Boolean.TRUE);
                            Utilities.d.b(new p4b(s5bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (pa7Var4 != null && (message2 = pa7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = k10.e(context3, R.drawable.star_small_inner);
                                String M02 = kh6.M0(2131744678, null);
                                SpannableStringBuilder V2 = bm.V2(kh6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                b41 b41Var = new b41(Y.X(), Y.c);
                                b41Var.a.setImageDrawable(e);
                                b41Var.b.setText(M02);
                                b41Var.c.setText(V2);
                                Y.b(b41Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, kh6.M0(2131744642, null), bm.V2(kh6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null && (s76Var = launchActivity.w0) != null) {
                                        s76Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        s5bVar2.Q(true);
                                    }
                                    if (pa7Var4 == null) {
                                        TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia2 = new TLRPC.TL_messages_getExtendedMedia();
                                        tL_messages_getExtendedMedia2.peer = xi7.s1(s5bVar2.a).j1(j7);
                                        tL_messages_getExtendedMedia2.id.add(Integer.valueOf(pa7Var4.f1()));
                                        ConnectionsManager.getInstance(s5bVar2.a).sendRequest(tL_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, kh6.M0(2131744744, null), bm.V2(kh6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                s76Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            s5bVar2.Q(true);
                            if (pa7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, zkc zkcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        iwb F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new pf7(this, zkcVar, j, str2, context, F, chatInvite, str));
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
            int f1 = ((pa7) obj).f1();
            hashSet.add(Integer.valueOf(f1));
            if (this.Q.remove(Integer.valueOf(f1))) {
                this.R.put(Integer.valueOf(f1), new n0b((Object) this, (Object) hashSet, (Object) runnable, (byte) 8));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        f7c f7cVar = xi7.s1(i).j4;
        TLRPC.TL_forumTopic f = f7cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            wn6 wn6Var = f7cVar.a;
            if (((ArrayList) wn6Var.f(j)) != null) {
                f7cVar.getMessagesStorage().E1(f7cVar.getConnectionsManager().getCurrentTime(), -j, (List) wn6Var.f(j), true);
            }
            dv7.f(i).k(dv7.R3, Long.valueOf(j2));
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
    public final void b(pa7 pa7Var) {
        boolean z;
        c94 c94Var;
        e S2;
        n5b n5bVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = pa7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || pa7.d3(message)) {
                return;
            }
            n5b n5bVar2 = this.N;
            if (n5bVar2 == null || n5bVar2.g <= 0 || !n5bVar2.m || n5bVar2.n || n5bVar2.o) {
                if (!dk.a0(this.a, pa7.B0(pa7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(pa7.B0(pa7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(pa7.B0(pa7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int f1 = pa7Var.f1();
                if (z) {
                    this.Q.add(Integer.valueOf(f1));
                }
                long B0 = pa7.B0(pa7Var.k);
                va vaVar = new va((byte) 8, this, z);
                c94Var = new c94((Object) this, z, f1, (byte) 5);
                S2 = LaunchActivity.S();
                n5bVar = this.N;
                if (n5bVar != null && (n5bVar.o || n5bVar.n)) {
                    this.N = null;
                    n5bVar = null;
                }
                if (n5bVar == null) {
                    if (S2 == null || S2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        n5b n5bVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (n5bVar3.b == B0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (S2 != null || S2.isRemovingFromStack()) {
                    c94Var.run();
                }
                n5b n5bVar4 = this.N;
                if (n5bVar4 == null) {
                    n5bVar4 = new n5b(S2, B0);
                    this.N = n5bVar4;
                }
                c41 c41Var = n5bVar4.e;
                y31 y31Var = n5bVar4.d;
                m5b m5bVar = n5bVar4.p;
                if (n5bVar4.n || n5bVar4.o) {
                    c94Var.run();
                    return;
                }
                n5bVar4.g += r15;
                n5bVar4.k.add(pa7Var);
                n5bVar4.h += j;
                n5bVar4.i = vaVar;
                n5bVar4.j.add(c94Var);
                if (n5bVar4.m && !z) {
                    n5bVar4.m = false;
                    bm.r(m5bVar);
                    e41 e41Var = n5bVar4.c;
                    e41Var.j = 5000;
                    e41Var.i(r15);
                    if (System.currentTimeMillis() - n5bVar4.l > 500) {
                        c41Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        c41Var.setAlpha(0.0f);
                        c41Var.setVisibility(8);
                    }
                }
                r5b r5bVar = n5bVar4.f;
                if (r5bVar != null && n5bVar4.m) {
                    r5bVar.b = 3000L;
                    bm.r(m5bVar);
                    bm.g3(m5bVar, 3000L);
                }
                io ioVar = y31Var.b;
                int i2 = n5bVar4.g;
                if (i2 == 1) {
                    G = kh6.M0(2131747369, null);
                    i = 0;
                } else {
                    i = 0;
                    G = kh6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                ioVar.setText(G);
                y31Var.c.setText(bm.V2(kh6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) n5bVar4.h))));
                y31Var.a.d();
                return;
            }
            z = true;
            int f12 = pa7Var.f1();
            if (z) {
            }
            long B02 = pa7.B0(pa7Var.k);
            va vaVar2 = new va((byte) 8, this, z);
            c94Var = new c94((Object) this, z, f12, (byte) 5);
            S2 = LaunchActivity.S();
            n5bVar = this.N;
            if (n5bVar != null) {
                this.N = null;
                n5bVar = null;
            }
            if (n5bVar == null) {
            }
            if (S2 != null) {
            }
            c94Var.run();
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
            ((j5b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            i5b i5bVar = (i5b) longSparseArray2.valueAt(i);
            j5b j5bVar = i5bVar.g;
            if (j5bVar != null) {
                j5bVar.p(tL_starGiftUnique);
            }
            Iterator it = i5bVar.h.values().iterator();
            while (it.hasNext()) {
                ((j5b) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q5b c0(final pa7 pa7Var, final kw1 kw1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        l5b b = l5b.b(pa7Var);
        int i = this.a;
        s5b v = v(i, false);
        Context q = q(kw1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = kw1Var.a();
            if (a >= 0) {
                str = bkc.l(kw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = kw1Var.getMessagesController().M0(Long.valueOf(-a));
                if (M0 != null) {
                    str = M0.title;
                }
            }
            final byte b2 = 0;
            new m7b(q, kw1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: b5b
                public final /* synthetic */ s5b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(pa7Var, kw1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(pa7Var, kw1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        q5b q5bVar = this.B;
        if (q5bVar == null || !q5bVar.a.equals(b)) {
            q5b q5bVar2 = this.B;
            if (q5bVar2 != null) {
                q5bVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            q5b q5bVar3 = new q5b(this, b, pa7Var, kw1Var, z);
            this.B = q5bVar3;
            q5bVar3.n = l;
        }
        if (this.B.h + j > xi7.s1(i).n4.J2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new q5b(this, b, pa7Var, kw1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = kw1Var.a();
            if (a2 >= 0) {
                str2 = bkc.l(kw1Var.getMessagesController().X1(Long.valueOf(a2)));
            } else {
                TLRPC.Chat M02 = kw1Var.getMessagesController().M0(Long.valueOf(-a2));
                str2 = M02 != null ? M02.title : "";
            }
            final byte b3 = 1;
            new m7b(q, kw1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: b5b
                public final /* synthetic */ s5b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(pa7Var, kw1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(pa7Var, kw1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        q5b q5bVar4 = this.B;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = pa7Var.k;
                message2.reactions.reactions_as_tags = pa7.B0(message2) == njc.h(pa7Var.K1).e();
                pa7Var.k.reactions.can_see_list = pa7Var.p3() || pa7Var.q3();
            }
            for (int i2 = 0; i2 < pa7Var.k.reactions.results.size(); i2++) {
                if (!(pa7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            o5b o5bVar = q5bVar4.p;
            s5b s5bVar = q5bVar4.q;
            int i3 = s5bVar.a;
            y31 y31Var = q5bVar4.e;
            pa7 pa7Var2 = q5bVar4.b;
            if (!q5bVar4.i || q5bVar4.j) {
                boolean z4 = o21.a;
            } else {
                q5bVar4.h += j;
                System.currentTimeMillis();
                y31Var.c.a();
                y31Var.c.c(bm.V2(kh6.G((int) q5bVar4.h, "StarsSentText", new Object[0])), true, true);
                if (q5bVar4.m) {
                    q5bVar4.f.b = 5000L;
                    bm.r(o5bVar);
                    bm.g3(o5bVar, 5000L);
                }
                int i4 = dv7.q1;
                if (z3) {
                    q5bVar4.l = true;
                    pa7Var2.f((int) j, q5bVar4.c(), true);
                    s5bVar.g += j;
                    dv7.f(i3).k(i4, Long.valueOf(pa7.B0(pa7Var2.k)), Integer.valueOf(pa7Var2.f1()), pa7Var2.k.reactions);
                    dv7.f(i3).k(dv7.B3, new Object[0]);
                } else {
                    q5bVar4.l = false;
                    TLRPC.Message message3 = pa7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = pa7Var2.k;
                        message4.reactions.reactions_as_tags = pa7.B0(message4) == njc.h(pa7Var2.K1).e();
                        pa7Var2.k.reactions.can_see_list = pa7Var2.p3() || pa7Var2.q3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < pa7Var2.k.reactions.results.size(); i5++) {
                        if (pa7Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = pa7Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        pa7Var2.k.reactions.results.add(0, tL_reactionCount);
                        q5bVar4.k--;
                    }
                    dv7.f(i3).k(i4, Long.valueOf(pa7.B0(pa7Var2.k)), Integer.valueOf(pa7Var2.f1()), pa7Var2.k.reactions);
                    q5bVar4.k += j;
                }
                y31Var.b.setText(q5bVar4.d());
            }
            q5b q5bVar5 = this.B;
            q5bVar5.n = l;
            return q5bVar5;
        }
        if (!z) {
            z3 = false;
            o5b o5bVar2 = q5bVar4.p;
            s5b s5bVar2 = q5bVar4.q;
            int i32 = s5bVar2.a;
            y31 y31Var2 = q5bVar4.e;
            pa7 pa7Var22 = q5bVar4.b;
            if (q5bVar4.i) {
            }
            boolean z42 = o21.a;
            q5b q5bVar52 = this.B;
            q5bVar52.n = l;
            return q5bVar52;
        }
        z3 = true;
        o5b o5bVar22 = q5bVar4.p;
        s5b s5bVar22 = q5bVar4.q;
        int i322 = s5bVar22.a;
        y31 y31Var22 = q5bVar4.e;
        pa7 pa7Var222 = q5bVar4.b;
        if (q5bVar4.i) {
        }
        boolean z422 = o21.a;
        q5b q5bVar522 = this.B;
        q5bVar522.n = l;
        return q5bVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, zkc zkcVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!xi7.s1(i).j5()) {
            e Q = LaunchActivity.Q();
            if (Q == null || Q.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            }
        }
        boolean z = xi7.s1(this.a).n4.v0.f && inputPeer != null;
        if ((!o21.b() && lj0.h().j()) || z) {
            if (!lj0.h().j()) {
                zkcVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            h33 h33Var = new h33();
            h33Var.b = "inapp";
            h33Var.a = tL_starsTopupOption.store_product;
            s89 a = h33Var.a();
            mf4.b("StarsController.buy starts queryProductDetails");
            lj0.h().o(Arrays.asList(a), new lu((Object) zkcVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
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
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new ov8(this, zkcVar, tL_inputInvoiceStars, (byte) 20));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final zkc zkcVar) {
        int i;
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final iwb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new gg7((Object) this, (Object) zkcVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = gi3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = xi7.s1(this.a).o1(j);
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: g4b
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final s5b s5bVar = s5b.this;
                    final zkc zkcVar2 = zkcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final iwb iwbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    bm.f3(new Runnable() { // from class: k4b
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final zkc zkcVar3 = zkcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                s5b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                zkcVar3.a(Boolean.FALSE, null);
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
                            final s5b s5bVar2 = s5b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(s5bVar2.a);
                            final Context context4 = context3;
                            final iwb iwbVar2 = iwbVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: s4b
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final s5b s5bVar3 = s5b.this;
                                    final zkc zkcVar4 = zkcVar3;
                                    final Context context5 = context4;
                                    final iwb iwbVar3 = iwbVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    bm.f3(new Runnable() { // from class: x4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            s76 s76Var;
                                            int i3;
                                            s5b s5bVar4 = s5b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            zkc zkcVar5 = zkcVar4;
                                            Context context6 = context5;
                                            iwb iwbVar4 = iwbVar3;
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
                                                        if (!xi7.s1(s5bVar4.a).j5()) {
                                                            zkcVar5.a(Boolean.FALSE, null);
                                                            s5b.d0(context6, iwbVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            m7b m7bVar = new m7b(context6, iwbVar4, j7, 6, str4, new zn1((Object) s5bVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) zkcVar5, (byte) 5), 0L);
                                                            m7bVar.setOnDismissListener(new r4b((byte) 1, zkcVar5, zArr));
                                                            m7bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        zkcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                zkcVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new p4b(s5bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            s5bVar4.Q(true);
                                            zkcVar5.a(Boolean.TRUE, null);
                                            wk0 b = yk0.a(s5bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                xi7.s1(s5bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            xi7.s1(s5bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity == null || (s76Var = launchActivity.w0) == null) {
                                                return;
                                            }
                                            s76Var.c(true);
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
        pa7 pa7Var = (pa7) list.get(0);
        long B0 = pa7.B0(pa7Var.k);
        int i = this.a;
        if (B0 >= 0) {
            xi7.s1(i).f3(xi7.s1(i).X1(Long.valueOf(B0)), 0, true, null);
        } else {
            xi7.s1(i).e3(0, -B0, true);
        }
        m41.b0(LaunchActivity.S()).Q(R.raw.error, 36, y7b.T0(TextUtils.concat(kh6.G((int) pa7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", kh6.G((int) pa7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final zkc zkcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final iwb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new bu0(this, zkcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = gi3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = xi7.s1(this.a).j1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: o4b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final s5b s5bVar = s5b.this;
                final zkc zkcVar2 = zkcVar;
                final Context context3 = context2;
                final iwb iwbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                bm.f3(new Runnable() { // from class: u4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        s76 s76Var;
                        final s5b s5bVar2 = s5b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final zkc zkcVar3 = zkcVar2;
                        Context context4 = context3;
                        iwb iwbVar2 = iwbVar;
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
                                    if (!xi7.s1(s5bVar2.a).j5()) {
                                        zkcVar3.a(Boolean.FALSE, null);
                                        s5b.d0(context4, iwbVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        m7b m7bVar = new m7b(context4, iwbVar2, j6, 6, str2, new Runnable() { // from class: z4b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                s5b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, zkcVar3);
                                            }
                                        }, 0L);
                                        m7bVar.setOnDismissListener(new r4b((byte) 2, zkcVar3, zArr));
                                        m7bVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    zkcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            zkcVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new p4b(s5bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        s5bVar2.D = false;
                        s5bVar2.E = true;
                        s5bVar2.G = 0L;
                        s5bVar2.U();
                        s5bVar2.M(j7);
                        s5bVar2.Q(true);
                        zkcVar3.a(Boolean.TRUE, null);
                        wk0 b = yk0.a(s5bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            xi7.s1(s5bVar2.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        xi7.s1(s5bVar2.a).a4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || (s76Var = launchActivity.w0) == null) {
                            return;
                        }
                        s76Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new g99((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final nca ncaVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final iwb F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: z3b
                @Override // java.lang.Runnable
                public final void run() {
                    s5b s5bVar = s5b.this;
                    boolean z3 = s5bVar.e;
                    nca ncaVar2 = ncaVar;
                    if (z3) {
                        s5bVar.g(starGift, z, z2, j, tL_textWithEntities, ncaVar2);
                    } else {
                        s5b.c("NO_BALANCE");
                        ncaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = gi3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = xi7.s1(this.a).j1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: a4b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final s5b s5bVar = s5b.this;
                final nca ncaVar2 = ncaVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final iwb iwbVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                bm.f3(new Runnable() { // from class: n4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final nca ncaVar3 = ncaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            s5b.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            ncaVar3.a(Boolean.FALSE, null);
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
                        final s5b s5bVar2 = s5b.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(s5bVar2.a);
                        final Context context4 = context3;
                        final iwb iwbVar2 = iwbVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: t4b
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final s5b s5bVar3 = s5b.this;
                                final nca ncaVar4 = ncaVar3;
                                final Context context5 = context4;
                                final iwb iwbVar3 = iwbVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                bm.f3(new Runnable() { // from class: e4b
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        s76 s76Var;
                                        ?? r10;
                                        s5b s5bVar4 = s5b.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        nca ncaVar5 = ncaVar4;
                                        Context context6 = context5;
                                        iwb iwbVar4 = iwbVar3;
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
                                                    if (!xi7.s1(s5bVar4.a).j5()) {
                                                        ncaVar5.a(Boolean.FALSE, null);
                                                        s5b.d0(context6, iwbVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        m7b m7bVar = new m7b(context6, iwbVar4, j7, 6, str5, new v4b(s5bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, ncaVar5), 0L);
                                                        m7bVar.setOnDismissListener(new bg(ncaVar5, zArr, (byte) 16));
                                                        m7bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    ncaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    ncaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            ncaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new p4b(s5bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        s5bVar4.D = false;
                                        s5bVar4.E = true;
                                        s5bVar4.G = 0L;
                                        s5bVar4.U();
                                        s5bVar4.M(j8);
                                        s5bVar4.Q(true);
                                        ncaVar5.a(Boolean.TRUE, null);
                                        wk0 b = yk0.a(s5bVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            xi7.s1(s5bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = bm.V2(kh6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull N0 = xi7.s1(s5bVar4.a).N0(j9);
                                            if (N0 != null) {
                                                N0.stargifts_count++;
                                                N0.flags2 |= 262144;
                                                xi7.s1(s5bVar4.a).c4(N0);
                                            }
                                            if (Q instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) Q;
                                                if (profileActivity.a() == j8) {
                                                    by8 by8Var = profileActivity.O;
                                                    if (by8Var != null) {
                                                        by8Var.S1(true);
                                                        profileActivity.O.j1(14);
                                                        r10 = 0;
                                                        profileActivity.u3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    m41 b0 = m41.b0(Q);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = kh6.M0(2131744699, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = bm.V2(kh6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new gg7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            Q.presentFragment(profileActivity2);
                                        } else if ((Q instanceof kw1) && ((kw1) Q).a() == j8) {
                                            m41 b02 = m41.b0(Q);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = kh6.M0(2131744699, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = bm.V2(kh6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            dv7 f = dv7.f(s5bVar4.a);
                                            int i3 = dv7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            dv7.f(s5bVar4.a).k(dv7.t, Long.valueOf(j8), bool);
                                            kw1 ga = kw1.ga(j8);
                                            ga.whenFullyVisible(new g99((Object) ga, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            Q.presentFragment(ga);
                                        }
                                        xi7.s1(s5bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || (s76Var = launchActivity.w0) == null) {
                                            return;
                                        }
                                        s76Var.c(true);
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
            new m7b(launchActivity, null, j, 4, str, new vc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        e41 K = m41.b0(S2).K(R.raw.stars_topup, kh6.M0(2131744554, null), kh6.M0(2131744553, null), new mta((byte) 5));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = xi7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = xi7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() { // from class: y4b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.f3(new bk7(s5b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, zkc zkcVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        iwb F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = njc.t0;
            byte b = 0;
            boolean[] zArr = {false};
            f5b f5bVar = new f5b(this, j, i, zArr, zkcVar, context2, F, chatInvite, str);
            fqa fqaVar = new fqa(this, zArr, zkcVar);
            vy0 h = op9.h(1, F, context2, false);
            LinearLayout j2 = op9.j(context2, 1);
            j2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new d7b(context2, 40, 0), k1f.c(-1.0f, -1));
            lf0 lf0Var = new lf0(context2);
            lf0Var.setRoundRadius(bm.M(80.0f));
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            zc0Var.A = true;
            zc0Var.n = (byte) 0;
            zc0Var.m = false;
            zc0.a(str2, null, null, zc0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                lf0Var.n(ws5.i(hf4.x(photo.sizes, bm.M(80.0f), false, null, false), chatInvite.photo), "80_80", zc0Var, chatInvite);
            } else {
                lf0Var.setImageDrawable(zc0Var);
            }
            frameLayout.addView(lf0Var, k1f.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = nwb.h5;
            lxb.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, k1f.e(26, 26, 17));
            imageView.setTranslationX(bm.M(26.0f));
            imageView.setTranslationY(bm.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, k1f.e(26, 26, 17));
            imageView2.setTranslationX(bm.M(26.0f));
            imageView2.setTranslationY(bm.M(26.0f));
            l7b l7bVar = new l7b(i, F, context2);
            w7f.a(l7bVar);
            l7bVar.setOnClickListener(new r6b(l7bVar, b));
            frameLayout.addView(l7bVar, k1f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, k1f.r(-1, dv7.B1, 7));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(bm.o());
            int i3 = nwb.j5;
            js8.x(textView, i3, F, null, 2131744602);
            textView.setGravity(17);
            TextView m = js8.m(j2, textView, k1f.t(-2, -2, 1, 0, 8, 0, 0), context2);
            m.setTextSize(1, 14.0f);
            lxb.X(m, i3, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i4 = tL_starsSubscriptionPricing.period;
            if (i4 == 2592000) {
                m.setText(bm.V2(kh6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                m.setText(bm.V2(kh6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            m.setMaxWidth(yl5.a(m.getText(), m.getPaint()));
            m.setGravity(17);
            j2.addView(m, k1f.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView2 = new TextView(context2);
                textView2.setTextSize(1, 14.0f);
                lxb.X(textView2, i3, F);
                textView2.setText(dy3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setGravity(17);
                j2.addView(textView2, k1f.t(-2, -2, 1, 0, 6, 0, 22));
            }
            l61 l61Var = new l61(F, context2, true);
            l61Var.i(kh6.M0(2131744611, null), false, true);
            j2.addView(l61Var, k1f.o(-1, 48));
            ic6 ic6Var = new ic6(context2, F);
            ic6Var.setText(bm.Q2(kh6.M0(2131744610, null), -1, 0, new ih1(context2, (byte) 19), null));
            ic6Var.setGravity(17);
            ic6Var.setTextSize(1, 13.0f);
            lxb.X(ic6Var, nwb.B6, F);
            lxb.G(ic6Var, nwb.Xc, F);
            j2.addView(ic6Var, k1f.t(-1, -2, 49, 14, 14, 14, 6));
            h.N = j2;
            l61Var.setOnClickListener(new n15(f5bVar, h, l61Var, (byte) 22));
            h.setOnDismissListener(new di8(fqaVar, (byte) 9));
            h.I(i2);
            e S2 = LaunchActivity.S();
            if (!bm.R1() && S2 != null && !bm.v1(S2)) {
                h.U(S2);
            }
            h.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = dv7.B3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            dv7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            dv7.f(i2).k(i, new Object[0]);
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
            j5b j5bVar = (j5b) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < j5bVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) j5bVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final pa7 pa7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (pa7Var == null) {
            runnable.run();
            return;
        }
        final long B0 = pa7.B0(pa7Var.k);
        final int f1 = pa7Var.f1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) pa7Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = xi7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = pa7Var.k.date;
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
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: a5b
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.f3(new dj7(s5b.this, tLObject, runnable, tL_error, z, B0, f1, pa7Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new u0b(this, runnable, (byte) 2));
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
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new w4b(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new w4b(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new w4b(this, (byte) 1));
        return this.j;
    }

    public final long x(pa7 pa7Var) {
        Long l;
        q5b q5bVar = this.B;
        if (q5bVar != null && q5bVar.a.equals(l5b.b(pa7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long A1 = pa7Var == null ? null : pa7Var.A1();
        if (A1 != null) {
            return A1.longValue();
        }
        Long x1 = xi7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(l5b l5bVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        q5b q5bVar = this.B;
        if (q5bVar != null && q5bVar.a.equals(l5bVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(gi3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = xi7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, glc glcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = xi7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = xi7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new fi1(glcVar, (byte) 2));
    }
}
