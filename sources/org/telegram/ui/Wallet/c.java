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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class c {
    public static volatile c[] U = new c[4];
    public static final long[] V = {1500, 2500, 4000, 6000, 10000, 15000, 20000};
    public static final LruCache W = new LruCache(TLObject.FLAG_12);
    public static DecimalFormat X;
    public String A;
    public int B;
    public final v45 C;
    public int F;
    public final v45 I;
    public final v45 J;
    public final ArrayList K;
    public final List L;
    public String M;
    public final v45 N;
    public final HashMap O;
    public final HashMap P;
    public final HashMap Q;
    public final HashMap R;
    public ArrayList S;
    public HashMap T;
    public final int a;
    public WalletEngine2 b;
    public p65 c;
    public String d;
    public ecd e;
    public c8d f;
    public final e85 g;
    public final y33 h;
    public Boolean i;
    public String j;
    public long k;
    public boolean l;
    public boolean m;
    public b n;
    public u55 o;
    public z65 t;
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

    /* JADX WARN: Type inference failed for: r0v8, types: [v45] */
    /* JADX WARN: Type inference failed for: r2v1, types: [v45] */
    /* JADX WARN: Type inference failed for: r2v2, types: [v45] */
    /* JADX WARN: Type inference failed for: r2v5, types: [v45] */
    public c(int i) {
        final byte b = 1;
        this.C = new Runnable(this) { // from class: v45
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                u55 u55Var;
                byte b2 = b;
                int i2 = 0;
                c cVar = this.b;
                switch (b2) {
                    case 0:
                        cVar.m0();
                        cVar.Z();
                        break;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (u55Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList = u55Var.b;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    if (cVar.S((bvd) obj)) {
                                        ArrayList arrayList2 = cVar.n.b;
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList2.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.S(wallettransaction.nft)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.D().d();
                        cVar.J().h();
                        cVar.O();
                        int i4 = cVar.B;
                        long[] jArr = c.V;
                        if (i4 < 7) {
                            v45 v45Var = cVar.C;
                            cVar.B = i4 + 1;
                            pm.i3(v45Var, jArr[i4]);
                            break;
                        }
                        break;
                    case 2:
                        z65 z65Var = cVar.t;
                        if (z65Var != null && z65Var.d) {
                            cVar.O();
                            break;
                        }
                        break;
                    default:
                        int i5 = cVar.a;
                        u55 u55Var2 = cVar.o;
                        if (u55Var2 != null) {
                            u55Var2.d();
                        }
                        nva.v(i5, false).M(yhf.h(i5).e());
                        break;
                }
            }
        };
        this.F = -1;
        final byte b2 = 0;
        final byte b3 = 2;
        this.I = new Runnable(this) { // from class: v45
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                u55 u55Var;
                byte b22 = b3;
                int i2 = 0;
                c cVar = this.b;
                switch (b22) {
                    case 0:
                        cVar.m0();
                        cVar.Z();
                        break;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (u55Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList = u55Var.b;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    if (cVar.S((bvd) obj)) {
                                        ArrayList arrayList2 = cVar.n.b;
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList2.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.S(wallettransaction.nft)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.D().d();
                        cVar.J().h();
                        cVar.O();
                        int i4 = cVar.B;
                        long[] jArr = c.V;
                        if (i4 < 7) {
                            v45 v45Var = cVar.C;
                            cVar.B = i4 + 1;
                            pm.i3(v45Var, jArr[i4]);
                            break;
                        }
                        break;
                    case 2:
                        z65 z65Var = cVar.t;
                        if (z65Var != null && z65Var.d) {
                            cVar.O();
                            break;
                        }
                        break;
                    default:
                        int i5 = cVar.a;
                        u55 u55Var2 = cVar.o;
                        if (u55Var2 != null) {
                            u55Var2.d();
                        }
                        nva.v(i5, false).M(yhf.h(i5).e());
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.J = new Runnable(this) { // from class: v45
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                u55 u55Var;
                byte b22 = b4;
                int i2 = 0;
                c cVar = this.b;
                switch (b22) {
                    case 0:
                        cVar.m0();
                        cVar.Z();
                        break;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (u55Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList = u55Var.b;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    if (cVar.S((bvd) obj)) {
                                        ArrayList arrayList2 = cVar.n.b;
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList2.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.S(wallettransaction.nft)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.D().d();
                        cVar.J().h();
                        cVar.O();
                        int i4 = cVar.B;
                        long[] jArr = c.V;
                        if (i4 < 7) {
                            v45 v45Var = cVar.C;
                            cVar.B = i4 + 1;
                            pm.i3(v45Var, jArr[i4]);
                            break;
                        }
                        break;
                    case 2:
                        z65 z65Var = cVar.t;
                        if (z65Var != null && z65Var.d) {
                            cVar.O();
                            break;
                        }
                        break;
                    default:
                        int i5 = cVar.a;
                        u55 u55Var2 = cVar.o;
                        if (u55Var2 != null) {
                            u55Var2.d();
                        }
                        nva.v(i5, false).M(yhf.h(i5).e());
                        break;
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        this.K = arrayList;
        this.L = DesugarCollections.unmodifiableList(arrayList);
        this.N = new Runnable(this) { // from class: v45
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                u55 u55Var;
                byte b22 = b2;
                int i2 = 0;
                c cVar = this.b;
                switch (b22) {
                    case 0:
                        cVar.m0();
                        cVar.Z();
                        break;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (u55Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList2 = u55Var.b;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList2.get(i3);
                                    i3++;
                                    if (cVar.S((bvd) obj)) {
                                        ArrayList arrayList22 = cVar.n.b;
                                        int size2 = arrayList22.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList22.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.S(wallettransaction.nft)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.D().d();
                        cVar.J().h();
                        cVar.O();
                        int i4 = cVar.B;
                        long[] jArr = c.V;
                        if (i4 < 7) {
                            v45 v45Var = cVar.C;
                            cVar.B = i4 + 1;
                            pm.i3(v45Var, jArr[i4]);
                            break;
                        }
                        break;
                    case 2:
                        z65 z65Var = cVar.t;
                        if (z65Var != null && z65Var.d) {
                            cVar.O();
                            break;
                        }
                        break;
                    default:
                        int i5 = cVar.a;
                        u55 u55Var2 = cVar.o;
                        if (u55Var2 != null) {
                            u55Var2.d();
                        }
                        nva.v(i5, false).M(yhf.h(i5).e());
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
            this.m = E().getSharedPreferences("gram_wallet", 0).getBoolean("passcode", true);
        } catch (Exception e) {
            p("failed to load prefs", e);
        }
        this.h = new y33(this);
        o0();
        n0();
        V("requesting has walt balance");
        this.F = ConnectionsManager.getInstance(this.a).sendRequestTyped(new j9e((byte) 12), new mc(b2), new w45(this, b2));
        this.g = new e85(this);
        v45 v45Var = this.N;
        Object obj = p65.g;
        synchronized (p65.class) {
            Iterator it = p65.j.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                Runnable runnable = (Runnable) weakReference.get();
                if (runnable == null) {
                    p65.j.remove(weakReference);
                } else if (runnable == v45Var) {
                    b2 = 1;
                }
            }
            if (v45Var != null && b2 == 0) {
                p65.j.add(new WeakReference(v45Var));
            }
        }
        m0();
    }

    public static boolean A0(TL_wallet.walletTransaction wallettransaction) {
        if (wallettransaction.pending) {
            return false;
        }
        return wallettransaction.nft != null || (wallettransaction.peer instanceof kcd);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:7|(5:9|(2:11|(1:16))|29|30|31)|32|33|34|35|(4:37|(1:39)|40|41)|31) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String B0(String str) {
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

    public static ArrayList C0(TL_wallet.walletTransaction wallettransaction) {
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

    public static boolean D0(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        if ((!TextUtils.isEmpty(wallettransaction.id) && TextUtils.equals(wallettransaction.id, wallettransaction2.id)) || t0(wallettransaction.tx_hash, wallettransaction2.tx_hash) || t0(wallettransaction.messageHash, wallettransaction2.messageHash)) {
            return true;
        }
        if (wallettransaction.incoming || wallettransaction2.incoming) {
            return false;
        }
        return t0(wallettransaction.gaslessMessageBodyHash, wallettransaction2.gaslessMessageBodyHash) || t0(wallettransaction.normalMessageBodyHash, wallettransaction2.normalMessageBodyHash);
    }

    public static Context E() {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        return (T == null || T.getContext() == null) ? org.telegram.messenger.a.b : T.getContext();
    }

    public static String E0(String str) {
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

    public static c F(int i) {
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

    public static f7d I(k8d k8dVar) {
        if (k8dVar == null) {
            return null;
        }
        e2d e2dVar = k8dVar.update;
        if (e2dVar instanceof f7d) {
            return (f7d) e2dVar;
        }
        ArrayList<e2d> arrayList = k8dVar.updates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            e2d e2dVar2 = arrayList.get(i);
            i++;
            e2d e2dVar3 = e2dVar2;
            if (e2dVar3 instanceof f7d) {
                return (f7d) e2dVar3;
            }
        }
        return null;
    }

    public static void N(IdentityHashMap identityHashMap, HashMap hashMap, int i, TL_wallet.walletTransaction wallettransaction, boolean z) {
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
        ArrayList C0 = C0(wallettransaction);
        int size = C0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = C0.get(i2);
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

    public static boolean P(String str) {
        return "WALLET_SEND_CANCELLED".equals(str) || "PASSCODE_FAILED".equalsIgnoreCase(str);
    }

    public static void T(cwc cwcVar, kxc kxcVar) {
        if (cwcVar == null || kxcVar == null || TLObject.hasFlag(kxcVar.flags, 65536) || !TLObject.hasFlag(cwcVar.flags, 65536)) {
            return;
        }
        kxcVar.flags |= 65536;
        kxcVar.craft_chance_permille = cwcVar.craft_chance_permille;
    }

    public static void V(String str) {
        xc4.b("[gram-wallet] ".concat(str));
    }

    public static boolean W(n57 n57Var, TL_wallet.walletTransaction wallettransaction) {
        if (n57Var != null && n57Var.k != null && wallettransaction != null && n57Var.c4()) {
            a9c a9cVar = n57Var.k;
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof rac) {
                rac racVar = (rac) b9cVar;
                long j = wallettransaction.random_id;
                if (j != 0 && a9cVar.random_id == j) {
                    return true;
                }
                if (wallettransaction.localMessageId != 0 && n57Var.j1() == wallettransaction.localMessageId) {
                    return true;
                }
                if (!TextUtils.isEmpty(wallettransaction.id) && TextUtils.equals(wallettransaction.id, racVar.transaction_id)) {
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
        String B0 = B0(str);
        if (B0 != null) {
            str2 = c + "x" + B0;
        } else {
            str2 = c + "r" + str;
        }
        arrayList.add(str2);
    }

    public static boolean b(String str, String str2) {
        String E0 = E0(str);
        return E0 != null && E0.equals(E0(str2));
    }

    public static byte[] h0(byte[] bArr) {
        byte[] bArr2 = new byte[215];
        Arrays.fill(bArr2, (byte) 32);
        try {
            boolean z = false;
            int i = 0;
            for (byte b : bArr) {
                if (z55.f(b)) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static hcd i(w8d w8dVar, String str, String str2) {
        icd icdVar;
        if (w8dVar != null) {
            pcd pcdVar = new pcd();
            pcdVar.user_id = w8dVar.id;
            icdVar = pcdVar;
        } else {
            icdVar = new icd();
        }
        icdVar.address = str;
        if (TextUtils.isEmpty(str2) || "null".equals(str2)) {
            str2 = null;
        }
        icdVar.domain = str2;
        return icdVar;
    }

    public static d85 j0(x55 x55Var) {
        JSONArray jSONArray = new JSONArray();
        List<x55> list = x55Var.g;
        if (list == null) {
            list = Collections.singletonList(x55Var);
        }
        for (x55 x55Var2 : list) {
            int i = x55Var2.e;
            byte[] bArr = x55Var2.d;
            String str = x55Var2.a;
            if (i != 3) {
                ld6.l("WALLET_UNSUPPORTED_SEND_MODE");
                return null;
            }
            if (str.indexOf(58) >= 0) {
                str = l0(str, bArr == null);
            }
            JSONObject put = new JSONObject().put("address", str).put("amount", Long.toString(x55Var2.b));
            byte[] bArr2 = x55Var2.c;
            if (bArr2 != null && bArr2.length > 0) {
                put.put("payload", Base64.encodeToString(bArr2, 2));
            }
            if (bArr != null && bArr.length > 0) {
                put.put("stateInit", Base64.encodeToString(bArr, 2));
            }
            jSONArray.put(put);
        }
        return new d85(new JSONObject().put("messages", jSONArray));
    }

    public static d85 k(ird irdVar) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        int indexOf = irdVar.nft_address.indexOf(58);
        String str = irdVar.nft_address;
        if (indexOf >= 0) {
            str = l0(str, true);
        }
        return new d85(jSONObject.put("messages", jSONArray.put(jSONObject2.put("address", str).put("amount", Long.toString(irdVar.amount)).put("payload", Base64.encodeToString(irdVar.payload, 2)))));
    }

    public static String l0(String str, boolean z) {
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

    public static void o(String str) {
        xc4.d("[gram-wallet] ".concat(str));
    }

    public static void p(String str, Throwable th) {
        xc4.e("[gram-wallet] ".concat(str), th);
    }

    public static void q(ArrayList arrayList) {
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
                        hcd hcdVar = wallettransaction.peer;
                        if ((hcdVar instanceof kcd) && !(wallettransaction2.peer instanceof kcd)) {
                            wallettransaction2.peer = hcdVar;
                        }
                        wallettransaction = wallettransaction2;
                        i2 = i3;
                    }
                    i2++;
                }
            }
        }
    }

    public static SpannableStringBuilder r(String str, CharSequence charSequence, int i) {
        String replace = charSequence.toString().replace((char) 8211, '-');
        String M0 = md6.M0(i, null);
        if (replace.indexOf(46) < 0) {
            try {
                long parseLong = Long.parseLong(replace);
                M0 = md6.J0((int) ((parseLong < -2147483647L || parseLong > 2147483647L) ? Math.abs(parseLong % 100) + 100 : Math.abs(parseLong)), str);
            } catch (NumberFormatException unused) {
            }
        }
        return pm.L2(M0, charSequence, "%1$s");
    }

    public static SpannableStringBuilder t(long j, boolean z) {
        return r("GramCapital", u(j, z), 2131749178);
    }

    public static boolean t0(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
            String B0 = B0(str);
            if (B0 != null && B0.equals(B0(str2))) {
                return true;
            }
        }
        return false;
    }

    public static String u(long j, boolean z) {
        if ((j > -10000000 && j < 10000000) || z) {
            return oxa.S0(j);
        }
        DecimalFormat decimalFormat = X;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
            X = decimalFormat;
        }
        return decimalFormat.format(j / 1.0E9d);
    }

    public static String v(long j, boolean z) {
        int i;
        boolean z2 = j <= -1000000000 || j >= 1000000000;
        if (!z) {
            i = z2 ? 2 : 3;
        } else {
            if (z2) {
                return u(j, true);
            }
            i = 4;
        }
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(i, RoundingMode.DOWN);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static SpannableStringBuilder w(String str, float f) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int indexOf = str.indexOf(46);
        if (indexOf >= 0 && (i = indexOf + 1) < str.length()) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(f), i, str.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder x(long j) {
        return y(j, false);
    }

    public static byte[][] x0(byte[] bArr, SecureRandom secureRandom) {
        if (bArr.length != 215) {
            ld6.l("INVALID_MNEMONIC_BACKUP_SIZE");
            return null;
        }
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 3, 215);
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

    public static SpannableStringBuilder y(long j, boolean z) {
        return z(u(j, z));
    }

    public static SpannableStringBuilder z(String str) {
        return r("Grams", str, 2131749149);
    }

    public final String A() {
        ecd ecdVar = this.e;
        if (ecdVar instanceof fcd) {
            return ((fcd) ecdVar).address;
        }
        return null;
    }

    public final s55 B(final String str, mv0 mv0Var) {
        HashMap hashMap = this.R;
        s55 s55Var = (s55) hashMap.get(str);
        int i = this.a;
        if (s55Var != null) {
            boolean z = s55Var.e;
            if (!z) {
                if (mv0Var != null) {
                    s55Var.f.add(mv0Var);
                }
                return null;
            }
            if (z && ConnectionsManager.getInstance(i).getCurrentTime() < s55Var.d + jq7.W4) {
                if (mv0Var != null) {
                    mv0Var.a(s55Var);
                }
                return s55Var;
            }
        }
        final s55 s55Var2 = new s55();
        s55Var2.b = -1L;
        ArrayList arrayList = new ArrayList();
        s55Var2.f = arrayList;
        s55Var2.a = str;
        s55Var2.d = ConnectionsManager.getInstance(i).getCurrentTime();
        if (mv0Var != null) {
            arrayList.add(mv0Var);
        }
        hashMap.put(str, s55Var2);
        final byte b = 0;
        final byte b2 = 1;
        Utilities.C(new pf4((Object) this, (Object) str, (Object) s55Var2, (byte) 13), new xjf(this) { // from class: z45
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // xjf
            public final void a(Object obj) {
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        jne jneVar = new jne();
                        jneVar.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        jneVar.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(jneVar, new mc((byte) 0), new pv0((Object) cVar, (Object) s55Var2, (Object) str2, (Object) runnable, (byte) 2), rd7.w1(i2).x3, 0);
                        break;
                    default:
                        c cVar2 = this.b;
                        s55 s55Var3 = s55Var2;
                        String str3 = str;
                        cVar2.r0(new mv0((Object) cVar2, (Object) s55Var3, (Object) str3, obj, (byte) 12), str3);
                        break;
                }
            }
        }, new xjf(this) { // from class: z45
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // xjf
            public final void a(Object obj) {
                switch (b2) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        jne jneVar = new jne();
                        jneVar.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        jneVar.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(jneVar, new mc((byte) 0), new pv0((Object) cVar, (Object) s55Var2, (Object) str2, (Object) runnable, (byte) 2), rd7.w1(i2).x3, 0);
                        break;
                    default:
                        c cVar2 = this.b;
                        s55 s55Var3 = s55Var2;
                        String str3 = str;
                        cVar2.r0(new mv0((Object) cVar2, (Object) s55Var3, (Object) str3, obj, (byte) 12), str3);
                        break;
                }
            }
        });
        return null;
    }

    public final long C() {
        ecd ecdVar = this.e;
        if (ecdVar instanceof fcd) {
            return ((fcd) ecdVar).balance;
        }
        return 0L;
    }

    public final u55 D() {
        u55 u55Var = this.o;
        if (u55Var != null) {
            return u55Var;
        }
        u55 u55Var2 = new u55(this);
        this.o = u55Var2;
        return u55Var2;
    }

    public final void F0(s55 s55Var) {
        if (s55Var != null) {
            ArrayList arrayList = this.K;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y55 y55Var = (y55) obj;
                if (TextUtils.equals(y55Var.a, s55Var.a)) {
                    y55Var.c = s55Var.b;
                    y55Var.d = !s55Var.e;
                    byte[] bArr = s55Var.c;
                    y55Var.e = (bArr == null || bArr.length <= 0 || y55Var.f.f(bArr)) ? false : true;
                }
            }
        }
    }

    public final byte[] G() {
        ecd ecdVar = this.e;
        if (ecdVar instanceof fcd) {
            return ((fcd) ecdVar).public_key;
        }
        return null;
    }

    public final void G0(ecd ecdVar) {
        boolean z;
        b bVar;
        if (ecdVar != null) {
            if (ecdVar instanceof fcd) {
                ecd ecdVar2 = this.e;
                if (!(ecdVar2 instanceof fcd) || ((fcd) ecdVar2).balance != ((fcd) ecdVar).balance) {
                    z = true;
                    this.e = ecdVar;
                    b0();
                    Z();
                    s0();
                    if (z || (bVar = this.n) == null) {
                    }
                    bVar.h();
                    return;
                }
            }
            z = false;
            this.e = ecdVar;
            b0();
            Z();
            s0();
            if (z) {
            }
        }
    }

    public final void H(boolean z, boolean z2, boolean z3, qjf qjfVar) {
        V("getSecretPhrase: whenReady...");
        H0(new gu2(this, qjfVar, z3, z, z2, (byte) 2));
    }

    public final void H0(Runnable runnable) {
        if (R()) {
            runnable.run();
        } else {
            this.x.add(new WeakReference(runnable));
        }
    }

    public final b J() {
        b bVar = this.n;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.n = bVar2;
        return bVar2;
    }

    public final boolean K() {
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

    public final boolean L() {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
            if (wallettransaction.pending && (wallettransaction.peer instanceof mcd)) {
                return true;
            }
        }
        return false;
    }

    public final void M(boolean z, boolean z2, z55 z55Var, xjf xjfVar) {
        try {
            if (!WalletEngine2.isTgWalletSecretPhrase(z55Var)) {
                xjfVar.a("WRONG_CONTRACT");
                return;
            }
        } catch (Exception unused) {
        }
        try {
            byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(z55Var);
            byte[] secretPhraseToAnchorPublicKey = WalletEngine2.secretPhraseToAnchorPublicKey(z55Var);
            z55 b = z55Var.b();
            V("import wallet: requesting proof challenge");
            n6i.a(this.a, null, new pv0((Object) this, (Object) b, (Object) xjfVar, (Object) secretPhraseToAnchorPublicKey, (byte) 3), null, null, new qv1(this, xjfVar, secretPhraseToPublicKey, b, (byte) 1), z, z2, new s24(new c55(b, (byte) 0), (a55) null));
        } catch (Exception unused2) {
            xjfVar.a("INVALID_PHRASE");
        }
    }

    public final void O() {
        b bVar = this.n;
        if (bVar != null) {
            bVar.h();
        }
        if (this.D >= 0) {
            return;
        }
        o0();
    }

    public final boolean Q() {
        c8d c8dVar = this.f;
        return c8dVar != null && c8dVar.available && c8dVar.left > 0 && !TextUtils.isEmpty(c8dVar.relayer_address);
    }

    public final boolean R() {
        return (!(this.e instanceof fcd) || this.b == null || this.c == null) ? false : true;
    }

    public final boolean S(bvd bvdVar) {
        if (bvdVar == null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.z)) {
            return b(bvdVar.address, this.z);
        }
        cwc cwcVar = bvdVar.gift;
        return (cwcVar instanceof kxc) && TextUtils.equals(((kxc) cwcVar).slug, this.A);
    }

    public final void U() {
        if (this.T == null) {
            this.S = new ArrayList();
            this.T = new HashMap();
            try {
                JSONArray jSONArray = new JSONArray(E().getSharedPreferences("gram_wallet_topups" + this.a, 0).getString("list", "[]"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    SerializedData serializedData = new SerializedData(Base64.decode(jSONObject.getString("gift"), 2));
                    cwc a = cwc.a(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    if (a != null) {
                        String string = jSONObject.getString("comment");
                        this.S.add(string);
                        this.T.put(string, a);
                    }
                }
            } catch (Exception e) {
                p("failed to load top-ups", e);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0008, code lost:
    
        r4 = r4.c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        p65 p65Var;
        boolean z;
        if (!(this.e instanceof fcd) || p65Var == null) {
            return false;
        }
        p65Var.getClass();
        synchronized (p65.g) {
            try {
                z = p65Var.s().b;
            } catch (Exception e) {
                p65Var.m(e);
                z = true;
            }
        }
        return z;
    }

    public final boolean Y() {
        return this.m && !yda.q.isEmpty();
    }

    public final void Z() {
        jq7.f(this.a).k(jq7.i4, this);
    }

    public final void a0(JSONObject jSONObject) {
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
        bvd bvdVar;
        String str10;
        ArrayList arrayList2;
        boolean z2;
        int i3;
        String str11;
        HashSet hashSet2;
        JSONObject optJSONObject;
        JSONObject jSONObject2 = jSONObject;
        z65 z65Var = this.t;
        if (z65Var == null || !TextUtils.equals(z65Var.b, A())) {
            return;
        }
        String optString2 = jSONObject2.optString(TeXSymbolParser.TYPE_ATTR);
        String str12 = "finality";
        String optString3 = jSONObject2.optString("finality");
        V("streaming " + optString2 + ", finality: " + optString3);
        if ("account_state_change".equals(optString2) && "finalized".equals(optString3) && (this.e instanceof fcd) && (optJSONObject = jSONObject2.optJSONObject("state")) != null) {
            try {
                long parseLong = Long.parseLong(optJSONObject.getString("balance"));
                if (parseLong >= 0 && ((fcd) this.e).balance != parseLong) {
                    V("streaming updates balance to " + parseLong);
                    this.k = System.currentTimeMillis();
                    this.l = true;
                    ((fcd) this.e).balance = parseLong;
                    b0();
                    Z();
                    b bVar = this.n;
                    if (bVar != null) {
                        bVar.h();
                    }
                }
            } catch (Exception unused) {
                o("Invalid streaming balance");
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
                        if (t0((String) hashMap3.get(str14), optString5)) {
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
                                if (wallettransaction5.incoming || !(wallettransaction5.peer instanceof mcd)) {
                                    i6 = i7;
                                    size3 = i8;
                                } else {
                                    hashSet2 = hashSet3;
                                    if (t0(wallettransaction5.gaslessMessageBodyHash, f.gaslessMessageBodyHash) || t0(wallettransaction5.normalMessageBodyHash, f.normalMessageBodyHash)) {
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
                                        boolean t0 = t0(wallettransaction2.gaslessMessageBodyHash, f2.gaslessMessageBodyHash);
                                        z = z4;
                                        boolean t02 = t0(wallettransaction2.normalMessageBodyHash, f2.normalMessageBodyHash);
                                        if (wallettransaction2.incoming || !(t0 || t02)) {
                                            i10 = i11;
                                            size4 = i12;
                                            str12 = str8;
                                            z4 = z;
                                        } else {
                                            f2.gasless = t0;
                                            if (f2.nft == null && (bvdVar = wallettransaction2.nft) != null) {
                                                hcd hcdVar = wallettransaction2.peer;
                                                if (!(hcdVar instanceof mcd)) {
                                                    f2.nft = bvdVar;
                                                    f2.peer = hcdVar;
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
                                            d65 d65Var = (d65) cVar2.u.remove(wallettransaction2);
                                            if (d65Var != null) {
                                                d65Var.c();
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
                                        if (D0(wallettransaction10, f2)) {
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
                                        bvd bvdVar2 = f2.nft;
                                        if (bvdVar2 != null) {
                                            wallettransaction9.nft = bvdVar2;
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
                                            if (wallettransaction11.incoming == f2.incoming && ((!TextUtils.isEmpty(wallettransaction11.id) && TextUtils.equals(wallettransaction11.id, f2.id)) || t0(wallettransaction11.tx_hash, f2.tx_hash) || t0(wallettransaction11.messageHash, f2.messageHash))) {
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
                                    StringBuilder l = b50.l("stream inserted ", k);
                                    String str17 = wallettransaction14.id;
                                    if (str17 == null || TextUtils.equals(str17, k)) {
                                        str10 = "";
                                    } else {
                                        str10 = " as " + wallettransaction14.id;
                                    }
                                    l.append(str10);
                                    V(l.toString());
                                    hcd hcdVar2 = wallettransaction14.peer;
                                    if (hcdVar2 instanceof icd) {
                                        arrayList = arrayList8;
                                        String str18 = hcdVar2.address;
                                        String str19 = hcdVar2.domain;
                                        hashMap = hashMap3;
                                        cVar = cVar2;
                                        cVar.q0(new pv0((Object) bVar2, wallettransaction14.id, (Object) str18, (Object) str19, (byte) 7), str18);
                                    } else {
                                        arrayList = arrayList8;
                                        hashMap = hashMap3;
                                        cVar = cVar2;
                                    }
                                    if (wallettransaction13 == null && A0(wallettransaction14)) {
                                        v45 v45Var = cVar.J;
                                        pm.r(v45Var);
                                        pm.i3(v45Var, 300L);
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
        v45 v45Var2 = this.I;
        pm.r(v45Var2);
        pm.i3(v45Var2, 250L);
    }

    public final void b0() {
        byte[] bArr;
        String str;
        ecd ecdVar = this.e;
        if (ecdVar instanceof fcd) {
            fcd fcdVar = (fcd) ecdVar;
            str = fcdVar.address;
            bArr = fcdVar.public_key;
        } else {
            bArr = null;
            str = null;
        }
        p65 p65Var = this.c;
        if (p65Var != null && !TextUtils.equals(p65Var.c, str)) {
            if (str == null) {
                V("received empty state, leaving wallet storage of " + this.c.c);
            } else {
                StringBuilder p = qm8.p("received new state of ", str, ", leaving wallet storage of ");
                p.append(this.c.c);
                V(p.toString());
            }
            this.c = null;
        }
        if (!TextUtils.isEmpty(str) && this.c == null) {
            V("setting up wallet storage of " + str);
            this.c = new p65(this.a, org.telegram.messenger.a.b, str);
            V("storage public keys = " + this.c.n().length);
        }
        u55 u55Var = this.o;
        if (u55Var != null && !TextUtils.equals(u55Var.e, str)) {
            u55Var.e = str;
            u55Var.b();
        }
        if (this.b != null && !TextUtils.equals(this.d, str)) {
            this.b.close();
            this.b = null;
            this.d = null;
        }
        if (!TextUtils.isEmpty(str) && bArr != null && (this.b == null || !TextUtils.equals(this.d, str))) {
            if (this.b != null) {
                V("closing wallet-engine of " + this.d);
                this.b.close();
                this.b = null;
            }
            V("creating wallet-engine for " + str);
            try {
                int i = this.a;
                this.d = str;
                this.b = new WalletEngine2(i, str, bArr);
            } catch (Exception e) {
                p("failed to create engine!", e);
                this.d = null;
            }
        }
        int i2 = 0;
        if ((this.e instanceof fcd) && this.b != null) {
            ArrayList arrayList = this.x;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Runnable runnable = (Runnable) ((WeakReference) obj).get();
                if (runnable != null) {
                    pm.h3(runnable);
                }
            }
            this.x.clear();
        }
        if ((this.e instanceof fcd) && this.b != null && this.f != null) {
            ArrayList arrayList2 = this.y;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                Runnable runnable2 = (Runnable) ((WeakReference) obj2).get();
                if (runnable2 != null) {
                    pm.h3(runnable2);
                }
            }
            this.y.clear();
        }
        if (!TextUtils.equals(this.M, str)) {
            m0();
        }
        g0();
    }

    public final void c(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        u55 u55Var;
        hcd hcdVar = wallettransaction.peer;
        boolean z = false;
        boolean z2 = (hcdVar instanceof mcd) && !(wallettransaction2.peer instanceof mcd);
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
        if ((hcdVar instanceof kcd) && !(wallettransaction2.peer instanceof kcd)) {
            z = true;
        }
        if (!z2) {
            hcd hcdVar2 = wallettransaction2.peer;
            if (hcdVar2 != null && hcdVar != null && b(hcdVar.address, hcdVar2.address)) {
                if (TextUtils.isEmpty(hcdVar2.domain) || "null".equals(hcdVar2.domain)) {
                    hcdVar2.domain = hcdVar.domain;
                }
                if ((hcdVar2 instanceof icd) && (hcdVar instanceof pcd)) {
                    hcdVar.domain = hcdVar2.domain;
                    wallettransaction.peer = hcdVar;
                }
            }
            hcdVar = hcdVar2;
            wallettransaction.peer = hcdVar;
        }
        wallettransaction.comment = wallettransaction2.comment;
        wallettransaction.tx_hash = wallettransaction2.tx_hash;
        bvd bvdVar = wallettransaction2.nft;
        if (bvdVar != null) {
            wallettransaction.nft = bvdVar;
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
        h(wallettransaction, !wallettransaction2.failed, wallettransaction2.tx_hash);
        if (wallettransaction.nft == null || (u55Var = this.o) == null) {
            return;
        }
        u55Var.i(wallettransaction);
        this.o.d();
    }

    public final void c0(f7d f7dVar) {
        String str = f7dVar.msg_hash;
        if (TextUtils.isEmpty(str) || B0(str) == null) {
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
            String str3 = f7dVar.msg_hash;
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && t0(str2, str3)) {
                d(wallettransaction, f7dVar);
                return;
            }
        }
        TL_wallet.walletTransaction wallettransaction2 = f7dVar.transaction;
        if (wallettransaction2 != null) {
            wallettransaction2.messageHash = f7dVar.msg_hash;
            wallettransaction2.gasless = f7dVar.gasless;
            wallettransaction2.pending = false;
            arrayList.add(0, wallettransaction2);
            J().l();
            J().j();
        }
    }

    public final void d(TL_wallet.walletTransaction wallettransaction, f7d f7dVar) {
        wallettransaction.messageHash = f7dVar.msg_hash;
        wallettransaction.gasless = f7dVar.gasless;
        TL_wallet.walletTransaction wallettransaction2 = f7dVar.transaction;
        if (wallettransaction2 != null) {
            c(wallettransaction, wallettransaction2);
        } else {
            g0();
        }
    }

    public final void d0(c8d c8dVar) {
        this.f = c8dVar;
        b0();
        Z();
    }

    public final boolean e() {
        ecd ecdVar = this.e;
        if (!(ecdVar instanceof fcd)) {
            return false;
        }
        fcd fcdVar = (fcd) ecdVar;
        if (fcdVar.backup_enabled) {
            return true;
        }
        p65 p65Var = this.c;
        return p65Var != null && p65Var.f(fcdVar.public_key);
    }

    public final void e0(d8d d8dVar) {
        G0(d8dVar.state);
    }

    public final boolean f() {
        p65 p65Var;
        ecd ecdVar = this.e;
        if (!(ecdVar instanceof fcd)) {
            return false;
        }
        fcd fcdVar = (fcd) ecdVar;
        return !fcdVar.backup_enabled && ((p65Var = this.c) == null || !p65Var.f(fcdVar.public_key));
    }

    public final void f0() {
        y0();
        this.p.clear();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z55 z55Var = ((a) obj).b;
            if (z55Var != null) {
                z55Var.close();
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
        g0();
        this.f = null;
        n0();
    }

    public final bvd g(kxc kxcVar) {
        if (kxcVar == null || TextUtils.isEmpty(kxcVar.gift_address)) {
            return null;
        }
        ArrayList arrayList = D().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bvd bvdVar = (bvd) obj;
            if (b(bvdVar.address, kxcVar.gift_address)) {
                return bvdVar;
            }
        }
        bvd bvdVar2 = new bvd();
        bvdVar2.address = kxcVar.gift_address;
        bvdVar2.owner_address = A();
        bvdVar2.index = "";
        bvdVar2.name = kxcVar.title + " #" + kxcVar.num;
        bvdVar2.gift = kxcVar;
        return bvdVar2;
    }

    public final void g0() {
        if (!TextUtils.equals(this.v, A())) {
            y0();
            this.v = A();
        }
        if (!R() || TextUtils.isEmpty(A())) {
            y0();
        } else {
            HashMap hashMap = this.u;
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!wallettransaction.pending || !TextUtils.equals(((d65) hashMap.get(wallettransaction)).b, wallettransaction.messageHash)) {
                    ((d65) hashMap.remove(wallettransaction)).c();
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
                    String A = A();
                    d65 d65Var = new d65(this.a, str, A, new x45(this, wallettransaction2), new x45(this, wallettransaction2));
                    hashMap.put(wallettransaction2, d65Var);
                    if (!d65Var.f && !TextUtils.isEmpty(str)) {
                        d65Var.f = true;
                        d65Var.h = 0;
                        d65Var.b();
                        if (!TextUtils.isEmpty(A)) {
                            pm.i3(d65Var.m, 8000L);
                        }
                    }
                }
            }
        }
        boolean z = (!R() || TextUtils.isEmpty(A()) || this.H.isEmpty()) ? false : true;
        z65 z65Var = this.t;
        boolean z2 = z65Var != null && z65Var.d;
        if (z2 == z && (!z2 || z65Var == null || TextUtils.equals(z65Var.b, A()))) {
            return;
        }
        z65 z65Var2 = this.t;
        if (!z) {
            if (z65Var2 != null) {
                z65Var2.h();
            }
            pm.r(this.I);
            return;
        }
        if (z65Var2 != null && !TextUtils.equals(z65Var2.b, A())) {
            this.t.h();
            this.t = null;
        }
        z65 z65Var3 = this.t;
        if (z65Var3 == null) {
            z65Var3 = new z65(this.a, A(), this);
            this.t = z65Var3;
        }
        boolean z3 = z65Var3.d;
        if (z3) {
            return;
        }
        String str2 = z65Var3.b;
        if (z3 || TextUtils.isEmpty(str2)) {
            z65Var3.d("start ignored: running=" + z65Var3.d + ", emptyAddress=" + TextUtils.isEmpty(str2));
            return;
        }
        z65Var3.d("starting; address=" + str2);
        z65Var3.d = true;
        z65Var3.j = 0;
        z65Var3.e();
    }

    public final void h(TL_wallet.walletTransaction wallettransaction, boolean z, String str) {
        a aVar;
        if (wallettransaction.pending) {
            b J = J();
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
                        z55 z55Var = aVar.b;
                        if (z55Var != null) {
                            z55Var.close();
                        }
                    }
                    arrayList.remove(aVar);
                }
            }
            xjf xjfVar = (xjf) this.q.remove(wallettransaction);
            if (xjfVar != null) {
                xjfVar.a(Boolean.valueOf(z));
            }
            V("completed pending transaction: msg_hash=" + wallettransaction.messageHash + ", body_hash=" + wallettransaction.gaslessMessageBodyHash + ", transaction_id=" + wallettransaction.id + ", tx_hash=" + wallettransaction.tx_hash + ", success=" + z);
            J.l();
            J.j();
            g0();
        }
    }

    public final bvd i0(cwc cwcVar) {
        if (!(cwcVar instanceof kxc)) {
            return null;
        }
        kxc kxcVar = (kxc) cwcVar;
        ArrayList arrayList = D().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bvd bvdVar = (bvd) obj;
            if ((bvdVar.gift instanceof kxc) && b(bvdVar.address, kxcVar.gift_address)) {
                return bvdVar;
            }
        }
        bvd bvdVar2 = new bvd();
        String str = kxcVar.gift_address;
        if (str == null) {
            str = "";
        }
        bvdVar2.address = str;
        bvdVar2.owner_address = "";
        bvdVar2.index = "";
        bvdVar2.name = kxcVar.title + " #" + kxcVar.num;
        bvdVar2.gift = kxcVar;
        return bvdVar2;
    }

    public final void j(w8d w8dVar, bvd bvdVar, ird irdVar, xjf xjfVar, xjf xjfVar2) {
        try {
            int indexOf = irdVar.nft_address.indexOf(58);
            String str = irdVar.nft_address;
            if (indexOf >= 0) {
                str = l0(str, true);
            }
            v0(w8dVar, str, 0L, null, null, bvdVar, null, xjfVar, xjfVar2 == null ? null : new aw1(this, xjfVar2, (byte) 29), k(irdVar), null, null);
        } catch (Exception e) {
            p("depositNFT: invalid payload", e);
            xjfVar.a(e.getMessage() == null ? "NULL_ERROR" : e.getMessage());
        }
    }

    public final void k0(z55 z55Var, boolean z, qjf qjfVar) {
        z55 b = z55Var.b();
        V("requesting proof challenge");
        ConnectionsManager.getInstance(this.a).sendRequestTyped(new j9e((byte) 14), new mc((byte) 0), new k55(this, b, qjfVar, z, (byte) 0));
    }

    public final Runnable l(ird irdVar, qjf qjfVar) {
        try {
            boolean[] zArr = new boolean[1];
            H0(new e55(this, zArr, qjfVar, k(irdVar), (byte) 1));
            return new tm1(zArr, (byte) 4);
        } catch (Exception e) {
            p("emulateDepositNFT: invalid payload", e);
            pm.h3(new d55(qjfVar, e, (byte) 1));
            return new ud((byte) 10);
        }
    }

    public final Runnable m(x55 x55Var, qjf qjfVar) {
        try {
            boolean[] zArr = new boolean[1];
            H0(new e55(this, zArr, qjfVar, j0(x55Var), (byte) 0));
            return new tm1(zArr, (byte) 3);
        } catch (Exception e) {
            p("emulatePreparedMessage: invalid message", e);
            pm.h3(new d55(qjfVar, e, (byte) 0));
            return new ud((byte) 10);
        }
    }

    public final void m0() {
        int i;
        this.M = A();
        ArrayList o = p65.o(org.telegram.messenger.a.b, yhf.h(this.a).e());
        o.remove(this.M);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            y55 y55Var = (y55) obj;
            hashMap.put(y55Var.a, y55Var);
        }
        this.K.clear();
        int size2 = o.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = o.get(i3);
            i3++;
            String str = (String) obj2;
            y55 y55Var2 = (y55) hashMap.get(str);
            if (y55Var2 == null) {
                y55Var2 = new y55(new p65(this.a, org.telegram.messenger.a.b, str));
            }
            p65 p65Var = y55Var2.f;
            synchronized (p65.g) {
                try {
                    i = p65Var.s().a;
                } catch (Exception e) {
                    p65Var.m(e);
                    i = 0;
                }
            }
            y55Var2.b = i;
            this.K.add(y55Var2);
            B(str, null);
            F0((s55) this.R.get(str));
        }
        Collections.sort(this.K, new mz2((byte) 25));
    }

    public final sh4 n(String str, long j, String str2, byte[] bArr, qjf qjfVar) {
        p55 p55Var = new p55(this, str, j, str2, bArr, qjfVar);
        H0(p55Var);
        return new sh4(p55Var, (byte) 29);
    }

    public final void n0() {
        V("requesting gasless info");
        this.E = ConnectionsManager.getInstance(this.a).sendRequestTyped(new j9e((byte) 13), new mc((byte) 0), new w45(this, (byte) 2));
    }

    public final void o0() {
        V("requesting state");
        this.D = ConnectionsManager.getInstance(this.a).sendRequestTyped(new j9e((byte) 16), new mc((byte) 0), new w45(this, (byte) 1));
    }

    public final void p0(w8d w8dVar, qjf qjfVar) {
        if (w8dVar == null) {
            qjfVar.a(null, null);
            return;
        }
        Long valueOf = Long.valueOf(w8dVar.id);
        HashMap hashMap = this.P;
        if (hashMap.containsKey(valueOf)) {
            qjfVar.a((qcd) hashMap.get(Long.valueOf(w8dVar.id)), null);
            return;
        }
        hoe hoeVar = new hoe();
        hoeVar.force = true;
        ArrayList<g6c> arrayList = hoeVar.id;
        int i = this.a;
        arrayList.add(rd7.w1(i).u1(w8dVar));
        ConnectionsManager.getInstance(i).sendRequestTyped(hoeVar, new mc((byte) 0), new p((Object) this, (Object) qjfVar, (Object) w8dVar, (byte) 13));
    }

    public final void q0(qjf qjfVar, String str) {
        if (str == null) {
            qjfVar.a(null, null);
            return;
        }
        HashMap hashMap = this.Q;
        if (hashMap.containsKey(str)) {
            qjfVar.a((qcd) hashMap.get(str), null);
            return;
        }
        hoe hoeVar = new hoe();
        hoeVar.addresses.add(str);
        ConnectionsManager.getInstance(this.a).sendRequestTyped(hoeVar, new mc((byte) 0), new p((Object) this, (Object) str, (Object) qjfVar, (byte) 12));
    }

    public final void r0(xjf xjfVar, String str) {
        JSONObject jSONObject;
        jne jneVar = new jne();
        jneVar.post = true;
        jneVar.endpoint = "/api/v2/runGetMethod";
        JSONArray jSONArray = new JSONArray();
        boolean z = sw0.U0;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("address", str);
            jSONObject.put("method", "get_public_key");
            jSONObject.put("stack", jSONArray);
        } catch (Exception unused) {
            jSONObject = null;
        }
        jneVar.payload = jSONObject.toString();
        int i = this.a;
        ConnectionsManager.getInstance(i).sendRequestTyped(jneVar, new mc((byte) 0), new de2(this, str, xjfVar), rd7.w1(i).x3, 0);
    }

    public final CharSequence s(long j, boolean z) {
        RoundingMode roundingMode;
        BigDecimal scale;
        int i;
        String g = this.h.g();
        upb j2 = this.h.j();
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
                double d2 = d * rd7.w1(this.a).r4.k.i;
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
                String s = z2 ? vd4.s(g, str4, format) : vd4.s(format, str4, g);
                if (z6) {
                    s = "-".concat(s);
                }
                int indexOf = s.indexOf(8387);
                if (indexOf < 0) {
                    return s;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s);
                spannableStringBuilder.setSpan(new wef(pm.r1("fonts/gram.ttf")), indexOf, indexOf + 1, 33);
                return spannableStringBuilder;
            }
        }
        return "";
    }

    public final void s0() {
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

    public final void u0(w8d w8dVar, String str, long j, String str2, byte[] bArr, bvd bvdVar, String str3, xjf xjfVar, xjf xjfVar2) {
        v0(w8dVar, str, j, str2, bArr, bvdVar, str3, xjfVar, xjfVar2, null, null, null);
    }

    public final void v0(w8d w8dVar, String str, long j, String str2, byte[] bArr, bvd bvdVar, String str3, xjf xjfVar, xjf xjfVar2, d85 d85Var, d85 d85Var2, x55 x55Var) {
        String A = A();
        V("send to " + str + ", amount " + j + ", when ready...");
        H0(new y45(this, str, xjfVar, bvdVar, A, str2, bArr, j, x55Var, d85Var, w8dVar, str3, xjfVar2, d85Var2, (byte) 0));
    }

    public final void w0(x55 x55Var, xjf xjfVar, xjf xjfVar2, Runnable runnable) {
        d85 j0;
        try {
            d85 j02 = j0(x55Var);
            String str = ((c85) j02.b.get(0)).a;
            x55 x55Var2 = x55Var.f;
            if (x55Var2 != null) {
                try {
                    j0 = j0(x55Var2);
                } catch (Exception e) {
                    p("sendPreparedMessage: invalid gasless message, sending the normal one", e);
                }
                v0(null, str, x55Var.b, null, null, null, null, xjfVar, new ec7(this, xjfVar2, runnable, (byte) 22), j02, j0, x55Var);
            }
            j0 = null;
            v0(null, str, x55Var.b, null, null, null, null, xjfVar, new ec7(this, xjfVar2, runnable, (byte) 22), j02, j0, x55Var);
        } catch (Exception e2) {
            p("sendPreparedMessage: invalid message", e2);
            xjfVar.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }

    public final void y0() {
        HashMap hashMap = this.u;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((d65) it.next()).c();
        }
        hashMap.clear();
    }

    public final void z0(ArrayList arrayList) {
        cwc cwcVar;
        if (arrayList.isEmpty()) {
            return;
        }
        U();
        if (this.T.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList.get(i);
            if (wallettransaction != null && !wallettransaction.incoming && !TextUtils.isEmpty(wallettransaction.comment) && (wallettransaction.peer instanceof icd) && (cwcVar = (cwc) this.T.get(wallettransaction.comment)) != null) {
                kcd kcdVar = new kcd();
                kcdVar.action = new ubd();
                wallettransaction.peer = kcdVar;
                wallettransaction.nft = i0(cwcVar);
                wallettransaction.amount = -Math.abs(wallettransaction.amount);
            }
        }
    }
}
