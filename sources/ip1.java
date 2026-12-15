// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ip1(smc smcVar, TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.b = smcVar;
        this.d = updates;
        this.c = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x0462, code lost:
    
        if (tlc.z(r1.getMessagesController().X1(java.lang.Long.valueOf(r8))) != false) goto L176;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x040f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41, types: [int] */
    /* JADX WARN: Type inference failed for: r10v45 */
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
        int i2;
        int i3;
        int i4;
        uo6 uo6Var;
        ArrayList arrayList4;
        int size;
        int i5;
        TLRPC.Chat chat;
        int i6;
        String str2 = "";
        String str3 = " ";
        byte b = 25;
        int i7 = 2;
        String str4 = null;
        int i8 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((gw1) this.b).r9((TLRPC.TL_error) this.c, (TLRPC.TL_messages_editMessage) this.d);
                return;
            case 1:
                gw1 gw1Var = (gw1) this.b;
                am7 am7Var = (am7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                gw1Var.f = am7Var.i0(gw1Var.h.user_id);
                countDownLatch.countDown();
                return;
            case 2:
                ju1 ju1Var = (ju1) this.b;
                TLObject tLObject = (TLObject) this.c;
                bb7 bb7Var = (bb7) this.d;
                ku1 ku1Var = ju1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    pu1 pu1Var = ku1Var.a;
                    gw1 gw1Var2 = pu1Var.R;
                    pu1Var.R.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = gw1Var2.getMessagesController().X1(Long.valueOf(gw1Var2.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        ki8.a(bb7Var.k.action.photo, X1, false);
                        gw1Var2.getUserConfig().v(X1);
                        gw1Var2.getUserConfig().u(true);
                        z = false;
                        m41.b0(gw1Var2).V(Collections.singletonList(X1), bm.V2(ii6.M0(2131754204, null)), bm.Q2(ii6.M0(2131754205, null), -1, 0, new hp1(ju1Var, (byte) 8), null), null).j();
                        bb7Var.q = z;
                        return;
                    }
                }
                z = false;
                bb7Var.q = z;
                return;
            case 3:
                qv1 qv1Var = (qv1) this.b;
                yd2 yd2Var = (yd2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                gw1 gw1Var3 = qv1Var.a;
                if (gw1Var3.getParentActivity() == null || document == null) {
                    return;
                }
                if ((Build.VERSION.SDK_INT <= 28 || o21.b) && gw1Var3.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    gw1Var3.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                    return;
                }
                bb7 messageObject = yd2Var == null ? null : yd2Var.getMessageObject();
                if (messageObject == null || messageObject.k == null) {
                    return;
                }
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = messageObject.Q3();
                tL_message.id = messageObject.f1();
                tL_message.realId = messageObject.M1();
                tL_message.dialog_id = bb7.B0(messageObject.k);
                TLRPC.Message message = messageObject.k;
                tL_message.peer_id = message.peer_id;
                tL_message.from_id = message.from_id;
                tL_message.date = message.date;
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = document;
                int i9 = tL_message.flags;
                tL_message.flags = i9 | 512;
                if (tL_message.from_id != null) {
                    tL_message.flags = i9 | 768;
                }
                ArrayList arrayList5 = new ArrayList();
                i = ((e) gw1Var3).currentAccount;
                arrayList5.add(new bb7(i, tL_message, false, true));
                MediaController.d0(gw1Var3.getParentActivity(), gw1Var3.getAccountInstance(), arrayList5, new dv1(qv1Var, document, (byte) 0));
                return;
            case 4:
                ((qv1) this.b).h((yd2) this.c, (TLRPC.User) this.d);
                return;
            case 5:
                ((qv1) this.b).g((yd2) this.c, (TLRPC.Chat) this.d, 0, false);
                return;
            case 6:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                int i10 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.N2 || (az1Var = chatActivityEnterView.F0) == null || (text = az1Var.getText()) == null) {
                    return;
                }
                int length = text.length();
                if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                    str2 = " ";
                }
                String concat = str2.concat(str5);
                chatActivityEnterView.s1 = true;
                chatActivityEnterView.P6 = false;
                text.insert(length, concat);
                chatActivityEnterView.F0.setSelection(text.length());
                if (runnable != null) {
                    runnable.run();
                    return;
                } else {
                    chatActivityEnterView.n1();
                    bm.g3(new vw1(chatActivityEnterView, b), 420L);
                    return;
                }
            case 7:
                ry1 ry1Var = (ry1) this.b;
                nva nvaVar = (nva) this.c;
                aha ahaVar = (aha) this.d;
                nvaVar.getViewTreeObserver().removeOnDrawListener(ry1Var);
                ahaVar.a.setHideAvatar(true);
                return;
            case 8:
                yxc yxcVar = (yxc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                lz1 lz1Var = (lz1) this.d;
                RectF rectF = new RectF();
                rectF.set(yxcVar.Q1);
                if (rectF.isEmpty()) {
                    return;
                }
                yxcVar.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                int round = Math.round((rectF.left + r4[0]) - r5[0]);
                int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                int round3 = Math.round(rectF.width());
                int round4 = Math.round(rectF.height());
                if (lz1Var.getLeft() == round && lz1Var.getTop() == round2 && lz1Var.getWidth() == round3 && lz1Var.getHeight() == round4) {
                    return;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
                layoutParams.leftMargin = round;
                layoutParams.topMargin = round2;
                layoutParams.width = round3;
                layoutParams.height = round4;
                lz1Var.layout(round, round2, round3 + round, round4 + round2);
                return;
            case 9:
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
                            uu6 uu6Var = new uu6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(uu6Var);
                            bm.f3(new ip1(d02Var, arrayList6, file, (byte) 10));
                            return;
                        }
                        fileOutputStream.write(bArr, 0, read);
                        fileOutputStream.flush();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            case 10:
                ((d02) this.b).L((File) this.d, (ArrayList) this.c);
                return;
            case 11:
                b32 b32Var = (b32) this.b;
                qo qoVar = (qo) this.c;
                b32 b32Var2 = (b32) this.d;
                b32Var.y = null;
                b32Var.R3 = null;
                qoVar.e();
                b32Var.E = (byte) 0;
                if (b32Var2 != null) {
                    b32Var2.a();
                }
                sv7.e().k(sv7.m1, 512);
                return;
            case 12:
                String str6 = (String) this.b;
                String[] strArr = (String[]) this.c;
                smc smcVar = (smc) this.d;
                if (TextUtils.equals(str6, strArr[0])) {
                    e66 a = e66.a(str6, bm.M(26.0f), false);
                    if (a == null) {
                        a = e66.a(ii6.M0(2131753992, null), bm.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bm.f3(new qg7((Object) smcVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    return;
                }
                return;
            case 13:
                fb2 fb2Var = (fb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    fb2Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    fb2Var.getMessagesStorage().A1(fb2Var.y0.invitesCount, fb2Var.w0);
                    fb2Var.v0(false, false);
                    return;
                }
                return;
            case 14:
                oc2 oc2Var = (oc2) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                oc2Var.getClass();
                String lowerCase = str7.trim().toLowerCase();
                byte b2 = 15;
                if (lowerCase.length() == 0) {
                    bm.f3(new ip1(oc2Var, new ArrayList(), new ArrayList(), b2));
                    return;
                }
                String S0 = ii6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i11 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i11];
                strArr2[0] = lowerCase;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                int i12 = 0;
                while (i12 < arrayList7.size()) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) arrayList7.get(i12);
                    String lowerCase2 = chat2.title.toLowerCase();
                    String S02 = ii6.D0().S0(lowerCase2, true, false);
                    if (lowerCase2.equals(S02)) {
                        S02 = str4;
                    }
                    String str8 = str4;
                    char c = 0;
                    int i13 = 0;
                    while (true) {
                        if (i13 < i11) {
                            String str9 = strArr2[i13];
                            if (lowerCase2.startsWith(str9) || qs9.s(str3, str9, lowerCase2) || (S02 != null && (S02.startsWith(str9) || qs9.s(str3, str9, S02)))) {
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
                                        int i14 = 0;
                                        while (i14 < chat2.usernames.size()) {
                                            TLRPC.TL_username tL_username = chat2.usernames.get(i14);
                                            str = str3;
                                            if (tL_username.active && tL_username.username.startsWith(str9)) {
                                                str8 = tL_username.username;
                                            } else {
                                                i14++;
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
                                    arrayList9.add(bm.s0(chat2.title, null, str9));
                                } else {
                                    arrayList9.add(bm.s0(o40.j("@", str8), null, "@" + str9));
                                }
                                arrayList8.add(chat2);
                            } else {
                                i13++;
                                arrayList7 = arrayList;
                                str3 = str;
                            }
                        } else {
                            arrayList = arrayList7;
                            str = str3;
                        }
                    }
                    i12++;
                    arrayList7 = arrayList;
                    str3 = str;
                    str4 = null;
                }
                bm.f3(new ip1(oc2Var, arrayList8, arrayList9, (byte) 15));
                return;
            case 15:
                ((oc2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                return;
            case 16:
                cd2 cd2Var = (cd2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i15 = 0; i15 < arrayList11.size(); i15++) {
                    ((View) arrayList11.get(i15)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i16 = 0; i16 < arrayList12.size(); i16++) {
                    if (cd2Var.A.remove(arrayList12.get(i16))) {
                        cd2Var.d((fh9) arrayList12.get(i16));
                        z4 = true;
                    }
                }
                if (z4) {
                    cd2Var.G();
                }
                cd2Var.K.removeAll(arrayList11);
                return;
            case 17:
                cd2 cd2Var2 = (cd2) this.b;
                View view = (View) this.c;
                fh9 fh9Var = (fh9) this.d;
                view.setVisibility(0);
                if (cd2Var2.A.remove(fh9Var)) {
                    cd2Var2.d(fh9Var);
                    cd2Var2.G();
                }
                cd2Var2.K.remove(view);
                return;
            case 18:
                tg2 tg2Var = (tg2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                dyb dybVar = (dyb) this.d;
                HashMap hashMap = tg2Var.s;
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    dybVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                String s = xf4.s(null, wallPaper.document);
                if (hashMap.containsKey(s)) {
                    return;
                }
                hashMap.put(s, dybVar);
                xf4.H(dybVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                ji2 ji2Var = (ji2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                uo6 uo6Var2 = ji2Var.L;
                uo6 uo6Var3 = ji2Var.M;
                int i17 = ji2Var.e1;
                uo6 uo6Var4 = ji2Var.K;
                int i18 = ji2Var.O;
                ArrayList arrayList15 = ji2Var.F;
                int i19 = 0;
                int i20 = 0;
                while (i20 < arrayList13.size()) {
                    TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) arrayList13.get(i20);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i20);
                    if (tL_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        i2 = i17;
                    } else {
                        if (i18 == i8) {
                            i4 = i8;
                            i3 = i17;
                            ji2Var.getMessagesController().T3(ji2Var.N, tL_channels_channelParticipants);
                        } else {
                            i3 = i17;
                            i4 = i8;
                        }
                        ji2Var.getMessagesController().k4(tL_channels_channelParticipants.users, z3);
                        ji2Var.getMessagesController().d4(tL_channels_channelParticipants.chats, z3);
                        long e = ji2Var.getUserConfig().e();
                        if (i3 != 0) {
                            ?? r10 = z3;
                            while (true) {
                                if (r10 < tL_channels_channelParticipants.participants.size()) {
                                    if (bb7.C1(tL_channels_channelParticipants.participants.get(r10).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r10);
                                    } else {
                                        r10++;
                                    }
                                }
                            }
                        }
                        if (i18 == 2) {
                            ji2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = ji2Var.H;
                                uo6Var = uo6Var3;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = ji2Var.G;
                                uo6Var = uo6Var2;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(tL_channels_channelParticipants.participants);
                            size = tL_channels_channelParticipants.participants.size();
                            arrayList2 = arrayList13;
                            i5 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i5 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i5);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        uo6Var.k(bb7.C1(channelParticipant.peer), channelParticipant);
                                    }
                                    i5++;
                                    arrayList14 = arrayList3;
                                    e = j;
                                } else {
                                    int size2 = arrayList4.size() + i19;
                                    if (i18 == 2) {
                                        int size3 = arrayList15.size();
                                        int i21 = 0;
                                        while (i21 < size3) {
                                            TLObject tLObject4 = (TLObject) arrayList15.get(i21);
                                            if (tLObject4 instanceof TLRPC.ChannelParticipant) {
                                                long C1 = bb7.C1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (uo6Var3.f(C1) == null && uo6Var2.f(C1) == null) {
                                                    i6 = i3;
                                                    if (i6 == i4) {
                                                        if (C1 > 0) {
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    i6 = i3;
                                                }
                                                arrayList15.remove(i21);
                                                uo6Var4.l(C1);
                                                i21--;
                                                size3--;
                                            } else {
                                                arrayList15.remove(i21);
                                                i21--;
                                                size3--;
                                                i6 = i3;
                                            }
                                            i21++;
                                            i3 = i6;
                                            i4 = 1;
                                        }
                                    }
                                    i2 = i3;
                                    if ((i18 == 0 || i18 == 3 || i18 == 2) && (chat = ji2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = ji2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new ph2(ji2Var, ji2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i19 = size2;
                                        }
                                    }
                                    if (i18 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            cg4.g(e2, true);
                                        }
                                    }
                                    i19 = size2;
                                }
                            }
                        } else {
                            uo6Var4.b();
                        }
                        uo6Var = uo6Var4;
                        arrayList4 = arrayList15;
                        arrayList4.clear();
                        arrayList4.addAll(tL_channels_channelParticipants.participants);
                        size = tL_channels_channelParticipants.participants.size();
                        arrayList2 = arrayList13;
                        i5 = 0;
                        while (true) {
                            arrayList3 = arrayList14;
                            if (i5 >= size) {
                            }
                            i5++;
                            arrayList14 = arrayList3;
                            e = j;
                        }
                    }
                    i20++;
                    i17 = i2;
                    arrayList13 = arrayList2;
                    arrayList14 = arrayList3;
                    i7 = 2;
                    i8 = 1;
                    z3 = false;
                }
                if (i18 != i7 || ji2Var.k1 <= 0) {
                    fi2 fi2Var = ji2Var.a;
                    ji2Var.D0(fi2Var != null ? fi2Var.d.d1 : 0);
                    ji2Var.Q = false;
                    ji2Var.R = true;
                    jva jvaVar = ji2Var.f;
                    if (jvaVar != null) {
                        jvaVar.setVisibility((i18 != 0 || i19 > 5) ? 0 : 8);
                    }
                }
                ji2Var.G0();
                fi2 fi2Var2 = ji2Var.a;
                if (fi2Var2 != null) {
                    cv cvVar = ji2Var.c;
                    cvVar.X1 = ji2Var.B1;
                    cvVar.Y1 = false;
                    fi2Var2.f();
                    xcb xcbVar = ji2Var.b;
                    if (xcbVar != null && ji2Var.a.d.d1 == 0 && ji2Var.R) {
                        xcbVar.e(false, true);
                    }
                }
                ji2Var.resumeDelayedFragmentAnimation();
                return;
            case 20:
                li2 li2Var = (li2) this.b;
                k1d.M0(li2Var.getContext(), li2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (ki2) this.d, li2Var.getResourcesProvider());
                return;
            case 21:
                ni2 ni2Var = (ni2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                h51.a(ni2Var.a).b();
                ni2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    m41.b0(S).Q(R.raw.contact_check, 36, ii6.a0(null, null, 2131752759, tlc.r(ni2Var.P1))).j();
                    return;
                }
                return;
            case 22:
                SpannableString spannableString = (SpannableString) this.b;
                yt4 yt4Var = (yt4) this.c;
                ch2 ch2Var = (ch2) this.d;
                xm2.a(spannableString, 0, spannableString.length(), (z86) yt4Var.b);
                ch2Var.run();
                return;
            case 23:
                SpannableString spannableString2 = (SpannableString) this.b;
                yt4 yt4Var2 = (yt4) this.c;
                kr2 kr2Var = (kr2) this.d;
                xm2.a(spannableString2, 0, spannableString2.length(), (z86) yt4Var2.b);
                kr2Var.a(spannableString2);
                return;
            case 24:
                pmc.X(((e47) this.c).l, new kc2((w37) this.b, (kv2) this.d, (byte) 24));
                return;
            case 25:
                ((smc) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                return;
            case 26:
                by2 by2Var = (by2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i22 = 0; i22 < arrayList16.size(); i22++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i22);
                    if (by2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        by2Var.f0.add(tL_contact);
                        by2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i23 = 0; i23 < arrayList17.size(); i23++) {
                    Long l = (Long) arrayList17.get(i23);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) by2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        by2Var.f0.remove(tL_contact2);
                        by2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    by2Var.N();
                    Utilities.h.b(new rx2(by2Var, new ArrayList(by2Var.f0), false ? 1 : 0));
                }
                by2Var.F(by2.q(by2Var.Z), false, false, false, false, true, false);
                by2Var.d(!arrayList16.isEmpty());
                by2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 27:
                by2 by2Var2 = (by2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i24 = 0;
                boolean z5 = false;
                while (i24 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i24);
                    boolean z6 = z5;
                    if (user2.contact) {
                        yx2 yx2Var = (yx2) by2Var2.a0.get(user2.phone);
                        z6 = z5;
                        if (yx2Var != null) {
                            String a2 = yx2.a(yx2Var.i, yx2Var.j);
                            String a3 = yx2.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (yx2Var.m == null) {
                                yx2Var.m = user;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) by2Var2.c0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        by2Var2.c0.put(a3, arrayList18);
                                        by2Var2.d0.add(a3);
                                    }
                                    arrayList18.add(yx2Var);
                                    ArrayList arrayList19 = (ArrayList) by2Var2.c0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i25 = 0;
                                        while (true) {
                                            if (i25 < size4) {
                                                Object obj = arrayList19.get(i25);
                                                i25++;
                                                if (obj instanceof yx2) {
                                                    yx2 yx2Var2 = (yx2) obj;
                                                    if (yx2Var2.a == yx2Var.a) {
                                                        if (arrayList19.remove(yx2Var2) && arrayList19.isEmpty()) {
                                                            by2Var2.c0.remove(a2);
                                                            by2Var2.d0.remove(a2);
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
                    if (user2.contact && by2Var2.g0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        by2Var2.f0.add(tL_contact3);
                        by2Var2.g0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i24++;
                    z5 = z6;
                }
                by2Var2.d(true);
                if (z5) {
                    by2Var2.E(by2Var2.c0, by2Var2.d0, by2Var2.e0, false);
                }
                by2Var2.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                by2 by2Var3 = (by2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                Vector vector = (Vector) this.d;
                editor.remove("needGetStatuses").commit();
                if (!vector.objects.isEmpty()) {
                    ArrayList arrayList20 = new ArrayList();
                    ArrayList arrayList21 = vector.objects;
                    int size5 = arrayList21.size();
                    int i26 = 0;
                    while (i26 < size5) {
                        Object obj2 = arrayList21.get(i26);
                        i26++;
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
                            TLRPC.User X12 = by2Var3.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X12 != null) {
                                X12.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList20.add(tL_user);
                        }
                    }
                    by2Var3.getMessagesStorage().q2(arrayList20, true);
                }
                sv7 notificationCenter = by2Var3.getNotificationCenter();
                int i27 = mj7.w5;
                notificationCenter.k(2, 4);
                return;
            default:
                ne1 ne1Var = (ne1) this.b;
                String str11 = (String) this.c;
                String str12 = (String) this.d;
                o13 o13Var = (o13) ne1Var.f;
                o13Var.getClass();
                try {
                    ((wl4) o13Var.d.d).H(str11, str12);
                    return;
                } catch (IllegalArgumentException e3) {
                    Context context = o13Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e3;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
        }
    }

    public /* synthetic */ ip1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
