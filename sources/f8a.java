// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class f8a implements Runnable {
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

    public /* synthetic */ f8a(ce7 ce7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ce7Var;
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
                eaa eaaVar = (eaa) rf0Var;
                eaaVar.getMessagesStorage().a.c(new f8a(eaaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (y57) obj, this.s, (byte) 1));
                break;
            case 1:
                eaa eaaVar2 = (eaa) rf0Var;
                rg7 messagesStorage = eaaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.k1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                gl.d3(new m8a(eaaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (y57) obj, this.s));
                break;
            default:
                ce7 ce7Var = (ce7) rf0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                ej6 ej6Var = ce7Var.b1;
                LongSparseIntArray longSparseIntArray = ce7Var.x0;
                if (System.currentTimeMillis() - ce7Var.i1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    ce7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (ej6Var.f(user.id) == null) {
                        ej6Var.k(user.id, userFull);
                        ce7Var.j4.M(user.id);
                        wza.v(ce7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ce7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ce7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    ce7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                ce7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f8a(eaa eaaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, y57 y57Var, int i4, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = y57Var;
        this.s = i4;
    }
}
