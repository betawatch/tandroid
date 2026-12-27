// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class mo7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mo7(wp7 wp7Var, TLRPC.User user, long j, ege egeVar, int i) {
        this.d = wp7Var;
        this.e = user;
        this.b = j;
        this.f = egeVar;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ege egeVar = (ege) obj;
                ConcurrentHashMap concurrentHashMap = wp7Var.o1;
                if (tL_error != null) {
                    an.h3(new yj7(wp7Var, user, (byte) 1));
                    break;
                } else {
                    epc epcVar = (epc) tLObject;
                    TLRPC.UserFull userFull = epcVar.full_user;
                    int size = epcVar.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            TLRPC.User user2 = epcVar.users.get(i);
                            if (user2 != null) {
                                long j = user2.id;
                                if (j == user.id && user2.bot && !user2.min) {
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j));
                                    if (num == null || user2.bot_info_version > num.intValue()) {
                                        concurrentHashMap.put(Long.valueOf(user2.id), Integer.valueOf(user2.bot_info_version));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    wp7Var.q4(epcVar.users, false);
                    wp7Var.j4(epcVar.chats, false);
                    TLRPC.UserFull userFull2 = epcVar.full_user;
                    userFull2.user = wp7Var.b2(Long.valueOf(userFull2.id));
                    wp7Var.getMessagesStorage().q2(userFull, false);
                    wp7Var.S1().p0(this.b, userFull.stories);
                    ej2 e = ej2.e(wp7Var.currentAccount);
                    TLRPC.UserFull userFull3 = epcVar.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (egeVar != null) {
                        egeVar.a(userFull);
                    }
                    an.h3(new z17(wp7Var, userFull, user, this.c, (byte) 1));
                    break;
                }
                break;
            default:
                b99 b99Var = (b99) obj3;
                b99Var.getClass();
                an.h3(new cg(b99Var, tLObject, (ms7) obj2, this.b, this.c, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ mo7(b99 b99Var, ms7 ms7Var, long j, int i, ArrayList arrayList) {
        this.d = b99Var;
        this.e = ms7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
