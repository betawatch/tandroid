// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class mga implements Runnable {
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

    public /* synthetic */ mga(pk7 pk7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = pk7Var;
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
                pia piaVar = (pia) zg0Var;
                piaVar.getMessagesStorage().a.b(new mga(piaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (fc7) obj, this.s, (byte) 1));
                break;
            case 1:
                pia piaVar2 = (pia) zg0Var;
                en7 messagesStorage = piaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.n1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                bm.g3(new yga(piaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (fc7) obj, this.s));
                break;
            default:
                pk7 pk7Var = (pk7) zg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                kp6 kp6Var = pk7Var.d1;
                LongSparseIntArray longSparseIntArray = pk7Var.z0;
                if (System.currentTimeMillis() - pk7Var.k1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    pk7Var.h3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (kp6Var.f(user.id) == null) {
                        kp6Var.k(user.id, userFull);
                        pk7Var.l4.N(user.id);
                        a9b.v(pk7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                pk7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            pk7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    pk7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                pk7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mga(pia piaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, fc7 fc7Var, int i4, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = fc7Var;
        this.s = i4;
    }
}
