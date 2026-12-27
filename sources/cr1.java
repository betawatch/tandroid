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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cr1(xfe xfeVar, TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.b = xfeVar;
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
        o02 o02Var;
        Editable text;
        boolean z2;
        kqb kqbVar;
        s63 s63Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        dv6 dv6Var;
        dv6 dv6Var2;
        int i2;
        ArrayList arrayList4;
        dv6 dv6Var3;
        int size;
        int i3;
        TLRPC.Chat chat;
        dv6 dv6Var4;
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
                ((qx1) this.b).F9((TLRPC.TL_error) this.c, (s3d) this.d);
                break;
            case 1:
                qx1 qx1Var = (qx1) this.b;
                ms7 ms7Var = (ms7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                qx1Var.f = ms7Var.j0(qx1Var.h.user_id);
                countDownLatch.countDown();
                break;
            case 2:
                rv1 rv1Var = (rv1) this.b;
                TLObject tLObject = (TLObject) this.c;
                hh7 hh7Var = (hh7) this.d;
                sv1 sv1Var = rv1Var.c;
                if (tLObject instanceof doc) {
                    doc docVar = (doc) tLObject;
                    yv1 yv1Var = sv1Var.a;
                    qx1 qx1Var2 = yv1Var.U;
                    yv1Var.U.getMessagesController().q4(docVar.users, false);
                    TLRPC.User b22 = qx1Var2.getMessagesController().b2(Long.valueOf(qx1Var2.getUserConfig().n));
                    if ((docVar.photo instanceof TLRPC.TL_photo) && b22 != null) {
                        lp8.a(hh7Var.k.action.photo, b22, false);
                        qx1Var2.getUserConfig().v(b22);
                        qx1Var2.getUserConfig().u(true);
                        z = false;
                        w51.b0(qx1Var2).V(Collections.singletonList(b22), an.X2(oo6.M0(2131754172, null)), an.S2(oo6.M0(2131754173, null), -1, 0, new sq1(rv1Var, (byte) 9), null), null).j();
                        hh7Var.q = z;
                        break;
                    }
                }
                z = false;
                hh7Var.q = z;
            case 3:
                ax1 ax1Var = (ax1) this.b;
                vf2 vf2Var = (vf2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                qx1 qx1Var3 = ax1Var.a;
                if (qx1Var3.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || z31.b) && qx1Var3.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        qx1Var3.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        hh7 messageObject = vf2Var == null ? null : vf2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.a4();
                            tL_message.id = messageObject.i1();
                            tL_message.realId = messageObject.P1();
                            tL_message.dialog_id = hh7.E0(messageObject.k);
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
                            i = ((e) qx1Var3).currentAccount;
                            arrayList5.add(new hh7(i, tL_message, false, true));
                            MediaController.d0(qx1Var3.getParentActivity(), qx1Var3.getAccountInstance(), arrayList5, new mw1(ax1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 4:
                ((ax1) this.b).h((vf2) this.c, (TLRPC.User) this.d);
                break;
            case 5:
                ((ax1) this.b).g((vf2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 6:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && (o02Var = chatActivityEnterView.I0) != null && (text = o02Var.getText()) != null) {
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
                        an.i3(new ey1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 7:
                f02 f02Var = (f02) this.b;
                z3b z3bVar = (z3b) this.c;
                gpa gpaVar = (gpa) this.d;
                z3bVar.getViewTreeObserver().removeOnDrawListener(f02Var);
                gpaVar.a.setHideAvatar(true);
                break;
            case 8:
                mse mseVar = (mse) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                z02 z02Var = (z02) this.d;
                RectF rectF = new RectF();
                rectF.set(mseVar.T1);
                if (!rectF.isEmpty()) {
                    mseVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (z02Var.getLeft() != round || z02Var.getTop() != round2 || z02Var.getWidth() != round3 || z02Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) z02Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        z02Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 9:
                r12 r12Var = (r12) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = r12Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            f17 f17Var = new f17(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(f17Var);
                            an.h3(new cr1(r12Var, arrayList6, file, (byte) 10));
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
                ((r12) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 11:
                s42 s42Var = (s42) this.b;
                pp ppVar = (pp) this.c;
                s42 s42Var2 = (s42) this.d;
                s42Var.y = null;
                s42Var.U3 = null;
                ppVar.e();
                s42Var.H = (byte) 0;
                if (s42Var2 != null) {
                    s42Var2.a();
                }
                q28.e().k(q28.m1, 512);
                break;
            case 12:
                String str6 = (String) this.b;
                String[] strArr = (String[]) this.c;
                xfe xfeVar = (xfe) this.d;
                if (TextUtils.equals(str6, strArr[0])) {
                    kc6 a = kc6.a(str6, an.M(26.0f), false);
                    if (a == null) {
                        a = kc6.a(oo6.M0(2131753960, null), an.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    an.h3(new an7((Object) xfeVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    break;
                }
                break;
            case 13:
                lb2 lb2Var = (lb2) this.b;
                kqb[] kqbVarArr = (kqb[]) this.c;
                View view = (View) this.d;
                if (lb2Var.c == kqbVarArr[0]) {
                    if (!eke.c() || (s63Var = (kqbVar = kqbVarArr[0]).f) == null || (!DictationAsr.S((xs3) s63Var.b) && !DictationAsr.N((xs3) kqbVar.f.b))) {
                        mb2.e(view);
                        break;
                    } else if (!lb2Var.e) {
                        lb2Var.e = true;
                        kqbVarArr[0].t(0L, 0L, new fa7(lb2Var, kqbVarArr, view, false, (byte) 23));
                        break;
                    }
                }
                break;
            case 14:
                bd2 bd2Var = (bd2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    bd2Var.C0.invitesCount = ((mkc) tLObject2).count;
                    bd2Var.getMessagesStorage().B1(bd2Var.C0.invitesCount, bd2Var.A0);
                    bd2Var.C0(false, false);
                    break;
                }
                break;
            case 15:
                je2 je2Var = (je2) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                je2Var.getClass();
                String lowerCase = str7.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    an.h3(new cr1(je2Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = oo6.D0().S0(lowerCase, true, false);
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
                        String S02 = oo6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str8 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str9 = strArr2[i9];
                                if (lowerCase2.startsWith(str9) || dd9.s(str3, str9, lowerCase2) || (S02 != null && (S02.startsWith(str9) || dd9.s(str3, str9, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str10 = chat2.username;
                                    if (str10 == null || !str10.startsWith(str9)) {
                                        ArrayList<uec> arrayList10 = chat2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i10 = 0;
                                            while (i10 < chat2.usernames.size()) {
                                                uec uecVar = chat2.usernames.get(i10);
                                                str = str3;
                                                if (uecVar.active && uecVar.username.startsWith(str9)) {
                                                    str8 = uecVar.username;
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
                                        arrayList9.add(an.s0(chat2.title, null, str9));
                                    } else {
                                        arrayList9.add(an.s0(w50.i("@", str8), null, "@" + str9));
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
                    an.h3(new cr1(je2Var, arrayList8, arrayList9, (byte) 16));
                    break;
                }
                break;
            case 16:
                ((je2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 17:
                xe2 xe2Var = (xe2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (xe2Var.A.remove(arrayList12.get(i12))) {
                        xe2Var.d((qo9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    xe2Var.G();
                }
                xe2Var.K.removeAll(arrayList11);
                break;
            case 18:
                xe2 xe2Var2 = (xe2) this.b;
                View view2 = (View) this.c;
                qo9 qo9Var = (qo9) this.d;
                view2.setVisibility(0);
                if (xe2Var2.A.remove(qo9Var)) {
                    xe2Var2.d(qo9Var);
                    xe2Var2.G();
                }
                xe2Var2.K.remove(view2);
                break;
            case 19:
                qi2 qi2Var = (qi2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                eqd eqdVar = (eqd) this.d;
                HashMap hashMap = qi2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String t = gk4.t(null, wallPaper.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, eqdVar);
                        gk4.I(eqdVar.I).a0(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    eqdVar.f = true;
                    break;
                }
                break;
            case 20:
                gk2 gk2Var = (gk2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                dv6 dv6Var5 = gk2Var.O;
                dv6 dv6Var6 = gk2Var.P;
                int i13 = gk2Var.h1;
                dv6 dv6Var7 = gk2Var.N;
                int i14 = gk2Var.R;
                ArrayList arrayList15 = gk2Var.I;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    oxc oxcVar = (oxc) arrayList13.get(i16);
                    hhc hhcVar = (hhc) arrayList14.get(i16);
                    if (oxcVar == null || hhcVar == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        dv6Var = dv6Var7;
                    } else {
                        if (i14 == i5) {
                            i2 = i5;
                            dv6Var2 = dv6Var7;
                            gk2Var.getMessagesController().Z3(gk2Var.Q, hhcVar);
                        } else {
                            dv6Var2 = dv6Var7;
                            i2 = i5;
                        }
                        gk2Var.getMessagesController().q4(hhcVar.users, z3);
                        gk2Var.getMessagesController().j4(hhcVar.chats, z3);
                        long e = gk2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r11 = z3;
                            while (true) {
                                if (r11 < hhcVar.participants.size()) {
                                    if (hh7.F1(hhcVar.participants.get(r11).peer) == e) {
                                        hhcVar.participants.remove((int) r11);
                                    } else {
                                        r11++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            gk2Var.n1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = oxcVar.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = gk2Var.K;
                                dv6Var3 = dv6Var6;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = gk2Var.J;
                                dv6Var3 = dv6Var5;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(hhcVar.participants);
                            size = hhcVar.participants.size();
                            arrayList2 = arrayList13;
                            i3 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i3 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = hhcVar.participants.get(i3);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        dv6Var3.k(hh7.F1(channelParticipant.peer), channelParticipant);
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
                                                long F1 = hh7.F1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (dv6Var6.f(F1) == null && dv6Var5.f(F1) == null && !(i13 == i2 && F1 > 0 && nee.z(gk2Var.getMessagesController().b2(Long.valueOf(F1))))) {
                                                    dv6Var4 = dv6Var2;
                                                } else {
                                                    arrayList15.remove(i17);
                                                    dv6Var4 = dv6Var2;
                                                    dv6Var4.l(F1);
                                                    i17--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                dv6Var4 = dv6Var2;
                                            }
                                            i17++;
                                            dv6Var2 = dv6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    dv6Var = dv6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = gk2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = gk2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new mj2(gk2Var, gk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            lk4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            dv6Var2.b();
                        }
                        arrayList4 = arrayList15;
                        dv6Var3 = dv6Var2;
                        arrayList4.clear();
                        arrayList4.addAll(hhcVar.participants);
                        size = hhcVar.participants.size();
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
                    dv6Var7 = dv6Var;
                    arrayList13 = arrayList2;
                    i4 = 2;
                    i5 = 1;
                    z3 = false;
                }
                if (i14 != i4 || gk2Var.n1 <= 0) {
                    ck2 ck2Var = gk2Var.a;
                    gk2Var.K0(ck2Var != null ? ck2Var.d.g1 : 0);
                    gk2Var.T = false;
                    gk2Var.U = true;
                    v3b v3bVar = gk2Var.f;
                    if (v3bVar != null) {
                        v3bVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                gk2Var.N0();
                ck2 ck2Var2 = gk2Var.a;
                if (ck2Var2 != null) {
                    cw cwVar = gk2Var.c;
                    cwVar.a2 = gk2Var.E1;
                    cwVar.b2 = false;
                    ck2Var2.f();
                    ilb ilbVar = gk2Var.b;
                    if (ilbVar != null && gk2Var.a.d.g1 == 0 && gk2Var.U) {
                        ilbVar.e(false, true);
                    }
                }
                gk2Var.resumeDelayedFragmentAnimation();
                break;
            case 21:
                ik2 ik2Var = (ik2) this.b;
                bwe.V0(ik2Var.getContext(), ik2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (hk2) this.d, ik2Var.getResourcesProvider());
                break;
            case 22:
                kk2 kk2Var = (kk2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                r61.a(kk2Var.a).b();
                kk2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e T = LaunchActivity.T();
                if (T != null) {
                    w51.b0(T).Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131752727, nee.r(kk2Var.S1))).j();
                    break;
                }
                break;
            case 23:
                SpannableString spannableString = (SpannableString) this.b;
                ts4 ts4Var = (ts4) this.c;
                zi2 zi2Var = (zi2) this.d;
                to2.a(spannableString, 0, spannableString.length(), (ef6) ts4Var.b);
                zi2Var.run();
                break;
            case 24:
                SpannableString spannableString2 = (SpannableString) this.b;
                ts4 ts4Var2 = (ts4) this.c;
                jt2 jt2Var = (jt2) this.d;
                to2.a(spannableString2, 0, spannableString2.length(), (ef6) ts4Var2.b);
                jt2Var.a(spannableString2);
                break;
            case 25:
                ufe.c0(((ma7) this.c).l, new be2((fa7) this.b, (kx2) this.d, b2));
                break;
            case 26:
                ((xfe) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            case 27:
                a03 a03Var = (a03) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (a03Var.j0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        a03Var.i0.add(tL_contact);
                        a03Var.j0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) a03Var.j0.get(l);
                    if (tL_contact2 != null) {
                        a03Var.i0.remove(tL_contact2);
                        a03Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    a03Var.N();
                    Utilities.h.b(new pz2(a03Var, new ArrayList(a03Var.i0), false ? 1 : 0));
                }
                a03Var.F(a03.q(a03Var.c0), false, false, false, false, true, false);
                a03Var.d(!arrayList16.isEmpty());
                a03Var.getNotificationCenter().k(25, new Object[0]);
                break;
            case 28:
                a03 a03Var2 = (a03) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i20);
                    boolean z6 = z5;
                    if (user2.contact) {
                        xz2 xz2Var = (xz2) a03Var2.d0.get(user2.phone);
                        z6 = z5;
                        if (xz2Var != null) {
                            String a2 = xz2.a(xz2Var.i, xz2Var.j);
                            String a3 = xz2.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (xz2Var.m == null) {
                                xz2Var.m = user;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) a03Var2.f0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        a03Var2.f0.put(a3, arrayList18);
                                        a03Var2.g0.add(a3);
                                    }
                                    arrayList18.add(xz2Var);
                                    ArrayList arrayList19 = (ArrayList) a03Var2.f0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof xz2) {
                                                    xz2 xz2Var2 = (xz2) obj;
                                                    if (xz2Var2.a == xz2Var.a) {
                                                        if (arrayList19.remove(xz2Var2) && arrayList19.isEmpty()) {
                                                            a03Var2.f0.remove(a2);
                                                            a03Var2.g0.remove(a2);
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
                    if (user2.contact && a03Var2.j0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        a03Var2.i0.add(tL_contact3);
                        a03Var2.j0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z5 = z6;
                }
                a03Var2.d(true);
                if (z5) {
                    a03Var2.E(a03Var2.f0, a03Var2.g0, a03Var2.h0, false);
                }
                a03Var2.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                a03 a03Var3 = (a03) this.b;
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
                            TLRPC.User b23 = a03Var3.getMessagesController().b2(Long.valueOf(tL_contactStatus.user_id));
                            if (b23 != null) {
                                b23.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList20.add(tL_user);
                        }
                    }
                    a03Var3.getMessagesStorage().r2(arrayList20, true);
                }
                q28 notificationCenter = a03Var3.getNotificationCenter();
                int i23 = wp7.A5;
                notificationCenter.k(2, 4);
                break;
        }
    }

    public /* synthetic */ cr1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
