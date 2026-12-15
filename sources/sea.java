// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class sea implements Runnable {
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

    public /* synthetic */ sea(lj7 lj7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = lj7Var;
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
                qga qgaVar = (qga) zg0Var;
                qgaVar.getMessagesStorage().a.b(new sea(qgaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (ab7) obj, this.s, (byte) 1));
                break;
            case 1:
                qga qgaVar2 = (qga) zg0Var;
                zl7 messagesStorage = qgaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.n1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                bm.f3(new afa(qgaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (ab7) obj, this.s));
                break;
            default:
                lj7 lj7Var = (lj7) zg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                to6 to6Var = lj7Var.d1;
                LongSparseIntArray longSparseIntArray = lj7Var.z0;
                if (System.currentTimeMillis() - lj7Var.k1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    lj7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (to6Var.f(user.id) == null) {
                        to6Var.k(user.id, userFull);
                        lj7Var.l4.N(user.id);
                        d7b.v(lj7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                lj7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            lj7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    lj7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                lj7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sea(qga qgaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, ab7 ab7Var, int i4, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = ab7Var;
        this.s = i4;
    }
}
