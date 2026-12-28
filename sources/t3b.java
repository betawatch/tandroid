// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class t3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o5b b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ t3b(o5b o5bVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = o5bVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        char c = 1;
        TLObject tLObject = this.c;
        final o5b o5bVar = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList3.get(i);
                        i++;
                        if (obj instanceof mqc) {
                            mqc mqcVar = (mqc) obj;
                            arrayList.add(mqcVar);
                            if (mqcVar.store_product != null && !y21.b()) {
                                arrayList2.add(mqcVar);
                                mqcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    o5bVar.o = true;
                }
                o5bVar.p = arrayList;
                o5bVar.n = false;
                yv7.f(o5bVar.a).k(yv7.D3, new Object[0]);
                if (!arrayList2.isEmpty()) {
                    Runnable runnable = new Runnable() { // from class: y3b
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final ArrayList arrayList4 = arrayList2;
                            final o5b o5bVar2 = o5bVar;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                                        q75 q75Var = new q75();
                                        q75Var.b = "inapp";
                                        q75Var.a = ((mqc) arrayList4.get(i2)).store_product;
                                        arrayList5.add(q75Var.a());
                                    }
                                    ck0.h().o(arrayList5, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b5 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList6 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b6 = b5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7 = arrayList6;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar4 = o5bVar3;
                                                            switch (b6) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList7.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList7.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList7.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar4.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar4.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar4.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar4.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList7.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList7.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList7.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar4.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar4.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar4.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar4.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList7.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList7.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList7.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar4.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar4.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar4.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar4.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b6 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b62 = b6;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList72.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList72.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList72.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b62 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList72.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList72.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList72.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                                        q75 q75Var2 = new q75();
                                        q75Var2.b = "inapp";
                                        q75Var2.a = ((uqc) arrayList4.get(b4)).store_product;
                                        arrayList6.add(q75Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    ck0.h().o(arrayList6, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b62 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList72.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList72.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList72.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b6 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b62 = b6;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList72.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList72.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList72.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b62 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList72.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList72.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList72.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                        q75 q75Var3 = new q75();
                                        q75Var3.b = "inapp";
                                        q75Var3.a = ((lqc) arrayList4.get(i3)).store_product;
                                        arrayList7.add(q75Var3.a());
                                    }
                                    final byte b6 = 2;
                                    ck0.h().o(arrayList7, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b62 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList72.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList72.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList72.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar.currency)) * (a3.b / d2));
                                                                                    uqcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar2 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar2 != null && uqcVar2.loadingStorePrice) {
                                                                                    uqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                    if (!ck0.h().j()) {
                        ck0.h().i.add(runnable);
                        break;
                    } else {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 1:
                int i2 = o5bVar.a;
                o5bVar.x = false;
                if (tLObject instanceof ggd) {
                    ggd ggdVar = (ggd) tLObject;
                    gj7.w1(i2).q4(ggdVar.users, false);
                    gj7.w1(i2).j4(ggdVar.chats, false);
                    o5bVar.v.addAll(ggdVar.subscriptions);
                    o5bVar.y = (ggdVar.flags & 4) == 0;
                    o5bVar.w = ggdVar.subscriptions_next_offset;
                    o5bVar.j0(ggdVar.balance);
                    yv7.f(i2).k(yv7.G3, new Object[0]);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList6 = ((Vector) tLObject).objects;
                    int size2 = arrayList6.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList6.get(i3);
                        i3++;
                        if (obj2 instanceof uqc) {
                            uqc uqcVar = (uqc) obj2;
                            arrayList4.add(uqcVar);
                            if (uqcVar.store_product != null && !y21.b()) {
                                arrayList5.add(uqcVar);
                                uqcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    o5bVar.i = true;
                }
                o5bVar.j = arrayList4;
                o5bVar.h = false;
                yv7.f(o5bVar.a).k(yv7.B3, new Object[0]);
                if (!arrayList5.isEmpty()) {
                    final char c2 = c == true ? 1 : 0;
                    Runnable runnable2 = new Runnable() { // from class: y3b
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = c2;
                            final ArrayList arrayList42 = arrayList5;
                            final o5b o5bVar2 = o5bVar;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i22 = 0; i22 < arrayList42.size(); i22++) {
                                        q75 q75Var = new q75();
                                        q75Var.b = "inapp";
                                        q75Var.a = ((mqc) arrayList42.get(i22)).store_product;
                                        arrayList52.add(q75Var.a());
                                    }
                                    ck0.h().o(arrayList52, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList62 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                                        q75 q75Var2 = new q75();
                                        q75Var2.b = "inapp";
                                        q75Var2.a = ((uqc) arrayList42.get(b4)).store_product;
                                        arrayList62.add(q75Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    ck0.h().o(arrayList62, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        q75 q75Var3 = new q75();
                                        q75Var3.b = "inapp";
                                        q75Var3.a = ((lqc) arrayList42.get(i32)).store_product;
                                        arrayList7.add(q75Var3.a());
                                    }
                                    final byte b6 = 2;
                                    ck0.h().o(arrayList7, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        lqcVar = null;
                                                                                    } else if (((lqc) arrayList722.get(i5)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar = (lqc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar.currency = a.c;
                                                                                    lqcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar2 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar2 != null && lqcVar2.loadingStorePrice) {
                                                                                    lqcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                    if (!ck0.h().j()) {
                        ck0.h().i.add(runnable2);
                        break;
                    } else {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 3:
                int i4 = o5bVar.a;
                o5bVar.A = false;
                if (tLObject instanceof ggd) {
                    ggd ggdVar2 = (ggd) tLObject;
                    gj7.w1(i4).q4(ggdVar2.users, false);
                    gj7.w1(i4).j4(ggdVar2.chats, false);
                    o5bVar.z.addAll(ggdVar2.subscriptions);
                    o5bVar.j0(ggdVar2.balance);
                    yv7.f(i4).k(yv7.G3, new Object[0]);
                    break;
                }
                break;
            case 4:
                ArrayList arrayList7 = new ArrayList();
                final ArrayList arrayList8 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList9 = ((Vector) tLObject).objects;
                    int size3 = arrayList9.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList9.get(i5);
                        i5++;
                        if (obj3 instanceof lqc) {
                            lqc lqcVar = (lqc) obj3;
                            arrayList7.add(lqcVar);
                            if (lqcVar.store_product != null && !y21.b()) {
                                arrayList8.add(lqcVar);
                                lqcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    o5bVar.l = true;
                }
                o5bVar.m = arrayList7;
                o5bVar.k = false;
                yv7.f(o5bVar.a).k(yv7.C3, new Object[0]);
                if (!arrayList8.isEmpty()) {
                    final byte b3 = 2;
                    Runnable runnable3 = new Runnable() { // from class: y3b
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            final ArrayList arrayList42 = arrayList8;
                            final o5b o5bVar2 = o5bVar;
                            final byte b4 = 0;
                            switch (b32) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i22 = 0; i22 < arrayList42.size(); i22++) {
                                        q75 q75Var = new q75();
                                        q75Var.b = "inapp";
                                        q75Var.a = ((mqc) arrayList42.get(i22)).store_product;
                                        arrayList52.add(q75Var.a());
                                    }
                                    ck0.h().o(arrayList52, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList722.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList722.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList722.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                                        q75 q75Var2 = new q75();
                                        q75Var2.b = "inapp";
                                        q75Var2.a = ((uqc) arrayList42.get(b4)).store_product;
                                        arrayList62.add(q75Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    ck0.h().o(arrayList62, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList722.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList722.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList722.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        q75 q75Var3 = new q75();
                                        q75Var3.b = "inapp";
                                        q75Var3.a = ((lqc) arrayList42.get(i32)).store_product;
                                        arrayList72.add(q75Var3.a());
                                    }
                                    final byte b6 = 2;
                                    ck0.h().o(arrayList72, new bk0() { // from class: i4b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final o5b o5bVar3 = o5bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList722.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList722.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList722.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final o5b o5bVar4 = o5bVar2;
                                                    final ArrayList arrayList722 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList722;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList7222.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList7222.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList7222.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList7222.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList7222.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList7222.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList7222.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList7222.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList7222.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final o5b o5bVar5 = o5bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: z3b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            lqc lqcVar2;
                                                            fx8 a;
                                                            mqc mqcVar2;
                                                            fx8 a2;
                                                            uqc uqcVar2;
                                                            double d;
                                                            fx8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            o5b o5bVar42 = o5bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                ix8 ix8Var = (ix8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList7222.size()) {
                                                                                        lqcVar2 = null;
                                                                                    } else if (((lqc) arrayList7222.get(i52)).store_product.equals(ix8Var.c)) {
                                                                                        lqcVar2 = (lqc) arrayList7222.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (lqcVar2 != null && (a = ix8Var.a()) != null) {
                                                                                    lqcVar2.currency = a.c;
                                                                                    lqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    lqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < o5bVar42.m.size(); i6++) {
                                                                                lqc lqcVar22 = (lqc) o5bVar42.m.get(i6);
                                                                                if (lqcVar22 != null && lqcVar22.loadingStorePrice) {
                                                                                    lqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                ix8 ix8Var2 = (ix8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList7222.size()) {
                                                                                        mqcVar2 = null;
                                                                                    } else if (((mqc) arrayList7222.get(i9)).store_product.equals(ix8Var2.c)) {
                                                                                        mqcVar2 = (mqc) arrayList7222.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (mqcVar2 != null && (a2 = ix8Var2.a()) != null) {
                                                                                    mqcVar2.currency = a2.c;
                                                                                    mqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mqcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    mqcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (o5bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < o5bVar42.p.size(); i10++) {
                                                                                mqc mqcVar3 = (mqc) o5bVar42.p.get(i10);
                                                                                if (mqcVar3 != null && mqcVar3.loadingStorePrice) {
                                                                                    mqcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        o5b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                ix8 ix8Var3 = (ix8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList7222.size()) {
                                                                                        uqcVar2 = null;
                                                                                    } else if (((uqc) arrayList7222.get(i13)).store_product.equals(ix8Var3.c)) {
                                                                                        uqcVar2 = (uqc) arrayList7222.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (uqcVar2 == null || (a3 = ix8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    uqcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    uqcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(uqcVar2.currency)) * (a3.b / d2));
                                                                                    uqcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (o5bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < o5bVar42.j.size(); i14++) {
                                                                                uqc uqcVar22 = (uqc) o5bVar42.j.get(i14);
                                                                                if (uqcVar22 != null && uqcVar22.loadingStorePrice) {
                                                                                    uqcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        yv7.f(o5bVar42.a).k(yv7.B3, new Object[0]);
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
                    if (!ck0.h().j()) {
                        ck0.h().i.add(runnable3);
                        break;
                    } else {
                        runnable3.run();
                        break;
                    }
                }
                break;
            default:
                gj7.w1(o5bVar.a).f4((ezc) tLObject, false);
                break;
        }
    }
}
