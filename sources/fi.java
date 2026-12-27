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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fi(q57 q57Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = q57Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        krd krdVar;
        y5b y5bVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 25;
        byte b2 = 15;
        byte b3 = 3;
        int i2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r13 = null;
        String str = null;
        int i3 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && yg2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(qo6.M0(yg2.V(chat) ? 2131752355 : 2131751453, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(qo6.M0(2131748634, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(qo6.M0(2131748630, null));
                            return;
                        } else {
                            textView.setText(qo6.M0(2131748643, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                x51 x51Var = (x51) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                krd krdVar2 = (krd) this.e;
                q51 I = x51Var.I(R.raw.star_premium_2, z3 ? qo6.M0(2131753436, "BoostingGiveawayCreated") : qo6.M0(2131753547, "BoostingAwardsCreated"), an.S2(z3 ? qo6.M0(yg2.V(chat2) ? 2131753510 : 2131753509, null) : qo6.M0(yg2.V(chat2) ? 2131753512 : 2131753511, null), ord.pj, 0, new np0(chat2), krdVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                z91 z91Var = (z91) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = z91Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((qhe) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    z91Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                rx1 rx1Var = (rx1) this.c;
                mrd mrdVar = (mrd) this.d;
                nrd nrdVar = (nrd) this.e;
                boolean z5 = this.b;
                mrd i6 = nrdVar.i(false);
                int i7 = mrdVar.a;
                UndoView undoView = rx1Var.R3;
                ord.K1(nrdVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    ord.i0(nrdVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((rx1) this.c).f9((String) this.d, (vh7) this.e, this.b);
                return;
            case 6:
                bx1 bx1Var = (bx1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                vh7 vh7Var = (vh7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                rx1 rx1Var2 = bx1Var.a;
                qz6.u(null, null, 2131743843, new Object[]{rx1Var2.getMessagesController().E1(dm3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                hl n = hl.n(message.suggested_post.price);
                int f = n.a == il.b ? rx1Var2.getMessagesController().r4.g.f() : rx1Var2.getMessagesController().r4.d.f();
                if (z6) {
                    n = hl.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        qz6.u(null, null, 2131743840, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        qz6.u(null, null, 2131743839, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    qz6.u(null, null, 2131743841, new Object[]{n.g(), jk7.B0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    qz6.u(null, null, 2131743838, new Object[]{n.g(), jk7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) rx1Var2).currentAccount;
                qz6.u(null, null, 2131743842, new Object[]{Long.valueOf(kq7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                q51[] q51VarArr = new q51[1];
                n1 n1Var = new n1(q51VarArr, (byte) 13);
                df[] dfVarArr = new df[1];
                df s0 = dl.s0(rx1Var2, qo6.M0(2131743823, null), spannableStringBuilder, qo6.M0(message.suggested_post.schedule_date == 0 ? 2131747819 : 2131743822, null), false, new yn7((Object) bx1Var, (Object) message, (Object) dfVarArr, (Object) vh7Var, (Object) n1Var, (byte) 19));
                dfVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == il.a) {
                    i41 a = j41.a(rx1Var2.getParentActivity());
                    krdVar = ((e) rx1Var2).resourceProvider;
                    q51 G = new x51(a, krdVar).G(R.raw.info, 10, qo6.M0(2131743837, null));
                    G.j = 60000;
                    G.k(true);
                    q51VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                px1 px1Var = (px1) this.c;
                px1Var.t((b64) this.d, (TLRPC.WallPaper) this.e, this.b);
                px1Var.p(px1Var.h);
                ew1 ew1Var = px1Var.B.q1;
                if (ew1Var == null || (y5bVar = ew1Var.P) == null) {
                    return;
                }
                y5bVar.invalidate();
                return;
            case 8:
                y62 y62Var = (y62) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                y62Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b4 = 16;
                if (lowerCase.length() == 0) {
                    an.h3(new v02(y62Var, new ArrayList(), b4));
                    return;
                }
                String S0 = qo6.D0().S0(lowerCase, true, false);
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
                        s62 s62Var = (s62) arrayList3.get(i9);
                        File file = s62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = s62Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(s62Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                an.h3(new v02(y62Var, arrayList4, b4));
                return;
            case 9:
                qd2 qd2Var = (qd2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    qd2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = qd2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (qd2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(qd2Var.getParentActivity());
                        alertDialog$Builder2.a.X = qo6.M0(2131745586, null);
                        alertDialog$Builder2.a.V = qo6.M0(2131745584, null);
                        alertDialog$Builder2.g(qo6.M0(2131747396, null), null);
                        qd2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                ji6 ji6Var = qd2Var.K;
                if (ji6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qd2Var.p0;
                    ji6Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    qd2Var.K.c(qd2Var.p0, qd2Var.d0);
                    return;
                }
                return;
            case 10:
                he2 he2Var = (he2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                g96 g96Var = (g96) this.e;
                chat3.join_to_send = z9;
                kq7 messagesController = he2Var.y.d.getMessagesController();
                long j = chat3.id;
                pn7 pn7Var = new pn7(he2Var, z9, chat3, b2);
                ce2 ce2Var = new ce2(he2Var, g96Var, (byte) 2);
                messagesController.getClass();
                rzc rzcVar = new rzc();
                rzcVar.channel = messagesController.j1(j);
                rzcVar.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(rzcVar, new qi5(messagesController, pn7Var, ce2Var, b), 64);
                return;
            case 11:
                he2 he2Var2 = (he2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                f96 f96Var = (f96) this.e;
                chat4.join_request = z10;
                he2Var2.y.d.getMessagesController().x5(chat4.id, 0L, z10, false, false, new ge2(he2Var2, (byte) 0), new ce2(he2Var2, f96Var, (byte) 1));
                return;
            case 12:
                wg2 wg2Var = (wg2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                ggd ggdVar = (ggd) this.e;
                wg2Var.u = false;
                if (z11) {
                    wg2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    kq7.w1(wg2Var.C.a).q4(groupparticipants.users, false);
                    kq7.w1(wg2Var.C.a).j4(groupparticipants.chats, false);
                    wg2Var.n(groupparticipants.participants, z11, ggdVar.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                fj2 fj2Var = (fj2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                fj2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(fj2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                b03 b03Var = (b03) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) b03Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        b03Var.i0.remove(tL_contact);
                        b03Var.j0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    b03Var.d(false);
                }
                e38 notificationCenter = b03Var.getNotificationCenter();
                int i12 = kq7.A5;
                notificationCenter.k(2, 1);
                b03Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    e38.e().k(e38.Y4, 1, qo6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                yr3 yr3Var = (yr3) this.c;
                boolean z15 = this.b;
                mh5 mh5Var = (mh5) this.d;
                vr3 vr3Var = (vr3) this.e;
                if (z15) {
                    return;
                }
                yr3Var.c = vr3Var;
                mh5Var.setRightText(yr3Var.H(vr3Var));
                mh5Var.setRightTextMargin(6);
                yr3Var.M.clear();
                yr3Var.d = true;
                yr3Var.f();
                yr3Var.P();
                return;
            case 16:
                f34 f34Var = (f34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                h34 h34Var = f34Var.s;
                if (f34Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        y34 y34Var = h34Var.r;
                        ArrayList arrayList7 = h34Var.n;
                        int i13 = y34.B1;
                        at7.b0(y34Var.a).A1(str6, messages_botresults);
                        f34Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        f34Var.f();
                    }
                    h34Var.d.c(false);
                    f34Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                td4 td4Var = (td4) this.d;
                ex8 ex8Var = (ex8) this.e;
                a77 c = a77.c(context);
                if (c == null) {
                    rmf.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    ff3 ff3Var = td4Var.s;
                    ff3Var.getClass();
                    ff3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (ex8Var) {
                    dx8 dx8Var = ex8Var.b;
                    dx8Var.getClass();
                    dx8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                d01 d01Var = (d01) this.d;
                krd krdVar3 = (krd) this.e;
                an.g(str7);
                uz0 uz0Var = d01Var.c;
                if (z18) {
                    new x51(uz0Var, krdVar3).i(qo6.M0(2131746860, null)).j();
                    return;
                } else {
                    new x51(uz0Var, krdVar3).k(false).j();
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
                        an.h3(new k(editTextBoldCursor, b3));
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
                pl5 pl5Var = (pl5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        pl5Var.k1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                fp5 fp5Var = (fp5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    fp5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (fp5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(fp5Var.getParentActivity());
                        alertDialog$Builder3.a.X = qo6.M0(2131745586, null);
                        alertDialog$Builder3.a.V = qo6.M0(2131745584, null);
                        alertDialog$Builder3.g(qo6.M0(2131747396, null), null);
                        fp5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                fp5Var.e = false;
                fp5Var.a.f();
                return;
            case 22:
                d96 d96Var = (d96) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                x8d x8dVar = (x8d) this.e;
                e eVar = d96Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        d96Var.setOnDismissListener(new z86(d96Var, z22, (byte) 0));
                    } else {
                        dl.c0(d96Var.a, tL_error3, eVar, x8dVar, new Object[0]);
                    }
                }
                d96Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                vp7 vp7Var = (vp7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = vp7Var.b;
                tL_document.id = vp7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = vp7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                hk4.I(k5Var.a);
                File M = hk4.M(tL_document, null, true, true);
                if (!M.exists()) {
                    an.h3(new dt6(k5Var, tL_document, b2));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    an.h3(new dt6((Object) mediaController, (Object) M, (byte) 14));
                    return;
                }
            case 24:
                q57 q57Var = (q57) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                q57Var.getMessagesController().q4(arrayList8, z24);
                q57Var.getMessagesController().j4(arrayList9, z24);
                return;
            case 25:
                q57 q57Var2 = (q57) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                fv6 fv6Var = (fv6) this.e;
                try {
                    q57Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = q57Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            mk4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = q57Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = q57Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) fv6Var.f(vh7.E0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            vh7.E5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                vh7 vh7Var2 = (vh7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, vh7Var2.i1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, vh7.E0(vh7Var2.k));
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
                    q57Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                q57 q57Var3 = (q57) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        q57Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        q57Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                q57 q57Var4 = (q57) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    q57Var4.v1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    q57Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                kq7 kq7Var = (kq7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                c1d c1dVar = (c1d) this.e;
                LongSparseIntArray longSparseIntArray = kq7Var.C0;
                if (tLObject8 != null) {
                    ajc ajcVar = (ajc) tLObject8;
                    kq7Var.q4(ajcVar.users, false);
                    kq7Var.j4(ajcVar.chats, false);
                    kq7Var.getMessagesStorage().r1(ajcVar.users, ajcVar.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    kq7Var.D0 = Math.max(ajcVar.count, ajcVar.blocked.size());
                    kq7Var.E0 = ajcVar.blocked.size() < c1dVar.limit;
                    int size3 = ajcVar.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(vh7.F1(ajcVar.blocked.get(i16).peer_id), 1);
                    }
                    kq7Var.B0 = false;
                    kq7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                kq7 kq7Var2 = (kq7) this.c;
                boolean z29 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    kq7Var2.getNotificationCenter().k(2, 64);
                }
                kq7Var2.G5(0, -updates.chat_id, arrayList11);
                kq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ fi(he2 he2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = he2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ fi(x51 x51Var, boolean z, TLRPC.Chat chat, krd krdVar) {
        this.a = (byte) 1;
        this.d = x51Var;
        this.b = z;
        this.c = chat;
        this.e = krdVar;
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
    public /* synthetic */ fi(String str, int i, d01 d01Var, krd krdVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = d01Var;
        this.e = krdVar;
    }

    public /* synthetic */ fi(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
