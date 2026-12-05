// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class nca implements Runnable {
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

    public /* synthetic */ nca(kh7 kh7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = kh7Var;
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
                kea keaVar = (kea) pg0Var;
                keaVar.getMessagesStorage().a.b(new nca(keaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (e97) obj, this.s, (byte) 1));
                break;
            case 1:
                kea keaVar2 = (kea) pg0Var;
                ak7 messagesStorage = keaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.l1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                pl.e3(new uca(keaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (e97) obj, this.s));
                break;
            default:
                kh7 kh7Var = (kh7) pg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                lm6 lm6Var = kh7Var.d1;
                LongSparseIntArray longSparseIntArray = kh7Var.z0;
                if (System.currentTimeMillis() - kh7Var.k1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    kh7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (lm6Var.f(user.id) == null) {
                        lm6Var.k(user.id, userFull);
                        kh7Var.l4.N(user.id);
                        o4b.v(kh7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                kh7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            kh7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    kh7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                kh7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nca(kea keaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, e97 e97Var, int i4, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = e97Var;
        this.s = i4;
    }
}
