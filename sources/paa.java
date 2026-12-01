// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class paa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ paa(fg7 fg7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = fg7Var;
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
        bg0 bg0Var = this.b;
        switch (b) {
            case 0:
                nca ncaVar = (nca) bg0Var;
                ncaVar.getMessagesStorage().a.c(new paa(ncaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (a87) obj, this.s, (byte) 1));
                break;
            case 1:
                nca ncaVar2 = (nca) bg0Var;
                vi7 messagesStorage = ncaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.k1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                gl.d3(new waa(ncaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (a87) obj, this.s));
                break;
            default:
                fg7 fg7Var = (fg7) bg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                gl6 gl6Var = fg7Var.b1;
                LongSparseIntArray longSparseIntArray = fg7Var.x0;
                if (System.currentTimeMillis() - fg7Var.i1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    fg7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (gl6Var.f(user.id) == null) {
                        gl6Var.k(user.id, userFull);
                        fg7Var.j4.M(user.id);
                        i2b.v(fg7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                fg7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            fg7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    fg7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                fg7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ paa(nca ncaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, a87 a87Var, int i4, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = a87Var;
        this.s = i4;
    }
}
