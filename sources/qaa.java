// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qaa implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ taa b;

    public /* synthetic */ qaa(taa taaVar, byte b) {
        this.a = b;
        this.b = taaVar;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                vjc vjcVar = (vjc) obj2;
                taa taaVar = this.b;
                jj7 jj7Var = taaVar.V1;
                vjcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(kic.F(bm.M(64.0f)));
                if (taaVar.Q1 || taaVar.Y1) {
                    M += taaVar.T0(true, arrayList, ki6.M0(2131753891, null), taaVar.S1, false, false, -1);
                }
                if (!taaVar.Q1) {
                    if (TextUtils.isEmpty(taaVar.h2) && !taaVar.Y1) {
                        vjcVar.V();
                        kic c = kic.c(1, R.drawable.msg2_folder, ki6.M0(2131744166, null));
                        c.r = true;
                        arrayList.add(c);
                        vjcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!taaVar.Y1 && jj7Var != null) {
                        M += taaVar.T0(true, arrayList, ki6.M0(2131753890, null), jj7Var.c, jj7Var.f, !jj7Var.e, 2);
                    }
                    M = M + taaVar.T0(false, arrayList, ki6.M0(2131753893, null), taaVar.T1, taaVar.l2 || taaVar.k2, taaVar.j2, 3) + taaVar.T0(false, arrayList, ki6.M0(2131753892, null), taaVar.U1, taaVar.s2 || taaVar.r2, taaVar.q2, 4);
                }
                if (arrayList.size() <= ((taaVar.Q1 || !TextUtils.isEmpty(taaVar.h2) || taaVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(taaVar.h2)) {
                        arrayList.add(j32.i(ki6.M0(2131747890, null), ki6.M0(2131747889, null)));
                    } else {
                        arrayList.add(j32.i(bm.V2(ki6.a0(null, null, taaVar.h2.length() >= 3 ? 2131747887 : 2131747888, taaVar.h2)), ki6.M0(2131747889, null)));
                    }
                }
                arrayList.add(kic.E(null));
                arrayList.add(kic.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                taa taaVar2 = this.b;
                ArrayList arrayList2 = taaVar2.U1;
                taaVar2.r2 = false;
                taaVar2.s2 = false;
                if (messages_botresults == null) {
                    taaVar2.f2.O(true);
                    break;
                } else {
                    oj7.s1(taaVar2.a).k4(messages_botresults.users, false);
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
                                int i2 = taaVar2.y2;
                                taaVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = ilc.h(taaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new db7(taaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    taaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(taaVar2.p2)) {
                        z = true;
                    }
                    taaVar2.q2 = z;
                    taaVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
