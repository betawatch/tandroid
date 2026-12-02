// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class pf7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pf7(zg7 zg7Var, TLRPC.User user, long j, qic qicVar, int i) {
        this.d = zg7Var;
        this.e = user;
        this.b = j;
        this.f = qicVar;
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
                zg7 zg7Var = (zg7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                qic qicVar = (qic) obj;
                ConcurrentHashMap concurrentHashMap = zg7Var.j1;
                if (tL_error != null) {
                    ol.d3(new ib7(zg7Var, user, (byte) 1));
                    break;
                } else {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject;
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    int size = tL_users_userFull.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            TLRPC.User user2 = tL_users_userFull.users.get(i);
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
                    zg7Var.i4(tL_users_userFull.users, false);
                    zg7Var.b4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = zg7Var.X1(Long.valueOf(userFull2.id));
                    zg7Var.getMessagesStorage().l2(userFull, false);
                    zg7Var.O1().p0(this.b, userFull.stories);
                    qg2 e = qg2.e(zg7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (qicVar != null) {
                        qicVar.a(userFull);
                    }
                    ol.d3(new et6(zg7Var, userFull, user, this.c, (byte) 1));
                    break;
                }
                break;
            default:
                dy8 dy8Var = (dy8) obj3;
                dy8Var.getClass();
                ol.d3(new oe(dy8Var, tLObject, (pj7) obj2, this.b, this.c, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ pf7(dy8 dy8Var, pj7 pj7Var, long j, int i, ArrayList arrayList) {
        this.d = dy8Var;
        this.e = pj7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
