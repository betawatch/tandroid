// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pf7 {
    public final long a;
    public boolean e;
    public final /* synthetic */ gg7 h;
    public final ArrayList b = new ArrayList();
    public boolean c = true;
    public boolean d = false;
    public int f = -1;
    public int g = -1;

    public pf7(gg7 gg7Var, long j) {
        this.h = gg7Var;
        this.a = j;
    }

    public final void a(final int i, final int i2) {
        if (this.e || i2 <= 0 || i < 0) {
            return;
        }
        if (i2 == this.g && i == this.f) {
            return;
        }
        final byte b = 1;
        this.e = true;
        this.f = i;
        this.g = i2;
        long j = this.a;
        final byte b2 = 0;
        gg7 gg7Var = this.h;
        if (j < 0) {
            lee leeVar = new lee();
            leeVar.filter = new ric((byte) 0);
            leeVar.add_offset = i;
            leeVar.limit = i2;
            leeVar.offset_id = 0;
            leeVar.q = "";
            leeVar.peer = gg7Var.n1(j);
            gg7Var.getConnectionsManager().sendRequest(leeVar, new RequestDelegate(this) { // from class: of7
                public final /* synthetic */ pf7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    switch (b) {
                        case 0:
                            if (jxbVar == null) {
                                ksd ksdVar = (ksd) tLObject;
                                pf7 pf7Var = this.b;
                                pf7Var.h.getMessagesStorage().s1(ksdVar.users, null, true, true);
                                pm.h3(new rq1(pf7Var, ksdVar, i, i2, (byte) 9));
                                break;
                            }
                            break;
                        default:
                            if (jxbVar == null) {
                                pnd pndVar = (pnd) tLObject;
                                pf7 pf7Var2 = this.b;
                                pf7Var2.h.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                                pm.h3(new rq1(pf7Var2, pndVar, i, i2, (byte) 8));
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        s8d b22 = gg7Var.b2(Long.valueOf(j));
        if (b22 == null) {
            this.e = false;
            return;
        }
        zke zkeVar = new zke();
        zkeVar.offset = i;
        zkeVar.limit = i2;
        zkeVar.max_id = 0L;
        zkeVar.user_id = gg7Var.u1(b22);
        gg7Var.getConnectionsManager().sendRequest(zkeVar, new RequestDelegate(this) { // from class: of7
            public final /* synthetic */ pf7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                switch (b2) {
                    case 0:
                        if (jxbVar == null) {
                            ksd ksdVar = (ksd) tLObject;
                            pf7 pf7Var = this.b;
                            pf7Var.h.getMessagesStorage().s1(ksdVar.users, null, true, true);
                            pm.h3(new rq1(pf7Var, ksdVar, i, i2, (byte) 9));
                            break;
                        }
                        break;
                    default:
                        if (jxbVar == null) {
                            pnd pndVar = (pnd) tLObject;
                            pf7 pf7Var2 = this.b;
                            pf7Var2.h.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                            pm.h3(new rq1(pf7Var2, pndVar, i, i2, (byte) 8));
                            break;
                        }
                        break;
                }
            }
        });
    }

    public final void b(int i, boolean z) {
        ArrayList arrayList = this.b;
        int i2 = 0;
        if (arrayList.isEmpty()) {
            a(0, 80);
            return;
        }
        if (i < 0) {
            i += arrayList.size();
        }
        if (i >= arrayList.size()) {
            i -= arrayList.size();
        }
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (arrayList.get(i3) == null) {
                if (z) {
                    while (arrayList.get(i) != null) {
                        i++;
                        if (i >= arrayList.size()) {
                            i = 0;
                        }
                    }
                    while (i2 <= 80) {
                        int i4 = i + i2;
                        if (i4 >= arrayList.size() || arrayList.get(i4) != null) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i2 > 0) {
                        a(i, i2);
                        return;
                    }
                    return;
                }
                while (arrayList.get(i) != null) {
                    i--;
                    if (i < 0) {
                        i = arrayList.size() - 1;
                    }
                }
                while (i2 <= 80) {
                    int i5 = i - i2;
                    if (i5 < 0 || arrayList.get(i5) != null) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    a(i - i2, i2);
                    return;
                }
                return;
            }
        }
    }

    public final void c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                arrayList.add(0, (TLRPC.Photo) arrayList.remove(i));
                g();
                this.h.getNotificationCenter().k(ws7.k3, this);
            }
        }
    }

    public final void d(int i, int i2, ksd ksdVar) {
        boolean z = this.d;
        this.e = false;
        this.d = true;
        this.c = false;
        int max = Math.max(ksdVar.count, ksdVar.photos.size());
        ksdVar.count = max;
        ArrayList arrayList = this.b;
        boolean z2 = max != arrayList.size() || i + i2 > arrayList.size();
        if (!z2) {
            int i3 = 0;
            while (true) {
                if (i3 >= ksdVar.photos.size()) {
                    break;
                }
                int i4 = i + i3;
                if (arrayList.get(i4) != null && ((TLRPC.Photo) arrayList.get(i4)).id != ksdVar.photos.get(i3).id) {
                    z2 = true;
                    break;
                }
                i3++;
            }
        }
        if (z2) {
            arrayList.clear();
            for (int i5 = 0; i5 < ksdVar.count; i5++) {
                int i6 = i5 - i;
                arrayList.add((i6 < 0 || i6 >= ksdVar.photos.size()) ? null : ksdVar.photos.get(i6));
            }
        } else {
            for (int i7 = 0; i7 < ksdVar.photos.size(); i7++) {
                arrayList.set(i + i7, ksdVar.photos.get(i7));
            }
        }
        g();
        this.h.getNotificationCenter().k(ws7.k3, this);
        if (z || i != 0 || i2 >= arrayList.size() || arrayList.size() - i2 <= 80) {
            return;
        }
        a(arrayList.size() - 80, 80);
    }

    public final void e(long j) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(i);
            if (photo != null && photo.id == j) {
                arrayList.remove(i);
                i--;
                z = true;
            }
            i++;
        }
        if (z) {
            g();
            this.h.getNotificationCenter().k(ws7.k3, this);
        }
    }

    public final void f() {
        this.b.clear();
        this.f = -1;
        this.g = -1;
        this.c = true;
        g();
    }

    public final void g() {
        this.h.getMessagesStorage().a.b(new nf7(this, (byte) 1));
    }
}
