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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gi(x57 x57Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = x57Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        h8c h8cVar;
        f6b f6bVar;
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
                if (z2 && hh2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(xo6.M0(hh2.V(chat) ? 2131752355 : 2131751453, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(xo6.M0(2131748631, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(xo6.M0(2131748627, null));
                            return;
                        } else {
                            textView.setText(xo6.M0(2131748640, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                d61 d61Var = (d61) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                h8c h8cVar2 = (h8c) this.e;
                w51 I = d61Var.I(R.raw.star_premium_2, z3 ? xo6.M0(2131753436, "BoostingGiveawayCreated") : xo6.M0(2131753547, "BoostingAwardsCreated"), cn.R2(z3 ? xo6.M0(hh2.V(chat2) ? 2131753510 : 2131753509, null) : xo6.M0(hh2.V(chat2) ? 2131753512 : 2131753511, null), l8c.pj, 0, new rp0(chat2), h8cVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                fa1 fa1Var = (fa1) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = fa1Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((kyc) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    fa1Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                yx1 yx1Var = (yx1) this.c;
                j8c j8cVar = (j8c) this.d;
                k8c k8cVar = (k8c) this.e;
                boolean z5 = this.b;
                j8c i6 = k8cVar.i(false);
                int i7 = j8cVar.a;
                UndoView undoView = yx1Var.R3;
                l8c.K1(k8cVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    l8c.i0(k8cVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((yx1) this.c).b9((String) this.d, (fi7) this.e, this.b);
                return;
            case 6:
                ix1 ix1Var = (ix1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                fi7 fi7Var = (fi7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                yx1 yx1Var2 = ix1Var.a;
                yz6.t(null, null, 2131743840, new Object[]{yx1Var2.getMessagesController().D1(km3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                jl n = jl.n(message.suggested_post.price);
                int f = n.a == kl.b ? yx1Var2.getMessagesController().r4.g.f() : yx1Var2.getMessagesController().r4.d.f();
                if (z6) {
                    n = jl.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        yz6.t(null, null, 2131743837, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        yz6.t(null, null, 2131743836, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    yz6.t(null, null, 2131743838, new Object[]{n.g(), tk7.B0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    yz6.t(null, null, 2131743835, new Object[]{n.g(), tk7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) yx1Var2).currentAccount;
                yz6.t(null, null, 2131743839, new Object[]{Long.valueOf(pq7.v1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                w51[] w51VarArr = new w51[1];
                n1 n1Var = new n1(w51VarArr, (byte) 13);
                ef[] efVarArr = new ef[1];
                ef s0 = el.s0(yx1Var2, xo6.M0(2131743820, null), spannableStringBuilder, xo6.M0(message.suggested_post.schedule_date == 0 ? 2131747816 : 2131743819, null), false, new fo7((Object) ix1Var, (Object) message, (Object) efVarArr, (Object) fi7Var, (Object) n1Var, (byte) 19));
                efVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == kl.a) {
                    o41 a = p41.a(yx1Var2.getParentActivity());
                    h8cVar = ((e) yx1Var2).resourceProvider;
                    w51 G = new d61(a, h8cVar).G(R.raw.info, 10, xo6.M0(2131743834, null));
                    G.j = 60000;
                    G.k(true);
                    w51VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                wx1 wx1Var = (wx1) this.c;
                wx1Var.t((h64) this.d, (TLRPC.WallPaper) this.e, this.b);
                wx1Var.p(wx1Var.h);
                lw1 lw1Var = wx1Var.B.q1;
                if (lw1Var == null || (f6bVar = lw1Var.P) == null) {
                    return;
                }
                f6bVar.invalidate();
                return;
            case 8:
                f72 f72Var = (f72) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                f72Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b4 = 16;
                if (lowerCase.length() == 0) {
                    cn.g3(new c12(f72Var, new ArrayList(), b4));
                    return;
                }
                String S0 = xo6.D0().S0(lowerCase, true, false);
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
                        z62 z62Var = (z62) arrayList3.get(i9);
                        File file = z62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = z62Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(z62Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                cn.g3(new c12(f72Var, arrayList4, b4));
                return;
            case 9:
                yd2 yd2Var = (yd2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    yd2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = yd2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (yd2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yd2Var.getParentActivity());
                        alertDialog$Builder2.a.X = xo6.M0(2131745583, null);
                        alertDialog$Builder2.a.V = xo6.M0(2131745581, null);
                        alertDialog$Builder2.g(xo6.M0(2131747393, null), null);
                        yd2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                pi6 pi6Var = yd2Var.K;
                if (pi6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = yd2Var.p0;
                    pi6Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    yd2Var.K.c(yd2Var.p0, yd2Var.d0);
                    return;
                }
                return;
            case 10:
                pe2 pe2Var = (pe2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                o96 o96Var = (o96) this.e;
                chat3.join_to_send = z9;
                pq7 messagesController = pe2Var.y.d.getMessagesController();
                long j = chat3.id;
                xn7 xn7Var = new xn7(pe2Var, z9, chat3, b2);
                ke2 ke2Var = new ke2(pe2Var, o96Var, (byte) 2);
                messagesController.getClass();
                TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                tLMethod_channels_toggleJoinToSend.channel = messagesController.i1(j);
                tLMethod_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new zi5(messagesController, xn7Var, ke2Var, b), 64);
                return;
            case 11:
                pe2 pe2Var2 = (pe2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                n96 n96Var = (n96) this.e;
                chat4.join_request = z10;
                pe2Var2.y.d.getMessagesController().v5(chat4.id, 0L, z10, false, false, new oe2(pe2Var2, (byte) 0), new ke2(pe2Var2, n96Var, (byte) 1));
                return;
            case 12:
                fh2 fh2Var = (fh2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = (TLMethod_phone_getGroupParticipants) this.e;
                fh2Var.u = false;
                if (z11) {
                    fh2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    pq7.v1(fh2Var.C.a).o4(groupparticipants.users, false);
                    pq7.v1(fh2Var.C.a).h4(groupparticipants.chats, false);
                    fh2Var.n(groupparticipants.participants, z11, tLMethod_phone_getGroupParticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                oj2 oj2Var = (oj2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                oj2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(oj2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                j03 j03Var = (j03) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) j03Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        j03Var.i0.remove(tL_contact);
                        j03Var.j0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    j03Var.d(false);
                }
                j38 notificationCenter = j03Var.getNotificationCenter();
                int i12 = pq7.A5;
                notificationCenter.k(2, 1);
                j03Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    j38.e().k(j38.Y4, 1, xo6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                es3 es3Var = (es3) this.c;
                boolean z15 = this.b;
                vh5 vh5Var = (vh5) this.d;
                bs3 bs3Var = (bs3) this.e;
                if (z15) {
                    return;
                }
                es3Var.c = bs3Var;
                vh5Var.setRightText(es3Var.H(bs3Var));
                vh5Var.setRightTextMargin(6);
                es3Var.M.clear();
                es3Var.d = true;
                es3Var.f();
                es3Var.P();
                return;
            case 16:
                k34 k34Var = (k34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                m34 m34Var = k34Var.s;
                if (k34Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        d44 d44Var = m34Var.r;
                        ArrayList arrayList7 = m34Var.n;
                        int i13 = d44.B1;
                        et7.a0(d44Var.a).z1(str6, messages_botresults);
                        k34Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        k34Var.f();
                    }
                    m34Var.d.c(false);
                    k34Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                ae4 ae4Var = (ae4) this.d;
                jx8 jx8Var = (jx8) this.e;
                h77 c = h77.c(context);
                if (c == null) {
                    j3e.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    nf3 nf3Var = ae4Var.s;
                    nf3Var.getClass();
                    nf3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (jx8Var) {
                    ix8 ix8Var = jx8Var.b;
                    ix8Var.getClass();
                    ix8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                i01 i01Var = (i01) this.d;
                h8c h8cVar3 = (h8c) this.e;
                cn.g(str7);
                zz0 zz0Var = i01Var.c;
                if (z18) {
                    new d61(zz0Var, h8cVar3).i(xo6.M0(2131746857, null)).j();
                    return;
                } else {
                    new d61(zz0Var, h8cVar3).k(false).j();
                    return;
                }
            case 19:
                i01 i01Var2 = (i01) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                ef efVar = (ef) this.e;
                if (i01Var2 != null && !i01Var2.L) {
                    i01Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        cn.g3(new k(editTextBoldCursor, b3));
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
                yl5 yl5Var = (yl5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        yl5Var.k1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                op5 op5Var = (op5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    op5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (op5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(op5Var.getParentActivity());
                        alertDialog$Builder3.a.X = xo6.M0(2131745583, null);
                        alertDialog$Builder3.a.V = xo6.M0(2131745581, null);
                        alertDialog$Builder3.g(xo6.M0(2131747393, null), null);
                        op5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                op5Var.e = false;
                op5Var.a.f();
                return;
            case 22:
                l96 l96Var = (l96) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = l96Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        l96Var.setOnDismissListener(new h96(l96Var, z22, (byte) 0));
                    } else {
                        el.c0(l96Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                    }
                }
                l96Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                aq7 aq7Var = (aq7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = aq7Var.b;
                tL_document.id = aq7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = aq7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                ok4.I(k5Var.a);
                File M = ok4.M(tL_document, null, true, true);
                if (!M.exists()) {
                    cn.g3(new kt6(k5Var, tL_document, b2));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    cn.g3(new kt6((Object) mediaController, (Object) M, (byte) 14));
                    return;
                }
            case 24:
                x57 x57Var = (x57) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                x57Var.getMessagesController().o4(arrayList8, z24);
                x57Var.getMessagesController().h4(arrayList9, z24);
                return;
            case 25:
                x57 x57Var2 = (x57) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                mv6 mv6Var = (mv6) this.e;
                try {
                    x57Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = x57Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            tk4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = x57Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = x57Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) mv6Var.f(fi7.E0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            fi7.E5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                fi7 fi7Var2 = (fi7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, fi7Var2.i1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, fi7.E0(fi7Var2.k));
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
                    x57Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                x57 x57Var3 = (x57) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        x57Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        x57Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                x57 x57Var4 = (x57) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    x57Var4.v1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    x57Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                pq7 pq7Var = (pq7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = (TLMethod_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = pq7Var.C0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    pq7Var.o4(contacts_blocked.users, false);
                    pq7Var.h4(contacts_blocked.chats, false);
                    pq7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    pq7Var.D0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    pq7Var.E0 = contacts_blocked.blocked.size() < tLMethod_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(fi7.F1(contacts_blocked.blocked.get(i16).peer_id), 1);
                    }
                    pq7Var.B0 = false;
                    pq7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                pq7 pq7Var2 = (pq7) this.c;
                boolean z29 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    pq7Var2.getNotificationCenter().k(2, 64);
                }
                pq7Var2.E5(0, -updates.chat_id, arrayList11);
                pq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ gi(pe2 pe2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = pe2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ gi(d61 d61Var, boolean z, TLRPC.Chat chat, h8c h8cVar) {
        this.a = (byte) 1;
        this.d = d61Var;
        this.b = z;
        this.c = chat;
        this.e = h8cVar;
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
    public /* synthetic */ gi(String str, int i, i01 i01Var, h8c h8cVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = i01Var;
        this.e = h8cVar;
    }

    public /* synthetic */ gi(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
