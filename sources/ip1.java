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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ip1(String str, String[] strArr, nbf nbfVar) {
        this.a = (byte) 13;
        this.d = str;
        this.b = strArr;
        this.c = nbfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x038e, code lost:
    
        if (faf.z(r1.getMessagesController().b2(java.lang.Long.valueOf(r8))) != false) goto L131;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x033b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43, types: [int] */
    /* JADX WARN: Type inference failed for: r10v47 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        vy1 vy1Var;
        Editable text;
        boolean z2;
        uhb uhbVar;
        cl2 cl2Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        int i4;
        sp6 sp6Var;
        ArrayList arrayList4;
        int size;
        int i5;
        bxb bxbVar;
        int i6;
        byte b = 28;
        String str2 = "";
        String str3 = " ";
        byte b2 = 26;
        String str4 = null;
        int i7 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                h16 h16Var = (h16) this.c;
                String str5 = (String) this.d;
                h16Var.v();
                qt7 qt7Var = new qt7(yv1Var, yv1Var.getParentActivity());
                qt7Var.D0(str5, false);
                qt7Var.show();
                break;
            case 1:
                ((yv1) this.b).F9((TLRPC.TL_error) this.c, (xzd) this.d);
                break;
            case 2:
                yv1 yv1Var2 = (yv1) this.b;
                cn7 cn7Var = (cn7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                yv1Var2.f = cn7Var.k0(yv1Var2.h.user_id);
                countDownLatch.countDown();
                break;
            case 3:
                eu1 eu1Var = (eu1) this.b;
                TLObject tLObject = (TLObject) this.c;
                dc7 dc7Var = (dc7) this.d;
                fu1 fu1Var = eu1Var.c;
                if (tLObject instanceof pjd) {
                    pjd pjdVar = (pjd) tLObject;
                    lu1 lu1Var = fu1Var.a;
                    yv1 yv1Var3 = lu1Var.U;
                    lu1Var.U.getMessagesController().o4(pjdVar.users, false);
                    k2d b22 = yv1Var3.getMessagesController().b2(Long.valueOf(yv1Var3.getUserConfig().n));
                    if ((pjdVar.photo instanceof TLRPC.TL_photo) && b22 != null) {
                        uj8.a(dc7Var.k.action.photo, b22, false);
                        yv1Var3.getUserConfig().v(b22);
                        yv1Var3.getUserConfig().u(true);
                        z = false;
                        v41.b0(yv1Var3).V(Collections.singletonList(b22), nm.X2(fj6.M0(2131754172, null)), nm.S2(fj6.M0(2131754173, null), -1, 0, new jp1(eu1Var, (byte) 9), null), null).j();
                        dc7Var.q = z;
                        break;
                    }
                }
                z = false;
                dc7Var.q = z;
            case 4:
                kv1 kv1Var = (kv1) this.b;
                pd2 pd2Var = (pd2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                yv1 yv1Var4 = kv1Var.a;
                if (yv1Var4.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || z21.b) && yv1Var4.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        yv1Var4.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        dc7 messageObject = pd2Var == null ? null : pd2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.c4();
                            tL_message.id = messageObject.j1();
                            tL_message.realId = messageObject.Q1();
                            tL_message.dialog_id = dc7.E0(messageObject.k);
                            TLRPC.Message message = messageObject.k;
                            tL_message.peer_id = message.peer_id;
                            tL_message.from_id = message.from_id;
                            tL_message.date = message.date;
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = document;
                            int i8 = tL_message.flags;
                            tL_message.flags = i8 | 512;
                            if (tL_message.from_id != null) {
                                tL_message.flags = i8 | 768;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            i = ((e) yv1Var4).currentAccount;
                            arrayList5.add(new dc7(i, tL_message, false, true));
                            MediaController.d0(yv1Var4.getParentActivity(), yv1Var4.getAccountInstance(), arrayList5, new av1(kv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 5:
                ((kv1) this.b).h((pd2) this.c, (k2d) this.d);
                break;
            case 6:
                ((kv1) this.b).g((pd2) this.c, (bxb) this.d, 0, false);
                break;
            case 7:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && (vy1Var = chatActivityEnterView.I0) != null && (text = vy1Var.getText()) != null) {
                    int length = text.length();
                    if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                        str2 = " ";
                    }
                    String concat = str2.concat(str6);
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
            case 8:
                my1 my1Var = (my1) this.b;
                rva rvaVar = (rva) this.c;
                vha vhaVar = (vha) this.d;
                rvaVar.getViewTreeObserver().removeOnDrawListener(my1Var);
                vhaVar.a.setHideAvatar(true);
                break;
            case 9:
                iof iofVar = (iof) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                gz1 gz1Var = (gz1) this.d;
                RectF rectF = new RectF();
                rectF.set(iofVar.T1);
                if (!rectF.isEmpty()) {
                    iofVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (gz1Var.getLeft() != round || gz1Var.getTop() != round2 || gz1Var.getWidth() != round3 || gz1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gz1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        gz1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 10:
                yz1 yz1Var = (yz1) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = yz1Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            bw6 bw6Var = new bw6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(bw6Var);
                            nm.h3(new ip1((Object) yz1Var, (Object) arrayList6, (Object) file, (byte) 11));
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
            case 11:
                ((yz1) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 12:
                w22 w22Var = (w22) this.b;
                cp cpVar = (cp) this.c;
                w22 w22Var2 = (w22) this.d;
                w22Var.y = null;
                w22Var.U3 = null;
                cpVar.e();
                w22Var.H = (byte) 0;
                if (w22Var2 != null) {
                    w22Var2.a();
                }
                ex7.e().k(ex7.m1, 512);
                break;
            case 13:
                String str7 = (String) this.d;
                String[] strArr = (String[]) this.b;
                nbf nbfVar = (nbf) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    r66 a = r66.a(str7, nm.M(26.0f), false);
                    if (a == null) {
                        a = r66.a(fj6.M0(2131753960, null), nm.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nm.h3(new lh7((Object) nbfVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    break;
                }
                break;
            case 14:
                m92 m92Var = (m92) this.b;
                uhb[] uhbVarArr = (uhb[]) this.c;
                View view = (View) this.d;
                if (m92Var.c == uhbVarArr[0]) {
                    if (!bgf.f() || (cl2Var = (uhbVar = uhbVarArr[0]).f) == null || (!DictationAsr.S((yp3) cl2Var.b) && !DictationAsr.N((yp3) uhbVar.f.b))) {
                        n92.g(view);
                        break;
                    } else if (!m92Var.e) {
                        m92Var.e = true;
                        uhb uhbVar2 = uhbVarArr[0];
                        uhbVar2.y(bgf.o(uhbVar2), false);
                        uhbVarArr[0].z(0L, 0L, new d57(m92Var, uhbVarArr, view, false, (byte) 25));
                        break;
                    }
                }
                break;
            case 15:
                bb2 bb2Var = (bb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    bb2Var.C0.invitesCount = ((ned) tLObject2).count;
                    bb2Var.getMessagesStorage().C1(bb2Var.C0.invitesCount, bb2Var.A0);
                    bb2Var.C0(false, false);
                    break;
                }
                break;
            case 16:
                u42 u42Var = (u42) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                u42Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b3 = 17;
                if (lowerCase.length() == 0) {
                    nm.h3(new ip1(u42Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = fj6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i9 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i9];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    int i10 = 0;
                    while (i10 < arrayList7.size()) {
                        bxb bxbVar2 = (bxb) arrayList7.get(i10);
                        String lowerCase2 = bxbVar2.title.toLowerCase();
                        String S02 = fj6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i11 = 0;
                        while (true) {
                            if (i11 < i9) {
                                String str10 = strArr2[i11];
                                if (lowerCase2.startsWith(str10) || y69.s(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || y69.s(str3, str10, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str11 = bxbVar2.username;
                                    if (str11 == null || !str11.startsWith(str10)) {
                                        ArrayList<a4d> arrayList10 = bxbVar2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i12 = 0;
                                            while (i12 < bxbVar2.usernames.size()) {
                                                a4d a4dVar = bxbVar2.usernames.get(i12);
                                                str = str3;
                                                if (a4dVar.active && a4dVar.username.startsWith(str10)) {
                                                    str9 = a4dVar.username;
                                                } else {
                                                    i12++;
                                                    str3 = str;
                                                }
                                            }
                                        }
                                        str = str3;
                                    } else {
                                        str9 = bxbVar2.username;
                                        arrayList = arrayList7;
                                        str = str3;
                                    }
                                    c = 2;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList9.add(nm.s0(bxbVar2.title, null, str10));
                                    } else {
                                        arrayList9.add(nm.s0(h50.i("@", str9), null, "@" + str10));
                                    }
                                    arrayList8.add(bxbVar2);
                                } else {
                                    i11++;
                                    arrayList7 = arrayList;
                                    str3 = str;
                                }
                            } else {
                                arrayList = arrayList7;
                                str = str3;
                            }
                        }
                        i10++;
                        arrayList7 = arrayList;
                        str3 = str;
                        str4 = null;
                    }
                    nm.h3(new ip1((Object) u42Var, (Object) arrayList8, (Object) arrayList9, (byte) 17));
                    break;
                }
                break;
            case 17:
                ((u42) this.b).F((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 18:
                rc2 rc2Var = (rc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                    ((View) arrayList11.get(i13)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i14 = 0; i14 < arrayList12.size(); i14++) {
                    if (rc2Var.A.remove(arrayList12.get(i14))) {
                        rc2Var.d((ci9) arrayList12.get(i14));
                        z4 = true;
                    }
                }
                if (z4) {
                    rc2Var.G();
                }
                rc2Var.K.removeAll(arrayList11);
                break;
            case 19:
                rc2 rc2Var2 = (rc2) this.b;
                View view2 = (View) this.c;
                ci9 ci9Var = (ci9) this.d;
                view2.setVisibility(0);
                if (rc2Var2.A.remove(ci9Var)) {
                    rc2Var2.d(ci9Var);
                    rc2Var2.G();
                }
                rc2Var2.K.remove(view2);
                break;
            case 20:
                gg2 gg2Var = (gg2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                xle xleVar = (xle) this.d;
                HashMap hashMap = gg2Var.s;
                if (tLObject3 instanceof q4d) {
                    m4d m4dVar = (m4d) tLObject3;
                    String t = pg4.t(null, m4dVar.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, xleVar);
                        pg4.I(xleVar.I).a0(m4dVar.document, m4dVar, 1, 1);
                        break;
                    }
                } else {
                    xleVar.f = true;
                    break;
                }
                break;
            case 21:
                vh2 vh2Var = (vh2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                sp6 sp6Var2 = vh2Var.O;
                sp6 sp6Var3 = vh2Var.P;
                int i15 = vh2Var.h1;
                sp6 sp6Var4 = vh2Var.N;
                int i16 = vh2Var.R;
                ArrayList arrayList15 = vh2Var.I;
                int i17 = 0;
                int i18 = 0;
                while (i18 < arrayList13.size()) {
                    utd utdVar = (utd) arrayList13.get(i18);
                    g9d g9dVar = (g9d) arrayList14.get(i18);
                    if (utdVar == null || g9dVar == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        i2 = i15;
                    } else {
                        if (i16 == i7) {
                            i4 = i7;
                            i3 = i15;
                            vh2Var.getMessagesController().X3(vh2Var.Q, g9dVar);
                        } else {
                            i3 = i15;
                            i4 = i7;
                        }
                        vh2Var.getMessagesController().o4(g9dVar.users, z3);
                        vh2Var.getMessagesController().h4(g9dVar.chats, z3);
                        long e = vh2Var.getUserConfig().e();
                        if (i3 != 0) {
                            ?? r10 = z3;
                            while (true) {
                                if (r10 < g9dVar.participants.size()) {
                                    if (dc7.G1(g9dVar.participants.get(r10).peer) == e) {
                                        g9dVar.participants.remove((int) r10);
                                    } else {
                                        r10++;
                                    }
                                }
                            }
                        }
                        if (i16 == 2) {
                            vh2Var.n1--;
                            vwb vwbVar = utdVar.filter;
                            if (vwbVar instanceof ywb) {
                                arrayList4 = vh2Var.K;
                                sp6Var = sp6Var3;
                            } else if (vwbVar instanceof xwb) {
                                arrayList4 = vh2Var.J;
                                sp6Var = sp6Var2;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(g9dVar.participants);
                            size = g9dVar.participants.size();
                            arrayList2 = arrayList13;
                            i5 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i5 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i5);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        sp6Var.k(dc7.G1(channelParticipant.peer), channelParticipant);
                                    }
                                    i5++;
                                    arrayList14 = arrayList3;
                                    e = j;
                                } else {
                                    int size2 = arrayList4.size() + i17;
                                    if (i16 == 2) {
                                        int size3 = arrayList15.size();
                                        int i19 = 0;
                                        while (i19 < size3) {
                                            TLObject tLObject4 = (TLObject) arrayList15.get(i19);
                                            if (tLObject4 instanceof TLRPC.ChannelParticipant) {
                                                long G1 = dc7.G1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (sp6Var3.f(G1) == null && sp6Var2.f(G1) == null) {
                                                    i6 = i3;
                                                    if (i6 == i4) {
                                                        if (G1 > 0) {
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    i6 = i3;
                                                }
                                                arrayList15.remove(i19);
                                                sp6Var4.l(G1);
                                                i19--;
                                                size3--;
                                            } else {
                                                arrayList15.remove(i19);
                                                i19--;
                                                size3--;
                                                i6 = i3;
                                            }
                                            i19++;
                                            i3 = i6;
                                            i4 = 1;
                                        }
                                    }
                                    i2 = i3;
                                    if ((i16 == 0 || i16 == 3 || i16 == 2) && (bxbVar = vh2Var.n) != null && bxbVar.megagroup) {
                                        dxb dxbVar = vh2Var.r;
                                        if ((dxbVar instanceof exb) && dxbVar.participants_count <= 200) {
                                            Collections.sort(arrayList4, new bh2(vh2Var, vh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i17 = size2;
                                        }
                                    }
                                    if (i16 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new ua((byte) 26));
                                        } catch (Exception e2) {
                                            ug4.g(e2, true);
                                        }
                                    }
                                    i17 = size2;
                                }
                            }
                        } else {
                            sp6Var4.b();
                        }
                        sp6Var = sp6Var4;
                        arrayList4 = arrayList15;
                        arrayList4.clear();
                        arrayList4.addAll(g9dVar.participants);
                        size = g9dVar.participants.size();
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
                    i18++;
                    i15 = i2;
                    arrayList13 = arrayList2;
                    arrayList14 = arrayList3;
                    i7 = 1;
                    z3 = false;
                }
                if (i16 != 2 || vh2Var.n1 <= 0) {
                    rh2 rh2Var = vh2Var.a;
                    vh2Var.K0(rh2Var != null ? rh2Var.d.g1 : 0);
                    vh2Var.T = false;
                    vh2Var.U = true;
                    nva nvaVar = vh2Var.f;
                    if (nvaVar != null) {
                        nvaVar.setVisibility((i16 != 0 || i17 > 5) ? 0 : 8);
                    }
                }
                vh2Var.N0();
                rh2 rh2Var2 = vh2Var.a;
                if (rh2Var2 != null) {
                    ov ovVar = vh2Var.c;
                    ovVar.a2 = vh2Var.E1;
                    ovVar.b2 = false;
                    rh2Var2.f();
                    scb scbVar = vh2Var.b;
                    if (scbVar != null && vh2Var.a.d.g1 == 0 && vh2Var.U) {
                        scbVar.e(false, true);
                    }
                }
                vh2Var.resumeDelayedFragmentAnimation();
                break;
            case 22:
                xh2 xh2Var = (xh2) this.b;
                wrf.V0(xh2Var.getContext(), xh2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (wh2) this.d, xh2Var.getResourcesProvider());
                break;
            case 23:
                zh2 zh2Var = (zh2) this.b;
                xzb xzbVar = (xzb) this.c;
                dub dubVar = (dub) this.d;
                q51.a(zh2Var.a).b();
                zh2Var.dismiss();
                xzbVar.recipients = dubVar;
                e T = LaunchActivity.T();
                if (T != null) {
                    v41.b0(T).Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131752727, faf.r(zh2Var.S1))).j();
                    break;
                }
                break;
            case 24:
                SpannableString spannableString = (SpannableString) this.b;
                ey3 ey3Var = (ey3) this.c;
                pg2 pg2Var = (pg2) this.d;
                gm2.a(spannableString, 0, spannableString.length(), (i96) ey3Var.b);
                pg2Var.run();
                break;
            case 25:
                SpannableString spannableString2 = (SpannableString) this.b;
                ey3 ey3Var2 = (ey3) this.c;
                wq2 wq2Var = (wq2) this.d;
                gm2.a(spannableString2, 0, spannableString2.length(), (i96) ey3Var2.b);
                wq2Var.a(spannableString2);
                break;
            case 26:
                lbf.c0(((l57) this.c).l, new ac2((cl2) this.b, (uu2) this.d, b2));
                break;
            case 27:
                ((nbf) this.b).a((y1d) this.c, (TLRPC.TL_error) this.d);
                break;
            case 28:
                jx2 jx2Var = (jx2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i20 = 0; i20 < arrayList16.size(); i20++) {
                    zzb zzbVar = (zzb) arrayList16.get(i20);
                    if (jx2Var.j0.get(Long.valueOf(zzbVar.user_id)) == null) {
                        jx2Var.i0.add(zzbVar);
                        jx2Var.j0.put(Long.valueOf(zzbVar.user_id), zzbVar);
                    }
                }
                for (int i21 = 0; i21 < arrayList17.size(); i21++) {
                    Long l = (Long) arrayList17.get(i21);
                    zzb zzbVar2 = (zzb) jx2Var.j0.get(l);
                    if (zzbVar2 != null) {
                        jx2Var.i0.remove(zzbVar2);
                        jx2Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    jx2Var.N();
                    Utilities.h.b(new xw2(jx2Var, new ArrayList(jx2Var.i0), false ? 1 : 0));
                }
                jx2Var.F(jx2.q(jx2Var.c0), false, false, false, false, true, false);
                jx2Var.d(!arrayList16.isEmpty());
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                jx2 jx2Var2 = (jx2) this.b;
                y1d y1dVar = (y1d) this.c;
                k2d k2dVar = (k2d) this.d;
                int i22 = 0;
                boolean z5 = false;
                while (i22 < y1dVar.users.size()) {
                    k2d k2dVar2 = y1dVar.users.get(i22);
                    boolean z6 = z5;
                    if (k2dVar2.contact) {
                        gx2 gx2Var = (gx2) jx2Var2.d0.get(k2dVar2.phone);
                        z6 = z5;
                        if (gx2Var != null) {
                            String a2 = gx2.a(gx2Var.i, gx2Var.j);
                            String a3 = gx2.a(k2dVar.first_name, k2dVar.last_name);
                            z6 = z5;
                            if (gx2Var.m == null) {
                                gx2Var.m = k2dVar;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) jx2Var2.f0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        jx2Var2.f0.put(a3, arrayList18);
                                        jx2Var2.g0.add(a3);
                                    }
                                    arrayList18.add(gx2Var);
                                    ArrayList arrayList19 = (ArrayList) jx2Var2.f0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i23 = 0;
                                        while (true) {
                                            if (i23 < size4) {
                                                Object obj = arrayList19.get(i23);
                                                i23++;
                                                if (obj instanceof gx2) {
                                                    gx2 gx2Var2 = (gx2) obj;
                                                    if (gx2Var2.a == gx2Var.a) {
                                                        if (arrayList19.remove(gx2Var2) && arrayList19.isEmpty()) {
                                                            jx2Var2.f0.remove(a2);
                                                            jx2Var2.g0.remove(a2);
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
                    if (k2dVar2.contact && jx2Var2.j0.get(Long.valueOf(k2dVar2.id)) == null) {
                        zzb zzbVar3 = new zzb();
                        zzbVar3.user_id = k2dVar2.id;
                        jx2Var2.i0.add(zzbVar3);
                        jx2Var2.j0.put(Long.valueOf(zzbVar3.user_id), zzbVar3);
                    }
                    i22++;
                    z5 = z6;
                }
                jx2Var2.d(true);
                if (z5) {
                    jx2Var2.E(jx2Var2.f0, jx2Var2.g0, jx2Var2.h0, false);
                }
                jx2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }

    public /* synthetic */ ip1(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    public /* synthetic */ ip1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
