// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hr1(vwc vwcVar, TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.b = vwcVar;
        this.d = updates;
        this.c = tL_error;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03df A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25, types: [int] */
    /* JADX WARN: Type inference failed for: r11v28 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        u02 u02Var;
        Editable text;
        boolean z2;
        rqb rqbVar;
        z63 z63Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        jv6 jv6Var;
        jv6 jv6Var2;
        int i2;
        ArrayList arrayList4;
        jv6 jv6Var3;
        int size;
        int i3;
        TLRPC.Chat chat;
        jv6 jv6Var4;
        byte b = 28;
        String str2 = "";
        String str3 = " ";
        byte b2 = 26;
        int i4 = 2;
        String str4 = null;
        int i5 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((wx1) this.b).C9((TLRPC.TL_error) this.c, (TLMethod_messages_editMessage) this.d);
                break;
            case 1:
                wx1 wx1Var = (wx1) this.b;
                qs7 qs7Var = (qs7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                wx1Var.f = qs7Var.i0(wx1Var.h.user_id);
                countDownLatch.countDown();
                break;
            case 2:
                xv1 xv1Var = (xv1) this.b;
                TLObject tLObject = (TLObject) this.c;
                qh7 qh7Var = (qh7) this.d;
                yv1 yv1Var = xv1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ew1 ew1Var = yv1Var.a;
                    wx1 wx1Var2 = ew1Var.U;
                    ew1Var.U.getMessagesController().p4(tL_photos_photo.users, false);
                    TLRPC.User b22 = wx1Var2.getMessagesController().b2(Long.valueOf(wx1Var2.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && b22 != null) {
                        qp8.a(qh7Var.k.action.photo, b22, false);
                        wx1Var2.getUserConfig().v(b22);
                        wx1Var2.getUserConfig().u(true);
                        z = false;
                        b61.b0(wx1Var2).V(Collections.singletonList(b22), cn.W2(uo6.M0(2131754172, null)), cn.R2(uo6.M0(2131754173, null), -1, 0, new xq1(xv1Var, (byte) 9), null), null).j();
                        qh7Var.q = z;
                        break;
                    }
                }
                z = false;
                qh7Var.q = z;
            case 3:
                gx1 gx1Var = (gx1) this.b;
                dg2 dg2Var = (dg2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                wx1 wx1Var3 = gx1Var.a;
                if (wx1Var3.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || e41.b) && wx1Var3.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        wx1Var3.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        qh7 messageObject = dg2Var == null ? null : dg2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.a4();
                            tL_message.id = messageObject.i1();
                            tL_message.realId = messageObject.P1();
                            tL_message.dialog_id = qh7.E0(messageObject.k);
                            TLRPC.Message message = messageObject.k;
                            tL_message.peer_id = message.peer_id;
                            tL_message.from_id = message.from_id;
                            tL_message.date = message.date;
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = document;
                            int i6 = tL_message.flags;
                            tL_message.flags = i6 | 512;
                            if (tL_message.from_id != null) {
                                tL_message.flags = i6 | 768;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            i = ((e) wx1Var3).currentAccount;
                            arrayList5.add(new qh7(i, tL_message, false, true));
                            MediaController.d0(wx1Var3.getParentActivity(), wx1Var3.getAccountInstance(), arrayList5, new sw1(gx1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 4:
                ((gx1) this.b).i((dg2) this.c, (TLRPC.User) this.d);
                break;
            case 5:
                ((gx1) this.b).h((dg2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 6:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && (u02Var = chatActivityEnterView.I0) != null && (text = u02Var.getText()) != null) {
                    int length = text.length();
                    if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                        str2 = " ";
                    }
                    String concat = str2.concat(str5);
                    chatActivityEnterView.v1 = true;
                    chatActivityEnterView.S6 = false;
                    text.insert(length, concat);
                    chatActivityEnterView.I0.setSelection(text.length());
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        chatActivityEnterView.u1();
                        cn.h3(new ky1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 7:
                l02 l02Var = (l02) this.b;
                g4b g4bVar = (g4b) this.c;
                npa npaVar = (npa) this.d;
                g4bVar.getViewTreeObserver().removeOnDrawListener(l02Var);
                npaVar.a.setHideAvatar(true);
                break;
            case 8:
                j9d j9dVar = (j9d) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                f12 f12Var = (f12) this.d;
                RectF rectF = new RectF();
                rectF.set(j9dVar.T1);
                if (!rectF.isEmpty()) {
                    j9dVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (f12Var.getLeft() != round || f12Var.getTop() != round2 || f12Var.getWidth() != round3 || f12Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f12Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        f12Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 9:
                x12 x12Var = (x12) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = x12Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            l17 l17Var = new l17(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(l17Var);
                            cn.g3(new hr1(x12Var, arrayList6, file, (byte) 10));
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                            fileOutputStream.flush();
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            case 10:
                ((x12) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 11:
                y42 y42Var = (y42) this.b;
                rp rpVar = (rp) this.c;
                y42 y42Var2 = (y42) this.d;
                y42Var.y = null;
                y42Var.U3 = null;
                rpVar.e();
                y42Var.H = (byte) 0;
                if (y42Var2 != null) {
                    y42Var2.a();
                }
                v28.e().k(v28.m1, 512);
                break;
            case 12:
                String str6 = (String) this.b;
                String[] strArr = (String[]) this.c;
                vwc vwcVar = (vwc) this.d;
                if (TextUtils.equals(str6, strArr[0])) {
                    rc6 a = rc6.a(str6, cn.M(26.0f), false);
                    if (a == null) {
                        a = rc6.a(uo6.M0(2131753960, null), cn.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cn.g3(new jn7((Object) vwcVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    break;
                }
                break;
            case 13:
                sb2 sb2Var = (sb2) this.b;
                rqb[] rqbVarArr = (rqb[]) this.c;
                View view = (View) this.d;
                if (sb2Var.c == rqbVarArr[0]) {
                    if (!c1d.c() || (z63Var = (rqbVar = rqbVarArr[0]).f) == null || (!DictationAsr.S((dt3) z63Var.b) && !DictationAsr.N((dt3) rqbVar.f.b))) {
                        tb2.e(view);
                        break;
                    } else if (!sb2Var.e) {
                        sb2Var.e = true;
                        rqbVarArr[0].t(0L, 0L, new ma7(sb2Var, rqbVarArr, view, false, (byte) 23));
                        break;
                    }
                }
                break;
            case 14:
                id2 id2Var = (id2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    id2Var.C0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    id2Var.getMessagesStorage().A1(id2Var.C0.invitesCount, id2Var.A0);
                    id2Var.C0(false, false);
                    break;
                }
                break;
            case 15:
                re2 re2Var = (re2) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                re2Var.getClass();
                String lowerCase = str7.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    cn.g3(new hr1(re2Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = uo6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i7 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i7];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    int i8 = 0;
                    while (i8 < arrayList7.size()) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList7.get(i8);
                        String lowerCase2 = chat2.title.toLowerCase();
                        String S02 = uo6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str8 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str9 = strArr2[i9];
                                if (lowerCase2.startsWith(str9) || hd9.s(str3, str9, lowerCase2) || (S02 != null && (S02.startsWith(str9) || hd9.s(str3, str9, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str10 = chat2.username;
                                    if (str10 == null || !str10.startsWith(str9)) {
                                        ArrayList<TLRPC.TL_username> arrayList10 = chat2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i10 = 0;
                                            while (i10 < chat2.usernames.size()) {
                                                TLRPC.TL_username tL_username = chat2.usernames.get(i10);
                                                str = str3;
                                                if (tL_username.active && tL_username.username.startsWith(str9)) {
                                                    str8 = tL_username.username;
                                                } else {
                                                    i10++;
                                                    str3 = str;
                                                }
                                            }
                                        }
                                        str = str3;
                                    } else {
                                        str8 = chat2.username;
                                        arrayList = arrayList7;
                                        str = str3;
                                    }
                                    c = 2;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList9.add(cn.s0(chat2.title, null, str9));
                                    } else {
                                        arrayList9.add(cn.s0(y50.i("@", str8), null, "@" + str9));
                                    }
                                    arrayList8.add(chat2);
                                } else {
                                    i9++;
                                    arrayList7 = arrayList;
                                    str3 = str;
                                }
                            } else {
                                arrayList = arrayList7;
                                str = str3;
                            }
                        }
                        i8++;
                        arrayList7 = arrayList;
                        str3 = str;
                        str4 = null;
                    }
                    cn.g3(new hr1(re2Var, arrayList8, arrayList9, (byte) 16));
                    break;
                }
                break;
            case 16:
                ((re2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 17:
                ff2 ff2Var = (ff2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (ff2Var.A.remove(arrayList12.get(i12))) {
                        ff2Var.d((vo9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    ff2Var.G();
                }
                ff2Var.K.removeAll(arrayList11);
                break;
            case 18:
                ff2 ff2Var2 = (ff2) this.b;
                View view2 = (View) this.c;
                vo9 vo9Var = (vo9) this.d;
                view2.setVisibility(0);
                if (ff2Var2.A.remove(vo9Var)) {
                    ff2Var2.d(vo9Var);
                    ff2Var2.G();
                }
                ff2Var2.K.remove(view2);
                break;
            case 19:
                yi2 yi2Var = (yi2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                c7c c7cVar = (c7c) this.d;
                HashMap hashMap = yi2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String t = mk4.t(null, wallPaper.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, c7cVar);
                        mk4.I(c7cVar.I).a0(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    c7cVar.f = true;
                    break;
                }
                break;
            case 20:
                ok2 ok2Var = (ok2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                jv6 jv6Var5 = ok2Var.O;
                jv6 jv6Var6 = ok2Var.P;
                int i13 = ok2Var.h1;
                jv6 jv6Var7 = ok2Var.N;
                int i14 = ok2Var.R;
                ArrayList arrayList15 = ok2Var.I;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    TLMethod_channels_getParticipants tLMethod_channels_getParticipants = (TLMethod_channels_getParticipants) arrayList13.get(i16);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i16);
                    if (tLMethod_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        jv6Var = jv6Var7;
                    } else {
                        if (i14 == i5) {
                            i2 = i5;
                            jv6Var2 = jv6Var7;
                            ok2Var.getMessagesController().Y3(ok2Var.Q, tL_channels_channelParticipants);
                        } else {
                            jv6Var2 = jv6Var7;
                            i2 = i5;
                        }
                        ok2Var.getMessagesController().p4(tL_channels_channelParticipants.users, z3);
                        ok2Var.getMessagesController().i4(tL_channels_channelParticipants.chats, z3);
                        long e = ok2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r11 = z3;
                            while (true) {
                                if (r11 < tL_channels_channelParticipants.participants.size()) {
                                    if (qh7.F1(tL_channels_channelParticipants.participants.get(r11).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r11);
                                    } else {
                                        r11++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            ok2Var.n1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tLMethod_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = ok2Var.K;
                                jv6Var3 = jv6Var6;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = ok2Var.J;
                                jv6Var3 = jv6Var5;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(tL_channels_channelParticipants.participants);
                            size = tL_channels_channelParticipants.participants.size();
                            arrayList2 = arrayList13;
                            i3 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i3 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i3);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        jv6Var3.k(qh7.F1(channelParticipant.peer), channelParticipant);
                                    }
                                    i3++;
                                    arrayList14 = arrayList3;
                                    e = j;
                                } else {
                                    int size2 = arrayList4.size() + i15;
                                    if (i14 == 2) {
                                        int size3 = arrayList15.size();
                                        int i17 = 0;
                                        while (i17 < size3) {
                                            TLObject tLObject4 = (TLObject) arrayList15.get(i17);
                                            if (tLObject4 instanceof TLRPC.ChannelParticipant) {
                                                long F1 = qh7.F1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (jv6Var6.f(F1) == null && jv6Var5.f(F1) == null && !(i13 == i2 && F1 > 0 && lvc.z(ok2Var.getMessagesController().b2(Long.valueOf(F1))))) {
                                                    jv6Var4 = jv6Var2;
                                                } else {
                                                    arrayList15.remove(i17);
                                                    jv6Var4 = jv6Var2;
                                                    jv6Var4.l(F1);
                                                    i17--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                jv6Var4 = jv6Var2;
                                            }
                                            i17++;
                                            jv6Var2 = jv6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    jv6Var = jv6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = ok2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = ok2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new uj2(ok2Var, ok2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            rk4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            jv6Var2.b();
                        }
                        arrayList4 = arrayList15;
                        jv6Var3 = jv6Var2;
                        arrayList4.clear();
                        arrayList4.addAll(tL_channels_channelParticipants.participants);
                        size = tL_channels_channelParticipants.participants.size();
                        arrayList2 = arrayList13;
                        i3 = 0;
                        while (true) {
                            arrayList3 = arrayList14;
                            if (i3 >= size) {
                            }
                            i3++;
                            arrayList14 = arrayList3;
                            e = j;
                        }
                    }
                    i16++;
                    arrayList14 = arrayList3;
                    jv6Var7 = jv6Var;
                    arrayList13 = arrayList2;
                    i4 = 2;
                    i5 = 1;
                    z3 = false;
                }
                if (i14 != i4 || ok2Var.n1 <= 0) {
                    kk2 kk2Var = ok2Var.a;
                    ok2Var.K0(kk2Var != null ? kk2Var.d.g1 : 0);
                    ok2Var.T = false;
                    ok2Var.U = true;
                    c4b c4bVar = ok2Var.f;
                    if (c4bVar != null) {
                        c4bVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                ok2Var.N0();
                kk2 kk2Var2 = ok2Var.a;
                if (kk2Var2 != null) {
                    ew ewVar = ok2Var.c;
                    ewVar.a2 = ok2Var.E1;
                    ewVar.b2 = false;
                    kk2Var2.f();
                    plb plbVar = ok2Var.b;
                    if (plbVar != null && ok2Var.a.d.g1 == 0 && ok2Var.U) {
                        plbVar.e(false, true);
                    }
                }
                ok2Var.resumeDelayedFragmentAnimation();
                break;
            case 21:
                qk2 qk2Var = (qk2) this.b;
                ycd.V0(qk2Var.getContext(), qk2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (pk2) this.d, qk2Var.getResourcesProvider());
                break;
            case 22:
                sk2 sk2Var = (sk2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                w61.a(sk2Var.a).b();
                sk2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e T = LaunchActivity.T();
                if (T != null) {
                    b61.b0(T).Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131752727, lvc.r(sk2Var.S1))).j();
                    break;
                }
                break;
            case 23:
                SpannableString spannableString = (SpannableString) this.b;
                at4 at4Var = (at4) this.c;
                hj2 hj2Var = (hj2) this.d;
                ap2.a(spannableString, 0, spannableString.length(), (lf6) at4Var.b);
                hj2Var.run();
                break;
            case 24:
                SpannableString spannableString2 = (SpannableString) this.b;
                at4 at4Var2 = (at4) this.c;
                qt2 qt2Var = (qt2) this.d;
                ap2.a(spannableString2, 0, spannableString2.length(), (lf6) at4Var2.b);
                qt2Var.a(spannableString2);
                break;
            case 25:
                swc.c0(((ta7) this.c).l, new je2((ma7) this.b, (rx2) this.d, b2));
                break;
            case 26:
                ((vwc) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            case 27:
                h03 h03Var = (h03) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (h03Var.j0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        h03Var.i0.add(tL_contact);
                        h03Var.j0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) h03Var.j0.get(l);
                    if (tL_contact2 != null) {
                        h03Var.i0.remove(tL_contact2);
                        h03Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    h03Var.N();
                    Utilities.h.b(new wz2(h03Var, new ArrayList(h03Var.i0), false ? 1 : 0));
                }
                h03Var.F(h03.q(h03Var.c0), false, false, false, false, true, false);
                h03Var.d(!arrayList16.isEmpty());
                h03Var.getNotificationCenter().k(25, new Object[0]);
                break;
            case 28:
                h03 h03Var2 = (h03) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i20);
                    boolean z6 = z5;
                    if (user2.contact) {
                        e03 e03Var = (e03) h03Var2.d0.get(user2.phone);
                        z6 = z5;
                        if (e03Var != null) {
                            String a2 = e03.a(e03Var.i, e03Var.j);
                            String a3 = e03.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (e03Var.m == null) {
                                e03Var.m = user;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) h03Var2.f0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        h03Var2.f0.put(a3, arrayList18);
                                        h03Var2.g0.add(a3);
                                    }
                                    arrayList18.add(e03Var);
                                    ArrayList arrayList19 = (ArrayList) h03Var2.f0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof e03) {
                                                    e03 e03Var2 = (e03) obj;
                                                    if (e03Var2.a == e03Var.a) {
                                                        if (arrayList19.remove(e03Var2) && arrayList19.isEmpty()) {
                                                            h03Var2.f0.remove(a2);
                                                            h03Var2.g0.remove(a2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z6 = true;
                            }
                        }
                    }
                    if (user2.contact && h03Var2.j0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        h03Var2.i0.add(tL_contact3);
                        h03Var2.j0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z5 = z6;
                }
                h03Var2.d(true);
                if (z5) {
                    h03Var2.E(h03Var2.f0, h03Var2.g0, h03Var2.h0, false);
                }
                h03Var2.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                h03 h03Var3 = (h03) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                Vector vector = (Vector) this.d;
                editor.remove("needGetStatuses").commit();
                if (!vector.objects.isEmpty()) {
                    ArrayList arrayList20 = new ArrayList();
                    ArrayList arrayList21 = vector.objects;
                    int size5 = arrayList21.size();
                    int i22 = 0;
                    while (i22 < size5) {
                        Object obj2 = arrayList21.get(i22);
                        i22++;
                        TLRPC.TL_user tL_user = new TLRPC.TL_user();
                        TLRPC.TL_contactStatus tL_contactStatus = (TLRPC.TL_contactStatus) obj2;
                        if (tL_contactStatus != null) {
                            TLRPC.UserStatus userStatus = tL_contactStatus.status;
                            if (userStatus instanceof TLRPC.TL_userStatusRecently) {
                                userStatus.expires = userStatus.by_me ? -1000 : -100;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastWeek) {
                                userStatus.expires = userStatus.by_me ? -1001 : -101;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastMonth) {
                                userStatus.expires = userStatus.by_me ? -1002 : -102;
                            }
                            TLRPC.User b23 = h03Var3.getMessagesController().b2(Long.valueOf(tL_contactStatus.user_id));
                            if (b23 != null) {
                                b23.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList20.add(tL_user);
                        }
                    }
                    h03Var3.getMessagesStorage().q2(arrayList20, true);
                }
                v28 notificationCenter = h03Var3.getNotificationCenter();
                int i23 = cq7.A5;
                notificationCenter.k(2, 4);
                break;
        }
    }

    public /* synthetic */ hr1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
