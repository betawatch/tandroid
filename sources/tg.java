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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tg(sw6 sw6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = sw6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        hvb hvbVar;
        vta vtaVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        byte b;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        byte b2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b3 = 3;
        byte b4 = 2;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r10 = null;
        String str = null;
        int i2 = 1;
        int i3 = 0;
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
                            textView.setText(ag6.M0(ne2.V(chat) ? 2131752388 : 2131751487, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(ag6.M0(2131748738, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(ag6.M0(2131748734, null));
                            return;
                        } else {
                            textView.setText(ag6.M0(2131748747, null));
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
                hvb hvbVar2 = (hvb) this.e;
                u31 I = c41Var.I(R.raw.star_premium_2, z3 ? ag6.M0(2131753466, "BoostingGiveawayCreated") : ag6.M0(2131753577, "BoostingAwardsCreated"), pl.P2(z3 ? ag6.M0(ne2.V(chat2) ? 2131753540 : 2131753539, null) : ag6.M0(ne2.V(chat2) ? 2131753542 : 2131753541, null), lvb.xj, 0, new qn0(chat2), hvbVar2));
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
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    ((fkc) obj2).a(obj);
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
                bw1 bw1Var = (bw1) this.c;
                jvb jvbVar = (jvb) this.d;
                kvb kvbVar = (kvb) this.e;
                boolean z5 = this.b;
                jvb i5 = kvbVar.i(false);
                int i6 = jvbVar.a;
                UndoView undoView = bw1Var.N3;
                lvb.I1(kvbVar, false, i6, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    lvb.j0(kvbVar, i5, true);
                    return;
                }
                return;
            case 5:
                ((bw1) this.c).U8((String) this.d, (e97) this.e, this.b);
                return;
            case 6:
                lv1 lv1Var = (lv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                e97 e97Var = (e97) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                bw1 bw1Var2 = lv1Var.a;
                wx6.t(null, null, 2131743988, new Object[]{bw1Var2.getMessagesController().A1(uh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                wj n = wj.n(message.suggested_post.price);
                int f = n.a == xj.b ? bw1Var2.getMessagesController().n4.g.f() : bw1Var2.getMessagesController().n4.d.f();
                if (z6) {
                    n = wj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        wx6.t(null, null, 2131743985, new Object[]{n.g(), cc.J0(f)}, spannableStringBuilder);
                    } else {
                        wx6.t(null, null, 2131743984, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    wx6.t(null, null, 2131743986, new Object[]{n.g(), pb7.A0(message.suggested_post.schedule_date), cc.J0(f)}, spannableStringBuilder);
                } else {
                    wx6.t(null, null, 2131743983, new Object[]{n.g(), pb7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) bw1Var2).currentAccount;
                wx6.t(null, null, 2131743987, new Object[]{Long.valueOf(kh7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                u31[] u31VarArr = new u31[1];
                o1 o1Var = new o1(u31VarArr, (byte) 13);
                qd[] qdVarArr = new qd[1];
                qd s0 = rj.s0(bw1Var2, ag6.M0(2131743968, null), spannableStringBuilder, ag6.M0(message.suggested_post.schedule_date == 0 ? 2131747928 : 2131743967, null), false, new ze7((Object) lv1Var, (Object) message, (Object) qdVarArr, (Object) e97Var, (Object) o1Var, (byte) 19));
                qdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == xj.a) {
                    m21 a = n21.a(bw1Var2.getParentActivity());
                    hvbVar = ((e) bw1Var2).resourceProvider;
                    u31 G = new c41(a, hvbVar).G(R.raw.info, 10, ag6.M0(2131743982, null));
                    G.j = 60000;
                    G.k(true);
                    u31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                zv1 zv1Var = (zv1) this.c;
                zv1Var.r((i14) this.d, (TLRPC.WallPaper) this.e, this.b);
                zv1Var.o(zv1Var.h);
                pu1 pu1Var = zv1Var.G.m1;
                if (pu1Var == null || (vtaVar = pu1Var.M) == null) {
                    return;
                }
                vtaVar.invalidate();
                return;
            case 8:
                b52 b52Var = (b52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                b52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b5 = 15;
                if (lowerCase.length() == 0) {
                    pl.e3(new fz1(b52Var, new ArrayList(), b5));
                    return;
                }
                String S0 = ag6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str = S0;
                }
                int i7 = (str != null ? 1 : 0) + 1;
                String[] strArr = new String[i7];
                strArr[0] = lowerCase;
                if (str != null) {
                    strArr[1] = str;
                }
                ArrayList arrayList4 = new ArrayList();
                if (!z7) {
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        v42 v42Var = (v42) arrayList3.get(i8);
                        File file = v42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < i7) {
                                    String str3 = strArr[i9];
                                    String str4 = v42Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(v42Var);
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                    }
                }
                pl.e3(new fz1(b52Var, arrayList4, b5));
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
                        alertDialog$Builder2.a.U = ag6.M0(2131745696, null);
                        alertDialog$Builder2.a.S = ag6.M0(2131745694, null);
                        alertDialog$Builder2.g(ag6.M0(2131747505, null), null);
                        jb2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                r96 r96Var = jb2Var.H;
                if (r96Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = jb2Var.m0;
                    r96Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    jb2Var.H.c(jb2Var.m0, jb2Var.a0);
                    return;
                }
                return;
            case 10:
                yb2 yb2Var = (yb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                t06 t06Var = (t06) this.e;
                chat3.join_to_send = z9;
                kh7 messagesController = yb2Var.y.d.getMessagesController();
                long j = chat3.id;
                re7 re7Var = new re7((Object) yb2Var, z9, (Object) chat3, (byte) 14);
                xb2 xb2Var = new xb2(yb2Var, t06Var, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new oa5(messagesController, re7Var, xb2Var, (byte) 22), 64);
                return;
            case 11:
                yb2 yb2Var2 = (yb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                s06 s06Var = (s06) this.e;
                chat4.join_request = z10;
                kh7 messagesController2 = yb2Var2.y.d.getMessagesController();
                long j2 = chat4.id;
                byte b6 = 0;
                messagesController2.r5(j2, 0L, z10, false, false, new wb2(yb2Var2, b6), new xb2(yb2Var2, s06Var, b6));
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
                    kh7.s1(le2Var.C.a).k4(groupparticipants.users, false);
                    kh7.s1(le2Var.C.a).d4(groupparticipants.chats, false);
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
                int i10 = 0;
                while (i10 < size2) {
                    Object obj3 = arrayList6.get(i10);
                    i10++;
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
                rt7 notificationCenter = ix2Var.getNotificationCenter();
                int i11 = kh7.u5;
                notificationCenter.k(2, 1);
                ix2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    rt7.e().k(rt7.U4, 1, ag6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                qn3 qn3Var = (qn3) this.c;
                boolean z15 = this.b;
                q95 q95Var = (q95) this.d;
                nn3 nn3Var = (nn3) this.e;
                if (z15) {
                    return;
                }
                qn3Var.c = nn3Var;
                q95Var.setRightText(qn3Var.H(nn3Var));
                q95Var.setRightTextMargin(6);
                qn3Var.J.clear();
                qn3Var.d = true;
                qn3Var.f();
                qn3Var.P();
                return;
            case 16:
                ly3 ly3Var = (ly3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                ny3 ny3Var = ly3Var.s;
                if (ly3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        ez3 ez3Var = ny3Var.r;
                        ArrayList arrayList7 = ny3Var.n;
                        int i12 = ez3.y1;
                        ak7.a0(ez3Var.a).x1(str6, messages_botresults);
                        ly3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        ly3Var.f();
                    }
                    ny3Var.d.c(false);
                    ly3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                t84 t84Var = (t84) this.d;
                vm8 vm8Var = (vm8) this.e;
                ey6 c2 = ey6.c(context);
                if (c2 == null) {
                    qnd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    dc3 dc3Var = t84Var.s;
                    dc3Var.getClass();
                    dc3Var.f.a(c2);
                }
                LogSessionId e = c2.e();
                synchronized (vm8Var) {
                    um8 um8Var = vm8Var.b;
                    um8Var.getClass();
                    um8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                ly0 ly0Var = (ly0) this.d;
                hvb hvbVar3 = (hvb) this.e;
                pl.g(str7);
                cy0 cy0Var = ly0Var.c;
                if (z18) {
                    new c41(cy0Var, hvbVar3).i(ag6.M0(2131746969, null)).j();
                    return;
                } else {
                    new c41(cy0Var, hvbVar3).k(false).j();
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
                        pl.e3(new l(editTextBoldCursor, b3));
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
                nd5 nd5Var = (nd5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        nd5Var.j1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                fh5 fh5Var = (fh5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    fh5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (fh5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(fh5Var.getParentActivity());
                        alertDialog$Builder3.a.U = ag6.M0(2131745696, null);
                        alertDialog$Builder3.a.S = ag6.M0(2131745694, null);
                        alertDialog$Builder3.g(ag6.M0(2131747505, null), null);
                        fh5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                fh5Var.e = false;
                fh5Var.a.f();
                return;
            case 22:
                q06 q06Var = (q06) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = q06Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        q06Var.setOnDismissListener(new m06(q06Var, z22, (byte) 1));
                    } else {
                        rj.c0(q06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                q06Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                vg7 vg7Var = (vg7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = vg7Var.b;
                tL_document.id = vg7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = vg7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                ze4.H(k5Var.a);
                byte b7 = 1;
                File L = ze4.L(tL_document, null, true, true);
                if (!L.exists()) {
                    pl.e3(new kq6(k5Var, tL_document, b4));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    pl.e3(new kq6(mediaController, L, b7));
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
                    sw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, nw6.a(mediaController2, file2.getAbsolutePath(), z24));
                } else {
                    boolean z25 = e21.a;
                    ef4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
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
                rt7.f(mediaController2.i1).k(rt7.q2, new Object[0]);
                rt7.f(mediaController2.i1).k(rt7.t2, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                sw6 sw6Var = (sw6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z26 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                sw6Var.getMessagesController().k4(arrayList8, z26);
                sw6Var.getMessagesController().d4(arrayList9, z26);
                return;
            case 26:
                sw6 sw6Var2 = (sw6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                lm6 lm6Var = (lm6) this.e;
                try {
                    sw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = sw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            ef4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = sw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = sw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i13);
                        SparseArray sparseArray = (SparseArray) lm6Var.f(e97.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            b = b4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            e97.r5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i14 = i3;
                            while (i14 < arrayList2.size()) {
                                e97 e97Var2 = (e97) arrayList2.get(i14);
                                while (i3 < b4) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i3 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        b2 = b4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i2, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(b4, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, e97Var2.f1());
                                        b2 = b4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, e97.B0(e97Var2.k));
                                        sQLitePreparedStatement4.step();
                                    }
                                    i3++;
                                    sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                    b4 = b2;
                                    i2 = 1;
                                }
                                i14++;
                                i2 = 1;
                                i3 = 0;
                            }
                            b = b4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                            nativeByteBuffer.reuse();
                        }
                        i13++;
                        sQLitePreparedStatement3 = sQLitePreparedStatement;
                        b4 = b;
                        i2 = 1;
                        i3 = 0;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement3;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    sw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 27:
                sw6 sw6Var3 = (sw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        sw6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        sw6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                sw6 sw6Var4 = (sw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    sw6Var4.u1(str8, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    sw6Var4.u1(str8, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                kh7 kh7Var = (kh7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = kh7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    kh7Var.k4(contacts_blocked.users, false);
                    kh7Var.d4(contacts_blocked.chats, false);
                    kh7Var.getMessagesStorage().o1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    kh7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    kh7Var.B0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i15 = 0; i15 < size3; i15++) {
                        longSparseIntArray.put(e97.C1(contacts_blocked.blocked.get(i15).peer_id), 1);
                    }
                    kh7Var.y0 = false;
                    kh7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ tg(yb2 yb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = yb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ tg(c41 c41Var, boolean z, TLRPC.Chat chat, hvb hvbVar) {
        this.a = (byte) 1;
        this.d = c41Var;
        this.b = z;
        this.c = chat;
        this.e = hvbVar;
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
    public /* synthetic */ tg(String str, int i, ly0 ly0Var, hvb hvbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = ly0Var;
        this.e = hvbVar;
    }

    public /* synthetic */ tg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
