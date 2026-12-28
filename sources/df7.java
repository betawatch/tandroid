// default package

import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class df7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ vcd f;
    public final /* synthetic */ xo6 h;
    public final /* synthetic */ fbd n;

    public /* synthetic */ df7(gj7 gj7Var, int i, ArrayList arrayList, boolean z, vcd vcdVar, xo6 xo6Var, fbd fbdVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = vcdVar;
        this.h = xo6Var;
        this.n = fbdVar;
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
                nm.h3(new df7(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1));
                break;
            default:
                gj7 gj7Var = this.b;
                ArrayList arrayList3 = gj7Var.y;
                xo6 xo6Var = gj7Var.W;
                SparseIntArray sparseIntArray = gj7Var.m2;
                int i4 = this.c;
                sparseIntArray.delete(i4);
                ArrayList arrayList4 = this.d;
                gj7Var.n(arrayList4);
                ArrayList Y0 = gj7Var.Y0(i4);
                int i5 = 0;
                int i6 = 0;
                boolean z2 = false;
                int i7 = this.e;
                while (i5 < Y0.size()) {
                    yxb yxbVar = (yxb) Y0.get(i5);
                    if (!(yxbVar instanceof kyb)) {
                        if (fj3.B(yxbVar.id)) {
                            if (i7 < arrayList4.size()) {
                                arrayList4.add(i7, yxbVar);
                            } else {
                                arrayList4.add(yxbVar);
                            }
                            i7++;
                        } else if (yxbVar.pinned) {
                            i6 = Math.max(yxbVar.pinnedNum, i6);
                            yxbVar.pinned = false;
                            yxbVar.pinnedNum = 0;
                            i7++;
                            z2 = true;
                        } else if (yxbVar.id != gj7Var.x2) {
                            ArrayList arrayList5 = new ArrayList();
                            if (arrayList4.isEmpty()) {
                                vcd vcdVar = this.f;
                                gj7Var.q4(vcdVar.users, false);
                                gj7Var.j4(vcdVar.chats, false);
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                int size = arrayList4.size();
                                int i8 = 0;
                                z = false;
                                ArrayList arrayList8 = arrayList4;
                                while (i8 < size) {
                                    yxb yxbVar2 = (yxb) arrayList8.get(i8);
                                    yxbVar2.pinnedNum = (size - i8) + i6;
                                    ArrayList arrayList9 = arrayList7;
                                    arrayList5.add(Long.valueOf(yxbVar2.id));
                                    yxb yxbVar3 = (yxb) xo6Var.f(yxbVar2.id);
                                    if (yxbVar3 != null) {
                                        yxbVar3.pinned = true;
                                        yxbVar3.pinnedNum = yxbVar2.pinnedNum;
                                        arrayList6.add(Long.valueOf(yxbVar2.id));
                                        arrayList7 = arrayList9;
                                        arrayList7.add(Integer.valueOf(yxbVar2.pinnedNum));
                                        arrayList = arrayList8;
                                        i = size;
                                        i2 = i8;
                                    } else {
                                        i = size;
                                        arrayList7 = arrayList9;
                                        i2 = i8;
                                        xo6Var.k(yxbVar2.id, yxbVar2);
                                        ArrayList arrayList10 = (ArrayList) this.h.f(yxbVar2.id);
                                        gj7Var.X.k(yxbVar2.id, arrayList10);
                                        if (arrayList10 != null) {
                                            int i9 = 0;
                                            arrayList8 = arrayList8;
                                            while (i9 < arrayList10.size()) {
                                                xa7 xa7Var = (xa7) arrayList10.get(i9);
                                                if (xa7Var != null) {
                                                    i3 = i9;
                                                    if (xa7Var.k.peer_id.channel_id == 0) {
                                                        gj7Var.a0.put(xa7Var.j1(), xa7Var);
                                                        gj7Var.R = Math.min(gj7Var.R, xa7Var.k.date);
                                                        long j = xa7Var.k.random_id;
                                                        if (j != 0) {
                                                            arrayList2 = arrayList8;
                                                            gj7Var.Y.k(j, xa7Var);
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
                                        gj7Var.o4.d(yxbVar2.id);
                                        z = true;
                                    }
                                    i8 = i2 + 1;
                                    size = i;
                                    arrayList8 = arrayList;
                                    z2 = true;
                                }
                                xl7 messagesStorage = gj7Var.getMessagesStorage();
                                messagesStorage.a.b(new bk7(messagesStorage, arrayList6, arrayList7, (byte) 1));
                            } else {
                                z = false;
                            }
                            if (z2) {
                                if (z) {
                                    arrayList3.clear();
                                    int m = xo6Var.m();
                                    for (int i10 = 0; i10 < m; i10++) {
                                        yxb yxbVar4 = (yxb) xo6Var.n(i10);
                                        if (gj7Var.z0.h(yxbVar4.id) < 0) {
                                            arrayList3.add(yxbVar4);
                                        }
                                    }
                                }
                                gj7Var.o5(null);
                                gj7Var.getNotificationCenter().k(3, new Object[0]);
                            }
                            xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                            messagesStorage2.a.b(new dk7(messagesStorage2, arrayList5, i4));
                            gj7Var.getMessagesStorage().i1(this.n, 1);
                            gj7Var.getUserConfig().x(i4, true);
                            gj7Var.getUserConfig().u(false);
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
                xl7 messagesStorage22 = gj7Var.getMessagesStorage();
                messagesStorage22.a.b(new dk7(messagesStorage22, arrayList52, i4));
                gj7Var.getMessagesStorage().i1(this.n, 1);
                gj7Var.getUserConfig().x(i4, true);
                gj7Var.getUserConfig().u(false);
        }
    }
}
