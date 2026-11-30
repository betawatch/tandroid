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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qn1(m92 m92Var, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 17;
        this.b = m92Var;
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
        ej6 ej6Var;
        ej6 ej6Var2;
        int i2;
        ej6 ej6Var3;
        ArrayList arrayList4;
        int size;
        int i3;
        TLRPC.Chat chat;
        ej6 ej6Var4;
        String str2 = "";
        String str3 = " ";
        byte b = 26;
        byte b2 = 25;
        String str4 = null;
        int i4 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((cv1) this.b).m9((TLObject) this.d, (TLRPC.User) this.c);
                break;
            case 1:
                cv1 cv1Var = (cv1) this.b;
                ww9 ww9Var = (ww9) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                ww9Var.dismiss();
                cv1Var.presentFragment(ProfileActivity.P2(user.id));
                break;
            case 2:
                cv1 cv1Var2 = (cv1) this.b;
                gv5 gv5Var = (gv5) this.d;
                String str5 = (String) this.c;
                gv5Var.v();
                cn7 cn7Var = new cn7(cv1Var2, cv1Var2.getParentActivity());
                cn7Var.I0(str5, false);
                cn7Var.show();
                break;
            case 3:
                ((cv1) this.b).u9((TLRPC.TL_error) this.d, (TLRPC.TL_messages_editMessage) this.c);
                break;
            case 4:
                cv1 cv1Var3 = (cv1) this.b;
                rg7 rg7Var = (rg7) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                cv1Var3.f = rg7Var.i0(cv1Var3.h.user_id);
                countDownLatch.countDown();
                break;
            case 5:
                ft1 ft1Var = (ft1) this.b;
                TLObject tLObject = (TLObject) this.d;
                y57 y57Var = (y57) this.c;
                gt1 gt1Var = ft1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    lt1 lt1Var = gt1Var.a;
                    cv1 cv1Var4 = lt1Var.R;
                    lt1Var.R.getMessagesController().j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = cv1Var4.getMessagesController().X1(Long.valueOf(cv1Var4.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        tb8.a(y57Var.k.action.photo, X1, false);
                        cv1Var4.getUserConfig().v(X1);
                        cv1Var4.getUserConfig().u(true);
                        z = false;
                        e31.b0(cv1Var4).V(Collections.singletonList(X1), gl.T2(sc6.M0(2131754204, null)), gl.O2(sc6.M0(2131754205, null), -1, 0, new io1(ft1Var, (byte) 6), null), null).j();
                        y57Var.q = z;
                        break;
                    }
                }
                z = false;
                y57Var.q = z;
            case 6:
                mu1 mu1Var = (mu1) this.b;
                ec2 ec2Var = (ec2) this.d;
                TLRPC.Document document = (TLRPC.Document) this.c;
                cv1 cv1Var5 = mu1Var.a;
                if (cv1Var5.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || g11.b) && cv1Var5.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        cv1Var5.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        y57 messageObject = ec2Var == null ? null : ec2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.O3();
                            tL_message.id = messageObject.e1();
                            tL_message.realId = messageObject.L1();
                            tL_message.dialog_id = y57.B0(messageObject.k);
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
                            arrayList5.add(new y57(i, tL_message, false, true));
                            MediaController.j0(cv1Var5.getParentActivity(), cv1Var5.getAccountInstance(), arrayList5, new zt1(mu1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((mu1) this.b).k((ec2) this.d, (TLRPC.User) this.c);
                break;
            case 8:
                ((mu1) this.b).j((ec2) this.d, (TLRPC.Chat) this.c, 0, false);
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
                        gl.e3(new pv1(chatActivityEnterView, b2), 420L);
                        break;
                    }
                }
                break;
            case 10:
                mx1 mx1Var = (mx1) this.b;
                ioa ioaVar = (ioa) this.d;
                naa naaVar = (naa) this.c;
                ioaVar.getViewTreeObserver().removeOnDrawListener(mx1Var);
                naaVar.a.setHideAvatar(true);
                break;
            case 11:
                eqc eqcVar = (eqc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.d;
                hy1 hy1Var = (hy1) this.c;
                RectF rectF = new RectF();
                rectF.set(eqcVar.O1);
                if (!rectF.isEmpty()) {
                    eqcVar.getLocationInWindow(new int[2]);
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
                            rp6 rp6Var = new rp6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(rp6Var);
                            gl.d3(new qn1(zy1Var, arrayList6, file, (byte) 13));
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
                on onVar = (on) this.d;
                ix0 ix0Var = (ix0) this.c;
                s12Var.A0 = null;
                s12Var.m4 = null;
                onVar.e();
                s12Var.B0 = (byte) 0;
                if (ix0Var != null) {
                    ix0Var.x();
                }
                if (s12Var.K) {
                    s12Var.c.setLayerType(0, null);
                }
                if (s12Var.W) {
                    WindowManager.LayoutParams attributes = s12Var.getWindow().getAttributes();
                    attributes.flags &= -1025;
                    s12Var.getWindow().setAttributes(attributes);
                }
                ep7.e().k(100, 512);
                break;
            case 15:
                final s12 s12Var2 = (s12) this.b;
                k12 k12Var = (k12) this.d;
                final vq0 vq0Var = (vq0) this.c;
                final boolean z4 = s12Var2.w2.getCurrentItemTop() <= k12Var.getButtonsHideOffset();
                float alpha = s12Var2.U2.getAlpha();
                float f = z4 ? 1.0f : 0.0f;
                hsa hsaVar = new hsa(new tl4(0.0f));
                hsaVar.b(new i02(s12Var2, alpha, f, z4));
                hsaVar.a(new zs3() { // from class: j02
                    @Override // zs3
                    public final void a(hsa hsaVar2, boolean z5, float f2, float f3) {
                        s12 s12Var3 = s12.this;
                        s12Var3.v2.w(1.0f);
                        s12Var3.w2.w(1.0f);
                        s12Var3.v2.m(s12Var3.i4);
                        s12Var3.w2.m(s12Var3.i4);
                        s12Var3.X0.g();
                        s12Var3.b.invalidate();
                        s12Var3.U2.setTag(z4 ? 1 : null);
                        vq0Var.run();
                    }
                });
                isa isaVar = new isa(500.0f);
                hsaVar.m = isaVar;
                isaVar.a(1.0f);
                hsaVar.m.b(1000.0f);
                hsaVar.h();
                s12Var2.q3 = hsaVar;
                break;
            case 16:
                String str7 = (String) this.b;
                String[] strArr = (String[]) this.d;
                zec zecVar = (zec) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    s06 a = s06.a(str7, gl.M(26.0f), false);
                    if (a == null) {
                        a = s06.a(sc6.M0(2131753992, null), gl.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    gl.d3(new hb7((Object) zecVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 17:
                m92 m92Var = (m92) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    m92Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    m92Var.getMessagesStorage().x1(m92Var.y0.invitesCount, m92Var.w0);
                    m92Var.s0(false, false);
                    break;
                }
                break;
            case 18:
                ta2 ta2Var = (ta2) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                ta2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b3 = 19;
                if (lowerCase.length() == 0) {
                    gl.d3(new qn1(ta2Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = sc6.D0().S0(lowerCase, true, false);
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
                        String S02 = sc6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str10 = strArr2[i9];
                                if (lowerCase2.startsWith(str10) || ck9.t(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || ck9.t(str3, str10, S02)))) {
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
                                        arrayList9.add(gl.s0(b00.i("@", str9), null, "@" + str10));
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
                    gl.d3(new qn1(ta2Var, arrayList8, arrayList9, (byte) 19));
                    break;
                }
                break;
            case 19:
                ((ta2) this.b).E((ArrayList) this.d, (ArrayList) this.c);
                break;
            case 20:
                ib2 ib2Var = (ib2) this.b;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.c;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                if (ib2Var.A.removeAll(arrayList12)) {
                    for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                        ib2Var.d((na9) arrayList12.get(i12));
                    }
                    ib2Var.G();
                }
                ib2Var.K.removeAll(arrayList11);
                break;
            case 21:
                ib2 ib2Var2 = (ib2) this.b;
                View view = (View) this.d;
                na9 na9Var = (na9) this.c;
                view.setVisibility(0);
                if (ib2Var2.A.remove(na9Var)) {
                    ib2Var2.d(na9Var);
                    ib2Var2.G();
                }
                ib2Var2.K.remove(view);
                break;
            case 22:
                ve2 ve2Var = (ve2) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                oqb oqbVar = (oqb) this.c;
                HashMap hashMap = ve2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String s = tc4.s(null, wallPaper.document);
                    if (!hashMap.containsKey(s)) {
                        hashMap.put(s, oqbVar);
                        tc4.H(oqbVar.F).Y(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    oqbVar.f = true;
                    break;
                }
                break;
            case 23:
                kg2 kg2Var = (kg2) this.b;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = (ArrayList) this.c;
                ej6 ej6Var5 = kg2Var.L;
                ej6 ej6Var6 = kg2Var.M;
                int i13 = kg2Var.e1;
                ej6 ej6Var7 = kg2Var.K;
                int i14 = kg2Var.O;
                ArrayList arrayList15 = kg2Var.F;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) arrayList13.get(i16);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i16);
                    if (tL_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        ej6Var = ej6Var6;
                    } else {
                        if (i14 == i4) {
                            i2 = i4;
                            ej6Var2 = ej6Var6;
                            kg2Var.getMessagesController().S3(kg2Var.N, tL_channels_channelParticipants);
                        } else {
                            ej6Var2 = ej6Var6;
                            i2 = i4;
                        }
                        kg2Var.getMessagesController().j4(tL_channels_channelParticipants.users, z3);
                        kg2Var.getMessagesController().c4(tL_channels_channelParticipants.chats, z3);
                        long e = kg2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r9 = z3;
                            while (true) {
                                if (r9 < tL_channels_channelParticipants.participants.size()) {
                                    if (y57.B1(tL_channels_channelParticipants.participants.get(r9).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r9);
                                    } else {
                                        r9++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            kg2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = kg2Var.H;
                                ej6Var3 = ej6Var2;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = kg2Var.G;
                                ej6Var3 = ej6Var5;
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
                                        ej6Var3.k(y57.B1(channelParticipant.peer), channelParticipant);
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
                                                long B1 = y57.B1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                ej6Var4 = ej6Var2;
                                                if (ej6Var4.f(B1) != null || ej6Var5.f(B1) != null || (i13 == i2 && B1 > 0 && cec.z(kg2Var.getMessagesController().X1(Long.valueOf(B1))))) {
                                                    arrayList15.remove(i17);
                                                    ej6Var7.l(B1);
                                                    i17--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                ej6Var4 = ej6Var2;
                                            }
                                            i17++;
                                            ej6Var2 = ej6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    ej6Var = ej6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = kg2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = kg2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new qf2(kg2Var, kg2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new sa((byte) 26));
                                        } catch (Exception e2) {
                                            yc4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            ej6Var7.b();
                        }
                        ej6Var3 = ej6Var7;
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
                    ej6Var6 = ej6Var;
                    arrayList13 = arrayList2;
                    arrayList14 = arrayList3;
                    i4 = 1;
                    z3 = false;
                }
                if (i14 != 2 || kg2Var.k1 <= 0) {
                    gg2 gg2Var = kg2Var.a;
                    kg2Var.B0(gg2Var != null ? gg2Var.d.d1 : 0);
                    kg2Var.Q = false;
                    kg2Var.R = true;
                    doa doaVar = kg2Var.f;
                    if (doaVar != null) {
                        doaVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                kg2Var.E0();
                gg2 gg2Var2 = kg2Var.a;
                if (gg2Var2 != null) {
                    fu fuVar = kg2Var.c;
                    fuVar.X1 = kg2Var.B1;
                    fuVar.Y1 = false;
                    gg2Var2.f();
                    o5b o5bVar = kg2Var.b;
                    if (o5bVar != null && kg2Var.a.d.d1 == 0 && kg2Var.R) {
                        o5bVar.e(false, true);
                    }
                }
                kg2Var.resumeDelayedFragmentAnimation();
                break;
            case 24:
                mg2 mg2Var = (mg2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.c;
                z31.a(mg2Var.a).b();
                mg2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    e31.b0(S).Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131752757, cec.r(mg2Var.T1))).j();
                    break;
                }
                break;
            case 25:
                SpannableString spannableString = (SpannableString) this.b;
                rn4 rn4Var = (rn4) this.d;
                ef2 ef2Var = (ef2) this.c;
                vk2.a(spannableString, 0, spannableString.length(), (l36) rn4Var.b);
                ef2Var.run();
                break;
            case 26:
                SpannableString spannableString2 = (SpannableString) this.b;
                rn4 rn4Var2 = (rn4) this.d;
                ip2 ip2Var = (ip2) this.c;
                vk2.a(spannableString2, 0, spannableString2.length(), (l36) rn4Var2.b);
                ip2Var.a(spannableString2);
                break;
            case 27:
                xec.X(((cz6) this.d).l, new la2((vy6) this.b, (dt2) this.c, b));
                break;
            case 28:
                ((zec) this.b).a((TLRPC.Updates) this.d, (TLRPC.TL_error) this.c);
                break;
            default:
                uv2 uv2Var = (uv2) this.b;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = (ArrayList) this.c;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (uv2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        uv2Var.f0.add(tL_contact);
                        uv2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) uv2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        uv2Var.f0.remove(tL_contact2);
                        uv2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    uv2Var.N();
                    Utilities.h.c(new iv2(uv2Var, new ArrayList(uv2Var.f0), false ? 1 : 0));
                }
                uv2Var.F(uv2.q(uv2Var.Z), false, false, false, false, true, false);
                uv2Var.d(!arrayList16.isEmpty());
                uv2Var.getNotificationCenter().k(25, new Object[0]);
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
