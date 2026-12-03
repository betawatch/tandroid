// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class fba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ fba(ah7 ah7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ah7Var;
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
        pg0 pg0Var = this.b;
        switch (b) {
            case 0:
                dda ddaVar = (dda) pg0Var;
                ddaVar.getMessagesStorage().a.b(new fba(ddaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (u87) obj, this.s, (byte) 1));
                break;
            case 1:
                dda ddaVar2 = (dda) pg0Var;
                pj7 messagesStorage = ddaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.l1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                pl.e3(new mba(ddaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (u87) obj, this.s));
                break;
            default:
                ah7 ah7Var = (ah7) pg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                bm6 bm6Var = ah7Var.d1;
                LongSparseIntArray longSparseIntArray = ah7Var.z0;
                if (System.currentTimeMillis() - ah7Var.k1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    ah7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (bm6Var.f(user.id) == null) {
                        bm6Var.k(user.id, userFull);
                        ah7Var.l4.M(user.id);
                        c3b.v(ah7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ah7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ah7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    ah7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                ah7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fba(dda ddaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, u87 u87Var, int i4, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = u87Var;
        this.s = i4;
    }
}
