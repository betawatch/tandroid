// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class eba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ eba(yg7 yg7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = yg7Var;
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
        og0 og0Var = this.b;
        switch (b) {
            case 0:
                cda cdaVar = (cda) og0Var;
                cdaVar.getMessagesStorage().a.c(new eba(cdaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (s87) obj, this.s, (byte) 1));
                break;
            case 1:
                cda cdaVar2 = (cda) og0Var;
                oj7 messagesStorage = cdaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.k1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                ol.d3(new lba(cdaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (s87) obj, this.s));
                break;
            default:
                yg7 yg7Var = (yg7) og0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                zl6 zl6Var = yg7Var.b1;
                LongSparseIntArray longSparseIntArray = yg7Var.x0;
                if (System.currentTimeMillis() - yg7Var.i1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    yg7Var.e3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (zl6Var.f(user.id) == null) {
                        zl6Var.k(user.id, userFull);
                        yg7Var.j4.M(user.id);
                        b3b.v(yg7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                yg7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            yg7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    yg7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                yg7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eba(cda cdaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, s87 s87Var, int i4, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = s87Var;
        this.s = i4;
    }
}
