// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qi7 {
    public final long a;
    public boolean e;
    public final /* synthetic */ gj7 h;
    public final ArrayList b = new ArrayList();
    public boolean c = true;
    public boolean d = false;
    public int f = -1;
    public int g = -1;

    public qi7(gj7 gj7Var, long j) {
        this.h = gj7Var;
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
        gj7 gj7Var = this.h;
        if (j < 0) {
            n2e n2eVar = new n2e();
            n2eVar.filter = new bgc((byte) 0);
            n2eVar.add_offset = i;
            n2eVar.limit = i2;
            n2eVar.offset_id = 0;
            n2eVar.q = "";
            n2eVar.peer = gj7Var.n1(j);
            gj7Var.getConnectionsManager().sendRequest(n2eVar, new RequestDelegate(this) { // from class: pi7
                public final /* synthetic */ qi7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            if (tL_error == null) {
                                wgd wgdVar = (wgd) tLObject;
                                qi7 qi7Var = this.b;
                                qi7Var.h.getMessagesStorage().r1(wgdVar.users, null, true, true);
                                nm.h3(new ir1(qi7Var, wgdVar, i, i2, (byte) 8));
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                pcd pcdVar = (pcd) tLObject;
                                qi7 qi7Var2 = this.b;
                                qi7Var2.h.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                                nm.h3(new ir1(qi7Var2, pcdVar, i, i2, (byte) 9));
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        qzc b22 = gj7Var.b2(Long.valueOf(j));
        if (b22 == null) {
            this.e = false;
            return;
        }
        b9e b9eVar = new b9e();
        b9eVar.offset = i;
        b9eVar.limit = i2;
        b9eVar.max_id = 0L;
        b9eVar.user_id = gj7Var.u1(b22);
        gj7Var.getConnectionsManager().sendRequest(b9eVar, new RequestDelegate(this) { // from class: pi7
            public final /* synthetic */ qi7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        if (tL_error == null) {
                            wgd wgdVar = (wgd) tLObject;
                            qi7 qi7Var = this.b;
                            qi7Var.h.getMessagesStorage().r1(wgdVar.users, null, true, true);
                            nm.h3(new ir1(qi7Var, wgdVar, i, i2, (byte) 8));
                            break;
                        }
                        break;
                    default:
                        if (tL_error == null) {
                            pcd pcdVar = (pcd) tLObject;
                            qi7 qi7Var2 = this.b;
                            qi7Var2.h.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                            nm.h3(new ir1(qi7Var2, pcdVar, i, i2, (byte) 9));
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
                this.h.getNotificationCenter().k(yv7.k3, this);
            }
        }
    }

    public final void d(int i, int i2, wgd wgdVar) {
        boolean z = this.d;
        this.e = false;
        this.d = true;
        this.c = false;
        int max = Math.max(wgdVar.count, wgdVar.photos.size());
        wgdVar.count = max;
        ArrayList arrayList = this.b;
        boolean z2 = max != arrayList.size() || i + i2 > arrayList.size();
        if (!z2) {
            int i3 = 0;
            while (true) {
                if (i3 >= wgdVar.photos.size()) {
                    break;
                }
                int i4 = i + i3;
                if (arrayList.get(i4) != null && ((TLRPC.Photo) arrayList.get(i4)).id != wgdVar.photos.get(i3).id) {
                    z2 = true;
                    break;
                }
                i3++;
            }
        }
        if (z2) {
            arrayList.clear();
            for (int i5 = 0; i5 < wgdVar.count; i5++) {
                int i6 = i5 - i;
                arrayList.add((i6 < 0 || i6 >= wgdVar.photos.size()) ? null : wgdVar.photos.get(i6));
            }
        } else {
            for (int i7 = 0; i7 < wgdVar.photos.size(); i7++) {
                arrayList.set(i + i7, wgdVar.photos.get(i7));
            }
        }
        g();
        this.h.getNotificationCenter().k(yv7.k3, this);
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
            this.h.getNotificationCenter().k(yv7.k3, this);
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
        this.h.getMessagesStorage().a.b(new oi7(this, (byte) 1));
    }
}
