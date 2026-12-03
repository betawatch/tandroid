// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.media.metrics.LogSessionId;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sg(gw6 gw6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = gw6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        rtb rtbVar;
        isa isaVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        int i2;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        int i3;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 3;
        int i4 = 2;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r10 = null;
        String str = null;
        int i5 = 1;
        int i6 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && ne2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            textView.setText(of6.M0(ne2.V(chat) ? 2131752388 : 2131751487, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(of6.M0(2131748738, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(of6.M0(2131748734, null));
                            return;
                        } else {
                            textView.setText(of6.M0(2131748747, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                b41 b41Var = (b41) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                rtb rtbVar2 = (rtb) this.e;
                t31 I = b41Var.I(R.raw.star_premium_2, z3 ? of6.M0(2131753466, "BoostingGiveawayCreated") : of6.M0(2131753577, "BoostingAwardsCreated"), ol.O2(z3 ? of6.M0(ne2.V(chat2) ? 2131753540 : 2131753539, null) : of6.M0(ne2.V(chat2) ? 2131753542 : 2131753541, null), wtb.xj, 0, new pn0(chat2), rtbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                z71 z71Var = (z71) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = z71Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((pic) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    z71Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                bw1 bw1Var = (bw1) this.c;
                utb utbVar = (utb) this.d;
                vtb vtbVar = (vtb) this.e;
                boolean z5 = this.b;
                utb i8 = vtbVar.i(false);
                int i9 = utbVar.a;
                UndoView undoView = bw1Var.N3;
                wtb.I1(vtbVar, false, i9, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    wtb.j0(vtbVar, i8, true);
                    return;
                }
                return;
            case 5:
                ((bw1) this.c).U8((String) this.d, (s87) this.e, this.b);
                return;
            case 6:
                lv1 lv1Var = (lv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                s87 s87Var = (s87) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                bw1 bw1Var2 = lv1Var.a;
                my6.s(null, null, 2131744033, new Object[]{bw1Var2.getMessagesController().A1(uh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                vj n = vj.n(message.suggested_post.price);
                int f = n.a == wj.b ? bw1Var2.getMessagesController().l4.g.f() : bw1Var2.getMessagesController().l4.d.f();
                if (z6) {
                    n = vj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        my6.s(null, null, 2131744030, new Object[]{n.g(), cc.J0(f)}, spannableStringBuilder);
                    } else {
                        my6.s(null, null, 2131744029, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    my6.s(null, null, 2131744031, new Object[]{n.g(), cb7.A0(message.suggested_post.schedule_date), cc.J0(f)}, spannableStringBuilder);
                } else {
                    my6.s(null, null, 2131744028, new Object[]{n.g(), cb7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) bw1Var2).currentAccount;
                my6.s(null, null, 2131744032, new Object[]{Long.valueOf(yg7.s1(i).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                t31[] t31VarArr = new t31[1];
                o1 o1Var = new o1(t31VarArr, (byte) 13);
                pd[] pdVarArr = new pd[1];
                pd s0 = qj.s0(bw1Var2, of6.M0(2131744013, null), spannableStringBuilder, of6.M0(message.suggested_post.schedule_date == 0 ? 2131747968 : 2131744012, null), false, new oe7((Object) lv1Var, (Object) message, (Object) pdVarArr, (Object) s87Var, (Object) o1Var, (byte) 19));
                pdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == wj.a) {
                    l21 a = m21.a(bw1Var2.getParentActivity());
                    rtbVar = ((e) bw1Var2).resourceProvider;
                    t31 G = new b41(a, rtbVar).G(R.raw.info, 10, of6.M0(2131744027, null));
                    G.j = 60000;
                    G.k(true);
                    t31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                zv1 zv1Var = (zv1) this.c;
                zv1Var.r((h14) this.d, (TLRPC.WallPaper) this.e, this.b);
                zv1Var.o(zv1Var.h);
                pu1 pu1Var = zv1Var.G.m1;
                if (pu1Var == null || (isaVar = pu1Var.M) == null) {
                    return;
                }
                isaVar.invalidate();
                return;
            case 8:
                b52 b52Var = (b52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                b52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b2 = 15;
                if (lowerCase.length() == 0) {
                    ol.d3(new fz1(b52Var, new ArrayList(), b2));
                    return;
                }
                String S0 = of6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str = S0;
                }
                int i10 = (str != null ? 1 : 0) + 1;
                String[] strArr = new String[i10];
                strArr[0] = lowerCase;
                if (str != null) {
                    strArr[1] = str;
                }
                ArrayList arrayList4 = new ArrayList();
                if (!z7) {
                    for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                        v42 v42Var = (v42) arrayList3.get(i11);
                        File file = v42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i12 = 0;
                            while (true) {
                                if (i12 < i10) {
                                    String str3 = strArr[i12];
                                    String str4 = v42Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(v42Var);
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                        }
                    }
                }
                ol.d3(new fz1(b52Var, arrayList4, b2));
                return;
            case 9:
                jb2 jb2Var = (jb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    jb2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = jb2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (jb2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jb2Var.getParentActivity());
                        alertDialog$Builder2.a.U = of6.M0(2131745739, null);
                        alertDialog$Builder2.a.S = of6.M0(2131745737, null);
                        alertDialog$Builder2.g(of6.M0(2131747545, null), null);
                        jb2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                f96 f96Var = jb2Var.H;
                if (f96Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = jb2Var.m0;
                    f96Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    jb2Var.H.c(jb2Var.m0, jb2Var.a0);
                    return;
                }
                return;
            case 10:
                yb2 yb2Var = (yb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                i06 i06Var = (i06) this.e;
                chat3.join_to_send = z9;
                yg7 messagesController = yb2Var.y.d.getMessagesController();
                long j = chat3.id;
                ce7 ce7Var = new ce7((Object) yb2Var, z9, (Object) chat3, (byte) 14);
                xb2 xb2Var = new xb2(yb2Var, i06Var, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ea5(messagesController, ce7Var, xb2Var, (byte) 22), 64);
                return;
            case 11:
                yb2 yb2Var2 = (yb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                h06 h06Var = (h06) this.e;
                chat4.join_request = z10;
                yg7 messagesController2 = yb2Var2.y.d.getMessagesController();
                long j2 = chat4.id;
                byte b3 = 0;
                messagesController2.p5(j2, 0L, z10, false, false, new wb2(yb2Var2, b3), new xb2(yb2Var2, h06Var, b3));
                return;
            case 12:
                le2 le2Var = (le2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                le2Var.u = false;
                if (z11) {
                    le2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    yg7.s1(le2Var.C.a).i4(groupparticipants.users, false);
                    yg7.s1(le2Var.C.a).b4(groupparticipants.chats, false);
                    le2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                qg2 qg2Var = (qg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                qg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(qg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                ix2 ix2Var = (ix2) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                boolean z13 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList6.size();
                boolean z14 = false;
                int i13 = 0;
                while (i13 < size2) {
                    Object obj3 = arrayList6.get(i13);
                    i13++;
                    TLRPC.User user = (TLRPC.User) obj3;
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) ix2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        ix2Var.f0.remove(tL_contact);
                        ix2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    ix2Var.d(false);
                }
                ds7 notificationCenter = ix2Var.getNotificationCenter();
                int i14 = yg7.s5;
                notificationCenter.k(2, 1);
                ix2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    ds7.e().k(ds7.S4, 1, of6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                qn3 qn3Var = (qn3) this.c;
                boolean z15 = this.b;
                g95 g95Var = (g95) this.d;
                nn3 nn3Var = (nn3) this.e;
                if (z15) {
                    return;
                }
                qn3Var.c = nn3Var;
                g95Var.setRightText(qn3Var.H(nn3Var));
                g95Var.setRightTextMargin(6);
                qn3Var.J.clear();
                qn3Var.d = true;
                qn3Var.f();
                qn3Var.P();
                return;
            case 16:
                jy3 jy3Var = (jy3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                ly3 ly3Var = jy3Var.s;
                if (jy3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        cz3 cz3Var = ly3Var.r;
                        ArrayList arrayList7 = ly3Var.n;
                        int i15 = cz3.y1;
                        oj7.a0(cz3Var.a).w1(str6, messages_botresults);
                        jy3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        jy3Var.f();
                    }
                    ly3Var.d.c(false);
                    jy3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                t84 t84Var = (t84) this.d;
                nl8 nl8Var = (nl8) this.e;
                rx6 b4 = rx6.b(context);
                if (b4 == null) {
                    amd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    dc3 dc3Var = t84Var.s;
                    dc3Var.getClass();
                    dc3Var.f.a(b4);
                }
                LogSessionId d = b4.d();
                synchronized (nl8Var) {
                    ml8 ml8Var = nl8Var.b;
                    ml8Var.getClass();
                    ml8Var.a(d);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                ky0 ky0Var = (ky0) this.d;
                rtb rtbVar3 = (rtb) this.e;
                ol.g(str7);
                by0 by0Var = ky0Var.c;
                if (z18) {
                    new b41(by0Var, rtbVar3).i(of6.M0(2131747009, null)).j();
                    return;
                } else {
                    new b41(by0Var, rtbVar3).k(false).j();
                    return;
                }
            case 19:
                ky0 ky0Var2 = (ky0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                pd pdVar = (pd) this.e;
                if (ky0Var2 != null && !ky0Var2.I) {
                    ky0Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        ol.d3(new l(editTextBoldCursor, b));
                        return;
                    }
                    return;
                }
                if (pdVar == null || !pdVar.isShowing()) {
                    return;
                }
                pdVar.k(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    ol.d3(new l(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                dd5 dd5Var = (dd5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        dd5Var.j1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                wg5 wg5Var = (wg5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    wg5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (wg5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(wg5Var.getParentActivity());
                        alertDialog$Builder3.a.U = of6.M0(2131745739, null);
                        alertDialog$Builder3.a.S = of6.M0(2131745737, null);
                        alertDialog$Builder3.g(of6.M0(2131747545, null), null);
                        wg5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                wg5Var.e = false;
                wg5Var.a.f();
                return;
            case 22:
                f06 f06Var = (f06) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = f06Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        f06Var.setOnDismissListener(new b06(f06Var, z22, (byte) 1));
                    } else {
                        qj.c0(f06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                f06Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                jg7 jg7Var = (jg7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = jg7Var.b;
                tL_document.id = jg7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = jg7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                pe4.H(k5Var.a);
                File L = pe4.L(tL_document, null, true, true);
                if (!L.exists()) {
                    ol.d3(new lr6((Object) k5Var, (Object) tL_document, (byte) 0));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    ol.d3(new w96(mediaController, L, (byte) 29));
                    return;
                }
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z24 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController2.getClass();
                if (file2.exists()) {
                    gw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, bw6.a(mediaController2, file2.getAbsolutePath(), z24));
                } else {
                    boolean z25 = d21.a;
                    ue4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                }
                tL_document2.date = ConnectionsManager.getInstance(mediaController2.i1).getCurrentTime();
                tL_document2.size = (int) file2.length();
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.voice = true;
                byte[] waveform = MediaController.getWaveform(file2.getAbsolutePath());
                tL_documentAttributeAudio.waveform = waveform;
                if (waveform != null) {
                    tL_documentAttributeAudio.flags |= 4;
                }
                tL_documentAttributeAudio.duration = mediaController2.l1 / 1000.0d;
                tL_document2.attributes.clear();
                tL_document2.attributes.add(tL_documentAttributeAudio);
                ds7.f(mediaController2.i1).k(ds7.o2, new Object[0]);
                ds7.f(mediaController2.i1).k(ds7.r2, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.a0(false);
                return;
            case 25:
                gw6 gw6Var = (gw6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z26 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                gw6Var.getMessagesController().i4(arrayList8, z26);
                gw6Var.getMessagesController().b4(arrayList9, z26);
                return;
            case 26:
                gw6 gw6Var2 = (gw6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                zl6 zl6Var = (zl6) this.e;
                try {
                    gw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = gw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            ue4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = gw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = gw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i16 = 0;
                    while (i16 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i16);
                        SparseArray sparseArray = (SparseArray) zl6Var.f(s87.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            i2 = i4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            s87.q5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i17 = i6;
                            while (i17 < arrayList2.size()) {
                                s87 s87Var2 = (s87) arrayList2.get(i17);
                                while (i6 < i4) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i6 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i5, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i4, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, s87Var2.e1());
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, s87.B0(s87Var2.k));
                                        sQLitePreparedStatement4.step();
                                    }
                                    i6++;
                                    sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                    i4 = i3;
                                    i5 = 1;
                                }
                                i17++;
                                i5 = 1;
                                i6 = 0;
                            }
                            i2 = i4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                            nativeByteBuffer.reuse();
                        }
                        i16++;
                        sQLitePreparedStatement3 = sQLitePreparedStatement;
                        i4 = i2;
                        i5 = 1;
                        i6 = 0;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement3;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    gw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 27:
                gw6 gw6Var3 = (gw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        gw6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        gw6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                gw6 gw6Var4 = (gw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    gw6Var4.u1(str8, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    gw6Var4.u1(str8, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                yg7 yg7Var = (yg7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = yg7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    yg7Var.i4(contacts_blocked.users, false);
                    yg7Var.b4(contacts_blocked.chats, false);
                    yg7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    yg7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    yg7Var.z0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        longSparseIntArray.put(s87.B1(contacts_blocked.blocked.get(i18).peer_id), 1);
                    }
                    yg7Var.w0 = false;
                    yg7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ sg(yb2 yb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = yb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ sg(b41 b41Var, boolean z, TLRPC.Chat chat, rtb rtbVar) {
        this.a = (byte) 1;
        this.d = b41Var;
        this.b = z;
        this.c = chat;
        this.e = rtbVar;
    }

    public /* synthetic */ sg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ sg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ sg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sg(String str, int i, ky0 ky0Var, rtb rtbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = ky0Var;
        this.e = rtbVar;
    }

    public /* synthetic */ sg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
