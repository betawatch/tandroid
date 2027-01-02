// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nva b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ sua(nva nvaVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = nvaVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        char c = 1;
        TLObject tLObject = this.c;
        final nva nvaVar = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                int i = nvaVar.a;
                nvaVar.x = false;
                if (tLObject instanceof yrd) {
                    yrd yrdVar = (yrd) tLObject;
                    rd7.w1(i).o4(yrdVar.users, false);
                    rd7.w1(i).h4(yrdVar.chats, false);
                    nvaVar.v.addAll(yrdVar.subscriptions);
                    nvaVar.y = (yrdVar.flags & 4) == 0;
                    nvaVar.w = yrdVar.subscriptions_next_offset;
                    nvaVar.j0(yrdVar.balance);
                    jq7.f(i).k(jq7.G3, new Object[0]);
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
                        if (obj instanceof myc) {
                            myc mycVar = (myc) obj;
                            arrayList.add(mycVar);
                            if (mycVar.store_product != null && !i21.b()) {
                                arrayList2.add(mycVar);
                                mycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    nvaVar.i = true;
                }
                nvaVar.j = arrayList;
                nvaVar.h = false;
                jq7.f(nvaVar.a).k(jq7.B3, new Object[0]);
                if (!arrayList2.isEmpty()) {
                    final char c2 = c == true ? 1 : 0;
                    Runnable runnable = new Runnable() { // from class: sta
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = c2;
                            final ArrayList arrayList4 = arrayList2;
                            final nva nvaVar2 = nvaVar;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                        k5 k5Var = new k5();
                                        k5Var.b = "inapp";
                                        k5Var.a = ((eyc) arrayList4.get(i3)).store_product;
                                        arrayList5.add(k5Var.a());
                                    }
                                    vj0.h().o(arrayList5, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b5 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList6 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b6 = b5;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7 = arrayList6;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar4 = nvaVar3;
                                                            switch (b6) {
                                                                case 0:
                                                                    int i4 = yj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList7.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList7.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList7.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar4.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar4.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar4.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar4.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList7.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList7.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList7.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar4.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar4.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar4.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar4.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList7.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList7.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList7.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar4.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar4.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar4.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar4.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b6 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b62 = b6;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = yj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList72.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList72.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList72.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b62 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = yj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList72.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList72.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList72.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                                        k5Var2.a = ((myc) arrayList4.get(b4)).store_product;
                                        arrayList6.add(k5Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    vj0.h().o(arrayList6, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b62 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar3;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = yj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList72.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList72.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList72.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b6 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList7 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b62 = b6;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList7;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = yj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList72.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList72.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList72.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b62 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList8;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i4 = yj0Var2.a;
                                                                    if (i4 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i4)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList72.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList72.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList72.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                                        k5Var3.a = ((dyc) arrayList4.get(i4)).store_product;
                                        arrayList7.add(k5Var3.a());
                                    }
                                    final byte b6 = 2;
                                    vj0.h().o(arrayList7, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList62 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b62 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList72 = arrayList62;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar3;
                                                            switch (b62) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList72.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList72.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList72.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList72.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList72.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList72.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList72.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList72.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList72.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList72 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList8 = arrayList4;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar.currency = a.c;
                                                                                    dycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar2 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar2 != null && dycVar2.loadingStorePrice) {
                                                                                    dycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                    if (!vj0.h().j()) {
                        vj0.h().i.add(runnable);
                        break;
                    } else {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 2:
                int i3 = nvaVar.a;
                nvaVar.A = false;
                if (tLObject instanceof yrd) {
                    yrd yrdVar2 = (yrd) tLObject;
                    rd7.w1(i3).o4(yrdVar2.users, false);
                    rd7.w1(i3).h4(yrdVar2.chats, false);
                    nvaVar.z.addAll(yrdVar2.subscriptions);
                    nvaVar.j0(yrdVar2.balance);
                    jq7.f(i3).k(jq7.G3, new Object[0]);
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
                        if (obj2 instanceof dyc) {
                            dyc dycVar = (dyc) obj2;
                            arrayList4.add(dycVar);
                            if (dycVar.store_product != null && !i21.b()) {
                                arrayList5.add(dycVar);
                                dycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    nvaVar.l = true;
                }
                nvaVar.m = arrayList4;
                nvaVar.k = false;
                jq7.f(nvaVar.a).k(jq7.C3, new Object[0]);
                if (!arrayList5.isEmpty()) {
                    final byte b3 = 2;
                    Runnable runnable2 = new Runnable() { // from class: sta
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            final ArrayList arrayList42 = arrayList5;
                            final nva nvaVar2 = nvaVar;
                            final byte b4 = 0;
                            switch (b32) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        k5 k5Var = new k5();
                                        k5Var.b = "inapp";
                                        k5Var.a = ((eyc) arrayList42.get(i32)).store_product;
                                        arrayList52.add(k5Var.a());
                                    }
                                    vj0.h().o(arrayList52, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList62 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList62;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                                        k5Var2.a = ((myc) arrayList42.get(b4)).store_product;
                                        arrayList62.add(k5Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    vj0.h().o(arrayList62, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i42 = yj0Var2.a;
                                                                    if (i42 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i42)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                                        k5Var3.a = ((dyc) arrayList42.get(i42)).store_product;
                                        arrayList7.add(k5Var3.a());
                                    }
                                    final byte b6 = 2;
                                    vj0.h().o(arrayList7, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList8 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList8;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i5);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar.currency = a2.c;
                                                                                    eycVar.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar2 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar2 != null && eycVar2.loadingStorePrice) {
                                                                                    eycVar2.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                    if (!vj0.h().j()) {
                        vj0.h().i.add(runnable2);
                        break;
                    } else {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 4:
                rd7.w1(nvaVar.a).d4((k8d) tLObject, false);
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
                        if (obj3 instanceof eyc) {
                            eyc eycVar = (eyc) obj3;
                            arrayList7.add(eycVar);
                            if (eycVar.store_product != null && !i21.b()) {
                                arrayList8.add(eycVar);
                                eycVar.loadingStorePrice = true;
                            }
                        }
                    }
                    nvaVar.o = true;
                }
                nvaVar.p = arrayList7;
                nvaVar.n = false;
                jq7.f(nvaVar.a).k(jq7.D3, new Object[0]);
                if (!arrayList8.isEmpty()) {
                    Runnable runnable3 = new Runnable() { // from class: sta
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b2;
                            final ArrayList arrayList42 = arrayList8;
                            final nva nvaVar2 = nvaVar;
                            final byte b4 = 0;
                            switch (b32) {
                                case 0:
                                    ArrayList arrayList52 = new ArrayList();
                                    for (int i32 = 0; i32 < arrayList42.size(); i32++) {
                                        k5 k5Var = new k5();
                                        k5Var.b = "inapp";
                                        k5Var.a = ((eyc) arrayList42.get(i32)).store_product;
                                        arrayList52.add(k5Var.a());
                                    }
                                    vj0.h().o(arrayList52, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b4) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                                        k5Var2.a = ((myc) arrayList42.get(b4)).store_product;
                                        arrayList62.add(k5Var2.a());
                                        b4++;
                                    }
                                    final byte b5 = 1;
                                    vj0.h().o(arrayList62, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b5) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList72 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList72;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList82;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                                        k5Var3.a = ((dyc) arrayList42.get(i42)).store_product;
                                        arrayList72.add(k5Var3.a());
                                    }
                                    final byte b6 = 2;
                                    vj0.h().o(arrayList72, new uj0() { // from class: fua
                                        @Override // uj0
                                        public final void d(final yj0 yj0Var, final List list) {
                                            switch (b6) {
                                                case 0:
                                                    final byte b52 = 1;
                                                    final nva nvaVar3 = nvaVar2;
                                                    final ArrayList arrayList622 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b52;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList722 = arrayList622;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar3;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList722.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList722.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList722.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList722.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList722.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList722.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList722.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList722.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList722.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                case 1:
                                                    final byte b62 = 2;
                                                    final nva nvaVar4 = nvaVar2;
                                                    final ArrayList arrayList722 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b62;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList722;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar4;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList7222.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList7222.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList7222.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList7222.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList7222.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList7222.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b7 = 0;
                                                    final nva nvaVar5 = nvaVar2;
                                                    final ArrayList arrayList82 = arrayList42;
                                                    pm.h3(new Runnable() { // from class: wta
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dyc dycVar2;
                                                            tq8 a;
                                                            eyc eycVar2;
                                                            tq8 a2;
                                                            myc mycVar2;
                                                            double d;
                                                            tq8 a3;
                                                            byte b622 = b7;
                                                            double d2 = 1000000.0d;
                                                            ArrayList arrayList7222 = arrayList82;
                                                            List list2 = list;
                                                            yj0 yj0Var2 = yj0Var;
                                                            nva nvaVar42 = nvaVar5;
                                                            switch (b622) {
                                                                case 0:
                                                                    int i422 = yj0Var2.a;
                                                                    if (i422 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i422)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i52 = 0; i52 < list2.size(); i52++) {
                                                                                wq8 wq8Var = (wq8) list2.get(i52);
                                                                                int i6 = 0;
                                                                                while (true) {
                                                                                    if (i6 >= arrayList7222.size()) {
                                                                                        dycVar2 = null;
                                                                                    } else if (((dyc) arrayList7222.get(i6)).store_product.equals(wq8Var.c)) {
                                                                                        dycVar2 = (dyc) arrayList7222.get(i6);
                                                                                    } else {
                                                                                        i6++;
                                                                                    }
                                                                                }
                                                                                if (dycVar2 != null && (a = wq8Var.a()) != null) {
                                                                                    dycVar2.currency = a.c;
                                                                                    dycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar2.currency)) * (a.b / 1000000.0d));
                                                                                    dycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.m != null) {
                                                                            for (int i7 = 0; i7 < nvaVar42.m.size(); i7++) {
                                                                                dyc dycVar22 = (dyc) nvaVar42.m.get(i7);
                                                                                if (dycVar22 != null && dycVar22.loadingStorePrice) {
                                                                                    dycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.C3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 1:
                                                                    int i8 = yj0Var2.a;
                                                                    if (i8 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i8)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                                                                wq8 wq8Var2 = (wq8) list2.get(i9);
                                                                                int i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 >= arrayList7222.size()) {
                                                                                        eycVar2 = null;
                                                                                    } else if (((eyc) arrayList7222.get(i10)).store_product.equals(wq8Var2.c)) {
                                                                                        eycVar2 = (eyc) arrayList7222.get(i10);
                                                                                    } else {
                                                                                        i10++;
                                                                                    }
                                                                                }
                                                                                if (eycVar2 != null && (a2 = wq8Var2.a()) != null) {
                                                                                    eycVar2.currency = a2.c;
                                                                                    eycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(eycVar2.currency)) * (a2.b / 1000000.0d));
                                                                                    eycVar2.loadingStorePrice = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (nvaVar42.p != null) {
                                                                            for (int i11 = 0; i11 < nvaVar42.p.size(); i11++) {
                                                                                eyc eycVar22 = (eyc) nvaVar42.p.get(i11);
                                                                                if (eycVar22 != null && eycVar22.loadingStorePrice) {
                                                                                    eycVar22.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.D3, new Object[0]);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    int i12 = yj0Var2.a;
                                                                    if (i12 != 0) {
                                                                        nva.c("BILLING_".concat(vj0.i(i12)));
                                                                        break;
                                                                    } else {
                                                                        if (list2 != null) {
                                                                            int i13 = 0;
                                                                            while (i13 < list2.size()) {
                                                                                wq8 wq8Var3 = (wq8) list2.get(i13);
                                                                                int i14 = 0;
                                                                                while (true) {
                                                                                    if (i14 >= arrayList7222.size()) {
                                                                                        mycVar2 = null;
                                                                                    } else if (((myc) arrayList7222.get(i14)).store_product.equals(wq8Var3.c)) {
                                                                                        mycVar2 = (myc) arrayList7222.get(i14);
                                                                                    } else {
                                                                                        i14++;
                                                                                    }
                                                                                }
                                                                                if (mycVar2 == null || (a3 = wq8Var3.a()) == null) {
                                                                                    d = d2;
                                                                                } else {
                                                                                    mycVar2.currency = a3.c;
                                                                                    d = d2;
                                                                                    mycVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar2.currency)) * (a3.b / d2));
                                                                                    mycVar2.loadingStorePrice = false;
                                                                                }
                                                                                i13++;
                                                                                d2 = d;
                                                                            }
                                                                        }
                                                                        if (nvaVar42.j != null) {
                                                                            for (int i15 = 0; i15 < nvaVar42.j.size(); i15++) {
                                                                                myc mycVar3 = (myc) nvaVar42.j.get(i15);
                                                                                if (mycVar3 != null && mycVar3.loadingStorePrice) {
                                                                                    mycVar3.missingStorePrice = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        jq7.f(nvaVar42.a).k(jq7.B3, new Object[0]);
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
                    if (!vj0.h().j()) {
                        vj0.h().i.add(runnable3);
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
