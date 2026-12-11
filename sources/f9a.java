// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f9a implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i9a b;

    public /* synthetic */ f9a(i9a i9aVar, byte b) {
        this.a = b;
        this.b = i9aVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                i9a i9aVar = this.b;
                gi7 gi7Var = i9aVar.V1;
                rhcVar.G = true;
                int M = am.M(64.0f);
                arrayList.add(ggc.E(am.M(64.0f)));
                if (i9aVar.Q1 || i9aVar.Y1) {
                    M += i9aVar.T0(true, arrayList, jh6.M0(2131753891, null), i9aVar.S1, false, false, -1);
                }
                if (!i9aVar.Q1) {
                    if (TextUtils.isEmpty(i9aVar.h2) && !i9aVar.Y1) {
                        rhcVar.V();
                        ggc c = ggc.c(1, R.drawable.msg2_folder, jh6.M0(2131744182, null));
                        c.r = true;
                        arrayList.add(c);
                        rhcVar.U();
                        M += am.M(50.0f);
                    }
                    if (!i9aVar.Y1 && gi7Var != null) {
                        M += i9aVar.T0(true, arrayList, jh6.M0(2131753890, null), gi7Var.c, gi7Var.f, !gi7Var.e, 2);
                    }
                    M = M + i9aVar.T0(false, arrayList, jh6.M0(2131753893, null), i9aVar.T1, i9aVar.l2 || i9aVar.k2, i9aVar.j2, 3) + i9aVar.T0(false, arrayList, jh6.M0(2131753892, null), i9aVar.U1, i9aVar.s2 || i9aVar.r2, i9aVar.q2, 4);
                }
                if (arrayList.size() <= ((i9aVar.Q1 || !TextUtils.isEmpty(i9aVar.h2) || i9aVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(i9aVar.h2)) {
                        arrayList.add(j32.i(jh6.M0(2131747906, null), jh6.M0(2131747905, null)));
                    } else {
                        arrayList.add(j32.i(am.V2(jh6.a0(null, null, i9aVar.h2.length() >= 3 ? 2131747903 : 2131747904, i9aVar.h2)), jh6.M0(2131747905, null)));
                    }
                }
                arrayList.add(ggc.D(null));
                arrayList.add(ggc.E(Math.max(0, am.M(24.0f) + (((am.q.y - (am.M(12.0f) + M)) - am.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                i9a i9aVar2 = this.b;
                ArrayList arrayList2 = i9aVar2.U1;
                i9aVar2.r2 = false;
                i9aVar2.s2 = false;
                if (messages_botresults == null) {
                    i9aVar2.f2.O(true);
                    break;
                } else {
                    li7.s1(i9aVar2.a).k4(messages_botresults.users, false);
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
                                int i2 = i9aVar2.y2;
                                i9aVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = djc.h(i9aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new ca7(i9aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    i9aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(i9aVar2.p2)) {
                        z = true;
                    }
                    i9aVar2.q2 = z;
                    i9aVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
