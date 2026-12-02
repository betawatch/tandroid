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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ po1(ua2 ua2Var, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 16;
        this.b = ua2Var;
        this.c = tL_error;
        this.d = tLObject;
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
        vy1 vy1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        am6 am6Var;
        int i2;
        am6 am6Var2;
        ArrayList arrayList4;
        int size;
        int i3;
        TLRPC.Chat chat;
        am6 am6Var3;
        String str2 = "";
        String str3 = " ";
        byte b = 25;
        String str4 = null;
        int i4 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((bw1) this.b).m9((TLObject) this.d, (TLRPC.User) this.c);
                break;
            case 1:
                bw1 bw1Var = (bw1) this.b;
                wz9 wz9Var = (wz9) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                wz9Var.dismiss();
                bw1Var.presentFragment(ProfileActivity.Q2(user.id));
                break;
            case 2:
                bw1 bw1Var2 = (bw1) this.b;
                cy5 cy5Var = (cy5) this.d;
                String str5 = (String) this.c;
                cy5Var.v();
                up7 up7Var = new up7(bw1Var2, bw1Var2.getParentActivity());
                up7Var.C0(str5, false);
                up7Var.show();
                break;
            case 3:
                ((bw1) this.b).u9((TLRPC.TL_error) this.d, (TLRPC.TL_messages_editMessage) this.c);
                break;
            case 4:
                bw1 bw1Var3 = (bw1) this.b;
                pj7 pj7Var = (pj7) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                bw1Var3.f = pj7Var.i0(bw1Var3.h.user_id);
                countDownLatch.countDown();
                break;
            case 5:
                eu1 eu1Var = (eu1) this.b;
                TLObject tLObject = (TLObject) this.d;
                t87 t87Var = (t87) this.c;
                fu1 fu1Var = eu1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ku1 ku1Var = fu1Var.a;
                    bw1 bw1Var4 = ku1Var.R;
                    ku1Var.R.getMessagesController().i4(tL_photos_photo.users, false);
                    TLRPC.User X1 = bw1Var4.getMessagesController().X1(Long.valueOf(bw1Var4.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        ue8.a(t87Var.k.action.photo, X1, false);
                        bw1Var4.getUserConfig().v(X1);
                        bw1Var4.getUserConfig().u(true);
                        z = false;
                        b41.b0(bw1Var4).V(Collections.singletonList(X1), ol.T2(pf6.M0(2131754204, null)), ol.O2(pf6.M0(2131754205, null), -1, 0, new ap1(eu1Var, (byte) 8), null), null).j();
                        t87Var.q = z;
                        break;
                    }
                }
                z = false;
                t87Var.q = z;
            case 6:
                lv1 lv1Var = (lv1) this.b;
                ld2 ld2Var = (ld2) this.d;
                TLRPC.Document document = (TLRPC.Document) this.c;
                bw1 bw1Var5 = lv1Var.a;
                if (bw1Var5.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || d21.b) && bw1Var5.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        bw1Var5.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        t87 messageObject = ld2Var == null ? null : ld2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.O3();
                            tL_message.id = messageObject.e1();
                            tL_message.realId = messageObject.L1();
                            tL_message.dialog_id = t87.B0(messageObject.k);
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
                            i = ((e) bw1Var5).currentAccount;
                            arrayList5.add(new t87(i, tL_message, false, true));
                            MediaController.h0(bw1Var5.getParentActivity(), bw1Var5.getAccountInstance(), arrayList5, new yu1(lv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((lv1) this.b).k((ld2) this.d, (TLRPC.User) this.c);
                break;
            case 8:
                ((lv1) this.b).j((ld2) this.d, (TLRPC.Chat) this.c, 0, false);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                int i6 = ChatActivityEnterView.Y7;
                if (!chatActivityEnterView.N2 && (vy1Var = chatActivityEnterView.F0) != null && (text = vy1Var.getText()) != null) {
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
                        chatActivityEnterView.o1();
                        ol.e3(new ow1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 10:
                ly1 ly1Var = (ly1) this.b;
                mra mraVar = (mra) this.d;
                mda mdaVar = (mda) this.c;
                mraVar.getViewTreeObserver().removeOnDrawListener(ly1Var);
                mdaVar.a.setHideAvatar(true);
                break;
            case 11:
                otc otcVar = (otc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.d;
                gz1 gz1Var = (gz1) this.c;
                RectF rectF = new RectF();
                rectF.set(otcVar.O1);
                if (!rectF.isEmpty()) {
                    otcVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (gz1Var.getLeft() != round || gz1Var.getTop() != round2 || gz1Var.getWidth() != round3 || gz1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gz1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        gz1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 12:
                yz1 yz1Var = (yz1) this.b;
                Uri uri = (Uri) this.d;
                File file = (File) this.c;
                try {
                    InputStream openInputStream = yz1Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            ls6 ls6Var = new ls6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(ls6Var);
                            ol.d3(new po1(yz1Var, arrayList6, file, (byte) 13));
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
                ((yz1) this.b).L((File) this.c, (ArrayList) this.d);
                break;
            case 14:
                w22 w22Var = (w22) this.b;
                bo boVar = (bo) this.d;
                w22 w22Var2 = (w22) this.c;
                w22Var.y = null;
                w22Var.R3 = null;
                boVar.e();
                w22Var.E = (byte) 0;
                if (w22Var2 != null) {
                    w22Var2.a();
                }
                es7.e().k(100, 512);
                break;
            case 15:
                String str7 = (String) this.b;
                String[] strArr = (String[]) this.d;
                jic jicVar = (jic) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    n36 a = n36.a(str7, ol.M(26.0f), false);
                    if (a == null) {
                        a = n36.a(pf6.M0(2131753992, null), ol.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ol.d3(new de7((Object) jicVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 16:
                ua2 ua2Var = (ua2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    ua2Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    ua2Var.getMessagesStorage().x1(ua2Var.y0.invitesCount, ua2Var.w0);
                    ua2Var.u0(false, false);
                    break;
                }
                break;
            case 17:
                bc2 bc2Var = (bc2) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                bc2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b2 = 18;
                if (lowerCase.length() == 0) {
                    ol.d3(new po1(bc2Var, new ArrayList(), new ArrayList(), b2));
                    break;
                } else {
                    String S0 = pf6.D0().S0(lowerCase, true, false);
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
                        String S02 = pf6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str10 = strArr2[i9];
                                if (lowerCase2.startsWith(str10) || dn9.t(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || dn9.t(str3, str10, S02)))) {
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
                                        arrayList9.add(ol.s0(chat2.title, null, str10));
                                    } else {
                                        arrayList9.add(ol.s0(z00.i("@", str9), null, "@" + str10));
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
                    ol.d3(new po1(bc2Var, arrayList8, arrayList9, (byte) 18));
                    break;
                }
                break;
            case 18:
                ((bc2) this.b).E((ArrayList) this.d, (ArrayList) this.c);
                break;
            case 19:
                pc2 pc2Var = (pc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.c;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (pc2Var.A.remove(arrayList12.get(i12))) {
                        pc2Var.d((pd9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    pc2Var.G();
                }
                pc2Var.K.removeAll(arrayList11);
                break;
            case 20:
                pc2 pc2Var2 = (pc2) this.b;
                View view = (View) this.d;
                pd9 pd9Var = (pd9) this.c;
                view.setVisibility(0);
                if (pc2Var2.A.remove(pd9Var)) {
                    pc2Var2.d(pd9Var);
                    pc2Var2.G();
                }
                pc2Var2.K.remove(view);
                break;
            case 21:
                cg2 cg2Var = (cg2) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                wtb wtbVar = (wtb) this.c;
                HashMap hashMap = cg2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String s = qe4.s(null, wallPaper.document);
                    if (!hashMap.containsKey(s)) {
                        hashMap.put(s, wtbVar);
                        qe4.H(wtbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    wtbVar.f = true;
                    break;
                }
                break;
            case 22:
                rh2 rh2Var = (rh2) this.b;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = (ArrayList) this.c;
                am6 am6Var4 = rh2Var.L;
                am6 am6Var5 = rh2Var.M;
                int i13 = rh2Var.e1;
                am6 am6Var6 = rh2Var.K;
                int i14 = rh2Var.O;
                ArrayList arrayList15 = rh2Var.F;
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
                            am6Var = am6Var4;
                            rh2Var.getMessagesController().R3(rh2Var.N, tL_channels_channelParticipants);
                        } else {
                            am6Var = am6Var4;
                            i2 = i4;
                        }
                        rh2Var.getMessagesController().i4(tL_channels_channelParticipants.users, z3);
                        rh2Var.getMessagesController().b4(tL_channels_channelParticipants.chats, z3);
                        long e = rh2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r9 = z3;
                            while (true) {
                                if (r9 < tL_channels_channelParticipants.participants.size()) {
                                    if (t87.B1(tL_channels_channelParticipants.participants.get(r9).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r9);
                                    } else {
                                        r9++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            rh2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = rh2Var.H;
                                am6Var2 = am6Var5;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = rh2Var.G;
                                am6Var2 = am6Var;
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
                                        am6Var2.k(t87.B1(channelParticipant.peer), channelParticipant);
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
                                                long B1 = t87.B1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (am6Var5.f(B1) == null) {
                                                    am6Var3 = am6Var;
                                                    if (am6Var3.f(B1) == null) {
                                                        if (i13 == i2) {
                                                            if (B1 > 0) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    am6Var3 = am6Var;
                                                }
                                                arrayList15.remove(i17);
                                                am6Var6.l(B1);
                                                i17--;
                                                size3--;
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                am6Var3 = am6Var;
                                            }
                                            i17++;
                                            am6Var = am6Var3;
                                            i2 = 1;
                                        }
                                    }
                                    am6Var4 = am6Var;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = rh2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = rh2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new xg2(rh2Var, rh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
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
                            am6Var6.b();
                        }
                        am6Var2 = am6Var6;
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
                if (i14 != 2 || rh2Var.k1 <= 0) {
                    nh2 nh2Var = rh2Var.a;
                    rh2Var.C0(nh2Var != null ? nh2Var.d.d1 : 0);
                    rh2Var.Q = false;
                    rh2Var.R = true;
                    ira iraVar = rh2Var.f;
                    if (iraVar != null) {
                        iraVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                rh2Var.F0();
                nh2 nh2Var2 = rh2Var.a;
                if (nh2Var2 != null) {
                    ru ruVar = rh2Var.c;
                    ruVar.X1 = rh2Var.B1;
                    ruVar.Y1 = false;
                    nh2Var2.f();
                    t8b t8bVar = rh2Var.b;
                    if (t8bVar != null && rh2Var.a.d.d1 == 0 && rh2Var.R) {
                        t8bVar.e(false, true);
                    }
                }
                rh2Var.resumeDelayedFragmentAnimation();
                break;
            case 23:
                th2 th2Var = (th2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.c;
                w41.a(th2Var.a).b();
                th2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    b41.b0(S).Q(R.raw.contact_check, 36, pf6.a0(null, null, 2131752757, mhc.r(th2Var.P1))).j();
                    break;
                }
                break;
            case 24:
                SpannableString spannableString = (SpannableString) this.b;
                tp4 tp4Var = (tp4) this.d;
                lg2 lg2Var = (lg2) this.c;
                cm2.a(spannableString, 0, spannableString.length(), (g66) tp4Var.b);
                lg2Var.run();
                break;
            case 25:
                SpannableString spannableString2 = (SpannableString) this.b;
                tp4 tp4Var2 = (tp4) this.d;
                pq2 pq2Var = (pq2) this.c;
                cm2.a(spannableString2, 0, spannableString2.length(), (g66) tp4Var2.b);
                pq2Var.a(spannableString2);
                break;
            case 26:
                hic.X(((v17) this.d).l, new xb2((o17) this.b, (pu2) this.c, b));
                break;
            case 27:
                ((jic) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            case 28:
                ix2 ix2Var = (ix2) this.b;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = (ArrayList) this.c;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (ix2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        ix2Var.f0.add(tL_contact);
                        ix2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) ix2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        ix2Var.f0.remove(tL_contact2);
                        ix2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    ix2Var.N();
                    Utilities.h.c(new ww2(ix2Var, new ArrayList(ix2Var.f0), false ? 1 : 0));
                }
                ix2Var.F(ix2.q(ix2Var.Z), false, false, false, false, true, false);
                ix2Var.d(!arrayList16.isEmpty());
                ix2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                ix2 ix2Var2 = (ix2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user3 = updates.users.get(i20);
                    boolean z6 = z5;
                    if (user3.contact) {
                        fx2 fx2Var = (fx2) ix2Var2.a0.get(user3.phone);
                        z6 = z5;
                        if (fx2Var != null) {
                            String a2 = fx2.a(fx2Var.i, fx2Var.j);
                            String a3 = fx2.a(user2.first_name, user2.last_name);
                            z6 = z5;
                            if (fx2Var.m == null) {
                                fx2Var.m = user2;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) ix2Var2.c0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        ix2Var2.c0.put(a3, arrayList18);
                                        ix2Var2.d0.add(a3);
                                    }
                                    arrayList18.add(fx2Var);
                                    ArrayList arrayList19 = (ArrayList) ix2Var2.c0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof fx2) {
                                                    fx2 fx2Var2 = (fx2) obj;
                                                    if (fx2Var2.a == fx2Var.a) {
                                                        if (arrayList19.remove(fx2Var2) && arrayList19.isEmpty()) {
                                                            ix2Var2.c0.remove(a2);
                                                            ix2Var2.d0.remove(a2);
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
                    if (user3.contact && ix2Var2.g0.get(Long.valueOf(user3.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user3.id;
                        ix2Var2.f0.add(tL_contact3);
                        ix2Var2.g0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z5 = z6;
                }
                ix2Var2.d(true);
                if (z5) {
                    ix2Var2.E(ix2Var2.c0, ix2Var2.d0, ix2Var2.e0, false);
                }
                ix2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }

    public /* synthetic */ po1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
