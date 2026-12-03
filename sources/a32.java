// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a32 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h32 b;
    public final /* synthetic */ ah7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ a32(h32 h32Var, ah7 ah7Var, int i, byte b) {
        this.a = b;
        this.b = h32Var;
        this.c = ah7Var;
        this.d = i;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        ah7 ah7Var = this.c;
        h32 h32Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                h32Var.p0 = -1;
                h32Var.y0 = false;
                if (messages_botresults != null) {
                    ah7Var.k4(messages_botresults.users, false);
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
                                int i3 = h32Var.x0;
                                h32Var.x0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = ygc.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                ds6 ds6Var = new ds6();
                                u87 u87Var = new u87(i, tL_message, false, true);
                                ds6Var.e = u87Var;
                                TLRPC.Document F0 = u87Var.F0();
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
                                        ds6Var.a = tL_documentAttributeAudio.performer;
                                        ds6Var.b = tL_documentAttributeAudio.title;
                                        ds6Var.c = (int) tL_documentAttributeAudio.duration;
                                        h32Var.b0.add(ds6Var);
                                    }
                                }
                            }
                        }
                    }
                    h32Var.w0 = messages_botresults.next_offset;
                    h32Var.s0 = !TextUtils.isEmpty(r13);
                    h32Var.g0();
                    break;
                }
                break;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ArrayList arrayList2 = h32Var.a0;
                h32Var.j0 = -1;
                h32Var.l0 = false;
                if (messages_messages != null) {
                    ah7Var.k4(messages_messages.users, false);
                    ah7Var.d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        ds6 ds6Var2 = new ds6();
                        u87 u87Var2 = new u87(i, message, false, true);
                        ds6Var2.e = u87Var2;
                        TLRPC.Document F02 = u87Var2.F0();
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
                                ds6Var2.a = tL_documentAttributeAudio2.performer;
                                ds6Var2.b = tL_documentAttributeAudio2.title;
                                ds6Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(ds6Var2);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    h32Var.n0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    h32Var.o0 = z;
                    h32Var.g0();
                    break;
                }
                break;
        }
    }
}
