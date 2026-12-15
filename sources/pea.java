// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class pea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ pea(ij7 ij7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ij7Var;
        this.f = user;
        this.e = i;
        this.d = z;
        this.n = userFull;
        this.c = arrayList;
        this.r = hashMap;
        this.s = i2;
        this.h = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.f;
        zg0 zg0Var = this.b;
        switch (b) {
            case 0:
                nga ngaVar = (nga) zg0Var;
                ngaVar.getMessagesStorage().a.b(new pea(ngaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (xa7) obj, this.s, (byte) 1));
                break;
            case 1:
                nga ngaVar2 = (nga) zg0Var;
                wl7 messagesStorage = ngaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.m1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                bm.f3(new xea(ngaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (xa7) obj, this.s));
                break;
            default:
                ij7 ij7Var = (ij7) zg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                ro6 ro6Var = ij7Var.d1;
                LongSparseIntArray longSparseIntArray = ij7Var.z0;
                if (System.currentTimeMillis() - ij7Var.k1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    ij7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (ro6Var.f(user.id) == null) {
                        ro6Var.k(user.id, userFull);
                        ij7Var.l4.N(user.id);
                        a7b.v(ij7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ij7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ij7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    ij7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                ij7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pea(nga ngaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, xa7 xa7Var, int i4, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = xa7Var;
        this.s = i4;
    }
}
