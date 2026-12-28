// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class tda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ tda(gj7 gj7Var, qzc qzcVar, int i, boolean z, rzc rzcVar, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = gj7Var;
        this.f = qzcVar;
        this.e = i;
        this.d = z;
        this.n = rzcVar;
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
        ph0 ph0Var = this.b;
        switch (b) {
            case 0:
                vfa vfaVar = (vfa) ph0Var;
                vfaVar.getMessagesStorage().a.b(new tda(vfaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (xa7) obj, this.s, (byte) 1));
                break;
            case 1:
                vfa vfaVar2 = (vfa) ph0Var;
                xl7 messagesStorage = vfaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.o1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                nm.h3(new fea(vfaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (xa7) obj, this.s));
                break;
            default:
                gj7 gj7Var = (gj7) ph0Var;
                qzc qzcVar = (qzc) tLObject2;
                rzc rzcVar = (rzc) tLObject;
                HashMap hashMap = (HashMap) obj;
                xo6 xo6Var = gj7Var.g1;
                LongSparseIntArray longSparseIntArray = gj7Var.C0;
                if (System.currentTimeMillis() - gj7Var.n1.get(qzcVar.id, 0L) > (qzcVar.bot ? 5000 : 60000)) {
                    gj7Var.k3(qzcVar, this.e, this.d, null);
                }
                if (rzcVar != null) {
                    if (xo6Var.f(qzcVar.id) == null) {
                        xo6Var.k(qzcVar.id, rzcVar);
                        gj7Var.o4.O(qzcVar.id);
                        o5b.v(gj7Var.currentAccount, false).N(rzcVar);
                        int indexOfKey = longSparseIntArray.indexOfKey(qzcVar.id);
                        if (rzcVar.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(qzcVar.id, 1);
                                gj7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            gj7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    gj7Var.getNotificationCenter().k(70, Long.valueOf(qzcVar.id), rzcVar);
                }
                gj7Var.getNotificationCenter().k(71, Long.valueOf(qzcVar.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tda(vfa vfaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, xa7 xa7Var, int i4, byte b) {
        this.a = b;
        this.b = vfaVar;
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
