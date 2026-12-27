// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qja implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vja b;

    public /* synthetic */ qja(vja vjaVar, byte b) {
        this.a = b;
        this.b = vjaVar;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                vja vjaVar = this.b;
                fq7 fq7Var = vjaVar.Y1;
                wdeVar.J = true;
                int M = an.M(64.0f);
                arrayList.add(lce.F(an.M(64.0f)));
                if (vjaVar.T1 || vjaVar.b2) {
                    M += vjaVar.U0(true, arrayList, qo6.M0(2131753859, null), vjaVar.V1, false, false, -1);
                }
                if (!vjaVar.T1) {
                    if (TextUtils.isEmpty(vjaVar.k2) && !vjaVar.b2) {
                        wdeVar.V();
                        lce c = lce.c(1, R.drawable.msg2_folder, qo6.M0(2131744059, null));
                        c.r = true;
                        arrayList.add(c);
                        wdeVar.U();
                        M += an.M(50.0f);
                    }
                    if (!vjaVar.b2 && fq7Var != null) {
                        M += vjaVar.U0(true, arrayList, qo6.M0(2131753858, null), fq7Var.c, fq7Var.f, !fq7Var.e, 2);
                    }
                    M = M + vjaVar.U0(false, arrayList, qo6.M0(2131753861, null), vjaVar.W1, vjaVar.o2 || vjaVar.n2, vjaVar.m2, 3) + vjaVar.U0(false, arrayList, qo6.M0(2131753860, null), vjaVar.X1, vjaVar.v2 || vjaVar.u2, vjaVar.t2, 4);
                }
                if (arrayList.size() <= ((vjaVar.T1 || !TextUtils.isEmpty(vjaVar.k2) || vjaVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(vjaVar.k2)) {
                        arrayList.add(b52.i(qo6.M0(2131747813, null), qo6.M0(2131747812, null)));
                    } else {
                        arrayList.add(b52.i(an.X2(qo6.a0(null, null, vjaVar.k2.length() >= 3 ? 2131747810 : 2131747811, vjaVar.k2)), qo6.M0(2131747812, null)));
                    }
                }
                arrayList.add(lce.E(null));
                arrayList.add(lce.F(Math.max(0, an.M(24.0f) + (((an.q.y - (an.M(12.0f) + M)) - an.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                vja vjaVar2 = this.b;
                ArrayList arrayList2 = vjaVar2.X1;
                vjaVar2.u2 = false;
                vjaVar2.v2 = false;
                if (messages_botresults == null) {
                    vjaVar2.i2.O(true);
                    break;
                } else {
                    kq7.w1(vjaVar2.a).q4(messages_botresults.users, false);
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
                                int i2 = vjaVar2.B2;
                                vjaVar2.B2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = mfe.h(vjaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new vh7(vjaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    vjaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(vjaVar2.s2)) {
                        z = true;
                    }
                    vjaVar2.t2 = z;
                    vjaVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}
