// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r22 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y22 b;
    public final /* synthetic */ ye7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ r22(y22 y22Var, ye7 ye7Var, int i, byte b) {
        this.a = b;
        this.b = y22Var;
        this.c = ye7Var;
        this.d = i;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        ye7 ye7Var = this.c;
        y22 y22Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                y22Var.e0 = -1;
                y22Var.n0 = false;
                if (messages_botresults != null) {
                    ye7Var.k4(messages_botresults.users, false);
                    ArrayList<TLRPC.BotInlineResult> arrayList = messages_botresults.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.BotInlineResult botInlineResult = arrayList.get(i2);
                        i2++;
                        TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                            TLRPC.TL_botInlineMediaResult tL_botInlineMediaResult = (TLRPC.TL_botInlineMediaResult) botInlineResult2;
                            if (tL_botInlineMediaResult.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i3 = y22Var.m0;
                                y22Var.m0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                cq6 cq6Var = new cq6();
                                s67 s67Var = new s67(i, tL_message, false, true);
                                cq6Var.e = s67Var;
                                TLRPC.Document F0 = s67Var.F0();
                                if (F0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= F0.attributes.size()) {
                                            tL_documentAttributeAudio = null;
                                        } else if (F0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                            tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) F0.attributes.get(i4);
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        cq6Var.a = tL_documentAttributeAudio.performer;
                                        cq6Var.b = tL_documentAttributeAudio.title;
                                        cq6Var.c = (int) tL_documentAttributeAudio.duration;
                                        y22Var.N.add(cq6Var);
                                    }
                                }
                            }
                        }
                    }
                    y22Var.l0 = messages_botresults.next_offset;
                    y22Var.h0 = !TextUtils.isEmpty(r13);
                    y22Var.S();
                    break;
                }
                break;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ArrayList arrayList2 = y22Var.M;
                y22Var.V = -1;
                y22Var.a0 = false;
                if (messages_messages != null) {
                    ye7Var.k4(messages_messages.users, false);
                    ye7Var.d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        cq6 cq6Var2 = new cq6();
                        s67 s67Var2 = new s67(i, message, false, true);
                        cq6Var2.e = s67Var2;
                        TLRPC.Document F02 = s67Var2.F0();
                        if (F02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= F02.attributes.size()) {
                                    tL_documentAttributeAudio2 = null;
                                } else if (F02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                    tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) F02.attributes.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                cq6Var2.a = tL_documentAttributeAudio2.performer;
                                cq6Var2.b = tL_documentAttributeAudio2.title;
                                cq6Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(cq6Var2);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    y22Var.c0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    y22Var.d0 = z;
                    y22Var.S();
                    break;
                }
                break;
        }
    }
}
