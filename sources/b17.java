// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b17 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a38 d;

    public /* synthetic */ b17(a38 a38Var, int i, int i2, byte b) {
        this.a = b;
        this.d = a38Var;
        this.b = i;
        this.c = i2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                an.h3(new a21(a38Var, this.b, (Object) tL_error, (Object) tLObject, this.c, (byte) 2));
                break;
            case 1:
                kq7 kq7Var = (kq7) a38Var;
                LongSparseIntArray longSparseIntArray = kq7Var.U0;
                int i = 0;
                if (tL_error == null) {
                    eqc eqcVar = (eqc) tLObject;
                    if (eqcVar instanceof iqc) {
                        an.h3(new us1((Object) kq7Var, (Object) eqcVar, this.b, this.c, (byte) 7));
                        break;
                    } else {
                        if (eqcVar instanceof hqc) {
                            TLRPC.TL_updates_state tL_updates_state = eqcVar.intermediate_state;
                            kq7Var.a1(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                        }
                        fv6 fv6Var = new fv6();
                        fv6 fv6Var2 = new fv6();
                        for (int i2 = 0; i2 < eqcVar.users.size(); i2++) {
                            TLRPC.User user = eqcVar.users.get(i2);
                            fv6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < eqcVar.chats.size(); i3++) {
                            TLRPC.Chat chat = eqcVar.chats.get(i3);
                            fv6Var2.k(chat.id, chat);
                        }
                        ArrayList arrayList = new ArrayList();
                        if (!eqcVar.other_updates.isEmpty()) {
                            while (i < eqcVar.other_updates.size()) {
                                x9c x9cVar = eqcVar.other_updates.get(i);
                                if (x9cVar instanceof scc) {
                                    arrayList.add((scc) x9cVar);
                                    eqcVar.other_updates.remove(i);
                                } else {
                                    if (kq7.Z1(x9cVar) == 2) {
                                        long W1 = kq7.W1(x9cVar);
                                        int i4 = longSparseIntArray.get(W1);
                                        if (i4 == 0 && (i4 = kq7Var.getMessagesStorage().P(W1)) != 0) {
                                            longSparseIntArray.put(W1, i4);
                                        }
                                        if (i4 != 0 && kq7.X1(x9cVar) <= i4) {
                                            eqcVar.other_updates.remove(i);
                                        }
                                    }
                                    i++;
                                }
                                i--;
                                i++;
                            }
                        }
                        an.h3(new xd7(kq7Var, eqcVar, (byte) 4));
                        kq7Var.getMessagesStorage().a.b(new j75((Object) kq7Var, (Object) eqcVar, (Object) arrayList, (Object) fv6Var, (Object) fv6Var2, (byte) 23));
                        break;
                    }
                } else {
                    kq7Var.d2 = false;
                    kq7Var.getConnectionsManager().setIsUpdating(false);
                    mk4.b("received: isUpdating = false");
                    break;
                }
                break;
            default:
                an.h3(new aya((s1b) a38Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                break;
        }
    }
}
