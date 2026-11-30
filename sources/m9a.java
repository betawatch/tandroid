// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ m9a(ef7 ef7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ef7Var;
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
        rf0 rf0Var = this.b;
        switch (b) {
            case 0:
                kba kbaVar = (kba) rf0Var;
                kbaVar.getMessagesStorage().a.c(new m9a(kbaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (a77) obj, this.s, (byte) 1));
                break;
            case 1:
                kba kbaVar2 = (kba) rf0Var;
                uh7 messagesStorage = kbaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.k1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                hl.d3(new t9a(kbaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (a77) obj, this.s));
                break;
            default:
                ef7 ef7Var = (ef7) rf0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                ik6 ik6Var = ef7Var.b1;
                LongSparseIntArray longSparseIntArray = ef7Var.x0;
                if (System.currentTimeMillis() - ef7Var.i1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    ef7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (ik6Var.f(user.id) == null) {
                        ik6Var.k(user.id, userFull);
                        ef7Var.j4.M(user.id);
                        e1b.v(ef7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ef7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ef7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    ef7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                ef7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m9a(kba kbaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, a77 a77Var, int i4, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = a77Var;
        this.s = i4;
    }
}
