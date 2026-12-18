// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ qma(ep7 ep7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ep7Var;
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
        kh0 kh0Var = this.b;
        switch (b) {
            case 0:
                noa noaVar = (noa) kh0Var;
                noaVar.getMessagesStorage().a.b(new qma(noaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (ug7) obj, this.s, (byte) 1));
                break;
            case 1:
                noa noaVar2 = (noa) kh0Var;
                sr7 messagesStorage = noaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.n1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                cm.f3(new xma(noaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (ug7) obj, this.s));
                break;
            default:
                ep7 ep7Var = (ep7) kh0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                cu6 cu6Var = ep7Var.g1;
                LongSparseIntArray longSparseIntArray = ep7Var.C0;
                if (System.currentTimeMillis() - ep7Var.n1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    ep7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (cu6Var.f(user.id) == null) {
                        cu6Var.k(user.id, userFull);
                        ep7Var.o4.N(user.id);
                        afb.v(ep7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ep7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ep7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    ep7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                ep7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qma(noa noaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, ug7 ug7Var, int i4, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = ug7Var;
        this.s = i4;
    }
}
