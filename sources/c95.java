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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class c95 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final x75 d;
    public final x75 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final a95 l;
    public final a95 m;
    public final a95 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [a95] */
    /* JADX WARN: Type inference failed for: r0v2, types: [a95] */
    /* JADX WARN: Type inference failed for: r0v3, types: [a95] */
    public c95(int i, String str, String str2, x75 x75Var, x75 x75Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: a95
            public final /* synthetic */ c95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final c95 c95Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = c95Var.a;
                        if (c95Var.f) {
                            StringBuilder l = ps9.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(c95Var.b);
                            l.append(" no answer in 45000 ms");
                            bg4.b(l.toString());
                            c95Var.g++;
                            if (c95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(c95Var.i, true);
                                c95Var.i = -1;
                            }
                            c95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = c95Var.a;
                        if (c95Var.f && c95Var.k < 0) {
                            final int i4 = c95Var.j + 1;
                            c95Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(c95Var.b) + "&include_actions=false";
                            c95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new tc(b3), new qmc() { // from class: b95
                                @Override // qmc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    c95 c95Var2 = c95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (c95Var2.f && c95Var2.g == i5) {
                                                c95Var2.i = -1;
                                                bm.r(c95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(c95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(c95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                bg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    x75 x75Var3 = c95Var2.d;
                                                    c cVar = x75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        lj7.s1(i6).k4(wallettransactions.users, false);
                                                        lj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        c95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (c95Var2.f && c95Var2.g == i5) {
                                                    c95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = c95Var2.b;
                                            if (c95Var2.f && c95Var2.j == i5) {
                                                c95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = ct8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    bg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = c95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        bg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    a95 a95Var = c95Var2.m;
                                                    if (c95Var2.f) {
                                                        bm.r(a95Var);
                                                        bm.g3(a95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    c95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, lj7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (c95Var.f) {
                            final int i5 = c95Var.g + 1;
                            c95Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(c95Var.b);
                            bm.g3(c95Var.l, 45000L);
                            c95Var.i = ConnectionsManager.getInstance(c95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc(b3), new qmc() { // from class: b95
                                @Override // qmc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    c95 c95Var2 = c95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (c95Var2.f && c95Var2.g == i52) {
                                                c95Var2.i = -1;
                                                bm.r(c95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(c95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(c95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                bg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    x75 x75Var3 = c95Var2.d;
                                                    c cVar = x75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        lj7.s1(i6).k4(wallettransactions.users, false);
                                                        lj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        c95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (c95Var2.f && c95Var2.g == i52) {
                                                    c95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = c95Var2.b;
                                            if (c95Var2.f && c95Var2.j == i52) {
                                                c95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = ct8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    bg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = c95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        bg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    a95 a95Var = c95Var2.m;
                                                    if (c95Var2.f) {
                                                        bm.r(a95Var);
                                                        bm.g3(a95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    c95Var2.c();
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
        this.m = new Runnable(this) { // from class: a95
            public final /* synthetic */ c95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final c95 c95Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = c95Var.a;
                        if (c95Var.f) {
                            StringBuilder l = ps9.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(c95Var.b);
                            l.append(" no answer in 45000 ms");
                            bg4.b(l.toString());
                            c95Var.g++;
                            if (c95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(c95Var.i, true);
                                c95Var.i = -1;
                            }
                            c95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = c95Var.a;
                        if (c95Var.f && c95Var.k < 0) {
                            final int i4 = c95Var.j + 1;
                            c95Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(c95Var.b) + "&include_actions=false";
                            c95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new tc(b3), new qmc() { // from class: b95
                                @Override // qmc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    c95 c95Var2 = c95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (c95Var2.f && c95Var2.g == i52) {
                                                c95Var2.i = -1;
                                                bm.r(c95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(c95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(c95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                bg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    x75 x75Var3 = c95Var2.d;
                                                    c cVar = x75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        lj7.s1(i6).k4(wallettransactions.users, false);
                                                        lj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        c95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (c95Var2.f && c95Var2.g == i52) {
                                                    c95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = c95Var2.b;
                                            if (c95Var2.f && c95Var2.j == i52) {
                                                c95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = ct8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    bg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = c95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        bg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    a95 a95Var = c95Var2.m;
                                                    if (c95Var2.f) {
                                                        bm.r(a95Var);
                                                        bm.g3(a95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    c95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, lj7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (c95Var.f) {
                            final int i5 = c95Var.g + 1;
                            c95Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(c95Var.b);
                            bm.g3(c95Var.l, 45000L);
                            c95Var.i = ConnectionsManager.getInstance(c95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc(b3), new qmc() { // from class: b95
                                @Override // qmc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    c95 c95Var2 = c95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (c95Var2.f && c95Var2.g == i52) {
                                                c95Var2.i = -1;
                                                bm.r(c95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(c95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(c95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                bg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    x75 x75Var3 = c95Var2.d;
                                                    c cVar = x75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        lj7.s1(i6).k4(wallettransactions.users, false);
                                                        lj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        c95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (c95Var2.f && c95Var2.g == i52) {
                                                    c95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = c95Var2.b;
                                            if (c95Var2.f && c95Var2.j == i52) {
                                                c95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = ct8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    bg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = c95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        bg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    a95 a95Var = c95Var2.m;
                                                    if (c95Var2.f) {
                                                        bm.r(a95Var);
                                                        bm.g3(a95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    c95Var2.c();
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
        this.n = new Runnable(this) { // from class: a95
            public final /* synthetic */ c95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final c95 c95Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = c95Var.a;
                        if (c95Var.f) {
                            StringBuilder l = ps9.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(c95Var.b);
                            l.append(" no answer in 45000 ms");
                            bg4.b(l.toString());
                            c95Var.g++;
                            if (c95Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(c95Var.i, true);
                                c95Var.i = -1;
                            }
                            c95Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = c95Var.a;
                        if (c95Var.f && c95Var.k < 0) {
                            final int i4 = c95Var.j + 1;
                            c95Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(c95Var.b) + "&include_actions=false";
                            c95Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new tc(b32), new qmc() { // from class: b95
                                @Override // qmc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    c95 c95Var2 = c95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (c95Var2.f && c95Var2.g == i52) {
                                                c95Var2.i = -1;
                                                bm.r(c95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(c95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(c95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                bg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    x75 x75Var3 = c95Var2.d;
                                                    c cVar = x75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        lj7.s1(i6).k4(wallettransactions.users, false);
                                                        lj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        c95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (c95Var2.f && c95Var2.g == i52) {
                                                    c95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = c95Var2.b;
                                            if (c95Var2.f && c95Var2.j == i52) {
                                                c95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = ct8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    bg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = c95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        bg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    a95 a95Var = c95Var2.m;
                                                    if (c95Var2.f) {
                                                        bm.r(a95Var);
                                                        bm.g3(a95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    c95Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, lj7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (c95Var.f) {
                            final int i5 = c95Var.g + 1;
                            c95Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(c95Var.b);
                            bm.g3(c95Var.l, 45000L);
                            c95Var.i = ConnectionsManager.getInstance(c95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc(b32), new qmc() { // from class: b95
                                @Override // qmc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    c95 c95Var2 = c95Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (c95Var2.f && c95Var2.g == i52) {
                                                c95Var2.i = -1;
                                                bm.r(c95Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(c95Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(c95Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                bg4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    x75 x75Var3 = c95Var2.d;
                                                    c cVar = x75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        lj7.s1(i6).k4(wallettransactions.users, false);
                                                        lj7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        c95Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (c95Var2.f && c95Var2.g == i52) {
                                                    c95Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = c95Var2.b;
                                            if (c95Var2.f && c95Var2.j == i52) {
                                                c95Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = ct8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    bg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = c95Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        bg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    a95 a95Var = c95Var2.m;
                                                    if (c95Var2.f) {
                                                        bm.r(a95Var);
                                                        bm.g3(a95Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    c95Var2.c();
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
        this.d = x75Var;
        this.e = x75Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        t85 t85Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            bg4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = ct8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            ps9.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = ct8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        ct8.A(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        bg4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        x75 x75Var = this.e;
        c cVar = x75Var.a;
        TL_wallet.walletTransaction wallettransaction = x75Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        d37.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (t85Var = cVar.o) != null) {
            t85Var.h(wallettransaction);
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
