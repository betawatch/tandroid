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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fh(dy6 dy6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = dy6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        iwb iwbVar;
        eva evaVar;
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
                if (z2 && we2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(kh6.M0(we2.V(chat) ? 2131752389 : 2131751488, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(kh6.M0(2131748730, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(kh6.M0(2131748726, null));
                            return;
                        } else {
                            textView.setText(kh6.M0(2131748739, null));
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
                iwb iwbVar2 = (iwb) this.e;
                e41 I = m41Var.I(R.raw.star_premium_2, z3 ? kh6.M0(2131753467, "BoostingGiveawayCreated") : kh6.M0(2131753578, "BoostingAwardsCreated"), bm.Q2(z3 ? kh6.M0(we2.V(chat2) ? 2131753541 : 2131753540, null) : kh6.M0(we2.V(chat2) ? 2131753543 : 2131753542, null), nwb.vj, 0, new ao0(chat2), iwbVar2));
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
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((glc) obj2).a(obj);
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
                kw1 kw1Var = (kw1) this.c;
                lwb lwbVar = (lwb) this.d;
                mwb mwbVar = (mwb) this.e;
                boolean z5 = this.b;
                lwb i8 = mwbVar.i(false);
                int i9 = lwbVar.a;
                UndoView undoView = kw1Var.N3;
                nwb.K1(mwbVar, false, i9, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    nwb.j0(mwbVar, i8, true);
                    return;
                }
                return;
            case 5:
                ((kw1) this.c).U8((String) this.d, (pa7) this.e, this.b);
                return;
            case 6:
                uv1 uv1Var = (uv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                pa7 pa7Var = (pa7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                kw1 kw1Var2 = uv1Var.a;
                j07.s(null, null, 2131743980, new Object[]{kw1Var2.getMessagesController().A1(gi3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                ik n = ik.n(message.suggested_post.price);
                int f = n.a == jk.b ? kw1Var2.getMessagesController().n4.g.f() : kw1Var2.getMessagesController().n4.d.f();
                if (z6) {
                    n = ik.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        j07.s(null, null, 2131743977, new Object[]{n.g(), fc.J0(f)}, spannableStringBuilder);
                    } else {
                        j07.s(null, null, 2131743976, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    j07.s(null, null, 2131743978, new Object[]{n.g(), ad7.A0(message.suggested_post.schedule_date), fc.J0(f)}, spannableStringBuilder);
                } else {
                    j07.s(null, null, 2131743975, new Object[]{n.g(), ad7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) kw1Var2).currentAccount;
                j07.s(null, null, 2131743979, new Object[]{Long.valueOf(xi7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                e41[] e41VarArr = new e41[1];
                o1 o1Var = new o1(e41VarArr, (byte) 13);
                de[] deVarArr = new de[1];
                de s0 = dk.s0(kw1Var2, kh6.M0(2131743960, null), spannableStringBuilder, kh6.M0(message.suggested_post.schedule_date == 0 ? 2131747920 : 2131743959, null), false, new ig7((Object) uv1Var, (Object) message, (Object) deVarArr, (Object) pa7Var, (Object) o1Var, (byte) 19));
                deVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == jk.a) {
                    w21 a = x21.a(kw1Var2.getParentActivity());
                    iwbVar = ((e) kw1Var2).resourceProvider;
                    e41 G = new m41(a, iwbVar).G(R.raw.info, 10, kh6.M0(2131743974, null));
                    G.j = 60000;
                    G.k(true);
                    e41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                iw1 iw1Var = (iw1) this.c;
                iw1Var.s((r14) this.d, (TLRPC.WallPaper) this.e, this.b);
                iw1Var.p(iw1Var.h);
                yu1 yu1Var = iw1Var.G.m1;
                if (yu1Var == null || (evaVar = yu1Var.M) == null) {
                    return;
                }
                evaVar.invalidate();
                return;
            case 8:
                k52 k52Var = (k52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                k52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b2 = 16;
                if (lowerCase.length() == 0) {
                    bm.f3(new kz1(k52Var, new ArrayList(), b2));
                    return;
                }
                String S0 = kh6.D0().S0(lowerCase, true, false);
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
                        e52 e52Var = (e52) arrayList3.get(i11);
                        File file = e52Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i12 = 0;
                            while (true) {
                                if (i12 < i10) {
                                    String str3 = strArr[i12];
                                    String str4 = e52Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(e52Var);
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                        }
                    }
                }
                bm.f3(new kz1(k52Var, arrayList4, b2));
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
                        alertDialog$Builder2.a.U = kh6.M0(2131745688, null);
                        alertDialog$Builder2.a.S = kh6.M0(2131745686, null);
                        alertDialog$Builder2.g(kh6.M0(2131747497, null), null);
                        tb2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                cb6 cb6Var = tb2Var.H;
                if (cb6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tb2Var.m0;
                    cb6Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    tb2Var.H.c(tb2Var.m0, tb2Var.a0);
                    return;
                }
                return;
            case 10:
                ic2 ic2Var = (ic2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                c26 c26Var = (c26) this.e;
                chat3.join_to_send = z9;
                xi7 messagesController = ic2Var.y.d.getMessagesController();
                long j = chat3.id;
                bg7 bg7Var = new bg7((Object) ic2Var, z9, (Object) chat3, (byte) 14);
                dc2 dc2Var = new dc2(ic2Var, c26Var, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new zb5(messagesController, bg7Var, dc2Var, (byte) 22), 64);
                return;
            case 11:
                ic2 ic2Var2 = (ic2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                b26 b26Var = (b26) this.e;
                chat4.join_request = z10;
                ic2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z10, false, false, new hc2(ic2Var2, (byte) 0), new dc2(ic2Var2, b26Var, (byte) 1));
                return;
            case 12:
                ue2 ue2Var = (ue2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                ue2Var.u = false;
                if (z11) {
                    ue2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    xi7.s1(ue2Var.C.a).k4(groupparticipants.users, false);
                    xi7.s1(ue2Var.C.a).d4(groupparticipants.chats, false);
                    ue2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                zg2 zg2Var = (zg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                zg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(zg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                sx2 sx2Var = (sx2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) sx2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        sx2Var.f0.remove(tL_contact);
                        sx2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    sx2Var.d(false);
                }
                dv7 notificationCenter = sx2Var.getNotificationCenter();
                int i14 = xi7.w5;
                notificationCenter.k(2, 1);
                sx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    dv7.e().k(dv7.U4, 1, kh6.a0("DeletedFromYourContacts", null, 2131751424, str5));
                    return;
                }
                return;
            case 15:
                zn3 zn3Var = (zn3) this.c;
                boolean z15 = this.b;
                bb5 bb5Var = (bb5) this.d;
                wn3 wn3Var = (wn3) this.e;
                if (z15) {
                    return;
                }
                zn3Var.c = wn3Var;
                bb5Var.setRightText(zn3Var.H(wn3Var));
                bb5Var.setRightTextMargin(6);
                zn3Var.J.clear();
                zn3Var.d = true;
                zn3Var.f();
                zn3Var.P();
                return;
            case 16:
                ty3 ty3Var = (ty3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                vy3 vy3Var = ty3Var.s;
                if (ty3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        mz3 mz3Var = vy3Var.r;
                        ArrayList arrayList7 = vy3Var.n;
                        int i15 = mz3.y1;
                        ml7.a0(mz3Var.a).x1(str6, messages_botresults);
                        ty3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        ty3Var.f();
                    }
                    vy3Var.d.c(false);
                    ty3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                b94 b94Var = (b94) this.d;
                jo8 jo8Var = (jo8) this.e;
                oz6 c = oz6.c(context);
                if (c == null) {
                    ood.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    nc3 nc3Var = b94Var.s;
                    nc3Var.getClass();
                    nc3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (jo8Var) {
                    io8 io8Var = jo8Var.b;
                    io8Var.getClass();
                    io8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                vy0 vy0Var = (vy0) this.d;
                iwb iwbVar3 = (iwb) this.e;
                bm.g(str7);
                my0 my0Var = vy0Var.c;
                if (z18) {
                    new m41(my0Var, iwbVar3).i(kh6.M0(2131746961, null)).j();
                    return;
                } else {
                    new m41(my0Var, iwbVar3).k(false).j();
                    return;
                }
            case 19:
                vy0 vy0Var2 = (vy0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                de deVar = (de) this.e;
                if (vy0Var2 != null && !vy0Var2.I) {
                    vy0Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        bm.f3(new l(editTextBoldCursor, b));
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
                    bm.f3(new l(editTextBoldCursor, (byte) 4));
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
                pi5 pi5Var = (pi5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    pi5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (pi5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(pi5Var.getParentActivity());
                        alertDialog$Builder3.a.U = kh6.M0(2131745688, null);
                        alertDialog$Builder3.a.S = kh6.M0(2131745686, null);
                        alertDialog$Builder3.g(kh6.M0(2131747497, null), null);
                        pi5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                pi5Var.e = false;
                pi5Var.a.f();
                return;
            case 22:
                z16 z16Var = (z16) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = z16Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        z16Var.setOnDismissListener(new v16(z16Var, z22, (byte) 1));
                    } else {
                        dk.c0(z16Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                z16Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                ii7 ii7Var = (ii7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = ii7Var.b;
                tL_document.id = ii7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = ii7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                hf4.H(k5Var.a);
                File L = hf4.L(tL_document, null, true, true);
                if (!L.exists()) {
                    bm.f3(new qn6((Object) k5Var, (Object) tL_document, (byte) 5));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    bm.f3(new qn6((Object) mediaController, (Object) L, (byte) 4));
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
                    dy6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, yx6.a(mediaController2, file2.getAbsolutePath(), z24));
                } else {
                    boolean z25 = o21.a;
                    mf4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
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
                dv7.f(mediaController2.i1).k(dv7.q2, new Object[0]);
                dv7.f(mediaController2.i1).k(dv7.t2, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                dy6 dy6Var = (dy6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z26 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                dy6Var.getMessagesController().k4(arrayList8, z26);
                dy6Var.getMessagesController().d4(arrayList9, z26);
                return;
            case 26:
                dy6 dy6Var2 = (dy6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                wn6 wn6Var = (wn6) this.e;
                try {
                    dy6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = dy6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            mf4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = dy6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = dy6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i16 = 0;
                    while (i16 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i16);
                        SparseArray sparseArray = (SparseArray) wn6Var.f(pa7.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            i2 = i4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            pa7.r5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i17 = i6;
                            while (i17 < arrayList2.size()) {
                                pa7 pa7Var2 = (pa7) arrayList2.get(i17);
                                while (i6 < i4) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i6 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i5, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i4, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, pa7Var2.f1());
                                        i3 = i4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, pa7.B0(pa7Var2.k));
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
                    dy6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 27:
                dy6 dy6Var3 = (dy6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        dy6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        dy6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                dy6 dy6Var4 = (dy6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    dy6Var4.u1(str8, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    dy6Var4.u1(str8, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                xi7 xi7Var = (xi7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = xi7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    xi7Var.k4(contacts_blocked.users, false);
                    xi7Var.d4(contacts_blocked.chats, false);
                    xi7Var.getMessagesStorage().o1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    xi7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    xi7Var.B0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        longSparseIntArray.put(pa7.C1(contacts_blocked.blocked.get(i18).peer_id), 1);
                    }
                    xi7Var.y0 = false;
                    xi7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ fh(ic2 ic2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = ic2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ fh(m41 m41Var, boolean z, TLRPC.Chat chat, iwb iwbVar) {
        this.a = (byte) 1;
        this.d = m41Var;
        this.b = z;
        this.c = chat;
        this.e = iwbVar;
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
    public /* synthetic */ fh(String str, int i, vy0 vy0Var, iwb iwbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = vy0Var;
        this.e = iwbVar;
    }

    public /* synthetic */ fh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
