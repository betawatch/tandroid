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
import org.telegram.tlgen.TLMethod_channels_toggleJoinToSend;
import org.telegram.tlgen.TLMethod_contacts_getBlocked;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gi(i57 i57Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = i57Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        z6c z6cVar;
        g5b g5bVar;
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
                if (z2 && fh2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(uo6.M0(fh2.V(chat) ? 2131752355 : 2131751453, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(uo6.M0(2131748634, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(uo6.M0(2131748630, null));
                            return;
                        } else {
                            textView.setText(uo6.M0(2131748643, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                b61 b61Var = (b61) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                z6c z6cVar2 = (z6c) this.e;
                u51 I = b61Var.I(R.raw.star_premium_2, z3 ? uo6.M0(2131753436, "BoostingGiveawayCreated") : uo6.M0(2131753547, "BoostingAwardsCreated"), cn.R2(z3 ? uo6.M0(fh2.V(chat2) ? 2131753510 : 2131753509, null) : uo6.M0(fh2.V(chat2) ? 2131753512 : 2131753511, null), d7c.pj, 0, new qp0(chat2), z6cVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                da1 da1Var = (da1) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = da1Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((cxc) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    da1Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                wx1 wx1Var = (wx1) this.c;
                b7c b7cVar = (b7c) this.d;
                c7c c7cVar = (c7c) this.e;
                boolean z5 = this.b;
                b7c i6 = c7cVar.i(false);
                int i7 = b7cVar.a;
                UndoView undoView = wx1Var.R3;
                d7c.K1(c7cVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    d7c.i0(c7cVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((wx1) this.c).c9((String) this.d, (qh7) this.e, this.b);
                return;
            case 6:
                gx1 gx1Var = (gx1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                qh7 qh7Var = (qh7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                wx1 wx1Var2 = gx1Var.a;
                jz6.u(null, null, 2131743843, new Object[]{wx1Var2.getMessagesController().E1(im3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                jl n = jl.n(message.suggested_post.price);
                int f = n.a == kl.b ? wx1Var2.getMessagesController().r4.g.f() : wx1Var2.getMessagesController().r4.d.f();
                if (z6) {
                    n = jl.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        jz6.u(null, null, 2131743840, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        jz6.u(null, null, 2131743839, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    jz6.u(null, null, 2131743841, new Object[]{n.g(), ek7.B0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    jz6.u(null, null, 2131743838, new Object[]{n.g(), ek7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) wx1Var2).currentAccount;
                jz6.u(null, null, 2131743842, new Object[]{Long.valueOf(cq7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                u51[] u51VarArr = new u51[1];
                n1 n1Var = new n1(u51VarArr, b);
                ef[] efVarArr = new ef[1];
                ef s0 = el.s0(wx1Var2, uo6.M0(2131743823, null), spannableStringBuilder, uo6.M0(message.suggested_post.schedule_date == 0 ? 2131747819 : 2131743822, null), false, new rn7((Object) gx1Var, (Object) message, (Object) efVarArr, (Object) qh7Var, (Object) n1Var, (byte) 19));
                efVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == kl.a) {
                    m41 a = n41.a(wx1Var2.getParentActivity());
                    z6cVar = ((e) wx1Var2).resourceProvider;
                    u51 G = new b61(a, z6cVar).G(R.raw.info, 10, uo6.M0(2131743837, null));
                    G.j = 60000;
                    G.k(true);
                    u51VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                ux1 ux1Var = (ux1) this.c;
                ux1Var.t((f64) this.d, (TLRPC.WallPaper) this.e, this.b);
                ux1Var.p(ux1Var.h);
                jw1 jw1Var = ux1Var.B.q1;
                if (jw1Var == null || (g5bVar = jw1Var.P) == null) {
                    return;
                }
                g5bVar.invalidate();
                return;
            case 8:
                d72 d72Var = (d72) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                d72Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    cn.g3(new a12(d72Var, new ArrayList(), b3));
                    return;
                }
                String S0 = uo6.D0().S0(lowerCase, true, false);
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
                        x62 x62Var = (x62) arrayList3.get(i9);
                        File file = x62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = x62Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(x62Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                cn.g3(new a12(d72Var, arrayList4, b3));
                return;
            case 9:
                xd2 xd2Var = (xd2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    xd2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = xd2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (xd2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xd2Var.getParentActivity());
                        alertDialog$Builder2.a.X = uo6.M0(2131745586, null);
                        alertDialog$Builder2.a.V = uo6.M0(2131745584, null);
                        alertDialog$Builder2.g(uo6.M0(2131747396, null), null);
                        xd2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                ni6 ni6Var = xd2Var.K;
                if (ni6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xd2Var.p0;
                    ni6Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    xd2Var.K.c(xd2Var.p0, xd2Var.d0);
                    return;
                }
                return;
            case 10:
                oe2 oe2Var = (oe2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                l96 l96Var = (l96) this.e;
                chat3.join_to_send = z9;
                cq7 messagesController = oe2Var.y.d.getMessagesController();
                long j = chat3.id;
                jn7 jn7Var = new jn7((Object) oe2Var, z9, (Object) chat3, (byte) 15);
                je2 je2Var = new je2(oe2Var, l96Var, (byte) 2);
                messagesController.getClass();
                TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                tLMethod_channels_toggleJoinToSend.channel = messagesController.j1(j);
                tLMethod_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new vi5(messagesController, jn7Var, je2Var, (byte) 22), 64);
                return;
            case 11:
                oe2 oe2Var2 = (oe2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                k96 k96Var = (k96) this.e;
                chat4.join_request = z10;
                oe2Var2.y.d.getMessagesController().w5(chat4.id, 0L, z10, false, false, new ne2(oe2Var2, (byte) 0), new je2(oe2Var2, k96Var, (byte) 1));
                return;
            case 12:
                dh2 dh2Var = (dh2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = (TLMethod_phone_getGroupParticipants) this.e;
                dh2Var.u = false;
                if (z11) {
                    dh2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    cq7.w1(dh2Var.C.a).p4(groupparticipants.users, false);
                    cq7.w1(dh2Var.C.a).i4(groupparticipants.chats, false);
                    dh2Var.n(groupparticipants.participants, z11, tLMethod_phone_getGroupParticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                mj2 mj2Var = (mj2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                mj2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(mj2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                h03 h03Var = (h03) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) h03Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        h03Var.i0.remove(tL_contact);
                        h03Var.j0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    h03Var.d(false);
                }
                v28 notificationCenter = h03Var.getNotificationCenter();
                int i12 = cq7.A5;
                notificationCenter.k(2, 1);
                h03Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    v28.e().k(v28.Y4, 1, uo6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                cs3 cs3Var = (cs3) this.c;
                boolean z15 = this.b;
                rh5 rh5Var = (rh5) this.d;
                zr3 zr3Var = (zr3) this.e;
                if (z15) {
                    return;
                }
                cs3Var.c = zr3Var;
                rh5Var.setRightText(cs3Var.H(zr3Var));
                rh5Var.setRightTextMargin(6);
                cs3Var.M.clear();
                cs3Var.d = true;
                cs3Var.f();
                cs3Var.P();
                return;
            case 16:
                i34 i34Var = (i34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                k34 k34Var = i34Var.s;
                if (i34Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        b44 b44Var = k34Var.r;
                        ArrayList arrayList7 = k34Var.n;
                        int i13 = b44.B1;
                        qs7.a0(b44Var.a).z1(str6, messages_botresults);
                        i34Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        i34Var.f();
                    }
                    k34Var.d.c(false);
                    i34Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                yd4 yd4Var = (yd4) this.d;
                jw8 jw8Var = (jw8) this.e;
                s67 c = s67.c(context);
                if (c == null) {
                    b2e.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    lf3 lf3Var = yd4Var.s;
                    lf3Var.getClass();
                    lf3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (jw8Var) {
                    iw8 iw8Var = jw8Var.b;
                    iw8Var.getClass();
                    iw8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                h01 h01Var = (h01) this.d;
                z6c z6cVar3 = (z6c) this.e;
                cn.g(str7);
                yz0 yz0Var = h01Var.c;
                if (z18) {
                    new b61(yz0Var, z6cVar3).i(uo6.M0(2131746860, null)).j();
                    return;
                } else {
                    new b61(yz0Var, z6cVar3).k(false).j();
                    return;
                }
            case 19:
                h01 h01Var2 = (h01) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                ef efVar = (ef) this.e;
                if (h01Var2 != null && !h01Var2.L) {
                    h01Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        cn.g3(new k(editTextBoldCursor, b2));
                        return;
                    }
                    return;
                }
                if (efVar == null || !efVar.isShowing()) {
                    return;
                }
                efVar.l(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    cn.g3(new k(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                ul5 ul5Var = (ul5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        ul5Var.k1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                kp5 kp5Var = (kp5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    kp5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (kp5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(kp5Var.getParentActivity());
                        alertDialog$Builder3.a.X = uo6.M0(2131745586, null);
                        alertDialog$Builder3.a.V = uo6.M0(2131745584, null);
                        alertDialog$Builder3.g(uo6.M0(2131747396, null), null);
                        kp5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                kp5Var.e = false;
                kp5Var.a.f();
                return;
            case 22:
                i96 i96Var = (i96) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = i96Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        i96Var.setOnDismissListener(new e96(i96Var, z22, (byte) 0));
                    } else {
                        el.c0(i96Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                    }
                }
                i96Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                np7 np7Var = (np7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = np7Var.b;
                tL_document.id = np7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = np7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                mk4.I(k5Var.a);
                File M = mk4.M(tL_document, null, true, true);
                if (!M.exists()) {
                    cn.g3(new ht6((Object) k5Var, (Object) tL_document, (byte) 14));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    cn.g3(new ht6(mediaController, M, b));
                    return;
                }
            case 24:
                i57 i57Var = (i57) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                i57Var.getMessagesController().p4(arrayList8, z24);
                i57Var.getMessagesController().i4(arrayList9, z24);
                return;
            case 25:
                i57 i57Var2 = (i57) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                jv6 jv6Var = (jv6) this.e;
                try {
                    i57Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = i57Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            rk4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = i57Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = i57Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) jv6Var.f(qh7.E0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            qh7.E5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                qh7 qh7Var2 = (qh7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, qh7Var2.i1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, qh7.E0(qh7Var2.k));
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
                    i57Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                i57 i57Var3 = (i57) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        i57Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        i57Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                i57 i57Var4 = (i57) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    i57Var4.v1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    i57Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                cq7 cq7Var = (cq7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = (TLMethod_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = cq7Var.C0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    cq7Var.p4(contacts_blocked.users, false);
                    cq7Var.i4(contacts_blocked.chats, false);
                    cq7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    cq7Var.D0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    cq7Var.E0 = contacts_blocked.blocked.size() < tLMethod_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(qh7.F1(contacts_blocked.blocked.get(i16).peer_id), 1);
                    }
                    cq7Var.B0 = false;
                    cq7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                cq7 cq7Var2 = (cq7) this.c;
                boolean z29 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    cq7Var2.getNotificationCenter().k(2, 64);
                }
                cq7Var2.F5(0, -updates.chat_id, arrayList11);
                cq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ gi(oe2 oe2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = oe2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ gi(b61 b61Var, boolean z, TLRPC.Chat chat, z6c z6cVar) {
        this.a = (byte) 1;
        this.d = b61Var;
        this.b = z;
        this.c = chat;
        this.e = z6cVar;
    }

    public /* synthetic */ gi(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ gi(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ gi(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gi(String str, int i, h01 h01Var, z6c z6cVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = h01Var;
        this.e = z6cVar;
    }

    public /* synthetic */ gi(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
