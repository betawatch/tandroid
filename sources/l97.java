// default package

import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class l97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ dod f;
    public final /* synthetic */ xj6 h;
    public final /* synthetic */ lmd n;

    public /* synthetic */ l97(rd7 rd7Var, int i, ArrayList arrayList, boolean z, dod dodVar, xj6 xj6Var, lmd lmdVar, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = dodVar;
        this.h = xj6Var;
        this.n = lmdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0162  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        switch (this.a) {
            case 0:
                pm.h3(new l97(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1));
                break;
            default:
                rd7 rd7Var = this.b;
                ArrayList arrayList3 = rd7Var.y;
                xj6 xj6Var = rd7Var.W;
                SparseIntArray sparseIntArray = rd7Var.m2;
                int i4 = this.c;
                sparseIntArray.delete(i4);
                ArrayList arrayList4 = this.d;
                rd7Var.n(arrayList4);
                ArrayList Y0 = rd7Var.Y0(i4);
                int i5 = 0;
                int i6 = 0;
                boolean z2 = false;
                int i7 = this.e;
                while (i5 < Y0.size()) {
                    krb krbVar = (krb) Y0.get(i5);
                    if (!(krbVar instanceof asb)) {
                        if (pth.B(krbVar.id)) {
                            if (i7 < arrayList4.size()) {
                                arrayList4.add(i7, krbVar);
                            } else {
                                arrayList4.add(krbVar);
                            }
                            i7++;
                        } else if (krbVar.pinned) {
                            i6 = Math.max(krbVar.pinnedNum, i6);
                            krbVar.pinned = false;
                            krbVar.pinnedNum = 0;
                            i7++;
                            z2 = true;
                        } else if (krbVar.id != rd7Var.x2) {
                            ArrayList arrayList5 = new ArrayList();
                            if (arrayList4.isEmpty()) {
                                dod dodVar = this.f;
                                rd7Var.o4(dodVar.users, false);
                                rd7Var.h4(dodVar.chats, false);
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                int size = arrayList4.size();
                                int i8 = 0;
                                z = false;
                                ArrayList arrayList8 = arrayList4;
                                while (i8 < size) {
                                    krb krbVar2 = (krb) arrayList8.get(i8);
                                    krbVar2.pinnedNum = (size - i8) + i6;
                                    ArrayList arrayList9 = arrayList7;
                                    arrayList5.add(Long.valueOf(krbVar2.id));
                                    krb krbVar3 = (krb) xj6Var.f(krbVar2.id);
                                    if (krbVar3 != null) {
                                        krbVar3.pinned = true;
                                        krbVar3.pinnedNum = krbVar2.pinnedNum;
                                        arrayList6.add(Long.valueOf(krbVar2.id));
                                        arrayList7 = arrayList9;
                                        arrayList7.add(Integer.valueOf(krbVar2.pinnedNum));
                                        arrayList = arrayList8;
                                        i = size;
                                        i2 = i8;
                                    } else {
                                        i = size;
                                        arrayList7 = arrayList9;
                                        i2 = i8;
                                        xj6Var.k(krbVar2.id, krbVar2);
                                        ArrayList arrayList10 = (ArrayList) this.h.f(krbVar2.id);
                                        rd7Var.X.k(krbVar2.id, arrayList10);
                                        if (arrayList10 != null) {
                                            int i9 = 0;
                                            arrayList8 = arrayList8;
                                            while (i9 < arrayList10.size()) {
                                                n57 n57Var = (n57) arrayList10.get(i9);
                                                if (n57Var != null) {
                                                    i3 = i9;
                                                    if (n57Var.k.peer_id.channel_id == 0) {
                                                        rd7Var.a0.put(n57Var.j1(), n57Var);
                                                        rd7Var.R = Math.min(rd7Var.R, n57Var.k.date);
                                                        long j = n57Var.k.random_id;
                                                        if (j != 0) {
                                                            arrayList2 = arrayList8;
                                                            rd7Var.Y.k(j, n57Var);
                                                        }
                                                    }
                                                    arrayList2 = arrayList8;
                                                } else {
                                                    arrayList2 = arrayList8;
                                                    i3 = i9;
                                                }
                                                i9 = i3 + 1;
                                                arrayList8 = arrayList2;
                                            }
                                        }
                                        arrayList = arrayList8;
                                        rd7Var.o4.f(krbVar2.id);
                                        z = true;
                                    }
                                    i8 = i2 + 1;
                                    size = i;
                                    arrayList8 = arrayList;
                                    z2 = true;
                                }
                                hg7 messagesStorage = rd7Var.getMessagesStorage();
                                messagesStorage.a.b(new ne7(messagesStorage, arrayList6, arrayList7, (byte) 1));
                            } else {
                                z = false;
                            }
                            if (z2) {
                                if (z) {
                                    arrayList3.clear();
                                    int m = xj6Var.m();
                                    for (int i10 = 0; i10 < m; i10++) {
                                        krb krbVar4 = (krb) xj6Var.n(i10);
                                        if (rd7Var.z0.h(krbVar4.id) < 0) {
                                            arrayList3.add(krbVar4);
                                        }
                                    }
                                }
                                rd7Var.m5(null);
                                rd7Var.getNotificationCenter().k(3, new Object[0]);
                            }
                            hg7 messagesStorage2 = rd7Var.getMessagesStorage();
                            messagesStorage2.a.b(new qe7(messagesStorage2, arrayList5, i4));
                            rd7Var.getMessagesStorage().j1(this.n, 1);
                            rd7Var.getUserConfig().x(i4, true);
                            rd7Var.getUserConfig().u(false);
                            break;
                        }
                    }
                    i5++;
                    i7 = i7;
                }
                ArrayList arrayList52 = new ArrayList();
                if (arrayList4.isEmpty()) {
                }
                if (z2) {
                }
                hg7 messagesStorage22 = rd7Var.getMessagesStorage();
                messagesStorage22.a.b(new qe7(messagesStorage22, arrayList52, i4));
                rd7Var.getMessagesStorage().j1(this.n, 1);
                rd7Var.getUserConfig().x(i4, true);
                rd7Var.getUserConfig().u(false);
        }
    }
}
