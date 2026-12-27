// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n07 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ m28 d;

    public /* synthetic */ n07(m28 m28Var, int i, int i2, byte b) {
        this.a = b;
        this.d = m28Var;
        this.b = i;
        this.c = i2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m28 m28Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                an.h3(new z11(m28Var, this.b, (Object) tL_error, (Object) tLObject, this.c, (byte) 2));
                break;
            case 1:
                wp7 wp7Var = (wp7) m28Var;
                LongSparseIntArray longSparseIntArray = wp7Var.U0;
                int i = 0;
                if (tL_error == null) {
                    woc wocVar = (woc) tLObject;
                    if (wocVar instanceof apc) {
                        an.h3(new ts1((Object) wp7Var, (Object) wocVar, this.b, this.c, (byte) 7));
                        break;
                    } else {
                        if (wocVar instanceof zoc) {
                            TLRPC.TL_updates_state tL_updates_state = wocVar.intermediate_state;
                            wp7Var.a1(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                        }
                        dv6 dv6Var = new dv6();
                        dv6 dv6Var2 = new dv6();
                        for (int i2 = 0; i2 < wocVar.users.size(); i2++) {
                            TLRPC.User user = wocVar.users.get(i2);
                            dv6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < wocVar.chats.size(); i3++) {
                            TLRPC.Chat chat = wocVar.chats.get(i3);
                            dv6Var2.k(chat.id, chat);
                        }
                        ArrayList arrayList = new ArrayList();
                        if (!wocVar.other_updates.isEmpty()) {
                            while (i < wocVar.other_updates.size()) {
                                p8c p8cVar = wocVar.other_updates.get(i);
                                if (p8cVar instanceof kbc) {
                                    arrayList.add((kbc) p8cVar);
                                    wocVar.other_updates.remove(i);
                                } else {
                                    if (wp7.Z1(p8cVar) == 2) {
                                        long W1 = wp7.W1(p8cVar);
                                        int i4 = longSparseIntArray.get(W1);
                                        if (i4 == 0 && (i4 = wp7Var.getMessagesStorage().P(W1)) != 0) {
                                            longSparseIntArray.put(W1, i4);
                                        }
                                        if (i4 != 0 && wp7.X1(p8cVar) <= i4) {
                                            wocVar.other_updates.remove(i);
                                        }
                                    }
                                    i++;
                                }
                                i--;
                                i++;
                            }
                        }
                        an.h3(new md7(wp7Var, wocVar, (byte) 3));
                        wp7Var.getMessagesStorage().a.b(new i75((Object) wp7Var, (Object) wocVar, (Object) arrayList, (Object) dv6Var, (Object) dv6Var2, (byte) 23));
                        break;
                    }
                } else {
                    wp7Var.d2 = false;
                    wp7Var.getConnectionsManager().setIsUpdating(false);
                    lk4.b("received: isUpdating = false");
                    break;
                }
                break;
            default:
                an.h3(new axa((t0b) m28Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                break;
        }
    }
}
