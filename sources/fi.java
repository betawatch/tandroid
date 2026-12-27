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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fi(c57 c57Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = c57Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        bqd bqdVar;
        z4b z4bVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 13;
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
                if (z2 && xg2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(oo6.M0(xg2.V(chat) ? 2131752355 : 2131751453, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(oo6.M0(2131748634, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(oo6.M0(2131748630, null));
                            return;
                        } else {
                            textView.setText(oo6.M0(2131748643, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                w51 w51Var = (w51) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                bqd bqdVar2 = (bqd) this.e;
                p51 I = w51Var.I(R.raw.star_premium_2, z3 ? oo6.M0(2131753436, "BoostingGiveawayCreated") : oo6.M0(2131753547, "BoostingAwardsCreated"), an.S2(z3 ? oo6.M0(xg2.V(chat2) ? 2131753510 : 2131753509, null) : oo6.M0(xg2.V(chat2) ? 2131753512 : 2131753511, null), fqd.pj, 0, new np0(chat2), bqdVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                y91 y91Var = (y91) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = y91Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((ege) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    y91Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                qx1 qx1Var = (qx1) this.c;
                dqd dqdVar = (dqd) this.d;
                eqd eqdVar = (eqd) this.e;
                boolean z5 = this.b;
                dqd i6 = eqdVar.i(false);
                int i7 = dqdVar.a;
                UndoView undoView = qx1Var.R3;
                fqd.K1(eqdVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    fqd.i0(eqdVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((qx1) this.c).f9((String) this.d, (hh7) this.e, this.b);
                return;
            case 6:
                ax1 ax1Var = (ax1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                hh7 hh7Var = (hh7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                qx1 qx1Var2 = ax1Var.a;
                cz6.u(null, null, 2131743843, new Object[]{qx1Var2.getMessagesController().E1(cm3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                hl n = hl.n(message.suggested_post.price);
                int f = n.a == il.b ? qx1Var2.getMessagesController().r4.g.f() : qx1Var2.getMessagesController().r4.d.f();
                if (z6) {
                    n = hl.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        cz6.u(null, null, 2131743840, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        cz6.u(null, null, 2131743839, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    cz6.u(null, null, 2131743841, new Object[]{n.g(), vj7.B0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    cz6.u(null, null, 2131743838, new Object[]{n.g(), vj7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) qx1Var2).currentAccount;
                cz6.u(null, null, 2131743842, new Object[]{Long.valueOf(wp7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                p51[] p51VarArr = new p51[1];
                n1 n1Var = new n1(p51VarArr, b);
                df[] dfVarArr = new df[1];
                df s0 = dl.s0(qx1Var2, oo6.M0(2131743823, null), spannableStringBuilder, oo6.M0(message.suggested_post.schedule_date == 0 ? 2131747819 : 2131743822, null), false, new jn7((Object) ax1Var, (Object) message, (Object) dfVarArr, (Object) hh7Var, (Object) n1Var, (byte) 19));
                dfVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == il.a) {
                    h41 a = i41.a(qx1Var2.getParentActivity());
                    bqdVar = ((e) qx1Var2).resourceProvider;
                    p51 G = new w51(a, bqdVar).G(R.raw.info, 10, oo6.M0(2131743837, null));
                    G.j = 60000;
                    G.k(true);
                    p51VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                ox1 ox1Var = (ox1) this.c;
                ox1Var.t((a64) this.d, (TLRPC.WallPaper) this.e, this.b);
                ox1Var.p(ox1Var.h);
                dw1 dw1Var = ox1Var.B.q1;
                if (dw1Var == null || (z4bVar = dw1Var.P) == null) {
                    return;
                }
                z4bVar.invalidate();
                return;
            case 8:
                x62 x62Var = (x62) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                x62Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    an.h3(new u02(x62Var, new ArrayList(), b3));
                    return;
                }
                String S0 = oo6.D0().S0(lowerCase, true, false);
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
                        r62 r62Var = (r62) arrayList3.get(i9);
                        File file = r62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = r62Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(r62Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                an.h3(new u02(x62Var, arrayList4, b3));
                return;
            case 9:
                pd2 pd2Var = (pd2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    pd2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = pd2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (pd2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pd2Var.getParentActivity());
                        alertDialog$Builder2.a.X = oo6.M0(2131745586, null);
                        alertDialog$Builder2.a.V = oo6.M0(2131745584, null);
                        alertDialog$Builder2.g(oo6.M0(2131747396, null), null);
                        pd2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                hi6 hi6Var = pd2Var.K;
                if (hi6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = pd2Var.p0;
                    hi6Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    pd2Var.K.c(pd2Var.p0, pd2Var.d0);
                    return;
                }
                return;
            case 10:
                ge2 ge2Var = (ge2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                e96 e96Var = (e96) this.e;
                chat3.join_to_send = z9;
                wp7 messagesController = ge2Var.y.d.getMessagesController();
                long j = chat3.id;
                an7 an7Var = new an7((Object) ge2Var, z9, (Object) chat3, (byte) 15);
                be2 be2Var = new be2(ge2Var, e96Var, (byte) 2);
                messagesController.getClass();
                jyc jycVar = new jyc();
                jycVar.channel = messagesController.j1(j);
                jycVar.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(jycVar, new oi5(messagesController, an7Var, be2Var, (byte) 22), 64);
                return;
            case 11:
                ge2 ge2Var2 = (ge2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                d96 d96Var = (d96) this.e;
                chat4.join_request = z10;
                ge2Var2.y.d.getMessagesController().x5(chat4.id, 0L, z10, false, false, new fe2(ge2Var2, (byte) 0), new be2(ge2Var2, d96Var, (byte) 1));
                return;
            case 12:
                vg2 vg2Var = (vg2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                wed wedVar = (wed) this.e;
                vg2Var.u = false;
                if (z11) {
                    vg2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    wp7.w1(vg2Var.C.a).q4(groupparticipants.users, false);
                    wp7.w1(vg2Var.C.a).j4(groupparticipants.chats, false);
                    vg2Var.n(groupparticipants.participants, z11, wedVar.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                ej2 ej2Var = (ej2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                ej2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(ej2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                a03 a03Var = (a03) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) a03Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        a03Var.i0.remove(tL_contact);
                        a03Var.j0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    a03Var.d(false);
                }
                q28 notificationCenter = a03Var.getNotificationCenter();
                int i12 = wp7.A5;
                notificationCenter.k(2, 1);
                a03Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    q28.e().k(q28.Y4, 1, oo6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                xr3 xr3Var = (xr3) this.c;
                boolean z15 = this.b;
                kh5 kh5Var = (kh5) this.d;
                ur3 ur3Var = (ur3) this.e;
                if (z15) {
                    return;
                }
                xr3Var.c = ur3Var;
                kh5Var.setRightText(xr3Var.H(ur3Var));
                kh5Var.setRightTextMargin(6);
                xr3Var.M.clear();
                xr3Var.d = true;
                xr3Var.f();
                xr3Var.P();
                return;
            case 16:
                e34 e34Var = (e34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                g34 g34Var = e34Var.s;
                if (e34Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        x34 x34Var = g34Var.r;
                        ArrayList arrayList7 = g34Var.n;
                        int i13 = x34.B1;
                        ms7.b0(x34Var.a).A1(str6, messages_botresults);
                        e34Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        e34Var.f();
                    }
                    g34Var.d.c(false);
                    e34Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                sd4 sd4Var = (sd4) this.d;
                ew8 ew8Var = (ew8) this.e;
                m67 c = m67.c(context);
                if (c == null) {
                    flf.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    ef3 ef3Var = sd4Var.s;
                    ef3Var.getClass();
                    ef3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (ew8Var) {
                    dw8 dw8Var = ew8Var.b;
                    dw8Var.getClass();
                    dw8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                d01 d01Var = (d01) this.d;
                bqd bqdVar3 = (bqd) this.e;
                an.g(str7);
                uz0 uz0Var = d01Var.c;
                if (z18) {
                    new w51(uz0Var, bqdVar3).i(oo6.M0(2131746860, null)).j();
                    return;
                } else {
                    new w51(uz0Var, bqdVar3).k(false).j();
                    return;
                }
            case 19:
                d01 d01Var2 = (d01) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                df dfVar = (df) this.e;
                if (d01Var2 != null && !d01Var2.L) {
                    d01Var2.s0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        an.h3(new k(editTextBoldCursor, b2));
                        return;
                    }
                    return;
                }
                if (dfVar == null || !dfVar.isShowing()) {
                    return;
                }
                dfVar.l(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    an.h3(new k(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                nl5 nl5Var = (nl5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        nl5Var.k1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                dp5 dp5Var = (dp5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    dp5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (dp5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(dp5Var.getParentActivity());
                        alertDialog$Builder3.a.X = oo6.M0(2131745586, null);
                        alertDialog$Builder3.a.V = oo6.M0(2131745584, null);
                        alertDialog$Builder3.g(oo6.M0(2131747396, null), null);
                        dp5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                dp5Var.e = false;
                dp5Var.a.f();
                return;
            case 22:
                b96 b96Var = (b96) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                n7d n7dVar = (n7d) this.e;
                e eVar = b96Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        b96Var.setOnDismissListener(new x86(b96Var, z22, (byte) 0));
                    } else {
                        dl.c0(b96Var.a, tL_error3, eVar, n7dVar, new Object[0]);
                    }
                }
                b96Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                hp7 hp7Var = (hp7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = hp7Var.b;
                tL_document.id = hp7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = hp7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                gk4.I(k5Var.a);
                File M = gk4.M(tL_document, null, true, true);
                if (!M.exists()) {
                    an.h3(new bt6((Object) k5Var, (Object) tL_document, (byte) 14));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    an.h3(new bt6(mediaController, M, b));
                    return;
                }
            case 24:
                c57 c57Var = (c57) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                c57Var.getMessagesController().q4(arrayList8, z24);
                c57Var.getMessagesController().j4(arrayList9, z24);
                return;
            case 25:
                c57 c57Var2 = (c57) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                dv6 dv6Var = (dv6) this.e;
                try {
                    c57Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = c57Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            lk4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = c57Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = c57Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) dv6Var.f(hh7.E0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            hh7.E5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                hh7 hh7Var2 = (hh7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, hh7Var2.i1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, hh7.E0(hh7Var2.k));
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
                    c57Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                c57 c57Var3 = (c57) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        c57Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        c57Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                c57 c57Var4 = (c57) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    c57Var4.v1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    c57Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                wp7 wp7Var = (wp7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                uzc uzcVar = (uzc) this.e;
                LongSparseIntArray longSparseIntArray = wp7Var.C0;
                if (tLObject8 != null) {
                    shc shcVar = (shc) tLObject8;
                    wp7Var.q4(shcVar.users, false);
                    wp7Var.j4(shcVar.chats, false);
                    wp7Var.getMessagesStorage().r1(shcVar.users, shcVar.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    wp7Var.D0 = Math.max(shcVar.count, shcVar.blocked.size());
                    wp7Var.E0 = shcVar.blocked.size() < uzcVar.limit;
                    int size3 = shcVar.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(hh7.F1(shcVar.blocked.get(i16).peer_id), 1);
                    }
                    wp7Var.B0 = false;
                    wp7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                wp7 wp7Var2 = (wp7) this.c;
                boolean z29 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    wp7Var2.getNotificationCenter().k(2, 64);
                }
                wp7Var2.G5(0, -updates.chat_id, arrayList11);
                wp7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ fi(ge2 ge2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = ge2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ fi(w51 w51Var, boolean z, TLRPC.Chat chat, bqd bqdVar) {
        this.a = (byte) 1;
        this.d = w51Var;
        this.b = z;
        this.c = chat;
        this.e = bqdVar;
    }

    public /* synthetic */ fi(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ fi(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ fi(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fi(String str, int i, d01 d01Var, bqd bqdVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = d01Var;
        this.e = bqdVar;
    }

    public /* synthetic */ fi(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
