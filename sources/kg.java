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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kg(ov6 ov6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = ov6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        ysb ysbVar;
        hv8 hv8Var;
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
                if (z2 && ae2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            textView.setText(ve6.M0(ae2.V(chat) ? 2131752388 : 2131751487, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(ve6.M0(2131748741, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(ve6.M0(2131748737, null));
                            return;
                        } else {
                            textView.setText(ve6.M0(2131748750, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                p31 p31Var = (p31) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ysb ysbVar2 = (ysb) this.e;
                h31 I = p31Var.I(R.raw.star_premium_2, z3 ? ve6.M0(2131753466, "BoostingGiveawayCreated") : ve6.M0(2131753577, "BoostingAwardsCreated"), gl.O2(z3 ? ve6.M0(ae2.V(chat2) ? 2131753540 : 2131753539, null) : ve6.M0(ae2.V(chat2) ? 2131753542 : 2131753541, null), ctb.xj, 0, new dn0(chat2), ysbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                n71 n71Var = (n71) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = n71Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((shc) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    n71Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                ov1 ov1Var = (ov1) this.c;
                atb atbVar = (atb) this.d;
                btb btbVar = (btb) this.e;
                boolean z5 = this.b;
                atb i8 = btbVar.i(false);
                int i9 = atbVar.a;
                UndoView undoView = ov1Var.N3;
                ctb.I1(btbVar, false, i9, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    ctb.j0(btbVar, i8, true);
                    return;
                }
                return;
            case 5:
                ((ov1) this.c).T8((String) this.d, (a87) this.e, this.b);
                return;
            case 6:
                yu1 yu1Var = (yu1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                a87 a87Var = (a87) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ov1 ov1Var2 = yu1Var.a;
                sw6.t(null, null, 2131744039, new Object[]{ov1Var2.getMessagesController().A1(bh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                nj n = nj.n(message.suggested_post.price);
                int f = n.a == oj.b ? ov1Var2.getMessagesController().l4.g.f() : ov1Var2.getMessagesController().l4.d.f();
                if (z6) {
                    n = nj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        sw6.t(null, null, 2131744036, new Object[]{n.g(), bc.I0(f)}, spannableStringBuilder);
                    } else {
                        sw6.t(null, null, 2131744035, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    sw6.t(null, null, 2131744037, new Object[]{n.g(), ka7.A0(message.suggested_post.schedule_date), bc.I0(f)}, spannableStringBuilder);
                } else {
                    sw6.t(null, null, 2131744034, new Object[]{n.g(), ka7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) ov1Var2).currentAccount;
                sw6.t(null, null, 2131744038, new Object[]{Long.valueOf(fg7.s1(i).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                h31[] h31VarArr = new h31[1];
                o1 o1Var = new o1(h31VarArr, (byte) 13);
                hd[] hdVarArr = new hd[1];
                hd s0 = ij.s0(ov1Var2, ve6.M0(2131744019, null), spannableStringBuilder, ve6.M0(message.suggested_post.schedule_date == 0 ? 2131747973 : 2131744018, null), false, new wd7((Object) yu1Var, (Object) message, (Object) hdVarArr, (Object) a87Var, (Object) o1Var, (byte) 19));
                hdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == oj.a) {
                    z11 a = a21.a(ov1Var2.getParentActivity());
                    ysbVar = ((e) ov1Var2).resourceProvider;
                    h31 G = new p31(a, ysbVar).G(R.raw.info, 10, ve6.M0(2131744033, null));
                    G.j = 60000;
                    G.k(true);
                    h31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                mv1 mv1Var = (mv1) this.c;
                mv1Var.r((n04) this.d, (TLRPC.WallPaper) this.e, this.b);
                mv1Var.o(mv1Var.h);
                cu1 cu1Var = mv1Var.G.m1;
                if (cu1Var == null || (hv8Var = cu1Var.M) == null) {
                    return;
                }
                hv8Var.invalidate();
                return;
            case 8:
                o42 o42Var = (o42) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                o42Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b2 = 15;
                if (lowerCase.length() == 0) {
                    gl.d3(new sy1(o42Var, new ArrayList(), b2));
                    return;
                }
                String S0 = ve6.D0().S0(lowerCase, true, false);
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
                        i42 i42Var = (i42) arrayList3.get(i11);
                        File file = i42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i12 = 0;
                            while (true) {
                                if (i12 < i10) {
                                    String str3 = strArr[i12];
                                    String str4 = i42Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(i42Var);
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                        }
                    }
                }
                gl.d3(new sy1(o42Var, arrayList4, b2));
                return;
            case 9:
                wa2 wa2Var = (wa2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    wa2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = wa2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (wa2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wa2Var.getParentActivity());
                        alertDialog$Builder2.a.U = ve6.M0(2131745744, null);
                        alertDialog$Builder2.a.S = ve6.M0(2131745742, null);
                        alertDialog$Builder2.g(ve6.M0(2131747550, null), null);
                        wa2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                m86 m86Var = wa2Var.H;
                if (m86Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = wa2Var.m0;
                    m86Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    wa2Var.H.c(wa2Var.m0, wa2Var.a0);
                    return;
                }
                return;
            case 10:
                lb2 lb2Var = (lb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                pz5 pz5Var = (pz5) this.e;
                chat3.join_to_send = z9;
                fg7 messagesController = lb2Var.y.d.getMessagesController();
                long j = chat3.id;
                kd7 kd7Var = new kd7((Object) lb2Var, z9, (Object) chat3, (byte) 14);
                kb2 kb2Var = new kb2(lb2Var, pz5Var, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new l95(messagesController, kd7Var, kb2Var, (byte) 22), 64);
                return;
            case 11:
                lb2 lb2Var2 = (lb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                oz5 oz5Var = (oz5) this.e;
                chat4.join_request = z10;
                fg7 messagesController2 = lb2Var2.y.d.getMessagesController();
                long j2 = chat4.id;
                byte b3 = 0;
                messagesController2.q5(j2, 0L, z10, false, false, new jb2(lb2Var2, b3), new kb2(lb2Var2, oz5Var, b3));
                return;
            case 12:
                yd2 yd2Var = (yd2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                yd2Var.u = false;
                if (z11) {
                    yd2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    fg7.s1(yd2Var.C.a).j4(groupparticipants.users, false);
                    fg7.s1(yd2Var.C.a).c4(groupparticipants.chats, false);
                    yd2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                dg2 dg2Var = (dg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                dg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(dg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                pw2 pw2Var = (pw2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) pw2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        pw2Var.f0.remove(tL_contact);
                        pw2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    pw2Var.d(false);
                }
                nr7 notificationCenter = pw2Var.getNotificationCenter();
                int i14 = fg7.s5;
                notificationCenter.k(2, 1);
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    nr7.e().k(nr7.S4, 1, ve6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                ym3 ym3Var = (ym3) this.c;
                boolean z15 = this.b;
                n85 n85Var = (n85) this.d;
                vm3 vm3Var = (vm3) this.e;
                if (z15) {
                    return;
                }
                ym3Var.c = vm3Var;
                n85Var.setRightText(ym3Var.H(vm3Var));
                n85Var.setRightTextMargin(6);
                ym3Var.J.clear();
                ym3Var.d = true;
                ym3Var.f();
                ym3Var.P();
                return;
            case 16:
                qx3 qx3Var = (qx3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                sx3 sx3Var = qx3Var.s;
                if (qx3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        jy3 jy3Var = sx3Var.r;
                        ArrayList arrayList7 = sx3Var.n;
                        int i15 = jy3.y1;
                        vi7.a0(jy3Var.a).w1(str6, messages_botresults);
                        qx3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        qx3Var.f();
                    }
                    sx3Var.d.c(false);
                    qx3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                z74 z74Var = (z74) this.d;
                wk8 wk8Var = (wk8) this.e;
                ax6 b4 = ax6.b(context);
                if (b4 == null) {
                    ald.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    kb3 kb3Var = z74Var.s;
                    kb3Var.getClass();
                    kb3Var.f.a(b4);
                }
                LogSessionId d = b4.d();
                synchronized (wk8Var) {
                    vk8 vk8Var = wk8Var.b;
                    vk8Var.getClass();
                    vk8Var.a(d);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                yx0 yx0Var = (yx0) this.d;
                ysb ysbVar3 = (ysb) this.e;
                gl.g(str7);
                px0 px0Var = yx0Var.c;
                if (z18) {
                    new p31(px0Var, ysbVar3).i(ve6.M0(2131747014, null)).j();
                    return;
                } else {
                    new p31(px0Var, ysbVar3).k(false).j();
                    return;
                }
            case 19:
                yx0 yx0Var2 = (yx0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                hd hdVar = (hd) this.e;
                if (yx0Var2 != null && !yx0Var2.I) {
                    yx0Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        gl.d3(new l(editTextBoldCursor, b));
                        return;
                    }
                    return;
                }
                if (hdVar == null || !hdVar.isShowing()) {
                    return;
                }
                hdVar.k(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    gl.d3(new l(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                jc5 jc5Var = (jc5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        jc5Var.j1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                dg5 dg5Var = (dg5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    dg5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (dg5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(dg5Var.getParentActivity());
                        alertDialog$Builder3.a.U = ve6.M0(2131745744, null);
                        alertDialog$Builder3.a.S = ve6.M0(2131745742, null);
                        alertDialog$Builder3.g(ve6.M0(2131747550, null), null);
                        dg5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                dg5Var.e = false;
                dg5Var.a.f();
                return;
            case 22:
                mz5 mz5Var = (mz5) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = mz5Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        mz5Var.setOnDismissListener(new iz5(mz5Var, z22, (byte) 1));
                    } else {
                        ij.c0(mz5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                mz5Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                qf7 qf7Var = (qf7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = qf7Var.b;
                tL_document.id = qf7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = qf7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                vd4.H(k5Var.a);
                File L = vd4.L(tL_document, null, true, true);
                if (!L.exists()) {
                    gl.d3(new tq6((Object) k5Var, (Object) tL_document, (byte) 0));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    gl.d3(new d96(mediaController, L, (byte) 29));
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
                    ov6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, jv6.a(mediaController2, file2.getAbsolutePath(), z24));
                } else {
                    boolean z25 = r11.a;
                    ae4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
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
                nr7.f(mediaController2.i1).k(nr7.o2, new Object[0]);
                nr7.f(mediaController2.i1).k(nr7.r2, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                ov6 ov6Var = (ov6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z26 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                ov6Var.getMessagesController().j4(arrayList8, z26);
                ov6Var.getMessagesController().c4(arrayList9, z26);
                return;
            case 26:
                ov6 ov6Var2 = (ov6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                gl6 gl6Var = (gl6) this.e;
                try {
                    ov6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = ov6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            ae4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = ov6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = ov6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i16 = 0;
                    while (i16 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i16);
                        SparseArray sparseArray = (SparseArray) gl6Var.f(a87.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            i2 = i4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            a87.p5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i17 = i6;
                            while (i17 < arrayList2.size()) {
                                a87 a87Var2 = (a87) arrayList2.get(i17);
                                while (i6 < i4) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i6 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i5, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i4, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, a87Var2.e1());
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, a87.B0(a87Var2.k));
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
                    ov6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 27:
                ov6 ov6Var3 = (ov6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        ov6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        ov6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                ov6 ov6Var4 = (ov6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    ov6Var4.u1(str8, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    ov6Var4.u1(str8, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                fg7 fg7Var = (fg7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = fg7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    fg7Var.j4(contacts_blocked.users, false);
                    fg7Var.c4(contacts_blocked.chats, false);
                    fg7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    fg7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    fg7Var.z0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        longSparseIntArray.put(a87.B1(contacts_blocked.blocked.get(i18).peer_id), 1);
                    }
                    fg7Var.w0 = false;
                    fg7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ kg(lb2 lb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = lb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ kg(p31 p31Var, boolean z, TLRPC.Chat chat, ysb ysbVar) {
        this.a = (byte) 1;
        this.d = p31Var;
        this.b = z;
        this.c = chat;
        this.e = ysbVar;
    }

    public /* synthetic */ kg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ kg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ kg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kg(String str, int i, yx0 yx0Var, ysb ysbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = yx0Var;
        this.e = ysbVar;
    }

    public /* synthetic */ kg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
