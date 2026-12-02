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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ co1(ha2 ha2Var, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 16;
        this.b = ha2Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x036d, code lost:
    
        if (rgc.z(r1.getMessagesController().X1(java.lang.Long.valueOf(r5))) == false) goto L127;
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
        iy1 iy1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        fl6 fl6Var;
        int i2;
        fl6 fl6Var2;
        ArrayList arrayList4;
        int size;
        int i3;
        TLRPC.Chat chat;
        fl6 fl6Var3;
        String str2 = "";
        String str3 = " ";
        byte b = 25;
        String str4 = null;
        int i4 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((ov1) this.b).m9((TLObject) this.d, (TLRPC.User) this.c);
                break;
            case 1:
                ov1 ov1Var = (ov1) this.b;
                gz9 gz9Var = (gz9) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                gz9Var.dismiss();
                ov1Var.presentFragment(ProfileActivity.Q2(user.id));
                break;
            case 2:
                ov1 ov1Var2 = (ov1) this.b;
                hx5 hx5Var = (hx5) this.d;
                String str5 = (String) this.c;
                hx5Var.v();
                ep7 ep7Var = new ep7(ov1Var2, ov1Var2.getParentActivity());
                ep7Var.C0(str5, false);
                ep7Var.show();
                break;
            case 3:
                ((ov1) this.b).u9((TLRPC.TL_error) this.d, (TLRPC.TL_messages_editMessage) this.c);
                break;
            case 4:
                ov1 ov1Var3 = (ov1) this.b;
                vi7 vi7Var = (vi7) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                ov1Var3.f = vi7Var.i0(ov1Var3.h.user_id);
                countDownLatch.countDown();
                break;
            case 5:
                rt1 rt1Var = (rt1) this.b;
                TLObject tLObject = (TLObject) this.d;
                z77 z77Var = (z77) this.c;
                st1 st1Var = rt1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    xt1 xt1Var = st1Var.a;
                    ov1 ov1Var4 = xt1Var.R;
                    xt1Var.R.getMessagesController().j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = ov1Var4.getMessagesController().X1(Long.valueOf(ov1Var4.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        ee8.a(z77Var.k.action.photo, X1, false);
                        ov1Var4.getUserConfig().v(X1);
                        ov1Var4.getUserConfig().u(true);
                        z = false;
                        p31.b0(ov1Var4).V(Collections.singletonList(X1), gl.T2(ue6.M0(2131754204, null)), gl.O2(ue6.M0(2131754205, null), -1, 0, new no1(rt1Var, (byte) 8), null), null).j();
                        z77Var.q = z;
                        break;
                    }
                }
                z = false;
                z77Var.q = z;
            case 6:
                yu1 yu1Var = (yu1) this.b;
                yc2 yc2Var = (yc2) this.d;
                TLRPC.Document document = (TLRPC.Document) this.c;
                ov1 ov1Var5 = yu1Var.a;
                if (ov1Var5.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || r11.b) && ov1Var5.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        ov1Var5.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        z77 messageObject = yc2Var == null ? null : yc2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.O3();
                            tL_message.id = messageObject.e1();
                            tL_message.realId = messageObject.L1();
                            tL_message.dialog_id = z77.B0(messageObject.k);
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
                            i = ((e) ov1Var5).currentAccount;
                            arrayList5.add(new z77(i, tL_message, false, true));
                            MediaController.i0(ov1Var5.getParentActivity(), ov1Var5.getAccountInstance(), arrayList5, new lu1(yu1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((yu1) this.b).k((yc2) this.d, (TLRPC.User) this.c);
                break;
            case 8:
                ((yu1) this.b).j((yc2) this.d, (TLRPC.Chat) this.c, 0, false);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                int i6 = ChatActivityEnterView.X7;
                if (!chatActivityEnterView.N2 && (iy1Var = chatActivityEnterView.F0) != null && (text = iy1Var.getText()) != null) {
                    int length = text.length();
                    if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                        str2 = " ";
                    }
                    String concat = str2.concat(str6);
                    chatActivityEnterView.s1 = true;
                    chatActivityEnterView.S6 = false;
                    text.insert(length, concat);
                    chatActivityEnterView.F0.setSelection(text.length());
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        chatActivityEnterView.o1();
                        gl.e3(new bw1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 10:
                yx1 yx1Var = (yx1) this.b;
                wqa wqaVar = (wqa) this.d;
                xca xcaVar = (xca) this.c;
                wqaVar.getViewTreeObserver().removeOnDrawListener(yx1Var);
                xcaVar.a.setHideAvatar(true);
                break;
            case 11:
                tsc tscVar = (tsc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.d;
                ty1 ty1Var = (ty1) this.c;
                RectF rectF = new RectF();
                rectF.set(tscVar.O1);
                if (!rectF.isEmpty()) {
                    tscVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (ty1Var.getLeft() != round || ty1Var.getTop() != round2 || ty1Var.getWidth() != round3 || ty1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        ty1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 12:
                lz1 lz1Var = (lz1) this.b;
                Uri uri = (Uri) this.d;
                File file = (File) this.c;
                try {
                    InputStream openInputStream = lz1Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            rr6 rr6Var = new rr6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(rr6Var);
                            gl.d3(new co1(lz1Var, arrayList6, file, (byte) 13));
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
                ((lz1) this.b).K((File) this.c, (ArrayList) this.d);
                break;
            case 14:
                j22 j22Var = (j22) this.b;
                on onVar = (on) this.d;
                j22 j22Var2 = (j22) this.c;
                j22Var.y = null;
                j22Var.R3 = null;
                onVar.e();
                j22Var.E = (byte) 0;
                if (j22Var2 != null) {
                    j22Var2.a();
                }
                or7.e().k(100, 512);
                break;
            case 15:
                String str7 = (String) this.b;
                String[] strArr = (String[]) this.d;
                ohc ohcVar = (ohc) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    s26 a = s26.a(str7, gl.M(26.0f), false);
                    if (a == null) {
                        a = s26.a(ue6.M0(2131753992, null), gl.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    gl.d3(new kd7((Object) ohcVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 16:
                ha2 ha2Var = (ha2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    ha2Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    ha2Var.getMessagesStorage().x1(ha2Var.y0.invitesCount, ha2Var.w0);
                    ha2Var.u0(false, false);
                    break;
                }
                break;
            case 17:
                ob2 ob2Var = (ob2) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                ob2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b2 = 18;
                if (lowerCase.length() == 0) {
                    gl.d3(new co1(ob2Var, new ArrayList(), new ArrayList(), b2));
                    break;
                } else {
                    String S0 = ue6.D0().S0(lowerCase, true, false);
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
                        String S02 = ue6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str10 = strArr2[i9];
                                if (lowerCase2.startsWith(str10) || nm9.s(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || nm9.s(str3, str10, S02)))) {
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
                                        arrayList9.add(gl.s0(chat2.title, null, str10));
                                    } else {
                                        arrayList9.add(gl.s0(m00.i("@", str9), null, "@" + str10));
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
                    gl.d3(new co1(ob2Var, arrayList8, arrayList9, (byte) 18));
                    break;
                }
                break;
            case 18:
                ((ob2) this.b).E((ArrayList) this.d, (ArrayList) this.c);
                break;
            case 19:
                cc2 cc2Var = (cc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.c;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                if (cc2Var.A.removeAll(arrayList12)) {
                    for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                        cc2Var.d((zc9) arrayList12.get(i12));
                    }
                    cc2Var.G();
                }
                cc2Var.K.removeAll(arrayList11);
                break;
            case 20:
                cc2 cc2Var2 = (cc2) this.b;
                View view = (View) this.d;
                zc9 zc9Var = (zc9) this.c;
                view.setVisibility(0);
                if (cc2Var2.A.remove(zc9Var)) {
                    cc2Var2.d(zc9Var);
                    cc2Var2.G();
                }
                cc2Var2.K.remove(view);
                break;
            case 21:
                pf2 pf2Var = (pf2) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                dtb dtbVar = (dtb) this.c;
                HashMap hashMap = pf2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String s = ud4.s(null, wallPaper.document);
                    if (!hashMap.containsKey(s)) {
                        hashMap.put(s, dtbVar);
                        ud4.H(dtbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    dtbVar.f = true;
                    break;
                }
                break;
            case 22:
                eh2 eh2Var = (eh2) this.b;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = (ArrayList) this.c;
                fl6 fl6Var4 = eh2Var.L;
                fl6 fl6Var5 = eh2Var.M;
                int i13 = eh2Var.e1;
                fl6 fl6Var6 = eh2Var.K;
                int i14 = eh2Var.O;
                ArrayList arrayList15 = eh2Var.F;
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
                            fl6Var = fl6Var4;
                            eh2Var.getMessagesController().S3(eh2Var.N, tL_channels_channelParticipants);
                        } else {
                            fl6Var = fl6Var4;
                            i2 = i4;
                        }
                        eh2Var.getMessagesController().j4(tL_channels_channelParticipants.users, z3);
                        eh2Var.getMessagesController().c4(tL_channels_channelParticipants.chats, z3);
                        long e = eh2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r9 = z3;
                            while (true) {
                                if (r9 < tL_channels_channelParticipants.participants.size()) {
                                    if (z77.B1(tL_channels_channelParticipants.participants.get(r9).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r9);
                                    } else {
                                        r9++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            eh2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = eh2Var.H;
                                fl6Var2 = fl6Var5;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = eh2Var.G;
                                fl6Var2 = fl6Var;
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
                                        fl6Var2.k(z77.B1(channelParticipant.peer), channelParticipant);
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
                                                long B1 = z77.B1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (fl6Var5.f(B1) == null) {
                                                    fl6Var3 = fl6Var;
                                                    if (fl6Var3.f(B1) == null) {
                                                        if (i13 == i2) {
                                                            if (B1 > 0) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    fl6Var3 = fl6Var;
                                                }
                                                arrayList15.remove(i17);
                                                fl6Var6.l(B1);
                                                i17--;
                                                size3--;
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                fl6Var3 = fl6Var;
                                            }
                                            i17++;
                                            fl6Var = fl6Var3;
                                            i2 = 1;
                                        }
                                    }
                                    fl6Var4 = fl6Var;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = eh2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = eh2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new kg2(eh2Var, eh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new sa((byte) 26));
                                        } catch (Exception e2) {
                                            zd4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            fl6Var6.b();
                        }
                        fl6Var2 = fl6Var6;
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
                if (i14 != 2 || eh2Var.k1 <= 0) {
                    ah2 ah2Var = eh2Var.a;
                    eh2Var.C0(ah2Var != null ? ah2Var.d.d1 : 0);
                    eh2Var.Q = false;
                    eh2Var.R = true;
                    sqa sqaVar = eh2Var.f;
                    if (sqaVar != null) {
                        sqaVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                eh2Var.F0();
                ah2 ah2Var2 = eh2Var.a;
                if (ah2Var2 != null) {
                    eu euVar = eh2Var.c;
                    euVar.X1 = eh2Var.B1;
                    euVar.Y1 = false;
                    ah2Var2.f();
                    a8b a8bVar = eh2Var.b;
                    if (a8bVar != null && eh2Var.a.d.d1 == 0 && eh2Var.R) {
                        a8bVar.e(false, true);
                    }
                }
                eh2Var.resumeDelayedFragmentAnimation();
                break;
            case 23:
                gh2 gh2Var = (gh2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.c;
                k41.a(gh2Var.a).b();
                gh2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    p31.b0(S).Q(R.raw.contact_check, 36, ue6.a0(null, null, 2131752757, rgc.r(gh2Var.P1))).j();
                    break;
                }
                break;
            case 24:
                SpannableString spannableString = (SpannableString) this.b;
                zo4 zo4Var = (zo4) this.d;
                yf2 yf2Var = (yf2) this.c;
                pl2.a(spannableString, 0, spannableString.length(), (l56) zo4Var.b);
                yf2Var.run();
                break;
            case 25:
                SpannableString spannableString2 = (SpannableString) this.b;
                zo4 zo4Var2 = (zo4) this.d;
                cq2 cq2Var = (cq2) this.c;
                pl2.a(spannableString2, 0, spannableString2.length(), (l56) zo4Var2.b);
                cq2Var.a(spannableString2);
                break;
            case 26:
                mhc.X(((b17) this.d).l, new kb2((u07) this.b, (xt2) this.c, b));
                break;
            case 27:
                ((ohc) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            case 28:
                pw2 pw2Var = (pw2) this.b;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = (ArrayList) this.c;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (pw2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        pw2Var.f0.add(tL_contact);
                        pw2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) pw2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        pw2Var.f0.remove(tL_contact2);
                        pw2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    pw2Var.N();
                    Utilities.h.c(new dw2(pw2Var, new ArrayList(pw2Var.f0), false ? 1 : 0));
                }
                pw2Var.F(pw2.q(pw2Var.Z), false, false, false, false, true, false);
                pw2Var.d(!arrayList16.isEmpty());
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                pw2 pw2Var2 = (pw2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                int i20 = 0;
                boolean z4 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user3 = updates.users.get(i20);
                    boolean z5 = z4;
                    if (user3.contact) {
                        mw2 mw2Var = (mw2) pw2Var2.a0.get(user3.phone);
                        z5 = z4;
                        if (mw2Var != null) {
                            String a2 = mw2.a(mw2Var.i, mw2Var.j);
                            String a3 = mw2.a(user2.first_name, user2.last_name);
                            z5 = z4;
                            if (mw2Var.m == null) {
                                mw2Var.m = user2;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) pw2Var2.c0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        pw2Var2.c0.put(a3, arrayList18);
                                        pw2Var2.d0.add(a3);
                                    }
                                    arrayList18.add(mw2Var);
                                    ArrayList arrayList19 = (ArrayList) pw2Var2.c0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof mw2) {
                                                    mw2 mw2Var2 = (mw2) obj;
                                                    if (mw2Var2.a == mw2Var.a) {
                                                        if (arrayList19.remove(mw2Var2) && arrayList19.isEmpty()) {
                                                            pw2Var2.c0.remove(a2);
                                                            pw2Var2.d0.remove(a2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z5 = true;
                            }
                        }
                    }
                    if (user3.contact && pw2Var2.g0.get(Long.valueOf(user3.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user3.id;
                        pw2Var2.f0.add(tL_contact3);
                        pw2Var2.g0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z4 = z5;
                }
                pw2Var2.d(true);
                if (z4) {
                    pw2Var2.E(pw2Var2.c0, pw2Var2.d0, pw2Var2.e0, false);
                }
                pw2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }

    public /* synthetic */ co1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
