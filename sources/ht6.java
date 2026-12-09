// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zu7 d;

    public /* synthetic */ ht6(zu7 zu7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = zu7Var;
        this.b = i;
        this.c = i2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                bm.f3(new q01((MediaController) zu7Var, this.b, tL_error, tLObject, this.c));
                break;
            case 1:
                xi7 xi7Var = (xi7) zu7Var;
                LongSparseIntArray longSparseIntArray = xi7Var.R0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        bm.f3(new mr1((Object) xi7Var, (Object) updates_difference, this.b, this.c, (byte) 7));
                        break;
                    } else {
                        if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                            TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                            xi7Var.Y0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                        }
                        wn6 wn6Var = new wn6();
                        wn6 wn6Var2 = new wn6();
                        for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                            TLRPC.User user = updates_difference.users.get(i2);
                            wn6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                            TLRPC.Chat chat = updates_difference.chats.get(i3);
                            wn6Var2.k(chat.id, chat);
                        }
                        ArrayList arrayList = new ArrayList();
                        if (!updates_difference.other_updates.isEmpty()) {
                            while (i < updates_difference.other_updates.size()) {
                                TLRPC.Update update = updates_difference.other_updates.get(i);
                                if (update instanceof TL_update.TL_updateMessageID) {
                                    arrayList.add((TL_update.TL_updateMessageID) update);
                                    updates_difference.other_updates.remove(i);
                                } else {
                                    if (xi7.V1(update) == 2) {
                                        long S1 = xi7.S1(update);
                                        int i4 = longSparseIntArray.get(S1);
                                        if (i4 == 0 && (i4 = xi7Var.getMessagesStorage().O(S1)) != 0) {
                                            longSparseIntArray.put(S1, i4);
                                        }
                                        if (i4 != 0 && xi7.T1(update) <= i4) {
                                            updates_difference.other_updates.remove(i);
                                        }
                                    }
                                    i++;
                                }
                                i--;
                                i++;
                            }
                        }
                        bm.f3(new le7(xi7Var, updates_difference, (byte) 16));
                        xi7Var.getMessagesStorage().a.b(new v15((Object) xi7Var, (Object) updates_difference, (Object) arrayList, (Object) wn6Var, (Object) wn6Var2, (byte) 24));
                        break;
                    }
                } else {
                    xi7Var.a2 = false;
                    xi7Var.getConnectionsManager().setIsUpdating(false);
                    mf4.b("received: isUpdating = false");
                    break;
                }
                break;
            default:
                bm.f3(new mna((kra) zu7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                break;
        }
    }
}
