// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qe7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qe7(mj7 mj7Var, int i, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e7, code lost:
    
        if (r4.left != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00fc, code lost:
    
        r16 = r1;
        r1 = r7;
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fa, code lost:
    
        if (r4.migrated_to != null) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0155  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        boolean z;
        int size;
        int i2;
        TLRPC.Chat chat;
        uo6 uo6Var;
        ArrayList arrayList;
        TLRPC.Message message;
        int i3;
        TLRPC.Chat chat2;
        int i4;
        uo6 uo6Var2;
        uo6 uo6Var3;
        ArrayList arrayList2;
        byte b = this.a;
        int i5 = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7 mj7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = mj7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = mj7Var2.R;
                Integer num = 0;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList3 = new ArrayList(tL_messages_peerDialogs.dialogs);
                    mj7Var2.o(tL_messages_peerDialogs.dialogs);
                    mj7Var2.u0(tL_messages_peerDialogs);
                    TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                    tL_messages_dialogs.users.addAll(tL_messages_peerDialogs.users);
                    tL_messages_dialogs.chats.addAll(tL_messages_peerDialogs.chats);
                    tL_messages_dialogs.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs.messages.addAll(tL_messages_peerDialogs.messages);
                    uo6 uo6Var4 = new uo6();
                    uo6 uo6Var5 = new uo6();
                    uo6 uo6Var6 = new uo6();
                    for (int i6 = 0; i6 < tL_messages_peerDialogs.users.size(); i6++) {
                        TLRPC.User user = tL_messages_peerDialogs.users.get(i6);
                        uo6Var5.k(user.id, user);
                    }
                    for (int i7 = 0; i7 < tL_messages_peerDialogs.chats.size(); i7++) {
                        TLRPC.Chat chat3 = tL_messages_peerDialogs.chats.get(i7);
                        uo6Var6.k(chat3.id, chat3);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int i8 = 0;
                    while (i8 < tL_messages_peerDialogs.messages.size()) {
                        TLRPC.Message message2 = tL_messages_peerDialogs.messages.get(i8);
                        TLRPC.Peer peer = message2.peer_id;
                        Integer num2 = num;
                        long j = peer.channel_id;
                        if (j != 0) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) uo6Var6.f(j);
                            if (chat4 != null) {
                                break;
                            }
                            i4 = i8;
                            uo6Var2 = uo6Var5;
                            uo6 uo6Var7 = uo6Var6;
                            bb7 bb7Var = new bb7(mj7Var2.currentAccount, message2, uo6Var2, uo6Var7, false, false);
                            uo6Var3 = uo6Var7;
                            arrayList4.add(bb7Var);
                            long B0 = bb7.B0(bb7Var.k);
                            arrayList2 = (ArrayList) uo6Var4.f(B0);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(bb7Var);
                            uo6Var4.k(B0, arrayList2);
                        } else {
                            long j2 = peer.chat_id;
                            if (j2 != 0) {
                                TLRPC.Chat chat5 = (TLRPC.Chat) uo6Var6.f(j2);
                                if (chat5 != null) {
                                    break;
                                }
                            }
                            i4 = i8;
                            uo6Var2 = uo6Var5;
                            uo6 uo6Var72 = uo6Var6;
                            bb7 bb7Var2 = new bb7(mj7Var2.currentAccount, message2, uo6Var2, uo6Var72, false, false);
                            uo6Var3 = uo6Var72;
                            arrayList4.add(bb7Var2);
                            long B02 = bb7.B0(bb7Var2.k);
                            arrayList2 = (ArrayList) uo6Var4.f(B02);
                            if (arrayList2 == null) {
                            }
                            arrayList2.add(bb7Var2);
                            uo6Var4.k(B02, arrayList2);
                        }
                        i8 = i4 + 1;
                        uo6Var6 = uo6Var3;
                        uo6Var5 = uo6Var2;
                        num = num2;
                    }
                    Integer num3 = num;
                    uo6 uo6Var8 = uo6Var6;
                    boolean z2 = true;
                    if (!arrayList3.isEmpty()) {
                        i = 0;
                        if (arrayList3.get(0) instanceof TLRPC.TL_dialogFolder) {
                            z = 1;
                            size = arrayList3.size();
                            i2 = i;
                            while (i2 < size) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList3.get(i2);
                                dialog.pinned = z2;
                                si3.w(dialog);
                                boolean x = si3.x(dialog);
                                long j3 = dialog.id;
                                if (!x ? !si3.y(j3) || (chat = (TLRPC.Chat) uo6Var8.f(-dialog.id)) == null || chat.migrated_to == null : (chat2 = (TLRPC.Chat) uo6Var8.f(-j3)) == null || !chat2.left) {
                                    if (dialog.last_message_date != 0 || (arrayList = (ArrayList) uo6Var4.f(dialog.id)) == null) {
                                        uo6Var = uo6Var8;
                                    } else {
                                        uo6Var = uo6Var8;
                                        int i9 = TLObject.FLAG_31;
                                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                            bb7 bb7Var3 = (bb7) arrayList.get(i10);
                                            if (bb7Var3 != null && (message = bb7Var3.k) != null && (i3 = message.date) > i9) {
                                                i9 = i3;
                                            }
                                        }
                                        if (i9 > Integer.MIN_VALUE) {
                                            dialog.last_message_date = i9;
                                        }
                                    }
                                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                                    if (num4 == null) {
                                        num4 = num3;
                                    }
                                    concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num4.intValue(), dialog.read_inbox_max_id)));
                                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                                    if (num5 == null) {
                                        num5 = num3;
                                    }
                                    concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num5.intValue(), dialog.read_outbox_max_id)));
                                } else {
                                    uo6Var = uo6Var8;
                                }
                                i2++;
                                uo6Var8 = uo6Var;
                                z2 = true;
                            }
                            mj7Var2.getMessagesStorage().a.b(new ff7(mj7Var2, this.c, arrayList3, z, tL_messages_peerDialogs, uo6Var4, tL_messages_dialogs, (byte) 0));
                            break;
                        }
                    } else {
                        i = 0;
                    }
                    z = i;
                    size = arrayList3.size();
                    i2 = i;
                    while (i2 < size) {
                    }
                    mj7Var2.getMessagesStorage().a.b(new ff7(mj7Var2, this.c, arrayList3, z, tL_messages_peerDialogs, uo6Var4, tL_messages_dialogs, (byte) 0));
                }
                break;
            case 1:
                bm.f3(new wc5(mj7Var, tLObject, i5, (byte) 11));
                break;
            default:
                if (tL_error == null) {
                    mj7Var.getMessagesStorage().a.b(new wc5(mj7Var, (TLRPC.messages_Dialogs) tLObject, i5, (byte) 12));
                    break;
                } else {
                    bm.f3(new yg7(mj7Var, (byte) 8));
                    break;
                }
        }
    }
}
