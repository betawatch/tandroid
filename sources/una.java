// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class una implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ una(kq7 kq7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = kq7Var;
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
        ii0 ii0Var = this.b;
        switch (b) {
            case 0:
                wpa wpaVar = (wpa) ii0Var;
                wpaVar.getMessagesStorage().a.b(new una(wpaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (vh7) obj, this.s, (byte) 1));
                break;
            case 1:
                wpa wpaVar2 = (wpa) ii0Var;
                at7 messagesStorage = wpaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.o1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                an.h3(new goa(wpaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (vh7) obj, this.s));
                break;
            default:
                kq7 kq7Var = (kq7) ii0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                fv6 fv6Var = kq7Var.g1;
                LongSparseIntArray longSparseIntArray = kq7Var.C0;
                if (System.currentTimeMillis() - kq7Var.n1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    kq7Var.k3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (fv6Var.f(user.id) == null) {
                        fv6Var.k(user.id, userFull);
                        kq7Var.o4.O(user.id);
                        sgb.v(kq7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                kq7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            kq7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    kq7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                kq7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ una(wpa wpaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, vh7 vh7Var, int i4, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = vh7Var;
        this.s = i4;
    }
}
