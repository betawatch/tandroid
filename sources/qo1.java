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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qo1(String str, String[] strArr, rjf rjfVar) {
        this.a = (byte) 13;
        this.d = str;
        this.b = strArr;
        this.c = rjfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x038e, code lost:
    
        if (iif.z(r1.getMessagesController().b2(java.lang.Long.valueOf(r8))) != false) goto L131;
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
        ux1 ux1Var;
        Editable text;
        boolean z2;
        qab qabVar;
        oh2 oh2Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        int i4;
        bm6 bm6Var;
        ArrayList arrayList4;
        int size;
        int i5;
        iqb iqbVar;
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
                wu1 wu1Var = (wu1) this.b;
                wx5 wx5Var = (wx5) this.c;
                String str5 = (String) this.d;
                wx5Var.v();
                kp7 kp7Var = new kp7(wu1Var, wu1Var.getParentActivity());
                kp7Var.C0(str5, false);
                kp7Var.show();
                break;
            case 1:
                ((wu1) this.b).F9((jxb) this.c, (y8e) this.d);
                break;
            case 2:
                wu1 wu1Var2 = (wu1) this.b;
                wi7 wi7Var = (wi7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                wu1Var2.f = wi7Var.k0(wu1Var2.h.user_id);
                countDownLatch.countDown();
                break;
            case 3:
                gt1 gt1Var = (gt1) this.b;
                TLObject tLObject = (TLObject) this.c;
                z77 z77Var = (z77) this.d;
                ht1 ht1Var = gt1Var.c;
                if (tLObject instanceof jsd) {
                    jsd jsdVar = (jsd) tLObject;
                    nt1 nt1Var = ht1Var.a;
                    wu1 wu1Var3 = nt1Var.U;
                    nt1Var.U.getMessagesController().o4(jsdVar.users, false);
                    s8d b22 = wu1Var3.getMessagesController().b2(Long.valueOf(wu1Var3.getUserConfig().n));
                    if ((jsdVar.photo instanceof TLRPC.TL_photo) && b22 != null) {
                        ze8.a(z77Var.k.action.photo, b22, false);
                        wu1Var3.getUserConfig().v(b22);
                        wu1Var3.getUserConfig().u(true);
                        z = false;
                        j41.b0(wu1Var3).V(Collections.singletonList(b22), pm.X2(rf6.M0(2131754172, null)), pm.S2(rf6.M0(2131754173, null), -1, 0, new ro1(gt1Var, (byte) 9), null), null).j();
                        z77Var.q = z;
                        break;
                    }
                }
                z = false;
                z77Var.q = z;
            case 4:
                iu1 iu1Var = (iu1) this.b;
                hc2 hc2Var = (hc2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                wu1 wu1Var4 = iu1Var.a;
                if (wu1Var4.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || n21.b) && wu1Var4.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        wu1Var4.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        z77 messageObject = hc2Var == null ? null : hc2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            thc thcVar = new thc();
                            thcVar.out = messageObject.c4();
                            thcVar.id = messageObject.j1();
                            thcVar.realId = messageObject.Q1();
                            thcVar.dialog_id = z77.E0(messageObject.k);
                            fac facVar = messageObject.k;
                            thcVar.peer_id = facVar.peer_id;
                            thcVar.from_id = facVar.from_id;
                            thcVar.date = facVar.date;
                            thcVar.message = "";
                            rfc rfcVar = new rfc();
                            thcVar.media = rfcVar;
                            rfcVar.flags |= 3;
                            rfcVar.document = document;
                            int i8 = thcVar.flags;
                            thcVar.flags = i8 | 512;
                            if (thcVar.from_id != null) {
                                thcVar.flags = i8 | 768;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            i = ((e) wu1Var4).currentAccount;
                            arrayList5.add(new z77(i, thcVar, false, true));
                            MediaController.d0(wu1Var4.getParentActivity(), wu1Var4.getAccountInstance(), arrayList5, new cu1(iu1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 5:
                ((iu1) this.b).h((hc2) this.c, (s8d) this.d);
                break;
            case 6:
                ((iu1) this.b).g((hc2) this.c, (iqb) this.d, 0, false);
                break;
            case 7:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && (ux1Var = chatActivityEnterView.I0) != null && (text = ux1Var.getText()) != null) {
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
                        chatActivityEnterView.v1();
                        pm.i3(new jv1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 8:
                lx1 lx1Var = (lx1) this.b;
                apa apaVar = (apa) this.c;
                oba obaVar = (oba) this.d;
                apaVar.getViewTreeObserver().removeOnDrawListener(lx1Var);
                obaVar.a.setHideAvatar(true);
                break;
            case 9:
                lwf lwfVar = (lwf) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                fy1 fy1Var = (fy1) this.d;
                RectF rectF = new RectF();
                rectF.set(lwfVar.T1);
                if (!rectF.isEmpty()) {
                    lwfVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (fy1Var.getLeft() != round || fy1Var.getTop() != round2 || fy1Var.getWidth() != round3 || fy1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fy1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        fy1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 10:
                ux1 ux1Var2 = (ux1) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = ux1Var2.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            ds6 ds6Var = new ds6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(ds6Var);
                            pm.h3(new qo1((Object) ux1Var2, (Object) arrayList6, (Object) file, (byte) 11));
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
                ((ux1) this.b).O((File) this.d, (ArrayList) this.c);
                break;
            case 12:
                s12 s12Var = (s12) this.b;
                ep epVar = (ep) this.c;
                s12 s12Var2 = (s12) this.d;
                s12Var.y = null;
                s12Var.U3 = null;
                epVar.e();
                s12Var.H = (byte) 0;
                if (s12Var2 != null) {
                    s12Var2.a();
                }
                ws7.e().k(ws7.m1, 512);
                break;
            case 13:
                String str7 = (String) this.d;
                String[] strArr = (String[]) this.b;
                rjf rjfVar = (rjf) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    g36 a = g36.a(str7, pm.M(26.0f), false);
                    if (a == null) {
                        a = g36.a(rf6.M0(2131753960, null), pm.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pm.h3(new kd7((Object) rjfVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    break;
                }
                break;
            case 14:
                f82 f82Var = (f82) this.b;
                qab[] qabVarArr = (qab[]) this.c;
                View view = (View) this.d;
                if (f82Var.c == qabVarArr[0]) {
                    if (!dof.f() || (oh2Var = (qabVar = qabVarArr[0]).f) == null || (!DictationAsr.S((io3) oh2Var.b) && !DictationAsr.N((io3) qabVar.f.b))) {
                        g82.g(view);
                        break;
                    } else if (!f82Var.e) {
                        f82Var.e = true;
                        qab qabVar2 = qabVarArr[0];
                        qabVar2.y(dof.o(qabVar2), false);
                        qabVarArr[0].z(0L, 0L, new f17(f82Var, qabVarArr, view, false, (byte) 27));
                        break;
                    }
                }
                break;
            case 15:
                u92 u92Var = (u92) this.b;
                jxb jxbVar = (jxb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (jxbVar == null) {
                    u92Var.C0.invitesCount = ((umd) tLObject2).count;
                    u92Var.getMessagesStorage().C1(u92Var.C0.invitesCount, u92Var.A0);
                    u92Var.B0(false, false);
                    break;
                }
                break;
            case 16:
                q32 q32Var = (q32) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                q32Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b3 = 17;
                if (lowerCase.length() == 0) {
                    pm.h3(new qo1(q32Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = rf6.D0().S0(lowerCase, true, false);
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
                        iqb iqbVar2 = (iqb) arrayList7.get(i10);
                        String lowerCase2 = iqbVar2.title.toLowerCase();
                        String S02 = rf6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i11 = 0;
                        while (true) {
                            if (i11 < i9) {
                                String str10 = strArr2[i11];
                                if (lowerCase2.startsWith(str10) || dd8.t(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || dd8.t(str3, str10, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str11 = iqbVar2.username;
                                    if (str11 == null || !str11.startsWith(str10)) {
                                        ArrayList<sad> arrayList10 = iqbVar2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i12 = 0;
                                            while (i12 < iqbVar2.usernames.size()) {
                                                sad sadVar = iqbVar2.usernames.get(i12);
                                                str = str3;
                                                if (sadVar.active && sadVar.username.startsWith(str10)) {
                                                    str9 = sadVar.username;
                                                } else {
                                                    i12++;
                                                    str3 = str;
                                                }
                                            }
                                        }
                                        str = str3;
                                    } else {
                                        str9 = iqbVar2.username;
                                        arrayList = arrayList7;
                                        str = str3;
                                    }
                                    c = 2;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList9.add(pm.s0(iqbVar2.title, null, str10));
                                    } else {
                                        arrayList9.add(pm.s0(c50.i("@", str9), null, "@" + str10));
                                    }
                                    arrayList8.add(iqbVar2);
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
                    pm.h3(new qo1((Object) q32Var, (Object) arrayList8, (Object) arrayList9, (byte) 17));
                    break;
                }
                break;
            case 17:
                ((q32) this.b).F((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 18:
                jb2 jb2Var = (jb2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                    ((View) arrayList11.get(i13)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i14 = 0; i14 < arrayList12.size(); i14++) {
                    if (jb2Var.A.remove(arrayList12.get(i14))) {
                        jb2Var.d((rc9) arrayList12.get(i14));
                        z4 = true;
                    }
                }
                if (z4) {
                    jb2Var.G();
                }
                jb2Var.K.removeAll(arrayList11);
                break;
            case 19:
                jb2 jb2Var2 = (jb2) this.b;
                View view2 = (View) this.c;
                rc9 rc9Var = (rc9) this.d;
                view2.setVisibility(0);
                if (jb2Var2.A.remove(rc9Var)) {
                    jb2Var2.d(rc9Var);
                    jb2Var2.G();
                }
                jb2Var2.K.remove(view2);
                break;
            case 20:
                ue2 ue2Var = (ue2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                zue zueVar = (zue) this.d;
                HashMap hashMap = ue2Var.s;
                if (tLObject3 instanceof mbd) {
                    ibd ibdVar = (ibd) tLObject3;
                    String t = le4.t(null, ibdVar.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, zueVar);
                        le4.I(zueVar.I).a0(ibdVar.document, ibdVar, 1, 1);
                        break;
                    }
                } else {
                    zueVar.f = true;
                    break;
                }
                break;
            case 21:
                ig2 ig2Var = (ig2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                bm6 bm6Var2 = ig2Var.O;
                bm6 bm6Var3 = ig2Var.P;
                int i15 = ig2Var.h1;
                bm6 bm6Var4 = ig2Var.N;
                int i16 = ig2Var.R;
                ArrayList arrayList15 = ig2Var.I;
                int i17 = 0;
                int i18 = 0;
                while (i18 < arrayList13.size()) {
                    w2e w2eVar = (w2e) arrayList13.get(i18);
                    ihd ihdVar = (ihd) arrayList14.get(i18);
                    if (w2eVar == null || ihdVar == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        i2 = i15;
                    } else {
                        if (i16 == i7) {
                            i4 = i7;
                            i3 = i15;
                            ig2Var.getMessagesController().X3(ig2Var.Q, ihdVar);
                        } else {
                            i3 = i15;
                            i4 = i7;
                        }
                        ig2Var.getMessagesController().o4(ihdVar.users, z3);
                        ig2Var.getMessagesController().h4(ihdVar.chats, z3);
                        long e = ig2Var.getUserConfig().e();
                        if (i3 != 0) {
                            ?? r10 = z3;
                            while (true) {
                                if (r10 < ihdVar.participants.size()) {
                                    if (z77.G1(ihdVar.participants.get(r10).peer) == e) {
                                        ihdVar.participants.remove((int) r10);
                                    } else {
                                        r10++;
                                    }
                                }
                            }
                        }
                        if (i16 == 2) {
                            ig2Var.n1--;
                            cqb cqbVar = w2eVar.filter;
                            if (cqbVar instanceof fqb) {
                                arrayList4 = ig2Var.K;
                                bm6Var = bm6Var3;
                            } else if (cqbVar instanceof eqb) {
                                arrayList4 = ig2Var.J;
                                bm6Var = bm6Var2;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(ihdVar.participants);
                            size = ihdVar.participants.size();
                            arrayList2 = arrayList13;
                            i5 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i5 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i5);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        bm6Var.k(z77.G1(channelParticipant.peer), channelParticipant);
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
                                                long G1 = z77.G1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (bm6Var3.f(G1) == null && bm6Var2.f(G1) == null) {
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
                                                bm6Var4.l(G1);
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
                                    if ((i16 == 0 || i16 == 3 || i16 == 2) && (iqbVar = ig2Var.n) != null && iqbVar.megagroup) {
                                        lqb lqbVar = ig2Var.r;
                                        if ((lqbVar instanceof mqb) && lqbVar.participants_count <= 200) {
                                            Collections.sort(arrayList4, new of2(ig2Var, ig2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i17 = size2;
                                        }
                                    }
                                    if (i16 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                        }
                                    }
                                    i17 = size2;
                                }
                            }
                        } else {
                            bm6Var4.b();
                        }
                        bm6Var = bm6Var4;
                        arrayList4 = arrayList15;
                        arrayList4.clear();
                        arrayList4.addAll(ihdVar.participants);
                        size = ihdVar.participants.size();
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
                if (i16 != 2 || ig2Var.n1 <= 0) {
                    eg2 eg2Var = ig2Var.a;
                    ig2Var.K0(eg2Var != null ? eg2Var.d.g1 : 0);
                    ig2Var.T = false;
                    ig2Var.U = true;
                    woa woaVar = ig2Var.f;
                    if (woaVar != null) {
                        woaVar.setVisibility((i16 != 0 || i17 > 5) ? 0 : 8);
                    }
                }
                ig2Var.N0();
                eg2 eg2Var2 = ig2Var.a;
                if (eg2Var2 != null) {
                    pv pvVar = ig2Var.c;
                    pvVar.a2 = ig2Var.E1;
                    pvVar.b2 = false;
                    eg2Var2.f();
                    r5b r5bVar = ig2Var.b;
                    if (r5bVar != null && ig2Var.a.d.g1 == 0 && ig2Var.U) {
                        r5bVar.e(false, true);
                    }
                }
                ig2Var.resumeDelayedFragmentAnimation();
                break;
            case 22:
                kg2 kg2Var = (kg2) this.b;
                wzf.V0(kg2Var.getContext(), kg2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (jg2) this.d, kg2Var.getResourcesProvider());
                break;
            case 23:
                mg2 mg2Var = (mg2) this.b;
                hub hubVar = (hub) this.c;
                jnb jnbVar = (jnb) this.d;
                e51.a(mg2Var.a).b();
                mg2Var.dismiss();
                hubVar.recipients = jnbVar;
                e T = LaunchActivity.T();
                if (T != null) {
                    j41.b0(T).Q(R.raw.contact_check, 36, rf6.a0(null, null, 2131752727, iif.r(mg2Var.S1))).j();
                    break;
                }
                break;
            case 24:
                SpannableString spannableString = (SpannableString) this.b;
                oj3 oj3Var = (oj3) this.c;
                cf2 cf2Var = (cf2) this.d;
                tk2.a(spannableString, 0, spannableString.length(), (x56) oj3Var.b);
                cf2Var.run();
                break;
            case 25:
                SpannableString spannableString2 = (SpannableString) this.b;
                oj3 oj3Var2 = (oj3) this.c;
                hp2 hp2Var = (hp2) this.d;
                tk2.a(spannableString2, 0, spannableString2.length(), (x56) oj3Var2.b);
                hp2Var.a(spannableString2);
                break;
            case 26:
                pjf.c0(((n17) this.c).l, new sa2((oh2) this.b, (et2) this.d, b2));
                break;
            case 27:
                ((rjf) this.b).a((g8d) this.c, (jxb) this.d);
                break;
            case 28:
                uv2 uv2Var = (uv2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i20 = 0; i20 < arrayList16.size(); i20++) {
                    jub jubVar = (jub) arrayList16.get(i20);
                    if (uv2Var.j0.get(Long.valueOf(jubVar.user_id)) == null) {
                        uv2Var.i0.add(jubVar);
                        uv2Var.j0.put(Long.valueOf(jubVar.user_id), jubVar);
                    }
                }
                for (int i21 = 0; i21 < arrayList17.size(); i21++) {
                    Long l = (Long) arrayList17.get(i21);
                    jub jubVar2 = (jub) uv2Var.j0.get(l);
                    if (jubVar2 != null) {
                        uv2Var.i0.remove(jubVar2);
                        uv2Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    uv2Var.N();
                    Utilities.h.b(new iv2(uv2Var, new ArrayList(uv2Var.i0), false ? 1 : 0));
                }
                uv2Var.F(uv2.q(uv2Var.c0), false, false, false, false, true, false);
                uv2Var.d(!arrayList16.isEmpty());
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                uv2 uv2Var2 = (uv2) this.b;
                g8d g8dVar = (g8d) this.c;
                s8d s8dVar = (s8d) this.d;
                int i22 = 0;
                boolean z5 = false;
                while (i22 < g8dVar.users.size()) {
                    s8d s8dVar2 = g8dVar.users.get(i22);
                    boolean z6 = z5;
                    if (s8dVar2.contact) {
                        rv2 rv2Var = (rv2) uv2Var2.d0.get(s8dVar2.phone);
                        z6 = z5;
                        if (rv2Var != null) {
                            String a2 = rv2.a(rv2Var.i, rv2Var.j);
                            String a3 = rv2.a(s8dVar.first_name, s8dVar.last_name);
                            z6 = z5;
                            if (rv2Var.m == null) {
                                rv2Var.m = s8dVar;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) uv2Var2.f0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        uv2Var2.f0.put(a3, arrayList18);
                                        uv2Var2.g0.add(a3);
                                    }
                                    arrayList18.add(rv2Var);
                                    ArrayList arrayList19 = (ArrayList) uv2Var2.f0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i23 = 0;
                                        while (true) {
                                            if (i23 < size4) {
                                                Object obj = arrayList19.get(i23);
                                                i23++;
                                                if (obj instanceof rv2) {
                                                    rv2 rv2Var2 = (rv2) obj;
                                                    if (rv2Var2.a == rv2Var.a) {
                                                        if (arrayList19.remove(rv2Var2) && arrayList19.isEmpty()) {
                                                            uv2Var2.f0.remove(a2);
                                                            uv2Var2.g0.remove(a2);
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
                    if (s8dVar2.contact && uv2Var2.j0.get(Long.valueOf(s8dVar2.id)) == null) {
                        jub jubVar3 = new jub();
                        jubVar3.user_id = s8dVar2.id;
                        uv2Var2.i0.add(jubVar3);
                        uv2Var2.j0.put(Long.valueOf(jubVar3.user_id), jubVar3);
                    }
                    i22++;
                    z5 = z6;
                }
                uv2Var2.d(true);
                if (z5) {
                    uv2Var2.E(uv2Var2.f0, uv2Var2.g0, uv2Var2.h0, false);
                }
                uv2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }

    public /* synthetic */ qo1(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    public /* synthetic */ qo1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
