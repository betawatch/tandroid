// default package

import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ofd f;
    public final /* synthetic */ sp6 h;
    public final /* synthetic */ zdd n;

    public /* synthetic */ kg7(mk7 mk7Var, int i, ArrayList arrayList, boolean z, ofd ofdVar, sp6 sp6Var, zdd zddVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = ofdVar;
        this.h = sp6Var;
        this.n = zddVar;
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
                nm.h3(new kg7(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1));
                break;
            default:
                mk7 mk7Var = this.b;
                ArrayList arrayList3 = mk7Var.y;
                sp6 sp6Var = mk7Var.W;
                SparseIntArray sparseIntArray = mk7Var.m2;
                int i4 = this.c;
                sparseIntArray.delete(i4);
                ArrayList arrayList4 = this.d;
                mk7Var.n(arrayList4);
                ArrayList Y0 = mk7Var.Y0(i4);
                int i5 = 0;
                int i6 = 0;
                boolean z2 = false;
                int i7 = this.e;
                while (i5 < Y0.size()) {
                    g0c g0cVar = (g0c) Y0.get(i5);
                    if (!(g0cVar instanceof s0c)) {
                        if (gj3.B(g0cVar.id)) {
                            if (i7 < arrayList4.size()) {
                                arrayList4.add(i7, g0cVar);
                            } else {
                                arrayList4.add(g0cVar);
                            }
                            i7++;
                        } else if (g0cVar.pinned) {
                            i6 = Math.max(g0cVar.pinnedNum, i6);
                            g0cVar.pinned = false;
                            g0cVar.pinnedNum = 0;
                            i7++;
                            z2 = true;
                        } else if (g0cVar.id != mk7Var.x2) {
                            ArrayList arrayList5 = new ArrayList();
                            if (arrayList4.isEmpty()) {
                                ofd ofdVar = this.f;
                                mk7Var.o4(ofdVar.users, false);
                                mk7Var.h4(ofdVar.chats, false);
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                int size = arrayList4.size();
                                int i8 = 0;
                                z = false;
                                ArrayList arrayList8 = arrayList4;
                                while (i8 < size) {
                                    g0c g0cVar2 = (g0c) arrayList8.get(i8);
                                    g0cVar2.pinnedNum = (size - i8) + i6;
                                    ArrayList arrayList9 = arrayList7;
                                    arrayList5.add(Long.valueOf(g0cVar2.id));
                                    g0c g0cVar3 = (g0c) sp6Var.f(g0cVar2.id);
                                    if (g0cVar3 != null) {
                                        g0cVar3.pinned = true;
                                        g0cVar3.pinnedNum = g0cVar2.pinnedNum;
                                        arrayList6.add(Long.valueOf(g0cVar2.id));
                                        arrayList7 = arrayList9;
                                        arrayList7.add(Integer.valueOf(g0cVar2.pinnedNum));
                                        arrayList = arrayList8;
                                        i = size;
                                        i2 = i8;
                                    } else {
                                        i = size;
                                        arrayList7 = arrayList9;
                                        i2 = i8;
                                        sp6Var.k(g0cVar2.id, g0cVar2);
                                        ArrayList arrayList10 = (ArrayList) this.h.f(g0cVar2.id);
                                        mk7Var.X.k(g0cVar2.id, arrayList10);
                                        if (arrayList10 != null) {
                                            int i9 = 0;
                                            arrayList8 = arrayList8;
                                            while (i9 < arrayList10.size()) {
                                                dc7 dc7Var = (dc7) arrayList10.get(i9);
                                                if (dc7Var != null) {
                                                    i3 = i9;
                                                    if (dc7Var.k.peer_id.channel_id == 0) {
                                                        mk7Var.a0.put(dc7Var.j1(), dc7Var);
                                                        mk7Var.R = Math.min(mk7Var.R, dc7Var.k.date);
                                                        long j = dc7Var.k.random_id;
                                                        if (j != 0) {
                                                            arrayList2 = arrayList8;
                                                            mk7Var.Y.k(j, dc7Var);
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
                                        mk7Var.o4.f(g0cVar2.id);
                                        z = true;
                                    }
                                    i8 = i2 + 1;
                                    size = i;
                                    arrayList8 = arrayList;
                                    z2 = true;
                                }
                                cn7 messagesStorage = mk7Var.getMessagesStorage();
                                messagesStorage.a.b(new gl7(messagesStorage, arrayList6, arrayList7, (byte) 1));
                            } else {
                                z = false;
                            }
                            if (z2) {
                                if (z) {
                                    arrayList3.clear();
                                    int m = sp6Var.m();
                                    for (int i10 = 0; i10 < m; i10++) {
                                        g0c g0cVar4 = (g0c) sp6Var.n(i10);
                                        if (mk7Var.z0.h(g0cVar4.id) < 0) {
                                            arrayList3.add(g0cVar4);
                                        }
                                    }
                                }
                                mk7Var.m5(null);
                                mk7Var.getNotificationCenter().k(3, new Object[0]);
                            }
                            cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                            messagesStorage2.a.b(new jl7(messagesStorage2, arrayList5, i4));
                            mk7Var.getMessagesStorage().j1(this.n, 1);
                            mk7Var.getUserConfig().x(i4, true);
                            mk7Var.getUserConfig().u(false);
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
                cn7 messagesStorage22 = mk7Var.getMessagesStorage();
                messagesStorage22.a.b(new jl7(messagesStorage22, arrayList52, i4));
                mk7Var.getMessagesStorage().j1(this.n, 1);
                mk7Var.getUserConfig().x(i4, true);
                mk7Var.getUserConfig().u(false);
        }
    }
}
