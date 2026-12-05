// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h8a implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k8a b;

    public /* synthetic */ h8a(k8a k8aVar, byte b) {
        this.a = b;
        this.b = k8aVar;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ahc ahcVar = (ahc) obj2;
                k8a k8aVar = this.b;
                fh7 fh7Var = k8aVar.V1;
                ahcVar.G = true;
                int M = pl.M(64.0f);
                arrayList.add(rfc.E(pl.M(64.0f)));
                if (k8aVar.Q1 || k8aVar.Y1) {
                    M += k8aVar.T0(true, arrayList, ag6.M0(2131753890, null), k8aVar.S1, false, false, -1);
                }
                if (!k8aVar.Q1) {
                    if (TextUtils.isEmpty(k8aVar.h2) && !k8aVar.Y1) {
                        ahcVar.V();
                        rfc c = rfc.c(1, R.drawable.msg2_folder, ag6.M0(2131744204, null));
                        c.r = true;
                        arrayList.add(c);
                        ahcVar.U();
                        M += pl.M(50.0f);
                    }
                    if (!k8aVar.Y1 && fh7Var != null) {
                        M += k8aVar.T0(true, arrayList, ag6.M0(2131753889, null), fh7Var.c, fh7Var.f, !fh7Var.e, 2);
                    }
                    M = M + k8aVar.T0(false, arrayList, ag6.M0(2131753892, null), k8aVar.T1, k8aVar.l2 || k8aVar.k2, k8aVar.j2, 3) + k8aVar.T0(false, arrayList, ag6.M0(2131753891, null), k8aVar.U1, k8aVar.s2 || k8aVar.r2, k8aVar.q2, 4);
                }
                if (arrayList.size() <= ((k8aVar.Q1 || !TextUtils.isEmpty(k8aVar.h2) || k8aVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(k8aVar.h2)) {
                        arrayList.add(e32.i(ag6.M0(2131747922, null), ag6.M0(2131747921, null)));
                    } else {
                        arrayList.add(e32.i(pl.U2(ag6.a0(null, null, k8aVar.h2.length() >= 3 ? 2131747919 : 2131747920, k8aVar.h2)), ag6.M0(2131747921, null)));
                    }
                }
                arrayList.add(rfc.D(null));
                arrayList.add(rfc.E(Math.max(0, pl.M(24.0f) + (((pl.q.y - (pl.M(12.0f) + M)) - pl.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                k8a k8aVar2 = this.b;
                ArrayList arrayList2 = k8aVar2.U1;
                k8aVar2.r2 = false;
                k8aVar2.s2 = false;
                if (messages_botresults == null) {
                    k8aVar2.f2.O(true);
                    break;
                } else {
                    kh7.s1(k8aVar2.a).k4(messages_botresults.users, false);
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
                                int i2 = k8aVar2.y2;
                                k8aVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = nic.h(k8aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new e97(k8aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    k8aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(k8aVar2.p2)) {
                        z = true;
                    }
                    k8aVar2.q2 = z;
                    k8aVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
