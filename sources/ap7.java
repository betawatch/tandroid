// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ap7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ap7(kq7 kq7Var, TLRPC.User user, long j, qhe qheVar, int i) {
        this.d = kq7Var;
        this.e = user;
        this.b = j;
        this.f = qheVar;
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
                kq7 kq7Var = (kq7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                qhe qheVar = (qhe) obj;
                ConcurrentHashMap concurrentHashMap = kq7Var.o1;
                if (tL_error != null) {
                    an.h3(new mk7(kq7Var, user, (byte) 1));
                    break;
                } else {
                    mqc mqcVar = (mqc) tLObject;
                    TLRPC.UserFull userFull = mqcVar.full_user;
                    int size = mqcVar.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            TLRPC.User user2 = mqcVar.users.get(i);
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
                    kq7Var.q4(mqcVar.users, false);
                    kq7Var.j4(mqcVar.chats, false);
                    TLRPC.UserFull userFull2 = mqcVar.full_user;
                    userFull2.user = kq7Var.b2(Long.valueOf(userFull2.id));
                    kq7Var.getMessagesStorage().q2(userFull, false);
                    kq7Var.S1().p0(this.b, userFull.stories);
                    fj2 e = fj2.e(kq7Var.currentAccount);
                    TLRPC.UserFull userFull3 = mqcVar.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (qheVar != null) {
                        qheVar.a(userFull);
                    }
                    an.h3(new n27(kq7Var, userFull, user, this.c, (byte) 1));
                    break;
                }
                break;
            default:
                aa9 aa9Var = (aa9) obj3;
                aa9Var.getClass();
                an.h3(new cg(aa9Var, tLObject, (at7) obj2, this.b, this.c, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ ap7(aa9 aa9Var, at7 at7Var, long j, int i, ArrayList arrayList) {
        this.d = aa9Var;
        this.e = at7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
