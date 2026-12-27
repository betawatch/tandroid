// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qia implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uia b;

    public /* synthetic */ qia(uia uiaVar, byte b) {
        this.a = b;
        this.b = uiaVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kce kceVar = (kce) obj2;
                uia uiaVar = this.b;
                rp7 rp7Var = uiaVar.Y1;
                kceVar.J = true;
                int M = an.M(64.0f);
                arrayList.add(zae.F(an.M(64.0f)));
                if (uiaVar.T1 || uiaVar.b2) {
                    M += uiaVar.U0(true, arrayList, oo6.M0(2131753859, null), uiaVar.V1, false, false, -1);
                }
                if (!uiaVar.T1) {
                    if (TextUtils.isEmpty(uiaVar.k2) && !uiaVar.b2) {
                        kceVar.V();
                        zae c = zae.c(1, R.drawable.msg2_folder, oo6.M0(2131744059, null));
                        c.r = true;
                        arrayList.add(c);
                        kceVar.U();
                        M += an.M(50.0f);
                    }
                    if (!uiaVar.b2 && rp7Var != null) {
                        M += uiaVar.U0(true, arrayList, oo6.M0(2131753858, null), rp7Var.c, rp7Var.f, !rp7Var.e, 2);
                    }
                    M = M + uiaVar.U0(false, arrayList, oo6.M0(2131753861, null), uiaVar.W1, uiaVar.o2 || uiaVar.n2, uiaVar.m2, 3) + uiaVar.U0(false, arrayList, oo6.M0(2131753860, null), uiaVar.X1, uiaVar.v2 || uiaVar.u2, uiaVar.t2, 4);
                }
                if (arrayList.size() <= ((uiaVar.T1 || !TextUtils.isEmpty(uiaVar.k2) || uiaVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(uiaVar.k2)) {
                        arrayList.add(a52.i(oo6.M0(2131747813, null), oo6.M0(2131747812, null)));
                    } else {
                        arrayList.add(a52.i(an.X2(oo6.a0(null, null, uiaVar.k2.length() >= 3 ? 2131747810 : 2131747811, uiaVar.k2)), oo6.M0(2131747812, null)));
                    }
                }
                arrayList.add(zae.E(null));
                arrayList.add(zae.F(Math.max(0, an.M(24.0f) + (((an.q.y - (an.M(12.0f) + M)) - an.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                uia uiaVar2 = this.b;
                ArrayList arrayList2 = uiaVar2.X1;
                uiaVar2.u2 = false;
                uiaVar2.v2 = false;
                if (messages_botresults == null) {
                    uiaVar2.i2.O(true);
                    break;
                } else {
                    wp7.w1(uiaVar2.a).q4(messages_botresults.users, false);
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
                                int i2 = uiaVar2.B2;
                                uiaVar2.B2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aee.h(uiaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new hh7(uiaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    uiaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(uiaVar2.s2)) {
                        z = true;
                    }
                    uiaVar2.t2 = z;
                    uiaVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}
