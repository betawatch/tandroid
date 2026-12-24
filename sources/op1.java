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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ op1(vpc vpcVar, TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.b = vpcVar;
        this.d = updates;
        this.c = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x042e, code lost:
    
        if (moc.z(r1.getMessagesController().Z1(java.lang.Long.valueOf(r8))) != false) goto L165;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03db A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42, types: [int] */
    /* JADX WARN: Type inference failed for: r10v46 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        ty1 ty1Var;
        Editable text;
        boolean z2;
        wjb wjbVar;
        ue3 ue3Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        int i4;
        kp6 kp6Var;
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
                ((zv1) this.b).t9((TLRPC.TL_error) this.c, (TLMethod_messages_editMessage) this.d);
                break;
            case 1:
                zv1 zv1Var = (zv1) this.b;
                en7 en7Var = (en7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                zv1Var.f = en7Var.i0(zv1Var.h.user_id);
                countDownLatch.countDown();
                break;
            case 2:
                cu1 cu1Var = (cu1) this.b;
                TLObject tLObject = (TLObject) this.c;
                fc7 fc7Var = (fc7) this.d;
                du1 du1Var = cu1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    iu1 iu1Var = du1Var.a;
                    zv1 zv1Var2 = iu1Var.R;
                    iu1Var.R.getMessagesController().m4(tL_photos_photo.users, false);
                    TLRPC.User Z1 = zv1Var2.getMessagesController().Z1(Long.valueOf(zv1Var2.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && Z1 != null) {
                        bk8.a(fc7Var.k.action.photo, Z1, false);
                        zv1Var2.getUserConfig().v(Z1);
                        zv1Var2.getUserConfig().u(true);
                        z = false;
                        j41.b0(zv1Var2).V(Collections.singletonList(Z1), bm.W2(wi6.M0(2131754204, null)), bm.R2(wi6.M0(2131754205, null), -1, 0, new ep1(cu1Var, (byte) 8), null), null).j();
                        fc7Var.q = z;
                        break;
                    }
                }
                z = false;
                fc7Var.q = z;
            case 3:
                jv1 jv1Var = (jv1) this.b;
                yd2 yd2Var = (yd2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                zv1 zv1Var3 = jv1Var.a;
                if (zv1Var3.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || l21.b) && zv1Var3.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        zv1Var3.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        fc7 messageObject = yd2Var == null ? null : yd2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.Y3();
                            tL_message.id = messageObject.i1();
                            tL_message.realId = messageObject.P1();
                            tL_message.dialog_id = fc7.E0(messageObject.k);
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
                            i = ((e) zv1Var3).currentAccount;
                            arrayList5.add(new fc7(i, tL_message, false, true));
                            MediaController.d0(zv1Var3.getParentActivity(), zv1Var3.getAccountInstance(), arrayList5, new wu1(jv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 4:
                ((jv1) this.b).h((yd2) this.c, (TLRPC.User) this.d);
                break;
            case 5:
                ((jv1) this.b).g((yd2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 6:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                int i10 = ChatActivityEnterView.V7;
                if (!chatActivityEnterView.N2 && (ty1Var = chatActivityEnterView.F0) != null && (text = ty1Var.getText()) != null) {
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
                        break;
                    } else {
                        chatActivityEnterView.o1();
                        bm.h3(new ow1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 7:
                ky1 ky1Var = (ky1) this.b;
                oxa oxaVar = (oxa) this.c;
                yia yiaVar = (yia) this.d;
                oxaVar.getViewTreeObserver().removeOnDrawListener(ky1Var);
                yiaVar.a.setHideAvatar(true);
                break;
            case 8:
                h1d h1dVar = (h1d) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ez1 ez1Var = (ez1) this.d;
                RectF rectF = new RectF();
                rectF.set(h1dVar.Q1);
                if (!rectF.isEmpty()) {
                    h1dVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (ez1Var.getLeft() != round || ez1Var.getTop() != round2 || ez1Var.getWidth() != round3 || ez1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ez1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        ez1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 9:
                wz1 wz1Var = (wz1) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = wz1Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            xv6 xv6Var = new xv6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(xv6Var);
                            bm.g3(new op1(wz1Var, arrayList6, file, (byte) 10));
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
                ((wz1) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 11:
                u22 u22Var = (u22) this.b;
                qo qoVar = (qo) this.c;
                u22 u22Var2 = (u22) this.d;
                u22Var.y = null;
                u22Var.R3 = null;
                qoVar.e();
                u22Var.E = (byte) 0;
                if (u22Var2 != null) {
                    u22Var2.a();
                }
                xw7.e().k(xw7.m1, 512);
                break;
            case 12:
                String str6 = (String) this.b;
                String[] strArr = (String[]) this.c;
                vpc vpcVar = (vpc) this.d;
                if (TextUtils.equals(str6, strArr[0])) {
                    s66 a = s66.a(str6, bm.M(26.0f), false);
                    if (a == null) {
                        a = s66.a(wi6.M0(2131753992, null), bm.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bm.g3(new vh7((Object) vpcVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 13:
                p92 p92Var = (p92) this.b;
                wjb[] wjbVarArr = (wjb[]) this.c;
                View view = (View) this.d;
                if (p92Var.c == wjbVarArr[0]) {
                    if (!ftc.c() || (ue3Var = (wjbVar = wjbVarArr[0]).f) == null || (!DictationAsr.S((np3) ue3Var.b) && !DictationAsr.N((np3) wjbVar.f.b))) {
                        q92.e(view);
                        break;
                    } else if (!p92Var.e) {
                        p92Var.e = true;
                        wjbVarArr[0].t(0L, 0L, new b57(p92Var, wjbVarArr, view, false, (byte) 20));
                        break;
                    }
                }
                break;
            case 14:
                eb2 eb2Var = (eb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    eb2Var.z0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    eb2Var.getMessagesStorage().A1(eb2Var.z0.invitesCount, eb2Var.x0);
                    eb2Var.v0(false, false);
                    break;
                }
                break;
            case 15:
                nc2 nc2Var = (nc2) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                nc2Var.getClass();
                String lowerCase = str7.trim().toLowerCase();
                byte b2 = 16;
                if (lowerCase.length() == 0) {
                    bm.g3(new op1(nc2Var, new ArrayList(), new ArrayList(), b2));
                    break;
                } else {
                    String S0 = wi6.D0().S0(lowerCase, true, false);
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
                        String S02 = wi6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str8 = str4;
                        char c = 0;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i11) {
                                String str9 = strArr2[i13];
                                if (lowerCase2.startsWith(str9) || nu9.t(str3, str9, lowerCase2) || (S02 != null && (S02.startsWith(str9) || nu9.t(str3, str9, S02)))) {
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
                    bm.g3(new op1(nc2Var, arrayList8, arrayList9, (byte) 16));
                    break;
                }
                break;
            case 16:
                ((nc2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 17:
                bd2 bd2Var = (bd2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i15 = 0; i15 < arrayList11.size(); i15++) {
                    ((View) arrayList11.get(i15)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i16 = 0; i16 < arrayList12.size(); i16++) {
                    if (bd2Var.A.remove(arrayList12.get(i16))) {
                        bd2Var.d((cj9) arrayList12.get(i16));
                        z4 = true;
                    }
                }
                if (z4) {
                    bd2Var.G();
                }
                bd2Var.K.removeAll(arrayList11);
                break;
            case 18:
                bd2 bd2Var2 = (bd2) this.b;
                View view2 = (View) this.c;
                cj9 cj9Var = (cj9) this.d;
                view2.setVisibility(0);
                if (bd2Var2.A.remove(cj9Var)) {
                    bd2Var2.d(cj9Var);
                    bd2Var2.G();
                }
                bd2Var2.K.remove(view2);
                break;
            case 19:
                tg2 tg2Var = (tg2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                o0c o0cVar = (o0c) this.d;
                HashMap hashMap = tg2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String t = uf4.t(null, wallPaper.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, o0cVar);
                        uf4.I(o0cVar.F).a0(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    o0cVar.f = true;
                    break;
                }
                break;
            case 20:
                ji2 ji2Var = (ji2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                kp6 kp6Var2 = ji2Var.L;
                kp6 kp6Var3 = ji2Var.M;
                int i17 = ji2Var.e1;
                kp6 kp6Var4 = ji2Var.K;
                int i18 = ji2Var.O;
                ArrayList arrayList15 = ji2Var.F;
                int i19 = 0;
                int i20 = 0;
                while (i20 < arrayList13.size()) {
                    TLMethod_channels_getParticipants tLMethod_channels_getParticipants = (TLMethod_channels_getParticipants) arrayList13.get(i20);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i20);
                    if (tLMethod_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        i2 = i17;
                    } else {
                        if (i18 == i8) {
                            i4 = i8;
                            i3 = i17;
                            ji2Var.getMessagesController().V3(ji2Var.N, tL_channels_channelParticipants);
                        } else {
                            i3 = i17;
                            i4 = i8;
                        }
                        ji2Var.getMessagesController().m4(tL_channels_channelParticipants.users, z3);
                        ji2Var.getMessagesController().f4(tL_channels_channelParticipants.chats, z3);
                        long e = ji2Var.getUserConfig().e();
                        if (i3 != 0) {
                            ?? r10 = z3;
                            while (true) {
                                if (r10 < tL_channels_channelParticipants.participants.size()) {
                                    if (fc7.F1(tL_channels_channelParticipants.participants.get(r10).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r10);
                                    } else {
                                        r10++;
                                    }
                                }
                            }
                        }
                        if (i18 == 2) {
                            ji2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tLMethod_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = ji2Var.H;
                                kp6Var = kp6Var3;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = ji2Var.G;
                                kp6Var = kp6Var2;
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
                                        kp6Var.k(fc7.F1(channelParticipant.peer), channelParticipant);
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
                                                long F1 = fc7.F1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (kp6Var3.f(F1) == null && kp6Var2.f(F1) == null) {
                                                    i6 = i3;
                                                    if (i6 == i4) {
                                                        if (F1 > 0) {
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    i6 = i3;
                                                }
                                                arrayList15.remove(i21);
                                                kp6Var4.l(F1);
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
                                            zf4.g(e2, true);
                                        }
                                    }
                                    i19 = size2;
                                }
                            }
                        } else {
                            kp6Var4.b();
                        }
                        kp6Var = kp6Var4;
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
                    kxa kxaVar = ji2Var.f;
                    if (kxaVar != null) {
                        kxaVar.setVisibility((i18 != 0 || i19 > 5) ? 0 : 8);
                    }
                }
                ji2Var.G0();
                fi2 fi2Var2 = ji2Var.a;
                if (fi2Var2 != null) {
                    cv cvVar = ji2Var.c;
                    cvVar.X1 = ji2Var.B1;
                    cvVar.Y1 = false;
                    fi2Var2.f();
                    teb tebVar = ji2Var.b;
                    if (tebVar != null && ji2Var.a.d.d1 == 0 && ji2Var.R) {
                        tebVar.e(false, true);
                    }
                }
                ji2Var.resumeDelayedFragmentAnimation();
                break;
            case 21:
                li2 li2Var = (li2) this.b;
                s4d.M0(li2Var.getContext(), li2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (ki2) this.d, li2Var.getResourcesProvider());
                break;
            case 22:
                ni2 ni2Var = (ni2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                e51.a(ni2Var.a).b();
                ni2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e T = LaunchActivity.T();
                if (T != null) {
                    j41.b0(T).Q(R.raw.contact_check, 36, wi6.a0(null, null, 2131752759, moc.r(ni2Var.P1))).j();
                    break;
                }
                break;
            case 23:
                SpannableString spannableString = (SpannableString) this.b;
                xq4 xq4Var = (xq4) this.c;
                ch2 ch2Var = (ch2) this.d;
                wm2.a(spannableString, 0, spannableString.length(), (n96) xq4Var.b);
                ch2Var.run();
                break;
            case 24:
                SpannableString spannableString2 = (SpannableString) this.b;
                xq4 xq4Var2 = (xq4) this.c;
                ir2 ir2Var = (ir2) this.d;
                wm2.a(spannableString2, 0, spannableString2.length(), (n96) xq4Var2.b);
                ir2Var.a(spannableString2);
                break;
            case 25:
                spc.X(((i57) this.c).l, new jc2((b57) this.b, (iv2) this.d, (byte) 24));
                break;
            case 26:
                ((vpc) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            case 27:
                yx2 yx2Var = (yx2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i22 = 0; i22 < arrayList16.size(); i22++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i22);
                    if (yx2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        yx2Var.f0.add(tL_contact);
                        yx2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i23 = 0; i23 < arrayList17.size(); i23++) {
                    Long l = (Long) arrayList17.get(i23);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) yx2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        yx2Var.f0.remove(tL_contact2);
                        yx2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    yx2Var.N();
                    Utilities.h.b(new ox2(yx2Var, new ArrayList(yx2Var.f0), false ? 1 : 0));
                }
                yx2Var.F(yx2.q(yx2Var.Z), false, false, false, false, true, false);
                yx2Var.d(!arrayList16.isEmpty());
                yx2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            case 28:
                yx2 yx2Var2 = (yx2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i24 = 0;
                boolean z5 = false;
                while (i24 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i24);
                    boolean z6 = z5;
                    if (user2.contact) {
                        vx2 vx2Var = (vx2) yx2Var2.a0.get(user2.phone);
                        z6 = z5;
                        if (vx2Var != null) {
                            String a2 = vx2.a(vx2Var.i, vx2Var.j);
                            String a3 = vx2.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (vx2Var.m == null) {
                                vx2Var.m = user;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) yx2Var2.c0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        yx2Var2.c0.put(a3, arrayList18);
                                        yx2Var2.d0.add(a3);
                                    }
                                    arrayList18.add(vx2Var);
                                    ArrayList arrayList19 = (ArrayList) yx2Var2.c0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i25 = 0;
                                        while (true) {
                                            if (i25 < size4) {
                                                Object obj = arrayList19.get(i25);
                                                i25++;
                                                if (obj instanceof vx2) {
                                                    vx2 vx2Var2 = (vx2) obj;
                                                    if (vx2Var2.a == vx2Var.a) {
                                                        if (arrayList19.remove(vx2Var2) && arrayList19.isEmpty()) {
                                                            yx2Var2.c0.remove(a2);
                                                            yx2Var2.d0.remove(a2);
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
                    if (user2.contact && yx2Var2.g0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        yx2Var2.f0.add(tL_contact3);
                        yx2Var2.g0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i24++;
                    z5 = z6;
                }
                yx2Var2.d(true);
                if (z5) {
                    yx2Var2.E(yx2Var2.c0, yx2Var2.d0, yx2Var2.e0, false);
                }
                yx2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                yx2 yx2Var3 = (yx2) this.b;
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
                            TLRPC.User Z12 = yx2Var3.getMessagesController().Z1(Long.valueOf(tL_contactStatus.user_id));
                            if (Z12 != null) {
                                Z12.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList20.add(tL_user);
                        }
                    }
                    yx2Var3.getMessagesStorage().q2(arrayList20, true);
                }
                xw7 notificationCenter = yx2Var3.getNotificationCenter();
                int i27 = pk7.w5;
                notificationCenter.k(2, 4);
                break;
        }
    }

    public /* synthetic */ op1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
