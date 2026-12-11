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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eh(rx6 rx6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = rx6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        ewb ewbVar;
        yua yuaVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 6;
        byte b2 = 3;
        int i2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r12 = null;
        String str = null;
        int i3 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && ve2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(jh6.M0(ve2.V(chat) ? 2131752390 : 2131751489, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(jh6.M0(2131748722, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(jh6.M0(2131748718, null));
                            return;
                        } else {
                            textView.setText(jh6.M0(2131748731, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                m41 m41Var = (m41) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ewb ewbVar2 = (ewb) this.e;
                e41 I = m41Var.I(R.raw.star_premium_2, z3 ? jh6.M0(2131753468, "BoostingGiveawayCreated") : jh6.M0(2131753579, "BoostingAwardsCreated"), am.Q2(z3 ? jh6.M0(ve2.V(chat2) ? 2131753542 : 2131753541, null) : jh6.M0(ve2.V(chat2) ? 2131753544 : 2131753543, null), jwb.vj, 0, new bo0(chat2), ewbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                k81 k81Var = (k81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = k81Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((xkc) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    k81Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                hw1 hw1Var = (hw1) this.c;
                hwb hwbVar = (hwb) this.d;
                iwb iwbVar = (iwb) this.e;
                boolean z5 = this.b;
                hwb i6 = iwbVar.i(false);
                int i7 = hwbVar.a;
                UndoView undoView = hw1Var.N3;
                jwb.K1(iwbVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    jwb.j0(iwbVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((hw1) this.c).V8((String) this.d, (ca7) this.e, this.b);
                return;
            case 6:
                rv1 rv1Var = (rv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                ca7 ca7Var = (ca7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                hw1 hw1Var2 = rv1Var.a;
                xz6.s(null, null, 2131743966, new Object[]{hw1Var2.getMessagesController().A1(fi3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                hk n = hk.n(message.suggested_post.price);
                int f = n.a == ik.b ? hw1Var2.getMessagesController().n4.g.f() : hw1Var2.getMessagesController().n4.d.f();
                if (z6) {
                    n = hk.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        xz6.s(null, null, 2131743963, new Object[]{n.g(), ec.K0(f)}, spannableStringBuilder);
                    } else {
                        xz6.s(null, null, 2131743962, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    xz6.s(null, null, 2131743964, new Object[]{n.g(), oc7.A0(message.suggested_post.schedule_date), ec.K0(f)}, spannableStringBuilder);
                } else {
                    xz6.s(null, null, 2131743961, new Object[]{n.g(), oc7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) hw1Var2).currentAccount;
                xz6.s(null, null, 2131743965, new Object[]{Long.valueOf(li7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                e41[] e41VarArr = new e41[1];
                o1 o1Var = new o1(e41VarArr, (byte) 13);
                ce[] ceVarArr = new ce[1];
                ce s0 = ck.s0(hw1Var2, jh6.M0(2131743946, null), spannableStringBuilder, jh6.M0(message.suggested_post.schedule_date == 0 ? 2131747912 : 2131743945, null), false, new vf7((Object) rv1Var, (Object) message, (Object) ceVarArr, (Object) ca7Var, (Object) o1Var, (byte) 19));
                ceVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == ik.a) {
                    w21 a = x21.a(hw1Var2.getParentActivity());
                    ewbVar = ((e) hw1Var2).resourceProvider;
                    e41 G = new m41(a, ewbVar).G(R.raw.info, 10, jh6.M0(2131743960, null));
                    G.j = 60000;
                    G.k(true);
                    e41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                fw1 fw1Var = (fw1) this.c;
                fw1Var.s((p14) this.d, (TLRPC.WallPaper) this.e, this.b);
                fw1Var.p(fw1Var.h);
                vu1 vu1Var = fw1Var.G.m1;
                if (vu1Var == null || (yuaVar = vu1Var.M) == null) {
                    return;
                }
                yuaVar.invalidate();
                return;
            case 8:
                g52 g52Var = (g52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                g52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    am.f3(new gz1(g52Var, new ArrayList(), b3));
                    return;
                }
                String S0 = jh6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str = S0;
                }
                int i8 = (str != null ? 1 : 0) + 1;
                String[] strArr = new String[i8];
                strArr[0] = lowerCase;
                if (str != null) {
                    strArr[1] = str;
                }
                ArrayList arrayList4 = new ArrayList();
                if (!z7) {
                    for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                        a52 a52Var = (a52) arrayList3.get(i9);
                        File file = a52Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = a52Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(a52Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                am.f3(new gz1(g52Var, arrayList4, b3));
                return;
            case 9:
                rb2 rb2Var = (rb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    rb2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = rb2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (rb2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rb2Var.getParentActivity());
                        alertDialog$Builder2.a.U = jh6.M0(2131745680, null);
                        alertDialog$Builder2.a.S = jh6.M0(2131745678, null);
                        alertDialog$Builder2.g(jh6.M0(2131747489, null), null);
                        rb2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                bb6 bb6Var = rb2Var.H;
                if (bb6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = rb2Var.m0;
                    bb6Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    rb2Var.H.c(rb2Var.m0, rb2Var.a0);
                    return;
                }
                return;
            case 10:
                gc2 gc2Var = (gc2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                a26 a26Var = (a26) this.e;
                chat3.join_to_send = z9;
                li7 messagesController = gc2Var.y.d.getMessagesController();
                long j = chat3.id;
                pf7 pf7Var = new pf7((Object) gc2Var, z9, (Object) chat3, (byte) 14);
                bc2 bc2Var = new bc2(gc2Var, a26Var, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new zb5(messagesController, pf7Var, bc2Var, (byte) 22), 64);
                return;
            case 11:
                gc2 gc2Var2 = (gc2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                z16 z16Var = (z16) this.e;
                chat4.join_request = z10;
                gc2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z10, false, false, new fc2(gc2Var2, (byte) 0), new bc2(gc2Var2, z16Var, (byte) 1));
                return;
            case 12:
                te2 te2Var = (te2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                te2Var.u = false;
                if (z11) {
                    te2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    li7.s1(te2Var.C.a).k4(groupparticipants.users, false);
                    li7.s1(te2Var.C.a).d4(groupparticipants.chats, false);
                    te2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                yg2 yg2Var = (yg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                yg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(yg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                px2 px2Var = (px2) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                boolean z13 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList6.size();
                boolean z14 = false;
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList6.get(i11);
                    i11++;
                    TLRPC.User user = (TLRPC.User) obj3;
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) px2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        px2Var.f0.remove(tL_contact);
                        px2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    px2Var.d(false);
                }
                ru7 notificationCenter = px2Var.getNotificationCenter();
                int i12 = li7.w5;
                notificationCenter.k(2, 1);
                px2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    ru7.e().k(ru7.U4, 1, jh6.a0("DeletedFromYourContacts", null, 2131751425, str5));
                    return;
                }
                return;
            case 15:
                yn3 yn3Var = (yn3) this.c;
                boolean z15 = this.b;
                ab5 ab5Var = (ab5) this.d;
                vn3 vn3Var = (vn3) this.e;
                if (z15) {
                    return;
                }
                yn3Var.c = vn3Var;
                ab5Var.setRightText(yn3Var.H(vn3Var));
                ab5Var.setRightTextMargin(6);
                yn3Var.J.clear();
                yn3Var.d = true;
                yn3Var.f();
                yn3Var.P();
                return;
            case 16:
                ry3 ry3Var = (ry3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                ty3 ty3Var = ry3Var.s;
                if (ry3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        kz3 kz3Var = ty3Var.r;
                        ArrayList arrayList7 = ty3Var.n;
                        int i13 = kz3.y1;
                        zk7.a0(kz3Var.a).x1(str6, messages_botresults);
                        ry3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        ry3Var.f();
                    }
                    ty3Var.d.c(false);
                    ry3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                a94 a94Var = (a94) this.d;
                zn8 zn8Var = (zn8) this.e;
                cz6 c = cz6.c(context);
                if (c == null) {
                    hod.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    lc3 lc3Var = a94Var.s;
                    lc3Var.getClass();
                    lc3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (zn8Var) {
                    yn8 yn8Var = zn8Var.b;
                    yn8Var.getClass();
                    yn8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                vy0 vy0Var = (vy0) this.d;
                ewb ewbVar3 = (ewb) this.e;
                am.g(str7);
                my0 my0Var = vy0Var.c;
                if (z18) {
                    new m41(my0Var, ewbVar3).i(jh6.M0(2131746953, null)).j();
                    return;
                } else {
                    new m41(my0Var, ewbVar3).k(false).j();
                    return;
                }
            case 19:
                vy0 vy0Var2 = (vy0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                ce ceVar = (ce) this.e;
                if (vy0Var2 != null && !vy0Var2.I) {
                    vy0Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        am.f3(new l(editTextBoldCursor, b2));
                        return;
                    }
                    return;
                }
                if (ceVar == null || !ceVar.isShowing()) {
                    return;
                }
                ceVar.l(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    am.f3(new l(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                xe5 xe5Var = (xe5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        xe5Var.j1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                oi5 oi5Var = (oi5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    oi5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (oi5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(oi5Var.getParentActivity());
                        alertDialog$Builder3.a.U = jh6.M0(2131745680, null);
                        alertDialog$Builder3.a.S = jh6.M0(2131745678, null);
                        alertDialog$Builder3.g(jh6.M0(2131747489, null), null);
                        oi5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                oi5Var.e = false;
                oi5Var.a.f();
                return;
            case 22:
                x16 x16Var = (x16) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = x16Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        x16Var.setOnDismissListener(new t16(x16Var, z22, (byte) 1));
                    } else {
                        ck.c0(x16Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                x16Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                vh7 vh7Var = (vh7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = vh7Var.b;
                tL_document.id = vh7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = vh7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                gf4.H(k5Var.a);
                File L = gf4.L(tL_document, null, true, true);
                if (!L.exists()) {
                    am.f3(new jn6(k5Var, tL_document, b));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    am.f3(new jn6((Object) mediaController, (Object) L, (byte) 5));
                    return;
                }
            case 24:
                rx6 rx6Var = (rx6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                rx6Var.getMessagesController().k4(arrayList8, z24);
                rx6Var.getMessagesController().d4(arrayList9, z24);
                return;
            case 25:
                rx6 rx6Var2 = (rx6) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                vn6 vn6Var = (vn6) this.e;
                try {
                    rx6Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = rx6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            lf4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = rx6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = rx6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) vn6Var.f(ca7.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            ca7.s5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                ca7 ca7Var2 = (ca7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, ca7Var2.f1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, ca7.B0(ca7Var2.k));
                                        sQLitePreparedStatement4.step();
                                    }
                                    i4++;
                                    i2 = 2;
                                    sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                    i3 = 1;
                                }
                                i15++;
                                i2 = 2;
                                i4 = 0;
                                i3 = 1;
                            }
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                            nativeByteBuffer.reuse();
                        }
                        i14++;
                        i2 = 2;
                        i4 = 0;
                        sQLitePreparedStatement3 = sQLitePreparedStatement;
                        i3 = 1;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement3;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    rx6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                rx6 rx6Var3 = (rx6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        rx6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        rx6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                rx6 rx6Var4 = (rx6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    rx6Var4.u1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    rx6Var4.u1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                li7 li7Var = (li7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = li7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    li7Var.k4(contacts_blocked.users, false);
                    li7Var.d4(contacts_blocked.chats, false);
                    li7Var.getMessagesStorage().o1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    li7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    li7Var.B0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(ca7.C1(contacts_blocked.blocked.get(i16).peer_id), 1);
                    }
                    li7Var.y0 = false;
                    li7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                li7 li7Var2 = (li7) this.c;
                boolean z29 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    li7Var2.getNotificationCenter().k(2, 64);
                }
                li7Var2.A5(0, -updates.chat_id, arrayList11);
                li7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ eh(gc2 gc2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = gc2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ eh(m41 m41Var, boolean z, TLRPC.Chat chat, ewb ewbVar) {
        this.a = (byte) 1;
        this.d = m41Var;
        this.b = z;
        this.c = chat;
        this.e = ewbVar;
    }

    public /* synthetic */ eh(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ eh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ eh(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eh(String str, int i, vy0 vy0Var, ewb ewbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = vy0Var;
        this.e = ewbVar;
    }

    public /* synthetic */ eh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
