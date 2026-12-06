// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class cs6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ut7 d;

    public /* synthetic */ cs6(ut7 ut7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = ut7Var;
        this.b = i;
        this.c = i2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                ul.e3(new l01((MediaController) ut7Var, this.b, tL_error, tLObject, this.c));
                break;
            case 1:
                qh7 qh7Var = (qh7) ut7Var;
                LongSparseIntArray longSparseIntArray = qh7Var.R0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        ul.e3(new hr1((Object) qh7Var, (Object) updates_difference, this.b, this.c, (byte) 7));
                        break;
                    } else {
                        if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                            TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                            qh7Var.Y0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                        }
                        qm6 qm6Var = new qm6();
                        qm6 qm6Var2 = new qm6();
                        for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                            TLRPC.User user = updates_difference.users.get(i2);
                            qm6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                            TLRPC.Chat chat = updates_difference.chats.get(i3);
                            qm6Var2.k(chat.id, chat);
                        }
                        ArrayList arrayList = new ArrayList();
                        if (!updates_difference.other_updates.isEmpty()) {
                            while (i < updates_difference.other_updates.size()) {
                                TLRPC.Update update = updates_difference.other_updates.get(i);
                                if (update instanceof TL_update.TL_updateMessageID) {
                                    arrayList.add((TL_update.TL_updateMessageID) update);
                                    updates_difference.other_updates.remove(i);
                                } else {
                                    if (qh7.V1(update) == 2) {
                                        long S1 = qh7.S1(update);
                                        int i4 = longSparseIntArray.get(S1);
                                        if (i4 == 0 && (i4 = qh7Var.getMessagesStorage().O(S1)) != 0) {
                                            longSparseIntArray.put(S1, i4);
                                        }
                                        if (i4 != 0 && qh7.T1(update) <= i4) {
                                            updates_difference.other_updates.remove(i);
                                        }
                                    }
                                    i++;
                                }
                                i--;
                                i++;
                            }
                        }
                        ul.e3(new od7(qh7Var, updates_difference, (byte) 13));
                        qh7Var.getMessagesStorage().a.b(new r05((Object) qh7Var, (Object) updates_difference, (Object) arrayList, (Object) qm6Var, (Object) qm6Var2, (byte) 24));
                        break;
                    }
                } else {
                    qh7Var.a2 = false;
                    qh7Var.getConnectionsManager().setIsUpdating(false);
                    if4.b("received: isUpdating = false");
                    break;
                }
                break;
            default:
                ul.e3(new qma((oqa) ut7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                break;
        }
    }
}
