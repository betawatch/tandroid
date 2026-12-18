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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hq1(rvc rvcVar, TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.b = rvcVar;
        this.d = updates;
        this.c = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x0460, code lost:
    
        if (muc.z(r1.getMessagesController().X1(java.lang.Long.valueOf(r8))) != false) goto L176;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x040d A[SYNTHETIC] */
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
        yz1 yz1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        int i4;
        cu6 cu6Var;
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
                ((zw1) this.b).y9((TLRPC.TL_error) this.c, (TLRPC.TL_messages_editMessage) this.d);
                return;
            case 1:
                zw1 zw1Var = (zw1) this.b;
                sr7 sr7Var = (sr7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                zw1Var.f = sr7Var.i0(zw1Var.h.user_id);
                countDownLatch.countDown();
                return;
            case 2:
                bv1 bv1Var = (bv1) this.b;
                TLObject tLObject = (TLObject) this.c;
                ug7 ug7Var = (ug7) this.d;
                cv1 cv1Var = bv1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    iv1 iv1Var = cv1Var.a;
                    zw1 zw1Var2 = iv1Var.U;
                    iv1Var.U.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = zw1Var2.getMessagesController().X1(Long.valueOf(zw1Var2.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        cp8.a(ug7Var.k.action.photo, X1, false);
                        zw1Var2.getUserConfig().v(X1);
                        zw1Var2.getUserConfig().u(true);
                        z = false;
                        d51.b0(zw1Var2).V(Collections.singletonList(X1), cm.V2(on6.M0(2131754204, null)), cm.Q2(on6.M0(2131754205, null), -1, 0, new fq1(bv1Var, (byte) 7), null), null).j();
                        ug7Var.q = z;
                        return;
                    }
                }
                z = false;
                ug7Var.q = z;
                return;
            case 3:
                jw1 jw1Var = (jw1) this.b;
                bf2 bf2Var = (bf2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                zw1 zw1Var3 = jw1Var.a;
                if (zw1Var3.getParentActivity() == null || document == null) {
                    return;
                }
                if ((Build.VERSION.SDK_INT <= 28 || g31.b) && zw1Var3.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    zw1Var3.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                    return;
                }
                ug7 messageObject = bf2Var == null ? null : bf2Var.getMessageObject();
                if (messageObject == null || messageObject.k == null) {
                    return;
                }
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = messageObject.T3();
                tL_message.id = messageObject.f1();
                tL_message.realId = messageObject.M1();
                tL_message.dialog_id = ug7.B0(messageObject.k);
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
                i = ((e) zw1Var3).currentAccount;
                arrayList5.add(new ug7(i, tL_message, false, true));
                MediaController.d0(zw1Var3.getParentActivity(), zw1Var3.getAccountInstance(), arrayList5, new wv1(jw1Var, document, (byte) 0));
                return;
            case 4:
                ((jw1) this.b).h((bf2) this.c, (TLRPC.User) this.d);
                return;
            case 5:
                ((jw1) this.b).g((bf2) this.c, (TLRPC.Chat) this.d, 0, false);
                return;
            case 6:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                float f = ChatActivityEnterView.j9;
                if (chatActivityEnterView.Q2 || (yz1Var = chatActivityEnterView.I0) == null || (text = yz1Var.getText()) == null) {
                    return;
                }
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
                    return;
                } else {
                    chatActivityEnterView.q1();
                    cm.g3(new ox1(chatActivityEnterView, (byte) 26), 420L);
                    return;
                }
            case 7:
                pz1 pz1Var = (pz1) this.b;
                k3b k3bVar = (k3b) this.c;
                woa woaVar = (woa) this.d;
                k3bVar.getViewTreeObserver().removeOnDrawListener(pz1Var);
                woaVar.a.setHideAvatar(true);
                return;
            case 8:
                j8d j8dVar = (j8d) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                j02 j02Var = (j02) this.d;
                RectF rectF = new RectF();
                rectF.set(j8dVar.T1);
                if (rectF.isEmpty()) {
                    return;
                }
                j8dVar.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                int round = Math.round((rectF.left + r4[0]) - r5[0]);
                int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                int round3 = Math.round(rectF.width());
                int round4 = Math.round(rectF.height());
                if (j02Var.getLeft() == round && j02Var.getTop() == round2 && j02Var.getWidth() == round3 && j02Var.getHeight() == round4) {
                    return;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j02Var.getLayoutParams();
                layoutParams.leftMargin = round;
                layoutParams.topMargin = round2;
                layoutParams.width = round3;
                layoutParams.height = round4;
                j02Var.layout(round, round2, round3 + round, round4 + round2);
                return;
            case 9:
                b12 b12Var = (b12) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = b12Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            p07 p07Var = new p07(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(p07Var);
                            cm.f3(new hq1(b12Var, arrayList6, file, (byte) 10));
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
                ((b12) this.b).L((File) this.d, (ArrayList) this.c);
                return;
            case 11:
                d42 d42Var = (d42) this.b;
                ro roVar = (ro) this.c;
                d42 d42Var2 = (d42) this.d;
                d42Var.y = null;
                d42Var.U3 = null;
                roVar.e();
                d42Var.H = (byte) 0;
                if (d42Var2 != null) {
                    d42Var2.a();
                }
                v18.e().k(v18.m1, 512);
                return;
            case 12:
                String str6 = (String) this.b;
                String[] strArr = (String[]) this.c;
                rvc rvcVar = (rvc) this.d;
                if (TextUtils.equals(str6, strArr[0])) {
                    lb6 a = lb6.a(str6, cm.M(26.0f), false);
                    if (a == null) {
                        a = lb6.a(on6.M0(2131753992, null), cm.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cm.f3(new hm7((Object) rvcVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    return;
                }
                return;
            case 13:
                ic2 ic2Var = (ic2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    ic2Var.B0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    ic2Var.getMessagesStorage().A1(ic2Var.B0.invitesCount, ic2Var.z0);
                    ic2Var.C0(false, false);
                    return;
                }
                return;
            case 14:
                rd2 rd2Var = (rd2) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                rd2Var.getClass();
                String lowerCase = str7.trim().toLowerCase();
                byte b2 = 15;
                if (lowerCase.length() == 0) {
                    cm.f3(new hq1(rd2Var, new ArrayList(), new ArrayList(), b2));
                    return;
                }
                String S0 = on6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i10 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i10];
                strArr2[0] = lowerCase;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                int i11 = 0;
                while (i11 < arrayList7.size()) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) arrayList7.get(i11);
                    String lowerCase2 = chat2.title.toLowerCase();
                    String S02 = on6.D0().S0(lowerCase2, true, false);
                    if (lowerCase2.equals(S02)) {
                        S02 = str4;
                    }
                    String str8 = str4;
                    char c = 0;
                    int i12 = 0;
                    while (true) {
                        if (i12 < i10) {
                            String str9 = strArr2[i12];
                            if (lowerCase2.startsWith(str9) || le9.t(str3, str9, lowerCase2) || (S02 != null && (S02.startsWith(str9) || le9.t(str3, str9, S02)))) {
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
                                        int i13 = 0;
                                        while (i13 < chat2.usernames.size()) {
                                            TLRPC.TL_username tL_username = chat2.usernames.get(i13);
                                            str = str3;
                                            if (tL_username.active && tL_username.username.startsWith(str9)) {
                                                str8 = tL_username.username;
                                            } else {
                                                i13++;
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
                                    arrayList9.add(cm.s0(chat2.title, null, str9));
                                } else {
                                    arrayList9.add(cm.s0(y40.i("@", str8), null, "@" + str9));
                                }
                                arrayList8.add(chat2);
                            } else {
                                i12++;
                                arrayList7 = arrayList;
                                str3 = str;
                            }
                        } else {
                            arrayList = arrayList7;
                            str = str3;
                        }
                    }
                    i11++;
                    arrayList7 = arrayList;
                    str3 = str;
                    str4 = null;
                }
                cm.f3(new hq1(rd2Var, arrayList8, arrayList9, (byte) 15));
                return;
            case 15:
                ((rd2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                return;
            case 16:
                fe2 fe2Var = (fe2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i14 = 0; i14 < arrayList11.size(); i14++) {
                    ((View) arrayList11.get(i14)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i15 = 0; i15 < arrayList12.size(); i15++) {
                    if (fe2Var.A.remove(arrayList12.get(i15))) {
                        fe2Var.d((co9) arrayList12.get(i15));
                        z4 = true;
                    }
                }
                if (z4) {
                    fe2Var.G();
                }
                fe2Var.K.removeAll(arrayList11);
                return;
            case 17:
                fe2 fe2Var2 = (fe2) this.b;
                View view = (View) this.c;
                co9 co9Var = (co9) this.d;
                view.setVisibility(0);
                if (fe2Var2.A.remove(co9Var)) {
                    fe2Var2.d(co9Var);
                    fe2Var2.G();
                }
                fe2Var2.K.remove(view);
                return;
            case 18:
                wh2 wh2Var = (wh2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                i6c i6cVar = (i6c) this.d;
                HashMap hashMap = wh2Var.s;
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    i6cVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                String s = kj4.s(null, wallPaper.document);
                if (hashMap.containsKey(s)) {
                    return;
                }
                hashMap.put(s, i6cVar);
                kj4.H(i6cVar.I).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                mj2 mj2Var = (mj2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                cu6 cu6Var2 = mj2Var.O;
                cu6 cu6Var3 = mj2Var.P;
                int i16 = mj2Var.h1;
                cu6 cu6Var4 = mj2Var.N;
                int i17 = mj2Var.R;
                ArrayList arrayList15 = mj2Var.I;
                int i18 = 0;
                int i19 = 0;
                while (i19 < arrayList13.size()) {
                    TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) arrayList13.get(i19);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i19);
                    if (tL_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        i2 = i16;
                    } else {
                        if (i17 == i8) {
                            i4 = i8;
                            i3 = i16;
                            mj2Var.getMessagesController().T3(mj2Var.Q, tL_channels_channelParticipants);
                        } else {
                            i3 = i16;
                            i4 = i8;
                        }
                        mj2Var.getMessagesController().k4(tL_channels_channelParticipants.users, z3);
                        mj2Var.getMessagesController().d4(tL_channels_channelParticipants.chats, z3);
                        long e = mj2Var.getUserConfig().e();
                        if (i3 != 0) {
                            ?? r10 = z3;
                            while (true) {
                                if (r10 < tL_channels_channelParticipants.participants.size()) {
                                    if (ug7.C1(tL_channels_channelParticipants.participants.get(r10).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r10);
                                    } else {
                                        r10++;
                                    }
                                }
                            }
                        }
                        if (i17 == 2) {
                            mj2Var.n1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = mj2Var.K;
                                cu6Var = cu6Var3;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = mj2Var.J;
                                cu6Var = cu6Var2;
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
                                        cu6Var.k(ug7.C1(channelParticipant.peer), channelParticipant);
                                    }
                                    i5++;
                                    arrayList14 = arrayList3;
                                    e = j;
                                } else {
                                    int size2 = arrayList4.size() + i18;
                                    if (i17 == 2) {
                                        int size3 = arrayList15.size();
                                        int i20 = 0;
                                        while (i20 < size3) {
                                            TLObject tLObject4 = (TLObject) arrayList15.get(i20);
                                            if (tLObject4 instanceof TLRPC.ChannelParticipant) {
                                                long C1 = ug7.C1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (cu6Var3.f(C1) == null && cu6Var2.f(C1) == null) {
                                                    i6 = i3;
                                                    if (i6 == i4) {
                                                        if (C1 > 0) {
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    i6 = i3;
                                                }
                                                arrayList15.remove(i20);
                                                cu6Var4.l(C1);
                                                i20--;
                                                size3--;
                                            } else {
                                                arrayList15.remove(i20);
                                                i20--;
                                                size3--;
                                                i6 = i3;
                                            }
                                            i20++;
                                            i3 = i6;
                                            i4 = 1;
                                        }
                                    }
                                    i2 = i3;
                                    if ((i17 == 0 || i17 == 3 || i17 == 2) && (chat = mj2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = mj2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new si2(mj2Var, mj2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i18 = size2;
                                        }
                                    }
                                    if (i17 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            pj4.g(e2, true);
                                        }
                                    }
                                    i18 = size2;
                                }
                            }
                        } else {
                            cu6Var4.b();
                        }
                        cu6Var = cu6Var4;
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
                    i19++;
                    i16 = i2;
                    arrayList13 = arrayList2;
                    arrayList14 = arrayList3;
                    i7 = 2;
                    i8 = 1;
                    z3 = false;
                }
                if (i17 != i7 || mj2Var.n1 <= 0) {
                    ij2 ij2Var = mj2Var.a;
                    mj2Var.K0(ij2Var != null ? ij2Var.d.g1 : 0);
                    mj2Var.T = false;
                    mj2Var.U = true;
                    g3b g3bVar = mj2Var.f;
                    if (g3bVar != null) {
                        g3bVar.setVisibility((i17 != 0 || i18 > 5) ? 0 : 8);
                    }
                }
                mj2Var.N0();
                ij2 ij2Var2 = mj2Var.a;
                if (ij2Var2 != null) {
                    ev evVar = mj2Var.c;
                    evVar.a2 = mj2Var.E1;
                    evVar.b2 = false;
                    ij2Var2.f();
                    rkb rkbVar = mj2Var.b;
                    if (rkbVar != null && mj2Var.a.d.g1 == 0 && mj2Var.U) {
                        rkbVar.e(false, true);
                    }
                }
                mj2Var.resumeDelayedFragmentAnimation();
                return;
            case 20:
                oj2 oj2Var = (oj2) this.b;
                vbd.T0(oj2Var.getContext(), oj2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (nj2) this.d, oj2Var.getResourcesProvider());
                return;
            case 21:
                qj2 qj2Var = (qj2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                y51.a(qj2Var.a).b();
                qj2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    d51.b0(S).Q(R.raw.contact_check, 36, on6.a0(null, null, 2131752759, muc.r(qj2Var.S1))).j();
                    return;
                }
                return;
            case 22:
                SpannableString spannableString = (SpannableString) this.b;
                lu4 lu4Var = (lu4) this.c;
                fi2 fi2Var = (fi2) this.d;
                ao2.a(spannableString, 0, spannableString.length(), (fe6) lu4Var.b);
                fi2Var.run();
                return;
            case 23:
                SpannableString spannableString2 = (SpannableString) this.b;
                lu4 lu4Var2 = (lu4) this.c;
                ps2 ps2Var = (ps2) this.d;
                ao2.a(spannableString2, 0, spannableString2.length(), (fe6) lu4Var2.b);
                ps2Var.a(spannableString2);
                return;
            case 24:
                ovc.c0(((w97) this.c).l, new nd2((p97) this.b, (qw2) this.d, b));
                return;
            case 25:
                ((rvc) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                return;
            case 26:
                gz2 gz2Var = (gz2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i21 = 0; i21 < arrayList16.size(); i21++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i21);
                    if (gz2Var.j0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        gz2Var.i0.add(tL_contact);
                        gz2Var.j0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i22 = 0; i22 < arrayList17.size(); i22++) {
                    Long l = (Long) arrayList17.get(i22);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) gz2Var.j0.get(l);
                    if (tL_contact2 != null) {
                        gz2Var.i0.remove(tL_contact2);
                        gz2Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    gz2Var.N();
                    Utilities.h.b(new vy2(gz2Var, new ArrayList(gz2Var.i0), false ? 1 : 0));
                }
                gz2Var.F(gz2.q(gz2Var.c0), false, false, false, false, true, false);
                gz2Var.d(!arrayList16.isEmpty());
                gz2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 27:
                gz2 gz2Var2 = (gz2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i23 = 0;
                boolean z5 = false;
                while (i23 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i23);
                    boolean z6 = z5;
                    if (user2.contact) {
                        dz2 dz2Var = (dz2) gz2Var2.d0.get(user2.phone);
                        z6 = z5;
                        if (dz2Var != null) {
                            String a2 = dz2.a(dz2Var.i, dz2Var.j);
                            String a3 = dz2.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (dz2Var.m == null) {
                                dz2Var.m = user;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) gz2Var2.f0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        gz2Var2.f0.put(a3, arrayList18);
                                        gz2Var2.g0.add(a3);
                                    }
                                    arrayList18.add(dz2Var);
                                    ArrayList arrayList19 = (ArrayList) gz2Var2.f0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i24 = 0;
                                        while (true) {
                                            if (i24 < size4) {
                                                Object obj = arrayList19.get(i24);
                                                i24++;
                                                if (obj instanceof dz2) {
                                                    dz2 dz2Var2 = (dz2) obj;
                                                    if (dz2Var2.a == dz2Var.a) {
                                                        if (arrayList19.remove(dz2Var2) && arrayList19.isEmpty()) {
                                                            gz2Var2.f0.remove(a2);
                                                            gz2Var2.g0.remove(a2);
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
                    if (user2.contact && gz2Var2.j0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        gz2Var2.i0.add(tL_contact3);
                        gz2Var2.j0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i23++;
                    z5 = z6;
                }
                gz2Var2.d(true);
                if (z5) {
                    gz2Var2.E(gz2Var2.f0, gz2Var2.g0, gz2Var2.h0, false);
                }
                gz2Var2.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                gz2 gz2Var3 = (gz2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                Vector vector = (Vector) this.d;
                editor.remove("needGetStatuses").commit();
                if (!vector.objects.isEmpty()) {
                    ArrayList arrayList20 = new ArrayList();
                    ArrayList arrayList21 = vector.objects;
                    int size5 = arrayList21.size();
                    int i25 = 0;
                    while (i25 < size5) {
                        Object obj2 = arrayList21.get(i25);
                        i25++;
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
                            TLRPC.User X12 = gz2Var3.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X12 != null) {
                                X12.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList20.add(tL_user);
                        }
                    }
                    gz2Var3.getMessagesStorage().q2(arrayList20, true);
                }
                v18 notificationCenter = gz2Var3.getNotificationCenter();
                int i26 = ep7.z5;
                notificationCenter.k(2, 4);
                return;
            default:
                ef1 ef1Var = (ef1) this.b;
                String str11 = (String) this.c;
                String str12 = (String) this.d;
                t23 t23Var = (t23) ef1Var.f;
                t23Var.getClass();
                try {
                    ((pp4) t23Var.d.d).E(str11, str12);
                    return;
                } catch (IllegalArgumentException e3) {
                    Context context = t23Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e3;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
        }
    }

    public /* synthetic */ hq1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
