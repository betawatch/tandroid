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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jr1(dyc dycVar, TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.b = dycVar;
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
        w02 w02Var;
        Editable text;
        boolean z2;
        qrb qrbVar;
        b73 b73Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        mv6 mv6Var;
        mv6 mv6Var2;
        int i2;
        ArrayList arrayList4;
        mv6 mv6Var3;
        int size;
        int i3;
        TLRPC.Chat chat;
        mv6 mv6Var4;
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
                ((yx1) this.b).B9((TLRPC.TL_error) this.c, (TLMethod_messages_editMessage) this.d);
                break;
            case 1:
                yx1 yx1Var = (yx1) this.b;
                et7 et7Var = (et7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                yx1Var.f = et7Var.i0(yx1Var.h.user_id);
                countDownLatch.countDown();
                break;
            case 2:
                zv1 zv1Var = (zv1) this.b;
                TLObject tLObject = (TLObject) this.c;
                fi7 fi7Var = (fi7) this.d;
                aw1 aw1Var = zv1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    gw1 gw1Var = aw1Var.a;
                    yx1 yx1Var2 = gw1Var.U;
                    gw1Var.U.getMessagesController().o4(tL_photos_photo.users, false);
                    TLRPC.User a2 = yx1Var2.getMessagesController().a2(Long.valueOf(yx1Var2.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && a2 != null) {
                        qq8.a(fi7Var.k.action.photo, a2, false);
                        yx1Var2.getUserConfig().v(a2);
                        yx1Var2.getUserConfig().u(true);
                        z = false;
                        d61.b0(yx1Var2).V(Collections.singletonList(a2), cn.W2(xo6.M0(2131754172, null)), cn.R2(xo6.M0(2131754173, null), -1, 0, new zq1(zv1Var, (byte) 9), null), null).j();
                        fi7Var.q = z;
                        break;
                    }
                }
                z = false;
                fi7Var.q = z;
            case 3:
                ix1 ix1Var = (ix1) this.b;
                eg2 eg2Var = (eg2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                yx1 yx1Var3 = ix1Var.a;
                if (yx1Var3.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || g41.b) && yx1Var3.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        yx1Var3.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        fi7 messageObject = eg2Var == null ? null : eg2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.a4();
                            tL_message.id = messageObject.i1();
                            tL_message.realId = messageObject.P1();
                            tL_message.dialog_id = fi7.E0(messageObject.k);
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
                            i = ((e) yx1Var3).currentAccount;
                            arrayList5.add(new fi7(i, tL_message, false, true));
                            MediaController.d0(yx1Var3.getParentActivity(), yx1Var3.getAccountInstance(), arrayList5, new uw1(ix1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 4:
                ((ix1) this.b).i((eg2) this.c, (TLRPC.User) this.d);
                break;
            case 5:
                ((ix1) this.b).h((eg2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 6:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && (w02Var = chatActivityEnterView.I0) != null && (text = w02Var.getText()) != null) {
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
                        cn.h3(new my1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 7:
                n02 n02Var = (n02) this.b;
                g5b g5bVar = (g5b) this.c;
                nqa nqaVar = (nqa) this.d;
                g5bVar.getViewTreeObserver().removeOnDrawListener(n02Var);
                nqaVar.a.setHideAvatar(true);
                break;
            case 8:
                vad vadVar = (vad) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                h12 h12Var = (h12) this.d;
                RectF rectF = new RectF();
                rectF.set(vadVar.T1);
                if (!rectF.isEmpty()) {
                    vadVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (h12Var.getLeft() != round || h12Var.getTop() != round2 || h12Var.getWidth() != round3 || h12Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h12Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        h12Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 9:
                z12 z12Var = (z12) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = z12Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            a27 a27Var = new a27(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(a27Var);
                            cn.g3(new jr1(z12Var, arrayList6, file, (byte) 10));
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
                ((z12) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 11:
                a52 a52Var = (a52) this.b;
                rp rpVar = (rp) this.c;
                a52 a52Var2 = (a52) this.d;
                a52Var.y = null;
                a52Var.U3 = null;
                rpVar.e();
                a52Var.H = (byte) 0;
                if (a52Var2 != null) {
                    a52Var2.a();
                }
                j38.e().k(j38.m1, 512);
                break;
            case 12:
                String str6 = (String) this.b;
                String[] strArr = (String[]) this.c;
                dyc dycVar = (dyc) this.d;
                if (TextUtils.equals(str6, strArr[0])) {
                    uc6 a = uc6.a(str6, cn.M(26.0f), false);
                    if (a == null) {
                        a = uc6.a(xo6.M0(2131753960, null), cn.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cn.g3(new xn7((Object) dycVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    break;
                }
                break;
            case 13:
                ub2 ub2Var = (ub2) this.b;
                qrb[] qrbVarArr = (qrb[]) this.c;
                View view = (View) this.d;
                if (ub2Var.c == qrbVarArr[0]) {
                    if (!o2d.c() || (b73Var = (qrbVar = qrbVarArr[0]).f) == null || (!DictationAsr.S((ft3) b73Var.b) && !DictationAsr.N((ft3) qrbVar.f.b))) {
                        vb2.e(view);
                        break;
                    } else if (!ub2Var.e) {
                        ub2Var.e = true;
                        qrbVarArr[0].t(0L, 0L, new bb7(ub2Var, qrbVarArr, view, false, (byte) 23));
                        break;
                    }
                }
                break;
            case 14:
                jd2 jd2Var = (jd2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    jd2Var.C0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    jd2Var.getMessagesStorage().A1(jd2Var.C0.invitesCount, jd2Var.A0);
                    jd2Var.C0(false, false);
                    break;
                }
                break;
            case 15:
                se2 se2Var = (se2) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                se2Var.getClass();
                String lowerCase = str7.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    cn.g3(new jr1(se2Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = xo6.D0().S0(lowerCase, true, false);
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
                        String S02 = xo6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str8 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str9 = strArr2[i9];
                                if (lowerCase2.startsWith(str9) || dg9.t(str3, str9, lowerCase2) || (S02 != null && (S02.startsWith(str9) || dg9.t(str3, str9, S02)))) {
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
                    cn.g3(new jr1(se2Var, arrayList8, arrayList9, (byte) 16));
                    break;
                }
                break;
            case 16:
                ((se2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 17:
                gf2 gf2Var = (gf2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (gf2Var.A.remove(arrayList12.get(i12))) {
                        gf2Var.d((vp9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    gf2Var.G();
                }
                gf2Var.K.removeAll(arrayList11);
                break;
            case 18:
                gf2 gf2Var2 = (gf2) this.b;
                View view2 = (View) this.c;
                vp9 vp9Var = (vp9) this.d;
                view2.setVisibility(0);
                if (gf2Var2.A.remove(vp9Var)) {
                    gf2Var2.d(vp9Var);
                    gf2Var2.G();
                }
                gf2Var2.K.remove(view2);
                break;
            case 19:
                aj2 aj2Var = (aj2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                k8c k8cVar = (k8c) this.d;
                HashMap hashMap = aj2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String t = ok4.t(null, wallPaper.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, k8cVar);
                        ok4.I(k8cVar.I).a0(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    k8cVar.f = true;
                    break;
                }
                break;
            case 20:
                qk2 qk2Var = (qk2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                mv6 mv6Var5 = qk2Var.O;
                mv6 mv6Var6 = qk2Var.P;
                int i13 = qk2Var.h1;
                mv6 mv6Var7 = qk2Var.N;
                int i14 = qk2Var.R;
                ArrayList arrayList15 = qk2Var.I;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    TLMethod_channels_getParticipants tLMethod_channels_getParticipants = (TLMethod_channels_getParticipants) arrayList13.get(i16);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i16);
                    if (tLMethod_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        mv6Var = mv6Var7;
                    } else {
                        if (i14 == i5) {
                            i2 = i5;
                            mv6Var2 = mv6Var7;
                            qk2Var.getMessagesController().X3(qk2Var.Q, tL_channels_channelParticipants);
                        } else {
                            mv6Var2 = mv6Var7;
                            i2 = i5;
                        }
                        qk2Var.getMessagesController().o4(tL_channels_channelParticipants.users, z3);
                        qk2Var.getMessagesController().h4(tL_channels_channelParticipants.chats, z3);
                        long e = qk2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r11 = z3;
                            while (true) {
                                if (r11 < tL_channels_channelParticipants.participants.size()) {
                                    if (fi7.F1(tL_channels_channelParticipants.participants.get(r11).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r11);
                                    } else {
                                        r11++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            qk2Var.n1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tLMethod_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = qk2Var.K;
                                mv6Var3 = mv6Var6;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = qk2Var.J;
                                mv6Var3 = mv6Var5;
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
                                        mv6Var3.k(fi7.F1(channelParticipant.peer), channelParticipant);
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
                                                long F1 = fi7.F1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (mv6Var6.f(F1) == null && mv6Var5.f(F1) == null && !(i13 == i2 && F1 > 0 && uwc.z(qk2Var.getMessagesController().a2(Long.valueOf(F1))))) {
                                                    mv6Var4 = mv6Var2;
                                                } else {
                                                    arrayList15.remove(i17);
                                                    mv6Var4 = mv6Var2;
                                                    mv6Var4.l(F1);
                                                    i17--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                mv6Var4 = mv6Var2;
                                            }
                                            i17++;
                                            mv6Var2 = mv6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    mv6Var = mv6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = qk2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = qk2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new wj2(qk2Var, qk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            tk4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            mv6Var2.b();
                        }
                        arrayList4 = arrayList15;
                        mv6Var3 = mv6Var2;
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
                    mv6Var7 = mv6Var;
                    arrayList13 = arrayList2;
                    i4 = 2;
                    i5 = 1;
                    z3 = false;
                }
                if (i14 != i4 || qk2Var.n1 <= 0) {
                    mk2 mk2Var = qk2Var.a;
                    qk2Var.K0(mk2Var != null ? mk2Var.d.g1 : 0);
                    qk2Var.T = false;
                    qk2Var.U = true;
                    c5b c5bVar = qk2Var.f;
                    if (c5bVar != null) {
                        c5bVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                qk2Var.N0();
                mk2 mk2Var2 = qk2Var.a;
                if (mk2Var2 != null) {
                    ew ewVar = qk2Var.c;
                    ewVar.a2 = qk2Var.E1;
                    ewVar.b2 = false;
                    mk2Var2.f();
                    omb ombVar = qk2Var.b;
                    if (ombVar != null && qk2Var.a.d.g1 == 0 && qk2Var.U) {
                        ombVar.e(false, true);
                    }
                }
                qk2Var.resumeDelayedFragmentAnimation();
                break;
            case 21:
                sk2 sk2Var = (sk2) this.b;
                ied.T0(sk2Var.getContext(), sk2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (rk2) this.d, sk2Var.getResourcesProvider());
                break;
            case 22:
                uk2 uk2Var = (uk2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                y61.a(uk2Var.a).b();
                uk2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e T = LaunchActivity.T();
                if (T != null) {
                    d61.b0(T).Q(R.raw.contact_check, 36, xo6.a0(null, null, 2131752727, uwc.r(uk2Var.S1))).j();
                    break;
                }
                break;
            case 23:
                SpannableString spannableString = (SpannableString) this.b;
                ct4 ct4Var = (ct4) this.c;
                jj2 jj2Var = (jj2) this.d;
                cp2.a(spannableString, 0, spannableString.length(), (of6) ct4Var.b);
                jj2Var.run();
                break;
            case 24:
                SpannableString spannableString2 = (SpannableString) this.b;
                ct4 ct4Var2 = (ct4) this.c;
                st2 st2Var = (st2) this.d;
                cp2.a(spannableString2, 0, spannableString2.length(), (of6) ct4Var2.b);
                st2Var.a(spannableString2);
                break;
            case 25:
                ayc.c0(((ib7) this.c).l, new ke2((bb7) this.b, (tx2) this.d, b2));
                break;
            case 26:
                ((dyc) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            case 27:
                j03 j03Var = (j03) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (j03Var.j0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        j03Var.i0.add(tL_contact);
                        j03Var.j0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) j03Var.j0.get(l);
                    if (tL_contact2 != null) {
                        j03Var.i0.remove(tL_contact2);
                        j03Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    j03Var.N();
                    Utilities.h.b(new yz2(j03Var, new ArrayList(j03Var.i0), false ? 1 : 0));
                }
                j03Var.F(j03.q(j03Var.c0), false, false, false, false, true, false);
                j03Var.d(!arrayList16.isEmpty());
                j03Var.getNotificationCenter().k(25, new Object[0]);
                break;
            case 28:
                j03 j03Var2 = (j03) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i20);
                    boolean z6 = z5;
                    if (user2.contact) {
                        g03 g03Var = (g03) j03Var2.d0.get(user2.phone);
                        z6 = z5;
                        if (g03Var != null) {
                            String a3 = g03.a(g03Var.i, g03Var.j);
                            String a4 = g03.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (g03Var.m == null) {
                                g03Var.m = user;
                                if (!a3.equals(a4)) {
                                    ArrayList arrayList18 = (ArrayList) j03Var2.f0.get(a4);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        j03Var2.f0.put(a4, arrayList18);
                                        j03Var2.g0.add(a4);
                                    }
                                    arrayList18.add(g03Var);
                                    ArrayList arrayList19 = (ArrayList) j03Var2.f0.get(a3);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof g03) {
                                                    g03 g03Var2 = (g03) obj;
                                                    if (g03Var2.a == g03Var.a) {
                                                        if (arrayList19.remove(g03Var2) && arrayList19.isEmpty()) {
                                                            j03Var2.f0.remove(a3);
                                                            j03Var2.g0.remove(a3);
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
                    if (user2.contact && j03Var2.j0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        j03Var2.i0.add(tL_contact3);
                        j03Var2.j0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z5 = z6;
                }
                j03Var2.d(true);
                if (z5) {
                    j03Var2.E(j03Var2.f0, j03Var2.g0, j03Var2.h0, false);
                }
                j03Var2.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                j03 j03Var3 = (j03) this.b;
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
                            TLRPC.User a22 = j03Var3.getMessagesController().a2(Long.valueOf(tL_contactStatus.user_id));
                            if (a22 != null) {
                                a22.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList20.add(tL_user);
                        }
                    }
                    j03Var3.getMessagesStorage().q2(arrayList20, true);
                }
                j38 notificationCenter = j03Var3.getNotificationCenter();
                int i23 = pq7.A5;
                notificationCenter.k(2, 4);
                break;
        }
    }

    public /* synthetic */ jr1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
