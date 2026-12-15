// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class naa implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qaa b;

    public /* synthetic */ naa(qaa qaaVar, byte b) {
        this.a = b;
        this.b = qaaVar;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rjc rjcVar = (rjc) obj2;
                qaa qaaVar = this.b;
                gj7 gj7Var = qaaVar.V1;
                rjcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(gic.F(bm.M(64.0f)));
                if (qaaVar.Q1 || qaaVar.Y1) {
                    M += qaaVar.T0(true, arrayList, hi6.M0(2131753891, null), qaaVar.S1, false, false, -1);
                }
                if (!qaaVar.Q1) {
                    if (TextUtils.isEmpty(qaaVar.h2) && !qaaVar.Y1) {
                        rjcVar.V();
                        gic c = gic.c(1, R.drawable.msg2_folder, hi6.M0(2131744166, null));
                        c.r = true;
                        arrayList.add(c);
                        rjcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!qaaVar.Y1 && gj7Var != null) {
                        M += qaaVar.T0(true, arrayList, hi6.M0(2131753890, null), gj7Var.c, gj7Var.f, !gj7Var.e, 2);
                    }
                    M = M + qaaVar.T0(false, arrayList, hi6.M0(2131753893, null), qaaVar.T1, qaaVar.l2 || qaaVar.k2, qaaVar.j2, 3) + qaaVar.T0(false, arrayList, hi6.M0(2131753892, null), qaaVar.U1, qaaVar.s2 || qaaVar.r2, qaaVar.q2, 4);
                }
                if (arrayList.size() <= ((qaaVar.Q1 || !TextUtils.isEmpty(qaaVar.h2) || qaaVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(qaaVar.h2)) {
                        arrayList.add(j32.i(hi6.M0(2131747890, null), hi6.M0(2131747889, null)));
                    } else {
                        arrayList.add(j32.i(bm.V2(hi6.a0(null, null, qaaVar.h2.length() >= 3 ? 2131747887 : 2131747888, qaaVar.h2)), hi6.M0(2131747889, null)));
                    }
                }
                arrayList.add(gic.E(null));
                arrayList.add(gic.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                qaa qaaVar2 = this.b;
                ArrayList arrayList2 = qaaVar2.U1;
                qaaVar2.r2 = false;
                qaaVar2.s2 = false;
                if (messages_botresults == null) {
                    qaaVar2.f2.O(true);
                    break;
                } else {
                    lj7.s1(qaaVar2.a).k4(messages_botresults.users, false);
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
                                int i2 = qaaVar2.y2;
                                qaaVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = dlc.h(qaaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new ab7(qaaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    qaaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(qaaVar2.p2)) {
                        z = true;
                    }
                    qaaVar2.q2 = z;
                    qaaVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
