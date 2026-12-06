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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class f75 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final b65 d;
    public final b65 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final d75 l;
    public final d75 m;
    public final d75 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [d75] */
    /* JADX WARN: Type inference failed for: r0v2, types: [d75] */
    /* JADX WARN: Type inference failed for: r0v3, types: [d75] */
    public f75(int i, String str, String str2, b65 b65Var, b65 b65Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: d75
            public final /* synthetic */ f75 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final f75 f75Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = f75Var.a;
                        if (f75Var.f) {
                            StringBuilder m = to9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(f75Var.b);
                            m.append(" no answer in 45000 ms");
                            if4.b(m.toString());
                            f75Var.g++;
                            if (f75Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(f75Var.i, true);
                                f75Var.i = -1;
                            }
                            f75Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = f75Var.a;
                        if (f75Var.f && f75Var.k < 0) {
                            final int i4 = f75Var.j + 1;
                            f75Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(f75Var.b) + "&include_actions=false";
                            f75Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new sc(b3), new fkc() { // from class: e75
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    f75 f75Var2 = f75Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (f75Var2.f && f75Var2.g == i5) {
                                                f75Var2.i = -1;
                                                ul.r(f75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(f75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(f75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                if4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    b65 b65Var3 = f75Var2.d;
                                                    c cVar = b65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = b65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        qh7.s1(i6).k4(wallettransactions.users, false);
                                                        qh7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        f75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (f75Var2.f && f75Var2.g == i5) {
                                                    f75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = f75Var2.b;
                                            if (f75Var2.f && f75Var2.j == i5) {
                                                f75Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = er8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    if4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = f75Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        if4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    d75 d75Var = f75Var2.m;
                                                    if (f75Var2.f) {
                                                        ul.r(d75Var);
                                                        ul.f3(d75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    f75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, qh7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (f75Var.f) {
                            final int i5 = f75Var.g + 1;
                            f75Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(f75Var.b);
                            ul.f3(f75Var.l, 45000L);
                            f75Var.i = ConnectionsManager.getInstance(f75Var.a).sendRequestTyped(gettransactionsbymsghash, new sc(b3), new fkc() { // from class: e75
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    f75 f75Var2 = f75Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (f75Var2.f && f75Var2.g == i52) {
                                                f75Var2.i = -1;
                                                ul.r(f75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(f75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(f75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                if4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    b65 b65Var3 = f75Var2.d;
                                                    c cVar = b65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = b65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        qh7.s1(i6).k4(wallettransactions.users, false);
                                                        qh7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        f75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (f75Var2.f && f75Var2.g == i52) {
                                                    f75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = f75Var2.b;
                                            if (f75Var2.f && f75Var2.j == i52) {
                                                f75Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = er8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    if4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = f75Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        if4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    d75 d75Var = f75Var2.m;
                                                    if (f75Var2.f) {
                                                        ul.r(d75Var);
                                                        ul.f3(d75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    f75Var2.c();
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
        this.m = new Runnable(this) { // from class: d75
            public final /* synthetic */ f75 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final f75 f75Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = f75Var.a;
                        if (f75Var.f) {
                            StringBuilder m = to9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(f75Var.b);
                            m.append(" no answer in 45000 ms");
                            if4.b(m.toString());
                            f75Var.g++;
                            if (f75Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(f75Var.i, true);
                                f75Var.i = -1;
                            }
                            f75Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = f75Var.a;
                        if (f75Var.f && f75Var.k < 0) {
                            final int i4 = f75Var.j + 1;
                            f75Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(f75Var.b) + "&include_actions=false";
                            f75Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new sc(b3), new fkc() { // from class: e75
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    f75 f75Var2 = f75Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (f75Var2.f && f75Var2.g == i52) {
                                                f75Var2.i = -1;
                                                ul.r(f75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(f75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(f75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                if4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    b65 b65Var3 = f75Var2.d;
                                                    c cVar = b65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = b65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        qh7.s1(i6).k4(wallettransactions.users, false);
                                                        qh7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        f75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (f75Var2.f && f75Var2.g == i52) {
                                                    f75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = f75Var2.b;
                                            if (f75Var2.f && f75Var2.j == i52) {
                                                f75Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = er8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    if4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = f75Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        if4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    d75 d75Var = f75Var2.m;
                                                    if (f75Var2.f) {
                                                        ul.r(d75Var);
                                                        ul.f3(d75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    f75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, qh7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (f75Var.f) {
                            final int i5 = f75Var.g + 1;
                            f75Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(f75Var.b);
                            ul.f3(f75Var.l, 45000L);
                            f75Var.i = ConnectionsManager.getInstance(f75Var.a).sendRequestTyped(gettransactionsbymsghash, new sc(b3), new fkc() { // from class: e75
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    f75 f75Var2 = f75Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (f75Var2.f && f75Var2.g == i52) {
                                                f75Var2.i = -1;
                                                ul.r(f75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(f75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(f75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                if4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    b65 b65Var3 = f75Var2.d;
                                                    c cVar = b65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = b65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        qh7.s1(i6).k4(wallettransactions.users, false);
                                                        qh7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        f75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (f75Var2.f && f75Var2.g == i52) {
                                                    f75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = f75Var2.b;
                                            if (f75Var2.f && f75Var2.j == i52) {
                                                f75Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = er8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    if4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = f75Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        if4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    d75 d75Var = f75Var2.m;
                                                    if (f75Var2.f) {
                                                        ul.r(d75Var);
                                                        ul.f3(d75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    f75Var2.c();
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
        this.n = new Runnable(this) { // from class: d75
            public final /* synthetic */ f75 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final f75 f75Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = f75Var.a;
                        if (f75Var.f) {
                            StringBuilder m = to9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(f75Var.b);
                            m.append(" no answer in 45000 ms");
                            if4.b(m.toString());
                            f75Var.g++;
                            if (f75Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(f75Var.i, true);
                                f75Var.i = -1;
                            }
                            f75Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = f75Var.a;
                        if (f75Var.f && f75Var.k < 0) {
                            final int i4 = f75Var.j + 1;
                            f75Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(f75Var.b) + "&include_actions=false";
                            f75Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new sc(b32), new fkc() { // from class: e75
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    f75 f75Var2 = f75Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (f75Var2.f && f75Var2.g == i52) {
                                                f75Var2.i = -1;
                                                ul.r(f75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(f75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(f75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                if4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    b65 b65Var3 = f75Var2.d;
                                                    c cVar = b65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = b65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        qh7.s1(i6).k4(wallettransactions.users, false);
                                                        qh7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        f75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (f75Var2.f && f75Var2.g == i52) {
                                                    f75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = f75Var2.b;
                                            if (f75Var2.f && f75Var2.j == i52) {
                                                f75Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = er8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    if4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = f75Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        if4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    d75 d75Var = f75Var2.m;
                                                    if (f75Var2.f) {
                                                        ul.r(d75Var);
                                                        ul.f3(d75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    f75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, qh7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (f75Var.f) {
                            final int i5 = f75Var.g + 1;
                            f75Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(f75Var.b);
                            ul.f3(f75Var.l, 45000L);
                            f75Var.i = ConnectionsManager.getInstance(f75Var.a).sendRequestTyped(gettransactionsbymsghash, new sc(b32), new fkc() { // from class: e75
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    f75 f75Var2 = f75Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (f75Var2.f && f75Var2.g == i52) {
                                                f75Var2.i = -1;
                                                ul.r(f75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(f75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(f75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                if4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    b65 b65Var3 = f75Var2.d;
                                                    c cVar = b65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = b65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        qh7.s1(i6).k4(wallettransactions.users, false);
                                                        qh7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        f75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (f75Var2.f && f75Var2.g == i52) {
                                                    f75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = f75Var2.b;
                                            if (f75Var2.f && f75Var2.j == i52) {
                                                f75Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = er8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    if4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = f75Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        if4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    d75 d75Var = f75Var2.m;
                                                    if (f75Var2.f) {
                                                        ul.r(d75Var);
                                                        ul.f3(d75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    f75Var2.c();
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
        this.d = b65Var;
        this.e = b65Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        w65 w65Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            if4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = er8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            to9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = er8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        er8.z(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        if4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        b65 b65Var = this.e;
        c cVar = b65Var.a;
        TL_wallet.walletTransaction wallettransaction = b65Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        ez6.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (w65Var = cVar.o) != null) {
            w65Var.h(wallettransaction);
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
            ul.f3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        ul.r(this.n);
        ul.r(this.l);
        ul.r(this.m);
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
