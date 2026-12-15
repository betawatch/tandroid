// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oaa implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ raa b;

    public /* synthetic */ oaa(raa raaVar, byte b) {
        this.a = b;
        this.b = raaVar;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                tjc tjcVar = (tjc) obj2;
                raa raaVar = this.b;
                hj7 hj7Var = raaVar.V1;
                tjcVar.G = true;
                int M = bm.M(64.0f);
                arrayList.add(iic.F(bm.M(64.0f)));
                if (raaVar.Q1 || raaVar.Y1) {
                    M += raaVar.T0(true, arrayList, ii6.M0(2131753891, null), raaVar.S1, false, false, -1);
                }
                if (!raaVar.Q1) {
                    if (TextUtils.isEmpty(raaVar.h2) && !raaVar.Y1) {
                        tjcVar.V();
                        iic c = iic.c(1, R.drawable.msg2_folder, ii6.M0(2131744166, null));
                        c.r = true;
                        arrayList.add(c);
                        tjcVar.U();
                        M += bm.M(50.0f);
                    }
                    if (!raaVar.Y1 && hj7Var != null) {
                        M += raaVar.T0(true, arrayList, ii6.M0(2131753890, null), hj7Var.c, hj7Var.f, !hj7Var.e, 2);
                    }
                    M = M + raaVar.T0(false, arrayList, ii6.M0(2131753893, null), raaVar.T1, raaVar.l2 || raaVar.k2, raaVar.j2, 3) + raaVar.T0(false, arrayList, ii6.M0(2131753892, null), raaVar.U1, raaVar.s2 || raaVar.r2, raaVar.q2, 4);
                }
                if (arrayList.size() <= ((raaVar.Q1 || !TextUtils.isEmpty(raaVar.h2) || raaVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(raaVar.h2)) {
                        arrayList.add(j32.i(ii6.M0(2131747890, null), ii6.M0(2131747889, null)));
                    } else {
                        arrayList.add(j32.i(bm.V2(ii6.a0(null, null, raaVar.h2.length() >= 3 ? 2131747887 : 2131747888, raaVar.h2)), ii6.M0(2131747889, null)));
                    }
                }
                arrayList.add(iic.E(null));
                arrayList.add(iic.F(Math.max(0, bm.M(24.0f) + (((bm.q.y - (bm.M(12.0f) + M)) - bm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                raa raaVar2 = this.b;
                ArrayList arrayList2 = raaVar2.U1;
                raaVar2.r2 = false;
                raaVar2.s2 = false;
                if (messages_botresults == null) {
                    raaVar2.f2.O(true);
                    break;
                } else {
                    mj7.s1(raaVar2.a).k4(messages_botresults.users, false);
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
                                int i2 = raaVar2.y2;
                                raaVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = glc.h(raaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new bb7(raaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    raaVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(raaVar2.p2)) {
                        z = true;
                    }
                    raaVar2.q2 = z;
                    raaVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
