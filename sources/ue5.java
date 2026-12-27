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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ue5 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final pd5 d;
    public final pd5 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final se5 l;
    public final se5 m;
    public final se5 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [se5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [se5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [se5] */
    public ue5(int i, String str, String str2, pd5 pd5Var, pd5 pd5Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: se5
            public final /* synthetic */ ue5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final ue5 ue5Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = ue5Var.a;
                        if (ue5Var.f) {
                            StringBuilder l = uwb.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(ue5Var.b);
                            l.append(" no answer in 45000 ms");
                            lk4.b(l.toString());
                            ue5Var.g++;
                            if (ue5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(ue5Var.i, true);
                                ue5Var.i = -1;
                            }
                            ue5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = ue5Var.a;
                        if (ue5Var.f && ue5Var.k < 0) {
                            final int i4 = ue5Var.j + 1;
                            ue5Var.j = i4;
                            whd whdVar = new whd();
                            whdVar.endpoint = "/api/v3/traces";
                            whdVar.query = "msg_hash=" + Uri.encode(ue5Var.b) + "&include_actions=false";
                            ue5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(whdVar, new oc(b3), new xfe() { // from class: te5
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    e1c e1cVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    ue5 ue5Var2 = ue5Var;
                                    switch (b5) {
                                        case 0:
                                            upc upcVar = (upc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ue5Var2.f && ue5Var2.g == i5) {
                                                ue5Var2.i = -1;
                                                an.r(ue5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ue5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ue5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(upcVar == null ? "none" : Integer.valueOf(upcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lk4.b(sb.toString());
                                                if (tL_error == null && upcVar != null) {
                                                    pd5 pd5Var3 = ue5Var2.d;
                                                    c cVar = pd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = pd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(upcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = upcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        wp7.w1(i6).q4(upcVar.users, false);
                                                        wp7.w1(i6).j4(upcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ue5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ue5Var2.f && ue5Var2.g == i5) {
                                                    ue5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            uoc uocVar = (uoc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ue5Var2.b;
                                            if (ue5Var2.f && ue5Var2.j == i5) {
                                                ue5Var2.k = -1;
                                                if (uocVar == null || (e1cVar = uocVar.response) == null) {
                                                    StringBuilder p = g09.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ue5Var2.a(p4h.c(e1cVar.data));
                                                    } catch (Exception e) {
                                                        lk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    se5 se5Var = ue5Var2.m;
                                                    if (ue5Var2.f) {
                                                        an.r(se5Var);
                                                        an.i3(se5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ue5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, wp7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (ue5Var.f) {
                            final int i5 = ue5Var.g + 1;
                            ue5Var.g = i5;
                            yid yidVar = new yid();
                            yidVar.msg_hash = new ArrayList<>();
                            yidVar.msg_hash.add(ue5Var.b);
                            an.i3(ue5Var.l, 45000L);
                            ue5Var.i = ConnectionsManager.getInstance(ue5Var.a).sendRequestTyped(yidVar, new oc(b3), new xfe() { // from class: te5
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    e1c e1cVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    ue5 ue5Var2 = ue5Var;
                                    switch (b5) {
                                        case 0:
                                            upc upcVar = (upc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ue5Var2.f && ue5Var2.g == i52) {
                                                ue5Var2.i = -1;
                                                an.r(ue5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ue5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ue5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(upcVar == null ? "none" : Integer.valueOf(upcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lk4.b(sb.toString());
                                                if (tL_error == null && upcVar != null) {
                                                    pd5 pd5Var3 = ue5Var2.d;
                                                    c cVar = pd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = pd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(upcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = upcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        wp7.w1(i6).q4(upcVar.users, false);
                                                        wp7.w1(i6).j4(upcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ue5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ue5Var2.f && ue5Var2.g == i52) {
                                                    ue5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            uoc uocVar = (uoc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ue5Var2.b;
                                            if (ue5Var2.f && ue5Var2.j == i52) {
                                                ue5Var2.k = -1;
                                                if (uocVar == null || (e1cVar = uocVar.response) == null) {
                                                    StringBuilder p = g09.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ue5Var2.a(p4h.c(e1cVar.data));
                                                    } catch (Exception e) {
                                                        lk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    se5 se5Var = ue5Var2.m;
                                                    if (ue5Var2.f) {
                                                        an.r(se5Var);
                                                        an.i3(se5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ue5Var2.c();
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
        this.m = new Runnable(this) { // from class: se5
            public final /* synthetic */ ue5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final ue5 ue5Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = ue5Var.a;
                        if (ue5Var.f) {
                            StringBuilder l = uwb.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(ue5Var.b);
                            l.append(" no answer in 45000 ms");
                            lk4.b(l.toString());
                            ue5Var.g++;
                            if (ue5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(ue5Var.i, true);
                                ue5Var.i = -1;
                            }
                            ue5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = ue5Var.a;
                        if (ue5Var.f && ue5Var.k < 0) {
                            final int i4 = ue5Var.j + 1;
                            ue5Var.j = i4;
                            whd whdVar = new whd();
                            whdVar.endpoint = "/api/v3/traces";
                            whdVar.query = "msg_hash=" + Uri.encode(ue5Var.b) + "&include_actions=false";
                            ue5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(whdVar, new oc(b3), new xfe() { // from class: te5
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    e1c e1cVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    ue5 ue5Var2 = ue5Var;
                                    switch (b5) {
                                        case 0:
                                            upc upcVar = (upc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ue5Var2.f && ue5Var2.g == i52) {
                                                ue5Var2.i = -1;
                                                an.r(ue5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ue5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ue5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(upcVar == null ? "none" : Integer.valueOf(upcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lk4.b(sb.toString());
                                                if (tL_error == null && upcVar != null) {
                                                    pd5 pd5Var3 = ue5Var2.d;
                                                    c cVar = pd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = pd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(upcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = upcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        wp7.w1(i6).q4(upcVar.users, false);
                                                        wp7.w1(i6).j4(upcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ue5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ue5Var2.f && ue5Var2.g == i52) {
                                                    ue5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            uoc uocVar = (uoc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ue5Var2.b;
                                            if (ue5Var2.f && ue5Var2.j == i52) {
                                                ue5Var2.k = -1;
                                                if (uocVar == null || (e1cVar = uocVar.response) == null) {
                                                    StringBuilder p = g09.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ue5Var2.a(p4h.c(e1cVar.data));
                                                    } catch (Exception e) {
                                                        lk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    se5 se5Var = ue5Var2.m;
                                                    if (ue5Var2.f) {
                                                        an.r(se5Var);
                                                        an.i3(se5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ue5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, wp7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (ue5Var.f) {
                            final int i5 = ue5Var.g + 1;
                            ue5Var.g = i5;
                            yid yidVar = new yid();
                            yidVar.msg_hash = new ArrayList<>();
                            yidVar.msg_hash.add(ue5Var.b);
                            an.i3(ue5Var.l, 45000L);
                            ue5Var.i = ConnectionsManager.getInstance(ue5Var.a).sendRequestTyped(yidVar, new oc(b3), new xfe() { // from class: te5
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    e1c e1cVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    ue5 ue5Var2 = ue5Var;
                                    switch (b5) {
                                        case 0:
                                            upc upcVar = (upc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ue5Var2.f && ue5Var2.g == i52) {
                                                ue5Var2.i = -1;
                                                an.r(ue5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ue5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ue5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(upcVar == null ? "none" : Integer.valueOf(upcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lk4.b(sb.toString());
                                                if (tL_error == null && upcVar != null) {
                                                    pd5 pd5Var3 = ue5Var2.d;
                                                    c cVar = pd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = pd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(upcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = upcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        wp7.w1(i6).q4(upcVar.users, false);
                                                        wp7.w1(i6).j4(upcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ue5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ue5Var2.f && ue5Var2.g == i52) {
                                                    ue5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            uoc uocVar = (uoc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ue5Var2.b;
                                            if (ue5Var2.f && ue5Var2.j == i52) {
                                                ue5Var2.k = -1;
                                                if (uocVar == null || (e1cVar = uocVar.response) == null) {
                                                    StringBuilder p = g09.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ue5Var2.a(p4h.c(e1cVar.data));
                                                    } catch (Exception e) {
                                                        lk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    se5 se5Var = ue5Var2.m;
                                                    if (ue5Var2.f) {
                                                        an.r(se5Var);
                                                        an.i3(se5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ue5Var2.c();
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
        this.n = new Runnable(this) { // from class: se5
            public final /* synthetic */ ue5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final ue5 ue5Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = ue5Var.a;
                        if (ue5Var.f) {
                            StringBuilder l = uwb.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(ue5Var.b);
                            l.append(" no answer in 45000 ms");
                            lk4.b(l.toString());
                            ue5Var.g++;
                            if (ue5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(ue5Var.i, true);
                                ue5Var.i = -1;
                            }
                            ue5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = ue5Var.a;
                        if (ue5Var.f && ue5Var.k < 0) {
                            final int i4 = ue5Var.j + 1;
                            ue5Var.j = i4;
                            whd whdVar = new whd();
                            whdVar.endpoint = "/api/v3/traces";
                            whdVar.query = "msg_hash=" + Uri.encode(ue5Var.b) + "&include_actions=false";
                            ue5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(whdVar, new oc(b32), new xfe() { // from class: te5
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    e1c e1cVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    ue5 ue5Var2 = ue5Var;
                                    switch (b5) {
                                        case 0:
                                            upc upcVar = (upc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ue5Var2.f && ue5Var2.g == i52) {
                                                ue5Var2.i = -1;
                                                an.r(ue5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ue5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ue5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(upcVar == null ? "none" : Integer.valueOf(upcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lk4.b(sb.toString());
                                                if (tL_error == null && upcVar != null) {
                                                    pd5 pd5Var3 = ue5Var2.d;
                                                    c cVar = pd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = pd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(upcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = upcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        wp7.w1(i6).q4(upcVar.users, false);
                                                        wp7.w1(i6).j4(upcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ue5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ue5Var2.f && ue5Var2.g == i52) {
                                                    ue5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            uoc uocVar = (uoc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ue5Var2.b;
                                            if (ue5Var2.f && ue5Var2.j == i52) {
                                                ue5Var2.k = -1;
                                                if (uocVar == null || (e1cVar = uocVar.response) == null) {
                                                    StringBuilder p = g09.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ue5Var2.a(p4h.c(e1cVar.data));
                                                    } catch (Exception e) {
                                                        lk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    se5 se5Var = ue5Var2.m;
                                                    if (ue5Var2.f) {
                                                        an.r(se5Var);
                                                        an.i3(se5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ue5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, wp7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (ue5Var.f) {
                            final int i5 = ue5Var.g + 1;
                            ue5Var.g = i5;
                            yid yidVar = new yid();
                            yidVar.msg_hash = new ArrayList<>();
                            yidVar.msg_hash.add(ue5Var.b);
                            an.i3(ue5Var.l, 45000L);
                            ue5Var.i = ConnectionsManager.getInstance(ue5Var.a).sendRequestTyped(yidVar, new oc(b32), new xfe() { // from class: te5
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    e1c e1cVar;
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    ue5 ue5Var2 = ue5Var;
                                    switch (b5) {
                                        case 0:
                                            upc upcVar = (upc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ue5Var2.f && ue5Var2.g == i52) {
                                                ue5Var2.i = -1;
                                                an.r(ue5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ue5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ue5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(upcVar == null ? "none" : Integer.valueOf(upcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                lk4.b(sb.toString());
                                                if (tL_error == null && upcVar != null) {
                                                    pd5 pd5Var3 = ue5Var2.d;
                                                    c cVar = pd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = pd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(upcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = upcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        wp7.w1(i6).q4(upcVar.users, false);
                                                        wp7.w1(i6).j4(upcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ue5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ue5Var2.f && ue5Var2.g == i52) {
                                                    ue5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            uoc uocVar = (uoc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ue5Var2.b;
                                            if (ue5Var2.f && ue5Var2.j == i52) {
                                                ue5Var2.k = -1;
                                                if (uocVar == null || (e1cVar = uocVar.response) == null) {
                                                    StringBuilder p = g09.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    lk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ue5Var2.a(p4h.c(e1cVar.data));
                                                    } catch (Exception e) {
                                                        lk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    se5 se5Var = ue5Var2.m;
                                                    if (ue5Var2.f) {
                                                        an.r(se5Var);
                                                        an.i3(se5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ue5Var2.c();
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
        this.d = pd5Var;
        this.e = pd5Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        le5 le5Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            lk4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = g09.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            dd9.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = g09.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        g09.A(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        lk4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        pd5 pd5Var = this.e;
        c cVar = pd5Var.a;
        TL_wallet.walletTransaction wallettransaction = pd5Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        cz6.w(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (le5Var = cVar.o) != null) {
            le5Var.i(wallettransaction);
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
            an.i3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        an.r(this.n);
        an.r(this.l);
        an.r(this.m);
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
