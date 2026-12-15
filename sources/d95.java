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
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class d95 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final y75 d;
    public final y75 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final b95 l;
    public final b95 m;
    public final b95 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [b95] */
    /* JADX WARN: Type inference failed for: r0v2, types: [b95] */
    /* JADX WARN: Type inference failed for: r0v3, types: [b95] */
    public d95(int i, String str, String str2, y75 y75Var, y75 y75Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: b95
            public final /* synthetic */ d95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final d95 d95Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = d95Var.a;
                        if (d95Var.f) {
                            StringBuilder l = qs9.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(d95Var.b);
                            l.append(" no answer in 45000 ms");
                            cg4.b(l.toString());
                            d95Var.g++;
                            if (d95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d95Var.i, true);
                                d95Var.i = -1;
                            }
                            d95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d95Var.a;
                        if (d95Var.f && d95Var.k < 0) {
                            final int i4 = d95Var.j + 1;
                            d95Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(d95Var.b) + "&include_actions=false";
                            d95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new tc(b3), new smc() { // from class: c95
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    d95 d95Var2 = d95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d95Var2.f && d95Var2.g == i5) {
                                                d95Var2.i = -1;
                                                bm.r(d95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                cg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    y75 y75Var3 = d95Var2.d;
                                                    c cVar = y75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = y75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        mj7.s1(i6).k4(wallettransactions.users, false);
                                                        mj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        d95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d95Var2.f && d95Var2.g == i5) {
                                                    d95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d95Var2.b;
                                            if (d95Var2.f && d95Var2.j == i5) {
                                                d95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    cg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b95 b95Var = d95Var2.m;
                                                    if (d95Var2.f) {
                                                        bm.r(b95Var);
                                                        bm.g3(b95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, mj7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d95Var.f) {
                            final int i5 = d95Var.g + 1;
                            d95Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(d95Var.b);
                            bm.g3(d95Var.l, 45000L);
                            d95Var.i = ConnectionsManager.getInstance(d95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc(b3), new smc() { // from class: c95
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    d95 d95Var2 = d95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d95Var2.f && d95Var2.g == i52) {
                                                d95Var2.i = -1;
                                                bm.r(d95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                cg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    y75 y75Var3 = d95Var2.d;
                                                    c cVar = y75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = y75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        mj7.s1(i6).k4(wallettransactions.users, false);
                                                        mj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        d95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d95Var2.f && d95Var2.g == i52) {
                                                    d95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d95Var2.b;
                                            if (d95Var2.f && d95Var2.j == i52) {
                                                d95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    cg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b95 b95Var = d95Var2.m;
                                                    if (d95Var2.f) {
                                                        bm.r(b95Var);
                                                        bm.g3(b95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d95Var2.c();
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
        this.m = new Runnable(this) { // from class: b95
            public final /* synthetic */ d95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final d95 d95Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = d95Var.a;
                        if (d95Var.f) {
                            StringBuilder l = qs9.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(d95Var.b);
                            l.append(" no answer in 45000 ms");
                            cg4.b(l.toString());
                            d95Var.g++;
                            if (d95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d95Var.i, true);
                                d95Var.i = -1;
                            }
                            d95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d95Var.a;
                        if (d95Var.f && d95Var.k < 0) {
                            final int i4 = d95Var.j + 1;
                            d95Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(d95Var.b) + "&include_actions=false";
                            d95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new tc(b3), new smc() { // from class: c95
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    d95 d95Var2 = d95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d95Var2.f && d95Var2.g == i52) {
                                                d95Var2.i = -1;
                                                bm.r(d95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                cg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    y75 y75Var3 = d95Var2.d;
                                                    c cVar = y75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = y75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        mj7.s1(i6).k4(wallettransactions.users, false);
                                                        mj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        d95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d95Var2.f && d95Var2.g == i52) {
                                                    d95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d95Var2.b;
                                            if (d95Var2.f && d95Var2.j == i52) {
                                                d95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    cg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b95 b95Var = d95Var2.m;
                                                    if (d95Var2.f) {
                                                        bm.r(b95Var);
                                                        bm.g3(b95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, mj7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d95Var.f) {
                            final int i5 = d95Var.g + 1;
                            d95Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(d95Var.b);
                            bm.g3(d95Var.l, 45000L);
                            d95Var.i = ConnectionsManager.getInstance(d95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc(b3), new smc() { // from class: c95
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    d95 d95Var2 = d95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d95Var2.f && d95Var2.g == i52) {
                                                d95Var2.i = -1;
                                                bm.r(d95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                cg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    y75 y75Var3 = d95Var2.d;
                                                    c cVar = y75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = y75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        mj7.s1(i6).k4(wallettransactions.users, false);
                                                        mj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        d95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d95Var2.f && d95Var2.g == i52) {
                                                    d95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d95Var2.b;
                                            if (d95Var2.f && d95Var2.j == i52) {
                                                d95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    cg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b95 b95Var = d95Var2.m;
                                                    if (d95Var2.f) {
                                                        bm.r(b95Var);
                                                        bm.g3(b95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d95Var2.c();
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
        this.n = new Runnable(this) { // from class: b95
            public final /* synthetic */ d95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final d95 d95Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = d95Var.a;
                        if (d95Var.f) {
                            StringBuilder l = qs9.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(d95Var.b);
                            l.append(" no answer in 45000 ms");
                            cg4.b(l.toString());
                            d95Var.g++;
                            if (d95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d95Var.i, true);
                                d95Var.i = -1;
                            }
                            d95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d95Var.a;
                        if (d95Var.f && d95Var.k < 0) {
                            final int i4 = d95Var.j + 1;
                            d95Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(d95Var.b) + "&include_actions=false";
                            d95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new tc(b32), new smc() { // from class: c95
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    d95 d95Var2 = d95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d95Var2.f && d95Var2.g == i52) {
                                                d95Var2.i = -1;
                                                bm.r(d95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                cg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    y75 y75Var3 = d95Var2.d;
                                                    c cVar = y75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = y75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        mj7.s1(i6).k4(wallettransactions.users, false);
                                                        mj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        d95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d95Var2.f && d95Var2.g == i52) {
                                                    d95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d95Var2.b;
                                            if (d95Var2.f && d95Var2.j == i52) {
                                                d95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    cg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b95 b95Var = d95Var2.m;
                                                    if (d95Var2.f) {
                                                        bm.r(b95Var);
                                                        bm.g3(b95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, mj7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d95Var.f) {
                            final int i5 = d95Var.g + 1;
                            d95Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(d95Var.b);
                            bm.g3(d95Var.l, 45000L);
                            d95Var.i = ConnectionsManager.getInstance(d95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc(b32), new smc() { // from class: c95
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    d95 d95Var2 = d95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d95Var2.f && d95Var2.g == i52) {
                                                d95Var2.i = -1;
                                                bm.r(d95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                cg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    y75 y75Var3 = d95Var2.d;
                                                    c cVar = y75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = y75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        mj7.s1(i6).k4(wallettransactions.users, false);
                                                        mj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        d95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d95Var2.f && d95Var2.g == i52) {
                                                    d95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d95Var2.b;
                                            if (d95Var2.f && d95Var2.j == i52) {
                                                d95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    cg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b95 b95Var = d95Var2.m;
                                                    if (d95Var2.f) {
                                                        bm.r(b95Var);
                                                        bm.g3(b95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d95Var2.c();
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
        this.d = y75Var;
        this.e = y75Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        u85 u85Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            cg4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            qs9.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = dt8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        dt8.A(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        cg4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        y75 y75Var = this.e;
        c cVar = y75Var.a;
        TL_wallet.walletTransaction wallettransaction = y75Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        e37.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (u85Var = cVar.o) != null) {
            u85Var.h(wallettransaction);
            cVar.o.d();
        }
        cVar.M();
        return true;
    }

    public final void b() {
        if (this.f) {
            int i = this.h;
            long j = o[i];
            if (i < 4) {
                this.h = i + 1;
            }
            bm.g3(this.n, j);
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
