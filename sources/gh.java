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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gh(l47 l47Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = l47Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        f6c f6cVar;
        i4b i4bVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 25;
        byte b2 = 13;
        byte b3 = 15;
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
                if (z2 && dg2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(on6.M0(dg2.V(chat) ? 2131752390 : 2131751489, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(on6.M0(2131748677, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(on6.M0(2131748673, null));
                            return;
                        } else {
                            textView.setText(on6.M0(2131748686, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                d51 d51Var = (d51) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                f6c f6cVar2 = (f6c) this.e;
                w41 I = d51Var.I(R.raw.star_premium_2, z3 ? on6.M0(2131753468, "BoostingGiveawayCreated") : on6.M0(2131753579, "BoostingAwardsCreated"), cm.Q2(z3 ? on6.M0(dg2.V(chat2) ? 2131753542 : 2131753541, null) : on6.M0(dg2.V(chat2) ? 2131753544 : 2131753543, null), j6c.pj, 0, new ro0(chat2), f6cVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                e91 e91Var = (e91) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = e91Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((yvc) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    e91Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                zw1 zw1Var = (zw1) this.c;
                h6c h6cVar = (h6c) this.d;
                i6c i6cVar = (i6c) this.e;
                boolean z5 = this.b;
                h6c i6 = i6cVar.i(false);
                int i7 = h6cVar.a;
                UndoView undoView = zw1Var.Q3;
                j6c.J1(i6cVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    j6c.h0(i6cVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((zw1) this.c).Y8((String) this.d, (ug7) this.e, this.b);
                return;
            case 6:
                jw1 jw1Var = (jw1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                ug7 ug7Var = (ug7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                zw1 zw1Var2 = jw1Var.a;
                ny6.t(null, null, 2131743914, new Object[]{zw1Var2.getMessagesController().A1(gl3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                jk n = jk.n(message.suggested_post.price);
                int f = n.a == kk.b ? zw1Var2.getMessagesController().q4.g.f() : zw1Var2.getMessagesController().q4.d.f();
                if (z6) {
                    n = jk.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        ny6.t(null, null, 2131743911, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        ny6.t(null, null, 2131743910, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    ny6.t(null, null, 2131743912, new Object[]{n.g(), hj7.A0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    ny6.t(null, null, 2131743909, new Object[]{n.g(), hj7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) zw1Var2).currentAccount;
                ny6.t(null, null, 2131743913, new Object[]{Long.valueOf(ep7.s1(i).q4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                w41[] w41VarArr = new w41[1];
                n1 n1Var = new n1(w41VarArr, b2);
                ee[] eeVarArr = new ee[1];
                ee s0 = ek.s0(zw1Var2, on6.M0(2131743894, null), spannableStringBuilder, on6.M0(message.suggested_post.schedule_date == 0 ? 2131747860 : 2131743893, null), false, new nm7((Object) jw1Var, (Object) message, (Object) eeVarArr, (Object) ug7Var, (Object) n1Var, (byte) 19));
                eeVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == kk.a) {
                    o31 a = p31.a(zw1Var2.getParentActivity());
                    f6cVar = ((e) zw1Var2).resourceProvider;
                    w41 G = new d51(a, f6cVar).G(R.raw.info, 10, on6.M0(2131743908, null));
                    G.j = 60000;
                    G.k(true);
                    w41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                xw1 xw1Var = (xw1) this.c;
                xw1Var.s((a54) this.d, (TLRPC.WallPaper) this.e, this.b);
                xw1Var.p(xw1Var.h);
                nv1 nv1Var = xw1Var.z.p1;
                if (nv1Var == null || (i4bVar = nv1Var.P) == null) {
                    return;
                }
                i4bVar.invalidate();
                return;
            case 8:
                i62 i62Var = (i62) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                i62Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cm.f3(new e02(i62Var, new ArrayList(), b3));
                    return;
                }
                String S0 = on6.D0().S0(lowerCase, true, false);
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
                        c62 c62Var = (c62) arrayList3.get(i9);
                        File file = c62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = c62Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(c62Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                cm.f3(new e02(i62Var, arrayList4, b3));
                return;
            case 9:
                xc2 xc2Var = (xc2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    xc2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = xc2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (xc2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xc2Var.getParentActivity());
                        alertDialog$Builder2.a.X = on6.M0(2131745628, null);
                        alertDialog$Builder2.a.V = on6.M0(2131745626, null);
                        alertDialog$Builder2.g(on6.M0(2131747437, null), null);
                        xc2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                gh6 gh6Var = xc2Var.K;
                if (gh6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xc2Var.p0;
                    gh6Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    xc2Var.K.c(xc2Var.p0, xc2Var.d0);
                    return;
                }
                return;
            case 10:
                od2 od2Var = (od2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                g86 g86Var = (g86) this.e;
                chat3.join_to_send = z9;
                ep7 messagesController = od2Var.y.d.getMessagesController();
                long j = chat3.id;
                hm7 hm7Var = new hm7(od2Var, z9, chat3, b3);
                nd2 nd2Var = new nd2(od2Var, g86Var, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new sh5(messagesController, hm7Var, nd2Var, b), 64);
                return;
            case 11:
                od2 od2Var2 = (od2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                f86 f86Var = (f86) this.e;
                chat4.join_request = z10;
                ep7 messagesController2 = od2Var2.y.d.getMessagesController();
                long j2 = chat4.id;
                byte b5 = 0;
                messagesController2.r5(j2, 0L, z10, false, false, new md2(od2Var2, b5), new nd2(od2Var2, f86Var, b5));
                return;
            case 12:
                bg2 bg2Var = (bg2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                bg2Var.u = false;
                if (z11) {
                    bg2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ep7.s1(bg2Var.C.a).k4(groupparticipants.users, false);
                    ep7.s1(bg2Var.C.a).d4(groupparticipants.chats, false);
                    bg2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                ki2 ki2Var = (ki2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                ki2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(ki2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                gz2 gz2Var = (gz2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) gz2Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        gz2Var.i0.remove(tL_contact);
                        gz2Var.j0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    gz2Var.d(false);
                }
                v18 notificationCenter = gz2Var.getNotificationCenter();
                int i12 = ep7.z5;
                notificationCenter.k(2, 1);
                gz2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    v18.e().k(v18.U4, 1, on6.a0("DeletedFromYourContacts", null, 2131751425, str5));
                    return;
                }
                return;
            case 15:
                ar3 ar3Var = (ar3) this.c;
                boolean z15 = this.b;
                og5 og5Var = (og5) this.d;
                xq3 xq3Var = (xq3) this.e;
                if (z15) {
                    return;
                }
                ar3Var.c = xq3Var;
                og5Var.setRightText(ar3Var.H(xq3Var));
                og5Var.setRightTextMargin(6);
                ar3Var.M.clear();
                ar3Var.d = true;
                ar3Var.f();
                ar3Var.P();
                return;
            case 16:
                c24 c24Var = (c24) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                e24 e24Var = c24Var.s;
                if (c24Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        v24 v24Var = e24Var.r;
                        ArrayList arrayList7 = e24Var.n;
                        int i13 = v24.B1;
                        sr7.a0(v24Var.a).z1(str6, messages_botresults);
                        c24Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        c24Var.f();
                    }
                    e24Var.d.c(false);
                    c24Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                vc4 vc4Var = (vc4) this.d;
                wv8 wv8Var = (wv8) this.e;
                v57 c = v57.c(context);
                if (c == null) {
                    v0e.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    je3 je3Var = vc4Var.s;
                    je3Var.getClass();
                    je3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (wv8Var) {
                    vv8 vv8Var = wv8Var.b;
                    vv8Var.getClass();
                    vv8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                jz0 jz0Var = (jz0) this.d;
                f6c f6cVar3 = (f6c) this.e;
                cm.g(str7);
                az0 az0Var = jz0Var.c;
                if (z18) {
                    new d51(az0Var, f6cVar3).i(on6.M0(2131746901, null)).j();
                    return;
                } else {
                    new d51(az0Var, f6cVar3).k(false).j();
                    return;
                }
            case 19:
                jz0 jz0Var2 = (jz0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                ee eeVar = (ee) this.e;
                if (jz0Var2 != null && !jz0Var2.L) {
                    jz0Var2.q0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        cm.f3(new k(editTextBoldCursor, b4));
                        return;
                    }
                    return;
                }
                if (eeVar == null || !eeVar.isShowing()) {
                    return;
                }
                eeVar.l(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    cm.f3(new k(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                rk5 rk5Var = (rk5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        rk5Var.j1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                ho5 ho5Var = (ho5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    ho5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (ho5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ho5Var.getParentActivity());
                        alertDialog$Builder3.a.X = on6.M0(2131745628, null);
                        alertDialog$Builder3.a.V = on6.M0(2131745626, null);
                        alertDialog$Builder3.g(on6.M0(2131747437, null), null);
                        ho5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                ho5Var.e = false;
                ho5Var.a.f();
                return;
            case 22:
                d86 d86Var = (d86) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = d86Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        d86Var.setOnDismissListener(new z76(d86Var, z22, (byte) 1));
                    } else {
                        ek.c0(d86Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                d86Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                po7 po7Var = (po7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = po7Var.b;
                tL_document.id = po7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = po7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                kj4.H(k5Var.a);
                File L = kj4.L(tL_document, null, true, true);
                if (!L.exists()) {
                    cm.f3(new ps6(k5Var, tL_document, b2));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    cm.f3(new ps6((Object) mediaController, (Object) L, (byte) 12));
                    return;
                }
            case 24:
                l47 l47Var = (l47) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                l47Var.getMessagesController().k4(arrayList8, z24);
                l47Var.getMessagesController().d4(arrayList9, z24);
                return;
            case 25:
                l47 l47Var2 = (l47) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                cu6 cu6Var = (cu6) this.e;
                try {
                    l47Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = l47Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            pj4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = l47Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = l47Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) cu6Var.f(ug7.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            ug7.x5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                ug7 ug7Var2 = (ug7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, ug7Var2.f1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, ug7.B0(ug7Var2.k));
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
                    l47Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                l47 l47Var3 = (l47) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        l47Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        l47Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                l47 l47Var4 = (l47) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    l47Var4.u1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    l47Var4.u1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                ep7 ep7Var = (ep7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ep7Var.C0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ep7Var.k4(contacts_blocked.users, false);
                    ep7Var.d4(contacts_blocked.chats, false);
                    ep7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    ep7Var.D0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    ep7Var.E0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(ug7.C1(contacts_blocked.blocked.get(i16).peer_id), 1);
                    }
                    ep7Var.B0 = false;
                    ep7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                ep7 ep7Var2 = (ep7) this.c;
                boolean z29 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    ep7Var2.getNotificationCenter().k(2, 64);
                }
                ep7Var2.A5(0, -updates.chat_id, arrayList11);
                ep7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ gh(od2 od2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = od2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ gh(d51 d51Var, boolean z, TLRPC.Chat chat, f6c f6cVar) {
        this.a = (byte) 1;
        this.d = d51Var;
        this.b = z;
        this.c = chat;
        this.e = f6cVar;
    }

    public /* synthetic */ gh(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ gh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ gh(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gh(String str, int i, jz0 jz0Var, f6c f6cVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = jz0Var;
        this.e = f6cVar;
    }

    public /* synthetic */ gh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
