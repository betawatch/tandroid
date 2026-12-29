// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class mfa implements Runnable {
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

    public /* synthetic */ mfa(mk7 mk7Var, k2d k2dVar, int i, boolean z, l2d l2dVar, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = mk7Var;
        this.f = k2dVar;
        this.e = i;
        this.d = z;
        this.n = l2dVar;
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
                oha ohaVar = (oha) ph0Var;
                ohaVar.getMessagesStorage().a.b(new mfa(ohaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (dc7) obj, this.s, (byte) 1));
                break;
            case 1:
                oha ohaVar2 = (oha) ph0Var;
                cn7 messagesStorage = ohaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.p1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                nm.h3(new yfa(ohaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (dc7) obj, this.s));
                break;
            default:
                mk7 mk7Var = (mk7) ph0Var;
                k2d k2dVar = (k2d) tLObject2;
                l2d l2dVar = (l2d) tLObject;
                HashMap hashMap = (HashMap) obj;
                sp6 sp6Var = mk7Var.g1;
                LongSparseIntArray longSparseIntArray = mk7Var.C0;
                if (System.currentTimeMillis() - mk7Var.n1.get(k2dVar.id, 0L) > (k2dVar.bot ? 5000 : 60000)) {
                    mk7Var.i3(k2dVar, this.e, this.d, null);
                }
                if (l2dVar != null) {
                    if (sp6Var.f(k2dVar.id) == null) {
                        sp6Var.k(k2dVar.id, l2dVar);
                        mk7Var.o4.X(k2dVar.id);
                        h7b.v(mk7Var.currentAccount, false).N(l2dVar);
                        int indexOfKey = longSparseIntArray.indexOfKey(k2dVar.id);
                        if (l2dVar.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(k2dVar.id, 1);
                                mk7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            mk7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    mk7Var.getNotificationCenter().k(70, Long.valueOf(k2dVar.id), l2dVar);
                }
                mk7Var.getNotificationCenter().k(71, Long.valueOf(k2dVar.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mfa(oha ohaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, dc7 dc7Var, int i4, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = dc7Var;
        this.s = i4;
    }
}
