// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class qza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0b b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ qza(l0b l0bVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = l0bVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        char c = 1;
        TLObject tLObject = this.c;
        final l0b l0bVar = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                int i = l0bVar.a;
                l0bVar.x = false;
                if (tLObject instanceof trd) {
                    trd trdVar = (trd) tLObject;
                    gg7.w1(i).o4(trdVar.users, false);
                    gg7.w1(i).h4(trdVar.chats, false);
                    l0bVar.v.addAll(trdVar.subscriptions);
                    l0bVar.y = (trdVar.flags & 4) == 0;
                    l0bVar.w = trdVar.subscriptions_next_offset;
                    l0bVar.j0(trdVar.balance);
                    ws7.f(i).k(ws7.G3, new Object[0]);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        if (obj instanceof jyc) {
                            jyc jycVar = (jyc) obj;
                            arrayList.add(jycVar);
                            if (jycVar.store_product != null && !n21.b()) {
                                arrayList2.add(jycVar);
                                jycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    l0bVar.i = true;
                }
                l0bVar.j = arrayList;
                l0bVar.h = false;
                ws7.f(l0bVar.a).k(ws7.B3, new Object[0]);
                if (!arrayList2.isEmpty()) {
                    final char c2 = c == true ? 1 : 0;
                    Runnable runnable = new Runnable() { // from class: rya
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = c2;
                            final ArrayList arrayList4 = arrayList2;
                            final l0b l0bVar2 = l0bVar;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                        k5 k5Var = new k5();
                                        k5Var.b = "inapp";
                                        k5Var.a = ((byc) arrayList4.get(i3)).store_product;
                                        arrayList5.add(k5Var.a());
                                    }
                                    wj0.h().o(arrayList5, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b5 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList6 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b6 = b5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7 = arrayList6;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar4 = l0bVar3;
                                                            switch (b6) {
                                                                case 0:
                                                                    int i4 = zj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList7.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList7.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList7.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar4.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar4.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar4.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar4.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList7.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList7.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList7.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar4.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar4.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar4.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar4.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList7.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList7.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList7.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar4.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar4.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar4.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar4.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b6 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b62 = b6;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = zj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList72.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList72.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList72.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b62 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = zj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList72.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList72.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList72.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    ArrayList arrayList6 = new ArrayList();
                                    while (b4 < arrayList4.size()) {
                                        k5 k5Var2 = new k5();
                                        k5Var2.b = "inapp";
                                        k5Var2.a = ((jyc) arrayList4.get(b4)).store_product;
                                        arrayList6.add(k5Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    wj0.h().o(arrayList6, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b62 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = zj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList72.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList72.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList72.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b6 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b62 = b6;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = zj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList72.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList72.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList72.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b62 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = zj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList72.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList72.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList72.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    ArrayList arrayList7 = new ArrayList();
                                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                        k5 k5Var3 = new k5();
                                        k5Var3.b = "inapp";
                                        k5Var3.a = ((ayc) arrayList4.get(i4)).store_product;
                                        arrayList7.add(k5Var3.a());
                                    }
                                    final byte b6 = 2;
                                    wj0.h().o(arrayList7, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b62 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList72.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList72.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList72.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar.currency = a.c;
                                                                                    aycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar2 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar2 != null && aycVar2.loadingStorePrice) {
                                                                                    aycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    if (!wj0.h().j()) {
                        wj0.h().i.add(runnable);
                        break;
                    } else {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 2:
                int i3 = l0bVar.a;
                l0bVar.A = false;
                if (tLObject instanceof trd) {
                    trd trdVar2 = (trd) tLObject;
                    gg7.w1(i3).o4(trdVar2.users, false);
                    gg7.w1(i3).h4(trdVar2.chats, false);
                    l0bVar.z.addAll(trdVar2.subscriptions);
                    l0bVar.j0(trdVar2.balance);
                    ws7.f(i3).k(ws7.G3, new Object[0]);
                    break;
                }
                break;
            case 3:
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList6 = ((Vector) tLObject).objects;
                    int size2 = arrayList6.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList6.get(i4);
                        i4++;
                        if (obj2 instanceof ayc) {
                            ayc aycVar = (ayc) obj2;
                            arrayList4.add(aycVar);
                            if (aycVar.store_product != null && !n21.b()) {
                                arrayList5.add(aycVar);
                                aycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    l0bVar.l = true;
                }
                l0bVar.m = arrayList4;
                l0bVar.k = false;
                ws7.f(l0bVar.a).k(ws7.C3, new Object[0]);
                if (!arrayList5.isEmpty()) {
                    final byte b3 = 2;
                    Runnable runnable2 = new Runnable() { // from class: rya
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            final ArrayList arrayList42 = arrayList5;
                            final l0b l0bVar2 = l0bVar;
                            final byte b4 = 0;
                            switch (b32) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        k5 k5Var = new k5();
                                        k5Var.b = "inapp";
                                        k5Var.a = ((byc) arrayList42.get(i32)).store_product;
                                        arrayList52.add(k5Var.a());
                                    }
                                    wj0.h().o(arrayList52, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList62 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList62;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    ArrayList arrayList62 = new ArrayList();
                                    while (b4 < arrayList42.size()) {
                                        k5 k5Var2 = new k5();
                                        k5Var2.b = "inapp";
                                        k5Var2.a = ((jyc) arrayList42.get(b4)).store_product;
                                        arrayList62.add(k5Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    wj0.h().o(arrayList62, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = zj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    ArrayList arrayList7 = new ArrayList();
                                    for (int i42 = 0; i42 < arrayList42.size(); i42++) {
                                        k5 k5Var3 = new k5();
                                        k5Var3.b = "inapp";
                                        k5Var3.a = ((ayc) arrayList42.get(i42)).store_product;
                                        arrayList7.add(k5Var3.a());
                                    }
                                    final byte b6 = 2;
                                    wj0.h().o(arrayList7, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar.currency = a2.c;
                                                                                    bycVar.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar2 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar2 != null && bycVar2.loadingStorePrice) {
                                                                                    bycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    if (!wj0.h().j()) {
                        wj0.h().i.add(runnable2);
                        break;
                    } else {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 4:
                gg7.w1(l0bVar.a).d4((g8d) tLObject, false);
                break;
            default:
                ArrayList arrayList7 = new ArrayList();
                final ArrayList arrayList8 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList9 = ((Vector) tLObject).objects;
                    int size3 = arrayList9.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList9.get(i5);
                        i5++;
                        if (obj3 instanceof byc) {
                            byc bycVar = (byc) obj3;
                            arrayList7.add(bycVar);
                            if (bycVar.store_product != null && !n21.b()) {
                                arrayList8.add(bycVar);
                                bycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    l0bVar.o = true;
                }
                l0bVar.p = arrayList7;
                l0bVar.n = false;
                ws7.f(l0bVar.a).k(ws7.D3, new Object[0]);
                if (!arrayList8.isEmpty()) {
                    Runnable runnable3 = new Runnable() { // from class: rya
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b2;
                            final ArrayList arrayList42 = arrayList8;
                            final l0b l0bVar2 = l0bVar;
                            final byte b4 = 0;
                            switch (b32) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        k5 k5Var = new k5();
                                        k5Var.b = "inapp";
                                        k5Var.a = ((byc) arrayList42.get(i32)).store_product;
                                        arrayList52.add(k5Var.a());
                                    }
                                    wj0.h().o(arrayList52, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    ArrayList arrayList62 = new ArrayList();
                                    while (b4 < arrayList42.size()) {
                                        k5 k5Var2 = new k5();
                                        k5Var2.b = "inapp";
                                        k5Var2.a = ((jyc) arrayList42.get(b4)).store_product;
                                        arrayList62.add(k5Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    wj0.h().o(arrayList62, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    ArrayList arrayList72 = new ArrayList();
                                    for (int i42 = 0; i42 < arrayList42.size(); i42++) {
                                        k5 k5Var3 = new k5();
                                        k5Var3.b = "inapp";
                                        k5Var3.a = ((ayc) arrayList42.get(i42)).store_product;
                                        arrayList72.add(k5Var3.a());
                                    }
                                    final byte b6 = 2;
                                    wj0.h().o(arrayList72, new vj0() { // from class: eza
                                        @Override // vj0
                                        public final void d(final zj0 zj0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final l0b l0bVar3 = l0bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList722.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList722.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList722.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final l0b l0bVar4 = l0bVar2;
                                                    final ArrayList arrayList722 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList722;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList7222.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList7222.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList7222.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList7222.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList7222.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList7222.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final l0b l0bVar5 = l0bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: tya
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ayc aycVar2;
                                                            wt8 a;
                                                            byc bycVar2;
                                                            wt8 a2;
                                                            jyc jycVar2;
                                                            double d;
                                                            wt8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList82;
                                                            List list2 = list;
                                                            zj0 zj0Var2 = zj0Var;
                                                            l0b l0bVar42 = l0bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = zj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                zt8 zt8Var = (zt8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList7222.size()) {
                                                                                        aycVar2 = null;
                                                                                    } else if (((ayc) arrayList7222.get(i6)).store_product.equals(zt8Var.c)) {
                                                                                        aycVar2 = (ayc) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (aycVar2 != null && (a = zt8Var.a()) != null) {
                                                                                    aycVar2.currency = a.c;
                                                                                    aycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    aycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.m != null) {
                                                                            for (int i7 = 0; i7 < l0bVar42.m.size(); i7++) {
                                                                                ayc aycVar22 = (ayc) l0bVar42.m.get(i7);
                                                                                if (aycVar22 != null && aycVar22.loadingStorePrice) {
                                                                                    aycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = zj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                zt8 zt8Var2 = (zt8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList7222.size()) {
                                                                                        bycVar2 = null;
                                                                                    } else if (((byc) arrayList7222.get(i10)).store_product.equals(zt8Var2.c)) {
                                                                                        bycVar2 = (byc) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (bycVar2 != null && (a2 = zt8Var2.a()) != null) {
                                                                                    bycVar2.currency = a2.c;
                                                                                    bycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(bycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    bycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (l0bVar42.p != null) {
                                                                            for (int i11 = 0; i11 < l0bVar42.p.size(); i11++) {
                                                                                byc bycVar22 = (byc) l0bVar42.p.get(i11);
                                                                                if (bycVar22 != null && bycVar22.loadingStorePrice) {
                                                                                    bycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = zj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        l0b.c("BILLING_".concat(wj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                zt8 zt8Var3 = (zt8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList7222.size()) {
                                                                                        jycVar2 = null;
                                                                                    } else if (((jyc) arrayList7222.get(i14)).store_product.equals(zt8Var3.c)) {
                                                                                        jycVar2 = (jyc) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (jycVar2 == null || (a3 = zt8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    jycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    jycVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar2.currency)) * (a3.b / d2));
                                                                                    jycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (l0bVar42.j != null) {
                                                                            for (int i15 = 0; i15 < l0bVar42.j.size(); i15++) {
                                                                                jyc jycVar3 = (jyc) l0bVar42.j.get(i15);
                                                                                if (jycVar3 != null && jycVar3.loadingStorePrice) {
                                                                                    jycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ws7.f(l0bVar42.a).k(ws7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    if (!wj0.h().j()) {
                        wj0.h().i.add(runnable3);
                        break;
                    } else {
                        runnable3.run();
                        break;
                    }
                }
                break;
        }
    }
}
