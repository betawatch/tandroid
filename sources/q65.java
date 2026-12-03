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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class q65 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final m55 d;
    public final m55 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final o65 l;
    public final o65 m;
    public final o65 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [o65] */
    /* JADX WARN: Type inference failed for: r0v2, types: [o65] */
    /* JADX WARN: Type inference failed for: r0v3, types: [o65] */
    public q65(int i, String str, String str2, m55 m55Var, m55 m55Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: o65
            public final /* synthetic */ q65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final q65 q65Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = q65Var.a;
                        if (q65Var.f) {
                            StringBuilder m = dn9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(q65Var.b);
                            m.append(" no answer in 45000 ms");
                            ve4.b(m.toString());
                            q65Var.g++;
                            if (q65Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(q65Var.i, true);
                                q65Var.i = -1;
                            }
                            q65Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = q65Var.a;
                        if (q65Var.f && q65Var.k < 0) {
                            final int i4 = q65Var.j + 1;
                            q65Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(q65Var.b) + "&include_actions=false";
                            q65Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new pc(b3), new jic() { // from class: p65
                                @Override // jic
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    q65 q65Var2 = q65Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (q65Var2.f && q65Var2.g == i5) {
                                                q65Var2.i = -1;
                                                ol.r(q65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(q65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(q65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                ve4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    m55 m55Var3 = q65Var2.d;
                                                    c cVar = m55Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = m55Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        zg7.s1(i6).i4(wallettransactions.users, false);
                                                        zg7.s1(i6).b4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        q65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (q65Var2.f && q65Var2.g == i5) {
                                                    q65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = q65Var2.b;
                                            if (q65Var2.f && q65Var2.j == i5) {
                                                q65Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = op8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    ve4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = q65Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        ve4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    o65 o65Var = q65Var2.m;
                                                    if (q65Var2.f) {
                                                        ol.r(o65Var);
                                                        ol.e3(o65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    q65Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, zg7.s1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (q65Var.f) {
                            final int i5 = q65Var.g + 1;
                            q65Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(q65Var.b);
                            ol.e3(q65Var.l, 45000L);
                            q65Var.i = ConnectionsManager.getInstance(q65Var.a).sendRequestTyped(gettransactionsbymsghash, new pc(b3), new jic() { // from class: p65
                                @Override // jic
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    q65 q65Var2 = q65Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (q65Var2.f && q65Var2.g == i52) {
                                                q65Var2.i = -1;
                                                ol.r(q65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(q65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(q65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                ve4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    m55 m55Var3 = q65Var2.d;
                                                    c cVar = m55Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = m55Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        zg7.s1(i6).i4(wallettransactions.users, false);
                                                        zg7.s1(i6).b4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        q65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (q65Var2.f && q65Var2.g == i52) {
                                                    q65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = q65Var2.b;
                                            if (q65Var2.f && q65Var2.j == i52) {
                                                q65Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = op8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    ve4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = q65Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        ve4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    o65 o65Var = q65Var2.m;
                                                    if (q65Var2.f) {
                                                        ol.r(o65Var);
                                                        ol.e3(o65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    q65Var2.c();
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
        this.m = new Runnable(this) { // from class: o65
            public final /* synthetic */ q65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final q65 q65Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = q65Var.a;
                        if (q65Var.f) {
                            StringBuilder m = dn9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(q65Var.b);
                            m.append(" no answer in 45000 ms");
                            ve4.b(m.toString());
                            q65Var.g++;
                            if (q65Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(q65Var.i, true);
                                q65Var.i = -1;
                            }
                            q65Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = q65Var.a;
                        if (q65Var.f && q65Var.k < 0) {
                            final int i4 = q65Var.j + 1;
                            q65Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(q65Var.b) + "&include_actions=false";
                            q65Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new pc(b3), new jic() { // from class: p65
                                @Override // jic
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    q65 q65Var2 = q65Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (q65Var2.f && q65Var2.g == i52) {
                                                q65Var2.i = -1;
                                                ol.r(q65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(q65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(q65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                ve4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    m55 m55Var3 = q65Var2.d;
                                                    c cVar = m55Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = m55Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        zg7.s1(i6).i4(wallettransactions.users, false);
                                                        zg7.s1(i6).b4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        q65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (q65Var2.f && q65Var2.g == i52) {
                                                    q65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = q65Var2.b;
                                            if (q65Var2.f && q65Var2.j == i52) {
                                                q65Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = op8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    ve4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = q65Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        ve4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    o65 o65Var = q65Var2.m;
                                                    if (q65Var2.f) {
                                                        ol.r(o65Var);
                                                        ol.e3(o65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    q65Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, zg7.s1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (q65Var.f) {
                            final int i5 = q65Var.g + 1;
                            q65Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(q65Var.b);
                            ol.e3(q65Var.l, 45000L);
                            q65Var.i = ConnectionsManager.getInstance(q65Var.a).sendRequestTyped(gettransactionsbymsghash, new pc(b3), new jic() { // from class: p65
                                @Override // jic
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    q65 q65Var2 = q65Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (q65Var2.f && q65Var2.g == i52) {
                                                q65Var2.i = -1;
                                                ol.r(q65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(q65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(q65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                ve4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    m55 m55Var3 = q65Var2.d;
                                                    c cVar = m55Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = m55Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        zg7.s1(i6).i4(wallettransactions.users, false);
                                                        zg7.s1(i6).b4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        q65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (q65Var2.f && q65Var2.g == i52) {
                                                    q65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = q65Var2.b;
                                            if (q65Var2.f && q65Var2.j == i52) {
                                                q65Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = op8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    ve4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = q65Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        ve4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    o65 o65Var = q65Var2.m;
                                                    if (q65Var2.f) {
                                                        ol.r(o65Var);
                                                        ol.e3(o65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    q65Var2.c();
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
        this.n = new Runnable(this) { // from class: o65
            public final /* synthetic */ q65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final q65 q65Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = q65Var.a;
                        if (q65Var.f) {
                            StringBuilder m = dn9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(q65Var.b);
                            m.append(" no answer in 45000 ms");
                            ve4.b(m.toString());
                            q65Var.g++;
                            if (q65Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(q65Var.i, true);
                                q65Var.i = -1;
                            }
                            q65Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = q65Var.a;
                        if (q65Var.f && q65Var.k < 0) {
                            final int i4 = q65Var.j + 1;
                            q65Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(q65Var.b) + "&include_actions=false";
                            q65Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new pc(b32), new jic() { // from class: p65
                                @Override // jic
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    q65 q65Var2 = q65Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (q65Var2.f && q65Var2.g == i52) {
                                                q65Var2.i = -1;
                                                ol.r(q65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(q65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(q65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                ve4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    m55 m55Var3 = q65Var2.d;
                                                    c cVar = m55Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = m55Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        zg7.s1(i6).i4(wallettransactions.users, false);
                                                        zg7.s1(i6).b4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        q65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (q65Var2.f && q65Var2.g == i52) {
                                                    q65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = q65Var2.b;
                                            if (q65Var2.f && q65Var2.j == i52) {
                                                q65Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = op8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    ve4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = q65Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        ve4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    o65 o65Var = q65Var2.m;
                                                    if (q65Var2.f) {
                                                        ol.r(o65Var);
                                                        ol.e3(o65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    q65Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, zg7.s1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (q65Var.f) {
                            final int i5 = q65Var.g + 1;
                            q65Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(q65Var.b);
                            ol.e3(q65Var.l, 45000L);
                            q65Var.i = ConnectionsManager.getInstance(q65Var.a).sendRequestTyped(gettransactionsbymsghash, new pc(b32), new jic() { // from class: p65
                                @Override // jic
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    q65 q65Var2 = q65Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (q65Var2.f && q65Var2.g == i52) {
                                                q65Var2.i = -1;
                                                ol.r(q65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(q65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(q65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                ve4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    m55 m55Var3 = q65Var2.d;
                                                    c cVar = m55Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = m55Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        zg7.s1(i6).i4(wallettransactions.users, false);
                                                        zg7.s1(i6).b4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.M();
                                                        q65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (q65Var2.f && q65Var2.g == i52) {
                                                    q65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = q65Var2.b;
                                            if (q65Var2.f && q65Var2.j == i52) {
                                                q65Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = op8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    ve4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = q65Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        ve4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    o65 o65Var = q65Var2.m;
                                                    if (q65Var2.f) {
                                                        ol.r(o65Var);
                                                        ol.e3(o65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    q65Var2.c();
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
        this.d = m55Var;
        this.e = m55Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        h65 h65Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            ve4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = op8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            dn9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = op8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        op8.z(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        ve4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        m55 m55Var = this.e;
        c cVar = m55Var.a;
        TL_wallet.walletTransaction wallettransaction = m55Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        ny6.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (h65Var = cVar.o) != null) {
            h65Var.h(wallettransaction);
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
            ol.e3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        ol.r(this.n);
        ol.r(this.l);
        ol.r(this.m);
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
