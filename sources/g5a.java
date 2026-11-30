// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g5a implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j5a b;

    public /* synthetic */ g5a(j5a j5aVar, byte b) {
        this.a = b;
        this.b = j5aVar;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                j5a j5aVar = this.b;
                ze7 ze7Var = j5aVar.Z1;
                jdcVar.G = true;
                int M = hl.M(64.0f);
                arrayList.add(acc.D(hl.M(64.0f)));
                if (j5aVar.U1 || j5aVar.c2) {
                    M += j5aVar.Z0(true, arrayList, xd6.M0(2131753890, null), j5aVar.W1, false, false, -1);
                }
                if (!j5aVar.U1) {
                    if (TextUtils.isEmpty(j5aVar.l2) && !j5aVar.c2) {
                        jdcVar.V();
                        acc c = acc.c(1, R.drawable.msg2_folder, xd6.M0(2131744255, null));
                        c.r = true;
                        arrayList.add(c);
                        jdcVar.U();
                        M += hl.M(50.0f);
                    }
                    if (!j5aVar.c2 && ze7Var != null) {
                        M += j5aVar.Z0(true, arrayList, xd6.M0(2131753889, null), ze7Var.c, ze7Var.f, !ze7Var.e, 2);
                    }
                    M = M + j5aVar.Z0(false, arrayList, xd6.M0(2131753892, null), j5aVar.X1, j5aVar.p2 || j5aVar.o2, j5aVar.n2, 3) + j5aVar.Z0(false, arrayList, xd6.M0(2131753891, null), j5aVar.Y1, j5aVar.w2 || j5aVar.v2, j5aVar.u2, 4);
                }
                if (arrayList.size() <= ((j5aVar.U1 || !TextUtils.isEmpty(j5aVar.l2) || j5aVar.c2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(j5aVar.l2)) {
                        arrayList.add(a22.i(xd6.M0(2131747967, null), xd6.M0(2131747966, null)));
                    } else {
                        arrayList.add(a22.i(hl.T2(xd6.a0(null, null, j5aVar.l2.length() >= 3 ? 2131747964 : 2131747965, j5aVar.l2)), xd6.M0(2131747966, null)));
                    }
                }
                arrayList.add(acc.C(null));
                arrayList.add(acc.D(Math.max(0, hl.M(24.0f) + (((hl.q.y - (hl.M(12.0f) + M)) - hl.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                j5a j5aVar2 = this.b;
                ArrayList arrayList2 = j5aVar2.Y1;
                j5aVar2.v2 = false;
                j5aVar2.w2 = false;
                if (messages_botresults == null) {
                    j5aVar2.j2.O(true);
                    break;
                } else {
                    ef7.s1(j5aVar2.a).j4(messages_botresults.users, false);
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
                                int i2 = j5aVar2.C2;
                                j5aVar2.C2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = wec.h(j5aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new a77(j5aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    j5aVar2.t2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(j5aVar2.t2)) {
                        z = true;
                    }
                    j5aVar2.u2 = z;
                    j5aVar2.j2.O(true);
                    break;
                }
                break;
        }
    }
}
