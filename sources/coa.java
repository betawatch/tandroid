// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class coa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ coa(pq7 pq7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = pq7Var;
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
        li0 li0Var = this.b;
        switch (b) {
            case 0:
                eqa eqaVar = (eqa) li0Var;
                eqaVar.getMessagesStorage().a.b(new coa(eqaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (fi7) obj, this.s, (byte) 1));
                break;
            case 1:
                eqa eqaVar2 = (eqa) li0Var;
                et7 messagesStorage = eqaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.n1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                cn.g3(new ooa(eqaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (fi7) obj, this.s));
                break;
            default:
                pq7 pq7Var = (pq7) li0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                mv6 mv6Var = pq7Var.g1;
                LongSparseIntArray longSparseIntArray = pq7Var.C0;
                if (System.currentTimeMillis() - pq7Var.n1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    pq7Var.j3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (mv6Var.f(user.id) == null) {
                        mv6Var.k(user.id, userFull);
                        pq7Var.o4.N(user.id);
                        ygb.v(pq7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                pq7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            pq7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    pq7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                pq7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ coa(eqa eqaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, fi7 fi7Var, int i4, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = fi7Var;
        this.s = i4;
    }
}
