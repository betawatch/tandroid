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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jo1(String str, String[] strArr, qjf qjfVar) {
        this.a = (byte) 13;
        this.d = str;
        this.b = strArr;
        this.c = qjfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x038e, code lost:
    
        if (hif.z(r1.getMessagesController().b2(java.lang.Long.valueOf(r8))) != false) goto L131;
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
        hx1 hx1Var;
        Editable text;
        boolean z2;
        j5b j5bVar;
        qg2 qg2Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        int i4;
        xj6 xj6Var;
        ArrayList arrayList4;
        int size;
        int i5;
        jlb jlbVar;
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
                ku1 ku1Var = (ku1) this.b;
                uv5 uv5Var = (uv5) this.c;
                String str5 = (String) this.d;
                uv5Var.v();
                xm7 xm7Var = new xm7(ku1Var, ku1Var.getParentActivity());
                xm7Var.D0(str5, false);
                xm7Var.show();
                break;
            case 1:
                ((ku1) this.b).F9((bvb) this.c, (d9e) this.d);
                break;
            case 2:
                ku1 ku1Var2 = (ku1) this.b;
                hg7 hg7Var = (hg7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                ku1Var2.f = hg7Var.k0(ku1Var2.h.user_id);
                countDownLatch.countDown();
                break;
            case 3:
                xs1 xs1Var = (xs1) this.b;
                TLObject tLObject = (TLObject) this.c;
                n57 n57Var = (n57) this.d;
                ys1 ys1Var = xs1Var.c;
                if (tLObject instanceof psd) {
                    psd psdVar = (psd) tLObject;
                    et1 et1Var = ys1Var.a;
                    ku1 ku1Var3 = et1Var.U;
                    et1Var.U.getMessagesController().o4(psdVar.users, false);
                    w8d b22 = ku1Var3.getMessagesController().b2(Long.valueOf(ku1Var3.getUserConfig().n));
                    if ((psdVar.photo instanceof TLRPC.TL_photo) && b22 != null) {
                        gc8.a(n57Var.k.action.photo, b22, false);
                        ku1Var3.getUserConfig().v(b22);
                        ku1Var3.getUserConfig().u(true);
                        z = false;
                        d41.b0(ku1Var3).V(Collections.singletonList(b22), pm.X2(md6.M0(2131754172, null)), pm.S2(md6.M0(2131754173, null), -1, 0, new ko1(xs1Var, (byte) 9), null), null).j();
                        n57Var.q = z;
                        break;
                    }
                }
                z = false;
                n57Var.q = z;
            case 4:
                wt1 wt1Var = (wt1) this.b;
                nb2 nb2Var = (nb2) this.c;
                dsb dsbVar = (dsb) this.d;
                ku1 ku1Var4 = wt1Var.a;
                if (ku1Var4.getParentActivity() != null && dsbVar != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || i21.b) && ku1Var4.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        ku1Var4.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        n57 messageObject = nb2Var == null ? null : nb2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            lgc lgcVar = new lgc();
                            lgcVar.out = messageObject.c4();
                            lgcVar.id = messageObject.j1();
                            lgcVar.realId = messageObject.Q1();
                            lgcVar.dialog_id = n57.E0(messageObject.k);
                            a9c a9cVar = messageObject.k;
                            lgcVar.peer_id = a9cVar.peer_id;
                            lgcVar.from_id = a9cVar.from_id;
                            lgcVar.date = a9cVar.date;
                            lgcVar.message = "";
                            kec kecVar = new kec();
                            lgcVar.media = kecVar;
                            kecVar.flags |= 3;
                            kecVar.document = dsbVar;
                            int i8 = lgcVar.flags;
                            lgcVar.flags = i8 | 512;
                            if (lgcVar.from_id != null) {
                                lgcVar.flags = i8 | 768;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            i = ((e) ku1Var4).currentAccount;
                            arrayList5.add(new n57(i, lgcVar, false, true));
                            MediaController.d0(ku1Var4.getParentActivity(), ku1Var4.getAccountInstance(), arrayList5, new rt1(wt1Var, dsbVar, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 5:
                ((wt1) this.b).h((nb2) this.c, (w8d) this.d);
                break;
            case 6:
                ((wt1) this.b).g((nb2) this.c, (jlb) this.d, 0, false);
                break;
            case 7:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                float f = ChatActivityEnterView.s9;
                if (!chatActivityEnterView.Q2 && (hx1Var = chatActivityEnterView.I0) != null && (text = hx1Var.getText()) != null) {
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
                        pm.i3(new xu1(chatActivityEnterView, b), 420L);
                        break;
                    }
                }
                break;
            case 8:
                zw1 zw1Var = (zw1) this.b;
                dka dkaVar = (dka) this.c;
                b7a b7aVar = (b7a) this.d;
                dkaVar.getViewTreeObserver().removeOnDrawListener(zw1Var);
                b7aVar.a.setHideAvatar(true);
                break;
            case 9:
                jwf jwfVar = (jwf) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                sx1 sx1Var = (sx1) this.d;
                RectF rectF = new RectF();
                rectF.set(jwfVar.T1);
                if (!rectF.isEmpty()) {
                    jwfVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (sx1Var.getLeft() != round || sx1Var.getTop() != round2 || sx1Var.getWidth() != round3 || sx1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        sx1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 10:
                hx1 hx1Var2 = (hx1) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = hx1Var2.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            vp6 vp6Var = new vp6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(vp6Var);
                            pm.h3(new jo1((Object) hx1Var2, (Object) arrayList6, (Object) file, (byte) 11));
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
                ((hx1) this.b).O((File) this.d, (ArrayList) this.c);
                break;
            case 12:
                f12 f12Var = (f12) this.b;
                ep epVar = (ep) this.c;
                f12 f12Var2 = (f12) this.d;
                f12Var.y = null;
                f12Var.U3 = null;
                epVar.e();
                f12Var.H = (byte) 0;
                if (f12Var2 != null) {
                    f12Var2.a();
                }
                jq7.e().k(jq7.m1, 512);
                break;
            case 13:
                String str7 = (String) this.d;
                String[] strArr = (String[]) this.b;
                qjf qjfVar = (qjf) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    c16 a = c16.a(str7, pm.M(26.0f), false);
                    if (a == null) {
                        a = c16.a(md6.M0(2131753960, null), pm.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pm.h3(new xa7((Object) qjfVar, (Object) (a != null ? a.a : null), z2, (byte) 13));
                    break;
                }
                break;
            case 14:
                o72 o72Var = (o72) this.b;
                j5b[] j5bVarArr = (j5b[]) this.c;
                View view = (View) this.d;
                if (o72Var.c == j5bVarArr[0]) {
                    if (!cof.f() || (qg2Var = (j5bVar = j5bVarArr[0]).f) == null || (!DictationAsr.R((ym3) qg2Var.b) && !DictationAsr.M((ym3) j5bVar.f.b))) {
                        p72.g(view);
                        break;
                    } else if (!o72Var.e) {
                        o72Var.e = true;
                        j5b j5bVar2 = j5bVarArr[0];
                        j5bVar2.x(cof.o(j5bVar2), false);
                        j5bVarArr[0].y(0L, 0L, new yy6(o72Var, j5bVarArr, view, false, (byte) 27));
                        break;
                    }
                }
                break;
            case 15:
                b92 b92Var = (b92) this.b;
                bvb bvbVar = (bvb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (bvbVar == null) {
                    b92Var.C0.invitesCount = ((zmd) tLObject2).count;
                    b92Var.getMessagesStorage().C1(b92Var.C0.invitesCount, b92Var.A0);
                    b92Var.C0(false, false);
                    break;
                }
                break;
            case 16:
                d32 d32Var = (d32) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                d32Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b3 = 17;
                if (lowerCase.length() == 0) {
                    pm.h3(new jo1(d32Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = md6.D0().S0(lowerCase, true, false);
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
                        jlb jlbVar2 = (jlb) arrayList7.get(i10);
                        String lowerCase2 = jlbVar2.title.toLowerCase();
                        String S02 = md6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i11 = 0;
                        while (true) {
                            if (i11 < i9) {
                                String str10 = strArr2[i11];
                                if (lowerCase2.startsWith(str10) || sr2.A(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || sr2.A(str3, str10, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str11 = jlbVar2.username;
                                    if (str11 == null || !str11.startsWith(str10)) {
                                        ArrayList<wad> arrayList10 = jlbVar2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i12 = 0;
                                            while (i12 < jlbVar2.usernames.size()) {
                                                wad wadVar = jlbVar2.usernames.get(i12);
                                                str = str3;
                                                if (wadVar.active && wadVar.username.startsWith(str10)) {
                                                    str9 = wadVar.username;
                                                } else {
                                                    i12++;
                                                    str3 = str;
                                                }
                                            }
                                        }
                                        str = str3;
                                    } else {
                                        str9 = jlbVar2.username;
                                        arrayList = arrayList7;
                                        str = str3;
                                    }
                                    c = 2;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList9.add(pm.s0(jlbVar2.title, null, str10));
                                    } else {
                                        arrayList9.add(pm.s0(b50.i("@", str9), null, "@" + str10));
                                    }
                                    arrayList8.add(jlbVar2);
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
                    pm.h3(new jo1((Object) d32Var, (Object) arrayList8, (Object) arrayList9, (byte) 17));
                    break;
                }
                break;
            case 17:
                ((d32) this.b).F((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 18:
                oa2 oa2Var = (oa2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                    ((View) arrayList11.get(i13)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i14 = 0; i14 < arrayList12.size(); i14++) {
                    if (oa2Var.A.remove(arrayList12.get(i14))) {
                        oa2Var.d((z89) arrayList12.get(i14));
                        z4 = true;
                    }
                }
                if (z4) {
                    oa2Var.G();
                }
                oa2Var.K.removeAll(arrayList11);
                break;
            case 19:
                oa2 oa2Var2 = (oa2) this.b;
                View view2 = (View) this.c;
                z89 z89Var = (z89) this.d;
                view2.setVisibility(0);
                if (oa2Var2.A.remove(z89Var)) {
                    oa2Var2.d(z89Var);
                    oa2Var2.G();
                }
                oa2Var2.K.remove(view2);
                break;
            case 20:
                zd2 zd2Var = (zd2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                dve dveVar = (dve) this.d;
                HashMap hashMap = zd2Var.s;
                if (tLObject3 instanceof qbd) {
                    mbd mbdVar = (mbd) tLObject3;
                    String t = sc4.t(null, mbdVar.document);
                    if (!hashMap.containsKey(t)) {
                        hashMap.put(t, dveVar);
                        sc4.I(dveVar.I).a0(mbdVar.document, mbdVar, 1, 1);
                        break;
                    }
                } else {
                    dveVar.f = true;
                    break;
                }
                break;
            case 21:
                nf2 nf2Var = (nf2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                xj6 xj6Var2 = nf2Var.O;
                xj6 xj6Var3 = nf2Var.P;
                int i15 = nf2Var.h1;
                xj6 xj6Var4 = nf2Var.N;
                int i16 = nf2Var.R;
                ArrayList arrayList15 = nf2Var.I;
                int i17 = 0;
                int i18 = 0;
                while (i18 < arrayList13.size()) {
                    b3e b3eVar = (b3e) arrayList13.get(i18);
                    mhd mhdVar = (mhd) arrayList14.get(i18);
                    if (b3eVar == null || mhdVar == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        i2 = i15;
                    } else {
                        if (i16 == i7) {
                            i4 = i7;
                            i3 = i15;
                            nf2Var.getMessagesController().X3(nf2Var.Q, mhdVar);
                        } else {
                            i3 = i15;
                            i4 = i7;
                        }
                        nf2Var.getMessagesController().o4(mhdVar.users, z3);
                        nf2Var.getMessagesController().h4(mhdVar.chats, z3);
                        long e = nf2Var.getUserConfig().e();
                        if (i3 != 0) {
                            ?? r10 = z3;
                            while (true) {
                                if (r10 < mhdVar.participants.size()) {
                                    if (n57.G1(mhdVar.participants.get(r10).peer) == e) {
                                        mhdVar.participants.remove((int) r10);
                                    } else {
                                        r10++;
                                    }
                                }
                            }
                        }
                        if (i16 == 2) {
                            nf2Var.n1--;
                            dlb dlbVar = b3eVar.filter;
                            if (dlbVar instanceof glb) {
                                arrayList4 = nf2Var.K;
                                xj6Var = xj6Var3;
                            } else if (dlbVar instanceof flb) {
                                arrayList4 = nf2Var.J;
                                xj6Var = xj6Var2;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(mhdVar.participants);
                            size = mhdVar.participants.size();
                            arrayList2 = arrayList13;
                            i5 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i5 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = mhdVar.participants.get(i5);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        xj6Var.k(n57.G1(channelParticipant.peer), channelParticipant);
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
                                                long G1 = n57.G1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (xj6Var3.f(G1) == null && xj6Var2.f(G1) == null) {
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
                                                xj6Var4.l(G1);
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
                                    if ((i16 == 0 || i16 == 3 || i16 == 2) && (jlbVar = nf2Var.n) != null && jlbVar.megagroup) {
                                        nlb nlbVar = nf2Var.r;
                                        if ((nlbVar instanceof olb) && nlbVar.participants_count <= 200) {
                                            Collections.sort(arrayList4, new te2(nf2Var, nf2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i17 = size2;
                                        }
                                    }
                                    if (i16 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            xc4.g(e2, true);
                                        }
                                    }
                                    i17 = size2;
                                }
                            }
                        } else {
                            xj6Var4.b();
                        }
                        xj6Var = xj6Var4;
                        arrayList4 = arrayList15;
                        arrayList4.clear();
                        arrayList4.addAll(mhdVar.participants);
                        size = mhdVar.participants.size();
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
                if (i16 != 2 || nf2Var.n1 <= 0) {
                    jf2 jf2Var = nf2Var.a;
                    nf2Var.K0(jf2Var != null ? jf2Var.d.g1 : 0);
                    nf2Var.T = false;
                    nf2Var.U = true;
                    zja zjaVar = nf2Var.f;
                    if (zjaVar != null) {
                        zjaVar.setVisibility((i16 != 0 || i17 > 5) ? 0 : 8);
                    }
                }
                nf2Var.N0();
                jf2 jf2Var2 = nf2Var.a;
                if (jf2Var2 != null) {
                    pv pvVar = nf2Var.c;
                    pvVar.a2 = nf2Var.E1;
                    pvVar.b2 = false;
                    jf2Var2.f();
                    r0b r0bVar = nf2Var.b;
                    if (r0bVar != null && nf2Var.a.d.g1 == 0 && nf2Var.U) {
                        r0bVar.e(false, true);
                    }
                }
                nf2Var.resumeDelayedFragmentAnimation();
                break;
            case 22:
                pf2 pf2Var = (pf2) this.b;
                szf.V0(pf2Var.getContext(), pf2Var.getCurrentAccount(), (TL_wallet.walletTransaction) this.c, null, null, null, (of2) this.d, pf2Var.getResourcesProvider());
                break;
            case 23:
                rf2 rf2Var = (rf2) this.b;
                npb npbVar = (npb) this.c;
                aib aibVar = (aib) this.d;
                y41.a(rf2Var.a).b();
                rf2Var.dismiss();
                npbVar.recipients = aibVar;
                e T = LaunchActivity.T();
                if (T != null) {
                    d41.b0(T).Q(R.raw.contact_check, 36, md6.a0(null, null, 2131752727, hif.r(rf2Var.S1))).j();
                    break;
                }
                break;
            case 24:
                SpannableString spannableString = (SpannableString) this.b;
                u38 u38Var = (u38) this.c;
                he2 he2Var = (he2) this.d;
                xj2.a(spannableString, 0, spannableString.length(), (s36) u38Var.b);
                he2Var.run();
                break;
            case 25:
                SpannableString spannableString2 = (SpannableString) this.b;
                u38 u38Var2 = (u38) this.c;
                lo2 lo2Var = (lo2) this.d;
                xj2.a(spannableString2, 0, spannableString2.length(), (s36) u38Var2.b);
                lo2Var.a(spannableString2);
                break;
            case 26:
                ojf.c0(((gz6) this.c).l, new x92((qg2) this.b, (is2) this.d, b2));
                break;
            case 27:
                ((qjf) this.b).a((k8d) this.c, (bvb) this.d);
                break;
            case 28:
                wu2 wu2Var = (wu2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i20 = 0; i20 < arrayList16.size(); i20++) {
                    ppb ppbVar = (ppb) arrayList16.get(i20);
                    if (wu2Var.j0.get(Long.valueOf(ppbVar.user_id)) == null) {
                        wu2Var.i0.add(ppbVar);
                        wu2Var.j0.put(Long.valueOf(ppbVar.user_id), ppbVar);
                    }
                }
                for (int i21 = 0; i21 < arrayList17.size(); i21++) {
                    Long l = (Long) arrayList17.get(i21);
                    ppb ppbVar2 = (ppb) wu2Var.j0.get(l);
                    if (ppbVar2 != null) {
                        wu2Var.i0.remove(ppbVar2);
                        wu2Var.j0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    wu2Var.N();
                    Utilities.h.b(new ku2(wu2Var, new ArrayList(wu2Var.i0), false ? 1 : 0));
                }
                wu2Var.F(wu2.q(wu2Var.c0), false, false, false, false, true, false);
                wu2Var.d(!arrayList16.isEmpty());
                wu2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                wu2 wu2Var2 = (wu2) this.b;
                k8d k8dVar = (k8d) this.c;
                w8d w8dVar = (w8d) this.d;
                int i22 = 0;
                boolean z5 = false;
                while (i22 < k8dVar.users.size()) {
                    w8d w8dVar2 = k8dVar.users.get(i22);
                    boolean z6 = z5;
                    if (w8dVar2.contact) {
                        tu2 tu2Var = (tu2) wu2Var2.d0.get(w8dVar2.phone);
                        z6 = z5;
                        if (tu2Var != null) {
                            String a2 = tu2.a(tu2Var.i, tu2Var.j);
                            String a3 = tu2.a(w8dVar.first_name, w8dVar.last_name);
                            z6 = z5;
                            if (tu2Var.m == null) {
                                tu2Var.m = w8dVar;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) wu2Var2.f0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        wu2Var2.f0.put(a3, arrayList18);
                                        wu2Var2.g0.add(a3);
                                    }
                                    arrayList18.add(tu2Var);
                                    ArrayList arrayList19 = (ArrayList) wu2Var2.f0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i23 = 0;
                                        while (true) {
                                            if (i23 < size4) {
                                                Object obj = arrayList19.get(i23);
                                                i23++;
                                                if (obj instanceof tu2) {
                                                    tu2 tu2Var2 = (tu2) obj;
                                                    if (tu2Var2.a == tu2Var.a) {
                                                        if (arrayList19.remove(tu2Var2) && arrayList19.isEmpty()) {
                                                            wu2Var2.f0.remove(a2);
                                                            wu2Var2.g0.remove(a2);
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
                    if (w8dVar2.contact && wu2Var2.j0.get(Long.valueOf(w8dVar2.id)) == null) {
                        ppb ppbVar3 = new ppb();
                        ppbVar3.user_id = w8dVar2.id;
                        wu2Var2.i0.add(ppbVar3);
                        wu2Var2.j0.put(Long.valueOf(ppbVar3.user_id), ppbVar3);
                    }
                    i22++;
                    z5 = z6;
                }
                wu2Var2.d(true);
                if (z5) {
                    wu2Var2.E(wu2Var2.f0, wu2Var2.g0, wu2Var2.h0, false);
                }
                wu2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }

    public /* synthetic */ jo1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ jo1(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }
}
