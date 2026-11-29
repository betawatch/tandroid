// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h4a implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k4a b;

    public /* synthetic */ h4a(k4a k4aVar, byte b) {
        this.a = b;
        this.b = k4aVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                k4a k4aVar = this.b;
                te7 te7Var = k4aVar.Z1;
                nccVar.G = true;
                int L = hm.L(64.0f);
                arrayList.add(ebc.D(hm.L(64.0f)));
                if (k4aVar.U1 || k4aVar.c2) {
                    L += k4aVar.Z0(true, arrayList, nd6.M0(2131753866, null), k4aVar.W1, false, false, -1);
                }
                if (!k4aVar.U1) {
                    if (TextUtils.isEmpty(k4aVar.l2) && !k4aVar.c2) {
                        nccVar.V();
                        ebc c = ebc.c(1, R.drawable.msg2_folder, nd6.M0(2131744231, null));
                        c.r = true;
                        arrayList.add(c);
                        nccVar.U();
                        L += hm.L(50.0f);
                    }
                    if (!k4aVar.c2 && te7Var != null) {
                        L += k4aVar.Z0(true, arrayList, nd6.M0(2131753865, null), te7Var.c, te7Var.f, !te7Var.e, 2);
                    }
                    L = L + k4aVar.Z0(false, arrayList, nd6.M0(2131753868, null), k4aVar.X1, k4aVar.p2 || k4aVar.o2, k4aVar.n2, 3) + k4aVar.Z0(false, arrayList, nd6.M0(2131753867, null), k4aVar.Y1, k4aVar.w2 || k4aVar.v2, k4aVar.u2, 4);
                }
                if (arrayList.size() <= ((k4aVar.U1 || !TextUtils.isEmpty(k4aVar.l2) || k4aVar.c2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(k4aVar.l2)) {
                        arrayList.add(w22.i(nd6.M0(2131747943, null), nd6.M0(2131747942, null)));
                    } else {
                        arrayList.add(w22.i(hm.S2(nd6.a0(null, null, k4aVar.l2.length() >= 3 ? 2131747940 : 2131747941, k4aVar.l2)), nd6.M0(2131747942, null)));
                    }
                }
                arrayList.add(ebc.C(null));
                arrayList.add(ebc.D(Math.max(0, hm.L(24.0f) + (((hm.q.y - (hm.L(12.0f) + L)) - hm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                k4a k4aVar2 = this.b;
                ArrayList arrayList2 = k4aVar2.Y1;
                k4aVar2.v2 = false;
                k4aVar2.w2 = false;
                if (messages_botresults == null) {
                    k4aVar2.j2.O(true);
                    break;
                } else {
                    ye7.t1(k4aVar2.a).k4(messages_botresults.users, false);
                    ArrayList<TLRPC.BotInlineResult> arrayList3 = messages_botresults.results;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.BotInlineResult botInlineResult = arrayList3.get(i);
                        i++;
                        TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                            TLRPC.TL_botInlineMediaResult tL_botInlineMediaResult = (TLRPC.TL_botInlineMediaResult) botInlineResult2;
                            if (tL_botInlineMediaResult.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i2 = k4aVar2.C2;
                                k4aVar2.C2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(k4aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new s67(k4aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    k4aVar2.t2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(k4aVar2.t2)) {
                        z = true;
                    }
                    k4aVar2.u2 = z;
                    k4aVar2.j2.O(true);
                    break;
                }
                break;
        }
    }
}
