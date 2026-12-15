// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kaa implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ naa b;

    public /* synthetic */ kaa(naa naaVar, byte b) {
        this.a = b;
        this.b = naaVar;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kjc kjcVar = (kjc) obj2;
                naa naaVar = this.b;
                dj7 dj7Var = naaVar.V1;
                kjcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(zhc.F(bm.M(64.0f)));
                if (naaVar.Q1 || naaVar.Y1) {
                    M += naaVar.T0(true, arrayList, fi6.M0(2131753891, null), naaVar.S1, false, false, -1);
                }
                if (!naaVar.Q1) {
                    if (TextUtils.isEmpty(naaVar.h2) && !naaVar.Y1) {
                        kjcVar.V();
                        zhc c = zhc.c(1, R.drawable.msg2_folder, fi6.M0(2131744166, null));
                        c.r = true;
                        arrayList.add(c);
                        kjcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!naaVar.Y1 && dj7Var != null) {
                        M += naaVar.T0(true, arrayList, fi6.M0(2131753890, null), dj7Var.c, dj7Var.f, !dj7Var.e, 2);
                    }
                    M = M + naaVar.T0(false, arrayList, fi6.M0(2131753893, null), naaVar.T1, naaVar.l2 || naaVar.k2, naaVar.j2, 3) + naaVar.T0(false, arrayList, fi6.M0(2131753892, null), naaVar.U1, naaVar.s2 || naaVar.r2, naaVar.q2, 4);
                }
                if (arrayList.size() <= ((naaVar.Q1 || !TextUtils.isEmpty(naaVar.h2) || naaVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(naaVar.h2)) {
                        arrayList.add(j32.i(fi6.M0(2131747890, null), fi6.M0(2131747889, null)));
                    } else {
                        arrayList.add(j32.i(bm.V2(fi6.a0(null, null, naaVar.h2.length() >= 3 ? 2131747887 : 2131747888, naaVar.h2)), fi6.M0(2131747889, null)));
                    }
                }
                arrayList.add(zhc.E(null));
                arrayList.add(zhc.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                naa naaVar2 = this.b;
                ArrayList arrayList2 = naaVar2.U1;
                naaVar2.r2 = false;
                naaVar2.s2 = false;
                if (messages_botresults == null) {
                    naaVar2.f2.O(true);
                    break;
                } else {
                    ij7.s1(naaVar2.a).k4(messages_botresults.users, false);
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
                                int i2 = naaVar2.y2;
                                naaVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = wkc.h(naaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new xa7(naaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    naaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(naaVar2.p2)) {
                        z = true;
                    }
                    naaVar2.q2 = z;
                    naaVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
