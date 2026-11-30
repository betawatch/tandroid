// default package

import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qn1(n92 n92Var, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 17;
        this.b = n92Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46, types: [int] */
    /* JADX WARN: Type inference failed for: r9v49 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        wx1 wx1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ik6 ik6Var;
        ik6 ik6Var2;
        int i2;
        ik6 ik6Var3;
        ArrayList arrayList4;
        int size;
        int i3;
        TLRPC.Chat chat;
        ik6 ik6Var4;
        String str2 = "";
        String str3 = " ";
        byte b = 26;
        byte b2 = 25;
        String str4 = null;
        int i4 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((cv1) this.b).l9((TLObject) this.d, (TLRPC.User) this.c);
                break;
            case 1:
                cv1 cv1Var = (cv1) this.b;
                dy9 dy9Var = (dy9) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                dy9Var.dismiss();
                cv1Var.presentFragment(ProfileActivity.P2(user.id));
                break;
            case 2:
                cv1 cv1Var2 = (cv1) this.b;
                jw5 jw5Var = (jw5) this.d;
                String str5 = (String) this.c;
                jw5Var.v();
                eo7 eo7Var = new eo7(cv1Var2, cv1Var2.getParentActivity());
                eo7Var.I0(str5, false);
                eo7Var.show();
                break;
            case 3:
                ((cv1) this.b).t9((TLRPC.TL_error) this.d, (TLRPC.TL_messages_editMessage) this.c);
                break;
            case 4:
                cv1 cv1Var3 = (cv1) this.b;
                uh7 uh7Var = (uh7) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                cv1Var3.f = uh7Var.i0(cv1Var3.h.user_id);
                countDownLatch.countDown();
                break;
            case 5:
                ft1 ft1Var = (ft1) this.b;
                TLObject tLObject = (TLObject) this.d;
                a77 a77Var = (a77) this.c;
                gt1 gt1Var = ft1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    lt1 lt1Var = gt1Var.a;
                    cv1 cv1Var4 = lt1Var.R;
                    lt1Var.R.getMessagesController().j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = cv1Var4.getMessagesController().X1(Long.valueOf(cv1Var4.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        ad8.a(a77Var.k.action.photo, X1, false);
                        cv1Var4.getUserConfig().v(X1);
                        cv1Var4.getUserConfig().u(true);
                        z = false;
                        e31.b0(cv1Var4).V(Collections.singletonList(X1), hl.T2(xd6.M0(2131754204, null)), hl.O2(xd6.M0(2131754205, null), -1, 0, new io1(ft1Var, (byte) 6), null), null).j();
                        a77Var.q = z;
                        break;
                    }
                }
                z = false;
                a77Var.q = z;
            case 6:
                mu1 mu1Var = (mu1) this.b;
                fc2 fc2Var = (fc2) this.d;
                TLRPC.Document document = (TLRPC.Document) this.c;
                cv1 cv1Var5 = mu1Var.a;
                if (cv1Var5.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || g11.b) && cv1Var5.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        cv1Var5.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        a77 messageObject = fc2Var == null ? null : fc2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.O3();
                            tL_message.id = messageObject.e1();
                            tL_message.realId = messageObject.L1();
                            tL_message.dialog_id = a77.B0(messageObject.k);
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
                            i = ((e) cv1Var5).currentAccount;
                            arrayList5.add(new a77(i, tL_message, false, true));
                            MediaController.i0(cv1Var5.getParentActivity(), cv1Var5.getAccountInstance(), arrayList5, new zt1(mu1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((mu1) this.b).l((fc2) this.d, (TLRPC.User) this.c);
                break;
            case 8:
                ((mu1) this.b).j((fc2) this.d, (TLRPC.Chat) this.c, 0, false);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                int i6 = ChatActivityEnterView.X7;
                if (!chatActivityEnterView.N2 && (wx1Var = chatActivityEnterView.F0) != null && (text = wx1Var.getText()) != null) {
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
                        hl.e3(new pv1(chatActivityEnterView, b2), 420L);
                        break;
                    }
                }
                break;
            case 10:
                mx1 mx1Var = (mx1) this.b;
                ppa ppaVar = (ppa) this.d;
                tba tbaVar = (tba) this.c;
                ppaVar.getViewTreeObserver().removeOnDrawListener(mx1Var);
                tbaVar.a.setHideAvatar(true);
                break;
            case 11:
                orc orcVar = (orc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.d;
                hy1 hy1Var = (hy1) this.c;
                RectF rectF = new RectF();
                rectF.set(orcVar.O1);
                if (!rectF.isEmpty()) {
                    orcVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (hy1Var.getLeft() != round || hy1Var.getTop() != round2 || hy1Var.getWidth() != round3 || hy1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hy1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        hy1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 12:
                zy1 zy1Var = (zy1) this.b;
                Uri uri = (Uri) this.d;
                File file = (File) this.c;
                try {
                    InputStream openInputStream = zy1Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            uq6 uq6Var = new uq6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(uq6Var);
                            hl.d3(new qn1(zy1Var, arrayList6, file, (byte) 13));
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
                ((zy1) this.b).K((File) this.c, (ArrayList) this.d);
                break;
            case 14:
                s12 s12Var = (s12) this.b;
                pn pnVar = (pn) this.d;
                ix0 ix0Var = (ix0) this.c;
                s12Var.A0 = null;
                s12Var.m4 = null;
                pnVar.e();
                s12Var.B0 = (byte) 0;
                if (ix0Var != null) {
                    ix0Var.w();
                }
                if (s12Var.K) {
                    s12Var.c.setLayerType(0, null);
                }
                if (s12Var.W) {
                    WindowManager.LayoutParams attributes = s12Var.getWindow().getAttributes();
                    attributes.flags &= -1025;
                    s12Var.getWindow().setAttributes(attributes);
                }
                lq7.e().k(100, 512);
                break;
            case 15:
                final s12 s12Var2 = (s12) this.b;
                k12 k12Var = (k12) this.d;
                final vq0 vq0Var = (vq0) this.c;
                final boolean z4 = s12Var2.w2.getCurrentItemTop() <= k12Var.getButtonsHideOffset();
                float alpha = s12Var2.U2.getAlpha();
                float f = z4 ? 1.0f : 0.0f;
                pta ptaVar = new pta(new yl4(0.0f));
                ptaVar.b(new i02(s12Var2, alpha, f, z4));
                ptaVar.a(new dt3() { // from class: j02
                    @Override // dt3
                    public final void a(pta ptaVar2, boolean z5, float f2, float f3) {
                        s12 s12Var3 = s12.this;
                        s12Var3.v2.v(1.0f);
                        s12Var3.w2.v(1.0f);
                        s12Var3.v2.m(s12Var3.i4);
                        s12Var3.w2.m(s12Var3.i4);
                        s12Var3.X0.g();
                        s12Var3.b.invalidate();
                        s12Var3.U2.setTag(z4 ? 1 : null);
                        vq0Var.run();
                    }
                });
                qta qtaVar = new qta(500.0f);
                ptaVar.m = qtaVar;
                qtaVar.a(1.0f);
                ptaVar.m.b(1000.0f);
                ptaVar.h();
                s12Var2.q3 = ptaVar;
                break;
            case 16:
                String str7 = (String) this.b;
                String[] strArr = (String[]) this.d;
                ggc ggcVar = (ggc) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    v16 a = v16.a(str7, hl.M(26.0f), false);
                    if (a == null) {
                        a = v16.a(xd6.M0(2131753992, null), hl.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hl.d3(new jc7((Object) ggcVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 17:
                n92 n92Var = (n92) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    n92Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    n92Var.getMessagesStorage().x1(n92Var.y0.invitesCount, n92Var.w0);
                    n92Var.t0(false, false);
                    break;
                }
                break;
            case 18:
                ua2 ua2Var = (ua2) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                ua2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b3 = 19;
                if (lowerCase.length() == 0) {
                    hl.d3(new qn1(ua2Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = xd6.D0().S0(lowerCase, true, false);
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
                        String S02 = xd6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str10 = strArr2[i9];
                                if (lowerCase2.startsWith(str10) || jl9.s(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || jl9.s(str3, str10, S02)))) {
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
                                        arrayList9.add(hl.s0(chat2.title, null, str10));
                                    } else {
                                        arrayList9.add(hl.s0(b00.i("@", str9), null, "@" + str10));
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
                    hl.d3(new qn1(ua2Var, arrayList8, arrayList9, (byte) 19));
                    break;
                }
                break;
            case 19:
                ((ua2) this.b).E((ArrayList) this.d, (ArrayList) this.c);
                break;
            case 20:
                jb2 jb2Var = (jb2) this.b;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.c;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                if (jb2Var.A.removeAll(arrayList12)) {
                    for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                        jb2Var.d((ub9) arrayList12.get(i12));
                    }
                    jb2Var.G();
                }
                jb2Var.K.removeAll(arrayList11);
                break;
            case 21:
                jb2 jb2Var2 = (jb2) this.b;
                View view = (View) this.d;
                ub9 ub9Var = (ub9) this.c;
                view.setVisibility(0);
                if (jb2Var2.A.remove(ub9Var)) {
                    jb2Var2.d(ub9Var);
                    jb2Var2.G();
                }
                jb2Var2.K.remove(view);
                break;
            case 22:
                we2 we2Var = (we2) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                wrb wrbVar = (wrb) this.c;
                HashMap hashMap = we2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String s = zc4.s(null, wallPaper.document);
                    if (!hashMap.containsKey(s)) {
                        hashMap.put(s, wrbVar);
                        zc4.H(wrbVar.F).Y(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    wrbVar.f = true;
                    break;
                }
                break;
            case 23:
                lg2 lg2Var = (lg2) this.b;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = (ArrayList) this.c;
                ik6 ik6Var5 = lg2Var.L;
                ik6 ik6Var6 = lg2Var.M;
                int i13 = lg2Var.e1;
                ik6 ik6Var7 = lg2Var.K;
                int i14 = lg2Var.O;
                ArrayList arrayList15 = lg2Var.F;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) arrayList13.get(i16);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i16);
                    if (tL_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        ik6Var = ik6Var6;
                    } else {
                        if (i14 == i4) {
                            i2 = i4;
                            ik6Var2 = ik6Var6;
                            lg2Var.getMessagesController().S3(lg2Var.N, tL_channels_channelParticipants);
                        } else {
                            ik6Var2 = ik6Var6;
                            i2 = i4;
                        }
                        lg2Var.getMessagesController().j4(tL_channels_channelParticipants.users, z3);
                        lg2Var.getMessagesController().c4(tL_channels_channelParticipants.chats, z3);
                        long e = lg2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r9 = z3;
                            while (true) {
                                if (r9 < tL_channels_channelParticipants.participants.size()) {
                                    if (a77.B1(tL_channels_channelParticipants.participants.get(r9).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r9);
                                    } else {
                                        r9++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            lg2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = lg2Var.H;
                                ik6Var3 = ik6Var2;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = lg2Var.G;
                                ik6Var3 = ik6Var5;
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
                                        ik6Var3.k(a77.B1(channelParticipant.peer), channelParticipant);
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
                                                long B1 = a77.B1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                ik6Var4 = ik6Var2;
                                                if (ik6Var4.f(B1) != null || ik6Var5.f(B1) != null || (i13 == i2 && B1 > 0 && jfc.z(lg2Var.getMessagesController().X1(Long.valueOf(B1))))) {
                                                    arrayList15.remove(i17);
                                                    ik6Var7.l(B1);
                                                    i17--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                ik6Var4 = ik6Var2;
                                            }
                                            i17++;
                                            ik6Var2 = ik6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    ik6Var = ik6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = lg2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = lg2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new rf2(lg2Var, lg2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new ta((byte) 26));
                                        } catch (Exception e2) {
                                            ed4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            ik6Var7.b();
                        }
                        ik6Var3 = ik6Var7;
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
                            e = j;
                        }
                    }
                    i16++;
                    ik6Var6 = ik6Var;
                    arrayList13 = arrayList2;
                    arrayList14 = arrayList3;
                    i4 = 1;
                    z3 = false;
                }
                if (i14 != 2 || lg2Var.k1 <= 0) {
                    hg2 hg2Var = lg2Var.a;
                    lg2Var.B0(hg2Var != null ? hg2Var.d.d1 : 0);
                    lg2Var.Q = false;
                    lg2Var.R = true;
                    kpa kpaVar = lg2Var.f;
                    if (kpaVar != null) {
                        kpaVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                lg2Var.E0();
                hg2 hg2Var2 = lg2Var.a;
                if (hg2Var2 != null) {
                    fu fuVar = lg2Var.c;
                    fuVar.X1 = lg2Var.B1;
                    fuVar.Y1 = false;
                    hg2Var2.f();
                    u6b u6bVar = lg2Var.b;
                    if (u6bVar != null && lg2Var.a.d.d1 == 0 && lg2Var.R) {
                        u6bVar.e(false, true);
                    }
                }
                lg2Var.resumeDelayedFragmentAnimation();
                break;
            case 24:
                ng2 ng2Var = (ng2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.c;
                z31.a(ng2Var.a).b();
                ng2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    e31.b0(S).Q(R.raw.contact_check, 36, xd6.a0(null, null, 2131752757, jfc.r(ng2Var.T1))).j();
                    break;
                }
                break;
            case 25:
                SpannableString spannableString = (SpannableString) this.b;
                wn4 wn4Var = (wn4) this.d;
                ff2 ff2Var = (ff2) this.c;
                wk2.a(spannableString, 0, spannableString.length(), (o46) wn4Var.b);
                ff2Var.run();
                break;
            case 26:
                SpannableString spannableString2 = (SpannableString) this.b;
                wn4 wn4Var2 = (wn4) this.d;
                jp2 jp2Var = (jp2) this.c;
                wk2.a(spannableString2, 0, spannableString2.length(), (o46) wn4Var2.b);
                jp2Var.a(spannableString2);
                break;
            case 27:
                egc.X(((d07) this.d).l, new ma2((wz6) this.b, (et2) this.c, b));
                break;
            case 28:
                ((ggc) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            default:
                wv2 wv2Var = (wv2) this.b;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = (ArrayList) this.c;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (wv2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        wv2Var.f0.add(tL_contact);
                        wv2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) wv2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        wv2Var.f0.remove(tL_contact2);
                        wv2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    wv2Var.N();
                    Utilities.h.c(new kv2(wv2Var, new ArrayList(wv2Var.f0), false ? 1 : 0));
                }
                wv2Var.F(wv2.q(wv2Var.Z), false, false, false, false, true, false);
                wv2Var.d(!arrayList16.isEmpty());
                wv2Var.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }

    public /* synthetic */ qn1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
