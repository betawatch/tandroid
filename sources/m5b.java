// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7b b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ m5b(h7b h7bVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = h7bVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        char c = 1;
        TLObject tLObject = this.c;
        final h7b h7bVar = this.b;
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
                        if (obj instanceof etc) {
                            etc etcVar = (etc) obj;
                            arrayList.add(etcVar);
                            if (etcVar.store_product != null && !z21.b()) {
                                arrayList2.add(etcVar);
                                etcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    h7bVar.o = true;
                }
                h7bVar.p = arrayList;
                h7bVar.n = false;
                ex7.f(h7bVar.a).k(ex7.D3, new Object[0]);
                if (!arrayList2.isEmpty()) {
                    Runnable runnable = new Runnable() { // from class: r5b
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final ArrayList arrayList4 = arrayList2;
                            final h7b h7bVar2 = h7bVar;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                                        r75 r75Var = new r75();
                                        r75Var.b = "inapp";
                                        r75Var.a = ((etc) arrayList4.get(i2)).store_product;
                                        arrayList5.add(r75Var.a());
                                    }
                                    ck0.h().o(arrayList5, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b5 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList6 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b6 = b5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7 = arrayList6;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar4 = h7bVar3;
                                                            switch (b6) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList7.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList7.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList7.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar4.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar4.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar4.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar4.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList7.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList7.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList7.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar4.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar4.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar4.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar4.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList7.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList7.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList7.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar4.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar4.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar4.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar4.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b6 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b62 = b6;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList72.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList72.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList72.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b62 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList72.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList72.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList72.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                                        r75 r75Var2 = new r75();
                                        r75Var2.b = "inapp";
                                        r75Var2.a = ((mtc) arrayList4.get(b4)).store_product;
                                        arrayList6.add(r75Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    ck0.h().o(arrayList6, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b62 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList72.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList72.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList72.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b6 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b62 = b6;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList72.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList72.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList72.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b62 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i3 = fk0Var2.a;
                                                                    if (i3 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i3)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList72.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList72.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList72.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                                        r75 r75Var3 = new r75();
                                        r75Var3.b = "inapp";
                                        r75Var3.a = ((dtc) arrayList4.get(i3)).store_product;
                                        arrayList7.add(r75Var3.a());
                                    }
                                    final byte b6 = 2;
                                    ck0.h().o(arrayList7, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b62 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList72.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList72.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList72.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList72.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList72.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList72.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList72.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList72.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList72.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a3.b / d2));
                                                                                    mtcVar.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar2 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar2 != null && mtcVar2.loadingStorePrice) {
                                                                                    mtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                int i2 = h7bVar.a;
                h7bVar.x = false;
                if (tLObject instanceof ajd) {
                    ajd ajdVar = (ajd) tLObject;
                    mk7.w1(i2).o4(ajdVar.users, false);
                    mk7.w1(i2).h4(ajdVar.chats, false);
                    h7bVar.v.addAll(ajdVar.subscriptions);
                    h7bVar.y = (ajdVar.flags & 4) == 0;
                    h7bVar.w = ajdVar.subscriptions_next_offset;
                    h7bVar.j0(ajdVar.balance);
                    ex7.f(i2).k(ex7.G3, new Object[0]);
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
                        if (obj2 instanceof mtc) {
                            mtc mtcVar = (mtc) obj2;
                            arrayList4.add(mtcVar);
                            if (mtcVar.store_product != null && !z21.b()) {
                                arrayList5.add(mtcVar);
                                mtcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    h7bVar.i = true;
                }
                h7bVar.j = arrayList4;
                h7bVar.h = false;
                ex7.f(h7bVar.a).k(ex7.B3, new Object[0]);
                if (!arrayList5.isEmpty()) {
                    final char c2 = c == true ? 1 : 0;
                    Runnable runnable2 = new Runnable() { // from class: r5b
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = c2;
                            final ArrayList arrayList42 = arrayList5;
                            final h7b h7bVar2 = h7bVar;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i22 = 0; i22 < arrayList42.size(); i22++) {
                                        r75 r75Var = new r75();
                                        r75Var.b = "inapp";
                                        r75Var.a = ((etc) arrayList42.get(i22)).store_product;
                                        arrayList52.add(r75Var.a());
                                    }
                                    ck0.h().o(arrayList52, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList62 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList62;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                                        r75 r75Var2 = new r75();
                                        r75Var2.b = "inapp";
                                        r75Var2.a = ((mtc) arrayList42.get(b4)).store_product;
                                        arrayList62.add(r75Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    ck0.h().o(arrayList62, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i32 = fk0Var2.a;
                                                                    if (i32 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i32)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                                        r75 r75Var3 = new r75();
                                        r75Var3.b = "inapp";
                                        r75Var3.a = ((dtc) arrayList42.get(i32)).store_product;
                                        arrayList7.add(r75Var3.a());
                                    }
                                    final byte b6 = 2;
                                    ck0.h().o(arrayList7, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i4 = 0; i4 < list2.size(); i4++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i4);
                                                                                int i5 = 0;
                                                                                while (true) {
                                                                                    if (i5 >= arrayList722.size()) {
                                                                                        dtcVar = null;
                                                                                    } else if (((dtc) arrayList722.get(i5)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar = (dtc) arrayList722.get(i5);
                                                                                    } else {
                                                                                        i5++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar.currency = a.c;
                                                                                    dtcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar2 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar2 != null && dtcVar2.loadingStorePrice) {
                                                                                    dtcVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                int i4 = h7bVar.a;
                h7bVar.A = false;
                if (tLObject instanceof ajd) {
                    ajd ajdVar2 = (ajd) tLObject;
                    mk7.w1(i4).o4(ajdVar2.users, false);
                    mk7.w1(i4).h4(ajdVar2.chats, false);
                    h7bVar.z.addAll(ajdVar2.subscriptions);
                    h7bVar.j0(ajdVar2.balance);
                    ex7.f(i4).k(ex7.G3, new Object[0]);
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
                        if (obj3 instanceof dtc) {
                            dtc dtcVar = (dtc) obj3;
                            arrayList7.add(dtcVar);
                            if (dtcVar.store_product != null && !z21.b()) {
                                arrayList8.add(dtcVar);
                                dtcVar.loadingStorePrice = true;
                            }
                        }
                    }
                    h7bVar.l = true;
                }
                h7bVar.m = arrayList7;
                h7bVar.k = false;
                ex7.f(h7bVar.a).k(ex7.C3, new Object[0]);
                if (!arrayList8.isEmpty()) {
                    final byte b3 = 2;
                    Runnable runnable3 = new Runnable() { // from class: r5b
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            final ArrayList arrayList42 = arrayList8;
                            final h7b h7bVar2 = h7bVar;
                            final byte b4 = 0;
                            switch (b32) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i22 = 0; i22 < arrayList42.size(); i22++) {
                                        r75 r75Var = new r75();
                                        r75Var.b = "inapp";
                                        r75Var.a = ((etc) arrayList42.get(i22)).store_product;
                                        arrayList52.add(r75Var.a());
                                    }
                                    ck0.h().o(arrayList52, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList722.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList722.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList722.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                                        r75 r75Var2 = new r75();
                                        r75Var2.b = "inapp";
                                        r75Var2.a = ((mtc) arrayList42.get(b4)).store_product;
                                        arrayList62.add(r75Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    ck0.h().o(arrayList62, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList722.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList722.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList722.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                                        r75 r75Var3 = new r75();
                                        r75Var3.b = "inapp";
                                        r75Var3.a = ((dtc) arrayList42.get(i32)).store_product;
                                        arrayList72.add(r75Var3.a());
                                    }
                                    final byte b6 = 2;
                                    ck0.h().o(arrayList72, new bk0() { // from class: b6b
                                        @Override // bk0
                                        public final void e(final fk0 fk0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final h7b h7bVar3 = h7bVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList722.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList722.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList722.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList722.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList722.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList722.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList722.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList722.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList722.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final h7b h7bVar4 = h7bVar2;
                                                    final ArrayList arrayList722 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList722;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList7222.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList7222.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList7222.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList7222.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList7222.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList7222.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList7222.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList7222.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList7222.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final h7b h7bVar5 = h7bVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    nm.h3(new Runnable() { // from class: s5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dtc dtcVar2;
                                                            wy8 a;
                                                            etc etcVar2;
                                                            wy8 a2;
                                                            mtc mtcVar2;
                                                            double d;
                                                            wy8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList82;
                                                            List list2 = list;
                                                            fk0 fk0Var2 = fk0Var;
                                                            h7b h7bVar42 = h7bVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i322 = fk0Var2.a;
                                                                    if (i322 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i322)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i42 = 0; i42 < list2.size(); i42++) {
                                                                                zy8 zy8Var = (zy8) list2.get(i42);
                                                                                int i52 = 0;
                                                                                while (true) {
                                                                                    if (i52 >= arrayList7222.size()) {
                                                                                        dtcVar2 = null;
                                                                                    } else if (((dtc) arrayList7222.get(i52)).store_product.equals(zy8Var.c)) {
                                                                                        dtcVar2 = (dtc) arrayList7222.get(i52);
                                                                                    } else {
                                                                                        i52++;
                                                                                    }
                                                                                }
                                                                                if (dtcVar2 != null && (a = zy8Var.a()) != null) {
                                                                                    dtcVar2.currency = a.c;
                                                                                    dtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dtcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.m != null) {
                                                                            for (int i6 = 0; i6 < h7bVar42.m.size(); i6++) {
                                                                                dtc dtcVar22 = (dtc) h7bVar42.m.get(i6);
                                                                                if (dtcVar22 != null && dtcVar22.loadingStorePrice) {
                                                                                    dtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i7 = fk0Var2.a;
                                                                    if (i7 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i7)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i8 = 0; i8 < list2.size(); i8++) {
                                                                                zy8 zy8Var2 = (zy8) list2.get(i8);
                                                                                int i9 = 0;
                                                                                while (true) {
                                                                                    if (i9 >= arrayList7222.size()) {
                                                                                        etcVar2 = null;
                                                                                    } else if (((etc) arrayList7222.get(i9)).store_product.equals(zy8Var2.c)) {
                                                                                        etcVar2 = (etc) arrayList7222.get(i9);
                                                                                    } else {
                                                                                        i9++;
                                                                                    }
                                                                                }
                                                                                if (etcVar2 != null && (a2 = zy8Var2.a()) != null) {
                                                                                    etcVar2.currency = a2.c;
                                                                                    etcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(etcVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    etcVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (h7bVar42.p != null) {
                                                                            for (int i10 = 0; i10 < h7bVar42.p.size(); i10++) {
                                                                                etc etcVar3 = (etc) h7bVar42.p.get(i10);
                                                                                if (etcVar3 != null && etcVar3.loadingStorePrice) {
                                                                                    etcVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i11 = fk0Var2.a;
                                                                    if (i11 != 0) {
                                                                        h7b.c("BILLING_".concat(ck0.i(i11)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i12 = 0;
                                                                            while (i12 < list2.size()) {
                                                                                zy8 zy8Var3 = (zy8) list2.get(i12);
                                                                                int i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 >= arrayList7222.size()) {
                                                                                        mtcVar2 = null;
                                                                                    } else if (((mtc) arrayList7222.get(i13)).store_product.equals(zy8Var3.c)) {
                                                                                        mtcVar2 = (mtc) arrayList7222.get(i13);
                                                                                    } else {
                                                                                        i13++;
                                                                                    }
                                                                                }
                                                                                if (mtcVar2 == null || (a3 = zy8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mtcVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mtcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar2.currency)) * (a3.b / d2));
                                                                                    mtcVar2.loadingStorePrice = false;
                                                                                }
                                                                                i12++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (h7bVar42.j != null) {
                                                                            for (int i14 = 0; i14 < h7bVar42.j.size(); i14++) {
                                                                                mtc mtcVar22 = (mtc) h7bVar42.j.get(i14);
                                                                                if (mtcVar22 != null && mtcVar22.loadingStorePrice) {
                                                                                    mtcVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        ex7.f(h7bVar42.a).k(ex7.B3, new Object[0]);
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
                mk7.w1(h7bVar.a).d4((y1d) tLObject, false);
                break;
        }
    }
}
