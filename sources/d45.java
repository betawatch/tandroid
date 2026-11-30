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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class d45 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final z25 d;
    public final z25 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final b45 l;
    public final b45 m;
    public final b45 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [b45] */
    /* JADX WARN: Type inference failed for: r0v2, types: [b45] */
    /* JADX WARN: Type inference failed for: r0v3, types: [b45] */
    public d45(int i, String str, String str2, z25 z25Var, z25 z25Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: b45
            public final /* synthetic */ d45 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final d45 d45Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = d45Var.a;
                        if (d45Var.f) {
                            StringBuilder m = ck9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(d45Var.b);
                            m.append(" no answer in 45000 ms");
                            yc4.b(m.toString());
                            d45Var.g++;
                            if (d45Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d45Var.i, true);
                                d45Var.i = -1;
                            }
                            d45Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d45Var.a;
                        if (d45Var.f && d45Var.k < 0) {
                            final int i4 = d45Var.j + 1;
                            d45Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(d45Var.b) + "&include_actions=false";
                            d45Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new hc((byte) 0), new zec() { // from class: c45
                                @Override // zec
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    d45 d45Var2 = d45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d45Var2.f && d45Var2.g == i5) {
                                                d45Var2.i = -1;
                                                gl.r(d45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                yc4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    z25 z25Var3 = d45Var2.d;
                                                    c cVar = z25Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = z25Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ce7.s1(i6).j4(wallettransactions.users, false);
                                                        ce7.s1(i6).c4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        d45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d45Var2.f && d45Var2.g == i5) {
                                                    d45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d45Var2.b;
                                            if (d45Var2.f && d45Var2.j == i5) {
                                                d45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    yc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b45 b45Var = d45Var2.m;
                                                    if (d45Var2.f) {
                                                        gl.r(b45Var);
                                                        gl.e3(b45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d45Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, ce7.s1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d45Var.f) {
                            final int i5 = d45Var.g + 1;
                            d45Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(d45Var.b);
                            gl.e3(d45Var.l, 45000L);
                            d45Var.i = ConnectionsManager.getInstance(d45Var.a).sendRequestTyped(gettransactionsbymsghash, new hc((byte) 0), new zec() { // from class: c45
                                @Override // zec
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    d45 d45Var2 = d45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d45Var2.f && d45Var2.g == i52) {
                                                d45Var2.i = -1;
                                                gl.r(d45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                yc4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    z25 z25Var3 = d45Var2.d;
                                                    c cVar = z25Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = z25Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ce7.s1(i6).j4(wallettransactions.users, false);
                                                        ce7.s1(i6).c4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        d45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d45Var2.f && d45Var2.g == i52) {
                                                    d45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d45Var2.b;
                                            if (d45Var2.f && d45Var2.j == i52) {
                                                d45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    yc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b45 b45Var = d45Var2.m;
                                                    if (d45Var2.f) {
                                                        gl.r(b45Var);
                                                        gl.e3(b45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d45Var2.c();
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
        this.m = new Runnable(this) { // from class: b45
            public final /* synthetic */ d45 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final d45 d45Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = d45Var.a;
                        if (d45Var.f) {
                            StringBuilder m = ck9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(d45Var.b);
                            m.append(" no answer in 45000 ms");
                            yc4.b(m.toString());
                            d45Var.g++;
                            if (d45Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d45Var.i, true);
                                d45Var.i = -1;
                            }
                            d45Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d45Var.a;
                        if (d45Var.f && d45Var.k < 0) {
                            final int i4 = d45Var.j + 1;
                            d45Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(d45Var.b) + "&include_actions=false";
                            d45Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new hc((byte) 0), new zec() { // from class: c45
                                @Override // zec
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    d45 d45Var2 = d45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d45Var2.f && d45Var2.g == i52) {
                                                d45Var2.i = -1;
                                                gl.r(d45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                yc4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    z25 z25Var3 = d45Var2.d;
                                                    c cVar = z25Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = z25Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ce7.s1(i6).j4(wallettransactions.users, false);
                                                        ce7.s1(i6).c4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        d45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d45Var2.f && d45Var2.g == i52) {
                                                    d45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d45Var2.b;
                                            if (d45Var2.f && d45Var2.j == i52) {
                                                d45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    yc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b45 b45Var = d45Var2.m;
                                                    if (d45Var2.f) {
                                                        gl.r(b45Var);
                                                        gl.e3(b45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d45Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, ce7.s1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d45Var.f) {
                            final int i5 = d45Var.g + 1;
                            d45Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(d45Var.b);
                            gl.e3(d45Var.l, 45000L);
                            d45Var.i = ConnectionsManager.getInstance(d45Var.a).sendRequestTyped(gettransactionsbymsghash, new hc((byte) 0), new zec() { // from class: c45
                                @Override // zec
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    d45 d45Var2 = d45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d45Var2.f && d45Var2.g == i52) {
                                                d45Var2.i = -1;
                                                gl.r(d45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                yc4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    z25 z25Var3 = d45Var2.d;
                                                    c cVar = z25Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = z25Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ce7.s1(i6).j4(wallettransactions.users, false);
                                                        ce7.s1(i6).c4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        d45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d45Var2.f && d45Var2.g == i52) {
                                                    d45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d45Var2.b;
                                            if (d45Var2.f && d45Var2.j == i52) {
                                                d45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    yc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b45 b45Var = d45Var2.m;
                                                    if (d45Var2.f) {
                                                        gl.r(b45Var);
                                                        gl.e3(b45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d45Var2.c();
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
        this.n = new Runnable(this) { // from class: b45
            public final /* synthetic */ d45 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final d45 d45Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = d45Var.a;
                        if (d45Var.f) {
                            StringBuilder m = ck9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(d45Var.b);
                            m.append(" no answer in 45000 ms");
                            yc4.b(m.toString());
                            d45Var.g++;
                            if (d45Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d45Var.i, true);
                                d45Var.i = -1;
                            }
                            d45Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d45Var.a;
                        if (d45Var.f && d45Var.k < 0) {
                            final int i4 = d45Var.j + 1;
                            d45Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(d45Var.b) + "&include_actions=false";
                            d45Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new hc((byte) 0), new zec() { // from class: c45
                                @Override // zec
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    d45 d45Var2 = d45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d45Var2.f && d45Var2.g == i52) {
                                                d45Var2.i = -1;
                                                gl.r(d45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                yc4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    z25 z25Var3 = d45Var2.d;
                                                    c cVar = z25Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = z25Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ce7.s1(i6).j4(wallettransactions.users, false);
                                                        ce7.s1(i6).c4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        d45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d45Var2.f && d45Var2.g == i52) {
                                                    d45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d45Var2.b;
                                            if (d45Var2.f && d45Var2.j == i52) {
                                                d45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    yc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b45 b45Var = d45Var2.m;
                                                    if (d45Var2.f) {
                                                        gl.r(b45Var);
                                                        gl.e3(b45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d45Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, ce7.s1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d45Var.f) {
                            final int i5 = d45Var.g + 1;
                            d45Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(d45Var.b);
                            gl.e3(d45Var.l, 45000L);
                            d45Var.i = ConnectionsManager.getInstance(d45Var.a).sendRequestTyped(gettransactionsbymsghash, new hc((byte) 0), new zec() { // from class: c45
                                @Override // zec
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    d45 d45Var2 = d45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (d45Var2.f && d45Var2.g == i52) {
                                                d45Var2.i = -1;
                                                gl.r(d45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                yc4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    z25 z25Var3 = d45Var2.d;
                                                    c cVar = z25Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = z25Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ce7.s1(i6).j4(wallettransactions.users, false);
                                                        ce7.s1(i6).c4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        d45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d45Var2.f && d45Var2.g == i52) {
                                                    d45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = d45Var2.b;
                                            if (d45Var2.f && d45Var2.j == i52) {
                                                d45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    yc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b45 b45Var = d45Var2.m;
                                                    if (d45Var2.f) {
                                                        gl.r(b45Var);
                                                        gl.e3(b45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d45Var2.c();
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
        this.d = z25Var;
        this.e = z25Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        u35 u35Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            yc4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            ck9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = km8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        km8.z(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        yc4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        z25 z25Var = this.e;
        c cVar = z25Var.a;
        TL_wallet.walletTransaction wallettransaction = z25Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        uv6.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.P(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (u35Var = cVar.o) != null) {
            u35Var.h(wallettransaction);
            cVar.o.d();
        }
        cVar.J();
        return true;
    }

    public final void b() {
        if (this.f) {
            int i = this.h;
            long j = o[i];
            if (i < 4) {
                this.h = i + 1;
            }
            gl.e3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        gl.r(this.n);
        gl.r(this.l);
        gl.r(this.m);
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
