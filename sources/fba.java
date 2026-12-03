// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class fba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ fba(zg7 zg7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = zg7Var;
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
        og0 og0Var = this.b;
        switch (b) {
            case 0:
                dda ddaVar = (dda) og0Var;
                ddaVar.getMessagesStorage().a.c(new fba(ddaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (t87) obj, this.s, (byte) 1));
                break;
            case 1:
                dda ddaVar2 = (dda) og0Var;
                pj7 messagesStorage = ddaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.k1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                ol.d3(new mba(ddaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (t87) obj, this.s));
                break;
            default:
                zg7 zg7Var = (zg7) og0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                am6 am6Var = zg7Var.b1;
                LongSparseIntArray longSparseIntArray = zg7Var.x0;
                if (System.currentTimeMillis() - zg7Var.i1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    zg7Var.e3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (am6Var.f(user.id) == null) {
                        am6Var.k(user.id, userFull);
                        zg7Var.j4.M(user.id);
                        c3b.v(zg7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                zg7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            zg7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    zg7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                zg7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fba(dda ddaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, t87 t87Var, int i4, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = t87Var;
        this.s = i4;
    }
}
