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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ko1(String str, String[] strArr, jic jicVar) {
        this.a = (byte) 15;
        this.d = str;
        this.b = strArr;
        this.c = jicVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x036d, code lost:
    
        if (mhc.z(r1.getMessagesController().X1(java.lang.Long.valueOf(r5))) == false) goto L127;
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
        wy1 wy1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        bm6 bm6Var;
        int i2;
        bm6 bm6Var2;
        ArrayList arrayList4;
        int size;
        int i3;
        TLRPC.Chat chat;
        bm6 bm6Var3;
        String str2 = "";
        String str3 = " ";
        byte b = 25;
        String str4 = null;
        int i4 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                cw1 cw1Var = (cw1) this.b;
                dy5 dy5Var = (dy5) this.c;
                String str5 = (String) this.d;
                dy5Var.v();
                up7 up7Var = new up7(cw1Var, cw1Var.getParentActivity());
                up7Var.C0(str5, false);
                up7Var.show();
                break;
            case 1:
                ((cw1) this.b).q8((wj) this.c, (Runnable) this.d);
                break;
            case 2:
                ((cw1) this.b).m9((TLObject) this.c, (TLRPC.User) this.d);
                break;
            case 3:
                ((cw1) this.b).u9((TLRPC.TL_error) this.c, (TLRPC.TL_messages_editMessage) this.d);
                break;
            case 4:
                cw1 cw1Var2 = (cw1) this.b;
                pj7 pj7Var = (pj7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                cw1Var2.f = pj7Var.i0(cw1Var2.h.user_id);
                countDownLatch.countDown();
                break;
            case 5:
                fu1 fu1Var = (fu1) this.b;
                TLObject tLObject = (TLObject) this.c;
                u87 u87Var = (u87) this.d;
                gu1 gu1Var = fu1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    lu1 lu1Var = gu1Var.a;
                    cw1 cw1Var3 = lu1Var.R;
                    lu1Var.R.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = cw1Var3.getMessagesController().X1(Long.valueOf(cw1Var3.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        ue8.a(u87Var.k.action.photo, X1, false);
                        cw1Var3.getUserConfig().v(X1);
                        cw1Var3.getUserConfig().u(true);
                        z = false;
                        c41.b0(cw1Var3).V(Collections.singletonList(X1), pl.U2(qf6.M0(2131754204, null)), pl.P2(qf6.M0(2131754205, null), -1, 0, new cp1(fu1Var, (byte) 8), null), null).j();
                        u87Var.q = z;
                        break;
                    }
                }
                z = false;
                u87Var.q = z;
            case 6:
                mv1 mv1Var = (mv1) this.b;
                md2 md2Var = (md2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                cw1 cw1Var4 = mv1Var.a;
                if (cw1Var4.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || e21.b) && cw1Var4.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        cw1Var4.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        u87 messageObject = md2Var == null ? null : md2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.P3();
                            tL_message.id = messageObject.f1();
                            tL_message.realId = messageObject.M1();
                            tL_message.dialog_id = u87.B0(messageObject.k);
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
                            i = ((e) cw1Var4).currentAccount;
                            arrayList5.add(new u87(i, tL_message, false, true));
                            MediaController.i0(cw1Var4.getParentActivity(), cw1Var4.getAccountInstance(), arrayList5, new zu1(mv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((mv1) this.b).k((md2) this.c, (TLRPC.User) this.d);
                break;
            case 8:
                ((mv1) this.b).j((md2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                int i6 = ChatActivityEnterView.Y7;
                if (!chatActivityEnterView.N2 && (wy1Var = chatActivityEnterView.F0) != null && (text = wy1Var.getText()) != null) {
                    int length = text.length();
                    if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                        str2 = " ";
                    }
                    String concat = str2.concat(str6);
                    chatActivityEnterView.s1 = true;
                    chatActivityEnterView.T6 = false;
                    text.insert(length, concat);
                    chatActivityEnterView.F0.setSelection(text.length());
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        chatActivityEnterView.n1();
                        pl.f3(new pw1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 10:
                my1 my1Var = (my1) this.b;
                mra mraVar = (mra) this.c;
                mda mdaVar = (mda) this.d;
                mraVar.getViewTreeObserver().removeOnDrawListener(my1Var);
                mdaVar.a.setHideAvatar(true);
                break;
            case 11:
                otc otcVar = (otc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                hz1 hz1Var = (hz1) this.d;
                RectF rectF = new RectF();
                rectF.set(otcVar.O1);
                if (!rectF.isEmpty()) {
                    otcVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (hz1Var.getLeft() != round || hz1Var.getTop() != round2 || hz1Var.getWidth() != round3 || hz1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hz1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        hz1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 12:
                zz1 zz1Var = (zz1) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = zz1Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            ms6 ms6Var = new ms6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(ms6Var);
                            pl.e3(new ko1((Object) zz1Var, (Object) arrayList6, (Object) file, (byte) 13));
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
                ((zz1) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 14:
                x22 x22Var = (x22) this.b;
                co coVar = (co) this.c;
                x22 x22Var2 = (x22) this.d;
                x22Var.y = null;
                x22Var.R3 = null;
                coVar.e();
                x22Var.E = (byte) 0;
                if (x22Var2 != null) {
                    x22Var2.a();
                }
                es7.e().k(100, 512);
                break;
            case 15:
                String str7 = (String) this.d;
                String[] strArr = (String[]) this.b;
                jic jicVar = (jic) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    o36 a = o36.a(str7, pl.M(26.0f), false);
                    if (a == null) {
                        a = o36.a(qf6.M0(2131753992, null), pl.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pl.e3(new ie7((Object) jicVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 16:
                va2 va2Var = (va2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    va2Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    va2Var.getMessagesStorage().y1(va2Var.y0.invitesCount, va2Var.w0);
                    va2Var.u0(false, false);
                    break;
                }
                break;
            case 17:
                cc2 cc2Var = (cc2) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                cc2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b2 = 18;
                if (lowerCase.length() == 0) {
                    pl.e3(new ko1(cc2Var, new ArrayList(), new ArrayList(), b2));
                    break;
                } else {
                    String S0 = qf6.D0().S0(lowerCase, true, false);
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
                        String S02 = qf6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str10 = strArr2[i9];
                                if (lowerCase2.startsWith(str10) || ep9.s(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || ep9.s(str3, str10, S02)))) {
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
                                        arrayList9.add(pl.s0(chat2.title, null, str10));
                                    } else {
                                        arrayList9.add(pl.s0(a10.i("@", str9), null, "@" + str10));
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
                    pl.e3(new ko1((Object) cc2Var, (Object) arrayList8, (Object) arrayList9, (byte) 18));
                    break;
                }
                break;
            case 18:
                ((cc2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 19:
                qc2 qc2Var = (qc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (qc2Var.A.remove(arrayList12.get(i12))) {
                        qc2Var.d((pd9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    qc2Var.G();
                }
                qc2Var.K.removeAll(arrayList11);
                break;
            case 20:
                qc2 qc2Var2 = (qc2) this.b;
                View view = (View) this.c;
                pd9 pd9Var = (pd9) this.d;
                view.setVisibility(0);
                if (qc2Var2.A.remove(pd9Var)) {
                    qc2Var2.d(pd9Var);
                    qc2Var2.G();
                }
                qc2Var2.K.remove(view);
                break;
            case 21:
                dg2 dg2Var = (dg2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                vtb vtbVar = (vtb) this.d;
                HashMap hashMap = dg2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String s = qe4.s(null, wallPaper.document);
                    if (!hashMap.containsKey(s)) {
                        hashMap.put(s, vtbVar);
                        qe4.H(vtbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    vtbVar.f = true;
                    break;
                }
                break;
            case 22:
                sh2 sh2Var = (sh2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                bm6 bm6Var4 = sh2Var.L;
                bm6 bm6Var5 = sh2Var.M;
                int i13 = sh2Var.e1;
                bm6 bm6Var6 = sh2Var.K;
                int i14 = sh2Var.O;
                ArrayList arrayList15 = sh2Var.F;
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
                            bm6Var = bm6Var4;
                            sh2Var.getMessagesController().T3(sh2Var.N, tL_channels_channelParticipants);
                        } else {
                            bm6Var = bm6Var4;
                            i2 = i4;
                        }
                        sh2Var.getMessagesController().k4(tL_channels_channelParticipants.users, z3);
                        sh2Var.getMessagesController().d4(tL_channels_channelParticipants.chats, z3);
                        long e = sh2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r9 = z3;
                            while (true) {
                                if (r9 < tL_channels_channelParticipants.participants.size()) {
                                    if (u87.C1(tL_channels_channelParticipants.participants.get(r9).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r9);
                                    } else {
                                        r9++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            sh2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = sh2Var.H;
                                bm6Var2 = bm6Var5;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = sh2Var.G;
                                bm6Var2 = bm6Var;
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
                                        bm6Var2.k(u87.C1(channelParticipant.peer), channelParticipant);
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
                                                long C1 = u87.C1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (bm6Var5.f(C1) == null) {
                                                    bm6Var3 = bm6Var;
                                                    if (bm6Var3.f(C1) == null) {
                                                        if (i13 == i2) {
                                                            if (C1 > 0) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    bm6Var3 = bm6Var;
                                                }
                                                arrayList15.remove(i17);
                                                bm6Var6.l(C1);
                                                i17--;
                                                size3--;
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                bm6Var3 = bm6Var;
                                            }
                                            i17++;
                                            bm6Var = bm6Var3;
                                            i2 = 1;
                                        }
                                    }
                                    bm6Var4 = bm6Var;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = sh2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = sh2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new yg2(sh2Var, sh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new ta((byte) 26));
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            bm6Var6.b();
                        }
                        bm6Var2 = bm6Var6;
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
                if (i14 != 2 || sh2Var.k1 <= 0) {
                    oh2 oh2Var = sh2Var.a;
                    sh2Var.C0(oh2Var != null ? oh2Var.d.d1 : 0);
                    sh2Var.Q = false;
                    sh2Var.R = true;
                    ira iraVar = sh2Var.f;
                    if (iraVar != null) {
                        iraVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                sh2Var.F0();
                oh2 oh2Var2 = sh2Var.a;
                if (oh2Var2 != null) {
                    su suVar = sh2Var.c;
                    suVar.X1 = sh2Var.B1;
                    suVar.Y1 = false;
                    oh2Var2.f();
                    t8b t8bVar = sh2Var.b;
                    if (t8bVar != null && sh2Var.a.d.d1 == 0 && sh2Var.R) {
                        t8bVar.e(false, true);
                    }
                }
                sh2Var.resumeDelayedFragmentAnimation();
                break;
            case 23:
                uh2 uh2Var = (uh2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                x41.a(uh2Var.a).b();
                uh2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    c41.b0(S).Q(R.raw.contact_check, 36, qf6.a0(null, null, 2131752757, mhc.r(uh2Var.P1))).j();
                    break;
                }
                break;
            case 24:
                SpannableString spannableString = (SpannableString) this.b;
                up4 up4Var = (up4) this.c;
                mg2 mg2Var = (mg2) this.d;
                dm2.a(spannableString, 0, spannableString.length(), (h66) up4Var.b);
                mg2Var.run();
                break;
            case 25:
                SpannableString spannableString2 = (SpannableString) this.b;
                up4 up4Var2 = (up4) this.c;
                qq2 qq2Var = (qq2) this.d;
                dm2.a(spannableString2, 0, spannableString2.length(), (h66) up4Var2.b);
                qq2Var.a(spannableString2);
                break;
            case 26:
                hic.X(((w17) this.c).l, new yb2((p17) this.b, (qu2) this.d, b));
                break;
            case 27:
                ((jic) this.b).a((TLRPC.Updates) this.c, (TLRPC.TL_error) this.d);
                break;
            case 28:
                jx2 jx2Var = (jx2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (jx2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        jx2Var.f0.add(tL_contact);
                        jx2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) jx2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        jx2Var.f0.remove(tL_contact2);
                        jx2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    jx2Var.N();
                    Utilities.h.b(new xw2(jx2Var, new ArrayList(jx2Var.f0), false ? 1 : 0));
                }
                jx2Var.F(jx2.q(jx2Var.Z), false, false, false, false, true, false);
                jx2Var.d(!arrayList16.isEmpty());
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                jx2 jx2Var2 = (jx2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i20);
                    boolean z6 = z5;
                    if (user2.contact) {
                        gx2 gx2Var = (gx2) jx2Var2.a0.get(user2.phone);
                        z6 = z5;
                        if (gx2Var != null) {
                            String a2 = gx2.a(gx2Var.i, gx2Var.j);
                            String a3 = gx2.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (gx2Var.m == null) {
                                gx2Var.m = user;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) jx2Var2.c0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        jx2Var2.c0.put(a3, arrayList18);
                                        jx2Var2.d0.add(a3);
                                    }
                                    arrayList18.add(gx2Var);
                                    ArrayList arrayList19 = (ArrayList) jx2Var2.c0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof gx2) {
                                                    gx2 gx2Var2 = (gx2) obj;
                                                    if (gx2Var2.a == gx2Var.a) {
                                                        if (arrayList19.remove(gx2Var2) && arrayList19.isEmpty()) {
                                                            jx2Var2.c0.remove(a2);
                                                            jx2Var2.d0.remove(a2);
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
                    if (user2.contact && jx2Var2.g0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        jx2Var2.f0.add(tL_contact3);
                        jx2Var2.g0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z5 = z6;
                }
                jx2Var2.d(true);
                if (z5) {
                    jx2Var2.E(jx2Var2.c0, jx2Var2.d0, jx2Var2.e0, false);
                }
                jx2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }

    public /* synthetic */ ko1(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    public /* synthetic */ ko1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
