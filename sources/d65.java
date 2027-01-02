// default package

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d65 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final x45 d;
    public final x45 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final b65 l;
    public final b65 m;
    public final b65 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [b65] */
    /* JADX WARN: Type inference failed for: r0v2, types: [b65] */
    /* JADX WARN: Type inference failed for: r0v3, types: [b65] */
    public d65(int i, String str, String str2, x45 x45Var, x45 x45Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: b65
            public final /* synthetic */ d65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final d65 d65Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = d65Var.a;
                        if (d65Var.f) {
                            StringBuilder m = dja.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(d65Var.b);
                            m.append(" no answer in 45000 ms");
                            xc4.b(m.toString());
                            d65Var.g++;
                            if (d65Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d65Var.i, true);
                                d65Var.i = -1;
                            }
                            d65Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d65Var.a;
                        if (d65Var.f && d65Var.k < 0) {
                            final int i4 = d65Var.j + 1;
                            d65Var.j = i4;
                            jne jneVar = new jne();
                            jneVar.endpoint = "/api/v3/traces";
                            jneVar.query = "msg_hash=" + Uri.encode(d65Var.b) + "&include_actions=false";
                            d65Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(jneVar, new mc(b3), new qjf() { // from class: c65
                                @Override // qjf
                                public final void a(Object obj, Object obj2) {
                                    vpb vpbVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    d65 d65Var2 = d65Var;
                                    switch (b5) {
                                        case 0:
                                            mvd mvdVar = (mvd) obj;
                                            bvb bvbVar = (bvb) obj2;
                                            if (d65Var2.f && d65Var2.g == i5) {
                                                d65Var2.i = -1;
                                                pm.r(d65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(mvdVar == null ? "none" : Integer.valueOf(mvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(bvbVar != null ? Integer.valueOf(bvbVar.code) : "none");
                                                xc4.b(sb.toString());
                                                if (bvbVar == null && mvdVar != null) {
                                                    x45 x45Var3 = d65Var2.d;
                                                    c cVar = x45Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x45Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(mvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = mvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        rd7.w1(i6).o4(mvdVar.users, false);
                                                        rd7.w1(i6).h4(mvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        d65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d65Var2.f && d65Var2.g == i5) {
                                                    d65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ttd ttdVar = (ttd) obj;
                                            bvb bvbVar2 = (bvb) obj2;
                                            String str3 = d65Var2.b;
                                            if (d65Var2.f && d65Var2.j == i5) {
                                                d65Var2.k = -1;
                                                if (ttdVar == null || (vpbVar = ttdVar.response) == null) {
                                                    StringBuilder p = qm8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(bvbVar2 != null ? Integer.valueOf(bvbVar2.code) : "none");
                                                    xc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d65Var2.a(y8i.c(vpbVar.data));
                                                    } catch (Exception e) {
                                                        xc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b65 b65Var = d65Var2.m;
                                                    if (d65Var2.f) {
                                                        pm.r(b65Var);
                                                        pm.i3(b65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d65Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, rd7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d65Var.f) {
                            final int i5 = d65Var.g + 1;
                            d65Var.g = i5;
                            goe goeVar = new goe();
                            goeVar.msg_hash = new ArrayList<>();
                            goeVar.msg_hash.add(d65Var.b);
                            pm.i3(d65Var.l, 45000L);
                            d65Var.i = ConnectionsManager.getInstance(d65Var.a).sendRequestTyped(goeVar, new mc(b3), new qjf() { // from class: c65
                                @Override // qjf
                                public final void a(Object obj, Object obj2) {
                                    vpb vpbVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    d65 d65Var2 = d65Var;
                                    switch (b5) {
                                        case 0:
                                            mvd mvdVar = (mvd) obj;
                                            bvb bvbVar = (bvb) obj2;
                                            if (d65Var2.f && d65Var2.g == i52) {
                                                d65Var2.i = -1;
                                                pm.r(d65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(mvdVar == null ? "none" : Integer.valueOf(mvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(bvbVar != null ? Integer.valueOf(bvbVar.code) : "none");
                                                xc4.b(sb.toString());
                                                if (bvbVar == null && mvdVar != null) {
                                                    x45 x45Var3 = d65Var2.d;
                                                    c cVar = x45Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x45Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(mvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = mvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        rd7.w1(i6).o4(mvdVar.users, false);
                                                        rd7.w1(i6).h4(mvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        d65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d65Var2.f && d65Var2.g == i52) {
                                                    d65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ttd ttdVar = (ttd) obj;
                                            bvb bvbVar2 = (bvb) obj2;
                                            String str3 = d65Var2.b;
                                            if (d65Var2.f && d65Var2.j == i52) {
                                                d65Var2.k = -1;
                                                if (ttdVar == null || (vpbVar = ttdVar.response) == null) {
                                                    StringBuilder p = qm8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(bvbVar2 != null ? Integer.valueOf(bvbVar2.code) : "none");
                                                    xc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d65Var2.a(y8i.c(vpbVar.data));
                                                    } catch (Exception e) {
                                                        xc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b65 b65Var = d65Var2.m;
                                                    if (d65Var2.f) {
                                                        pm.r(b65Var);
                                                        pm.i3(b65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d65Var2.c();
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
        this.m = new Runnable(this) { // from class: b65
            public final /* synthetic */ d65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final d65 d65Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = d65Var.a;
                        if (d65Var.f) {
                            StringBuilder m = dja.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(d65Var.b);
                            m.append(" no answer in 45000 ms");
                            xc4.b(m.toString());
                            d65Var.g++;
                            if (d65Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d65Var.i, true);
                                d65Var.i = -1;
                            }
                            d65Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d65Var.a;
                        if (d65Var.f && d65Var.k < 0) {
                            final int i4 = d65Var.j + 1;
                            d65Var.j = i4;
                            jne jneVar = new jne();
                            jneVar.endpoint = "/api/v3/traces";
                            jneVar.query = "msg_hash=" + Uri.encode(d65Var.b) + "&include_actions=false";
                            d65Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(jneVar, new mc(b3), new qjf() { // from class: c65
                                @Override // qjf
                                public final void a(Object obj, Object obj2) {
                                    vpb vpbVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    d65 d65Var2 = d65Var;
                                    switch (b5) {
                                        case 0:
                                            mvd mvdVar = (mvd) obj;
                                            bvb bvbVar = (bvb) obj2;
                                            if (d65Var2.f && d65Var2.g == i52) {
                                                d65Var2.i = -1;
                                                pm.r(d65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(mvdVar == null ? "none" : Integer.valueOf(mvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(bvbVar != null ? Integer.valueOf(bvbVar.code) : "none");
                                                xc4.b(sb.toString());
                                                if (bvbVar == null && mvdVar != null) {
                                                    x45 x45Var3 = d65Var2.d;
                                                    c cVar = x45Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x45Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(mvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = mvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        rd7.w1(i6).o4(mvdVar.users, false);
                                                        rd7.w1(i6).h4(mvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        d65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d65Var2.f && d65Var2.g == i52) {
                                                    d65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ttd ttdVar = (ttd) obj;
                                            bvb bvbVar2 = (bvb) obj2;
                                            String str3 = d65Var2.b;
                                            if (d65Var2.f && d65Var2.j == i52) {
                                                d65Var2.k = -1;
                                                if (ttdVar == null || (vpbVar = ttdVar.response) == null) {
                                                    StringBuilder p = qm8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(bvbVar2 != null ? Integer.valueOf(bvbVar2.code) : "none");
                                                    xc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d65Var2.a(y8i.c(vpbVar.data));
                                                    } catch (Exception e) {
                                                        xc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b65 b65Var = d65Var2.m;
                                                    if (d65Var2.f) {
                                                        pm.r(b65Var);
                                                        pm.i3(b65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d65Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, rd7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d65Var.f) {
                            final int i5 = d65Var.g + 1;
                            d65Var.g = i5;
                            goe goeVar = new goe();
                            goeVar.msg_hash = new ArrayList<>();
                            goeVar.msg_hash.add(d65Var.b);
                            pm.i3(d65Var.l, 45000L);
                            d65Var.i = ConnectionsManager.getInstance(d65Var.a).sendRequestTyped(goeVar, new mc(b3), new qjf() { // from class: c65
                                @Override // qjf
                                public final void a(Object obj, Object obj2) {
                                    vpb vpbVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    d65 d65Var2 = d65Var;
                                    switch (b5) {
                                        case 0:
                                            mvd mvdVar = (mvd) obj;
                                            bvb bvbVar = (bvb) obj2;
                                            if (d65Var2.f && d65Var2.g == i52) {
                                                d65Var2.i = -1;
                                                pm.r(d65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(mvdVar == null ? "none" : Integer.valueOf(mvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(bvbVar != null ? Integer.valueOf(bvbVar.code) : "none");
                                                xc4.b(sb.toString());
                                                if (bvbVar == null && mvdVar != null) {
                                                    x45 x45Var3 = d65Var2.d;
                                                    c cVar = x45Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x45Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(mvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = mvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        rd7.w1(i6).o4(mvdVar.users, false);
                                                        rd7.w1(i6).h4(mvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        d65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d65Var2.f && d65Var2.g == i52) {
                                                    d65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ttd ttdVar = (ttd) obj;
                                            bvb bvbVar2 = (bvb) obj2;
                                            String str3 = d65Var2.b;
                                            if (d65Var2.f && d65Var2.j == i52) {
                                                d65Var2.k = -1;
                                                if (ttdVar == null || (vpbVar = ttdVar.response) == null) {
                                                    StringBuilder p = qm8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(bvbVar2 != null ? Integer.valueOf(bvbVar2.code) : "none");
                                                    xc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d65Var2.a(y8i.c(vpbVar.data));
                                                    } catch (Exception e) {
                                                        xc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b65 b65Var = d65Var2.m;
                                                    if (d65Var2.f) {
                                                        pm.r(b65Var);
                                                        pm.i3(b65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d65Var2.c();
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
        this.n = new Runnable(this) { // from class: b65
            public final /* synthetic */ d65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final d65 d65Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = d65Var.a;
                        if (d65Var.f) {
                            StringBuilder m = dja.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(d65Var.b);
                            m.append(" no answer in 45000 ms");
                            xc4.b(m.toString());
                            d65Var.g++;
                            if (d65Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(d65Var.i, true);
                                d65Var.i = -1;
                            }
                            d65Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = d65Var.a;
                        if (d65Var.f && d65Var.k < 0) {
                            final int i4 = d65Var.j + 1;
                            d65Var.j = i4;
                            jne jneVar = new jne();
                            jneVar.endpoint = "/api/v3/traces";
                            jneVar.query = "msg_hash=" + Uri.encode(d65Var.b) + "&include_actions=false";
                            d65Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(jneVar, new mc(b32), new qjf() { // from class: c65
                                @Override // qjf
                                public final void a(Object obj, Object obj2) {
                                    vpb vpbVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    d65 d65Var2 = d65Var;
                                    switch (b5) {
                                        case 0:
                                            mvd mvdVar = (mvd) obj;
                                            bvb bvbVar = (bvb) obj2;
                                            if (d65Var2.f && d65Var2.g == i52) {
                                                d65Var2.i = -1;
                                                pm.r(d65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(mvdVar == null ? "none" : Integer.valueOf(mvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(bvbVar != null ? Integer.valueOf(bvbVar.code) : "none");
                                                xc4.b(sb.toString());
                                                if (bvbVar == null && mvdVar != null) {
                                                    x45 x45Var3 = d65Var2.d;
                                                    c cVar = x45Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x45Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(mvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = mvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        rd7.w1(i6).o4(mvdVar.users, false);
                                                        rd7.w1(i6).h4(mvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        d65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d65Var2.f && d65Var2.g == i52) {
                                                    d65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ttd ttdVar = (ttd) obj;
                                            bvb bvbVar2 = (bvb) obj2;
                                            String str3 = d65Var2.b;
                                            if (d65Var2.f && d65Var2.j == i52) {
                                                d65Var2.k = -1;
                                                if (ttdVar == null || (vpbVar = ttdVar.response) == null) {
                                                    StringBuilder p = qm8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(bvbVar2 != null ? Integer.valueOf(bvbVar2.code) : "none");
                                                    xc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d65Var2.a(y8i.c(vpbVar.data));
                                                    } catch (Exception e) {
                                                        xc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b65 b65Var = d65Var2.m;
                                                    if (d65Var2.f) {
                                                        pm.r(b65Var);
                                                        pm.i3(b65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d65Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, rd7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (d65Var.f) {
                            final int i5 = d65Var.g + 1;
                            d65Var.g = i5;
                            goe goeVar = new goe();
                            goeVar.msg_hash = new ArrayList<>();
                            goeVar.msg_hash.add(d65Var.b);
                            pm.i3(d65Var.l, 45000L);
                            d65Var.i = ConnectionsManager.getInstance(d65Var.a).sendRequestTyped(goeVar, new mc(b32), new qjf() { // from class: c65
                                @Override // qjf
                                public final void a(Object obj, Object obj2) {
                                    vpb vpbVar;
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    d65 d65Var2 = d65Var;
                                    switch (b5) {
                                        case 0:
                                            mvd mvdVar = (mvd) obj;
                                            bvb bvbVar = (bvb) obj2;
                                            if (d65Var2.f && d65Var2.g == i52) {
                                                d65Var2.i = -1;
                                                pm.r(d65Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(d65Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(d65Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(mvdVar == null ? "none" : Integer.valueOf(mvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(bvbVar != null ? Integer.valueOf(bvbVar.code) : "none");
                                                xc4.b(sb.toString());
                                                if (bvbVar == null && mvdVar != null) {
                                                    x45 x45Var3 = d65Var2.d;
                                                    c cVar = x45Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = x45Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(mvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = mvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        rd7.w1(i6).o4(mvdVar.users, false);
                                                        rd7.w1(i6).h4(mvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        d65Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (d65Var2.f && d65Var2.g == i52) {
                                                    d65Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ttd ttdVar = (ttd) obj;
                                            bvb bvbVar2 = (bvb) obj2;
                                            String str3 = d65Var2.b;
                                            if (d65Var2.f && d65Var2.j == i52) {
                                                d65Var2.k = -1;
                                                if (ttdVar == null || (vpbVar = ttdVar.response) == null) {
                                                    StringBuilder p = qm8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(bvbVar2 != null ? Integer.valueOf(bvbVar2.code) : "none");
                                                    xc4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = d65Var2.a(y8i.c(vpbVar.data));
                                                    } catch (Exception e) {
                                                        xc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    b65 b65Var = d65Var2.m;
                                                    if (d65Var2.f) {
                                                        pm.r(b65Var);
                                                        pm.i3(b65Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    d65Var2.c();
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
        this.d = x45Var;
        this.e = x45Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        u55 u55Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            xc4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = qm8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            s98.q(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = qm8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        qm8.A(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        xc4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        x45 x45Var = this.e;
        c cVar = x45Var.a;
        TL_wallet.walletTransaction wallettransaction = x45Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        s98.r(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (u55Var = cVar.o) != null) {
            u55Var.i(wallettransaction);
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
            pm.i3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        pm.r(this.n);
        pm.r(this.l);
        pm.r(this.m);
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
