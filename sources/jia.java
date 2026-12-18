// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jia implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mia b;

    public /* synthetic */ jia(mia miaVar, byte b) {
        this.a = b;
        this.b = miaVar;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                mia miaVar = this.b;
                zo7 zo7Var = miaVar.Y1;
                kscVar.J = true;
                int M = cm.M(64.0f);
                arrayList.add(zqc.F(cm.M(64.0f)));
                if (miaVar.T1 || miaVar.b2) {
                    M += miaVar.T0(true, arrayList, on6.M0(2131753891, null), miaVar.V1, false, false, -1);
                }
                if (!miaVar.T1) {
                    if (TextUtils.isEmpty(miaVar.k2) && !miaVar.b2) {
                        kscVar.V();
                        zqc c = zqc.c(1, R.drawable.msg2_folder, on6.M0(2131744130, null));
                        c.r = true;
                        arrayList.add(c);
                        kscVar.U();
                        M += cm.M(50.0f);
                    }
                    if (!miaVar.b2 && zo7Var != null) {
                        M += miaVar.T0(true, arrayList, on6.M0(2131753890, null), zo7Var.c, zo7Var.f, !zo7Var.e, 2);
                    }
                    M = M + miaVar.T0(false, arrayList, on6.M0(2131753893, null), miaVar.W1, miaVar.o2 || miaVar.n2, miaVar.m2, 3) + miaVar.T0(false, arrayList, on6.M0(2131753892, null), miaVar.X1, miaVar.v2 || miaVar.u2, miaVar.t2, 4);
                }
                if (arrayList.size() <= ((miaVar.T1 || !TextUtils.isEmpty(miaVar.k2) || miaVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(miaVar.k2)) {
                        arrayList.add(l42.i(on6.M0(2131747854, null), on6.M0(2131747853, null)));
                    } else {
                        arrayList.add(l42.i(cm.V2(on6.a0(null, null, miaVar.k2.length() >= 3 ? 2131747851 : 2131747852, miaVar.k2)), on6.M0(2131747853, null)));
                    }
                }
                arrayList.add(zqc.E(null));
                arrayList.add(zqc.F(Math.max(0, cm.M(24.0f) + (((cm.q.y - (cm.M(12.0f) + M)) - cm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                mia miaVar2 = this.b;
                ArrayList arrayList2 = miaVar2.X1;
                miaVar2.u2 = false;
                miaVar2.v2 = false;
                if (messages_botresults == null) {
                    miaVar2.i2.O(true);
                    break;
                } else {
                    ep7.s1(miaVar2.a).k4(messages_botresults.users, false);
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
                                int i2 = miaVar2.B2;
                                miaVar2.B2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = ztc.h(miaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new ug7(miaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    miaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(miaVar2.s2)) {
                        z = true;
                    }
                    miaVar2.t2 = z;
                    miaVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}
