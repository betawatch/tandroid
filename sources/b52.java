// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class b52 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i52 b;
    public final /* synthetic */ cq7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ b52(i52 i52Var, cq7 cq7Var, int i, byte b) {
        this.a = b;
        this.b = i52Var;
        this.c = cq7Var;
        this.d = i;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        cq7 cq7Var = this.c;
        i52 i52Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                i52Var.s0 = -1;
                i52Var.B0 = false;
                if (messages_botresults != null) {
                    cq7Var.p4(messages_botresults.users, false);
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
                                int i3 = i52Var.A0;
                                i52Var.A0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = yuc.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                c17 c17Var = new c17();
                                qh7 qh7Var = new qh7(i, tL_message, false, true);
                                c17Var.e = qh7Var;
                                TLRPC.Document I0 = qh7Var.I0();
                                if (I0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= I0.attributes.size()) {
                                            tL_documentAttributeAudio = null;
                                        } else if (I0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                            tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) I0.attributes.get(i4);
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        c17Var.a = tL_documentAttributeAudio.performer;
                                        c17Var.b = tL_documentAttributeAudio.title;
                                        c17Var.c = (int) tL_documentAttributeAudio.duration;
                                        i52Var.e0.add(c17Var);
                                    }
                                }
                            }
                        }
                    }
                    i52Var.z0 = messages_botresults.next_offset;
                    i52Var.v0 = !TextUtils.isEmpty(r13);
                    i52Var.g0();
                    break;
                }
                break;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ArrayList arrayList2 = i52Var.d0;
                i52Var.m0 = -1;
                i52Var.o0 = false;
                if (messages_messages != null) {
                    cq7Var.p4(messages_messages.users, false);
                    cq7Var.i4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        c17 c17Var2 = new c17();
                        qh7 qh7Var2 = new qh7(i, message, false, true);
                        c17Var2.e = qh7Var2;
                        TLRPC.Document I02 = qh7Var2.I0();
                        if (I02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= I02.attributes.size()) {
                                    tL_documentAttributeAudio2 = null;
                                } else if (I02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                    tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) I02.attributes.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                c17Var2.a = tL_documentAttributeAudio2.performer;
                                c17Var2.b = tL_documentAttributeAudio2.title;
                                c17Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(c17Var2);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    i52Var.q0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    i52Var.r0 = z;
                    i52Var.g0();
                    break;
                }
                break;
        }
    }
}
