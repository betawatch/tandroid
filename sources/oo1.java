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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oo1(ja2 ja2Var, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 17;
        this.b = ja2Var;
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
        ty1 ty1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        zj6 zj6Var;
        zj6 zj6Var2;
        int i2;
        zj6 zj6Var3;
        ArrayList arrayList4;
        int size;
        int i3;
        TLRPC.Chat chat;
        zj6 zj6Var4;
        String str2 = "";
        String str3 = " ";
        byte b = 25;
        String str4 = null;
        int i4 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((zv1) this.b).n9((TLObject) this.d, (TLRPC.User) this.c);
                break;
            case 1:
                zv1 zv1Var = (zv1) this.b;
                ex9 ex9Var = (ex9) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                ex9Var.dismiss();
                zv1Var.presentFragment(ProfileActivity.S2(user.id));
                break;
            case 2:
                zv1 zv1Var2 = (zv1) this.b;
                bw5 bw5Var = (bw5) this.d;
                String str5 = (String) this.c;
                bw5Var.u();
                xn7 xn7Var = new xn7(zv1Var2, zv1Var2.getParentActivity());
                xn7Var.I0(str5, false);
                xn7Var.show();
                break;
            case 3:
                ((zv1) this.b).v9((TLRPC.TL_error) this.d, (TLRPC.TL_messages_editMessage) this.c);
                break;
            case 4:
                zv1 zv1Var3 = (zv1) this.b;
                nh7 nh7Var = (nh7) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                zv1Var3.f = nh7Var.i0(zv1Var3.h.user_id);
                countDownLatch.countDown();
                break;
            case 5:
                cu1 cu1Var = (cu1) this.b;
                TLObject tLObject = (TLObject) this.d;
                s67 s67Var = (s67) this.c;
                du1 du1Var = cu1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    iu1 iu1Var = du1Var.a;
                    zv1 zv1Var4 = iu1Var.R;
                    iu1Var.R.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User Y1 = zv1Var4.getMessagesController().Y1(Long.valueOf(zv1Var4.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && Y1 != null) {
                        cc8.a(s67Var.k.action.photo, Y1, false);
                        zv1Var4.getUserConfig().v(Y1);
                        zv1Var4.getUserConfig().u(true);
                        z = false;
                        d41.b0(zv1Var4).V(Collections.singletonList(Y1), hm.S2(nd6.M0(2131754180, null)), hm.N2(nd6.M0(2131754181, null), -1, 0, new zo1(cu1Var, (byte) 8), null), null).j();
                        s67Var.q = z;
                        break;
                    }
                }
                z = false;
                s67Var.q = z;
            case 6:
                jv1 jv1Var = (jv1) this.b;
                bd2 bd2Var = (bd2) this.d;
                TLRPC.Document document = (TLRPC.Document) this.c;
                zv1 zv1Var5 = jv1Var.a;
                if (zv1Var5.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || f21.b) && zv1Var5.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        zv1Var5.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        s67 messageObject = bd2Var == null ? null : bd2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.O3();
                            tL_message.id = messageObject.e1();
                            tL_message.realId = messageObject.L1();
                            tL_message.dialog_id = s67.B0(messageObject.k);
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
                            i = ((e) zv1Var5).currentAccount;
                            arrayList5.add(new s67(i, tL_message, false, true));
                            MediaController.i0(zv1Var5.getParentActivity(), zv1Var5.getAccountInstance(), arrayList5, new wu1(jv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((jv1) this.b).l((bd2) this.d, (TLRPC.User) this.c);
                break;
            case 8:
                ((jv1) this.b).j((bd2) this.d, (TLRPC.Chat) this.c, 0, false);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                int i6 = ChatActivityEnterView.f8;
                if (!chatActivityEnterView.N2 && (ty1Var = chatActivityEnterView.F0) != null && (text = ty1Var.getText()) != null) {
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
                        chatActivityEnterView.q1();
                        hm.d3(new ow1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 10:
                ky1 ky1Var = (ky1) this.b;
                qoa qoaVar = (qoa) this.d;
                taa taaVar = (taa) this.c;
                qoaVar.getViewTreeObserver().removeOnDrawListener(ky1Var);
                taaVar.a.setHideAvatar(true);
                break;
            case 11:
                oqc oqcVar = (oqc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.d;
                ez1 ez1Var = (ez1) this.c;
                RectF rectF = new RectF();
                rectF.set(oqcVar.O1);
                if (!rectF.isEmpty()) {
                    oqcVar.getLocationInWindow(new int[2]);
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
            case 12:
                wz1 wz1Var = (wz1) this.b;
                Uri uri = (Uri) this.d;
                File file = (File) this.c;
                try {
                    InputStream openInputStream = wz1Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            lq6 lq6Var = new lq6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(lq6Var);
                            hm.c3(new oo1(wz1Var, arrayList6, file, (byte) 13));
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
                ((wz1) this.b).K((File) this.c, (ArrayList) this.d);
                break;
            case 14:
                o22 o22Var = (o22) this.b;
                qo qoVar = (qo) this.d;
                hy0 hy0Var = (hy0) this.c;
                o22Var.A0 = null;
                o22Var.m4 = null;
                qoVar.e();
                o22Var.B0 = (byte) 0;
                if (hy0Var != null) {
                    hy0Var.w();
                }
                if (o22Var.K) {
                    o22Var.c.setLayerType(0, null);
                }
                if (o22Var.W) {
                    WindowManager.LayoutParams attributes = o22Var.getWindow().getAttributes();
                    attributes.flags &= -1025;
                    o22Var.getWindow().setAttributes(attributes);
                }
                op7.e().k(100, 512);
                break;
            case 15:
                final o22 o22Var2 = (o22) this.b;
                g22 g22Var = (g22) this.d;
                final vr0 vr0Var = (vr0) this.c;
                final boolean z4 = o22Var2.w2.getCurrentItemTop() <= g22Var.getButtonsHideOffset();
                float alpha = o22Var2.U2.getAlpha();
                float f = z4 ? 1.0f : 0.0f;
                qsa qsaVar = new qsa(new bm4(0.0f));
                qsaVar.b(new e12(o22Var2, alpha, f, z4));
                qsaVar.a(new yt3() { // from class: f12
                    @Override // yt3
                    public final void a(qsa qsaVar2, boolean z5, float f2, float f3) {
                        o22 o22Var3 = o22.this;
                        o22Var3.v2.v(1.0f);
                        o22Var3.w2.v(1.0f);
                        o22Var3.v2.m(o22Var3.i4);
                        o22Var3.w2.m(o22Var3.i4);
                        o22Var3.X0.g();
                        o22Var3.b.invalidate();
                        o22Var3.U2.setTag(z4 ? 1 : null);
                        vr0Var.run();
                    }
                });
                rsa rsaVar = new rsa(500.0f);
                qsaVar.m = rsaVar;
                rsaVar.a(1.0f);
                qsaVar.m.b(1000.0f);
                qsaVar.h();
                o22Var2.q3 = qsaVar;
                break;
            case 16:
                String str7 = (String) this.b;
                String[] strArr = (String[]) this.d;
                kfc kfcVar = (kfc) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    n16 a = n16.a(str7, hm.L(26.0f), false);
                    if (a == null) {
                        a = n16.a(nd6.M0(2131753968, null), hm.L(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hm.c3(new ec7((Object) kfcVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 17:
                ja2 ja2Var = (ja2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    ja2Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    ja2Var.getMessagesStorage().x1(ja2Var.y0.invitesCount, ja2Var.w0);
                    ja2Var.u0(false, false);
                    break;
                }
                break;
            case 18:
                qb2 qb2Var = (qb2) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                qb2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b2 = 19;
                if (lowerCase.length() == 0) {
                    hm.c3(new oo1(qb2Var, new ArrayList(), new ArrayList(), b2));
                    break;
                } else {
                    String S0 = nd6.D0().S0(lowerCase, true, false);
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
                        String S02 = nd6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str10 = strArr2[i9];
                                if (lowerCase2.startsWith(str10) || mk9.t(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || mk9.t(str3, str10, S02)))) {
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
                                        arrayList9.add(hm.r0(chat2.title, null, str10));
                                    } else {
                                        arrayList9.add(hm.r0(b10.i("@", str9), null, "@" + str10));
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
                    hm.c3(new oo1(qb2Var, arrayList8, arrayList9, (byte) 19));
                    break;
                }
                break;
            case 19:
                ((qb2) this.b).E((ArrayList) this.d, (ArrayList) this.c);
                break;
            case 20:
                fc2 fc2Var = (fc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.c;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                if (fc2Var.A.removeAll(arrayList12)) {
                    for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                        fc2Var.d((xa9) arrayList12.get(i12));
                    }
                    fc2Var.G();
                }
                fc2Var.K.removeAll(arrayList11);
                break;
            case 21:
                fc2 fc2Var2 = (fc2) this.b;
                View view = (View) this.d;
                xa9 xa9Var = (xa9) this.c;
                view.setVisibility(0);
                if (fc2Var2.A.remove(xa9Var)) {
                    fc2Var2.d(xa9Var);
                    fc2Var2.G();
                }
                fc2Var2.K.remove(view);
                break;
            case 22:
                sf2 sf2Var = (sf2) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                arb arbVar = (arb) this.c;
                HashMap hashMap = sf2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String r = ad4.r(null, wallPaper.document);
                    if (!hashMap.containsKey(r)) {
                        hashMap.put(r, arbVar);
                        ad4.G(arbVar.F).X(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    arbVar.f = true;
                    break;
                }
                break;
            case 23:
                hh2 hh2Var = (hh2) this.b;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = (ArrayList) this.c;
                zj6 zj6Var5 = hh2Var.L;
                zj6 zj6Var6 = hh2Var.M;
                int i13 = hh2Var.e1;
                zj6 zj6Var7 = hh2Var.K;
                int i14 = hh2Var.O;
                ArrayList arrayList15 = hh2Var.F;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) arrayList13.get(i16);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i16);
                    if (tL_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        zj6Var = zj6Var6;
                    } else {
                        if (i14 == i4) {
                            i2 = i4;
                            zj6Var2 = zj6Var6;
                            hh2Var.getMessagesController().T3(hh2Var.N, tL_channels_channelParticipants);
                        } else {
                            zj6Var2 = zj6Var6;
                            i2 = i4;
                        }
                        hh2Var.getMessagesController().k4(tL_channels_channelParticipants.users, z3);
                        hh2Var.getMessagesController().d4(tL_channels_channelParticipants.chats, z3);
                        long e = hh2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r9 = z3;
                            while (true) {
                                if (r9 < tL_channels_channelParticipants.participants.size()) {
                                    if (s67.B1(tL_channels_channelParticipants.participants.get(r9).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r9);
                                    } else {
                                        r9++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            hh2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = hh2Var.H;
                                zj6Var3 = zj6Var2;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = hh2Var.G;
                                zj6Var3 = zj6Var5;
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
                                        zj6Var3.k(s67.B1(channelParticipant.peer), channelParticipant);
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
                                                long B1 = s67.B1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                zj6Var4 = zj6Var2;
                                                if (zj6Var4.f(B1) != null || zj6Var5.f(B1) != null || (i13 == i2 && B1 > 0 && nec.z(hh2Var.getMessagesController().Y1(Long.valueOf(B1))))) {
                                                    arrayList15.remove(i17);
                                                    zj6Var7.l(B1);
                                                    i17--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                zj6Var4 = zj6Var2;
                                            }
                                            i17++;
                                            zj6Var2 = zj6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    zj6Var = zj6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = hh2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = hh2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new ng2(hh2Var, hh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new ta((byte) 26));
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            zj6Var7.b();
                        }
                        zj6Var3 = zj6Var7;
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
                    zj6Var6 = zj6Var;
                    arrayList13 = arrayList2;
                    arrayList14 = arrayList3;
                    i4 = 1;
                    z3 = false;
                }
                if (i14 != 2 || hh2Var.k1 <= 0) {
                    dh2 dh2Var = hh2Var.a;
                    hh2Var.C0(dh2Var != null ? dh2Var.d.d1 : 0);
                    hh2Var.Q = false;
                    hh2Var.R = true;
                    moa moaVar = hh2Var.f;
                    if (moaVar != null) {
                        moaVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                hh2Var.F0();
                dh2 dh2Var2 = hh2Var.a;
                if (dh2Var2 != null) {
                    fv fvVar = hh2Var.c;
                    fvVar.X1 = hh2Var.B1;
                    fvVar.Y1 = false;
                    dh2Var2.f();
                    v5b v5bVar = hh2Var.b;
                    if (v5bVar != null && hh2Var.a.d.d1 == 0 && hh2Var.R) {
                        v5bVar.e(false, true);
                    }
                }
                hh2Var.resumeDelayedFragmentAnimation();
                break;
            case 24:
                jh2 jh2Var = (jh2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.c;
                y41.a(jh2Var.a).b();
                jh2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    d41.b0(S).Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131752733, nec.r(jh2Var.T1))).j();
                    break;
                }
                break;
            case 25:
                SpannableString spannableString = (SpannableString) this.b;
                do4 do4Var = (do4) this.d;
                bg2 bg2Var = (bg2) this.c;
                tl2.a(spannableString, spannableString.length(), (g46) do4Var.b);
                bg2Var.run();
                break;
            case 26:
                SpannableString spannableString2 = (SpannableString) this.b;
                do4 do4Var2 = (do4) this.d;
                fq2 fq2Var = (fq2) this.c;
                tl2.a(spannableString2, spannableString2.length(), (g46) do4Var2.b);
                fq2Var.a(spannableString2);
                break;
            case 27:
                ifc.X(((vz6) this.d).l, new hb2((oz6) this.b, (au2) this.c, (byte) 27));
                break;
            case 28:
                ((kfc) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            default:
                rw2 rw2Var = (rw2) this.b;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = (ArrayList) this.c;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (rw2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        rw2Var.f0.add(tL_contact);
                        rw2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) rw2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        rw2Var.f0.remove(tL_contact2);
                        rw2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    rw2Var.N();
                    Utilities.h.c(new fw2(rw2Var, new ArrayList(rw2Var.f0), false ? 1 : 0));
                }
                rw2Var.F(rw2.q(rw2Var.Z), false, false, false, false, true, false);
                rw2Var.d(!arrayList16.isEmpty());
                rw2Var.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }

    public /* synthetic */ oo1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
