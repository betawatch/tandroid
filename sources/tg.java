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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tg(iw6 iw6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = iw6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        stb stbVar;
        jsa jsaVar;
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
                if (z2 && oe2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            textView.setText(qf6.M0(oe2.V(chat) ? 2131752388 : 2131751487, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(qf6.M0(2131748738, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(qf6.M0(2131748734, null));
                            return;
                        } else {
                            textView.setText(qf6.M0(2131748747, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                c41 c41Var = (c41) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                stb stbVar2 = (stb) this.e;
                u31 I = c41Var.I(R.raw.star_premium_2, z3 ? qf6.M0(2131753466, "BoostingGiveawayCreated") : qf6.M0(2131753577, "BoostingAwardsCreated"), pl.P2(z3 ? qf6.M0(oe2.V(chat2) ? 2131753540 : 2131753539, null) : qf6.M0(oe2.V(chat2) ? 2131753542 : 2131753541, null), wtb.xj, 0, new qn0(chat2), stbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                a81 a81Var = (a81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = a81Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((qic) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    a81Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                cw1 cw1Var = (cw1) this.c;
                utb utbVar = (utb) this.d;
                vtb vtbVar = (vtb) this.e;
                boolean z5 = this.b;
                utb i8 = vtbVar.i(false);
                int i9 = utbVar.a;
                UndoView undoView = cw1Var.N3;
                wtb.I1(vtbVar, false, i9, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    wtb.j0(vtbVar, i8, true);
                    return;
                }
                return;
            case 5:
                ((cw1) this.c).U8((String) this.d, (u87) this.e, this.b);
                return;
            case 6:
                mv1 mv1Var = (mv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                u87 u87Var = (u87) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                cw1 cw1Var2 = mv1Var.a;
                x07.s(null, null, 2131744030, new Object[]{cw1Var2.getMessagesController().A1(vh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                wj n = wj.n(message.suggested_post.price);
                int f = n.a == xj.b ? cw1Var2.getMessagesController().n4.g.f() : cw1Var2.getMessagesController().n4.d.f();
                if (z6) {
                    n = wj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        x07.s(null, null, 2131744027, new Object[]{n.g(), cc.J0(f)}, spannableStringBuilder);
                    } else {
                        x07.s(null, null, 2131744026, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    x07.s(null, null, 2131744028, new Object[]{n.g(), eb7.A0(message.suggested_post.schedule_date), cc.J0(f)}, spannableStringBuilder);
                } else {
                    x07.s(null, null, 2131744025, new Object[]{n.g(), eb7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) cw1Var2).currentAccount;
                x07.s(null, null, 2131744029, new Object[]{Long.valueOf(ah7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                u31[] u31VarArr = new u31[1];
                o1 o1Var = new o1(u31VarArr, (byte) 13);
                qd[] qdVarArr = new qd[1];
                qd s0 = rj.s0(cw1Var2, qf6.M0(2131744010, null), spannableStringBuilder, qf6.M0(message.suggested_post.schedule_date == 0 ? 2131747968 : 2131744009, null), false, new pe7((Object) mv1Var, (Object) message, (Object) qdVarArr, (Object) u87Var, (Object) o1Var, (byte) 19));
                qdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == xj.a) {
                    m21 a = n21.a(cw1Var2.getParentActivity());
                    stbVar = ((e) cw1Var2).resourceProvider;
                    u31 G = new c41(a, stbVar).G(R.raw.info, 10, qf6.M0(2131744024, null));
                    G.j = 60000;
                    G.k(true);
                    u31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                aw1 aw1Var = (aw1) this.c;
                aw1Var.r((i14) this.d, (TLRPC.WallPaper) this.e, this.b);
                aw1Var.o(aw1Var.h);
                qu1 qu1Var = aw1Var.G.m1;
                if (qu1Var == null || (jsaVar = qu1Var.M) == null) {
                    return;
                }
                jsaVar.invalidate();
                return;
            case 8:
                c52 c52Var = (c52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                c52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b2 = 15;
                if (lowerCase.length() == 0) {
                    pl.e3(new gz1(c52Var, new ArrayList(), b2));
                    return;
                }
                String S0 = qf6.D0().S0(lowerCase, true, false);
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
                        w42 w42Var = (w42) arrayList3.get(i11);
                        File file = w42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i12 = 0;
                            while (true) {
                                if (i12 < i10) {
                                    String str3 = strArr[i12];
                                    String str4 = w42Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(w42Var);
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                        }
                    }
                }
                pl.e3(new gz1(c52Var, arrayList4, b2));
                return;
            case 9:
                kb2 kb2Var = (kb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    kb2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = kb2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (kb2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kb2Var.getParentActivity());
                        alertDialog$Builder2.a.U = qf6.M0(2131745736, null);
                        alertDialog$Builder2.a.S = qf6.M0(2131745734, null);
                        alertDialog$Builder2.g(qf6.M0(2131747545, null), null);
                        kb2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                h96 h96Var = kb2Var.H;
                if (h96Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = kb2Var.m0;
                    h96Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    kb2Var.H.c(kb2Var.m0, kb2Var.a0);
                    return;
                }
                return;
            case 10:
                zb2 zb2Var = (zb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                k06 k06Var = (k06) this.e;
                chat3.join_to_send = z9;
                ah7 messagesController = zb2Var.y.d.getMessagesController();
                long j = chat3.id;
                ie7 ie7Var = new ie7((Object) zb2Var, z9, (Object) chat3, (byte) 14);
                yb2 yb2Var = new yb2(zb2Var, k06Var, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ga5(messagesController, ie7Var, yb2Var, (byte) 22), 64);
                return;
            case 11:
                zb2 zb2Var2 = (zb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                j06 j06Var = (j06) this.e;
                chat4.join_request = z10;
                ah7 messagesController2 = zb2Var2.y.d.getMessagesController();
                long j2 = chat4.id;
                byte b3 = 0;
                messagesController2.r5(j2, 0L, z10, false, false, new xb2(zb2Var2, b3), new yb2(zb2Var2, j06Var, b3));
                return;
            case 12:
                me2 me2Var = (me2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                me2Var.u = false;
                if (z11) {
                    me2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ah7.s1(me2Var.C.a).k4(groupparticipants.users, false);
                    ah7.s1(me2Var.C.a).d4(groupparticipants.chats, false);
                    me2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                rg2 rg2Var = (rg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                rg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(rg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                jx2 jx2Var = (jx2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) jx2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        jx2Var.f0.remove(tL_contact);
                        jx2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    jx2Var.d(false);
                }
                es7 notificationCenter = jx2Var.getNotificationCenter();
                int i14 = ah7.u5;
                notificationCenter.k(2, 1);
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    es7.e().k(es7.S4, 1, qf6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                rn3 rn3Var = (rn3) this.c;
                boolean z15 = this.b;
                i95 i95Var = (i95) this.d;
                on3 on3Var = (on3) this.e;
                if (z15) {
                    return;
                }
                rn3Var.c = on3Var;
                i95Var.setRightText(rn3Var.H(on3Var));
                i95Var.setRightTextMargin(6);
                rn3Var.J.clear();
                rn3Var.d = true;
                rn3Var.f();
                rn3Var.P();
                return;
            case 16:
                ky3 ky3Var = (ky3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                my3 my3Var = ky3Var.s;
                if (ky3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        dz3 dz3Var = my3Var.r;
                        ArrayList arrayList7 = my3Var.n;
                        int i15 = dz3.y1;
                        pj7.a0(dz3Var.a).x1(str6, messages_botresults);
                        ky3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        ky3Var.f();
                    }
                    my3Var.d.c(false);
                    ky3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                u84 u84Var = (u84) this.d;
                ol8 ol8Var = (ol8) this.e;
                tx6 b4 = tx6.b(context);
                if (b4 == null) {
                    amd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    ec3 ec3Var = u84Var.s;
                    ec3Var.getClass();
                    ec3Var.f.a(b4);
                }
                LogSessionId d = b4.d();
                synchronized (ol8Var) {
                    nl8 nl8Var = ol8Var.b;
                    nl8Var.getClass();
                    nl8Var.a(d);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                ly0 ly0Var = (ly0) this.d;
                stb stbVar3 = (stb) this.e;
                pl.g(str7);
                cy0 cy0Var = ly0Var.c;
                if (z18) {
                    new c41(cy0Var, stbVar3).i(qf6.M0(2131747009, null)).j();
                    return;
                } else {
                    new c41(cy0Var, stbVar3).k(false).j();
                    return;
                }
            case 19:
                ly0 ly0Var2 = (ly0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                qd qdVar = (qd) this.e;
                if (ly0Var2 != null && !ly0Var2.I) {
                    ly0Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        pl.e3(new l(editTextBoldCursor, b));
                        return;
                    }
                    return;
                }
                if (qdVar == null || !qdVar.isShowing()) {
                    return;
                }
                qdVar.k(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    pl.e3(new l(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                fd5 fd5Var = (fd5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        fd5Var.j1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                yg5 yg5Var = (yg5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    yg5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (yg5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(yg5Var.getParentActivity());
                        alertDialog$Builder3.a.U = qf6.M0(2131745736, null);
                        alertDialog$Builder3.a.S = qf6.M0(2131745734, null);
                        alertDialog$Builder3.g(qf6.M0(2131747545, null), null);
                        yg5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                yg5Var.e = false;
                yg5Var.a.f();
                return;
            case 22:
                h06 h06Var = (h06) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = h06Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        h06Var.setOnDismissListener(new d06(h06Var, z22, (byte) 1));
                    } else {
                        rj.c0(h06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                h06Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                lg7 lg7Var = (lg7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = lg7Var.b;
                tL_document.id = lg7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = lg7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                qe4.H(k5Var.a);
                File L = qe4.L(tL_document, null, true, true);
                if (!L.exists()) {
                    pl.e3(new nr6((Object) k5Var, (Object) tL_document, (byte) 0));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    pl.e3(new y96(mediaController, L, (byte) 29));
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
                    iw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, dw6.a(mediaController2, file2.getAbsolutePath(), z24));
                } else {
                    boolean z25 = e21.a;
                    ve4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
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
                es7.f(mediaController2.i1).k(es7.o2, new Object[0]);
                es7.f(mediaController2.i1).k(es7.r2, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                iw6 iw6Var = (iw6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z26 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                iw6Var.getMessagesController().k4(arrayList8, z26);
                iw6Var.getMessagesController().d4(arrayList9, z26);
                return;
            case 26:
                iw6 iw6Var2 = (iw6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                bm6 bm6Var = (bm6) this.e;
                try {
                    iw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = iw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            ve4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = iw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = iw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i16 = 0;
                    while (i16 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i16);
                        SparseArray sparseArray = (SparseArray) bm6Var.f(u87.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            i2 = i4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            u87.r5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i17 = i6;
                            while (i17 < arrayList2.size()) {
                                u87 u87Var2 = (u87) arrayList2.get(i17);
                                while (i6 < i4) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i6 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i5, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i4, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, u87Var2.f1());
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, u87.B0(u87Var2.k));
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
                    iw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 27:
                iw6 iw6Var3 = (iw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        iw6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        iw6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                iw6 iw6Var4 = (iw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    iw6Var4.u1(str8, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    iw6Var4.u1(str8, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                ah7 ah7Var = (ah7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ah7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ah7Var.k4(contacts_blocked.users, false);
                    ah7Var.d4(contacts_blocked.chats, false);
                    ah7Var.getMessagesStorage().o1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    ah7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    ah7Var.B0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        longSparseIntArray.put(u87.C1(contacts_blocked.blocked.get(i18).peer_id), 1);
                    }
                    ah7Var.y0 = false;
                    ah7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ tg(zb2 zb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = zb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ tg(c41 c41Var, boolean z, TLRPC.Chat chat, stb stbVar) {
        this.a = (byte) 1;
        this.d = c41Var;
        this.b = z;
        this.c = chat;
        this.e = stbVar;
    }

    public /* synthetic */ tg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ tg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ tg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tg(String str, int i, ly0 ly0Var, stb stbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = ly0Var;
        this.e = stbVar;
    }

    public /* synthetic */ tg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
