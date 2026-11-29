// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class m8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ m8a(ye7 ye7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ye7Var;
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
        rg0 rg0Var = this.b;
        switch (b) {
            case 0:
                jaa jaaVar = (jaa) rg0Var;
                jaaVar.getMessagesStorage().a.c(new m8a(jaaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (s67) obj, this.s, (byte) 1));
                break;
            case 1:
                jaa jaaVar2 = (jaa) rg0Var;
                nh7 messagesStorage = jaaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.k1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                hm.c3(new t8a(jaaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (s67) obj, this.s));
                break;
            default:
                ye7 ye7Var = (ye7) rg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                zj6 zj6Var = ye7Var.b1;
                LongSparseIntArray longSparseIntArray = ye7Var.x0;
                if (System.currentTimeMillis() - ye7Var.i1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    ye7Var.g3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (zj6Var.f(user.id) == null) {
                        zj6Var.k(user.id, userFull);
                        ye7Var.j4.M(user.id);
                        e0b.v(ye7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ye7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ye7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    ye7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                ye7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m8a(jaa jaaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, s67 s67Var, int i4, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = s67Var;
        this.s = i4;
    }
}
