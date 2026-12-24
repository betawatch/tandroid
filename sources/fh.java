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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fh(uz6 uz6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = uz6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        k0c k0cVar;
        lya lyaVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 25;
        byte b2 = 6;
        byte b3 = 14;
        byte b4 = 3;
        int i2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r14 = null;
        String str = null;
        int i3 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && bf2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(wi6.M0(bf2.V(chat) ? 2131752387 : 2131751486, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(wi6.M0(2131748664, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(wi6.M0(2131748660, null));
                            return;
                        } else {
                            textView.setText(wi6.M0(2131748673, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                j41 j41Var = (j41) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                k0c k0cVar2 = (k0c) this.e;
                b41 I = j41Var.I(R.raw.star_premium_2, z3 ? wi6.M0(2131753468, "BoostingGiveawayCreated") : wi6.M0(2131753579, "BoostingAwardsCreated"), bm.R2(z3 ? wi6.M0(bf2.V(chat2) ? 2131753542 : 2131753541, null) : wi6.M0(bf2.V(chat2) ? 2131753544 : 2131753543, null), p0c.pj, 0, new zn0(chat2), k0cVar2));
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
                    ((cqc) obj2).a(obj);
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
                zv1 zv1Var = (zv1) this.c;
                n0c n0cVar = (n0c) this.d;
                o0c o0cVar = (o0c) this.e;
                boolean z5 = this.b;
                n0c i6 = o0cVar.i(false);
                int i7 = n0cVar.a;
                UndoView undoView = zv1Var.O3;
                p0c.J1(o0cVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    p0c.i0(o0cVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((zv1) this.c).T8((String) this.d, (fc7) this.e, this.b);
                return;
            case 6:
                jv1 jv1Var = (jv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                fc7 fc7Var = (fc7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                zv1 zv1Var2 = jv1Var.a;
                j47.s(null, null, 2131743871, new Object[]{zv1Var2.getMessagesController().C1(qi3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                ik n = ik.n(message.suggested_post.price);
                int f = n.a == jk.b ? zv1Var2.getMessagesController().n4.g.f() : zv1Var2.getMessagesController().n4.d.f();
                if (z6) {
                    n = ik.j((n.b / 1000) * f, n.a);
                }
                ik ikVar = n;
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        j47.s(null, null, 2131743868, new Object[]{ikVar.g(), fc.K0(f)}, spannableStringBuilder);
                    } else {
                        j47.s(null, null, 2131743867, new Object[]{ikVar.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    j47.s(null, null, 2131743869, new Object[]{ikVar.g(), se7.B0(message.suggested_post.schedule_date), fc.K0(f)}, spannableStringBuilder);
                } else {
                    j47.s(null, null, 2131743866, new Object[]{ikVar.g(), se7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) zv1Var2).currentAccount;
                j47.s(null, null, 2131743870, new Object[]{Long.valueOf(pk7.u1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                b41[] b41VarArr = new b41[1];
                o1 o1Var = new o1(b41VarArr, (byte) 13);
                de[] deVarArr = new de[1];
                de s0 = dk.s0(zv1Var2, wi6.M0(2131743851, null), spannableStringBuilder, wi6.M0(message.suggested_post.schedule_date == 0 ? 2131747847 : 2131743850, null), false, new di7((Object) jv1Var, (Object) message, (Object) deVarArr, (Object) fc7Var, (Object) o1Var, (byte) 19));
                deVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && ikVar.a == jk.a) {
                    t21 a = u21.a(zv1Var2.getParentActivity());
                    k0cVar = ((e) zv1Var2).resourceProvider;
                    b41 G = new j41(a, k0cVar).G(R.raw.info, 10, wi6.M0(2131743865, null));
                    G.j = 60000;
                    G.k(true);
                    b41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                xv1 xv1Var = (xv1) this.c;
                xv1Var.r((e24) this.d, (TLRPC.WallPaper) this.e, this.b);
                xv1Var.o(xv1Var.h);
                nu1 nu1Var = xv1Var.z.n1;
                if (nu1Var == null || (lyaVar = nu1Var.M) == null) {
                    return;
                }
                lyaVar.invalidate();
                return;
            case 8:
                a52 a52Var = (a52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                a52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.g3(new dz1(a52Var, new ArrayList(), b3));
                    return;
                }
                String S0 = wi6.D0().S0(lowerCase, true, false);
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
                        u42 u42Var = (u42) arrayList3.get(i9);
                        File file = u42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = u42Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(u42Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                bm.g3(new dz1(a52Var, arrayList4, b3));
                return;
            case 9:
                tb2 tb2Var = (tb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    tb2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = tb2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (tb2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tb2Var.getParentActivity());
                        alertDialog$Builder2.a.U = wi6.M0(2131745614, null);
                        alertDialog$Builder2.a.S = wi6.M0(2131745612, null);
                        alertDialog$Builder2.g(wi6.M0(2131747424, null), null);
                        tb2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                oc6 oc6Var = tb2Var.H;
                if (oc6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tb2Var.m0;
                    oc6Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    tb2Var.H.c(tb2Var.m0, tb2Var.a0);
                    return;
                }
                return;
            case 10:
                kc2 kc2Var = (kc2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                m36 m36Var = (m36) this.e;
                chat3.join_to_send = z9;
                pk7 messagesController = kc2Var.y.d.getMessagesController();
                long j = chat3.id;
                vh7 vh7Var = new vh7(kc2Var, z9, chat3, b3);
                jc2 jc2Var = new jc2(kc2Var, m36Var, (byte) 0);
                messagesController.getClass();
                TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                tLMethod_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tLMethod_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new jd5(messagesController, vh7Var, jc2Var, b), 64);
                return;
            case 11:
                kc2 kc2Var2 = (kc2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                l36 l36Var = (l36) this.e;
                chat4.join_request = z10;
                kc2Var2.y.d.getMessagesController().t5(chat4.id, 0L, z10, false, false, new ic2(kc2Var2, (byte) 0), new dz1(kc2Var2, l36Var, (byte) 29));
                return;
            case 12:
                ze2 ze2Var = (ze2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = (TLMethod_phone_getGroupParticipants) this.e;
                ze2Var.u = false;
                if (z11) {
                    ze2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    pk7.u1(ze2Var.C.a).m4(groupparticipants.users, false);
                    pk7.u1(ze2Var.C.a).f4(groupparticipants.chats, false);
                    ze2Var.n(groupparticipants.participants, z11, tLMethod_phone_getGroupParticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                hh2 hh2Var = (hh2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                hh2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(hh2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                yx2 yx2Var = (yx2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) yx2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        yx2Var.f0.remove(tL_contact);
                        yx2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    yx2Var.d(false);
                }
                xw7 notificationCenter = yx2Var.getNotificationCenter();
                int i12 = pk7.w5;
                notificationCenter.k(2, 1);
                yx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    xw7.e().k(xw7.X4, 1, wi6.a0("DeletedFromYourContacts", null, 2131751422, str5));
                    return;
                }
                return;
            case 15:
                mo3 mo3Var = (mo3) this.c;
                boolean z15 = this.b;
                ec5 ec5Var = (ec5) this.d;
                jo3 jo3Var = (jo3) this.e;
                if (z15) {
                    return;
                }
                mo3Var.c = jo3Var;
                ec5Var.setRightText(mo3Var.H(jo3Var));
                ec5Var.setRightTextMargin(6);
                mo3Var.J.clear();
                mo3Var.d = true;
                mo3Var.f();
                mo3Var.P();
                return;
            case 16:
                hz3 hz3Var = (hz3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                jz3 jz3Var = hz3Var.s;
                if (hz3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        b04 b04Var = jz3Var.r;
                        ArrayList arrayList7 = jz3Var.n;
                        int i13 = b04.y1;
                        en7.a0(b04Var.a).z1(str6, messages_botresults);
                        hz3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        hz3Var.f();
                    }
                    jz3Var.d.c(false);
                    hz3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                o94 o94Var = (o94) this.d;
                vq8 vq8Var = (vq8) this.e;
                f17 c = f17.c(context);
                if (c == null) {
                    rtd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    uc3 uc3Var = o94Var.s;
                    uc3Var.getClass();
                    uc3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (vq8Var) {
                    uq8 uq8Var = vq8Var.b;
                    uq8Var.getClass();
                    uq8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                ry0 ry0Var = (ry0) this.d;
                k0c k0cVar3 = (k0c) this.e;
                bm.g(str7);
                iy0 iy0Var = ry0Var.c;
                if (z18) {
                    new j41(iy0Var, k0cVar3).i(wi6.M0(2131746888, null)).j();
                    return;
                } else {
                    new j41(iy0Var, k0cVar3).k(false).j();
                    return;
                }
            case 19:
                ry0 ry0Var2 = (ry0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                de deVar = (de) this.e;
                if (ry0Var2 != null && !ry0Var2.I) {
                    ry0Var2.s0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        bm.g3(new l(editTextBoldCursor, b4));
                        return;
                    }
                    return;
                }
                if (deVar == null || !deVar.isShowing()) {
                    return;
                }
                deVar.l(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    bm.g3(new l(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                jg5 jg5Var = (jg5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        jg5Var.k1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                zj5 zj5Var = (zj5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    zj5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (zj5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(zj5Var.getParentActivity());
                        alertDialog$Builder3.a.U = wi6.M0(2131745614, null);
                        alertDialog$Builder3.a.S = wi6.M0(2131745612, null);
                        alertDialog$Builder3.g(wi6.M0(2131747424, null), null);
                        zj5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                zj5Var.e = false;
                zj5Var.a.f();
                return;
            case 22:
                j36 j36Var = (j36) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = j36Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        j36Var.setOnDismissListener(new f36(j36Var, z22, (byte) 0));
                    } else {
                        dk.c0(j36Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                    }
                }
                j36Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                ak7 ak7Var = (ak7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = ak7Var.b;
                tL_document.id = ak7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = ak7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                uf4.I(k5Var.a);
                File M = uf4.M(tL_document, null, true, true);
                if (!M.exists()) {
                    bm.g3(new xo6((Object) k5Var, (Object) tL_document, (byte) 7));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    bm.g3(new xo6(mediaController, M, b2));
                    return;
                }
            case 24:
                uz6 uz6Var = (uz6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                uz6Var.getMessagesController().m4(arrayList8, z24);
                uz6Var.getMessagesController().f4(arrayList9, z24);
                return;
            case 25:
                uz6 uz6Var2 = (uz6) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                kp6 kp6Var = (kp6) this.e;
                try {
                    uz6Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = uz6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            zf4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = uz6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = uz6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) kp6Var.f(fc7.E0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            fc7.C5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                fc7 fc7Var2 = (fc7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, fc7Var2.i1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, fc7.E0(fc7Var2.k));
                                        sQLitePreparedStatement4.step();
                                    }
                                    i4++;
                                    i2 = 2;
                                    sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                    i3 = 1;
                                }
                                i15++;
                                i4 = 0;
                                i2 = 2;
                                i3 = 1;
                            }
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                            nativeByteBuffer.reuse();
                        }
                        i14++;
                        i4 = 0;
                        i2 = 2;
                        sQLitePreparedStatement3 = sQLitePreparedStatement;
                        i3 = 1;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement3;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    uz6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                uz6 uz6Var3 = (uz6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        uz6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        uz6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                uz6 uz6Var4 = (uz6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    uz6Var4.v1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    uz6Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                pk7 pk7Var = (pk7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = (TLMethod_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = pk7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    pk7Var.m4(contacts_blocked.users, false);
                    pk7Var.f4(contacts_blocked.chats, false);
                    pk7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    pk7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    pk7Var.B0 = contacts_blocked.blocked.size() < tLMethod_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(fc7.F1(contacts_blocked.blocked.get(i16).peer_id), 1);
                    }
                    pk7Var.y0 = false;
                    pk7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                pk7 pk7Var2 = (pk7) this.c;
                boolean z29 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    pk7Var2.getNotificationCenter().k(2, 64);
                }
                pk7Var2.C5(0, -updates.chat_id, arrayList11);
                pk7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ fh(kc2 kc2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = kc2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ fh(j41 j41Var, boolean z, TLRPC.Chat chat, k0c k0cVar) {
        this.a = (byte) 1;
        this.d = j41Var;
        this.b = z;
        this.c = chat;
        this.e = k0cVar;
    }

    public /* synthetic */ fh(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ fh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ fh(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fh(String str, int i, ry0 ry0Var, k0c k0cVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = ry0Var;
        this.e = k0cVar;
    }

    public /* synthetic */ fh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
