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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dr1(jhe jheVar, TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.b = jheVar;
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
        p02 p02Var;
        Editable text;
        boolean z2;
        jrb jrbVar;
        t63 t63Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        fv6 fv6Var;
        fv6 fv6Var2;
        int i2;
        ArrayList arrayList4;
        fv6 fv6Var3;
        int size;
        int i3;
        TLRPC.Chat chat;
        fv6 fv6Var4;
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
                ((rx1) this.b).F9((TLRPC.TL_error) this.c, (a5d) this.d);
                break;
            case 1:
                rx1 rx1Var = (rx1) this.b;
                at7 at7Var = (at7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                rx1Var.f = at7Var.j0(rx1Var.h.user_id);
                countDownLatch.countDown();
                break;
            case 2:
                sv1 sv1Var = (sv1) this.b;
                TLObject tLObject = (TLObject) this.c;
                vh7 vh7Var = (vh7) this.d;
                tv1 tv1Var = sv1Var.c;
                if (tLObject instanceof lpc) {
                    lpc lpcVar = (lpc) tLObject;
                    zv1 zv1Var = tv1Var.a;
                    rx1 rx1Var2 = zv1Var.U;
                    zv1Var.U.getMessagesController().q4(lpcVar.users, false);
                    TLRPC.User b22 = rx1Var2.getMessagesController().b2(Long.valueOf(rx1Var2.getUserConfig().n));
                    if ((lpcVar.photo instanceof TLRPC.TL_photo) && b22 != null) {
                        lq8.a(vh7Var.k.action.photo, b22, false);
                        rx1Var2.getUserConfig().v(b22);
                        rx1Var2.getUserConfig().u(true);
                        z = false;
                        x51.b0(rx1Var2).V(Collections.singletonList(b22), an.X2(qo6.M0(2131754172, null)), an.S2(qo6.M0(2131754173, null), -1, 0, new tq1(sv1Var, (byte) 9), null), null).j();
                        vh7Var.q = z;
                        break;
                    }
                }
                z = false;
                vh7Var.q = z;
            case 3:
                bx1 bx1Var = (bx1) this.b;
                wf2 wf2Var = (wf2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                rx1 rx1Var3 = bx1Var.a;
                if (rx1Var3.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || a41.b) && rx1Var3.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        rx1Var3.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        vh7 messageObject = wf2Var == null ? null : wf2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.a4();
                            tL_message.id = messageObject.i1();
                            tL_message.realId = messageObject.P1();
                            tL_message.dialog_id = vh7.E0(messageObject.k);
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
                            i = ((e) rx1Var3).currentAccount;
                            arrayList5.add(new vh7(i, tL_message, false, true));
                            MediaController.d0(rx1Var3.getParentActivity(), rx1Var3.getAccountInstance(), arrayList5, new nw1(bx1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 4:
                ((bx1) this.b).h((wf2) this.c, (TLRPC.User) this.d);
                break;
            case 5:
                ((bx1) this.b).g((wf2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 6:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && (p02Var = chatActivityEnterView.I0) != null && (text = p02Var.getText()) != null) {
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
                        an.i3(new fy1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 7:
                g02 g02Var = (g02) this.b;
                y4b y4bVar = (y4b) this.c;
                fqa fqaVar = (fqa) this.d;
                y4bVar.getViewTreeObserver().removeOnDrawListener(g02Var);
                fqaVar.a.setHideAvatar(true);
                break;
            case 8:
                bue bueVar = (bue) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                a12 a12Var = (a12) this.d;
                RectF rectF = new RectF();
                rectF.set(bueVar.T1);
                if (!rectF.isEmpty()) {
                    bueVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (a12Var.getLeft() != round || a12Var.getTop() != round2 || a12Var.getWidth() != round3 || a12Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a12Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        a12Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 9:
                s12 s12Var = (s12) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = s12Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            t17 t17Var = new t17(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(t17Var);
                            an.h3(new dr1(s12Var, arrayList6, file, (byte) 10));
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
                ((s12) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 11:
                t42 t42Var = (t42) this.b;
                pp ppVar = (pp) this.c;
                t42 t42Var2 = (t42) this.d;
                t42Var.y = null;
                t42Var.U3 = null;
                ppVar.e();
                t42Var.H = (byte) 0;
                if (t42Var2 != null) {
                    t42Var2.a();
                }
                e38.e().k(e38.m1, 512);
                break;
            case 12:
                String str6 = (String) this.b;
                String[] strArr = (String[]) this.c;
                jhe jheVar = (jhe) this.d;
                if (TextUtils.equals(str6, strArr[0])) {
                    mc6 a = mc6.a(str6, an.M(26.0f), false);
                    if (a == null) {
                        a = mc6.a(qo6.M0(2131753960, null), an.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    an.h3(new pn7((Object) jheVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    break;
                }
                break;
            case 13:
                mb2 mb2Var = (mb2) this.b;
                jrb[] jrbVarArr = (jrb[]) this.c;
                View view = (View) this.d;
                if (mb2Var.c == jrbVarArr[0]) {
                    if (!tle.c() || (t63Var = (jrbVar = jrbVarArr[0]).f) == null || (!DictationAsr.S((ys3) t63Var.b) && !DictationAsr.N((ys3) jrbVar.f.b))) {
                        nb2.e(view);
                        break;
                    } else if (!mb2Var.e) {
                        mb2Var.e = true;
                        jrbVarArr[0].t(0L, 0L, new ta7(mb2Var, jrbVarArr, view, false, (byte) 23));
                        break;
                    }
                }
                break;
            case 14:
                cd2 cd2Var = (cd2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    cd2Var.C0.invitesCount = ((ulc) tLObject2).count;
                    cd2Var.getMessagesStorage().B1(cd2Var.C0.invitesCount, cd2Var.A0);
                    cd2Var.C0(false, false);
                    break;
                }
                break;
            case 15:
                ke2 ke2Var = (ke2) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ke2Var.getClass();
                String lowerCase = str7.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    an.h3(new dr1(ke2Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = qo6.D0().S0(lowerCase, true, false);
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
                        String S02 = qo6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str8 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str9 = strArr2[i9];
                                if (lowerCase2.startsWith(str9) || de9.s(str3, str9, lowerCase2) || (S02 != null && (S02.startsWith(str9) || de9.s(str3, str9, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str10 = chat2.username;
                                    if (str10 == null || !str10.startsWith(str9)) {
                                        ArrayList<cgc> arrayList10 = chat2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i10 = 0;
                                            while (i10 < chat2.usernames.size()) {
                                                cgc cgcVar = chat2.usernames.get(i10);
                                                str = str3;
                                                if (cgcVar.active && cgcVar.username.startsWith(str9)) {
                                                    str8 = cgcVar.username;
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
                    an.h3(new dr1(ke2Var, arrayList8, arrayList9, (byte) 16));
                    break;
                }
                break;
            case 16:
                ((ke2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 17:
                ye2 ye2Var = (ye2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (ye2Var.A.remove(arrayList12.get(i12))) {
                        ye2Var.d((pp9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    ye2Var.G();
                }
                ye2Var.K.removeAll(arrayList11);
                break;
            case 18:
                ye2 ye2Var2 = (ye2) this.b;
                View view2 = (View) this.c;
                pp9 pp9Var = (pp9) this.d;
                view2.setVisibility(0);
                if (ye2Var2.A.remove(pp9Var)) {
                    ye2Var2.d(pp9Var);
                    ye2Var2.G();
                }
                ye2Var2.K.remove(view2);
                break;
            case 19:
                ri2 ri2Var = (ri2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                nrd nrdVar = (nrd) this.d;
                HashMap hashMap = ri2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String t = hk4.t(null, wallPaper.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, nrdVar);
                        hk4.I(nrdVar.I).a0(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    nrdVar.f = true;
                    break;
                }
                break;
            case 20:
                hk2 hk2Var = (hk2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                fv6 fv6Var5 = hk2Var.O;
                fv6 fv6Var6 = hk2Var.P;
                int i13 = hk2Var.h1;
                fv6 fv6Var7 = hk2Var.N;
                int i14 = hk2Var.R;
                ArrayList arrayList15 = hk2Var.I;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    wyc wycVar = (wyc) arrayList13.get(i16);
                    pic picVar = (pic) arrayList14.get(i16);
                    if (wycVar == null || picVar == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        fv6Var = fv6Var7;
                    } else {
                        if (i14 == i5) {
                            i2 = i5;
                            fv6Var2 = fv6Var7;
                            hk2Var.getMessagesController().Z3(hk2Var.Q, picVar);
                        } else {
                            fv6Var2 = fv6Var7;
                            i2 = i5;
                        }
                        hk2Var.getMessagesController().q4(picVar.users, z3);
                        hk2Var.getMessagesController().j4(picVar.chats, z3);
                        long e = hk2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r11 = z3;
                            while (true) {
                                if (r11 < picVar.participants.size()) {
                                    if (vh7.F1(picVar.participants.get(r11).peer) == e) {
                                        picVar.participants.remove((int) r11);
                                    } else {
                                        r11++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            hk2Var.n1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = wycVar.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = hk2Var.K;
                                fv6Var3 = fv6Var6;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = hk2Var.J;
                                fv6Var3 = fv6Var5;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(picVar.participants);
                            size = picVar.participants.size();
                            arrayList2 = arrayList13;
                            i3 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i3 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = picVar.participants.get(i3);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        fv6Var3.k(vh7.F1(channelParticipant.peer), channelParticipant);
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
                                                long F1 = vh7.F1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (fv6Var6.f(F1) == null && fv6Var5.f(F1) == null && !(i13 == i2 && F1 > 0 && zfe.z(hk2Var.getMessagesController().b2(Long.valueOf(F1))))) {
                                                    fv6Var4 = fv6Var2;
                                                } else {
                                                    arrayList15.remove(i17);
                                                    fv6Var4 = fv6Var2;
                                                    fv6Var4.l(F1);
                                                    i17--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                fv6Var4 = fv6Var2;
                                            }
                                            i17++;
                                            fv6Var2 = fv6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    fv6Var = fv6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = hk2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = hk2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new nj2(hk2Var, hk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            mk4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            fv6Var2.b();
                        }
                        arrayList4 = arrayList15;
                        fv6Var3 = fv6Var2;
                        arrayList4.clear();
                        arrayList4.addAll(picVar.participants);
                        size = picVar.participants.size();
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
                    fv6Var7 = fv6Var;
                    arrayList13 = arrayList2;
                    i4 = 2;
                    i5 = 1;
                    z3 = false;
                }
                if (i14 != i4 || hk2Var.n1 <= 0) {
                    dk2 dk2Var = hk2Var.a;
                    hk2Var.K0(dk2Var != null ? dk2Var.d.g1 : 0);
                    hk2Var.T = false;
                    hk2Var.U = true;
                    u4b u4bVar = hk2Var.f;
                    if (u4bVar != null) {
                        u4bVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                hk2Var.N0();
                dk2 dk2Var2 = hk2Var.a;
                if (dk2Var2 != null) {
                    cw cwVar = hk2Var.c;
                    cwVar.a2 = hk2Var.E1;
                    cwVar.b2 = false;
                    dk2Var2.f();
                    hmb hmbVar = hk2Var.b;
                    if (hmbVar != null && hk2Var.a.d.g1 == 0 && hk2Var.U) {
                        hmbVar.e(false, true);
                    }
                }
                hk2Var.resumeDelayedFragmentAnimation();
                break;
            case 21:
                jk2 jk2Var = (jk2) this.b;
                pxe.V0(jk2Var.getContext(), jk2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (ik2) this.d, jk2Var.getResourcesProvider());
                break;
            case 22:
                lk2 lk2Var = (lk2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                s61.a(lk2Var.a).b();
                lk2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e T = LaunchActivity.T();
                if (T != null) {
                    x51.b0(T).Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131752727, zfe.r(lk2Var.S1))).j();
                    break;
                }
                break;
            case 23:
                SpannableString spannableString = (SpannableString) this.b;
                us4 us4Var = (us4) this.c;
                aj2 aj2Var = (aj2) this.d;
                uo2.a(spannableString, 0, spannableString.length(), (gf6) us4Var.b);
                aj2Var.run();
                break;
            case 24:
                SpannableString spannableString2 = (SpannableString) this.b;
                us4 us4Var2 = (us4) this.c;
                kt2 kt2Var = (kt2) this.d;
                uo2.a(spannableString2, 0, spannableString2.length(), (gf6) us4Var2.b);
                kt2Var.a(spannableString2);
                break;
            case 25:
                ghe.c0(((ab7) this.c).l, new ce2((ta7) this.b, (lx2) this.d, b2));
                break;
            case 26:
                ((jhe) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            case 27:
                b03 b03Var = (b03) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (b03Var.j0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        b03Var.i0.add(tL_contact);
                        b03Var.j0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) b03Var.j0.get(l);
                    if (tL_contact2 != null) {
                        b03Var.i0.remove(tL_contact2);
                        b03Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    b03Var.N();
                    Utilities.h.b(new qz2(b03Var, new ArrayList(b03Var.i0), false ? 1 : 0));
                }
                b03Var.F(b03.q(b03Var.c0), false, false, false, false, true, false);
                b03Var.d(!arrayList16.isEmpty());
                b03Var.getNotificationCenter().k(25, new Object[0]);
                break;
            case 28:
                b03 b03Var2 = (b03) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i20);
                    boolean z6 = z5;
                    if (user2.contact) {
                        yz2 yz2Var = (yz2) b03Var2.d0.get(user2.phone);
                        z6 = z5;
                        if (yz2Var != null) {
                            String a2 = yz2.a(yz2Var.i, yz2Var.j);
                            String a3 = yz2.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (yz2Var.m == null) {
                                yz2Var.m = user;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) b03Var2.f0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        b03Var2.f0.put(a3, arrayList18);
                                        b03Var2.g0.add(a3);
                                    }
                                    arrayList18.add(yz2Var);
                                    ArrayList arrayList19 = (ArrayList) b03Var2.f0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof yz2) {
                                                    yz2 yz2Var2 = (yz2) obj;
                                                    if (yz2Var2.a == yz2Var.a) {
                                                        if (arrayList19.remove(yz2Var2) && arrayList19.isEmpty()) {
                                                            b03Var2.f0.remove(a2);
                                                            b03Var2.g0.remove(a2);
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
                    if (user2.contact && b03Var2.j0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        b03Var2.i0.add(tL_contact3);
                        b03Var2.j0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z5 = z6;
                }
                b03Var2.d(true);
                if (z5) {
                    b03Var2.E(b03Var2.f0, b03Var2.g0, b03Var2.h0, false);
                }
                b03Var2.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                b03 b03Var3 = (b03) this.b;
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
                            TLRPC.User b23 = b03Var3.getMessagesController().b2(Long.valueOf(tL_contactStatus.user_id));
                            if (b23 != null) {
                                b23.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList20.add(tL_user);
                        }
                    }
                    b03Var3.getMessagesStorage().r2(arrayList20, true);
                }
                e38 notificationCenter = b03Var3.getNotificationCenter();
                int i23 = kq7.A5;
                notificationCenter.k(2, 4);
                break;
        }
    }

    public /* synthetic */ dr1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
