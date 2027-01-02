// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u55 {
    public String e;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public long l;
    public String m;
    public final /* synthetic */ c o;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public String f = "";
    public int n = -1;

    public u55(c cVar) {
        this.o = cVar;
        this.e = cVar.A();
    }

    public final void a() {
        if (this.n >= 0) {
            ConnectionsManager.getInstance(this.o.a).cancelRequest(this.n, true);
            this.n = -1;
        }
        if (this.j) {
            this.g = false;
            this.h = false;
        }
        this.j = false;
        this.i = false;
        this.k = false;
    }

    public final void b() {
        a();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.f = "";
        this.g = false;
        this.h = false;
        this.m = null;
        h();
    }

    public final boolean c(String str) {
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (c.b(((bvd) obj).address, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d() {
        if (this.j) {
            this.k = true;
        } else {
            a();
            g(true);
        }
    }

    public final boolean e(String str) {
        bvd bvdVar;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
            if (!wallettransaction.failed && (bvdVar = wallettransaction.nft) != null && c.b(bvdVar.address, str)) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (this.i || this.g) {
            return;
        }
        g(!this.h);
    }

    public final void g(final boolean z) {
        if (TextUtils.isEmpty(this.e)) {
            return;
        }
        doe doeVar = new doe();
        String str = z ? "" : this.f;
        doeVar.offset = str;
        doeVar.limit = TextUtils.isEmpty(str) ? 5 : 20;
        this.i = true;
        this.j = z;
        this.m = null;
        h();
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.n = ConnectionsManager.getInstance(this.o.a).sendRequestTyped(doeVar, new mc((byte) 0), new qjf() { // from class: t55
            @Override // qjf
            public final void a(Object obj, Object obj2) {
                cvd cvdVar = (cvd) obj;
                bvb bvbVar = (bvb) obj2;
                u55 u55Var = u55.this;
                ArrayList arrayList = u55Var.b;
                ArrayList arrayList2 = u55Var.c;
                u55Var.n = -1;
                u55Var.j = false;
                u55Var.i = false;
                boolean z2 = z;
                if (cvdVar != null) {
                    if (z2) {
                        arrayList.clear();
                        u55Var.l = elapsedRealtime;
                    }
                    ArrayList<bvd> arrayList3 = cvdVar.items;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        bvd bvdVar = arrayList3.get(i);
                        i++;
                        bvd bvdVar2 = bvdVar;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList.size()) {
                                arrayList.add(bvdVar2);
                                break;
                            } else {
                                if (c.b(((bvd) arrayList.get(i2)).address, bvdVar2.address)) {
                                    arrayList.set(i2, bvdVar2);
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    String str2 = cvdVar.next_offset;
                    u55Var.f = str2;
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    u55Var.g = isEmpty;
                    u55Var.h = true;
                    if (isEmpty) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList2.get(size2);
                            if (!wallettransaction.pending && !wallettransaction.failed) {
                                String str3 = wallettransaction.nft.address;
                                int size3 = arrayList.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= size3) {
                                        arrayList2.remove(size2);
                                        break;
                                    }
                                    Object obj3 = arrayList.get(i3);
                                    i3++;
                                    if (c.b(((bvd) obj3).address, str3)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    u55Var.k();
                } else {
                    if (z2) {
                        u55Var.g = false;
                        u55Var.h = false;
                    }
                    u55Var.m = bvbVar == null ? "Could not load collectibles" : bvbVar.text;
                }
                if (u55Var.k) {
                    u55Var.k = false;
                    u55Var.d();
                    if (u55Var.i) {
                        return;
                    }
                }
                u55Var.h();
            }
        });
    }

    public final void h() {
        ArrayList arrayList = new ArrayList(this.d);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final void i(TL_wallet.walletTransaction wallettransaction) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((TL_wallet.walletTransaction) obj) == wallettransaction) {
                if (wallettransaction.failed) {
                    String str = wallettransaction.nft.address;
                    ArrayList arrayList2 = this.b;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            arrayList2.add(0, wallettransaction.nft);
                            break;
                        }
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        if (c.b(((bvd) obj2).address, str)) {
                            break;
                        }
                    }
                }
                k();
                h();
                return;
            }
        }
    }

    public final void j(kxc kxcVar) {
        if (kxcVar == null || TextUtils.isEmpty(kxcVar.slug)) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bvd bvdVar = (bvd) obj;
            cwc cwcVar = bvdVar.gift;
            if ((cwcVar instanceof kxc) && cwcVar != kxcVar && TextUtils.equals(((kxc) cwcVar).slug, kxcVar.slug)) {
                c.T(bvdVar.gift, kxcVar);
                bvdVar.gift = kxcVar;
                z = true;
            }
        }
        if (z) {
            h();
        }
    }

    public final void k() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            bvd bvdVar = (bvd) obj;
            ArrayList arrayList3 = this.c;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    arrayList.add(bvdVar);
                    break;
                }
                Object obj2 = arrayList3.get(i2);
                i2++;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                if (wallettransaction.failed || !c.b(wallettransaction.nft.address, bvdVar.address)) {
                }
            }
        }
    }
}
