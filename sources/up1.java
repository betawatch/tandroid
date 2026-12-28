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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ up1(w7f w7fVar, ezc ezcVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.b = w7fVar;
        this.d = ezcVar;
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
        uy1 uy1Var;
        Editable text;
        boolean z2;
        zfb zfbVar;
        bl2 bl2Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        xo6 xo6Var;
        xo6 xo6Var2;
        int i2;
        ArrayList arrayList4;
        xo6 xo6Var3;
        int size;
        int i3;
        tub tubVar;
        xo6 xo6Var4;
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
                ((yv1) this.b).F9((TLRPC.TL_error) this.c, (cxd) this.d);
                break;
            case 1:
                yv1 yv1Var = (yv1) this.b;
                xl7 xl7Var = (xl7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                yv1Var.f = xl7Var.j0(yv1Var.h.user_id);
                countDownLatch.countDown();
                break;
            case 2:
                du1 du1Var = (du1) this.b;
                TLObject tLObject = (TLObject) this.c;
                xa7 xa7Var = (xa7) this.d;
                eu1 eu1Var = du1Var.c;
                if (tLObject instanceof vgd) {
                    vgd vgdVar = (vgd) tLObject;
                    ku1 ku1Var = eu1Var.a;
                    yv1 yv1Var2 = ku1Var.U;
                    ku1Var.U.getMessagesController().q4(vgdVar.users, false);
                    qzc b22 = yv1Var2.getMessagesController().b2(Long.valueOf(yv1Var2.getUserConfig().n));
                    if ((vgdVar.photo instanceof TLRPC.TL_photo) && b22 != null) {
                        ci8.a(xa7Var.k.action.photo, b22, false);
                        yv1Var2.getUserConfig().v(b22);
                        yv1Var2.getUserConfig().u(true);
                        z = false;
                        u41.b0(yv1Var2).V(Collections.singletonList(b22), nm.X2(ki6.M0(2131754172, null)), nm.S2(ki6.M0(2131754173, null), -1, 0, new ep1(du1Var, (byte) 9), null), null).j();
                        xa7Var.q = z;
                        break;
                    }
                }
                z = false;
                xa7Var.q = z;
            case 3:
                kv1 kv1Var = (kv1) this.b;
                od2 od2Var = (od2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                yv1 yv1Var3 = kv1Var.a;
                if (yv1Var3.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || y21.b) && yv1Var3.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        yv1Var3.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        xa7 messageObject = od2Var == null ? null : od2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.b4();
                            tL_message.id = messageObject.j1();
                            tL_message.realId = messageObject.Q1();
                            tL_message.dialog_id = xa7.E0(messageObject.k);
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
                            i = ((e) yv1Var3).currentAccount;
                            arrayList5.add(new xa7(i, tL_message, false, true));
                            MediaController.d0(yv1Var3.getParentActivity(), yv1Var3.getAccountInstance(), arrayList5, new zu1(kv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 4:
                ((kv1) this.b).h((od2) this.c, (qzc) this.d);
                break;
            case 5:
                ((kv1) this.b).g((od2) this.c, (tub) this.d, 0, false);
                break;
            case 6:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && (uy1Var = chatActivityEnterView.I0) != null && (text = uy1Var.getText()) != null) {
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
                        nm.i3(new lw1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 7:
                ly1 ly1Var = (ly1) this.b;
                xta xtaVar = (xta) this.c;
                cga cgaVar = (cga) this.d;
                xtaVar.getViewTreeObserver().removeOnDrawListener(ly1Var);
                cgaVar.a.setHideAvatar(true);
                break;
            case 8:
                nkf nkfVar = (nkf) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                fz1 fz1Var = (fz1) this.d;
                RectF rectF = new RectF();
                rectF.set(nkfVar.T1);
                if (!rectF.isEmpty()) {
                    nkfVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (fz1Var.getLeft() != round || fz1Var.getTop() != round2 || fz1Var.getWidth() != round3 || fz1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fz1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        fz1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 9:
                xz1 xz1Var = (xz1) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = xz1Var.getContext().getContentResolver().openInputStream(uri);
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
                            nm.h3(new up1(xz1Var, arrayList6, file, (byte) 10));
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
                ((xz1) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 11:
                v22 v22Var = (v22) this.b;
                cp cpVar = (cp) this.c;
                v22 v22Var2 = (v22) this.d;
                v22Var.y = null;
                v22Var.U3 = null;
                cpVar.e();
                v22Var.H = (byte) 0;
                if (v22Var2 != null) {
                    v22Var2.a();
                }
                yv7.e().k(yv7.m1, 512);
                break;
            case 12:
                String str6 = (String) this.b;
                String[] strArr = (String[]) this.c;
                w7f w7fVar = (w7f) this.d;
                if (TextUtils.equals(str6, strArr[0])) {
                    o66 a = o66.a(str6, nm.M(26.0f), false);
                    if (a == null) {
                        a = o66.a(ki6.M0(2131753960, null), nm.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nm.h3(new eg7((Object) w7fVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    break;
                }
                break;
            case 13:
                l92 l92Var = (l92) this.b;
                zfb[] zfbVarArr = (zfb[]) this.c;
                View view = (View) this.d;
                if (l92Var.c == zfbVarArr[0]) {
                    if (!ecf.c() || (bl2Var = (zfbVar = zfbVarArr[0]).f) == null || (!DictationAsr.S((xp3) bl2Var.b) && !DictationAsr.N((xp3) zfbVar.f.b))) {
                        m92.e(view);
                        break;
                    } else if (!l92Var.e) {
                        l92Var.e = true;
                        zfbVarArr[0].t(0L, 0L, new w37(l92Var, zfbVarArr, view, false, (byte) 25));
                        break;
                    }
                }
                break;
            case 14:
                ab2 ab2Var = (ab2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    ab2Var.C0.invitesCount = ((tbd) tLObject2).count;
                    ab2Var.getMessagesStorage().B1(ab2Var.C0.invitesCount, ab2Var.A0);
                    ab2Var.C0(false, false);
                    break;
                }
                break;
            case 15:
                t42 t42Var = (t42) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                t42Var.getClass();
                String lowerCase = str7.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    nm.h3(new up1(t42Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = ki6.D0().S0(lowerCase, true, false);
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
                        tub tubVar2 = (tub) arrayList7.get(i8);
                        String lowerCase2 = tubVar2.title.toLowerCase();
                        String S02 = ki6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str8 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str9 = strArr2[i9];
                                if (lowerCase2.startsWith(str9) || g59.s(str3, str9, lowerCase2) || (S02 != null && (S02.startsWith(str9) || g59.s(str3, str9, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str10 = tubVar2.username;
                                    if (str10 == null || !str10.startsWith(str9)) {
                                        ArrayList<g1d> arrayList10 = tubVar2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i10 = 0;
                                            while (i10 < tubVar2.usernames.size()) {
                                                g1d g1dVar = tubVar2.usernames.get(i10);
                                                str = str3;
                                                if (g1dVar.active && g1dVar.username.startsWith(str9)) {
                                                    str8 = g1dVar.username;
                                                } else {
                                                    i10++;
                                                    str3 = str;
                                                }
                                            }
                                        }
                                        str = str3;
                                    } else {
                                        str8 = tubVar2.username;
                                        arrayList = arrayList7;
                                        str = str3;
                                    }
                                    c = 2;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList9.add(nm.s0(tubVar2.title, null, str9));
                                    } else {
                                        arrayList9.add(nm.s0(h50.i("@", str8), null, "@" + str9));
                                    }
                                    arrayList8.add(tubVar2);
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
                    nm.h3(new up1(t42Var, arrayList8, arrayList9, (byte) 16));
                    break;
                }
                break;
            case 16:
                ((t42) this.b).F((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 17:
                qc2 qc2Var = (qc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (qc2Var.A.remove(arrayList12.get(i12))) {
                        qc2Var.d((kg9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    qc2Var.G();
                }
                qc2Var.K.removeAll(arrayList11);
                break;
            case 18:
                qc2 qc2Var2 = (qc2) this.b;
                View view2 = (View) this.c;
                kg9 kg9Var = (kg9) this.d;
                view2.setVisibility(0);
                if (qc2Var2.A.remove(kg9Var)) {
                    qc2Var2.d(kg9Var);
                    qc2Var2.G();
                }
                qc2Var2.K.remove(view2);
                break;
            case 19:
                fg2 fg2Var = (fg2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                zie zieVar = (zie) this.d;
                HashMap hashMap = fg2Var.s;
                if (tLObject3 instanceof w1d) {
                    s1d s1dVar = (s1d) tLObject3;
                    String t = og4.t(null, s1dVar.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, zieVar);
                        og4.I(zieVar.I).a0(s1dVar.document, s1dVar, 1, 1);
                        break;
                    }
                } else {
                    zieVar.f = true;
                    break;
                }
                break;
            case 20:
                uh2 uh2Var = (uh2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                xo6 xo6Var5 = uh2Var.O;
                xo6 xo6Var6 = uh2Var.P;
                int i13 = uh2Var.h1;
                xo6 xo6Var7 = uh2Var.N;
                int i14 = uh2Var.R;
                ArrayList arrayList15 = uh2Var.I;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    zqd zqdVar = (zqd) arrayList13.get(i16);
                    m6d m6dVar = (m6d) arrayList14.get(i16);
                    if (zqdVar == null || m6dVar == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        xo6Var = xo6Var7;
                    } else {
                        if (i14 == i5) {
                            i2 = i5;
                            xo6Var2 = xo6Var7;
                            uh2Var.getMessagesController().Z3(uh2Var.Q, m6dVar);
                        } else {
                            xo6Var2 = xo6Var7;
                            i2 = i5;
                        }
                        uh2Var.getMessagesController().q4(m6dVar.users, z3);
                        uh2Var.getMessagesController().j4(m6dVar.chats, z3);
                        long e = uh2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r11 = z3;
                            while (true) {
                                if (r11 < m6dVar.participants.size()) {
                                    if (xa7.G1(m6dVar.participants.get(r11).peer) == e) {
                                        m6dVar.participants.remove((int) r11);
                                    } else {
                                        r11++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            uh2Var.n1--;
                            nub nubVar = zqdVar.filter;
                            if (nubVar instanceof qub) {
                                arrayList4 = uh2Var.K;
                                xo6Var3 = xo6Var6;
                            } else if (nubVar instanceof pub) {
                                arrayList4 = uh2Var.J;
                                xo6Var3 = xo6Var5;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(m6dVar.participants);
                            size = m6dVar.participants.size();
                            arrayList2 = arrayList13;
                            i3 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i3 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i3);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        xo6Var3.k(xa7.G1(channelParticipant.peer), channelParticipant);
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
                                                long G1 = xa7.G1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (xo6Var6.f(G1) == null && xo6Var5.f(G1) == null && !(i13 == i2 && G1 > 0 && n6f.z(uh2Var.getMessagesController().b2(Long.valueOf(G1))))) {
                                                    xo6Var4 = xo6Var2;
                                                } else {
                                                    arrayList15.remove(i17);
                                                    xo6Var4 = xo6Var2;
                                                    xo6Var4.l(G1);
                                                    i17--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                xo6Var4 = xo6Var2;
                                            }
                                            i17++;
                                            xo6Var2 = xo6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    xo6Var = xo6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (tubVar = uh2Var.n) != null && tubVar.megagroup) {
                                        vub vubVar = uh2Var.r;
                                        if ((vubVar instanceof wub) && vubVar.participants_count <= 200) {
                                            Collections.sort(arrayList4, new ah2(uh2Var, uh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new ua((byte) 26));
                                        } catch (Exception e2) {
                                            tg4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            xo6Var2.b();
                        }
                        arrayList4 = arrayList15;
                        xo6Var3 = xo6Var2;
                        arrayList4.clear();
                        arrayList4.addAll(m6dVar.participants);
                        size = m6dVar.participants.size();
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
                    xo6Var7 = xo6Var;
                    arrayList13 = arrayList2;
                    i4 = 2;
                    i5 = 1;
                    z3 = false;
                }
                if (i14 != i4 || uh2Var.n1 <= 0) {
                    qh2 qh2Var = uh2Var.a;
                    uh2Var.K0(qh2Var != null ? qh2Var.d.g1 : 0);
                    uh2Var.T = false;
                    uh2Var.U = true;
                    tta ttaVar = uh2Var.f;
                    if (ttaVar != null) {
                        ttaVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                uh2Var.N0();
                qh2 qh2Var2 = uh2Var.a;
                if (qh2Var2 != null) {
                    ov ovVar = uh2Var.c;
                    ovVar.a2 = uh2Var.E1;
                    ovVar.b2 = false;
                    qh2Var2.f();
                    zab zabVar = uh2Var.b;
                    if (zabVar != null && uh2Var.a.d.g1 == 0 && uh2Var.U) {
                        zabVar.e(false, true);
                    }
                }
                uh2Var.resumeDelayedFragmentAnimation();
                break;
            case 21:
                wh2 wh2Var = (wh2) this.b;
                cof.V0(wh2Var.getContext(), wh2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (vh2) this.d, wh2Var.getResourcesProvider());
                break;
            case 22:
                yh2 yh2Var = (yh2) this.b;
                pxb pxbVar = (pxb) this.c;
                vrb vrbVar = (vrb) this.d;
                p51.a(yh2Var.a).b();
                yh2Var.dismiss();
                pxbVar.recipients = vrbVar;
                e T = LaunchActivity.T();
                if (T != null) {
                    u41.b0(T).Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131752727, n6f.r(yh2Var.S1))).j();
                    break;
                }
                break;
            case 23:
                SpannableString spannableString = (SpannableString) this.b;
                dy3 dy3Var = (dy3) this.c;
                og2 og2Var = (og2) this.d;
                fm2.a(spannableString, 0, spannableString.length(), (e96) dy3Var.b);
                og2Var.run();
                break;
            case 24:
                SpannableString spannableString2 = (SpannableString) this.b;
                dy3 dy3Var2 = (dy3) this.c;
                vq2 vq2Var = (vq2) this.d;
                fm2.a(spannableString2, 0, spannableString2.length(), (e96) dy3Var2.b);
                vq2Var.a(spannableString2);
                break;
            case 25:
                t7f.c0(((d47) this.c).l, new zb2((bl2) this.b, (tu2) this.d, b2));
                break;
            case 26:
                ((w7f) this.b).a((ezc) this.d, (TLRPC.TL_error) this.c);
                break;
            case 27:
                hx2 hx2Var = (hx2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    rxb rxbVar = (rxb) arrayList16.get(i18);
                    if (hx2Var.j0.get(Long.valueOf(rxbVar.user_id)) == null) {
                        hx2Var.i0.add(rxbVar);
                        hx2Var.j0.put(Long.valueOf(rxbVar.user_id), rxbVar);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    rxb rxbVar2 = (rxb) hx2Var.j0.get(l);
                    if (rxbVar2 != null) {
                        hx2Var.i0.remove(rxbVar2);
                        hx2Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    hx2Var.N();
                    Utilities.h.b(new ww2(hx2Var, new ArrayList(hx2Var.i0), false ? 1 : 0));
                }
                hx2Var.F(hx2.q(hx2Var.c0), false, false, false, false, true, false);
                hx2Var.d(!arrayList16.isEmpty());
                hx2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            case 28:
                hx2 hx2Var2 = (hx2) this.b;
                ezc ezcVar = (ezc) this.c;
                qzc qzcVar = (qzc) this.d;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < ezcVar.users.size()) {
                    qzc qzcVar2 = ezcVar.users.get(i20);
                    boolean z6 = z5;
                    if (qzcVar2.contact) {
                        ex2 ex2Var = (ex2) hx2Var2.d0.get(qzcVar2.phone);
                        z6 = z5;
                        if (ex2Var != null) {
                            String a2 = ex2.a(ex2Var.i, ex2Var.j);
                            String a3 = ex2.a(qzcVar.first_name, qzcVar.last_name);
                            z6 = z5;
                            if (ex2Var.m == null) {
                                ex2Var.m = qzcVar;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) hx2Var2.f0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        hx2Var2.f0.put(a3, arrayList18);
                                        hx2Var2.g0.add(a3);
                                    }
                                    arrayList18.add(ex2Var);
                                    ArrayList arrayList19 = (ArrayList) hx2Var2.f0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof ex2) {
                                                    ex2 ex2Var2 = (ex2) obj;
                                                    if (ex2Var2.a == ex2Var.a) {
                                                        if (arrayList19.remove(ex2Var2) && arrayList19.isEmpty()) {
                                                            hx2Var2.f0.remove(a2);
                                                            hx2Var2.g0.remove(a2);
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
                    if (qzcVar2.contact && hx2Var2.j0.get(Long.valueOf(qzcVar2.id)) == null) {
                        rxb rxbVar3 = new rxb();
                        rxbVar3.user_id = qzcVar2.id;
                        hx2Var2.i0.add(rxbVar3);
                        hx2Var2.j0.put(Long.valueOf(rxbVar3.user_id), rxbVar3);
                    }
                    i20++;
                    z5 = z6;
                }
                hx2Var2.d(true);
                if (z5) {
                    hx2Var2.E(hx2Var2.f0, hx2Var2.g0, hx2Var2.h0, false);
                }
                hx2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                hx2 hx2Var3 = (hx2) this.b;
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
                        y0d y0dVar = new y0d();
                        txb txbVar = (txb) obj2;
                        if (txbVar != null) {
                            n0d n0dVar = txbVar.status;
                            if (n0dVar instanceof v0d) {
                                n0dVar.expires = n0dVar.by_me ? -1000 : -100;
                            } else if (n0dVar instanceof r0d) {
                                n0dVar.expires = n0dVar.by_me ? -1001 : -101;
                            } else if (n0dVar instanceof p0d) {
                                n0dVar.expires = n0dVar.by_me ? -1002 : -102;
                            }
                            qzc b23 = hx2Var3.getMessagesController().b2(Long.valueOf(txbVar.user_id));
                            if (b23 != null) {
                                b23.status = txbVar.status;
                            }
                            y0dVar.status = txbVar.status;
                            arrayList20.add(y0dVar);
                        }
                    }
                    hx2Var3.getMessagesStorage().r2(arrayList20, true);
                }
                yv7 notificationCenter = hx2Var3.getNotificationCenter();
                int i23 = gj7.A5;
                notificationCenter.k(2, 4);
                break;
        }
    }

    public /* synthetic */ up1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
