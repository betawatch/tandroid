// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oh4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, iic iicVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = iicVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v83, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r5v7, types: [yq3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        n4d n4dVar;
        byte b = this.a;
        byte b2 = 2;
        Bitmap bitmap = null;
        r6 = null;
        r6 = null;
        r6 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                sh4 sh4Var = (sh4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = sh4Var.n1;
                gi4.x0((TLRPC.TL_error) obj2, eVar, new b41(sh4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    yg7.e1().edit().putBoolean("n_0", true).apply();
                    sh4Var.dismiss();
                    eVar.getMessagesController().j3(true, null);
                    eVar.presentFragment(new ch4(sh4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    break;
                }
                break;
            case 1:
                ai4 ai4Var = (ai4) obj3;
                yh4 yh4Var = (yh4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    b41.b0(ai4Var.a).t(of6.M0(2131743520, null), null).j();
                    ol.r(yh4Var);
                    break;
                }
                break;
            case 2:
                li4 li4Var = (li4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                oi4 oi4Var = li4Var.K;
                int[] iArr3 = oi4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!oi4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, oi4Var.g(!li4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i3 = li4Var.V;
                if (i3 != 0 && (i = li4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i3 * i) << 2);
                    GLES20.glReadPixels(0, 0, li4Var.V, li4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(li4Var.V, li4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 3:
                pd pdVar = (pd) obj2;
                eg7 eg7Var = (eg7) obj;
                FiltersSetupActivity filtersSetupActivity = ((ck4) obj3).e;
                if (pdVar != null) {
                    try {
                        pdVar.dismiss();
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().r4(eg7Var);
                oj7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new vc7(messagesStorage, eg7Var, (byte) 20));
                break;
            case 4:
                hq4 hq4Var = (hq4) obj3;
                hq4Var.q2 = -1;
                t31 I = b41.b0((e) obj2).I(R.raw.ic_delete, of6.a0(null, null, 2131750615, hq4Var.T1), of6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                hq4Var.r2 = true;
                hq4Var.dismiss();
                hq4Var.n1.getMessagesController().i2(hq4Var.P1);
                break;
            case 5:
                hq4 hq4Var2 = (hq4) obj3;
                hq4Var2.q2 = hq4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new py3(hq4Var2, (Pair) obj2, (byte) 6));
                break;
            case 6:
                nw4 nw4Var = (nw4) obj3;
                String str = (String) obj;
                float f = nw4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(ol.q.x / 3.0f, ol.M(330.0f));
                    if (obj2 instanceof ks6) {
                        ks6 ks6Var = (ks6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        nw4Var.c(ks6Var, options);
                        vdb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = nw4Var.c(ks6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (ks6Var.T == 0 && ks6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = ype.b(c, true);
                                ks6Var.T = iArr2[0];
                                ks6Var.U = iArr2[1];
                            } else {
                                int i4 = ks6Var.T;
                                if (i4 != 0 && (i2 = ks6Var.U) != 0) {
                                    iArr2 = new int[]{i4, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof vdb) || (file = ((vdb) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        vdb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                ol.d3(new oh4((Object) nw4Var, (Object) str, (Object) pair, (byte) 7));
                break;
            case 7:
                nw4 nw4Var2 = (nw4) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        nw4.g0.put(str2, bitmap2);
                        HashMap hashMap = nw4.f0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, nw4Var2.S)) {
                        nw4Var2.a = bitmap2;
                        ?? r1 = nw4Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            nw4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            nw4Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        nw4Var2.h();
                        nw4Var2.invalidate();
                        break;
                    } else {
                        nw4.d(str2);
                        break;
                    }
                }
                break;
            case 8:
                qw4 qw4Var = (qw4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                yg7 yg7Var = (yg7) obj2;
                qw4Var.r = true;
                qw4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    yg7Var.i4(tL_contacts_resolvedPeer.users, false);
                    yg7Var.b4(tL_contacts_resolvedPeer.chats, false);
                    oj7.a0(qw4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    qw4Var.E();
                    break;
                }
                break;
            case 9:
                j05 j05Var = (j05) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(j05Var.g2, (String) obj2)) {
                    j05Var.h2 = -1;
                    j05Var.b2.clear();
                    j05Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        yg7 s1 = yg7.s1(j05Var.a);
                        s1.i4(tL_contacts_found.users, false);
                        s1.b4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        j05Var.T0(tL_contacts_found.my_results, hashSet);
                        j05Var.T0(tL_contacts_found.results, hashSet);
                    }
                    j05Var.e2.O(true);
                    break;
                }
                break;
            case 10:
                g15 g15Var = (g15) obj3;
                ai9 ai9Var = (ai9) obj2;
                by5 by5Var = (by5) obj;
                m25 m25Var = g15Var.z2;
                if (m25Var == null) {
                    g15Var.N();
                    m25Var = new m25(g15Var.X0, h0e.l(g15Var.H0), g15Var.H0, ol.M(6.0f));
                    g15Var.z2 = m25Var;
                }
                if (!m25Var.f(ai9Var, ai9Var.getContent(), false, g15Var.N(), by5Var)) {
                    by5Var.c0();
                    break;
                }
                break;
            case 11:
                c cVar = (c) obj3;
                e65 e65Var = (e65) obj;
                if (cVar.Q.get((String) obj2) == e65Var) {
                    e65Var.e = true;
                    ArrayList arrayList = e65Var.f;
                    cVar.B0(e65Var);
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList.get(i5);
                        i5++;
                        ((pic) obj4).a(e65Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    break;
                }
                break;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                iic iicVar = (iic) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    iicVar.a(null, str3);
                    break;
                } else {
                    c.S("proof done");
                    iicVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 13:
                ((m85) obj3).f = false;
                ((wl3) obj2).a((String) obj);
                break;
            case 14:
                r85 r85Var = (r85) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                r85Var.getClass();
                a82 a82Var = new a82((pic) obj, b2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (r85Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        st stVar = new st(r85Var, tonconnectsession, a82Var, (byte) 21);
                        if (tonconnectsession.closed) {
                            stVar.a(null);
                            break;
                        } else {
                            r85Var.b.D0(new oh4((Object) r85Var, (Object) stVar, (Object) tonconnectsession, (byte) 17));
                            break;
                        }
                    } else {
                        a82Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    a82Var.a("Missing TON Connect session data");
                    break;
                }
            case 15:
                ((gg2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                break;
            case 16:
                n85 n85Var = (n85) obj2;
                a61 a61Var = (a61) obj;
                if (!((rk3) obj3).canScrollVertically(1)) {
                    n85Var.p = true;
                }
                a61Var.setEnabled((!n85Var.p || n85Var.m || n85Var.n) ? false : true);
                break;
            case 17:
                r85 r85Var2 = (r85) obj3;
                st stVar2 = (st) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = r85Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                if (y != null && bArr != null) {
                    cVar2.F(true, false, false, new qn1(r85Var2, stVar2, tonconnectsession2, y, bArr, (byte) 5));
                    break;
                } else {
                    stVar2.a("Wallet is not ready");
                    break;
                }
            case 18:
                r85 r85Var3 = (r85) obj3;
                m85 m85Var = (m85) obj2;
                r85Var3.getClass();
                wl3 wl3Var = new wl3((f85) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = m85Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (m85Var.f) {
                        wl3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        m85Var.f = true;
                        r85Var3.b.D0(new cp1(r85Var3, m85Var, wl3Var, tonconnectsession3, (byte) 28));
                        break;
                    }
                } else {
                    wl3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                c95 c95Var = (c95) obj;
                f95.a.remove((du) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    b41.c0(of6.M0(2131742503, null));
                    c95Var.a();
                    break;
                }
                break;
            case 20:
                e95 e95Var = (e95) obj3;
                a61 a61Var2 = (a61) obj2;
                a61 a61Var3 = (a61) obj;
                boolean a = e95Var.a();
                a61Var2.setEnabled((a || e95Var.d) ? false : true);
                a61Var3.setEnabled((a || e95Var.d) ? false : true);
                break;
            case 21:
                i95 i95Var = (i95) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    i95Var.a.b(false);
                    b41.e0(tL_error);
                    break;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    i95Var.a.b(false);
                    ttb.x(null, 2131743520, b41.b0(i95Var), null);
                    break;
                } else {
                    i95Var.finishFragment();
                    break;
                }
            case 22:
                gf5 gf5Var = (gf5) obj3;
                ee5 ee5Var = (ee5) obj2;
                ee5 ee5Var2 = (ee5) obj;
                ValueAnimator valueAnimator = gf5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                byte b3 = 3;
                ee5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ef5(gf5Var, ee5Var, b3)).setDuration(100L).start();
                if (ee5Var2 != null) {
                    ee5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new ce5(ee5Var2, b3)).start();
                    break;
                }
                break;
            case 23:
                jg5 jg5Var = (jg5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                lg5 lg5Var = jg5Var.J;
                b1a b1aVar = jg5Var.f;
                if (jg5Var.n) {
                    jg5Var.h = null;
                    jg5Var.d = arrayList2;
                    jg5Var.e = arrayList3;
                    b1aVar.f(arrayList2, null);
                    lg5Var.u0(jg5Var.I);
                    jg5Var.f();
                    if (jg5Var.n && !b1aVar.e() && jg5Var.b() == 0) {
                        lg5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 24:
                zm0 zm0Var = (zm0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    l11 l11Var = (l11) arrayList4.get(i6);
                    if (zm0.n(l11Var.c, str4) || ((n4dVar = l11Var.d) != null && (zm0.n(n4dVar.c, str4) || zm0.n(l11Var.d.d, str4)))) {
                        arrayList5.add(l11Var);
                    }
                }
                ol.d3(new ii4(zm0Var, arrayList5, (byte) 29));
                break;
            case 25:
                String str5 = (String) obj2;
                zd4 zd4Var = (zd4) obj;
                br5 br5Var = ((lq5) obj3).b;
                HashMap hashMap2 = br5Var.h;
                ?? r2 = br5Var.i;
                pq5 pq5Var = (pq5) hashMap2.remove(str5);
                if (pq5Var != null) {
                    ArrayList arrayList6 = pq5Var.v;
                    br5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) pq5Var.x.get(i7);
                        String str7 = (String) pq5Var.y.get(i7);
                        int intValue = ((Integer) pq5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) pq5Var.w.get(i7)).intValue();
                        pq5 pq5Var2 = (pq5) r2.get(str6);
                        if (pq5Var2 == null) {
                            pq5Var2 = new pq5(br5Var);
                            pq5Var2.a = pq5Var.a;
                            pq5Var2.h = pq5Var.h;
                            pq5Var2.o = pq5Var.o;
                            pq5Var2.p = zd4Var.e();
                            pq5Var2.j = pq5Var.j;
                            pq5Var2.c = pq5Var.c;
                            pq5Var2.d = str6;
                            pq5Var2.i = pq5Var.i;
                            pq5Var2.m = intValue;
                            pq5Var2.g = pq5Var.g;
                            pq5Var2.r = pq5Var.r;
                            pq5Var2.u = new qq5(br5Var, pq5Var2);
                            pq5Var2.f = str7;
                            pq5Var2.l = pq5Var.l;
                            pq5Var2.n = pq5Var.n;
                            r2.put(str6, pq5Var2);
                            br5Var.j.add(br5.j(str6));
                            arrayList7.add(pq5Var2.u);
                        }
                        pq5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        qq5 qq5Var = (qq5) arrayList7.get(i8);
                        pq5 pq5Var3 = qq5Var.c;
                        if (pq5Var3.m == 1) {
                            br5Var.q.c(qq5Var);
                        } else {
                            py2 py2Var = br5Var.p;
                            boolean z = pq5Var3.a;
                            if (!z) {
                                py2Var.getClass();
                                qq5Var = new yq3(z ? 1 : 0, qq5Var);
                            }
                            ((xq3) py2Var.b).execute(qq5Var);
                        }
                    }
                    break;
                }
                break;
            case 26:
                ((qq5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            case 27:
                sv5 sv5Var = (sv5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str8 = (String) obj;
                if (!sv5Var.N) {
                    sv5Var.f.setText(tL_langPackString.value);
                    yg7.e1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
            case 28:
                zv5 zv5Var = (zv5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (zv5Var.h) {
                    zv5Var.d = arrayList8;
                    zv5Var.e = arrayList9;
                    zv5Var.f();
                    zv5Var.n.r.e(false, true);
                    break;
                }
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((ww5) obj3).b2 = true;
                break;
        }
    }

    public /* synthetic */ oh4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ oh4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }
}
