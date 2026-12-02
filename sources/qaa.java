// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class qaa implements Runnable {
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

    public /* synthetic */ qaa(fg7 fg7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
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
                oca ocaVar = (oca) bg0Var;
                ocaVar.getMessagesStorage().a.c(new qaa(ocaVar, this.c, this.d ? 1 : 0, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, (TLRPC.Message) tLObject, (z77) obj, this.s, (byte) 1));
                break;
            case 1:
                oca ocaVar2 = (oca) bg0Var;
                vi7 messagesStorage = ocaVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.k1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                gl.d3(new xaa(ocaVar2, this.e, (TLRPC.Message) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (TLRPC.Message) tLObject, (z77) obj, this.s));
                break;
            default:
                fg7 fg7Var = (fg7) bg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                fl6 fl6Var = fg7Var.b1;
                LongSparseIntArray longSparseIntArray = fg7Var.x0;
                if (System.currentTimeMillis() - fg7Var.i1.get(user.id, 0L) > (user.bot ? 5000 : 60000)) {
                    fg7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (fl6Var.f(user.id) == null) {
                        fl6Var.k(user.id, userFull);
                        fg7Var.j4.M(user.id);
                        j2b.v(fg7Var.currentAccount, false).N(userFull);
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
    public /* synthetic */ qaa(oca ocaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, z77 z77Var, int i4, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = z77Var;
        this.s = i4;
    }
}
