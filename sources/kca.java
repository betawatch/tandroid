// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kca implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oca b;

    public /* synthetic */ kca(oca ocaVar, byte b) {
        this.a = b;
        this.b = ocaVar;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                oca ocaVar = this.b;
                kk7 kk7Var = ocaVar.V1;
                jmcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(ykc.F(bm.M(64.0f)));
                if (ocaVar.Q1 || ocaVar.Y1) {
                    M += ocaVar.U0(true, arrayList, wi6.M0(2131753891, null), ocaVar.S1, false, false, -1);
                }
                if (!ocaVar.Q1) {
                    if (TextUtils.isEmpty(ocaVar.h2) && !ocaVar.Y1) {
                        jmcVar.V();
                        ykc c = ykc.c(1, R.drawable.msg2_folder, wi6.M0(2131744087, null));
                        c.r = true;
                        arrayList.add(c);
                        jmcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!ocaVar.Y1 && kk7Var != null) {
                        M += ocaVar.U0(true, arrayList, wi6.M0(2131753890, null), kk7Var.c, kk7Var.f, !kk7Var.e, 2);
                    }
                    M = M + ocaVar.U0(false, arrayList, wi6.M0(2131753893, null), ocaVar.T1, ocaVar.l2 || ocaVar.k2, ocaVar.j2, 3) + ocaVar.U0(false, arrayList, wi6.M0(2131753892, null), ocaVar.U1, ocaVar.s2 || ocaVar.r2, ocaVar.q2, 4);
                }
                if (arrayList.size() <= ((ocaVar.Q1 || !TextUtils.isEmpty(ocaVar.h2) || ocaVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(ocaVar.h2)) {
                        arrayList.add(c32.i(wi6.M0(2131747841, null), wi6.M0(2131747840, null)));
                    } else {
                        arrayList.add(c32.i(bm.W2(wi6.a0(null, null, ocaVar.h2.length() >= 3 ? 2131747838 : 2131747839, ocaVar.h2)), wi6.M0(2131747840, null)));
                    }
                }
                arrayList.add(ykc.E(null));
                arrayList.add(ykc.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                oca ocaVar2 = this.b;
                ArrayList arrayList2 = ocaVar2.U1;
                ocaVar2.r2 = false;
                ocaVar2.s2 = false;
                if (messages_botresults == null) {
                    ocaVar2.f2.O(true);
                    break;
                } else {
                    pk7.u1(ocaVar2.a).m4(messages_botresults.users, false);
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
                                int i2 = ocaVar2.y2;
                                ocaVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = znc.h(ocaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new fc7(ocaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    ocaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(ocaVar2.p2)) {
                        z = true;
                    }
                    ocaVar2.q2 = z;
                    ocaVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
