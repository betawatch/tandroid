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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class tfb {
    public static volatile tfb[][] S = (tfb[][]) Array.newInstance((Class<?>) tfb.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public rfb B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public ofb N;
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

    public tfb(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static bqd F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static tfb I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, hl hlVar) {
        return hlVar == null || u(i, hlVar.a).p().b >= hlVar.b;
    }

    public static void c(String str) {
        e R = LaunchActivity.R();
        ((R == null || R.visibleDialog != null) ? w51.Y() : w51.b0(R)).Q(R.raw.error, 36, w51.W(str)).j();
    }

    public static void d0(Context context, bqd bqdVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
        String M0 = oo6.M0(2131744513, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131744514, null);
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
        if (tLObject instanceof q9d) {
            return ((q9d) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof p9d) {
            return ((p9d) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof w3d) {
            return ((w3d) tLObject).allow_paid_stars / r4.id.size();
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

    public static tfb t(int i) {
        return v(i, false);
    }

    public static tfb u(int i, il ilVar) {
        return v(i, ilVar == il.b);
    }

    public static tfb v(int i, boolean z) {
        tfb tfbVar;
        tfb tfbVar2 = S[z ? 1 : 0][i];
        if (tfbVar2 != null) {
            return tfbVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            tfbVar = S[z ? 1 : 0][i];
            if (tfbVar == null) {
                tfb[] tfbVarArr = S[z ? 1 : 0];
                tfb tfbVar3 = new tfb(i, z);
                tfbVarArr[i] = tfbVar3;
                tfbVar = tfbVar3;
            }
        }
        return tfbVar;
    }

    public final long A(int i, long j) {
        rfb rfbVar = this.B;
        if (rfbVar == null) {
            return 0L;
        }
        mfb mfbVar = rfbVar.a;
        if (mfbVar.a == j && mfbVar.b == i && rfbVar.l) {
            return rfbVar.h;
        }
        return 0L;
    }

    public final long B(hh7 hh7Var) {
        TLRPC.Message message;
        if (hh7Var == null || (message = hh7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || hh7Var.w3()) && hh7Var.k.fwd_from != null) ? A(hh7Var.k.fwd_from.saved_from_msg_id, hh7Var.d1()) : A(hh7Var.i1(), hh7.E0(hh7Var.k));
    }

    public final jfb C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        jfb jfbVar = (jfb) longSparseArray.get(j);
        if (jfbVar != null || !z) {
            return jfbVar;
        }
        jfb jfbVar2 = new jfb(this.a, j);
        longSparseArray.put(j, jfbVar2);
        return jfbVar2;
    }

    public final kfb D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        kfb kfbVar = (kfb) longSparseArray.get(j);
        if (kfbVar != null || !z) {
            return kfbVar;
        }
        kfb kfbVar2 = new kfb(this.a, j, true);
        longSparseArray.put(j, kfbVar2);
        return kfbVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ege egeVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        bqd F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new mv0((Object) this, (Object) egeVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = wp7.w1(this.a).n1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        icd icdVar = new icd();
        JSONObject u = nz0.u(F, false);
        if (u != null) {
            e1c e1cVar = new e1c();
            icdVar.theme_params = e1cVar;
            e1cVar.data = u.toString();
        }
        icdVar.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(icdVar, new z2b(this, egeVar, (byte) 6));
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

    public final void H(long j, ege egeVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            egeVar.a(stargiftupgradepreview);
            return;
        }
        ucd ucdVar = new ucd();
        ucdVar.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(ucdVar, new kl7((Object) this, j, (Object) egeVar, (byte) 17));
    }

    public final void J(m3c m3cVar, ege egeVar) {
        df dfVar = new df(3, null, a.b);
        dfVar.r(200L);
        ncd ncdVar = new ncd();
        ncdVar.stargift.add(m3cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(ncdVar, new rw0((Object) this, (Object) dfVar, (Object) m3cVar, (Object) egeVar, (byte) 22));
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
        kfb D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        jfb jfbVar = (jfb) this.K.get(j);
        if (jfbVar != null) {
            jfbVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            kfb D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            jfb jfbVar = (jfb) this.K.get(j);
            if (jfbVar != null) {
                jfbVar.g();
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
            if (((kfb) longSparseArray.valueAt(i)).j(str)) {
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
            jfb jfbVar = (jfb) longSparseArray2.valueAt(i2);
            kfb kfbVar = jfbVar.g;
            boolean z = kfbVar != null && kfbVar.j(str);
            Iterator it = jfbVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((kfb) it.next()).j(str);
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
        wp7.w1(i).q4(arrayList2, true);
        wp7.w1(i).j4(arrayList3, true);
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
        q28.f(i).k(q28.L3, new Object[0]);
        U();
    }

    public final void T(qnc qncVar) {
        this.C = false;
        this.D = true;
        boolean z = qncVar instanceof rnc;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (!z) {
            if (qncVar instanceof snc) {
                int i2 = this.F;
                long currentTimeMillis = System.currentTimeMillis();
                this.G = currentTimeMillis;
                ms7 b0 = ms7.b0(i);
                b0.a.b(new br7(b0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        rnc rncVar = (rnc) qncVar;
        wp7.w1(i).q4(rncVar.users, false);
        wp7.w1(i).j4(rncVar.chats, false);
        ms7.b0(i).r1(rncVar.users, rncVar.chats, true, true);
        arrayList.clear();
        arrayList.addAll(rncVar.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new ho((byte) 17)), new ho((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new ho((byte) 19)));
        this.F = rncVar.hash;
        this.G = System.currentTimeMillis();
        q28.f(i).k(q28.L3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = rncVar.gifts;
        int i3 = this.F;
        long j = this.G;
        ms7 b02 = ms7.b0(i);
        b02.a.b(new br7(b02, arrayList4, i3, j));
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
                sw9 sw9Var = new sw9(this, (byte) 14);
                wcd wcdVar = new wcd();
                wcdVar.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(wcdVar, new sia(sw9Var, (byte) 2));
                return;
            }
            vja vjaVar = new vja(this, (byte) 12);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ms7 b0 = ms7.b0(i);
            b0.a.b(new qeb(b0, arrayList3, arrayList2, arrayList, vjaVar, (byte) 1));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        ddd dddVar = new ddd();
        dddVar.peer = new TLRPC.TL_inputPeerSelf();
        String str = this.w;
        dddVar.offset = str;
        if (str == null) {
            dddVar.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(dddVar, new xeb(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        fdd fddVar = new fdd();
        fddVar.ton = this.b;
        fddVar.peer = new TLRPC.TL_inputPeerSelf();
        fddVar.inbound = i == 1;
        fddVar.outbound = i == 2;
        String str = this.s[i];
        fddVar.offset = str;
        if (str == null) {
            fddVar.offset = "";
        }
        fddVar.limit = 50;
        ConnectionsManager.getInstance(this.a).sendRequest(fddVar, new f52(this, i, (byte) 6));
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
    public final void X(hh7 hh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, ege egeVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        d01 d01Var;
        qr9 qr9Var;
        efb efbVar;
        hh7 hh7Var2;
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
        ehb ehbVar;
        ViewGroup viewGroup4;
        mz5 mz5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        wp7.w1(this.a).q4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        bqd F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new gaa(this, runnable, hh7Var, inputInvoice, tL_payments_paymentFormStars, egeVar, (byte) 11));
                return;
            }
            ArrayList<n4c> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            int i7 = 0;
            long j3 = 0;
            while (i7 < size) {
                n4c n4cVar = arrayList.get(i7);
                i7++;
                j3 += n4cVar.amount;
            }
            if (hh7Var == null || hh7Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = hh7Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? hh7.E0(message3) : cm3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User b22 = wp7.w1(i8).b2(Long.valueOf(j4));
                String r = nee.r(b22);
                z2 = !nee.v(b22);
                str = r;
                z = false;
                j2 = j3;
            } else {
                wp7 w1 = wp7.w1(i8);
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
            efb efbVar2 = new efb(this, j5, zArr, egeVar, context2, F, z2, str, hh7Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            qr9 qr9Var2 = new qr9(this, zArr, egeVar);
            d01 h = dd9.h(1, F, context2, false);
            TLRPC.User b23 = wp7.w1(i10).b2(Long.valueOf(j4));
            LinearLayout j6 = dd9.j(context2, 1);
            j6.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new dhb(context2, 40, 0), hyg.c(-1.0f, -1));
            if (hh7Var == null || (message2 = hh7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                d01Var = h;
                qr9Var = qr9Var2;
                efbVar = efbVar2;
                hh7Var2 = hh7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    vg0 vg0Var = new vg0(context2);
                    vg0Var.setRoundRadius(an.M(18.0f));
                    vg0Var.q(mz5.p(b3f.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(vg0Var, hyg.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, hyg.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(an.r1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(xhb.c1("XTR ".concat(oo6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(an.M(5.33f), 0, an.M(5.33f), 0);
                    textView.setBackground(fqd.Z(an.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = an.M(20.0f);
                    int i11 = fqd.b5;
                    ShapeDrawable Z = fqd.Z(M, fqd.u0(i11, F));
                    drd M2 = hrd.M(i11);
                    frameLayout3.setBackground(Z);
                    hrd.j(frameLayout3, Z, M2, null, F);
                    frameLayout3.setPadding(an.M(1.33f), an.M(1.33f), an.M(1.33f), an.M(1.33f));
                    frameLayout3.addView(textView, hyg.r(-2, 16, q28.D1));
                    frameLayout2.addView(frameLayout3, hyg.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    lhb lhbVar = new lhb(i10, F, context2);
                    y4h.a(lhbVar);
                    lhbVar.setOnClickListener(new sgb(lhbVar, r2));
                    viewGroup.addView(lhbVar, hyg.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, hyg.r(-1, q28.B1, 7));
                    TextView k = dd9.k(context2, r2, f);
                    k.setTypeface(an.o());
                    int i12 = fqd.d5;
                    hrd.X(k, i12, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = oo6.M0(2131744568, null);
                        }
                        k.setText(o24.m(M0, k.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        k.setText(o24.m(webDocument != null ? str4 : oo6.M0(2131744575, null), k.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    q28.i(k);
                    k.setGravity(17);
                    j6.addView(k, hyg.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout j7 = dd9.j(context2, 0);
                        int M3 = an.M(28.0f);
                        int i13 = fqd.U6;
                        Drawable Z2 = fqd.Z(M3, fqd.u0(i13, F));
                        drd M4 = hrd.M(i13);
                        j7.setBackground(Z2);
                        hrd.j(j7, Z2, M4, null, F);
                        vg0 vg0Var2 = new vg0(context2);
                        vg0Var2.setRoundRadius(an.M(14.0f));
                        je0 je0Var = new je0((bqd) null);
                        je0Var.q(b23);
                        vg0Var2.g(b23, je0Var);
                        j7.addView(vg0Var2, hyg.o(28, 28));
                        TextView textView2 = new TextView(context2);
                        textView2.setTextSize(r2, 13.0f);
                        hrd.X(textView2, fqd.A6, F);
                        textView2.setText(nee.r(b23));
                        j7.addView(textView2, hyg.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, hyg.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(r2, 14.0f);
                    hrd.X(textView3, i12, F);
                    if (hh7Var2 == null && (message = hh7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long E0 = hh7.E0(message);
                        TLRPC.Message message4 = hh7Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            E0 = cm3.n(peer);
                        }
                        if (E0 < 0 && hh7Var2.d1() > 0 && (b2 = wp7.w1(i10).b2(Long.valueOf(hh7Var2.d1()))) != null && b2.bot) {
                            E0 = b2.id;
                        }
                        if (E0 >= 0) {
                            TLRPC.User b24 = wp7.w1(i10).b2(Long.valueOf(E0));
                            str2 = nee.r(b24);
                            if (b24 != null && b24.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) hh7Var2.k.media;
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
                                        G4 = oo6.M0(2131744584, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = oo6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = oo6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = oo6.M0(2131744583, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = oo6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = oo6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = oo6.M0(2131744584, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = oo6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M02 = i3 == r2 ? oo6.M0(2131744583, null) : oo6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M02;
                                    objArr3[2] = str2;
                                    G2 = oo6.G(i17, str5, objArr3);
                                }
                                textView3.setText(an.X2(G2));
                            }
                        } else {
                            TLRPC.Chat O02 = wp7.w1(i10).O0(Long.valueOf(-E0));
                            str2 = O02 != null ? O02.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) hh7Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView3.setText(an.X2(G2));
                    } else if (i <= 0) {
                        String r3 = nee.r(b23);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView3.setText(an.X2(oo6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = nee.r(b23);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView3.setText(an.X2(oo6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView3.setMaxWidth(ls5.a(textView3.getText(), textView3.getPaint()));
                    textView3.setGravity(17);
                    j6.addView(textView3, hyg.t(-2, -2, 1, 0, 6, 0, 18));
                    y71 y71Var = new y71(F, context2, r2);
                    if (i <= 0) {
                        y71Var.i(xhb.b1(an.X2(oo6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        y71Var.i(xhb.b1(an.X2(oo6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(y71Var, hyg.c(48.0f, -1));
                    nj6 nj6Var = new nj6(context2, F);
                    hrd.X(nj6Var, fqd.t6, F);
                    hrd.G(nj6Var, fqd.Rc, F);
                    nj6Var.setTextSize(r2, 14.0f);
                    nj6Var.setText(an.S2(oo6.M0(i <= 0 ? 2131744572 : 2131744579, null), -1, 0, new bj1(context2, (byte) 20), null));
                    nj6Var.setGravity(17);
                    j6.addView(nj6Var, hyg.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    d01 d01Var2 = d01Var;
                    d01Var2.Q = j6;
                    y71Var.setOnClickListener(new k75(efbVar, d01Var2, y71Var, (byte) 23));
                    d01Var2.setOnDismissListener(new aq8(qr9Var, (byte) 10));
                    d01Var2.D();
                    d01Var2.show();
                }
                vg0 vg0Var3 = new vg0(context2);
                vg0Var3.setRoundRadius(an.M(80.0f));
                je0 je0Var2 = new je0((bqd) null);
                je0Var2.q(b23);
                vg0Var3.g(b23, je0Var2);
                viewGroup5.addView(vg0Var3, hyg.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                ehb ehbVar2 = new ehb(context2, context2);
                ehbVar2.setRoundRadius(an.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) hh7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    d01Var = h;
                    qr9Var = qr9Var2;
                    efbVar = efbVar2;
                    hh7Var2 = hh7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        mz5Var = mz5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, hh7Var.k);
                        ehbVar = ehbVar2;
                        qr9Var = qr9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                ehbVar = ehbVar2;
                                qr9Var = qr9Var2;
                                mz5Var = mz5.i(gk4.y(messageMedia.photo.sizes, an.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                ehbVar = ehbVar2;
                                qr9Var = qr9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    mz5Var = mz5.c(gk4.y(messageMedia.document.thumbs, an.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            ehbVar = ehbVar2;
                            qr9Var = qr9Var2;
                        }
                        viewGroup4 = frameLayout;
                        mz5Var = null;
                        d01Var = h;
                        efbVar = efbVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        ehbVar2 = ehbVar;
                        ehbVar2.k(mz5Var, "80_80_b2", null, null, null, hh7Var);
                        hh7Var2 = hh7Var;
                    }
                    viewGroup4 = frameLayout;
                    d01Var = h;
                    efbVar = efbVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    ehbVar2 = ehbVar;
                    ehbVar2.k(mz5Var, "80_80_b2", null, null, null, hh7Var);
                    hh7Var2 = hh7Var;
                }
                viewGroup3.addView(ehbVar2, hyg.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            lhb lhbVar2 = new lhb(i10, F, context2);
            y4h.a(lhbVar2);
            lhbVar2.setOnClickListener(new sgb(lhbVar2, r2));
            viewGroup.addView(lhbVar2, hyg.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, hyg.r(-1, q28.B1, 7));
            TextView k2 = dd9.k(context2, r2, f);
            k2.setTypeface(an.o());
            int i122 = fqd.d5;
            hrd.X(k2, i122, F);
            if (i <= 0) {
            }
            q28.i(k2);
            k2.setGravity(17);
            j6.addView(k2, hyg.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView32 = new TextView(context2);
            textView32.setTextSize(r2, 14.0f);
            hrd.X(textView32, i122, F);
            if (hh7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView32.setMaxWidth(ls5.a(textView32.getText(), textView32.getPaint()));
            textView32.setGravity(17);
            j6.addView(textView32, hyg.t(-2, -2, 1, 0, 6, 0, 18));
            y71 y71Var2 = new y71(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(y71Var2, hyg.c(48.0f, -1));
            nj6 nj6Var2 = new nj6(context2, F);
            hrd.X(nj6Var2, fqd.t6, F);
            hrd.G(nj6Var2, fqd.Rc, F);
            nj6Var2.setTextSize(r2, 14.0f);
            nj6Var2.setText(an.S2(oo6.M0(i <= 0 ? 2131744572 : 2131744579, null), -1, 0, new bj1(context2, (byte) 20), null));
            nj6Var2.setGravity(17);
            j6.addView(nj6Var2, hyg.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            d01 d01Var22 = d01Var;
            d01Var22.Q = j6;
            y71Var2.setOnClickListener(new k75(efbVar, d01Var22, y71Var2, (byte) 23));
            d01Var22.setOnDismissListener(new aq8(qr9Var, (byte) 10));
            d01Var22.D();
            d01Var22.show();
        }
    }

    public final void Y(final hh7 hh7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final ege egeVar) {
        long j;
        String str;
        TLRPC.User b2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final bqd F = F();
            if (context == null) {
                return;
            }
            ArrayList<n4c> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                n4c n4cVar = arrayList.get(i);
                i++;
                j2 += n4cVar.amount;
            }
            if (hh7Var != null) {
                TLRPC.Message message = hh7Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? hh7.E0(message) : cm3.n(peer);
                if (j < 0 && hh7Var.d1() > 0 && (b2 = wp7.w1(this.a).b2(Long.valueOf(hh7Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = nee.r(wp7.w1(i2).b2(Long.valueOf(j3)));
            } else {
                TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-j3));
                str = O0 == null ? "" : O0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            rdd rddVar = new rdd();
            rddVar.form_id = tL_payments_paymentFormStars.form_id;
            rddVar.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(rddVar, new RequestDelegate() { // from class: feb
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final tfb tfbVar = tfb.this;
                    final ege egeVar2 = egeVar;
                    final hh7 hh7Var2 = hh7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final bqd bqdVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    an.h3(new Runnable() { // from class: ieb
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            hh7 hh7Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            te6 te6Var;
                            TLRPC.Message message2;
                            tfb tfbVar2 = tfb.this;
                            TLObject tLObject2 = tLObject;
                            ege egeVar3 = egeVar2;
                            hh7 hh7Var4 = hh7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            bqd bqdVar2 = bqdVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e R = LaunchActivity.R();
                            w51 Y = (R == null || R.visibleDialog != null) ? w51.Y() : w51.b0(R);
                            byte b = 0;
                            if (!(tLObject2 instanceof zmc)) {
                                if (tL_error2 == null) {
                                    hh7Var3 = hh7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!wp7.w1(tfbVar2.a).p5()) {
                                            egeVar3.a(Boolean.FALSE);
                                            tfb.d0(context3, bqdVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            mhb mhbVar = new mhb(context3, bqdVar2, j6, 0, str6, new gaa(tfbVar2, zArr, hh7Var4, inputInvoice3, tL_payments_paymentFormStars3, egeVar3, (byte) 10), j7);
                                            mhbVar.setOnDismissListener(new j01(egeVar3, zArr));
                                            mhbVar.show();
                                            return;
                                        }
                                    }
                                    hh7Var3 = hh7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        icd icdVar = new icd();
                                        JSONObject u = nz0.u(bqdVar2, false);
                                        if (u != null) {
                                            e1c e1cVar = new e1c();
                                            icdVar.theme_params = e1cVar;
                                            e1cVar.data = u.toString();
                                        }
                                        icdVar.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(tfbVar2.a).sendRequest(icdVar, new dq0((Object) tfbVar2, (Object) hh7Var3, (Object) inputInvoice3, (Object) egeVar3, (Object) Y, (byte) 17));
                                        return;
                                    }
                                }
                                egeVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (hh7Var3 != null) {
                                    d5d d5dVar = new d5d();
                                    d5dVar.peer = wp7.w1(tfbVar2.a).n1(j7);
                                    d5dVar.id.add(Integer.valueOf(hh7Var3.i1()));
                                    ConnectionsManager.getInstance(tfbVar2.a).sendRequest(d5dVar, null);
                                    return;
                                }
                                return;
                            }
                            egeVar3.a(Boolean.TRUE);
                            Utilities.d.b(new peb(tfbVar2, (zmc) tLObject2, b));
                            if (hh7Var4 != null && (message2 = hh7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = w50.e(context3, R.drawable.star_small_inner);
                                String M0 = oo6.M0(2131744541, null);
                                SpannableStringBuilder X2 = an.X2(oo6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                m51 m51Var = new m51(Y.X(), Y.c);
                                m51Var.a.setImageDrawable(e);
                                m51Var.b.setText(M0);
                                m51Var.c.setText(X2);
                                Y.b(m51Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, oo6.M0(2131744505, null), an.X2(oo6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null && (te6Var = launchActivity.z0) != null) {
                                        te6Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        tfbVar2.Q(true);
                                    }
                                    if (hh7Var4 == null) {
                                        d5d d5dVar2 = new d5d();
                                        d5dVar2.peer = wp7.w1(tfbVar2.a).n1(j7);
                                        d5dVar2.id.add(Integer.valueOf(hh7Var4.i1()));
                                        ConnectionsManager.getInstance(tfbVar2.a).sendRequest(d5dVar2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, oo6.M0(2131744607, null), an.X2(oo6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                te6Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            tfbVar2.Q(true);
                            if (hh7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, xfe xfeVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        bqd F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            rdd rddVar = new rdd();
            rddVar.form_id = chatInvite.subscription_form_id;
            rddVar.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(rddVar, new jm7(this, xfeVar, j, str2, context, F, chatInvite, str));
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
            int i1 = ((hh7) obj).i1();
            hashSet.add(Integer.valueOf(i1));
            if (this.Q.remove(Integer.valueOf(i1))) {
                this.R.put(Integer.valueOf(i1), new hxa((Object) this, (Object) hashSet, (Object) runnable, (byte) 20));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        h1e h1eVar = wp7.w1(i).m4;
        TLRPC.TL_forumTopic g = h1eVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            dv6 dv6Var = h1eVar.a;
            if (((ArrayList) dv6Var.f(j)) != null) {
                h1eVar.getMessagesStorage().H1(h1eVar.getConnectionsManager().getCurrentTime(), -j, (List) dv6Var.f(j), true);
            }
            q28.f(i).k(q28.U3, Long.valueOf(j2));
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
    public final void b(hh7 hh7Var) {
        boolean z;
        td4 td4Var;
        e T2;
        ofb ofbVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = hh7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || hh7.o3(message)) {
                return;
            }
            ofb ofbVar2 = this.N;
            if (ofbVar2 == null || ofbVar2.g <= 0 || !ofbVar2.m || ofbVar2.n || ofbVar2.o) {
                if (!dl.a0(this.a, hh7.E0(hh7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(hh7.E0(hh7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(hh7.E0(hh7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int i1 = hh7Var.i1();
                if (z) {
                    this.Q.add(Integer.valueOf(i1));
                }
                long E0 = hh7.E0(hh7Var.k);
                va vaVar = new va((byte) 8, this, z);
                td4Var = new td4((Object) this, z, i1, (byte) 6);
                T2 = LaunchActivity.T();
                ofbVar = this.N;
                if (ofbVar != null && (ofbVar.o || ofbVar.n)) {
                    this.N = null;
                    ofbVar = null;
                }
                if (ofbVar == null) {
                    if (T2 == null || T2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        ofb ofbVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (ofbVar3.b == E0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (T2 != null || T2.isRemovingFromStack()) {
                    td4Var.run();
                }
                ofb ofbVar4 = this.N;
                if (ofbVar4 == null) {
                    ofbVar4 = new ofb(T2, E0);
                    this.N = ofbVar4;
                }
                n51 n51Var = ofbVar4.e;
                j51 j51Var = ofbVar4.d;
                nfb nfbVar = ofbVar4.p;
                if (ofbVar4.n || ofbVar4.o) {
                    td4Var.run();
                    return;
                }
                ofbVar4.g += r15;
                ofbVar4.k.add(hh7Var);
                ofbVar4.h += j;
                ofbVar4.i = vaVar;
                ofbVar4.j.add(td4Var);
                if (ofbVar4.m && !z) {
                    ofbVar4.m = false;
                    an.r(nfbVar);
                    p51 p51Var = ofbVar4.c;
                    p51Var.j = 5000;
                    p51Var.i(r15);
                    if (System.currentTimeMillis() - ofbVar4.l > 500) {
                        n51Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        n51Var.setAlpha(0.0f);
                        n51Var.setVisibility(8);
                    }
                }
                sfb sfbVar = ofbVar4.f;
                if (sfbVar != null && ofbVar4.m) {
                    sfbVar.b = 3000L;
                    an.r(nfbVar);
                    an.i3(nfbVar, 3000L);
                }
                ip ipVar = j51Var.b;
                int i2 = ofbVar4.g;
                if (i2 == 1) {
                    G = oo6.M0(2131747268, null);
                    i = 0;
                } else {
                    i = 0;
                    G = oo6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                ipVar.setText(G);
                j51Var.c.setText(an.X2(oo6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) ofbVar4.h))));
                j51Var.a.d();
                return;
            }
            z = true;
            int i12 = hh7Var.i1();
            if (z) {
            }
            long E02 = hh7.E0(hh7Var.k);
            va vaVar2 = new va((byte) 8, this, z);
            td4Var = new td4((Object) this, z, i12, (byte) 6);
            T2 = LaunchActivity.T();
            ofbVar = this.N;
            if (ofbVar != null) {
                this.N = null;
                ofbVar = null;
            }
            if (ofbVar == null) {
            }
            if (T2 != null) {
            }
            td4Var.run();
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
            ((kfb) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            jfb jfbVar = (jfb) longSparseArray2.valueAt(i);
            kfb kfbVar = jfbVar.g;
            if (kfbVar != null) {
                kfbVar.p(tL_starGiftUnique);
            }
            Iterator it = jfbVar.h.values().iterator();
            while (it.hasNext()) {
                ((kfb) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rfb c0(final hh7 hh7Var, final qx1 qx1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        mfb b = mfb.b(hh7Var);
        int i = this.a;
        tfb v = v(i, false);
        Context q = q(qx1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = qx1Var.a();
            if (a >= 0) {
                str = nee.l(qx1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                TLRPC.Chat O0 = qx1Var.getMessagesController().O0(Long.valueOf(-a));
                if (O0 != null) {
                    str = O0.title;
                }
            }
            final byte b2 = 0;
            new mhb(q, qx1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: cfb
                public final /* synthetic */ tfb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(hh7Var, qx1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(hh7Var, qx1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        rfb rfbVar = this.B;
        if (rfbVar == null || !rfbVar.a.equals(b)) {
            rfb rfbVar2 = this.B;
            if (rfbVar2 != null) {
                rfbVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            rfb rfbVar3 = new rfb(this, b, hh7Var, qx1Var, z);
            this.B = rfbVar3;
            rfbVar3.n = l;
        }
        if (this.B.h + j > wp7.w1(i).r4.O2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new rfb(this, b, hh7Var, qx1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = qx1Var.a();
            if (a2 >= 0) {
                str2 = nee.l(qx1Var.getMessagesController().b2(Long.valueOf(a2)));
            } else {
                TLRPC.Chat O02 = qx1Var.getMessagesController().O0(Long.valueOf(-a2));
                str2 = O02 != null ? O02.title : "";
            }
            final byte b3 = 1;
            new mhb(q, qx1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: cfb
                public final /* synthetic */ tfb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(hh7Var, qx1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(hh7Var, qx1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        rfb rfbVar4 = this.B;
        if (hh7Var != null) {
            TLRPC.Message message = hh7Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = hh7Var.k;
                message2.reactions.reactions_as_tags = hh7.E0(message2) == aee.h(hh7Var.K1).e();
                hh7Var.k.reactions.can_see_list = hh7Var.A3() || hh7Var.B3();
            }
            for (int i2 = 0; i2 < hh7Var.k.reactions.results.size(); i2++) {
                if (!(hh7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            pfb pfbVar = rfbVar4.p;
            tfb tfbVar = rfbVar4.q;
            int i3 = tfbVar.a;
            j51 j51Var = rfbVar4.e;
            hh7 hh7Var2 = rfbVar4.b;
            if (!rfbVar4.i || rfbVar4.j) {
                boolean z4 = z31.a;
            } else {
                rfbVar4.h += j;
                System.currentTimeMillis();
                j51Var.c.a();
                j51Var.c.c(an.X2(oo6.G((int) rfbVar4.h, "StarsSentText", new Object[0])), true, true);
                if (rfbVar4.m) {
                    rfbVar4.f.b = 5000L;
                    an.r(pfbVar);
                    an.i3(pfbVar, 5000L);
                }
                int i4 = q28.q1;
                if (z3) {
                    rfbVar4.l = true;
                    hh7Var2.f((int) j, rfbVar4.c(), true);
                    tfbVar.g += j;
                    q28.f(i3).k(i4, Long.valueOf(hh7.E0(hh7Var2.k)), Integer.valueOf(hh7Var2.i1()), hh7Var2.k.reactions);
                    q28.f(i3).k(q28.E3, new Object[0]);
                } else {
                    rfbVar4.l = false;
                    TLRPC.Message message3 = hh7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = hh7Var2.k;
                        message4.reactions.reactions_as_tags = hh7.E0(message4) == aee.h(hh7Var2.K1).e();
                        hh7Var2.k.reactions.can_see_list = hh7Var2.A3() || hh7Var2.B3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < hh7Var2.k.reactions.results.size(); i5++) {
                        if (hh7Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = hh7Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        hh7Var2.k.reactions.results.add(0, tL_reactionCount);
                        rfbVar4.k--;
                    }
                    q28.f(i3).k(i4, Long.valueOf(hh7.E0(hh7Var2.k)), Integer.valueOf(hh7Var2.i1()), hh7Var2.k.reactions);
                    rfbVar4.k += j;
                }
                j51Var.b.setText(rfbVar4.d());
            }
            rfb rfbVar5 = this.B;
            rfbVar5.n = l;
            return rfbVar5;
        }
        if (!z) {
            z3 = false;
            pfb pfbVar2 = rfbVar4.p;
            tfb tfbVar2 = rfbVar4.q;
            int i32 = tfbVar2.a;
            j51 j51Var2 = rfbVar4.e;
            hh7 hh7Var22 = rfbVar4.b;
            if (rfbVar4.i) {
            }
            boolean z42 = z31.a;
            rfb rfbVar52 = this.B;
            rfbVar52.n = l;
            return rfbVar52;
        }
        z3 = true;
        pfb pfbVar22 = rfbVar4.p;
        tfb tfbVar22 = rfbVar4.q;
        int i322 = tfbVar22.a;
        j51 j51Var22 = rfbVar4.e;
        hh7 hh7Var222 = rfbVar4.b;
        if (rfbVar4.i) {
        }
        boolean z422 = z31.a;
        rfb rfbVar522 = this.B;
        rfbVar522.n = l;
        return rfbVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, xfe xfeVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!wp7.w1(i).p5()) {
            e R = LaunchActivity.R();
            if (R == null || R.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(R.getContext(), R.getResourceProvider());
                return;
            }
        }
        boolean z = wp7.w1(this.a).r4.A0.f && inputPeer != null;
        if ((!z31.b() && vk0.h().j()) || z) {
            if (!vk0.h().j()) {
                xfeVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            q53 q53Var = new q53();
            q53Var.c = "inapp";
            q53Var.b = tL_starsTopupOption.store_product;
            ah9 a = q53Var.a();
            lk4.b("StarsController.buy starts queryProductDetails");
            vk0.h().o(Arrays.asList(a), new mv((Object) xfeVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
            return;
        }
        TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
        tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
        tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
        tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
        tL_inputStorePaymentStarsTopup2.spend_purpose_peer = inputPeer;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup2;
        icd icdVar = new icd();
        JSONObject u = nz0.u(F(), false);
        if (u != null) {
            e1c e1cVar = new e1c();
            icdVar.theme_params = e1cVar;
            e1cVar.data = u.toString();
        }
        icdVar.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(icdVar, new l39(this, xfeVar, tL_inputInvoiceStars, (byte) 19));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final xfe xfeVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final bqd F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new fn7((Object) this, (Object) xfeVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = cm3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = wp7.w1(this.a).s1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            icd icdVar = new icd();
            JSONObject u = nz0.u(F, false);
            if (u != null) {
                e1c e1cVar = new e1c();
                icdVar.theme_params = e1cVar;
                e1cVar.data = u.toString();
            }
            icdVar.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(icdVar, new RequestDelegate() { // from class: geb
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final tfb tfbVar = tfb.this;
                    final xfe xfeVar2 = xfeVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final bqd bqdVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    an.h3(new Runnable() { // from class: keb
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final xfe xfeVar3 = xfeVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                tfb.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                xfeVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject4;
                            rdd rddVar = new rdd();
                            rddVar.form_id = tL_payments_paymentFormStars.form_id;
                            rddVar.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<n4c> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                n4c n4cVar = arrayList.get(i2);
                                i2++;
                                j3 += n4cVar.amount;
                            }
                            final tfb tfbVar2 = tfb.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(tfbVar2.a);
                            final Context context4 = context3;
                            final bqd bqdVar2 = bqdVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(rddVar, new RequestDelegate() { // from class: seb
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final tfb tfbVar3 = tfb.this;
                                    final xfe xfeVar4 = xfeVar3;
                                    final Context context5 = context4;
                                    final bqd bqdVar3 = bqdVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    an.h3(new Runnable() { // from class: yeb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            te6 te6Var;
                                            int i3;
                                            tfb tfbVar4 = tfb.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            xfe xfeVar5 = xfeVar4;
                                            Context context6 = context5;
                                            bqd bqdVar4 = bqdVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            w51 Y = (R == null || R.visibleDialog != null) ? w51.Y() : w51.b0(R);
                                            if (!(tLObject8 instanceof zmc)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!wp7.w1(tfbVar4.a).p5()) {
                                                            xfeVar5.a(Boolean.FALSE, null);
                                                            tfb.d0(context6, bqdVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            mhb mhbVar = new mhb(context6, bqdVar4, j7, 6, str4, new hp1((Object) tfbVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) xfeVar5, (byte) 5), 0L);
                                                            mhbVar.setOnDismissListener(new reb((byte) 1, xfeVar5, zArr));
                                                            mhbVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        xfeVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                xfeVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new peb(tfbVar4, (zmc) tLObject8, (byte) 3));
                                            tfbVar4.Q(true);
                                            xfeVar5.a(Boolean.TRUE, null);
                                            fm0 b = hm0.a(tfbVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                wp7.w1(tfbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            wp7.w1(tfbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity == null || (te6Var = launchActivity.z0) == null) {
                                                return;
                                            }
                                            te6Var.c(true);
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
        hh7 hh7Var = (hh7) list.get(0);
        long E0 = hh7.E0(hh7Var.k);
        int i = this.a;
        if (E0 >= 0) {
            wp7.w1(i).k3(wp7.w1(i).b2(Long.valueOf(E0)), 0, true, null);
        } else {
            wp7.w1(i).j3(0, -E0, true);
        }
        w51.b0(LaunchActivity.T()).Q(R.raw.error, 36, xhb.b1(TextUtils.concat(oo6.G((int) hh7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", oo6.G((int) hh7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final xfe xfeVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final bqd F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new kv0(this, xfeVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = cm3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = wp7.w1(this.a).n1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        icd icdVar = new icd();
        JSONObject u = nz0.u(F, false);
        if (u != null) {
            e1c e1cVar = new e1c();
            icdVar.theme_params = e1cVar;
            e1cVar.data = u.toString();
        }
        icdVar.invoice = tL_inputInvoiceStarGiftResale;
        rdd rddVar = new rdd();
        rddVar.form_id = tL_payments_paymentFormStarGift.form_id;
        rddVar.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<n4c> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(rddVar, new RequestDelegate() { // from class: oeb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final tfb tfbVar = tfb.this;
                final xfe xfeVar2 = xfeVar;
                final Context context3 = context2;
                final bqd bqdVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                an.h3(new Runnable() { // from class: ueb
                    @Override // java.lang.Runnable
                    public final void run() {
                        te6 te6Var;
                        final tfb tfbVar2 = tfb.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final xfe xfeVar3 = xfeVar2;
                        Context context4 = context3;
                        bqd bqdVar2 = bqdVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        w51 Y = (R == null || R.visibleDialog != null) ? w51.Y() : w51.b0(R);
                        if (!(tLObject2 instanceof zmc)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!wp7.w1(tfbVar2.a).p5()) {
                                        xfeVar3.a(Boolean.FALSE, null);
                                        tfb.d0(context4, bqdVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        mhb mhbVar = new mhb(context4, bqdVar2, j6, 6, str2, new Runnable() { // from class: afb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                tfb.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, xfeVar3);
                                            }
                                        }, 0L);
                                        mhbVar.setOnDismissListener(new reb((byte) 2, xfeVar3, zArr));
                                        mhbVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    xfeVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            xfeVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new peb(tfbVar2, (zmc) tLObject2, (byte) 4));
                        tfbVar2.D = false;
                        tfbVar2.E = true;
                        tfbVar2.G = 0L;
                        tfbVar2.U();
                        tfbVar2.M(j7);
                        tfbVar2.Q(true);
                        xfeVar3.a(Boolean.TRUE, null);
                        fm0 b = hm0.a(tfbVar2.a).b();
                        if (b != null && b.a(j7)) {
                            wp7.w1(tfbVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        wp7.w1(tfbVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || (te6Var = launchActivity.z0) == null) {
                            return;
                        }
                        te6Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new oh9((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final ula ulaVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final bqd F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: zdb
                @Override // java.lang.Runnable
                public final void run() {
                    tfb tfbVar = tfb.this;
                    boolean z3 = tfbVar.e;
                    ula ulaVar2 = ulaVar;
                    if (z3) {
                        tfbVar.g(starGift, z, z2, j, tL_textWithEntities, ulaVar2);
                    } else {
                        tfb.c("NO_BALANCE");
                        ulaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = cm3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = wp7.w1(this.a).n1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        icd icdVar = new icd();
        JSONObject u = nz0.u(F, false);
        if (u != null) {
            e1c e1cVar = new e1c();
            icdVar.theme_params = e1cVar;
            e1cVar.data = u.toString();
        }
        icdVar.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(icdVar, new RequestDelegate() { // from class: aeb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final tfb tfbVar = tfb.this;
                final ula ulaVar2 = ulaVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final bqd bqdVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                an.h3(new Runnable() { // from class: neb
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final ula ulaVar3 = ulaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            tfb.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            ulaVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject2;
                        rdd rddVar = new rdd();
                        rddVar.form_id = tL_payments_paymentFormStarGift.form_id;
                        rddVar.invoice = tL_inputInvoiceStarGift2;
                        ArrayList<n4c> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            n4c n4cVar = arrayList.get(i);
                            i++;
                            j3 += n4cVar.amount;
                        }
                        final tfb tfbVar2 = tfb.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(tfbVar2.a);
                        final Context context4 = context3;
                        final bqd bqdVar2 = bqdVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(rddVar, new RequestDelegate() { // from class: teb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final tfb tfbVar3 = tfb.this;
                                final ula ulaVar4 = ulaVar3;
                                final Context context5 = context4;
                                final bqd bqdVar3 = bqdVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                an.h3(new Runnable() { // from class: eeb
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        te6 te6Var;
                                        ?? r10;
                                        tfb tfbVar4 = tfb.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        ula ulaVar5 = ulaVar4;
                                        Context context6 = context5;
                                        bqd bqdVar4 = bqdVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e R = LaunchActivity.R();
                                        w51 Y = (R == null || R.visibleDialog != null) ? w51.Y() : w51.b0(R);
                                        if (!(tLObject4 instanceof zmc)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!wp7.w1(tfbVar4.a).p5()) {
                                                        ulaVar5.a(Boolean.FALSE, null);
                                                        tfb.d0(context6, bqdVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        mhb mhbVar = new mhb(context6, bqdVar4, j7, 6, str5, new veb(tfbVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, ulaVar5), 0L);
                                                        mhbVar.setOnDismissListener(new bh(ulaVar5, zArr, (byte) 16));
                                                        mhbVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    ulaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    ulaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            ulaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new peb(tfbVar4, (zmc) tLObject4, (byte) 2));
                                        tfbVar4.D = false;
                                        tfbVar4.E = true;
                                        tfbVar4.G = 0L;
                                        tfbVar4.U();
                                        tfbVar4.M(j8);
                                        tfbVar4.Q(true);
                                        ulaVar5.a(Boolean.TRUE, null);
                                        fm0 b = hm0.a(tfbVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            wp7.w1(tfbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = an.X2(oo6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull P0 = wp7.w1(tfbVar4.a).P0(j9);
                                            if (P0 != null) {
                                                P0.stargifts_count++;
                                                P0.flags2 |= 262144;
                                                wp7.w1(tfbVar4.a).i4(P0);
                                            }
                                            if (R instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) R;
                                                if (profileActivity.a() == j8) {
                                                    b69 b69Var = profileActivity.R;
                                                    if (b69Var != null) {
                                                        b69Var.S1(true);
                                                        profileActivity.R.l1(14);
                                                        r10 = 0;
                                                        profileActivity.H3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    w51 b0 = w51.b0(R);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = oo6.M0(2131744562, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = an.X2(oo6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new fn7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            R.presentFragment(profileActivity2);
                                        } else if ((R instanceof qx1) && ((qx1) R).a() == j8) {
                                            w51 b02 = w51.b0(R);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = oo6.M0(2131744562, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = an.X2(oo6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            q28 f = q28.f(tfbVar4.a);
                                            int i3 = q28.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            q28.f(tfbVar4.a).k(q28.t, Long.valueOf(j8), bool);
                                            qx1 ra = qx1.ra(j8);
                                            ra.whenFullyVisible(new oh9((Object) ra, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            R.presentFragment(ra);
                                        }
                                        wp7.w1(tfbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || (te6Var = launchActivity.z0) == null) {
                                            return;
                                        }
                                        te6Var.c(true);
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
            new mhb(launchActivity, null, j, 4, str, new wd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        p51 K = w51.b0(T2).K(R.raw.stars_topup, oo6.M0(2131744417, null), oo6.M0(2131744416, null), new xab((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        gtc gtcVar = new gtc();
        int i = this.a;
        gtcVar.user_id = wp7.w1(i).s1(j);
        if (j2 != 0) {
            gtcVar.parent_peer = wp7.w1(i).n1(j2);
        }
        gtcVar.refund_charged = z;
        gtcVar.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(gtcVar, new RequestDelegate() { // from class: zeb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new er7(tfb.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, xfe xfeVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        bqd F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = aee.w0;
            byte b = 0;
            boolean[] zArr = {false};
            gfb gfbVar = new gfb(this, j, i, zArr, xfeVar, context2, F, chatInvite, str);
            uab uabVar = new uab(this, zArr, xfeVar);
            d01 h = dd9.h(1, F, context2, false);
            LinearLayout j2 = dd9.j(context2, 1);
            j2.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new dhb(context2, 40, 0), hyg.c(-1.0f, -1));
            vg0 vg0Var = new vg0(context2);
            vg0Var.setRoundRadius(an.M(80.0f));
            je0 je0Var = new je0((bqd) null);
            je0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            je0Var.A = true;
            je0Var.n = (byte) 0;
            je0Var.m = false;
            je0.a(str2, null, null, je0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                vg0Var.m(mz5.i(gk4.y(photo.sizes, an.M(80.0f), false, null, false), chatInvite.photo), "80_80", je0Var, chatInvite);
            } else {
                vg0Var.setImageDrawable(je0Var);
            }
            frameLayout.addView(vg0Var, hyg.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = fqd.b5;
            hrd.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, hyg.e(26, 26, 17));
            imageView.setTranslationX(an.M(26.0f));
            imageView.setTranslationY(an.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, hyg.e(26, 26, 17));
            imageView2.setTranslationX(an.M(26.0f));
            imageView2.setTranslationY(an.M(26.0f));
            lhb lhbVar = new lhb(i, F, context2);
            y4h.a(lhbVar);
            lhbVar.setOnClickListener(new sgb(lhbVar, b));
            frameLayout.addView(lhbVar, hyg.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, hyg.r(-1, q28.B1, 7));
            TextView k = dd9.k(context2, 1, 20.0f);
            k.setTypeface(an.o());
            int i3 = fqd.d5;
            g09.y(k, i3, F, null, 2131744465);
            k.setGravity(17);
            TextView l = dd9.l(j2, k, hyg.t(-2, -2, 1, 0, 8, 0, 0), context2);
            l.setTextSize(1, 14.0f);
            hrd.X(l, i3, F);
            a8c a8cVar = chatInvite.subscription_pricing;
            int i4 = a8cVar.period;
            if (i4 == 2592000) {
                l.setText(an.X2(oo6.G((int) a8cVar.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                l.setText(an.X2(oo6.G((int) a8cVar.amount, "StarsSubscribeTextTest", chatInvite.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            l.setMaxWidth(ls5.a(l.getText(), l.getPaint()));
            l.setGravity(17);
            j2.addView(l, hyg.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 14.0f);
                hrd.X(textView, i3, F);
                textView.setText(o24.m(chatInvite.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setGravity(17);
                j2.addView(textView, hyg.t(-2, -2, 1, 0, 6, 0, 22));
            }
            y71 y71Var = new y71(F, context2, true);
            y71Var.i(oo6.M0(2131744474, null), false, true);
            j2.addView(y71Var, hyg.o(-1, 48));
            nj6 nj6Var = new nj6(context2, F);
            nj6Var.setText(an.S2(oo6.M0(2131744473, null), -1, 0, new bj1(context2, (byte) 19), null));
            nj6Var.setGravity(17);
            nj6Var.setTextSize(1, 13.0f);
            hrd.X(nj6Var, fqd.v6, F);
            hrd.G(nj6Var, fqd.Rc, F);
            j2.addView(nj6Var, hyg.t(-1, -2, 49, 14, 14, 14, 6));
            h.Q = j2;
            y71Var.setOnClickListener(new k75(gfbVar, h, y71Var, (byte) 22));
            h.setOnDismissListener(new aq8(uabVar, (byte) 9));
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
        int i = q28.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            q28.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            q28.f(i2).k(i, new Object[0]);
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
            kfb kfbVar = (kfb) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < kfbVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) kfbVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final hh7 hh7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (hh7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = hh7.E0(hh7Var.k);
        final int i1 = hh7Var.i1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) hh7Var.k.media;
        s3d s3dVar = new s3d();
        int i = this.a;
        s3dVar.peer = wp7.w1(i).n1(E0);
        s3dVar.flags |= 32768;
        s3dVar.schedule_date = hh7Var.k.date;
        s3dVar.id = i1;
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
        s3dVar.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(s3dVar, new RequestDelegate() { // from class: bfb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new bq7(tfb.this, tLObject, runnable, tL_error, z, E0, i1, hh7Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            cdd cddVar = new cdd();
            cddVar.ton = this.b;
            cddVar.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(cddVar, new z2b(this, runnable, (byte) 5));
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
        ConnectionsManager.getInstance(this.a).sendRequest(new xcd(), new xeb(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new ycd(), new xeb(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new edd(), new xeb(this, (byte) 1));
        return this.j;
    }

    public final long x(hh7 hh7Var) {
        Long l;
        rfb rfbVar = this.B;
        if (rfbVar != null && rfbVar.a.equals(mfb.b(hh7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long D1 = hh7Var == null ? null : hh7Var.D1();
        if (D1 != null) {
            return D1.longValue();
        }
        Long B1 = wp7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(mfb mfbVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        rfb rfbVar = this.B;
        if (rfbVar != null && rfbVar.a.equals(mfbVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(cm3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = wp7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, ege egeVar) {
        grc grcVar = new grc();
        int i = this.a;
        grcVar.user_id = wp7.w1(i).s1(j);
        if (j2 != 0) {
            grcVar.parent_peer = wp7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(grcVar, new rj1(egeVar, (byte) 2));
    }
}
