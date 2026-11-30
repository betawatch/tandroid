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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lg(qu6 qu6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = qu6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        trb trbVar;
        eu8 eu8Var;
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
                if (z2 && gd2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            textView.setText(xd6.M0(gd2.V(chat) ? 2131752388 : 2131751487, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(xd6.M0(2131748741, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(xd6.M0(2131748737, null));
                            return;
                        } else {
                            textView.setText(xd6.M0(2131748750, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                e31 e31Var = (e31) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                trb trbVar2 = (trb) this.e;
                w21 I = e31Var.I(R.raw.star_premium_2, z3 ? xd6.M0(2131753466, "BoostingGiveawayCreated") : xd6.M0(2131753577, "BoostingAwardsCreated"), hl.O2(z3 ? xd6.M0(gd2.V(chat2) ? 2131753540 : 2131753539, null) : xd6.M0(gd2.V(chat2) ? 2131753542 : 2131753541, null), xrb.xj, 0, new sm0(chat2), trbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                c71 c71Var = (c71) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = c71Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((ngc) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    c71Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                cv1 cv1Var = (cv1) this.c;
                vrb vrbVar = (vrb) this.d;
                wrb wrbVar = (wrb) this.e;
                boolean z5 = this.b;
                vrb i8 = wrbVar.i(false);
                int i9 = vrbVar.a;
                UndoView undoView = cv1Var.N3;
                xrb.I1(wrbVar, false, i9, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    xrb.j0(wrbVar, i8, true);
                    return;
                }
                return;
            case 5:
                ((cv1) this.c).T8((String) this.d, (a77) this.e, this.b);
                return;
            case 6:
                mu1 mu1Var = (mu1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                a77 a77Var = (a77) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                cv1 cv1Var2 = mu1Var.a;
                uv6.t(null, null, 2131744039, new Object[]{cv1Var2.getMessagesController().A1(ig3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                oj n = oj.n(message.suggested_post.price);
                int f = n.a == pj.b ? cv1Var2.getMessagesController().l4.g.f() : cv1Var2.getMessagesController().l4.d.f();
                if (z6) {
                    n = oj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        uv6.t(null, null, 2131744036, new Object[]{n.g(), cc.I0(f)}, spannableStringBuilder);
                    } else {
                        uv6.t(null, null, 2131744035, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    uv6.t(null, null, 2131744037, new Object[]{n.g(), j97.G0(message.suggested_post.schedule_date), cc.I0(f)}, spannableStringBuilder);
                } else {
                    uv6.t(null, null, 2131744034, new Object[]{n.g(), j97.G0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) cv1Var2).currentAccount;
                uv6.t(null, null, 2131744038, new Object[]{Long.valueOf(ef7.s1(i).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                w21[] w21VarArr = new w21[1];
                o1 o1Var = new o1(w21VarArr, (byte) 13);
                id[] idVarArr = new id[1];
                id s0 = jj.s0(cv1Var2, xd6.M0(2131744019, null), spannableStringBuilder, xd6.M0(message.suggested_post.schedule_date == 0 ? 2131747973 : 2131744018, null), false, new vc7((Object) mu1Var, (Object) message, (Object) idVarArr, (Object) a77Var, (Object) o1Var, (byte) 19));
                idVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == pj.a) {
                    o11 a = p11.a(cv1Var2.getParentActivity());
                    trbVar = ((e) cv1Var2).resourceProvider;
                    w21 G = new e31(a, trbVar).G(R.raw.info, 10, xd6.M0(2131744033, null));
                    G.j = 60000;
                    G.k(true);
                    w21VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                av1 av1Var = (av1) this.c;
                av1Var.r((qz3) this.d, (TLRPC.WallPaper) this.e, this.b);
                av1Var.o(av1Var.h);
                qt1 qt1Var = av1Var.G.m1;
                if (qt1Var == null || (eu8Var = qt1Var.M) == null) {
                    return;
                }
                eu8Var.invalidate();
                return;
            case 8:
                y32 y32Var = (y32) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                y32Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b2 = 15;
                if (lowerCase.length() == 0) {
                    hl.d3(new gy1(y32Var, new ArrayList(), b2));
                    return;
                }
                String S0 = xd6.D0().S0(lowerCase, true, false);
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
                        s32 s32Var = (s32) arrayList3.get(i11);
                        File file = s32Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i12 = 0;
                            while (true) {
                                if (i12 < i10) {
                                    String str3 = strArr[i12];
                                    String str4 = s32Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(s32Var);
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                        }
                    }
                }
                hl.d3(new gy1(y32Var, arrayList4, b2));
                return;
            case 9:
                ca2 ca2Var = (ca2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    ca2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = ca2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (ca2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ca2Var.getParentActivity());
                        alertDialog$Builder2.a.U = xd6.M0(2131745744, null);
                        alertDialog$Builder2.a.S = xd6.M0(2131745742, null);
                        alertDialog$Builder2.g(xd6.M0(2131747550, null), null);
                        ca2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                p76 p76Var = ca2Var.H;
                if (p76Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ca2Var.m0;
                    p76Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    ca2Var.H.c(ca2Var.m0, ca2Var.a0);
                    return;
                }
                return;
            case 10:
                ra2 ra2Var = (ra2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                qy5 qy5Var = (qy5) this.e;
                chat3.join_to_send = z9;
                ef7 messagesController = ra2Var.y.d.getMessagesController();
                long j = chat3.id;
                jc7 jc7Var = new jc7((Object) ra2Var, z9, (Object) chat3, (byte) 14);
                ma2 ma2Var = new ma2(ra2Var, qy5Var, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new n85(messagesController, jc7Var, ma2Var, (byte) 22), 64);
                return;
            case 11:
                ra2 ra2Var2 = (ra2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                py5 py5Var = (py5) this.e;
                chat4.join_request = z10;
                ra2Var2.y.d.getMessagesController().q5(chat4.id, 0L, z10, false, false, new qa2(ra2Var2, (byte) 0), new ma2(ra2Var2, py5Var, (byte) 1));
                return;
            case 12:
                ed2 ed2Var = (ed2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                ed2Var.u = false;
                if (z11) {
                    ed2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ef7.s1(ed2Var.C.a).j4(groupparticipants.users, false);
                    ef7.s1(ed2Var.C.a).c4(groupparticipants.chats, false);
                    ed2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                kf2 kf2Var = (kf2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                kf2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(kf2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                wv2 wv2Var = (wv2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) wv2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        wv2Var.f0.remove(tL_contact);
                        wv2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    wv2Var.d(false);
                }
                lq7 notificationCenter = wv2Var.getNotificationCenter();
                int i14 = ef7.s5;
                notificationCenter.k(2, 1);
                wv2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    lq7.e().k(lq7.S4, 1, xd6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                fm3 fm3Var = (fm3) this.c;
                boolean z15 = this.b;
                p75 p75Var = (p75) this.d;
                cm3 cm3Var = (cm3) this.e;
                if (z15) {
                    return;
                }
                fm3Var.c = cm3Var;
                p75Var.setRightText(fm3Var.H(cm3Var));
                p75Var.setRightTextMargin(6);
                fm3Var.J.clear();
                fm3Var.d = true;
                fm3Var.f();
                fm3Var.P();
                return;
            case 16:
                rw3 rw3Var = (rw3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                tw3 tw3Var = rw3Var.s;
                if (rw3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        lx3 lx3Var = tw3Var.r;
                        ArrayList arrayList7 = tw3Var.n;
                        int i15 = lx3.C1;
                        uh7.a0(lx3Var.a).w1(str6, messages_botresults);
                        rw3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        rw3Var.f();
                    }
                    tw3Var.d.c(false);
                    rw3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                d74 d74Var = (d74) this.d;
                sj8 sj8Var = (sj8) this.e;
                cw6 b3 = cw6.b(context);
                if (b3 == null) {
                    xjd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    qa3 qa3Var = d74Var.s;
                    qa3Var.getClass();
                    qa3Var.f.a(b3);
                }
                LogSessionId d = b3.d();
                synchronized (sj8Var) {
                    rj8 rj8Var = sj8Var.b;
                    rj8Var.getClass();
                    rj8Var.a(d);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                nx0 nx0Var = (nx0) this.d;
                trb trbVar3 = (trb) this.e;
                hl.g(str7);
                ex0 ex0Var = nx0Var.c;
                if (z18) {
                    new e31(ex0Var, trbVar3).i(xd6.M0(2131747014, null)).j();
                    return;
                } else {
                    new e31(ex0Var, trbVar3).k(false).j();
                    return;
                }
            case 19:
                nx0 nx0Var2 = (nx0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                id idVar = (id) this.e;
                if (nx0Var2 != null && !nx0Var2.J) {
                    nx0Var2.w0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        hl.d3(new l(editTextBoldCursor, b));
                        return;
                    }
                    return;
                }
                if (idVar == null || !idVar.isShowing()) {
                    return;
                }
                idVar.k(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    hl.d3(new l(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                lb5 lb5Var = (lb5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        lb5Var.p1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                ff5 ff5Var = (ff5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    ff5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (ff5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ff5Var.getParentActivity());
                        alertDialog$Builder3.a.U = xd6.M0(2131745744, null);
                        alertDialog$Builder3.a.S = xd6.M0(2131745742, null);
                        alertDialog$Builder3.g(xd6.M0(2131747550, null), null);
                        ff5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                ff5Var.e = false;
                ff5Var.a.f();
                return;
            case 22:
                ny5 ny5Var = (ny5) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = ny5Var.n1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        ny5Var.setOnDismissListener(new jy5(ny5Var, z22, (byte) 1));
                    } else {
                        jj.c0(ny5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                ny5Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                pe7 pe7Var = (pe7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = pe7Var.b;
                tL_document.id = pe7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = pe7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                zc4.H(k5Var.a);
                byte b4 = 1;
                File K = zc4.K(tL_document, null, true, true);
                if (!K.exists()) {
                    hl.d3(new vp6(k5Var, tL_document, b4));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    hl.d3(new vp6((Object) mediaController, (Object) K, (byte) 0));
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
                    qu6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, lu6.a(mediaController2, file2.getAbsolutePath(), z24));
                } else {
                    boolean z25 = g11.a;
                    ed4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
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
                lq7.f(mediaController2.i1).k(lq7.o2, new Object[0]);
                lq7.f(mediaController2.i1).k(lq7.r2, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                qu6 qu6Var = (qu6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z26 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                qu6Var.getMessagesController().j4(arrayList8, z26);
                qu6Var.getMessagesController().c4(arrayList9, z26);
                return;
            case 26:
                qu6 qu6Var2 = (qu6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                ik6 ik6Var = (ik6) this.e;
                try {
                    qu6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = qu6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            ed4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = qu6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = qu6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i16 = 0;
                    while (i16 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i16);
                        SparseArray sparseArray = (SparseArray) ik6Var.f(a77.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            i2 = i4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            a77.p5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i17 = i6;
                            while (i17 < arrayList2.size()) {
                                a77 a77Var2 = (a77) arrayList2.get(i17);
                                while (i6 < i4) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i6 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i5, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i4, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, a77Var2.e1());
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, a77.B0(a77Var2.k));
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
                    qu6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 27:
                qu6 qu6Var3 = (qu6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        qu6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        qu6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                qu6 qu6Var4 = (qu6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    qu6Var4.u1(str8, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    qu6Var4.u1(str8, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                ef7 ef7Var = (ef7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ef7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ef7Var.j4(contacts_blocked.users, false);
                    ef7Var.c4(contacts_blocked.chats, false);
                    ef7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    ef7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    ef7Var.z0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        longSparseIntArray.put(a77.B1(contacts_blocked.blocked.get(i18).peer_id), 1);
                    }
                    ef7Var.w0 = false;
                    ef7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ lg(ra2 ra2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = ra2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ lg(e31 e31Var, boolean z, TLRPC.Chat chat, trb trbVar) {
        this.a = (byte) 1;
        this.d = e31Var;
        this.b = z;
        this.c = chat;
        this.e = trbVar;
    }

    public /* synthetic */ lg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ lg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ lg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lg(String str, int i, nx0 nx0Var, trb trbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = nx0Var;
        this.e = trbVar;
    }

    public /* synthetic */ lg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
