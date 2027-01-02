// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ad7 {
    public final long a;
    public boolean e;
    public final /* synthetic */ rd7 h;
    public final ArrayList b = new ArrayList();
    public boolean c = true;
    public boolean d = false;
    public int f = -1;
    public int g = -1;

    public ad7(rd7 rd7Var, long j) {
        this.h = rd7Var;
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
        rd7 rd7Var = this.h;
        if (j < 0) {
            ree reeVar = new ree();
            reeVar.filter = new jhc((byte) 0);
            reeVar.add_offset = i;
            reeVar.limit = i2;
            reeVar.offset_id = 0;
            reeVar.q = "";
            reeVar.peer = rd7Var.n1(j);
            rd7Var.getConnectionsManager().sendRequest(reeVar, new RequestDelegate(this) { // from class: zc7
                public final /* synthetic */ ad7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    switch (b) {
                        case 0:
                            if (bvbVar == null) {
                                qsd qsdVar = (qsd) tLObject;
                                ad7 ad7Var = this.b;
                                ad7Var.h.getMessagesStorage().s1(qsdVar.users, null, true, true);
                                pm.h3(new kq1(ad7Var, qsdVar, i, i2, (byte) 9));
                                break;
                            }
                            break;
                        default:
                            if (bvbVar == null) {
                                und undVar = (und) tLObject;
                                ad7 ad7Var2 = this.b;
                                ad7Var2.h.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                                pm.h3(new kq1(ad7Var2, undVar, i, i2, (byte) 8));
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        w8d b22 = rd7Var.b2(Long.valueOf(j));
        if (b22 == null) {
            this.e = false;
            return;
        }
        hle hleVar = new hle();
        hleVar.offset = i;
        hleVar.limit = i2;
        hleVar.max_id = 0L;
        hleVar.user_id = rd7Var.u1(b22);
        rd7Var.getConnectionsManager().sendRequest(hleVar, new RequestDelegate(this) { // from class: zc7
            public final /* synthetic */ ad7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                switch (b2) {
                    case 0:
                        if (bvbVar == null) {
                            qsd qsdVar = (qsd) tLObject;
                            ad7 ad7Var = this.b;
                            ad7Var.h.getMessagesStorage().s1(qsdVar.users, null, true, true);
                            pm.h3(new kq1(ad7Var, qsdVar, i, i2, (byte) 9));
                            break;
                        }
                        break;
                    default:
                        if (bvbVar == null) {
                            und undVar = (und) tLObject;
                            ad7 ad7Var2 = this.b;
                            ad7Var2.h.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                            pm.h3(new kq1(ad7Var2, undVar, i, i2, (byte) 8));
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
                this.h.getNotificationCenter().k(jq7.k3, this);
            }
        }
    }

    public final void d(int i, int i2, qsd qsdVar) {
        boolean z = this.d;
        this.e = false;
        this.d = true;
        this.c = false;
        int max = Math.max(qsdVar.count, qsdVar.photos.size());
        qsdVar.count = max;
        ArrayList arrayList = this.b;
        boolean z2 = max != arrayList.size() || i + i2 > arrayList.size();
        if (!z2) {
            int i3 = 0;
            while (true) {
                if (i3 >= qsdVar.photos.size()) {
                    break;
                }
                int i4 = i + i3;
                if (arrayList.get(i4) != null && ((TLRPC.Photo) arrayList.get(i4)).id != qsdVar.photos.get(i3).id) {
                    z2 = true;
                    break;
                }
                i3++;
            }
        }
        if (z2) {
            arrayList.clear();
            for (int i5 = 0; i5 < qsdVar.count; i5++) {
                int i6 = i5 - i;
                arrayList.add((i6 < 0 || i6 >= qsdVar.photos.size()) ? null : qsdVar.photos.get(i6));
            }
        } else {
            for (int i7 = 0; i7 < qsdVar.photos.size(); i7++) {
                arrayList.set(i + i7, qsdVar.photos.get(i7));
            }
        }
        g();
        this.h.getNotificationCenter().k(jq7.k3, this);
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
            this.h.getNotificationCenter().k(jq7.k3, this);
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
        this.h.getMessagesStorage().a.b(new yc7(this, (byte) 1));
    }
}
