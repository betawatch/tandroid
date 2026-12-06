// default package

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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class to1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ to1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x036d, code lost:
    
        if (ijc.z(r1.getMessagesController().X1(java.lang.Long.valueOf(r5))) == false) goto L127;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x031a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42, types: [int] */
    /* JADX WARN: Type inference failed for: r9v45 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        az1 az1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        qm6 qm6Var;
        int i2;
        qm6 qm6Var2;
        ArrayList arrayList4;
        int size;
        int i3;
        TLRPC.Chat chat;
        qm6 qm6Var3;
        String str2 = "";
        String str3 = " ";
        byte b = 25;
        String str4 = null;
        int i4 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                gw1 gw1Var = (gw1) this.b;
                o1a o1aVar = (o1a) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                o1aVar.dismiss();
                gw1Var.presentFragment(ProfileActivity.a3(user.id));
                break;
            case 1:
                gw1 gw1Var2 = (gw1) this.b;
                sy5 sy5Var = (sy5) this.c;
                String str5 = (String) this.d;
                sy5Var.v();
                kq7 kq7Var = new kq7(gw1Var2, gw1Var2.getParentActivity());
                kq7Var.C0(str5, false);
                kq7Var.show();
                break;
            case 2:
                ((gw1) this.b).m9((TLObject) this.c, (TLRPC.User) this.d);
                break;
            case 3:
                ((gw1) this.b).u9((TLRPC.TL_error) this.c, (TLRPC.TL_messages_editMessage) this.d);
                break;
            case 4:
                gw1 gw1Var3 = (gw1) this.b;
                gk7 gk7Var = (gk7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                gw1Var3.f = gk7Var.i0(gw1Var3.h.user_id);
                countDownLatch.countDown();
                break;
            case 5:
                ju1 ju1Var = (ju1) this.b;
                TLObject tLObject = (TLObject) this.c;
                k97 k97Var = (k97) this.d;
                ku1 ku1Var = ju1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    pu1 pu1Var = ku1Var.a;
                    gw1 gw1Var4 = pu1Var.R;
                    pu1Var.R.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = gw1Var4.getMessagesController().X1(Long.valueOf(gw1Var4.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        jg8.a(k97Var.k.action.photo, X1, false);
                        gw1Var4.getUserConfig().v(X1);
                        gw1Var4.getUserConfig().u(true);
                        z = false;
                        h41.b0(gw1Var4).V(Collections.singletonList(X1), ul.U2(fg6.M0(2131754204, null)), ul.P2(fg6.M0(2131754205, null), -1, 0, new hp1(ju1Var, (byte) 8), null), null).j();
                        k97Var.q = z;
                        break;
                    }
                }
                z = false;
                k97Var.q = z;
            case 6:
                qv1 qv1Var = (qv1) this.b;
                qd2 qd2Var = (qd2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                gw1 gw1Var5 = qv1Var.a;
                if (gw1Var5.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || j21.b) && gw1Var5.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        gw1Var5.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        k97 messageObject = qd2Var == null ? null : qd2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.P3();
                            tL_message.id = messageObject.f1();
                            tL_message.realId = messageObject.M1();
                            tL_message.dialog_id = k97.B0(messageObject.k);
                            TLRPC.Message message = messageObject.k;
                            tL_message.peer_id = message.peer_id;
                            tL_message.from_id = message.from_id;
                            tL_message.date = message.date;
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = document;
                            int i5 = tL_message.flags;
                            tL_message.flags = i5 | 512;
                            if (tL_message.from_id != null) {
                                tL_message.flags = i5 | 768;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            i = ((e) gw1Var5).currentAccount;
                            arrayList5.add(new k97(i, tL_message, false, true));
                            MediaController.i0(gw1Var5.getParentActivity(), gw1Var5.getAccountInstance(), arrayList5, new dv1(qv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((qv1) this.b).j((qd2) this.c, (TLRPC.User) this.d);
                break;
            case 8:
                ((qv1) this.b).i((qd2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                int i6 = ChatActivityEnterView.W7;
                if (!chatActivityEnterView.N2 && (az1Var = chatActivityEnterView.F0) != null && (text = az1Var.getText()) != null) {
                    int length = text.length();
                    if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                        str2 = " ";
                    }
                    String concat = str2.concat(str6);
                    chatActivityEnterView.s1 = true;
                    chatActivityEnterView.R6 = false;
                    text.insert(length, concat);
                    chatActivityEnterView.F0.setSelection(text.length());
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        chatActivityEnterView.n1();
                        ul.f3(new tw1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 10:
                qy1 qy1Var = (qy1) this.b;
                lta ltaVar = (lta) this.c;
                efa efaVar = (efa) this.d;
                ltaVar.getViewTreeObserver().removeOnDrawListener(qy1Var);
                efaVar.a.setHideAvatar(true);
                break;
            case 11:
                kvc kvcVar = (kvc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                lz1 lz1Var = (lz1) this.d;
                RectF rectF = new RectF();
                rectF.set(kvcVar.O1);
                if (!rectF.isEmpty()) {
                    kvcVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (lz1Var.getLeft() != round || lz1Var.getTop() != round2 || lz1Var.getWidth() != round3 || lz1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        lz1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 12:
                d02 d02Var = (d02) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = d02Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            ct6 ct6Var = new ct6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(ct6Var);
                            ul.e3(new to1(d02Var, arrayList6, file, (byte) 13));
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
            case 13:
                ((d02) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 14:
                b32 b32Var = (b32) this.b;
                io ioVar = (io) this.c;
                b32 b32Var2 = (b32) this.d;
                b32Var.y = null;
                b32Var.R3 = null;
                ioVar.e();
                b32Var.E = (byte) 0;
                if (b32Var2 != null) {
                    b32Var2.a();
                }
                yt7.e().k(yt7.m1, 512);
                break;
            case 15:
                String str7 = (String) this.b;
                String[] strArr = (String[]) this.c;
                fkc fkcVar = (fkc) this.d;
                if (TextUtils.equals(str7, strArr[0])) {
                    c46 a = c46.a(str7, ul.M(26.0f), false);
                    if (a == null) {
                        a = c46.a(fg6.M0(2131753992, null), ul.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ul.e3(new we7((Object) fkcVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 16:
                za2 za2Var = (za2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    za2Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    za2Var.getMessagesStorage().y1(za2Var.y0.invitesCount, za2Var.w0);
                    za2Var.u0(false, false);
                    break;
                }
                break;
            case 17:
                gc2 gc2Var = (gc2) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                gc2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b2 = 18;
                if (lowerCase.length() == 0) {
                    ul.e3(new to1(gc2Var, new ArrayList(), new ArrayList(), b2));
                    break;
                } else {
                    String S0 = fg6.D0().S0(lowerCase, true, false);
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
                        String S02 = fg6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str10 = strArr2[i9];
                                if (lowerCase2.startsWith(str10) || to9.t(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || to9.t(str3, str10, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str11 = chat2.username;
                                    if (str11 == null || !str11.startsWith(str10)) {
                                        ArrayList<TLRPC.TL_username> arrayList10 = chat2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i10 = 0;
                                            while (i10 < chat2.usernames.size()) {
                                                TLRPC.TL_username tL_username = chat2.usernames.get(i10);
                                                str = str3;
                                                if (tL_username.active && tL_username.username.startsWith(str10)) {
                                                    str9 = tL_username.username;
                                                } else {
                                                    i10++;
                                                    str3 = str;
                                                }
                                            }
                                        }
                                        str = str3;
                                    } else {
                                        str9 = chat2.username;
                                        arrayList = arrayList7;
                                        str = str3;
                                    }
                                    c = 2;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList9.add(ul.s0(chat2.title, null, str10));
                                    } else {
                                        arrayList9.add(ul.s0(f10.i("@", str9), null, "@" + str10));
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
                    ul.e3(new to1(gc2Var, arrayList8, arrayList9, (byte) 18));
                    break;
                }
                break;
            case 18:
                ((gc2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 19:
                uc2 uc2Var = (uc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (uc2Var.A.remove(arrayList12.get(i12))) {
                        uc2Var.d((ef9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    uc2Var.G();
                }
                uc2Var.K.removeAll(arrayList11);
                break;
            case 20:
                uc2 uc2Var2 = (uc2) this.b;
                View view = (View) this.c;
                ef9 ef9Var = (ef9) this.d;
                view.setVisibility(0);
                if (uc2Var2.A.remove(ef9Var)) {
                    uc2Var2.d(ef9Var);
                    uc2Var2.G();
                }
                uc2Var2.K.remove(view);
                break;
            case 21:
                hg2 hg2Var = (hg2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                rvb rvbVar = (rvb) this.d;
                HashMap hashMap = hg2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String s = df4.s(null, wallPaper.document);
                    if (!hashMap.containsKey(s)) {
                        hashMap.put(s, rvbVar);
                        df4.H(rvbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    rvbVar.f = true;
                    break;
                }
                break;
            case 22:
                wh2 wh2Var = (wh2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                qm6 qm6Var4 = wh2Var.L;
                qm6 qm6Var5 = wh2Var.M;
                int i13 = wh2Var.e1;
                qm6 qm6Var6 = wh2Var.K;
                int i14 = wh2Var.O;
                ArrayList arrayList15 = wh2Var.F;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) arrayList13.get(i16);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i16);
                    if (tL_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                    } else {
                        if (i14 == i4) {
                            i2 = i4;
                            qm6Var = qm6Var4;
                            wh2Var.getMessagesController().T3(wh2Var.N, tL_channels_channelParticipants);
                        } else {
                            qm6Var = qm6Var4;
                            i2 = i4;
                        }
                        wh2Var.getMessagesController().k4(tL_channels_channelParticipants.users, z3);
                        wh2Var.getMessagesController().d4(tL_channels_channelParticipants.chats, z3);
                        long e = wh2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r9 = z3;
                            while (true) {
                                if (r9 < tL_channels_channelParticipants.participants.size()) {
                                    if (k97.C1(tL_channels_channelParticipants.participants.get(r9).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r9);
                                    } else {
                                        r9++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            wh2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = wh2Var.H;
                                qm6Var2 = qm6Var5;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = wh2Var.G;
                                qm6Var2 = qm6Var;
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
                                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants2 = tL_channels_channelParticipants;
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        qm6Var2.k(k97.C1(channelParticipant.peer), channelParticipant);
                                    }
                                    i3++;
                                    arrayList14 = arrayList3;
                                    tL_channels_channelParticipants = tL_channels_channelParticipants2;
                                    e = j;
                                } else {
                                    int size2 = arrayList4.size() + i15;
                                    if (i14 == 2) {
                                        int size3 = arrayList15.size();
                                        int i17 = 0;
                                        while (i17 < size3) {
                                            TLObject tLObject4 = (TLObject) arrayList15.get(i17);
                                            if (tLObject4 instanceof TLRPC.ChannelParticipant) {
                                                long C1 = k97.C1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (qm6Var5.f(C1) == null) {
                                                    qm6Var3 = qm6Var;
                                                    if (qm6Var3.f(C1) == null) {
                                                        if (i13 == i2) {
                                                            if (C1 > 0) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    qm6Var3 = qm6Var;
                                                }
                                                arrayList15.remove(i17);
                                                qm6Var6.l(C1);
                                                i17--;
                                                size3--;
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                qm6Var3 = qm6Var;
                                            }
                                            i17++;
                                            qm6Var = qm6Var3;
                                            i2 = 1;
                                        }
                                    }
                                    qm6Var4 = qm6Var;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = wh2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = wh2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new ch2(wh2Var, wh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new va((byte) 26));
                                        } catch (Exception e2) {
                                            if4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            qm6Var6.b();
                        }
                        qm6Var2 = qm6Var6;
                        arrayList4 = arrayList15;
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
                            tL_channels_channelParticipants = tL_channels_channelParticipants2;
                            e = j;
                        }
                    }
                    i16++;
                    arrayList13 = arrayList2;
                    arrayList14 = arrayList3;
                    i4 = 1;
                    z3 = false;
                }
                if (i14 != 2 || wh2Var.k1 <= 0) {
                    sh2 sh2Var = wh2Var.a;
                    wh2Var.C0(sh2Var != null ? sh2Var.d.d1 : 0);
                    wh2Var.Q = false;
                    wh2Var.R = true;
                    hta htaVar = wh2Var.f;
                    if (htaVar != null) {
                        htaVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                wh2Var.F0();
                sh2 sh2Var2 = wh2Var.a;
                if (sh2Var2 != null) {
                    xu xuVar = wh2Var.c;
                    xuVar.X1 = wh2Var.B1;
                    xuVar.Y1 = false;
                    sh2Var2.f();
                    pab pabVar = wh2Var.b;
                    if (pabVar != null && wh2Var.a.d.d1 == 0 && wh2Var.R) {
                        pabVar.e(false, true);
                    }
                }
                wh2Var.resumeDelayedFragmentAnimation();
                break;
            case 23:
                yh2 yh2Var = (yh2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                c51.a(yh2Var.a).b();
                yh2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    h41.b0(S).Q(R.raw.contact_check, 36, fg6.a0(null, null, 2131752758, ijc.r(yh2Var.P1))).j();
                    break;
                }
                break;
            case 24:
                SpannableString spannableString = (SpannableString) this.b;
                et4 et4Var = (et4) this.c;
                qg2 qg2Var = (qg2) this.d;
                hm2.a(spannableString, 0, spannableString.length(), (v66) et4Var.b);
                qg2Var.run();
                break;
            case 25:
                SpannableString spannableString2 = (SpannableString) this.b;
                et4 et4Var2 = (et4) this.c;
                uq2 uq2Var = (uq2) this.d;
                hm2.a(spannableString2, 0, spannableString2.length(), (v66) et4Var2.b);
                uq2Var.a(spannableString2);
                break;
            case 26:
                dkc.X(((m27) this.c).l, new cc2((f27) this.b, (uu2) this.d, b));
                break;
            case 27:
                ((fkc) this.b).a((TLRPC.Updates) this.c, (TLRPC.TL_error) this.d);
                break;
            case 28:
                nx2 nx2Var = (nx2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (nx2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        nx2Var.f0.add(tL_contact);
                        nx2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) nx2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        nx2Var.f0.remove(tL_contact2);
                        nx2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    nx2Var.N();
                    Utilities.h.b(new bx2(nx2Var, new ArrayList(nx2Var.f0), false ? 1 : 0));
                }
                nx2Var.F(nx2.q(nx2Var.Z), false, false, false, false, true, false);
                nx2Var.d(!arrayList16.isEmpty());
                nx2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                nx2 nx2Var2 = (nx2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user3 = updates.users.get(i20);
                    boolean z6 = z5;
                    if (user3.contact) {
                        kx2 kx2Var = (kx2) nx2Var2.a0.get(user3.phone);
                        z6 = z5;
                        if (kx2Var != null) {
                            String a2 = kx2.a(kx2Var.i, kx2Var.j);
                            String a3 = kx2.a(user2.first_name, user2.last_name);
                            z6 = z5;
                            if (kx2Var.m == null) {
                                kx2Var.m = user2;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) nx2Var2.c0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        nx2Var2.c0.put(a3, arrayList18);
                                        nx2Var2.d0.add(a3);
                                    }
                                    arrayList18.add(kx2Var);
                                    ArrayList arrayList19 = (ArrayList) nx2Var2.c0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof kx2) {
                                                    kx2 kx2Var2 = (kx2) obj;
                                                    if (kx2Var2.a == kx2Var.a) {
                                                        if (arrayList19.remove(kx2Var2) && arrayList19.isEmpty()) {
                                                            nx2Var2.c0.remove(a2);
                                                            nx2Var2.d0.remove(a2);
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
                    if (user3.contact && nx2Var2.g0.get(Long.valueOf(user3.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user3.id;
                        nx2Var2.f0.add(tL_contact3);
                        nx2Var2.g0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z5 = z6;
                }
                nx2Var2.d(true);
                if (z5) {
                    nx2Var2.E(nx2Var2.c0, nx2Var2.d0, nx2Var2.e0, false);
                }
                nx2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }
}
