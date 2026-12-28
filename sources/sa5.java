// default package

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class sa5 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final n95 d;
    public final n95 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final qa5 l;
    public final qa5 m;
    public final qa5 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [qa5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [qa5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [qa5] */
    public sa5(int i, String str, String str2, n95 n95Var, n95 n95Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: qa5
            public final /* synthetic */ sa5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final sa5 sa5Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = sa5Var.a;
                        if (sa5Var.f) {
                            StringBuilder m = emb.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(sa5Var.b);
                            m.append(" no answer in 45000 ms");
                            tg4.b(m.toString());
                            sa5Var.g++;
                            if (sa5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(sa5Var.i, true);
                                sa5Var.i = -1;
                            }
                            sa5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = sa5Var.a;
                        if (sa5Var.f && sa5Var.k < 0) {
                            final int i4 = sa5Var.j + 1;
                            sa5Var.j = i4;
                            dbe dbeVar = new dbe();
                            dbeVar.endpoint = "/api/v3/traces";
                            dbeVar.query = "msg_hash=" + Uri.encode(sa5Var.b) + "&include_actions=false";
                            sa5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(dbeVar, new lc(b3), new w7f() { // from class: ra5
                                @Override // w7f
                                public final void a(Object obj, Object obj2) {
                                    vxb vxbVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    sa5 sa5Var2 = sa5Var;
                                    switch (b5) {
                                        case 0:
                                            ljd ljdVar = (ljd) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (sa5Var2.f && sa5Var2.g == i5) {
                                                sa5Var2.i = -1;
                                                nm.r(sa5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(sa5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(sa5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(ljdVar == null ? "none" : Integer.valueOf(ljdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                tg4.b(sb.toString());
                                                if (tL_error == null && ljdVar != null) {
                                                    n95 n95Var3 = sa5Var2.d;
                                                    c cVar = n95Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = n95Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(ljdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gj7.w1(i6).q4(ljdVar.users, false);
                                                        gj7.w1(i6).j4(ljdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        sa5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (sa5Var2.f && sa5Var2.g == i5) {
                                                    sa5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            zhd zhdVar = (zhd) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = sa5Var2.b;
                                            if (sa5Var2.f && sa5Var2.j == i5) {
                                                sa5Var2.k = -1;
                                                if (zhdVar == null || (vxbVar = zhdVar.response) == null) {
                                                    StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    tg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = sa5Var2.a(twh.c(vxbVar.data));
                                                    } catch (Exception e) {
                                                        tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    qa5 qa5Var = sa5Var2.m;
                                                    if (sa5Var2.f) {
                                                        nm.r(qa5Var);
                                                        nm.i3(qa5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    sa5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, gj7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (sa5Var.f) {
                            final int i5 = sa5Var.g + 1;
                            sa5Var.g = i5;
                            cce cceVar = new cce();
                            cceVar.msg_hash = new ArrayList<>();
                            cceVar.msg_hash.add(sa5Var.b);
                            nm.i3(sa5Var.l, 45000L);
                            sa5Var.i = ConnectionsManager.getInstance(sa5Var.a).sendRequestTyped(cceVar, new lc(b3), new w7f() { // from class: ra5
                                @Override // w7f
                                public final void a(Object obj, Object obj2) {
                                    vxb vxbVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    sa5 sa5Var2 = sa5Var;
                                    switch (b5) {
                                        case 0:
                                            ljd ljdVar = (ljd) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (sa5Var2.f && sa5Var2.g == i52) {
                                                sa5Var2.i = -1;
                                                nm.r(sa5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(sa5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(sa5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(ljdVar == null ? "none" : Integer.valueOf(ljdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                tg4.b(sb.toString());
                                                if (tL_error == null && ljdVar != null) {
                                                    n95 n95Var3 = sa5Var2.d;
                                                    c cVar = n95Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = n95Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(ljdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gj7.w1(i6).q4(ljdVar.users, false);
                                                        gj7.w1(i6).j4(ljdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        sa5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (sa5Var2.f && sa5Var2.g == i52) {
                                                    sa5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            zhd zhdVar = (zhd) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = sa5Var2.b;
                                            if (sa5Var2.f && sa5Var2.j == i52) {
                                                sa5Var2.k = -1;
                                                if (zhdVar == null || (vxbVar = zhdVar.response) == null) {
                                                    StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    tg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = sa5Var2.a(twh.c(vxbVar.data));
                                                    } catch (Exception e) {
                                                        tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    qa5 qa5Var = sa5Var2.m;
                                                    if (sa5Var2.f) {
                                                        nm.r(qa5Var);
                                                        nm.i3(qa5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    sa5Var2.c();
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
        this.m = new Runnable(this) { // from class: qa5
            public final /* synthetic */ sa5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final sa5 sa5Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = sa5Var.a;
                        if (sa5Var.f) {
                            StringBuilder m = emb.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(sa5Var.b);
                            m.append(" no answer in 45000 ms");
                            tg4.b(m.toString());
                            sa5Var.g++;
                            if (sa5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(sa5Var.i, true);
                                sa5Var.i = -1;
                            }
                            sa5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = sa5Var.a;
                        if (sa5Var.f && sa5Var.k < 0) {
                            final int i4 = sa5Var.j + 1;
                            sa5Var.j = i4;
                            dbe dbeVar = new dbe();
                            dbeVar.endpoint = "/api/v3/traces";
                            dbeVar.query = "msg_hash=" + Uri.encode(sa5Var.b) + "&include_actions=false";
                            sa5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(dbeVar, new lc(b3), new w7f() { // from class: ra5
                                @Override // w7f
                                public final void a(Object obj, Object obj2) {
                                    vxb vxbVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    sa5 sa5Var2 = sa5Var;
                                    switch (b5) {
                                        case 0:
                                            ljd ljdVar = (ljd) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (sa5Var2.f && sa5Var2.g == i52) {
                                                sa5Var2.i = -1;
                                                nm.r(sa5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(sa5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(sa5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(ljdVar == null ? "none" : Integer.valueOf(ljdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                tg4.b(sb.toString());
                                                if (tL_error == null && ljdVar != null) {
                                                    n95 n95Var3 = sa5Var2.d;
                                                    c cVar = n95Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = n95Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(ljdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gj7.w1(i6).q4(ljdVar.users, false);
                                                        gj7.w1(i6).j4(ljdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        sa5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (sa5Var2.f && sa5Var2.g == i52) {
                                                    sa5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            zhd zhdVar = (zhd) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = sa5Var2.b;
                                            if (sa5Var2.f && sa5Var2.j == i52) {
                                                sa5Var2.k = -1;
                                                if (zhdVar == null || (vxbVar = zhdVar.response) == null) {
                                                    StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    tg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = sa5Var2.a(twh.c(vxbVar.data));
                                                    } catch (Exception e) {
                                                        tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    qa5 qa5Var = sa5Var2.m;
                                                    if (sa5Var2.f) {
                                                        nm.r(qa5Var);
                                                        nm.i3(qa5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    sa5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, gj7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (sa5Var.f) {
                            final int i5 = sa5Var.g + 1;
                            sa5Var.g = i5;
                            cce cceVar = new cce();
                            cceVar.msg_hash = new ArrayList<>();
                            cceVar.msg_hash.add(sa5Var.b);
                            nm.i3(sa5Var.l, 45000L);
                            sa5Var.i = ConnectionsManager.getInstance(sa5Var.a).sendRequestTyped(cceVar, new lc(b3), new w7f() { // from class: ra5
                                @Override // w7f
                                public final void a(Object obj, Object obj2) {
                                    vxb vxbVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    sa5 sa5Var2 = sa5Var;
                                    switch (b5) {
                                        case 0:
                                            ljd ljdVar = (ljd) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (sa5Var2.f && sa5Var2.g == i52) {
                                                sa5Var2.i = -1;
                                                nm.r(sa5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(sa5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(sa5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(ljdVar == null ? "none" : Integer.valueOf(ljdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                tg4.b(sb.toString());
                                                if (tL_error == null && ljdVar != null) {
                                                    n95 n95Var3 = sa5Var2.d;
                                                    c cVar = n95Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = n95Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(ljdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gj7.w1(i6).q4(ljdVar.users, false);
                                                        gj7.w1(i6).j4(ljdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        sa5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (sa5Var2.f && sa5Var2.g == i52) {
                                                    sa5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            zhd zhdVar = (zhd) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = sa5Var2.b;
                                            if (sa5Var2.f && sa5Var2.j == i52) {
                                                sa5Var2.k = -1;
                                                if (zhdVar == null || (vxbVar = zhdVar.response) == null) {
                                                    StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    tg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = sa5Var2.a(twh.c(vxbVar.data));
                                                    } catch (Exception e) {
                                                        tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    qa5 qa5Var = sa5Var2.m;
                                                    if (sa5Var2.f) {
                                                        nm.r(qa5Var);
                                                        nm.i3(qa5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    sa5Var2.c();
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
        this.n = new Runnable(this) { // from class: qa5
            public final /* synthetic */ sa5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final sa5 sa5Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = sa5Var.a;
                        if (sa5Var.f) {
                            StringBuilder m = emb.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(sa5Var.b);
                            m.append(" no answer in 45000 ms");
                            tg4.b(m.toString());
                            sa5Var.g++;
                            if (sa5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(sa5Var.i, true);
                                sa5Var.i = -1;
                            }
                            sa5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = sa5Var.a;
                        if (sa5Var.f && sa5Var.k < 0) {
                            final int i4 = sa5Var.j + 1;
                            sa5Var.j = i4;
                            dbe dbeVar = new dbe();
                            dbeVar.endpoint = "/api/v3/traces";
                            dbeVar.query = "msg_hash=" + Uri.encode(sa5Var.b) + "&include_actions=false";
                            sa5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(dbeVar, new lc(b32), new w7f() { // from class: ra5
                                @Override // w7f
                                public final void a(Object obj, Object obj2) {
                                    vxb vxbVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    sa5 sa5Var2 = sa5Var;
                                    switch (b5) {
                                        case 0:
                                            ljd ljdVar = (ljd) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (sa5Var2.f && sa5Var2.g == i52) {
                                                sa5Var2.i = -1;
                                                nm.r(sa5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(sa5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(sa5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(ljdVar == null ? "none" : Integer.valueOf(ljdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                tg4.b(sb.toString());
                                                if (tL_error == null && ljdVar != null) {
                                                    n95 n95Var3 = sa5Var2.d;
                                                    c cVar = n95Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = n95Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(ljdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gj7.w1(i6).q4(ljdVar.users, false);
                                                        gj7.w1(i6).j4(ljdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        sa5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (sa5Var2.f && sa5Var2.g == i52) {
                                                    sa5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            zhd zhdVar = (zhd) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = sa5Var2.b;
                                            if (sa5Var2.f && sa5Var2.j == i52) {
                                                sa5Var2.k = -1;
                                                if (zhdVar == null || (vxbVar = zhdVar.response) == null) {
                                                    StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    tg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = sa5Var2.a(twh.c(vxbVar.data));
                                                    } catch (Exception e) {
                                                        tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    qa5 qa5Var = sa5Var2.m;
                                                    if (sa5Var2.f) {
                                                        nm.r(qa5Var);
                                                        nm.i3(qa5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    sa5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, gj7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (sa5Var.f) {
                            final int i5 = sa5Var.g + 1;
                            sa5Var.g = i5;
                            cce cceVar = new cce();
                            cceVar.msg_hash = new ArrayList<>();
                            cceVar.msg_hash.add(sa5Var.b);
                            nm.i3(sa5Var.l, 45000L);
                            sa5Var.i = ConnectionsManager.getInstance(sa5Var.a).sendRequestTyped(cceVar, new lc(b32), new w7f() { // from class: ra5
                                @Override // w7f
                                public final void a(Object obj, Object obj2) {
                                    vxb vxbVar;
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    sa5 sa5Var2 = sa5Var;
                                    switch (b5) {
                                        case 0:
                                            ljd ljdVar = (ljd) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (sa5Var2.f && sa5Var2.g == i52) {
                                                sa5Var2.i = -1;
                                                nm.r(sa5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(sa5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(sa5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(ljdVar == null ? "none" : Integer.valueOf(ljdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                tg4.b(sb.toString());
                                                if (tL_error == null && ljdVar != null) {
                                                    n95 n95Var3 = sa5Var2.d;
                                                    c cVar = n95Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = n95Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(ljdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gj7.w1(i6).q4(ljdVar.users, false);
                                                        gj7.w1(i6).j4(ljdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        sa5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (sa5Var2.f && sa5Var2.g == i52) {
                                                    sa5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            zhd zhdVar = (zhd) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = sa5Var2.b;
                                            if (sa5Var2.f && sa5Var2.j == i52) {
                                                sa5Var2.k = -1;
                                                if (zhdVar == null || (vxbVar = zhdVar.response) == null) {
                                                    StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    tg4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = sa5Var2.a(twh.c(vxbVar.data));
                                                    } catch (Exception e) {
                                                        tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    qa5 qa5Var = sa5Var2.m;
                                                    if (sa5Var2.f) {
                                                        nm.r(qa5Var);
                                                        nm.i3(qa5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    sa5Var2.c();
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
        this.d = n95Var;
        this.e = n95Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        ja5 ja5Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            tg4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            g59.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = vs8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        vs8.A(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        tg4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        n95 n95Var = this.e;
        c cVar = n95Var.a;
        TL_wallet.walletTransaction wallettransaction = n95Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        ss6.x(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (ja5Var = cVar.o) != null) {
            ja5Var.i(wallettransaction);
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
            nm.i3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        nm.r(this.n);
        nm.r(this.l);
        nm.r(this.m);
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
