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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lh(iu6 iu6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = iu6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        wqb wqbVar;
        fi9 fi9Var;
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
                if (z2 && de2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            textView.setText(nd6.M0(de2.V(chat) ? 2131752364 : 2131751463, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(nd6.M0(2131748717, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(nd6.M0(2131748713, null));
                            return;
                        } else {
                            textView.setText(nd6.M0(2131748726, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                d41 d41Var = (d41) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                wqb wqbVar2 = (wqb) this.e;
                v31 I = d41Var.I(R.raw.star_premium_2, z3 ? nd6.M0(2131753442, "BoostingGiveawayCreated") : nd6.M0(2131753553, "BoostingAwardsCreated"), hm.N2(z3 ? nd6.M0(de2.V(chat2) ? 2131753516 : 2131753515, null) : nd6.M0(de2.V(chat2) ? 2131753518 : 2131753517, null), brb.xj, 0, new sn0(chat2), wqbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                b81 b81Var = (b81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = b81Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((rfc) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    b81Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                zv1 zv1Var = (zv1) this.c;
                zqb zqbVar = (zqb) this.d;
                arb arbVar = (arb) this.e;
                boolean z5 = this.b;
                zqb i8 = arbVar.i(false);
                int i9 = zqbVar.a;
                UndoView undoView = zv1Var.N3;
                brb.I1(arbVar, false, i9, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    brb.j0(arbVar, i8, true);
                    return;
                }
                return;
            case 5:
                ((zv1) this.c).V8((String) this.d, (s67) this.e, this.b);
                return;
            case 6:
                jv1 jv1Var = (jv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                s67 s67Var = (s67) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                zv1 zv1Var2 = jv1Var.a;
                ow6.s(null, null, 2131744015, new Object[]{zv1Var2.getMessagesController().B1(fh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                ok n = ok.n(message.suggested_post.price);
                int f = n.a == pk.b ? zv1Var2.getMessagesController().m4.g.f() : zv1Var2.getMessagesController().m4.d.f();
                if (z6) {
                    n = ok.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        ow6.s(null, null, 2131744012, new Object[]{n.g(), cc.J0(f)}, spannableStringBuilder);
                    } else {
                        ow6.s(null, null, 2131744011, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    ow6.s(null, null, 2131744013, new Object[]{n.g(), d97.G0(message.suggested_post.schedule_date), cc.J0(f)}, spannableStringBuilder);
                } else {
                    ow6.s(null, null, 2131744010, new Object[]{n.g(), d97.G0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) zv1Var2).currentAccount;
                ow6.s(null, null, 2131744014, new Object[]{Long.valueOf(ye7.t1(i).m4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                v31[] v31VarArr = new v31[1];
                o1 o1Var = new o1(v31VarArr, (byte) 13);
                ie[] ieVarArr = new ie[1];
                ie s0 = jk.s0(zv1Var2, nd6.M0(2131743995, null), spannableStringBuilder, nd6.M0(message.suggested_post.schedule_date == 0 ? 2131747949 : 2131743994, null), false, new pc7((Object) jv1Var, (Object) message, (Object) ieVarArr, (Object) s67Var, (Object) o1Var, (byte) 19));
                ieVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == pk.a) {
                    n21 a = o21.a(zv1Var2.getParentActivity());
                    wqbVar = ((e) zv1Var2).resourceProvider;
                    v31 G = new d41(a, wqbVar).G(R.raw.info, 10, nd6.M0(2131744009, null));
                    G.j = 60000;
                    G.k(true);
                    v31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                xv1 xv1Var = (xv1) this.c;
                xv1Var.r((j04) this.d, (TLRPC.WallPaper) this.e, this.b);
                xv1Var.o(xv1Var.h);
                nu1 nu1Var = xv1Var.G.m1;
                if (nu1Var == null || (fi9Var = nu1Var.M) == null) {
                    return;
                }
                fi9Var.invalidate();
                return;
            case 8:
                u42 u42Var = (u42) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                u42Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b2 = 16;
                if (lowerCase.length() == 0) {
                    hm.c3(new zy1(u42Var, new ArrayList(), b2));
                    return;
                }
                String S0 = nd6.D0().S0(lowerCase, true, false);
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
                        o42 o42Var = (o42) arrayList3.get(i11);
                        File file = o42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i12 = 0;
                            while (true) {
                                if (i12 < i10) {
                                    String str3 = strArr[i12];
                                    String str4 = o42Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(o42Var);
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                        }
                    }
                }
                hm.c3(new zy1(u42Var, arrayList4, b2));
                return;
            case 9:
                ya2 ya2Var = (ya2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    ya2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = ya2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (ya2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ya2Var.getParentActivity());
                        alertDialog$Builder2.a.U = nd6.M0(2131745720, null);
                        alertDialog$Builder2.a.S = nd6.M0(2131745718, null);
                        alertDialog$Builder2.g(nd6.M0(2131747526, null), null);
                        ya2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                g76 g76Var = ya2Var.H;
                if (g76Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ya2Var.m0;
                    g76Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    ya2Var.H.c(ya2Var.m0, ya2Var.a0);
                    return;
                }
                return;
            case 10:
                nb2 nb2Var = (nb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                iy5 iy5Var = (iy5) this.e;
                chat3.join_to_send = z9;
                ye7 messagesController = nb2Var.y.d.getMessagesController();
                long j = chat3.id;
                ec7 ec7Var = new ec7((Object) nb2Var, z9, (Object) chat3, (byte) 14);
                hb2 hb2Var = new hb2(nb2Var, iy5Var, b);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.i1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new e85(messagesController, ec7Var, hb2Var, (byte) 22), 64);
                return;
            case 11:
                nb2 nb2Var2 = (nb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                hy5 hy5Var = (hy5) this.e;
                chat4.join_request = z10;
                nb2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z10, false, false, new mb2(nb2Var2, (byte) 0), new hb2(nb2Var2, hy5Var, (byte) 2));
                return;
            case 12:
                be2 be2Var = (be2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                be2Var.u = false;
                if (z11) {
                    be2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ye7.t1(be2Var.C.a).k4(groupparticipants.users, false);
                    ye7.t1(be2Var.C.a).d4(groupparticipants.chats, false);
                    be2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                gg2 gg2Var = (gg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                gg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(gg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                rw2 rw2Var = (rw2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) rw2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        rw2Var.f0.remove(tL_contact);
                        rw2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    rw2Var.d(false);
                }
                op7 notificationCenter = rw2Var.getNotificationCenter();
                int i14 = ye7.t5;
                notificationCenter.k(2, 1);
                rw2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    op7.e().k(op7.S4, 1, nd6.a0("DeletedFromYourContacts", null, 2131751399, str5));
                    return;
                }
                return;
            case 15:
                an3 an3Var = (an3) this.c;
                boolean z15 = this.b;
                h75 h75Var = (h75) this.d;
                xm3 xm3Var = (xm3) this.e;
                if (z15) {
                    return;
                }
                an3Var.c = xm3Var;
                h75Var.setRightText(an3Var.H(xm3Var));
                h75Var.setRightTextMargin(6);
                an3Var.J.clear();
                an3Var.d = true;
                an3Var.f();
                an3Var.P();
                return;
            case 16:
                mx3 mx3Var = (mx3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                ox3 ox3Var = mx3Var.s;
                if (mx3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        fy3 fy3Var = ox3Var.r;
                        ArrayList arrayList7 = ox3Var.n;
                        int i15 = fy3.C1;
                        nh7.a0(fy3Var.a).w1(str6, messages_botresults);
                        mx3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        mx3Var.f();
                    }
                    ox3Var.d.c(false);
                    mx3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                v74 v74Var = (v74) this.d;
                ti8 ti8Var = (ti8) this.e;
                tv6 b3 = tv6.b(context);
                if (b3 == null) {
                    rid.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    mb3 mb3Var = v74Var.s;
                    mb3Var.getClass();
                    mb3Var.f.a(b3);
                }
                LogSessionId d = b3.d();
                synchronized (ti8Var) {
                    si8 si8Var = ti8Var.b;
                    si8Var.getClass();
                    si8Var.a(d);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                my0 my0Var = (my0) this.d;
                wqb wqbVar3 = (wqb) this.e;
                hm.g(str7);
                dy0 dy0Var = my0Var.c;
                if (z18) {
                    new d41(dy0Var, wqbVar3).i(nd6.M0(2131746990, null)).j();
                    return;
                } else {
                    new d41(dy0Var, wqbVar3).k(false).j();
                    return;
                }
            case 19:
                my0 my0Var2 = (my0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                ie ieVar = (ie) this.e;
                if (my0Var2 != null && !my0Var2.J) {
                    my0Var2.w0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        hm.c3(new l(editTextBoldCursor, b));
                        return;
                    }
                    return;
                }
                if (ieVar == null || !ieVar.isShowing()) {
                    return;
                }
                ieVar.k(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    hm.c3(new l(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                db5 db5Var = (db5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        db5Var.p1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                we5 we5Var = (we5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    we5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (we5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(we5Var.getParentActivity());
                        alertDialog$Builder3.a.U = nd6.M0(2131745720, null);
                        alertDialog$Builder3.a.S = nd6.M0(2131745718, null);
                        alertDialog$Builder3.g(nd6.M0(2131747526, null), null);
                        we5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                we5Var.e = false;
                we5Var.a.f();
                return;
            case 22:
                fy5 fy5Var = (fy5) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = fy5Var.n1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        fy5Var.setOnDismissListener(new by5(fy5Var, z22, (byte) 1));
                    } else {
                        jk.c0(fy5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                fy5Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                je7 je7Var = (je7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = je7Var.b;
                tL_document.id = je7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = je7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                ad4.G(k5Var.a);
                byte b4 = 1;
                File J = ad4.J(tL_document, null, true, true);
                if (!J.exists()) {
                    hm.c3(new mp6(k5Var, tL_document, b4));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    hm.c3(new mp6((Object) mediaController, (Object) J, (byte) 0));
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
                    iu6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, du6.a(mediaController2, file2.getAbsolutePath(), z24));
                } else {
                    boolean z25 = f21.a;
                    fd4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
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
                op7.f(mediaController2.i1).k(op7.o2, new Object[0]);
                op7.f(mediaController2.i1).k(op7.r2, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                iu6 iu6Var = (iu6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z26 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                iu6Var.getMessagesController().k4(arrayList8, z26);
                iu6Var.getMessagesController().d4(arrayList9, z26);
                return;
            case 26:
                iu6 iu6Var2 = (iu6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                zj6 zj6Var = (zj6) this.e;
                try {
                    iu6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = iu6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            fd4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = iu6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = iu6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i16 = 0;
                    while (i16 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i16);
                        SparseArray sparseArray = (SparseArray) zj6Var.f(s67.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            i2 = i4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            s67.p5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i17 = i6;
                            while (i17 < arrayList2.size()) {
                                s67 s67Var2 = (s67) arrayList2.get(i17);
                                while (i6 < i4) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i6 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i5, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i4, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, s67Var2.e1());
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, s67.B0(s67Var2.k));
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
                    iu6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 27:
                iu6 iu6Var3 = (iu6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        iu6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        iu6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                iu6 iu6Var4 = (iu6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    iu6Var4.u1(str8, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    iu6Var4.u1(str8, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                ye7 ye7Var = (ye7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ye7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ye7Var.k4(contacts_blocked.users, false);
                    ye7Var.d4(contacts_blocked.chats, false);
                    ye7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    ye7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    ye7Var.z0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        longSparseIntArray.put(s67.B1(contacts_blocked.blocked.get(i18).peer_id), 1);
                    }
                    ye7Var.w0 = false;
                    ye7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ lh(nb2 nb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = nb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ lh(d41 d41Var, boolean z, TLRPC.Chat chat, wqb wqbVar) {
        this.a = (byte) 1;
        this.d = d41Var;
        this.b = z;
        this.c = chat;
        this.e = wqbVar;
    }

    public /* synthetic */ lh(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ lh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ lh(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lh(String str, int i, my0 my0Var, wqb wqbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = my0Var;
        this.e = wqbVar;
    }

    public /* synthetic */ lh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
