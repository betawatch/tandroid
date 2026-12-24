// default package

import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_toncenter_performApiRequest;
import org.telegram.tlgen.TLMethod_wallet_getTransactionsByMsgHash;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class n95 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final i85 d;
    public final i85 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final l95 l;
    public final l95 m;
    public final l95 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [l95] */
    /* JADX WARN: Type inference failed for: r0v2, types: [l95] */
    /* JADX WARN: Type inference failed for: r0v3, types: [l95] */
    public n95(int i, String str, String str2, i85 i85Var, i85 i85Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: l95
            public final /* synthetic */ n95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final n95 n95Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = n95Var.a;
                        if (n95Var.f) {
                            StringBuilder m = nu9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(n95Var.b);
                            m.append(" no answer in 45000 ms");
                            zf4.b(m.toString());
                            n95Var.g++;
                            if (n95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(n95Var.i, true);
                                n95Var.i = -1;
                            }
                            n95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = n95Var.a;
                        if (n95Var.f && n95Var.k < 0) {
                            final int i4 = n95Var.j + 1;
                            n95Var.j = i4;
                            TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                            tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                            tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(n95Var.b) + "&include_actions=false";
                            n95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_toncenter_performApiRequest, new tc((byte) 0), new vpc() { // from class: m95
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    n95 n95Var2 = n95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (n95Var2.f && n95Var2.g == i5) {
                                                n95Var2.i = -1;
                                                bm.r(n95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(n95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(n95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                zf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    i85 i85Var3 = n95Var2.d;
                                                    c cVar = i85Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = i85Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        pk7.u1(i6).m4(wallettransactions.users, false);
                                                        pk7.u1(i6).f4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        n95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (n95Var2.f && n95Var2.g == i5) {
                                                    n95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = n95Var2.b;
                                            if (n95Var2.f && n95Var2.j == i5) {
                                                n95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = vu8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    zf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = n95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        zf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    l95 l95Var = n95Var2.m;
                                                    if (n95Var2.f) {
                                                        bm.r(l95Var);
                                                        bm.h3(l95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    n95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, pk7.u1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (n95Var.f) {
                            final int i5 = n95Var.g + 1;
                            n95Var.g = i5;
                            TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                            tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(n95Var.b);
                            bm.h3(n95Var.l, 45000L);
                            n95Var.i = ConnectionsManager.getInstance(n95Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new tc((byte) 0), new vpc() { // from class: m95
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    n95 n95Var2 = n95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (n95Var2.f && n95Var2.g == i52) {
                                                n95Var2.i = -1;
                                                bm.r(n95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(n95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(n95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                zf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    i85 i85Var3 = n95Var2.d;
                                                    c cVar = i85Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = i85Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        pk7.u1(i6).m4(wallettransactions.users, false);
                                                        pk7.u1(i6).f4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        n95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (n95Var2.f && n95Var2.g == i52) {
                                                    n95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = n95Var2.b;
                                            if (n95Var2.f && n95Var2.j == i52) {
                                                n95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = vu8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    zf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = n95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        zf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    l95 l95Var = n95Var2.m;
                                                    if (n95Var2.f) {
                                                        bm.r(l95Var);
                                                        bm.h3(l95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    n95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.m = new Runnable(this) { // from class: l95
            public final /* synthetic */ n95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final n95 n95Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = n95Var.a;
                        if (n95Var.f) {
                            StringBuilder m = nu9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(n95Var.b);
                            m.append(" no answer in 45000 ms");
                            zf4.b(m.toString());
                            n95Var.g++;
                            if (n95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(n95Var.i, true);
                                n95Var.i = -1;
                            }
                            n95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = n95Var.a;
                        if (n95Var.f && n95Var.k < 0) {
                            final int i4 = n95Var.j + 1;
                            n95Var.j = i4;
                            TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                            tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                            tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(n95Var.b) + "&include_actions=false";
                            n95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_toncenter_performApiRequest, new tc((byte) 0), new vpc() { // from class: m95
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    n95 n95Var2 = n95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (n95Var2.f && n95Var2.g == i52) {
                                                n95Var2.i = -1;
                                                bm.r(n95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(n95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(n95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                zf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    i85 i85Var3 = n95Var2.d;
                                                    c cVar = i85Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = i85Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        pk7.u1(i6).m4(wallettransactions.users, false);
                                                        pk7.u1(i6).f4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        n95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (n95Var2.f && n95Var2.g == i52) {
                                                    n95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = n95Var2.b;
                                            if (n95Var2.f && n95Var2.j == i52) {
                                                n95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = vu8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    zf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = n95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        zf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    l95 l95Var = n95Var2.m;
                                                    if (n95Var2.f) {
                                                        bm.r(l95Var);
                                                        bm.h3(l95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    n95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, pk7.u1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (n95Var.f) {
                            final int i5 = n95Var.g + 1;
                            n95Var.g = i5;
                            TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                            tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(n95Var.b);
                            bm.h3(n95Var.l, 45000L);
                            n95Var.i = ConnectionsManager.getInstance(n95Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new tc((byte) 0), new vpc() { // from class: m95
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    n95 n95Var2 = n95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (n95Var2.f && n95Var2.g == i52) {
                                                n95Var2.i = -1;
                                                bm.r(n95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(n95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(n95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                zf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    i85 i85Var3 = n95Var2.d;
                                                    c cVar = i85Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = i85Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        pk7.u1(i6).m4(wallettransactions.users, false);
                                                        pk7.u1(i6).f4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        n95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (n95Var2.f && n95Var2.g == i52) {
                                                    n95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = n95Var2.b;
                                            if (n95Var2.f && n95Var2.j == i52) {
                                                n95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = vu8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    zf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = n95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        zf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    l95 l95Var = n95Var2.m;
                                                    if (n95Var2.f) {
                                                        bm.r(l95Var);
                                                        bm.h3(l95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    n95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.n = new Runnable(this) { // from class: l95
            public final /* synthetic */ n95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final n95 n95Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = n95Var.a;
                        if (n95Var.f) {
                            StringBuilder m = nu9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(n95Var.b);
                            m.append(" no answer in 45000 ms");
                            zf4.b(m.toString());
                            n95Var.g++;
                            if (n95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(n95Var.i, true);
                                n95Var.i = -1;
                            }
                            n95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = n95Var.a;
                        if (n95Var.f && n95Var.k < 0) {
                            final int i4 = n95Var.j + 1;
                            n95Var.j = i4;
                            TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                            tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                            tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(n95Var.b) + "&include_actions=false";
                            n95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_toncenter_performApiRequest, new tc((byte) 0), new vpc() { // from class: m95
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    n95 n95Var2 = n95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (n95Var2.f && n95Var2.g == i52) {
                                                n95Var2.i = -1;
                                                bm.r(n95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(n95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(n95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                zf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    i85 i85Var3 = n95Var2.d;
                                                    c cVar = i85Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = i85Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        pk7.u1(i6).m4(wallettransactions.users, false);
                                                        pk7.u1(i6).f4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        n95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (n95Var2.f && n95Var2.g == i52) {
                                                    n95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = n95Var2.b;
                                            if (n95Var2.f && n95Var2.j == i52) {
                                                n95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = vu8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    zf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = n95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        zf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    l95 l95Var = n95Var2.m;
                                                    if (n95Var2.f) {
                                                        bm.r(l95Var);
                                                        bm.h3(l95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    n95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, pk7.u1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (n95Var.f) {
                            final int i5 = n95Var.g + 1;
                            n95Var.g = i5;
                            TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                            tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(n95Var.b);
                            bm.h3(n95Var.l, 45000L);
                            n95Var.i = ConnectionsManager.getInstance(n95Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new tc((byte) 0), new vpc() { // from class: m95
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    n95 n95Var2 = n95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (n95Var2.f && n95Var2.g == i52) {
                                                n95Var2.i = -1;
                                                bm.r(n95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(n95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(n95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                zf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    i85 i85Var3 = n95Var2.d;
                                                    c cVar = i85Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = i85Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        pk7.u1(i6).m4(wallettransactions.users, false);
                                                        pk7.u1(i6).f4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        n95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (n95Var2.f && n95Var2.g == i52) {
                                                    n95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = n95Var2.b;
                                            if (n95Var2.f && n95Var2.j == i52) {
                                                n95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = vu8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    zf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = n95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        zf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    l95 l95Var = n95Var2.m;
                                                    if (n95Var2.f) {
                                                        bm.r(l95Var);
                                                        bm.h3(l95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    n95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                        break;
                }
            }
        };
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i85Var;
        this.e = i85Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        e95 e95Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            zf4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
            return false;
        }
        JSONObject optJSONObject3 = optJSONObject2.optJSONObject("trace_info");
        String optString = optJSONObject3 == null ? "" : optJSONObject3.optString("trace_state");
        boolean z = !optJSONObject2.optBoolean("is_incomplete", true) && "complete".equals(optString) && (optJSONObject3 == null || optJSONObject3.optInt("pending_messages", 0) == 0);
        JSONObject optJSONObject4 = optJSONObject2.optJSONObject("transactions");
        JSONArray optJSONArray2 = optJSONObject2.optJSONArray("transactions_order");
        if (optJSONObject4 == null || optJSONArray2 == null) {
            jSONObject2 = null;
        } else {
            jSONObject2 = null;
            for (int i = 0; i < optJSONArray2.length() && jSONObject2 == null; i++) {
                JSONObject optJSONObject5 = optJSONObject4.optJSONObject(optJSONArray2.optString(i));
                if (optJSONObject5 != null && c.b(optJSONObject5.optString("account"), this.c)) {
                    jSONObject2 = optJSONObject5;
                }
            }
        }
        if (jSONObject2 == null) {
            StringBuilder p = vu8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            nu9.s(", no transaction of the wallet yet", p);
            return false;
        }
        JSONObject optJSONObject6 = jSONObject2.optJSONObject("description");
        if (optJSONObject6 == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONObject6.optJSONObject("compute_ph");
            jSONObject3 = optJSONObject6.optJSONObject("action");
        }
        boolean z2 = (optJSONObject6 == null || optJSONObject6.optBoolean("aborted", false) || (optJSONObject != null && !optJSONObject.optBoolean("success", true)) || (jSONObject3 != null && !jSONObject3.optBoolean("success", true))) ? false : true;
        JSONObject optJSONObject7 = jSONObject2.optJSONObject("in_msg");
        String optString2 = jSONObject2.optString("hash");
        String str2 = jSONObject2.optString("lt") + ":" + optString2;
        StringBuilder p2 = vu8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        vu8.A(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        zf4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        i85 i85Var = this.e;
        c cVar = i85Var.a;
        TL_wallet.walletTransaction wallettransaction = i85Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        j47.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (e95Var = cVar.o) != null) {
            e95Var.i(wallettransaction);
            cVar.o.d();
        }
        cVar.O();
        return true;
    }

    public final void b() {
        if (this.f) {
            int i = this.h;
            long j = o[i];
            if (i < 4) {
                this.h = i + 1;
            }
            bm.h3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        bm.r(this.n);
        bm.r(this.l);
        bm.r(this.m);
        int i = this.i;
        int i2 = this.a;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.i, true);
            this.i = -1;
        }
        if (this.k >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.k, true);
            this.k = -1;
        }
    }
}
