// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class gg7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gg7(qh7 qh7Var, TLRPC.User user, long j, mkc mkcVar, int i) {
        this.d = qh7Var;
        this.e = user;
        this.b = j;
        this.f = mkcVar;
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
                qh7 qh7Var = (qh7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                mkc mkcVar = (mkc) obj;
                ConcurrentHashMap concurrentHashMap = qh7Var.l1;
                if (tL_error != null) {
                    ul.e3(new bc7(qh7Var, user, (byte) 1));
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
                    qh7Var.k4(tL_users_userFull.users, false);
                    qh7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = qh7Var.X1(Long.valueOf(userFull2.id));
                    qh7Var.getMessagesStorage().m2(userFull, false);
                    qh7Var.O1().p0(this.b, userFull.stories);
                    vg2 e = vg2.e(qh7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (mkcVar != null) {
                        mkcVar.a(userFull);
                    }
                    ul.e3(new vt6(qh7Var, userFull, user, this.c, (byte) 1));
                    break;
                }
                break;
            default:
                vz8 vz8Var = (vz8) obj3;
                vz8Var.getClass();
                ul.e3(new ve(vz8Var, tLObject, (gk7) obj2, this.b, this.c, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ gg7(vz8 vz8Var, gk7 gk7Var, long j, int i, ArrayList arrayList) {
        this.d = vz8Var;
        this.e = gk7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
