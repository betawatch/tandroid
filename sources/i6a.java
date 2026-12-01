// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i6a implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6a b;

    public /* synthetic */ i6a(l6a l6aVar, byte b) {
        this.a = b;
        this.b = l6aVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar = (oec) obj2;
                l6a l6aVar = this.b;
                ag7 ag7Var = l6aVar.V1;
                oecVar.G = true;
                int M = gl.M(64.0f);
                arrayList.add(fdc.E(gl.M(64.0f)));
                if (l6aVar.Q1 || l6aVar.Y1) {
                    M += l6aVar.T0(true, arrayList, ve6.M0(2131753890, null), l6aVar.S1, false, false, -1);
                }
                if (!l6aVar.Q1) {
                    if (TextUtils.isEmpty(l6aVar.h2) && !l6aVar.Y1) {
                        oecVar.V();
                        fdc c = fdc.c(1, R.drawable.msg2_folder, ve6.M0(2131744255, null));
                        c.r = true;
                        arrayList.add(c);
                        oecVar.U();
                        M += gl.M(50.0f);
                    }
                    if (!l6aVar.Y1 && ag7Var != null) {
                        M += l6aVar.T0(true, arrayList, ve6.M0(2131753889, null), ag7Var.c, ag7Var.f, !ag7Var.e, 2);
                    }
                    M = M + l6aVar.T0(false, arrayList, ve6.M0(2131753892, null), l6aVar.T1, l6aVar.l2 || l6aVar.k2, l6aVar.j2, 3) + l6aVar.T0(false, arrayList, ve6.M0(2131753891, null), l6aVar.U1, l6aVar.s2 || l6aVar.r2, l6aVar.q2, 4);
                }
                if (arrayList.size() <= ((l6aVar.Q1 || !TextUtils.isEmpty(l6aVar.h2) || l6aVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(l6aVar.h2)) {
                        arrayList.add(r22.i(ve6.M0(2131747967, null), ve6.M0(2131747966, null)));
                    } else {
                        arrayList.add(r22.i(gl.T2(ve6.a0(null, null, l6aVar.h2.length() >= 3 ? 2131747964 : 2131747965, l6aVar.h2)), ve6.M0(2131747966, null)));
                    }
                }
                arrayList.add(fdc.D(null));
                arrayList.add(fdc.E(Math.max(0, gl.M(24.0f) + (((gl.q.y - (gl.M(12.0f) + M)) - gl.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                l6a l6aVar2 = this.b;
                ArrayList arrayList2 = l6aVar2.U1;
                l6aVar2.r2 = false;
                l6aVar2.s2 = false;
                if (messages_botresults == null) {
                    l6aVar2.f2.O(true);
                    break;
                } else {
                    fg7.s1(l6aVar2.a).j4(messages_botresults.users, false);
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
                                int i2 = l6aVar2.y2;
                                l6aVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = bgc.h(l6aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new a87(l6aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    l6aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(l6aVar2.p2)) {
                        z = true;
                    }
                    l6aVar2.q2 = z;
                    l6aVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
