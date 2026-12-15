package org.telegram.ui.Wallet;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.Base64;
import android.util.LruCache;
import j$.util.DesugarCollections;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class c {
    public static volatile c[] U = new c[4];
    public static final long[] V = {1500, 2500, 4000, 6000, 10000, 15000, 20000};
    public static final LruCache W = new LruCache(TLObject.FLAG_12);
    public static DecimalFormat X;
    public String A;
    public int B;
    public final v75 C;
    public int F;
    public final v75 I;
    public final v75 J;
    public final ArrayList K;
    public final List L;
    public String M;
    public final v75 N;
    public final HashMap O;
    public final HashMap P;
    public final HashMap Q;
    public final HashMap R;
    public ArrayList S;
    public HashMap T;
    public final int a;
    public WalletEngine2 b;
    public p95 c;
    public String d;
    public TL_wallet.WalletState e;
    public TL_update.TL_updateWalletGaslessInfo f;
    public final eb5 g;
    public final n73 h;
    public Boolean i;
    public String j;
    public long k;
    public boolean l;
    public boolean m;
    public b n;
    public t85 o;
    public y95 t;
    public String v;
    public String z;
    public final ArrayList p = new ArrayList();
    public final HashMap q = new HashMap();
    public final HashMap r = new HashMap();
    public final ArrayList s = new ArrayList();
    public final HashMap u = new HashMap();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public int D = -1;
    public int E = -1;
    public int G = 0;
    public final HashSet H = new HashSet();

    /* JADX WARN: Type inference failed for: r0v8, types: [v75] */
    /* JADX WARN: Type inference failed for: r2v1, types: [v75] */
    /* JADX WARN: Type inference failed for: r2v2, types: [v75] */
    /* JADX WARN: Type inference failed for: r2v5, types: [v75] */
    public c(int i) {
        final byte b = 1;
        this.C = new Runnable(this) { // from class: v75
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                t85 t85Var;
                byte b2 = b;
                int i2 = 0;
                c cVar = this.b;
                switch (b2) {
                    case 0:
                        cVar.j0();
                        cVar.W();
                        break;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (t85Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList = t85Var.b;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    if (cVar.Q((TL_wallet.nftItem) obj)) {
                                        ArrayList arrayList2 = cVar.n.b;
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList2.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.Q(wallettransaction.nft)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.B().d();
                        cVar.H().h();
                        cVar.M();
                        int i4 = cVar.B;
                        long[] jArr = c.V;
                        if (i4 < 7) {
                            v75 v75Var = cVar.C;
                            cVar.B = i4 + 1;
                            bm.g3(v75Var, jArr[i4]);
                            break;
                        }
                        break;
                    case 2:
                        y95 y95Var = cVar.t;
                        if (y95Var != null && y95Var.d) {
                            cVar.M();
                            break;
                        }
                        break;
                    default:
                        int i5 = cVar.a;
                        t85 t85Var2 = cVar.o;
                        if (t85Var2 != null) {
                            t85Var2.d();
                        }
                        d7b.v(i5, false).M(dlc.h(i5).e());
                        break;
                }
            }
        };
        this.F = -1;
        final byte b2 = 0;
        final byte b3 = 2;
        this.I = new Runnable(this) { // from class: v75
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                t85 t85Var;
                byte b22 = b3;
                int i2 = 0;
                c cVar = this.b;
                switch (b22) {
                    case 0:
                        cVar.j0();
                        cVar.W();
                        break;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (t85Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList = t85Var.b;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    if (cVar.Q((TL_wallet.nftItem) obj)) {
                                        ArrayList arrayList2 = cVar.n.b;
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList2.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.Q(wallettransaction.nft)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.B().d();
                        cVar.H().h();
                        cVar.M();
                        int i4 = cVar.B;
                        long[] jArr = c.V;
                        if (i4 < 7) {
                            v75 v75Var = cVar.C;
                            cVar.B = i4 + 1;
                            bm.g3(v75Var, jArr[i4]);
                            break;
                        }
                        break;
                    case 2:
                        y95 y95Var = cVar.t;
                        if (y95Var != null && y95Var.d) {
                            cVar.M();
                            break;
                        }
                        break;
                    default:
                        int i5 = cVar.a;
                        t85 t85Var2 = cVar.o;
                        if (t85Var2 != null) {
                            t85Var2.d();
                        }
                        d7b.v(i5, false).M(dlc.h(i5).e());
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.J = new Runnable(this) { // from class: v75
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                t85 t85Var;
                byte b22 = b4;
                int i2 = 0;
                c cVar = this.b;
                switch (b22) {
                    case 0:
                        cVar.j0();
                        cVar.W();
                        break;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (t85Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList = t85Var.b;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    if (cVar.Q((TL_wallet.nftItem) obj)) {
                                        ArrayList arrayList2 = cVar.n.b;
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList2.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.Q(wallettransaction.nft)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.B().d();
                        cVar.H().h();
                        cVar.M();
                        int i4 = cVar.B;
                        long[] jArr = c.V;
                        if (i4 < 7) {
                            v75 v75Var = cVar.C;
                            cVar.B = i4 + 1;
                            bm.g3(v75Var, jArr[i4]);
                            break;
                        }
                        break;
                    case 2:
                        y95 y95Var = cVar.t;
                        if (y95Var != null && y95Var.d) {
                            cVar.M();
                            break;
                        }
                        break;
                    default:
                        int i5 = cVar.a;
                        t85 t85Var2 = cVar.o;
                        if (t85Var2 != null) {
                            t85Var2.d();
                        }
                        d7b.v(i5, false).M(dlc.h(i5).e());
                        break;
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        this.K = arrayList;
        this.L = DesugarCollections.unmodifiableList(arrayList);
        this.N = new Runnable(this) { // from class: v75
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                t85 t85Var;
                byte b22 = b2;
                int i2 = 0;
                c cVar = this.b;
                switch (b22) {
                    case 0:
                        cVar.j0();
                        cVar.W();
                        break;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (t85Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList2 = t85Var.b;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList2.get(i3);
                                    i3++;
                                    if (cVar.Q((TL_wallet.nftItem) obj)) {
                                        ArrayList arrayList22 = cVar.n.b;
                                        int size2 = arrayList22.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList22.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.Q(wallettransaction.nft)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.B().d();
                        cVar.H().h();
                        cVar.M();
                        int i4 = cVar.B;
                        long[] jArr = c.V;
                        if (i4 < 7) {
                            v75 v75Var = cVar.C;
                            cVar.B = i4 + 1;
                            bm.g3(v75Var, jArr[i4]);
                            break;
                        }
                        break;
                    case 2:
                        y95 y95Var = cVar.t;
                        if (y95Var != null && y95Var.d) {
                            cVar.M();
                            break;
                        }
                        break;
                    default:
                        int i5 = cVar.a;
                        t85 t85Var2 = cVar.o;
                        if (t85Var2 != null) {
                            t85Var2.d();
                        }
                        d7b.v(i5, false).M(dlc.h(i5).e());
                        break;
                }
            }
        };
        this.O = new HashMap();
        this.P = new HashMap();
        this.Q = new HashMap();
        this.R = new HashMap();
        this.a = i;
        try {
            this.m = C().getSharedPreferences("gram_wallet", 0).getBoolean("passcode", true);
        } catch (Exception e) {
            n("failed to load prefs", e);
        }
        this.h = new n73(this);
        l0();
        k0();
        S("requesting has walt balance");
        this.F = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getExistingWaltBalance(), new tc(b2), new w75(this, b2));
        this.g = new eb5(this);
        v75 v75Var = this.N;
        Object obj = p95.g;
        synchronized (p95.class) {
            Iterator it = p95.j.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                Runnable runnable = (Runnable) weakReference.get();
                if (runnable == null) {
                    p95.j.remove(weakReference);
                } else if (runnable == v75Var) {
                    b2 = 1;
                }
            }
            if (v75Var != null && b2 == 0) {
                p95.j.add(new WeakReference(v75Var));
            }
        }
        j0();
    }

    public static boolean A0(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        if ((!TextUtils.isEmpty(wallettransaction.id) && TextUtils.equals(wallettransaction.id, wallettransaction2.id)) || q0(wallettransaction.tx_hash, wallettransaction2.tx_hash) || q0(wallettransaction.messageHash, wallettransaction2.messageHash)) {
            return true;
        }
        if (wallettransaction.incoming || wallettransaction2.incoming) {
            return false;
        }
        return q0(wallettransaction.gaslessMessageBodyHash, wallettransaction2.gaslessMessageBodyHash) || q0(wallettransaction.normalMessageBodyHash, wallettransaction2.normalMessageBodyHash);
    }

    public static String B0(String str) {
        if (str == null) {
            return null;
        }
        if (str.matches("-?[0-9]+:[0-9a-fA-F]{64}")) {
            return str.toLowerCase(Locale.ROOT);
        }
        try {
            byte[] decode = Base64.decode(str.replace('-', '+').replace('_', '/'), 0);
            if (decode.length != 36) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((int) decode[1]);
            sb.append(':');
            for (int i = 2; i < 34; i++) {
                sb.append(Character.forDigit((decode[i] >> 4) & 15, 16));
                sb.append(Character.forDigit(decode[i] & 15, 16));
            }
            return sb.toString();
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static Context C() {
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        return (S == null || S.getContext() == null) ? org.telegram.messenger.a.b : S.getContext();
    }

    public static c D(int i) {
        c cVar;
        c cVar2 = U[i];
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (c.class) {
            cVar = U[i];
            if (cVar == null) {
                c[] cVarArr = U;
                c cVar3 = new c(i);
                cVarArr[i] = cVar3;
                cVar = cVar3;
            }
        }
        return cVar;
    }

    public static TL_update.TL_updateSentWalletTransaction G(TLRPC.Updates updates) {
        if (updates == null) {
            return null;
        }
        TLRPC.Update update = updates.update;
        if (update instanceof TL_update.TL_updateSentWalletTransaction) {
            return (TL_update.TL_updateSentWalletTransaction) update;
        }
        ArrayList<TLRPC.Update> arrayList = updates.updates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Update update2 = arrayList.get(i);
            i++;
            TLRPC.Update update3 = update2;
            if (update3 instanceof TL_update.TL_updateSentWalletTransaction) {
                return (TL_update.TL_updateSentWalletTransaction) update3;
            }
        }
        return null;
    }

    public static void L(IdentityHashMap identityHashMap, HashMap hashMap, int i, TL_wallet.walletTransaction wallettransaction, boolean z) {
        TreeSet treeSet = (TreeSet) identityHashMap.get(wallettransaction);
        if (z) {
            if (treeSet == null) {
                treeSet = new TreeSet();
                identityHashMap.put(wallettransaction, treeSet);
            }
            treeSet.add(Integer.valueOf(i));
        } else if (treeSet != null) {
            treeSet.remove(Integer.valueOf(i));
        }
        ArrayList z0 = z0(wallettransaction);
        int size = z0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = z0.get(i2);
            i2++;
            String str = (String) obj;
            TreeSet treeSet2 = (TreeSet) hashMap.get(str);
            if (z) {
                if (treeSet2 == null) {
                    treeSet2 = new TreeSet();
                    hashMap.put(str, treeSet2);
                }
                treeSet2.add(Integer.valueOf(i));
            } else if (treeSet2 != null) {
                treeSet2.remove(Integer.valueOf(i));
            }
        }
    }

    public static boolean N(String str) {
        return "WALLET_SEND_CANCELLED".equals(str) || "PASSCODE_FAILED".equalsIgnoreCase(str);
    }

    public static void S(String str) {
        bg4.b("[gram-wallet] ".concat(str));
    }

    public static boolean T(ab7 ab7Var, TL_wallet.walletTransaction wallettransaction) {
        if (ab7Var != null && ab7Var.k != null && wallettransaction != null && ab7Var.Q3()) {
            TLRPC.Message message = ab7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                long j = wallettransaction.random_id;
                if (j != 0 && message.random_id == j) {
                    return true;
                }
                if (wallettransaction.localMessageId != 0 && ab7Var.f1() == wallettransaction.localMessageId) {
                    return true;
                }
                if (!TextUtils.isEmpty(wallettransaction.id) && TextUtils.equals(wallettransaction.id, tL_messageActionGramTransfer.transaction_id)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(ArrayList arrayList, char c, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String y0 = y0(str);
        if (y0 != null) {
            str2 = c + "x" + y0;
        } else {
            str2 = c + "r" + str;
        }
        arrayList.add(str2);
    }

    public static boolean b(String str, String str2) {
        String B0 = B0(str);
        return B0 != null && B0.equals(B0(str2));
    }

    public static byte[] e0(byte[] bArr) {
        byte[] bArr2 = new byte[rv7.r3];
        Arrays.fill(bArr2, (byte) 32);
        try {
            boolean z = false;
            int i = 0;
            for (byte b : bArr) {
                if (y85.e(b)) {
                    z = i > 0;
                } else {
                    if (z) {
                        if (i == 215) {
                            throw new IllegalArgumentException("MNEMONIC_BACKUP_TOO_LONG");
                        }
                        int i2 = i + 1;
                        bArr2[i] = 32;
                        i = i2;
                        z = false;
                    }
                    if (i == 215) {
                        throw new IllegalArgumentException("MNEMONIC_BACKUP_TOO_LONG");
                    }
                    bArr2[i] = b;
                    i++;
                }
            }
            return bArr2;
        } catch (RuntimeException e) {
            Arrays.fill(bArr2, (byte) 0);
            throw e;
        }
    }

    public static db5 g0(w85 w85Var) {
        JSONArray jSONArray = new JSONArray();
        List<w85> list = w85Var.g;
        if (list == null) {
            list = Collections.singletonList(w85Var);
        }
        for (w85 w85Var2 : list) {
            int i = w85Var2.e;
            byte[] bArr = w85Var2.d;
            String str = w85Var2.a;
            if (i != 3) {
                gi6.j("WALLET_UNSUPPORTED_SEND_MODE");
                return null;
            }
            if (str.indexOf(58) >= 0) {
                str = i0(str, bArr == null);
            }
            JSONObject put = new JSONObject().put("address", str).put("amount", Long.toString(w85Var2.b));
            byte[] bArr2 = w85Var2.c;
            if (bArr2 != null && bArr2.length > 0) {
                put.put("payload", Base64.encodeToString(bArr2, 2));
            }
            if (bArr != null && bArr.length > 0) {
                put.put("stateInit", Base64.encodeToString(bArr, 2));
            }
            jSONArray.put(put);
        }
        return new db5(new JSONObject().put("messages", jSONArray));
    }

    public static TL_wallet.WalletTransactionPeer h(TLRPC.User user, String str, String str2) {
        TL_wallet.WalletTransactionPeer wallettransactionpeeraddress;
        if (user != null) {
            wallettransactionpeeraddress = new TL_wallet.walletTransactionPeerUser();
            wallettransactionpeeraddress.user_id = user.id;
        } else {
            wallettransactionpeeraddress = new TL_wallet.walletTransactionPeerAddress();
        }
        wallettransactionpeeraddress.address = str;
        if (TextUtils.isEmpty(str2) || "null".equals(str2)) {
            str2 = null;
        }
        wallettransactionpeeraddress.domain = str2;
        return wallettransactionpeeraddress;
    }

    public static db5 i(TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
        String str = stargiftdepositpayload.nft_address;
        if (indexOf >= 0) {
            str = i0(str, true);
        }
        return new db5(jSONObject.put("messages", jSONArray.put(jSONObject2.put("address", str).put("amount", Long.toString(stargiftdepositpayload.amount)).put("payload", Base64.encodeToString(stargiftdepositpayload.payload, 2)))));
    }

    public static String i0(String str, boolean z) {
        try {
            int indexOf = str.indexOf(58);
            if (indexOf >= 0) {
                int parseInt = Integer.parseInt(str.substring(0, indexOf));
                String substring = str.substring(indexOf + 1);
                if (substring.length() == 64) {
                    byte[] bArr = new byte[36];
                    bArr[0] = z ? (byte) 17 : (byte) 81;
                    bArr[1] = (byte) parseInt;
                    for (int i = 0; i < 32; i++) {
                        int i2 = i << 1;
                        bArr[i + 2] = (byte) Integer.parseInt(substring.substring(i2, i2 + 2), 16);
                    }
                    int i3 = 0;
                    for (int i4 = 0; i4 < 34; i4++) {
                        i3 ^= (bArr[i4] & 255) << 8;
                        for (int i5 = 0; i5 < 8; i5++) {
                            int i6 = 32768 & i3;
                            int i7 = i3 << 1;
                            if (i6 != 0) {
                                i7 ^= 4129;
                            }
                            i3 = i7 & 65535;
                        }
                    }
                    bArr[34] = (byte) (i3 >>> 8);
                    bArr[35] = (byte) i3;
                    return Base64.encodeToString(bArr, 11);
                }
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static void m(String str) {
        bg4.d("[gram-wallet] ".concat(str));
    }

    public static void n(String str, Throwable th) {
        bg4.e("[gram-wallet] ".concat(str), th);
    }

    public static void o(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() < 2) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList.get(i);
            if (wallettransaction != null && !TextUtils.isEmpty(wallettransaction.id)) {
                int i2 = i + 1;
                while (i2 < arrayList.size()) {
                    TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) arrayList.get(i2);
                    if (wallettransaction2 != null && TextUtils.equals(wallettransaction2.id, wallettransaction.id)) {
                        int i3 = i2 - 1;
                        arrayList.remove(i2);
                        if (wallettransaction.nft != null || wallettransaction2.nft == null) {
                            wallettransaction.amount += wallettransaction2.amount;
                            wallettransaction2 = wallettransaction;
                            wallettransaction = wallettransaction2;
                        } else {
                            wallettransaction2.amount += wallettransaction.amount;
                            arrayList.set(i, wallettransaction2);
                        }
                        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                        if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift) && !(wallettransaction2.peer instanceof TL_wallet.walletTransactionPeerOnchainGift)) {
                            wallettransaction2.peer = walletTransactionPeer;
                        }
                        wallettransaction = wallettransaction2;
                        i2 = i3;
                    }
                    i2++;
                }
            }
        }
    }

    public static SpannableStringBuilder p(String str, CharSequence charSequence, int i) {
        String replace = charSequence.toString().replace((char) 8211, '-');
        String M0 = hi6.M0(i, null);
        if (replace.indexOf(46) < 0) {
            try {
                long parseLong = Long.parseLong(replace);
                M0 = hi6.J0((int) ((parseLong < -2147483647L || parseLong > 2147483647L) ? Math.abs(parseLong % 100) + 100 : Math.abs(parseLong)), str);
            } catch (NumberFormatException unused) {
            }
        }
        return bm.J2(M0, charSequence, "%1$s");
    }

    public static boolean q0(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
            String y0 = y0(str);
            if (y0 != null && y0.equals(y0(str2))) {
                return true;
            }
        }
        return false;
    }

    public static SpannableStringBuilder r(long j, boolean z) {
        return p("GramCapital", s(j, z), 2131749257);
    }

    public static String s(long j, boolean z) {
        if ((j > -10000000 && j < 10000000) || z) {
            return j9b.L0(j);
        }
        DecimalFormat decimalFormat = X;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
            X = decimalFormat;
        }
        return decimalFormat.format(j / 1.0E9d);
    }

    public static String t(long j, boolean z) {
        int i;
        boolean z2 = j <= -1000000000 || j >= 1000000000;
        if (!z) {
            i = z2 ? 2 : 3;
        } else {
            if (z2) {
                return s(j, true);
            }
            i = 4;
        }
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(i, RoundingMode.DOWN);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static SpannableStringBuilder u(String str, float f) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int indexOf = str.indexOf(46);
        if (indexOf >= 0 && (i = indexOf + 1) < str.length()) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(f), i, str.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static byte[][] u0(byte[] bArr, SecureRandom secureRandom) {
        if (bArr.length != 215) {
            gi6.j("INVALID_MNEMONIC_BACKUP_SIZE");
            return null;
        }
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 3, rv7.r3);
        try {
            secureRandom.nextBytes(bArr2[0]);
            secureRandom.nextBytes(bArr2[1]);
            for (int i = 0; i < bArr.length; i++) {
                bArr2[2][i] = (byte) ((bArr[i] ^ bArr2[0][i]) ^ bArr2[1][i]);
            }
            return bArr2;
        } catch (RuntimeException e) {
            for (byte[] bArr3 : bArr2) {
                Arrays.fill(bArr3, (byte) 0);
            }
            throw e;
        }
    }

    public static SpannableStringBuilder v(long j) {
        return w(j, false);
    }

    public static SpannableStringBuilder w(long j, boolean z) {
        return x(s(j, z));
    }

    public static SpannableStringBuilder x(String str) {
        return p("Grams", str, 2131749228);
    }

    public static boolean x0(TL_wallet.walletTransaction wallettransaction) {
        if (wallettransaction.pending) {
            return false;
        }
        return wallettransaction.nft != null || (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:7|(5:9|(2:11|(1:16))|29|30|31)|32|33|34|35|(4:37|(1:39)|40|41)|31) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String y0(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LruCache lruCache = W;
        String str2 = (String) lruCache.get(str);
        if (str2 == null) {
            str2 = "";
            if (str.length() == 64) {
                for (0; i < 64; i + 1) {
                    char charAt = str.charAt(i);
                    i = ((charAt >= '0' && charAt <= '9') || (charAt >= 'a' && charAt <= 'f') || (charAt >= 'A' && charAt <= 'F')) ? i + 1 : 0;
                }
                str2 = str.toLowerCase(Locale.ROOT);
                lruCache.put(str, str2);
            }
            byte[] decode = Base64.decode(str.replace('-', '+').replace('_', '/'), 0);
            if (decode.length == 32) {
                StringBuilder sb = new StringBuilder(64);
                for (byte b : decode) {
                    sb.append(Character.forDigit((b >> 4) & 15, 16));
                    sb.append(Character.forDigit(b & 15, 16));
                }
                str2 = sb.toString();
            }
            lruCache.put(str, str2);
        }
        if (str2.isEmpty()) {
            return null;
        }
        return str2;
    }

    public static ArrayList z0(TL_wallet.walletTransaction wallettransaction) {
        ArrayList arrayList = new ArrayList(5);
        if (wallettransaction != null) {
            if (!TextUtils.isEmpty(wallettransaction.id)) {
                arrayList.add("i" + wallettransaction.id);
            }
            a(arrayList, 't', wallettransaction.tx_hash);
            a(arrayList, 'm', wallettransaction.messageHash);
            if (!wallettransaction.incoming) {
                a(arrayList, 'g', wallettransaction.gaslessMessageBodyHash);
                a(arrayList, 'n', wallettransaction.normalMessageBodyHash);
            }
        }
        return arrayList;
    }

    public final long A() {
        TL_wallet.WalletState walletState = this.e;
        if (walletState instanceof TL_wallet.TL_walletState) {
            return ((TL_wallet.TL_walletState) walletState).balance;
        }
        return 0L;
    }

    public final t85 B() {
        t85 t85Var = this.o;
        if (t85Var != null) {
            return t85Var;
        }
        t85 t85Var2 = new t85(this);
        this.o = t85Var2;
        return t85Var2;
    }

    public final void C0(r85 r85Var) {
        if (r85Var != null) {
            ArrayList arrayList = this.K;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x85 x85Var = (x85) obj;
                if (TextUtils.equals(x85Var.a, r85Var.a)) {
                    x85Var.c = r85Var.b;
                    x85Var.d = !r85Var.e;
                    byte[] bArr = r85Var.c;
                    x85Var.e = (bArr == null || bArr.length <= 0 || x85Var.f.f(bArr)) ? false : true;
                }
            }
        }
    }

    public final void D0(TL_wallet.WalletState walletState) {
        boolean z;
        b bVar;
        if (walletState != null) {
            if (walletState instanceof TL_wallet.TL_walletState) {
                TL_wallet.WalletState walletState2 = this.e;
                if (!(walletState2 instanceof TL_wallet.TL_walletState) || ((TL_wallet.TL_walletState) walletState2).balance != ((TL_wallet.TL_walletState) walletState).balance) {
                    z = true;
                    this.e = walletState;
                    Y();
                    W();
                    p0();
                    if (z || (bVar = this.n) == null) {
                    }
                    bVar.h();
                    return;
                }
            }
            z = false;
            this.e = walletState;
            Y();
            W();
            p0();
            if (z) {
            }
        }
    }

    public final byte[] E() {
        TL_wallet.WalletState walletState = this.e;
        if (walletState instanceof TL_wallet.TL_walletState) {
            return ((TL_wallet.TL_walletState) walletState).public_key;
        }
        return null;
    }

    public final void E0(Runnable runnable) {
        if (P()) {
            runnable.run();
        } else {
            this.x.add(new WeakReference(runnable));
        }
    }

    public final void F(boolean z, boolean z2, boolean z3, qmc qmcVar) {
        S("getSecretPhrase: whenReady...");
        E0(new nx2(this, qmcVar, z3, z, z2, (byte) 2));
    }

    public final b H() {
        b bVar = this.n;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.n = bVar2;
        return bVar2;
    }

    public final boolean I() {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
            if (wallettransaction.pending && !wallettransaction.incoming) {
                return true;
            }
        }
        return false;
    }

    public final boolean J() {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
            if (wallettransaction.pending && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking)) {
                return true;
            }
        }
        return false;
    }

    public final void K(boolean z, boolean z2, y85 y85Var, xmc xmcVar) {
        try {
            if (!WalletEngine2.isTgWalletSecretPhrase(y85Var)) {
                xmcVar.a("WRONG_CONTRACT");
                return;
            }
        } catch (Exception unused) {
        }
        try {
            byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(y85Var);
            byte[] secretPhraseToAnchorPublicKey = WalletEngine2.secretPhraseToAnchorPublicKey(y85Var);
            y85 b = y85Var.b();
            S("import wallet: requesting proof challenge");
            y98.a(this.a, null, new wv0((Object) this, (Object) b, (Object) xmcVar, (Object) secretPhraseToAnchorPublicKey, (byte) 3), null, null, new jx1(this, xmcVar, secretPhraseToPublicKey, b, (byte) 1), z, z2, new c64(new kl4(b, (byte) 26), (b85) null));
        } catch (Exception unused2) {
            xmcVar.a("INVALID_PHRASE");
        }
    }

    public final void M() {
        b bVar = this.n;
        if (bVar != null) {
            bVar.h();
        }
        if (this.D >= 0) {
            return;
        }
        l0();
    }

    public final boolean O() {
        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = this.f;
        return tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available && tL_updateWalletGaslessInfo.left > 0 && !TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
    }

    public final boolean P() {
        return (!(this.e instanceof TL_wallet.TL_walletState) || this.b == null || this.c == null) ? false : true;
    }

    public final boolean Q(TL_wallet.nftItem nftitem) {
        if (nftitem == null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.z)) {
            return b(nftitem.address, this.z);
        }
        TL_stars.StarGift starGift = nftitem.gift;
        return (starGift instanceof TL_stars.TL_starGiftUnique) && TextUtils.equals(((TL_stars.TL_starGiftUnique) starGift).slug, this.A);
    }

    public final void R() {
        if (this.T == null) {
            this.S = new ArrayList();
            this.T = new HashMap();
            try {
                JSONArray jSONArray = new JSONArray(C().getSharedPreferences("gram_wallet_topups" + this.a, 0).getString("list", "[]"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    SerializedData serializedData = new SerializedData(Base64.decode(jSONObject.getString("gift"), 2));
                    TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    if (TLdeserialize != null) {
                        String string = jSONObject.getString("comment");
                        this.S.add(string);
                        this.T.put(string, TLdeserialize);
                    }
                }
            } catch (Exception e) {
                n("failed to load top-ups", e);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0008, code lost:
    
        r4 = r4.c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U() {
        p95 p95Var;
        boolean z;
        if (!(this.e instanceof TL_wallet.TL_walletState) || p95Var == null) {
            return false;
        }
        p95Var.getClass();
        synchronized (p95.g) {
            try {
                z = p95Var.s().b;
            } catch (Exception e) {
                p95Var.m(e);
                z = true;
            }
        }
        return z;
    }

    public final boolean V() {
        return this.m && !goa.r.isEmpty();
    }

    public final void W() {
        rv7.f(this.a).k(rv7.e4, this);
    }

    public final void X(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String optString;
        boolean equals;
        JSONArray optJSONArray;
        String str6;
        String str7;
        TL_wallet.walletTransaction wallettransaction;
        JSONArray jSONArray;
        int i;
        String str8;
        boolean z;
        ArrayList arrayList;
        String str9;
        HashMap hashMap;
        HashSet hashSet;
        c cVar;
        String k;
        int i2;
        TL_wallet.walletTransaction wallettransaction2;
        TL_wallet.nftItem nftitem;
        String str10;
        ArrayList arrayList2;
        boolean z2;
        int i3;
        String str11;
        HashSet hashSet2;
        JSONObject optJSONObject;
        JSONObject jSONObject2 = jSONObject;
        y95 y95Var = this.t;
        if (y95Var == null || !TextUtils.equals(y95Var.b, y())) {
            return;
        }
        String optString2 = jSONObject2.optString(TeXSymbolParser.TYPE_ATTR);
        String str12 = "finality";
        String optString3 = jSONObject2.optString("finality");
        S("streaming " + optString2 + ", finality: " + optString3);
        if ("account_state_change".equals(optString2) && "finalized".equals(optString3) && (this.e instanceof TL_wallet.TL_walletState) && (optJSONObject = jSONObject2.optJSONObject("state")) != null) {
            try {
                long parseLong = Long.parseLong(optJSONObject.getString("balance"));
                if (parseLong >= 0 && ((TL_wallet.TL_walletState) this.e).balance != parseLong) {
                    S("streaming updates balance to " + parseLong);
                    this.k = System.currentTimeMillis();
                    this.l = true;
                    ((TL_wallet.TL_walletState) this.e).balance = parseLong;
                    Y();
                    W();
                    b bVar = this.n;
                    if (bVar != null) {
                        bVar.h();
                    }
                }
            } catch (Exception unused) {
                m("Invalid streaming balance");
            }
        }
        b bVar2 = this.n;
        if (bVar2 != null) {
            ArrayList arrayList3 = bVar2.b;
            HashMap hashMap2 = bVar2.g;
            HashSet hashSet3 = bVar2.d;
            HashMap hashMap3 = bVar2.e;
            c cVar2 = bVar2.n;
            ArrayList arrayList4 = cVar2.p;
            HashMap hashMap4 = bVar2.f;
            String optString4 = jSONObject2.optString(TeXSymbolParser.TYPE_ATTR);
            str = optString2;
            String str13 = "trace_external_hash_norm";
            str2 = "trace_invalidated";
            if ("trace_invalidated".equals(optString4)) {
                String optString5 = jSONObject2.optString("trace_external_hash_norm");
                if (!TextUtils.isEmpty(optString5)) {
                    ArrayList arrayList5 = new ArrayList(hashMap3.keySet());
                    int size = arrayList5.size();
                    int i4 = 0;
                    boolean z3 = false;
                    while (i4 < size) {
                        Object obj = arrayList5.get(i4);
                        i4++;
                        String str14 = (String) obj;
                        if (q0((String) hashMap3.get(str14), optString5)) {
                            hashMap3.remove(str14);
                            hashSet3.remove(str14);
                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) hashMap4.remove(str14);
                            int size2 = arrayList3.size() - 1;
                            while (size2 >= 0) {
                                String str15 = optString5;
                                if (arrayList3.get(size2) == wallettransaction3 || TextUtils.equals(((TL_wallet.walletTransaction) arrayList3.get(size2)).id, str14)) {
                                    arrayList3.remove(size2);
                                    z3 = true;
                                }
                                size2--;
                                optString5 = str15;
                            }
                        }
                    }
                    if (z3) {
                        bVar2.l();
                        bVar2.j();
                    }
                }
            } else if ("transactions".equals(optString4) && (((equals = "finalized".equals((optString = jSONObject2.optString("finality")))) || "confirmed".equals(optString)) && (optJSONArray = jSONObject2.optJSONArray("transactions")) != null)) {
                ArrayList arrayList6 = new ArrayList();
                str3 = "finalized";
                String optString6 = jSONObject2.optString("trace_external_hash_norm");
                str6 = "confirmed";
                str7 = optString3;
                int i5 = 0;
                while (true) {
                    TL_wallet.walletTransaction wallettransaction4 = null;
                    if (i5 >= optJSONArray.length()) {
                        break;
                    }
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i5);
                    if (optJSONObject2 == null || TextUtils.isEmpty(optString6) || hashMap2.containsKey(optString6)) {
                        i3 = i5;
                        str11 = str13;
                        hashSet2 = hashSet3;
                    } else {
                        TL_wallet.walletTransaction f = bVar2.f(optJSONObject2, jSONObject2);
                        i3 = i5;
                        if (f == null || f.incoming) {
                            str11 = str13;
                        } else {
                            int size3 = arrayList4.size();
                            str11 = str13;
                            int i6 = 0;
                            while (i6 < size3) {
                                Object obj2 = arrayList4.get(i6);
                                int i7 = i6 + 1;
                                int i8 = size3;
                                TL_wallet.walletTransaction wallettransaction5 = (TL_wallet.walletTransaction) obj2;
                                if (wallettransaction5.incoming || !(wallettransaction5.peer instanceof TL_wallet.walletTransactionPeerStaking)) {
                                    i6 = i7;
                                    size3 = i8;
                                } else {
                                    hashSet2 = hashSet3;
                                    if (q0(wallettransaction5.gaslessMessageBodyHash, f.gaslessMessageBodyHash) || q0(wallettransaction5.normalMessageBodyHash, f.normalMessageBodyHash)) {
                                        wallettransaction4 = wallettransaction5;
                                        break;
                                    } else {
                                        i6 = i7;
                                        size3 = i8;
                                        hashSet3 = hashSet2;
                                    }
                                }
                            }
                        }
                        hashSet2 = hashSet3;
                        TL_wallet.walletTransaction wallettransaction6 = wallettransaction4;
                        if (wallettransaction6 != null) {
                            hashMap2.put(optString6, wallettransaction6);
                        }
                    }
                    i5 = i3 + 1;
                    str13 = str11;
                    hashSet3 = hashSet2;
                }
                String str16 = str13;
                HashSet hashSet4 = hashSet3;
                TL_wallet.walletTransaction wallettransaction7 = TextUtils.isEmpty(optString6) ? null : (TL_wallet.walletTransaction) hashMap2.get(optString6);
                TL_wallet.walletTransaction wallettransaction8 = null;
                int i9 = 0;
                boolean z4 = false;
                while (i9 < optJSONArray.length()) {
                    JSONObject optJSONObject3 = optJSONArray.optJSONObject(i9);
                    if (optJSONObject3 == null || optJSONObject3.optBoolean("emulated")) {
                        wallettransaction = wallettransaction7;
                        jSONArray = optJSONArray;
                    } else {
                        jSONArray = optJSONArray;
                        if (!"pending".equals(optJSONObject3.optString(str12)) && (k = b.k(optJSONObject3)) != null) {
                            TL_wallet.walletTransaction f2 = bVar2.f(optJSONObject3, jSONObject2);
                            if (f2 == null) {
                                arrayList6.add(k);
                            } else if (wallettransaction7 == null || !f2.incoming) {
                                if (f2.incoming) {
                                    wallettransaction = wallettransaction7;
                                    i = i9;
                                    str8 = str12;
                                    z = z4;
                                    wallettransaction2 = null;
                                    i2 = 0;
                                } else {
                                    ArrayList arrayList7 = new ArrayList(arrayList4);
                                    wallettransaction = wallettransaction7;
                                    int size4 = arrayList7.size();
                                    i = i9;
                                    int i10 = 0;
                                    while (i10 < size4) {
                                        Object obj3 = arrayList7.get(i10);
                                        int i11 = i10 + 1;
                                        int i12 = size4;
                                        wallettransaction2 = (TL_wallet.walletTransaction) obj3;
                                        str8 = str12;
                                        boolean q0 = q0(wallettransaction2.gaslessMessageBodyHash, f2.gaslessMessageBodyHash);
                                        z = z4;
                                        boolean q02 = q0(wallettransaction2.normalMessageBodyHash, f2.normalMessageBodyHash);
                                        if (wallettransaction2.incoming || !(q0 || q02)) {
                                            i10 = i11;
                                            size4 = i12;
                                            str12 = str8;
                                            z4 = z;
                                        } else {
                                            f2.gasless = q0;
                                            if (f2.nft == null && (nftitem = wallettransaction2.nft) != null) {
                                                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction2.peer;
                                                if (!(walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking)) {
                                                    f2.nft = nftitem;
                                                    f2.peer = walletTransactionPeer;
                                                    f2.amount = wallettransaction2.amount;
                                                    f2.comment = wallettransaction2.comment;
                                                }
                                            }
                                            if (wallettransaction2.pending || wallettransaction2.failed || TextUtils.isEmpty(wallettransaction2.id)) {
                                                cVar2.c(wallettransaction2, f2);
                                            } else {
                                                wallettransaction2.gasless = f2.gasless;
                                            }
                                            i2 = 0;
                                            wallettransaction2.pending = false;
                                            wallettransaction2.failed = false;
                                            wallettransaction2.phase = f2.phase;
                                            arrayList4.remove(wallettransaction2);
                                            c95 c95Var = (c95) cVar2.u.remove(wallettransaction2);
                                            if (c95Var != null) {
                                                c95Var.c();
                                            }
                                        }
                                    }
                                    str8 = str12;
                                    z = z4;
                                    i2 = 0;
                                    wallettransaction2 = null;
                                }
                                if (wallettransaction2 != null) {
                                    wallettransaction8 = wallettransaction2;
                                }
                                TL_wallet.walletTransaction wallettransaction9 = (TL_wallet.walletTransaction) hashMap4.get(k);
                                if ((wallettransaction9 == null || (!bVar2.b(wallettransaction9) && (wallettransaction9 = b.d(wallettransaction9.id, arrayList3)) == null)) && (wallettransaction9 = b.d(k, arrayList3)) == null) {
                                    int size5 = arrayList3.size();
                                    int i13 = i2;
                                    while (true) {
                                        if (i13 >= size5) {
                                            wallettransaction9 = null;
                                            break;
                                        }
                                        Object obj4 = arrayList3.get(i13);
                                        i13++;
                                        TL_wallet.walletTransaction wallettransaction10 = (TL_wallet.walletTransaction) obj4;
                                        if (A0(wallettransaction10, f2)) {
                                            wallettransaction9 = wallettransaction10;
                                            break;
                                        }
                                    }
                                }
                                if (wallettransaction9 != null) {
                                    hashMap4.put(k, wallettransaction9);
                                    if (wallettransaction2 != null) {
                                        wallettransaction9.gasless = f2.gasless;
                                        wallettransaction9.gaslessMessageBodyHash = f2.gaslessMessageBodyHash;
                                        wallettransaction9.normalMessageBodyHash = f2.normalMessageBodyHash;
                                        TL_wallet.nftItem nftitem2 = f2.nft;
                                        if (nftitem2 != null) {
                                            wallettransaction9.nft = nftitem2;
                                            wallettransaction9.peer = f2.peer;
                                            arrayList2 = arrayList3;
                                            wallettransaction9.amount = f2.amount;
                                            wallettransaction9.comment = f2.comment;
                                        } else {
                                            arrayList2 = arrayList3;
                                        }
                                        z2 = true;
                                    } else {
                                        arrayList2 = arrayList3;
                                        z2 = z;
                                    }
                                    if (equals) {
                                        hashMap3.remove(k);
                                    }
                                    z = z2;
                                    arrayList = arrayList2;
                                    hashMap = hashMap3;
                                    cVar = cVar2;
                                    str9 = str16;
                                    hashSet = hashSet4;
                                    i9 = i + 1;
                                    cVar2 = cVar;
                                    hashSet4 = hashSet;
                                    hashMap3 = hashMap;
                                    str16 = str9;
                                    arrayList3 = arrayList;
                                    optJSONArray = jSONArray;
                                    wallettransaction7 = wallettransaction;
                                    str12 = str8;
                                    z4 = z;
                                    jSONObject2 = jSONObject;
                                } else {
                                    ArrayList arrayList8 = arrayList3;
                                    if (wallettransaction2 == null) {
                                        int size6 = arrayList4.size();
                                        int i14 = i2;
                                        while (i14 < size6) {
                                            Object obj5 = arrayList4.get(i14);
                                            i14++;
                                            TL_wallet.walletTransaction wallettransaction11 = (TL_wallet.walletTransaction) obj5;
                                            TL_wallet.walletTransaction wallettransaction12 = wallettransaction2;
                                            if (wallettransaction11.incoming == f2.incoming && ((!TextUtils.isEmpty(wallettransaction11.id) && TextUtils.equals(wallettransaction11.id, f2.id)) || q0(wallettransaction11.tx_hash, f2.tx_hash) || q0(wallettransaction11.messageHash, f2.messageHash))) {
                                                hashSet = hashSet4;
                                                hashSet.remove(k);
                                                hashMap3.remove(k);
                                                arrayList = arrayList8;
                                                hashMap = hashMap3;
                                                cVar = cVar2;
                                                str9 = str16;
                                                break;
                                            }
                                            wallettransaction2 = wallettransaction12;
                                        }
                                    }
                                    TL_wallet.walletTransaction wallettransaction13 = wallettransaction2;
                                    hashSet = hashSet4;
                                    TL_wallet.walletTransaction wallettransaction14 = wallettransaction13 != null ? wallettransaction13 : f2;
                                    bVar2.g(wallettransaction14);
                                    hashMap4.put(k, wallettransaction14);
                                    hashSet.add(k);
                                    if (equals) {
                                        hashMap3.remove(k);
                                        str9 = str16;
                                    } else {
                                        str9 = str16;
                                        hashMap3.put(k, jSONObject2.optString(str9));
                                    }
                                    StringBuilder m = o40.m("stream inserted ", k);
                                    String str17 = wallettransaction14.id;
                                    if (str17 == null || TextUtils.equals(str17, k)) {
                                        str10 = "";
                                    } else {
                                        str10 = " as " + wallettransaction14.id;
                                    }
                                    m.append(str10);
                                    S(m.toString());
                                    TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction14.peer;
                                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                                        arrayList = arrayList8;
                                        String str18 = walletTransactionPeer2.address;
                                        String str19 = walletTransactionPeer2.domain;
                                        hashMap = hashMap3;
                                        cVar = cVar2;
                                        cVar.m0(new wv0((Object) bVar2, wallettransaction14.id, (Object) str18, (Object) str19, (byte) 7), str18);
                                    } else {
                                        arrayList = arrayList8;
                                        hashMap = hashMap3;
                                        cVar = cVar2;
                                    }
                                    if (wallettransaction13 == null && x0(wallettransaction14)) {
                                        v75 v75Var = cVar.J;
                                        bm.r(v75Var);
                                        bm.g3(v75Var, 300L);
                                    }
                                    z = true;
                                    i9 = i + 1;
                                    cVar2 = cVar;
                                    hashSet4 = hashSet;
                                    hashMap3 = hashMap;
                                    str16 = str9;
                                    arrayList3 = arrayList;
                                    optJSONArray = jSONArray;
                                    wallettransaction7 = wallettransaction;
                                    str12 = str8;
                                    z4 = z;
                                    jSONObject2 = jSONObject;
                                }
                            } else if (!hashMap4.containsKey(k)) {
                                hashMap4.put(k, wallettransaction7);
                            }
                        }
                        wallettransaction = wallettransaction7;
                    }
                    i = i9;
                    str8 = str12;
                    z = z4;
                    arrayList = arrayList3;
                    hashMap = hashMap3;
                    cVar = cVar2;
                    str9 = str16;
                    hashSet = hashSet4;
                    i9 = i + 1;
                    cVar2 = cVar;
                    hashSet4 = hashSet;
                    hashMap3 = hashMap;
                    str16 = str9;
                    arrayList3 = arrayList;
                    optJSONArray = jSONArray;
                    wallettransaction7 = wallettransaction;
                    str12 = str8;
                    z4 = z;
                    jSONObject2 = jSONObject;
                }
                boolean z5 = z4;
                if (wallettransaction8 != null) {
                    int size7 = arrayList6.size();
                    int i15 = 0;
                    while (i15 < size7) {
                        Object obj6 = arrayList6.get(i15);
                        i15++;
                        String str20 = (String) obj6;
                        if (!hashMap4.containsKey(str20)) {
                            hashMap4.put(str20, wallettransaction8);
                        }
                    }
                }
                if (z5) {
                    bVar2.l();
                    bVar2.j();
                }
                str4 = str6;
                str5 = str7;
            }
            str6 = "confirmed";
            str7 = optString3;
            str3 = "finalized";
            str4 = str6;
            str5 = str7;
        } else {
            str = optString2;
            str2 = "trace_invalidated";
            str3 = "finalized";
            str4 = "confirmed";
            str5 = optString3;
        }
        if (!str4.equals(str5) && !str3.equals(str5)) {
            if (!str2.equals(str)) {
                return;
            }
        }
        v75 v75Var2 = this.I;
        bm.r(v75Var2);
        bm.g3(v75Var2, 250L);
    }

    public final void Y() {
        byte[] bArr;
        String str;
        TL_wallet.WalletState walletState = this.e;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            str = tL_walletState.address;
            bArr = tL_walletState.public_key;
        } else {
            bArr = null;
            str = null;
        }
        p95 p95Var = this.c;
        if (p95Var != null && !TextUtils.equals(p95Var.c, str)) {
            if (str == null) {
                S("received empty state, leaving wallet storage of " + this.c.c);
            } else {
                StringBuilder p = ct8.p("received new state of ", str, ", leaving wallet storage of ");
                p.append(this.c.c);
                S(p.toString());
            }
            this.c = null;
        }
        if (!TextUtils.isEmpty(str) && this.c == null) {
            S("setting up wallet storage of " + str);
            this.c = new p95(this.a, org.telegram.messenger.a.b, str);
            S("storage public keys = " + this.c.n().length);
        }
        t85 t85Var = this.o;
        if (t85Var != null && !TextUtils.equals(t85Var.e, str)) {
            t85Var.e = str;
            t85Var.b();
        }
        if (this.b != null && !TextUtils.equals(this.d, str)) {
            this.b.close();
            this.b = null;
            this.d = null;
        }
        if (!TextUtils.isEmpty(str) && bArr != null && (this.b == null || !TextUtils.equals(this.d, str))) {
            if (this.b != null) {
                S("closing wallet-engine of " + this.d);
                this.b.close();
                this.b = null;
            }
            S("creating wallet-engine for " + str);
            try {
                int i = this.a;
                this.d = str;
                this.b = new WalletEngine2(i, str, bArr);
            } catch (Exception e) {
                n("failed to create engine!", e);
                this.d = null;
            }
        }
        int i2 = 0;
        if ((this.e instanceof TL_wallet.TL_walletState) && this.b != null) {
            ArrayList arrayList = this.x;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Runnable runnable = (Runnable) ((WeakReference) obj).get();
                if (runnable != null) {
                    bm.f3(runnable);
                }
            }
            this.x.clear();
        }
        if ((this.e instanceof TL_wallet.TL_walletState) && this.b != null && this.f != null) {
            ArrayList arrayList2 = this.y;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                Runnable runnable2 = (Runnable) ((WeakReference) obj2).get();
                if (runnable2 != null) {
                    bm.f3(runnable2);
                }
            }
            this.y.clear();
        }
        if (!TextUtils.equals(this.M, str)) {
            j0();
        }
        d0();
    }

    public final void Z(TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction) {
        String str = tL_updateSentWalletTransaction.msg_hash;
        if (TextUtils.isEmpty(str) || y0(str) == null) {
            return;
        }
        ArrayList arrayList = this.p;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
            String str2 = wallettransaction.messageHash;
            String str3 = tL_updateSentWalletTransaction.msg_hash;
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && q0(str2, str3)) {
                d(wallettransaction, tL_updateSentWalletTransaction);
                return;
            }
        }
        TL_wallet.walletTransaction wallettransaction2 = tL_updateSentWalletTransaction.transaction;
        if (wallettransaction2 != null) {
            wallettransaction2.messageHash = tL_updateSentWalletTransaction.msg_hash;
            wallettransaction2.gasless = tL_updateSentWalletTransaction.gasless;
            wallettransaction2.pending = false;
            arrayList.add(0, wallettransaction2);
            H().l();
            H().j();
        }
    }

    public final void a0(TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo) {
        this.f = tL_updateWalletGaslessInfo;
        Y();
        W();
    }

    public final void b0(TL_update.TL_updateWalletState tL_updateWalletState) {
        D0(tL_updateWalletState.state);
    }

    public final void c(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        t85 t85Var;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        boolean z = false;
        boolean z2 = (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && !(wallettransaction2.peer instanceof TL_wallet.walletTransactionPeerStaking);
        wallettransaction.id = wallettransaction2.id;
        wallettransaction.incoming = wallettransaction2.incoming;
        wallettransaction.gasless = wallettransaction2.gasless;
        wallettransaction.failed = wallettransaction2.failed;
        wallettransaction.key_change = wallettransaction2.key_change;
        wallettransaction.comment_encrypted = wallettransaction2.comment_encrypted;
        wallettransaction.comment_encrypted_preparing = false;
        if (!z2) {
            wallettransaction.amount = wallettransaction2.amount;
        }
        wallettransaction.fee = wallettransaction2.fee;
        wallettransaction.date = wallettransaction2.date;
        if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift) && !(wallettransaction2.peer instanceof TL_wallet.walletTransactionPeerOnchainGift)) {
            z = true;
        }
        if (!z2) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction2.peer;
            if (walletTransactionPeer2 != null && walletTransactionPeer != null && b(walletTransactionPeer.address, walletTransactionPeer2.address)) {
                if (TextUtils.isEmpty(walletTransactionPeer2.domain) || "null".equals(walletTransactionPeer2.domain)) {
                    walletTransactionPeer2.domain = walletTransactionPeer.domain;
                }
                if ((walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) && (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser)) {
                    walletTransactionPeer.domain = walletTransactionPeer2.domain;
                    wallettransaction.peer = walletTransactionPeer;
                }
            }
            walletTransactionPeer = walletTransactionPeer2;
            wallettransaction.peer = walletTransactionPeer;
        }
        wallettransaction.comment = wallettransaction2.comment;
        wallettransaction.tx_hash = wallettransaction2.tx_hash;
        TL_wallet.nftItem nftitem = wallettransaction2.nft;
        if (nftitem != null) {
            wallettransaction.nft = nftitem;
        } else if (z) {
            wallettransaction.nft = null;
        }
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) arrayList.get(size);
            if (wallettransaction3 != wallettransaction && !wallettransaction3.pending && !TextUtils.isEmpty(wallettransaction2.id) && TextUtils.equals(wallettransaction3.id, wallettransaction2.id)) {
                arrayList.remove(size);
            }
        }
        g(wallettransaction, !wallettransaction2.failed, wallettransaction2.tx_hash);
        if (wallettransaction.nft == null || (t85Var = this.o) == null) {
            return;
        }
        t85Var.h(wallettransaction);
        this.o.d();
    }

    public final void c0() {
        v0();
        this.p.clear();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y85 y85Var = ((a) obj).b;
            if (y85Var != null) {
                y85Var.close();
            }
        }
        arrayList.clear();
        b bVar = this.n;
        if (bVar != null) {
            bVar.a();
            bVar.b.clear();
            bVar.d.clear();
            bVar.e.clear();
            bVar.f.clear();
            bVar.h = "";
            bVar.i = false;
            bVar.l();
            this.n.l();
            this.n.j();
        }
        d0();
        this.f = null;
        k0();
    }

    public final void d(TL_wallet.walletTransaction wallettransaction, TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction) {
        wallettransaction.messageHash = tL_updateSentWalletTransaction.msg_hash;
        wallettransaction.gasless = tL_updateSentWalletTransaction.gasless;
        TL_wallet.walletTransaction wallettransaction2 = tL_updateSentWalletTransaction.transaction;
        if (wallettransaction2 != null) {
            c(wallettransaction, wallettransaction2);
        } else {
            d0();
        }
    }

    public final void d0() {
        if (!TextUtils.equals(this.v, y())) {
            v0();
            this.v = y();
        }
        if (!P() || TextUtils.isEmpty(y())) {
            v0();
        } else {
            HashMap hashMap = this.u;
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!wallettransaction.pending || !TextUtils.equals(((c95) hashMap.get(wallettransaction)).b, wallettransaction.messageHash)) {
                    ((c95) hashMap.remove(wallettransaction)).c();
                }
            }
            ArrayList arrayList2 = this.p;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj2;
                if (wallettransaction2.pending && !TextUtils.isEmpty(wallettransaction2.messageHash) && !hashMap.containsKey(wallettransaction2)) {
                    String str = wallettransaction2.messageHash;
                    String y = y();
                    c95 c95Var = new c95(this.a, str, y, new x75(this, wallettransaction2), new x75(this, wallettransaction2));
                    hashMap.put(wallettransaction2, c95Var);
                    if (!c95Var.f && !TextUtils.isEmpty(str)) {
                        c95Var.f = true;
                        c95Var.h = 0;
                        c95Var.b();
                        if (!TextUtils.isEmpty(y)) {
                            bm.g3(c95Var.m, 8000L);
                        }
                    }
                }
            }
        }
        boolean z = (!P() || TextUtils.isEmpty(y()) || this.H.isEmpty()) ? false : true;
        y95 y95Var = this.t;
        boolean z2 = y95Var != null && y95Var.d;
        if (z2 == z && (!z2 || y95Var == null || TextUtils.equals(y95Var.b, y()))) {
            return;
        }
        y95 y95Var2 = this.t;
        if (!z) {
            if (y95Var2 != null) {
                y95Var2.h();
            }
            bm.r(this.I);
            return;
        }
        if (y95Var2 != null && !TextUtils.equals(y95Var2.b, y())) {
            this.t.h();
            this.t = null;
        }
        y95 y95Var3 = this.t;
        if (y95Var3 == null) {
            y95Var3 = new y95(this.a, y(), this);
            this.t = y95Var3;
        }
        boolean z3 = y95Var3.d;
        if (z3) {
            return;
        }
        String str2 = y95Var3.b;
        if (z3 || TextUtils.isEmpty(str2)) {
            y95Var3.d("start ignored: running=" + y95Var3.d + ", emptyAddress=" + TextUtils.isEmpty(str2));
            return;
        }
        y95Var3.d("starting; address=" + str2);
        y95Var3.d = true;
        y95Var3.j = 0;
        y95Var3.e();
    }

    public final boolean e() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        if (tL_walletState.backup_enabled) {
            return true;
        }
        p95 p95Var = this.c;
        return p95Var != null && p95Var.f(tL_walletState.public_key);
    }

    public final boolean f() {
        p95 p95Var;
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        return !tL_walletState.backup_enabled && ((p95Var = this.c) == null || !p95Var.f(tL_walletState.public_key));
    }

    public final TL_wallet.nftItem f0(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        ArrayList arrayList = B().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
            if ((nftitem.gift instanceof TL_stars.TL_starGiftUnique) && b(nftitem.address, tL_starGiftUnique.gift_address)) {
                return nftitem;
            }
        }
        TL_wallet.nftItem nftitem2 = new TL_wallet.nftItem();
        String str = tL_starGiftUnique.gift_address;
        if (str == null) {
            str = "";
        }
        nftitem2.address = str;
        nftitem2.owner_address = "";
        nftitem2.index = "";
        nftitem2.name = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        nftitem2.gift = tL_starGiftUnique;
        return nftitem2;
    }

    public final void g(TL_wallet.walletTransaction wallettransaction, boolean z, String str) {
        a aVar;
        if (wallettransaction.pending) {
            b H = H();
            wallettransaction.failed = !z;
            int i = 0;
            wallettransaction.pending = false;
            if (!TextUtils.isEmpty(str)) {
                wallettransaction.tx_hash = str;
            }
            if (wallettransaction.key_change) {
                ArrayList arrayList = this.s;
                int size = arrayList.size();
                while (true) {
                    if (i >= size) {
                        aVar = null;
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    aVar = (a) obj;
                    if (TextUtils.equals(aVar.a, wallettransaction.messageHash)) {
                        break;
                    }
                }
                if (aVar != null) {
                    if (z) {
                        aVar.a();
                    } else {
                        y85 y85Var = aVar.b;
                        if (y85Var != null) {
                            y85Var.close();
                        }
                    }
                    arrayList.remove(aVar);
                }
            }
            xmc xmcVar = (xmc) this.q.remove(wallettransaction);
            if (xmcVar != null) {
                xmcVar.a(Boolean.valueOf(z));
            }
            S("completed pending transaction: msg_hash=" + wallettransaction.messageHash + ", body_hash=" + wallettransaction.gaslessMessageBodyHash + ", transaction_id=" + wallettransaction.id + ", tx_hash=" + wallettransaction.tx_hash + ", success=" + z);
            H.l();
            H.j();
            d0();
        }
    }

    public final void h0(y85 y85Var, boolean z, qmc qmcVar) {
        y85 b = y85Var.b();
        S("requesting proof challenge");
        ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getProofChallenge(), new tc((byte) 0), new j85(this, b, qmcVar, z, (byte) 0));
    }

    public final Runnable j(TL_stars.starGiftDepositPayload stargiftdepositpayload, qmc qmcVar) {
        try {
            boolean[] zArr = new boolean[1];
            E0(new d85(this, zArr, qmcVar, i(stargiftdepositpayload), (byte) 1));
            return new wn1(zArr, (byte) 4);
        } catch (Exception e) {
            n("emulateDepositNFT: invalid payload", e);
            bm.f3(new c85(qmcVar, e, (byte) 1));
            return new vc((byte) 10);
        }
    }

    public final void j0() {
        int i;
        this.M = y();
        ArrayList o = p95.o(org.telegram.messenger.a.b, dlc.h(this.a).e());
        o.remove(this.M);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            x85 x85Var = (x85) obj;
            hashMap.put(x85Var.a, x85Var);
        }
        this.K.clear();
        int size2 = o.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = o.get(i3);
            i3++;
            String str = (String) obj2;
            x85 x85Var2 = (x85) hashMap.get(str);
            if (x85Var2 == null) {
                x85Var2 = new x85(new p95(this.a, org.telegram.messenger.a.b, str));
            }
            p95 p95Var = x85Var2.f;
            synchronized (p95.g) {
                try {
                    i = p95Var.s().a;
                } catch (Exception e) {
                    p95Var.m(e);
                    i = 0;
                }
            }
            x85Var2.b = i;
            this.K.add(x85Var2);
            z(str, null);
            C0((r85) this.R.get(str));
        }
        Collections.sort(this.K, new v23((byte) 24));
    }

    public final Runnable k(w85 w85Var, qmc qmcVar) {
        try {
            boolean[] zArr = new boolean[1];
            E0(new d85(this, zArr, qmcVar, g0(w85Var), (byte) 0));
            return new wn1(zArr, (byte) 3);
        } catch (Exception e) {
            n("emulatePreparedMessage: invalid message", e);
            bm.f3(new c85(qmcVar, e, (byte) 0));
            return new vc((byte) 10);
        }
    }

    public final void k0() {
        S("requesting gasless info");
        this.E = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getGaslessInfo(), new tc((byte) 0), new w75(this, (byte) 2));
    }

    public final kl4 l(String str, long j, String str2, byte[] bArr, qmc qmcVar) {
        o85 o85Var = new o85(this, str, j, str2, bArr, qmcVar);
        E0(o85Var);
        return new kl4(o85Var, (byte) 25);
    }

    public final void l0() {
        S("requesting state");
        this.D = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getState(), new tc((byte) 0), new w75(this, (byte) 1));
    }

    public final void m0(qmc qmcVar, String str) {
        if (str == null) {
            qmcVar.a(null, null);
            return;
        }
        HashMap hashMap = this.Q;
        if (hashMap.containsKey(str)) {
            qmcVar.a((TL_wallet.walletUserAddress) hashMap.get(str), null);
            return;
        }
        TL_wallet.getUserAddresses getuseraddresses = new TL_wallet.getUserAddresses();
        getuseraddresses.addresses.add(str);
        ConnectionsManager.getInstance(this.a).sendRequestTyped(getuseraddresses, new tc((byte) 0), new p((Object) this, (Object) str, (Object) qmcVar, (byte) 12));
    }

    public final void n0(TLRPC.User user, qmc qmcVar) {
        if (user == null) {
            qmcVar.a(null, null);
            return;
        }
        Long valueOf = Long.valueOf(user.id);
        HashMap hashMap = this.P;
        if (hashMap.containsKey(valueOf)) {
            qmcVar.a((TL_wallet.walletUserAddress) hashMap.get(Long.valueOf(user.id)), null);
            return;
        }
        TL_wallet.getUserAddresses getuseraddresses = new TL_wallet.getUserAddresses();
        getuseraddresses.force = true;
        ArrayList<TLRPC.InputUser> arrayList = getuseraddresses.id;
        int i = this.a;
        arrayList.add(lj7.s1(i).q1(user));
        ConnectionsManager.getInstance(i).sendRequestTyped(getuseraddresses, new tc((byte) 0), new p((Object) this, (Object) qmcVar, (Object) user, (byte) 13));
    }

    public final void o0(xmc xmcVar, String str) {
        JSONObject jSONObject;
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.post = true;
        performapirequest.endpoint = "/api/v2/runGetMethod";
        JSONArray jSONArray = new JSONArray();
        boolean z = zw0.R0;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("address", str);
            jSONObject.put("method", "get_public_key");
            jSONObject.put("stack", jSONArray);
        } catch (Exception unused) {
            jSONObject = null;
        }
        performapirequest.payload = jSONObject.toString();
        int i = this.a;
        ConnectionsManager.getInstance(i).sendRequestTyped(performapirequest, new tc((byte) 0), new xg2(this, str, xmcVar), lj7.s1(i).u3, 0);
    }

    public final void p0() {
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final CharSequence q(long j, boolean z) {
        RoundingMode roundingMode;
        BigDecimal scale;
        int i;
        String g = this.h.g();
        TL_wallet.currencyRate j2 = this.h.j();
        if (j2 != null) {
            String str = j2.symbol;
            String str2 = j2.thousandsSeparator;
            String str3 = j2.decimalSeparator;
            boolean z2 = j2.symbolLeft;
            boolean z3 = j2.spaceBetween;
            boolean z4 = j2.dropZeros;
            int i2 = j2.exp;
            double d = j2.rate;
            if (d > 0.0d && !Double.isNaN(d) && !Double.isInfinite(d)) {
                double d2 = d * lj7.s1(this.a).n4.k.i;
                int max = Math.max(0, Math.min(i2, 20));
                BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(BigDecimal.valueOf(d2)).movePointLeft(9);
                if (!z || movePointLeft.signum() == 0) {
                    roundingMode = RoundingMode.HALF_UP;
                    scale = movePointLeft.setScale(max, roundingMode);
                    i = max;
                } else {
                    roundingMode = RoundingMode.HALF_UP;
                    BigDecimal round = movePointLeft.round(new MathContext(3, roundingMode));
                    scale = round.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : round.stripTrailingZeros();
                    i = Math.max(max, Math.min(20, Math.max(0, scale.scale())));
                }
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = !isEmpty;
                if (!isEmpty) {
                    decimalFormatSymbols.setGroupingSeparator(str2.charAt(0));
                }
                decimalFormatSymbols.setDecimalSeparator(TextUtils.isEmpty(str3) ? '.' : str3.charAt(0));
                DecimalFormat decimalFormat = new DecimalFormat("#,##0", decimalFormatSymbols);
                decimalFormat.setGroupingUsed(z5);
                if (z4) {
                    max = 0;
                }
                decimalFormat.setMinimumFractionDigits(max);
                decimalFormat.setMaximumFractionDigits(i);
                decimalFormat.setRoundingMode(roundingMode);
                boolean z6 = scale.signum() < 0;
                String format = decimalFormat.format(scale.abs());
                if (!TextUtils.isEmpty(str)) {
                    g = str;
                }
                String str4 = z3 ? " " : "";
                String p = z2 ? io4.p(g, str4, format) : io4.p(format, str4, g);
                if (z6) {
                    p = "-".concat(p);
                }
                int indexOf = p.indexOf(8387);
                if (indexOf < 0) {
                    return p;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p);
                spannableStringBuilder.setSpan(new dic(bm.q1("fonts/gram.ttf")), indexOf, indexOf + 1, 33);
                return spannableStringBuilder;
            }
        }
        return "";
    }

    public final void r0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, xmc xmcVar, xmc xmcVar2) {
        s0(user, str, j, str2, bArr, nftitem, str3, xmcVar, xmcVar2, null, null, null);
    }

    public final void s0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, xmc xmcVar, xmc xmcVar2, db5 db5Var, db5 db5Var2, w85 w85Var) {
        String y = y();
        S("send to " + str + ", amount " + j + ", when ready...");
        E0(new y75(this, str, xmcVar, nftitem, y, str2, bArr, j, w85Var, db5Var, user, str3, xmcVar2, db5Var2, (byte) 0));
    }

    public final void t0(w85 w85Var, xmc xmcVar, xmc xmcVar2, Runnable runnable) {
        db5 g0;
        try {
            db5 g02 = g0(w85Var);
            String str = ((cb5) g02.b.get(0)).a;
            w85 w85Var2 = w85Var.f;
            if (w85Var2 != null) {
                try {
                    g0 = g0(w85Var2);
                } catch (Exception e) {
                    n("sendPreparedMessage: invalid gasless message, sending the normal one", e);
                }
                s0(null, str, w85Var.b, null, null, null, null, xmcVar, new rd(this, xmcVar2, runnable, (byte) 20), g02, g0, w85Var);
            }
            g0 = null;
            s0(null, str, w85Var.b, null, null, null, null, xmcVar, new rd(this, xmcVar2, runnable, (byte) 20), g02, g0, w85Var);
        } catch (Exception e2) {
            n("sendPreparedMessage: invalid message", e2);
            xmcVar.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }

    public final void v0() {
        HashMap hashMap = this.u;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((c95) it.next()).c();
        }
        hashMap.clear();
    }

    public final void w0(ArrayList arrayList) {
        TL_stars.StarGift starGift;
        if (arrayList.isEmpty()) {
            return;
        }
        R();
        if (this.T.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList.get(i);
            if (wallettransaction != null && !wallettransaction.incoming && !TextUtils.isEmpty(wallettransaction.comment) && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerAddress) && (starGift = (TL_stars.StarGift) this.T.get(wallettransaction.comment)) != null) {
                TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                wallettransactionpeeronchaingift.action = new TL_wallet.walletOnchainGiftActionBuy();
                wallettransaction.peer = wallettransactionpeeronchaingift;
                wallettransaction.nft = f0(starGift);
                wallettransaction.amount = -Math.abs(wallettransaction.amount);
            }
        }
    }

    public final String y() {
        TL_wallet.WalletState walletState = this.e;
        if (walletState instanceof TL_wallet.TL_walletState) {
            return ((TL_wallet.TL_walletState) walletState).address;
        }
        return null;
    }

    public final r85 z(final String str, tv0 tv0Var) {
        HashMap hashMap = this.R;
        r85 r85Var = (r85) hashMap.get(str);
        int i = this.a;
        if (r85Var != null) {
            boolean z = r85Var.e;
            if (!z) {
                if (tv0Var != null) {
                    r85Var.f.add(tv0Var);
                }
                return null;
            }
            if (z && ConnectionsManager.getInstance(i).getCurrentTime() < r85Var.d + rv7.W4) {
                if (tv0Var != null) {
                    tv0Var.a(r85Var);
                }
                return r85Var;
            }
        }
        final r85 r85Var2 = new r85();
        r85Var2.b = -1L;
        ArrayList arrayList = new ArrayList();
        r85Var2.f = arrayList;
        r85Var2.a = str;
        r85Var2.d = ConnectionsManager.getInstance(i).getCurrentTime();
        if (tv0Var != null) {
            arrayList.add(tv0Var);
        }
        hashMap.put(str, r85Var2);
        final byte b = 0;
        final byte b2 = 1;
        Utilities.B(new oj4((Object) this, (Object) str, (Object) r85Var2, (byte) 9), new xmc(this) { // from class: z75
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // xmc
            public final void a(Object obj) {
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        performapirequest.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new wv0((Object) cVar, (Object) r85Var2, (Object) str2, (Object) runnable, (byte) 2), lj7.s1(i2).u3, 0);
                        break;
                    default:
                        c cVar2 = this.b;
                        r85 r85Var3 = r85Var2;
                        String str3 = str;
                        cVar2.o0(new tv0((Object) cVar2, (Object) r85Var3, (Object) str3, obj, (byte) 12), str3);
                        break;
                }
            }
        }, new xmc(this) { // from class: z75
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // xmc
            public final void a(Object obj) {
                switch (b2) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        performapirequest.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new wv0((Object) cVar, (Object) r85Var2, (Object) str2, (Object) runnable, (byte) 2), lj7.s1(i2).u3, 0);
                        break;
                    default:
                        c cVar2 = this.b;
                        r85 r85Var3 = r85Var2;
                        String str3 = str;
                        cVar2.o0(new tv0((Object) cVar2, (Object) r85Var3, (Object) str3, obj, (byte) 12), str3);
                        break;
                }
            }
        });
        return null;
    }
}
