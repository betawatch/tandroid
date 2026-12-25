// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class cna implements Runnable {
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

    public /* synthetic */ cna(cq7 cq7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = cq7Var;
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
                epa epaVar = (epa) li0Var;
                epaVar.getMessagesStorage().a.b(new cna(epaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (qh7) obj, this.s, (byte) 1));
                break;
            case 1:
                epa epaVar2 = (epa) li0Var;
                qs7 messagesStorage = epaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.n1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                cn.g3(new ona(epaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (qh7) obj, this.s));
                break;
            default:
                cq7 cq7Var = (cq7) li0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                jv6 jv6Var = cq7Var.g1;
                LongSparseIntArray longSparseIntArray = cq7Var.C0;
                if (System.currentTimeMillis() - cq7Var.n1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    cq7Var.k3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (jv6Var.f(user.id) == null) {
                        jv6Var.k(user.id, userFull);
                        cq7Var.o4.N(user.id);
                        zfb.v(cq7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                cq7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            cq7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    cq7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                cq7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cna(epa epaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, qh7 qh7Var, int i4, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = qh7Var;
        this.s = i4;
    }
}
