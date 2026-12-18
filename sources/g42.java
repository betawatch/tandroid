// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g42 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n42 b;
    public final /* synthetic */ ep7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ g42(n42 n42Var, ep7 ep7Var, int i, byte b) {
        this.a = b;
        this.b = n42Var;
        this.c = ep7Var;
        this.d = i;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        ep7 ep7Var = this.c;
        n42 n42Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                n42Var.s0 = -1;
                n42Var.B0 = false;
                if (messages_botresults != null) {
                    ep7Var.k4(messages_botresults.users, false);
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
                                int i3 = n42Var.A0;
                                n42Var.A0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = ztc.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                g07 g07Var = new g07();
                                ug7 ug7Var = new ug7(i, tL_message, false, true);
                                g07Var.e = ug7Var;
                                TLRPC.Document F0 = ug7Var.F0();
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
                                        g07Var.a = tL_documentAttributeAudio.performer;
                                        g07Var.b = tL_documentAttributeAudio.title;
                                        g07Var.c = (int) tL_documentAttributeAudio.duration;
                                        n42Var.e0.add(g07Var);
                                    }
                                }
                            }
                        }
                    }
                    n42Var.z0 = messages_botresults.next_offset;
                    n42Var.v0 = !TextUtils.isEmpty(r13);
                    n42Var.g0();
                    break;
                }
                break;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ArrayList arrayList2 = n42Var.d0;
                n42Var.m0 = -1;
                n42Var.o0 = false;
                if (messages_messages != null) {
                    ep7Var.k4(messages_messages.users, false);
                    ep7Var.d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        g07 g07Var2 = new g07();
                        ug7 ug7Var2 = new ug7(i, message, false, true);
                        g07Var2.e = ug7Var2;
                        TLRPC.Document F02 = ug7Var2.F0();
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
                                g07Var2.a = tL_documentAttributeAudio2.performer;
                                g07Var2.b = tL_documentAttributeAudio2.title;
                                g07Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(g07Var2);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    n42Var.q0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    n42Var.r0 = z;
                    n42Var.g0();
                    break;
                }
                break;
        }
    }
}
