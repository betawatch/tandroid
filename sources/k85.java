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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class k85 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final f75 d;
    public final f75 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final i85 l;
    public final i85 m;
    public final i85 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [i85] */
    /* JADX WARN: Type inference failed for: r0v2, types: [i85] */
    /* JADX WARN: Type inference failed for: r0v3, types: [i85] */
    public k85(int i, String str, String str2, f75 f75Var, f75 f75Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: i85
            public final /* synthetic */ k85 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final k85 k85Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = k85Var.a;
                        if (k85Var.f) {
                            StringBuilder m = gp9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(k85Var.b);
                            m.append(" no answer in 45000 ms");
                            lf4.b(m.toString());
                            k85Var.g++;
                            if (k85Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(k85Var.i, true);
                                k85Var.i = -1;
                            }
                            k85Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = k85Var.a;
                        if (k85Var.f && k85Var.k < 0) {
                            final int i4 = k85Var.j + 1;
                            k85Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(k85Var.b) + "&include_actions=false";
                            k85Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new sc(b3), new qkc() { // from class: j85
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    k85 k85Var2 = k85Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (k85Var2.f && k85Var2.g == i5) {
                                                k85Var2.i = -1;
                                                am.r(k85Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(k85Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(k85Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    f75 f75Var3 = k85Var2.d;
                                                    c cVar = f75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = f75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        li7.s1(i6).k4(wallettransactions.users, false);
                                                        li7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        k85Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (k85Var2.f && k85Var2.g == i5) {
                                                    k85Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = k85Var2.b;
                                            if (k85Var2.f && k85Var2.j == i5) {
                                                k85Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = zr8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = k85Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        lf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    i85 i85Var = k85Var2.m;
                                                    if (k85Var2.f) {
                                                        am.r(i85Var);
                                                        am.g3(i85Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    k85Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, li7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (k85Var.f) {
                            final int i5 = k85Var.g + 1;
                            k85Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(k85Var.b);
                            am.g3(k85Var.l, 45000L);
                            k85Var.i = ConnectionsManager.getInstance(k85Var.a).sendRequestTyped(gettransactionsbymsghash, new sc(b3), new qkc() { // from class: j85
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    k85 k85Var2 = k85Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (k85Var2.f && k85Var2.g == i52) {
                                                k85Var2.i = -1;
                                                am.r(k85Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(k85Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(k85Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    f75 f75Var3 = k85Var2.d;
                                                    c cVar = f75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = f75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        li7.s1(i6).k4(wallettransactions.users, false);
                                                        li7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        k85Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (k85Var2.f && k85Var2.g == i52) {
                                                    k85Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = k85Var2.b;
                                            if (k85Var2.f && k85Var2.j == i52) {
                                                k85Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = zr8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = k85Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        lf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    i85 i85Var = k85Var2.m;
                                                    if (k85Var2.f) {
                                                        am.r(i85Var);
                                                        am.g3(i85Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    k85Var2.c();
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
        this.m = new Runnable(this) { // from class: i85
            public final /* synthetic */ k85 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final k85 k85Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = k85Var.a;
                        if (k85Var.f) {
                            StringBuilder m = gp9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(k85Var.b);
                            m.append(" no answer in 45000 ms");
                            lf4.b(m.toString());
                            k85Var.g++;
                            if (k85Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(k85Var.i, true);
                                k85Var.i = -1;
                            }
                            k85Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = k85Var.a;
                        if (k85Var.f && k85Var.k < 0) {
                            final int i4 = k85Var.j + 1;
                            k85Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(k85Var.b) + "&include_actions=false";
                            k85Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new sc(b3), new qkc() { // from class: j85
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    k85 k85Var2 = k85Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (k85Var2.f && k85Var2.g == i52) {
                                                k85Var2.i = -1;
                                                am.r(k85Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(k85Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(k85Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    f75 f75Var3 = k85Var2.d;
                                                    c cVar = f75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = f75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        li7.s1(i6).k4(wallettransactions.users, false);
                                                        li7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        k85Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (k85Var2.f && k85Var2.g == i52) {
                                                    k85Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = k85Var2.b;
                                            if (k85Var2.f && k85Var2.j == i52) {
                                                k85Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = zr8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = k85Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        lf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    i85 i85Var = k85Var2.m;
                                                    if (k85Var2.f) {
                                                        am.r(i85Var);
                                                        am.g3(i85Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    k85Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, li7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (k85Var.f) {
                            final int i5 = k85Var.g + 1;
                            k85Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(k85Var.b);
                            am.g3(k85Var.l, 45000L);
                            k85Var.i = ConnectionsManager.getInstance(k85Var.a).sendRequestTyped(gettransactionsbymsghash, new sc(b3), new qkc() { // from class: j85
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    k85 k85Var2 = k85Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (k85Var2.f && k85Var2.g == i52) {
                                                k85Var2.i = -1;
                                                am.r(k85Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(k85Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(k85Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    f75 f75Var3 = k85Var2.d;
                                                    c cVar = f75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = f75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        li7.s1(i6).k4(wallettransactions.users, false);
                                                        li7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        k85Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (k85Var2.f && k85Var2.g == i52) {
                                                    k85Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = k85Var2.b;
                                            if (k85Var2.f && k85Var2.j == i52) {
                                                k85Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = zr8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = k85Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        lf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    i85 i85Var = k85Var2.m;
                                                    if (k85Var2.f) {
                                                        am.r(i85Var);
                                                        am.g3(i85Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    k85Var2.c();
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
        this.n = new Runnable(this) { // from class: i85
            public final /* synthetic */ k85 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final k85 k85Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = k85Var.a;
                        if (k85Var.f) {
                            StringBuilder m = gp9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(k85Var.b);
                            m.append(" no answer in 45000 ms");
                            lf4.b(m.toString());
                            k85Var.g++;
                            if (k85Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(k85Var.i, true);
                                k85Var.i = -1;
                            }
                            k85Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = k85Var.a;
                        if (k85Var.f && k85Var.k < 0) {
                            final int i4 = k85Var.j + 1;
                            k85Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(k85Var.b) + "&include_actions=false";
                            k85Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new sc(b32), new qkc() { // from class: j85
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    k85 k85Var2 = k85Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (k85Var2.f && k85Var2.g == i52) {
                                                k85Var2.i = -1;
                                                am.r(k85Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(k85Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(k85Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    f75 f75Var3 = k85Var2.d;
                                                    c cVar = f75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = f75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        li7.s1(i6).k4(wallettransactions.users, false);
                                                        li7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        k85Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (k85Var2.f && k85Var2.g == i52) {
                                                    k85Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = k85Var2.b;
                                            if (k85Var2.f && k85Var2.j == i52) {
                                                k85Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = zr8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = k85Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        lf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    i85 i85Var = k85Var2.m;
                                                    if (k85Var2.f) {
                                                        am.r(i85Var);
                                                        am.g3(i85Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    k85Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, li7.s1(i3).u3, 0);
                            break;
                        }
                        break;
                    default:
                        if (k85Var.f) {
                            final int i5 = k85Var.g + 1;
                            k85Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(k85Var.b);
                            am.g3(k85Var.l, 45000L);
                            k85Var.i = ConnectionsManager.getInstance(k85Var.a).sendRequestTyped(gettransactionsbymsghash, new sc(b32), new qkc() { // from class: j85
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    k85 k85Var2 = k85Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (k85Var2.f && k85Var2.g == i52) {
                                                k85Var2.i = -1;
                                                am.r(k85Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(k85Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(k85Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lf4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    f75 f75Var3 = k85Var2.d;
                                                    c cVar = f75Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = f75Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        li7.s1(i6).k4(wallettransactions.users, false);
                                                        li7.s1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        k85Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (k85Var2.f && k85Var2.g == i52) {
                                                    k85Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = k85Var2.b;
                                            if (k85Var2.f && k85Var2.j == i52) {
                                                k85Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = zr8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lf4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = k85Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        lf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    i85 i85Var = k85Var2.m;
                                                    if (k85Var2.f) {
                                                        am.r(i85Var);
                                                        am.g3(i85Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    k85Var2.c();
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
        this.d = f75Var;
        this.e = f75Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        b85 b85Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            lf4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = zr8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            gp9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = zr8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        zr8.z(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        lf4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        f75 f75Var = this.e;
        c cVar = f75Var.a;
        TL_wallet.walletTransaction wallettransaction = f75Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        xz6.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (b85Var = cVar.o) != null) {
            b85Var.h(wallettransaction);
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
            am.g3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        am.r(this.n);
        am.r(this.l);
        am.r(this.m);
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
