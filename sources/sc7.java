// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class sc7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sc7(ce7 ce7Var, TLRPC.User user, long j, gfc gfcVar, int i) {
        this.d = ce7Var;
        this.e = user;
        this.b = j;
        this.f = gfcVar;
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
                ce7 ce7Var = (ce7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                gfc gfcVar = (gfc) obj;
                ConcurrentHashMap concurrentHashMap = ce7Var.j1;
                if (tL_error != null) {
                    gl.d3(new m87(ce7Var, user, (byte) 1));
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
                    ce7Var.j4(tL_users_userFull.users, false);
                    ce7Var.c4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = ce7Var.X1(Long.valueOf(userFull2.id));
                    ce7Var.getMessagesStorage().l2(userFull, false);
                    ce7Var.O1().p0(this.b, userFull.stories);
                    jf2 e = jf2.e(ce7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (gfcVar != null) {
                        gfcVar.a(userFull);
                    }
                    gl.d3(new kq6(ce7Var, userFull, user, this.c, (byte) 1));
                    break;
                }
                break;
            default:
                zu8 zu8Var = (zu8) obj3;
                zu8Var.getClass();
                gl.d3(new ge(zu8Var, tLObject, (rg7) obj2, this.b, this.c, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ sc7(zu8 zu8Var, rg7 rg7Var, long j, int i, ArrayList arrayList) {
        this.d = zu8Var;
        this.e = rg7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
