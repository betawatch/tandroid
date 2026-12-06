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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ei4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, fkc fkcVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = fkcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v83, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r5v7, types: [er3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        k6d k6dVar;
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
        byte b3 = 1;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ii4 ii4Var = (ii4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = ii4Var.n1;
                vi4.x0((TLRPC.TL_error) obj2, eVar, new h41(ii4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    qh7.e1().edit().putBoolean("n_0", true).apply();
                    ii4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new rh4(ii4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    break;
                }
                break;
            case 1:
                pi4 pi4Var = (pi4) obj3;
                ni4 ni4Var = (ni4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    h41.b0(pi4Var.a).t(fg6.M0(2131743476, null), null).j();
                    ul.r(ni4Var);
                    break;
                }
                break;
            case 2:
                zi4 zi4Var = (zi4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                cj4 cj4Var = zi4Var.K;
                int[] iArr3 = cj4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!cj4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, cj4Var.g(!zi4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i3 = zi4Var.V;
                if (i3 != 0 && (i = zi4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i3 * i) << 2);
                    GLES20.glReadPixels(0, 0, zi4Var.V, zi4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(zi4Var.V, zi4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 3:
                wd wdVar = (wd) obj2;
                wg7 wg7Var = (wg7) obj;
                FiltersSetupActivity filtersSetupActivity = ((pk4) obj3).e;
                if (wdVar != null) {
                    try {
                        wdVar.dismiss();
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(wg7Var);
                gk7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new od7(messagesStorage, wg7Var, (byte) 24));
                break;
            case 4:
                tq4 tq4Var = (tq4) obj3;
                tq4Var.q2 = -1;
                z31 I = h41.b0((e) obj2).I(R.raw.ic_delete, fg6.a0(null, null, 2131750616, tq4Var.T1), fg6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                tq4Var.r2 = true;
                tq4Var.dismiss();
                tq4Var.n1.getMessagesController().i2(tq4Var.P1);
                break;
            case 5:
                tq4 tq4Var2 = (tq4) obj3;
                tq4Var2.q2 = tq4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new vy3(tq4Var2, (Pair) obj2, (byte) 6));
                break;
            case 6:
                dx4 dx4Var = (dx4) obj3;
                String str = (String) obj;
                float f = dx4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(ul.q.x / 3.0f, ul.M(330.0f));
                    if (obj2 instanceof ct6) {
                        ct6 ct6Var = (ct6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        dx4Var.c(ct6Var, options);
                        ufb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = dx4Var.c(ct6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (ct6Var.T == 0 && ct6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = tre.b(c, true);
                                ct6Var.T = iArr2[0];
                                ct6Var.U = iArr2[1];
                            } else {
                                int i4 = ct6Var.T;
                                if (i4 != 0 && (i2 = ct6Var.U) != 0) {
                                    iArr2 = new int[]{i4, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof ufb) || (file = ((ufb) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        ufb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                ul.e3(new ei4((Object) dx4Var, (Object) str, (Object) pair, (byte) 7));
                break;
            case 7:
                dx4 dx4Var2 = (dx4) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        dx4.g0.put(str2, bitmap2);
                        HashMap hashMap = dx4.f0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, dx4Var2.S)) {
                        dx4Var2.a = bitmap2;
                        ?? r1 = dx4Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            dx4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            dx4Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        dx4Var2.h();
                        dx4Var2.invalidate();
                        break;
                    } else {
                        dx4.d(str2);
                        break;
                    }
                }
                break;
            case 8:
                gx4 gx4Var = (gx4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                qh7 qh7Var = (qh7) obj2;
                gx4Var.r = true;
                gx4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    qh7Var.k4(tL_contacts_resolvedPeer.users, false);
                    qh7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    gk7.a0(gx4Var.x.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    gx4Var.E();
                    break;
                }
                break;
            case 9:
                z05 z05Var = (z05) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(z05Var.g2, (String) obj2)) {
                    z05Var.h2 = -1;
                    z05Var.b2.clear();
                    z05Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        qh7 s1 = qh7.s1(z05Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        z05Var.T0(tL_contacts_found.my_results, hashSet);
                        z05Var.T0(tL_contacts_found.results, hashSet);
                    }
                    z05Var.e2.O(true);
                    break;
                }
                break;
            case 10:
                w15 w15Var = (w15) obj3;
                sj9 sj9Var = (sj9) obj2;
                sy5 sy5Var = (sy5) obj;
                c35 c35Var = w15Var.z2;
                if (c35Var == null) {
                    w15Var.N();
                    c35Var = new c35(w15Var.X0, c2e.l(w15Var.H0), w15Var.H0, ul.M(6.0f));
                    w15Var.z2 = c35Var;
                }
                if (!c35Var.f(sj9Var, sj9Var.getContent(), false, w15Var.N(), sy5Var)) {
                    sy5Var.c0();
                    break;
                }
                break;
            case 11:
                c cVar = (c) obj3;
                u65 u65Var = (u65) obj;
                if (cVar.Q.get((String) obj2) == u65Var) {
                    u65Var.e = true;
                    ArrayList arrayList = u65Var.f;
                    cVar.B0(u65Var);
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList.get(i5);
                        i5++;
                        ((mkc) obj4).a(u65Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    break;
                }
                break;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                fkc fkcVar = (fkc) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    fkcVar.a(null, str3);
                    break;
                } else {
                    c.S("proof done");
                    fkcVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 13:
                ((c95) obj3).f = false;
                ((cm3) obj2).a((String) obj);
                break;
            case 14:
                h95 h95Var = (h95) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                h95Var.getClass();
                f82 f82Var = new f82((mkc) obj, b2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (h95Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        yt ytVar = new yt(h95Var, tonconnectsession, f82Var, (byte) 21);
                        if (tonconnectsession.closed) {
                            ytVar.a(null);
                            break;
                        } else {
                            h95Var.b.D0(new ei4((Object) h95Var, (Object) ytVar, (Object) tonconnectsession, (byte) 17));
                            break;
                        }
                    } else {
                        f82Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    f82Var.a("Missing TON Connect session data");
                    break;
                }
            case 15:
                ((lg2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                break;
            case 16:
                d95 d95Var = (d95) obj2;
                g61 g61Var = (g61) obj;
                if (!((xk3) obj3).canScrollVertically(1)) {
                    d95Var.p = true;
                }
                g61Var.setEnabled((!d95Var.p || d95Var.m || d95Var.n) ? false : true);
                break;
            case 17:
                h95 h95Var2 = (h95) obj3;
                yt ytVar2 = (yt) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = h95Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                if (y != null && bArr != null) {
                    cVar2.F(true, false, false, new wn1(h95Var2, ytVar2, tonconnectsession2, y, bArr, (byte) 5));
                    break;
                } else {
                    ytVar2.a("Wallet is not ready");
                    break;
                }
            case 18:
                h95 h95Var3 = (h95) obj3;
                c95 c95Var = (c95) obj2;
                h95Var3.getClass();
                cm3 cm3Var = new cm3((v85) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = c95Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (c95Var.f) {
                        cm3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        c95Var.f = true;
                        h95Var3.b.D0(new jp1(h95Var3, c95Var, cm3Var, tonconnectsession3, (byte) 28));
                        break;
                    }
                } else {
                    cm3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                s95 s95Var = (s95) obj;
                v95.a.remove((ju) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    h41.c0(fg6.M0(2131742459, null));
                    s95Var.a();
                    break;
                }
                break;
            case 20:
                u95 u95Var = (u95) obj3;
                g61 g61Var2 = (g61) obj2;
                g61 g61Var3 = (g61) obj;
                boolean a = u95Var.a();
                g61Var2.setEnabled((a || u95Var.d) ? false : true);
                g61Var3.setEnabled((a || u95Var.d) ? false : true);
                break;
            case 21:
                y95 y95Var = (y95) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    y95Var.a.b(false);
                    h41.e0(tL_error);
                    break;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    y95Var.a.b(false);
                    pvb.x(null, 2131743476, h41.b0(y95Var), null);
                    break;
                } else {
                    y95Var.finishFragment();
                    break;
                }
            case 22:
                vf5 vf5Var = (vf5) obj3;
                te5 te5Var = (te5) obj2;
                te5 te5Var2 = (te5) obj;
                ValueAnimator valueAnimator = vf5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                byte b4 = 3;
                te5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new tf5(vf5Var, te5Var, b4)).setDuration(100L).start();
                if (te5Var2 != null) {
                    te5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new re5(te5Var2, b4)).start();
                    break;
                }
                break;
            case 23:
                yg5 yg5Var = (yg5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ah5 ah5Var = yg5Var.J;
                u2a u2aVar = yg5Var.f;
                if (yg5Var.n) {
                    yg5Var.h = null;
                    yg5Var.d = arrayList2;
                    yg5Var.e = arrayList3;
                    u2aVar.f(arrayList2, null);
                    ah5Var.u0(yg5Var.I);
                    yg5Var.f();
                    if (yg5Var.n && !u2aVar.e() && yg5Var.b() == 0) {
                        ah5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 24:
                fn0 fn0Var = (fn0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    r11 r11Var = (r11) arrayList4.get(i6);
                    if (fn0.n(r11Var.c, str4) || ((k6dVar = r11Var.d) != null && (fn0.n(k6dVar.c, str4) || fn0.n(r11Var.d.d, str4)))) {
                        arrayList5.add(r11Var);
                    }
                }
                ul.e3(new uh5(fn0Var, arrayList5, b3));
                break;
            case 25:
                String str5 = (String) obj2;
                ne4 ne4Var = (ne4) obj;
                rr5 rr5Var = ((br5) obj3).b;
                HashMap hashMap2 = rr5Var.h;
                ?? r2 = rr5Var.i;
                fr5 fr5Var = (fr5) hashMap2.remove(str5);
                if (fr5Var != null) {
                    ArrayList arrayList6 = fr5Var.v;
                    rr5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) fr5Var.x.get(i7);
                        String str7 = (String) fr5Var.y.get(i7);
                        int intValue = ((Integer) fr5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) fr5Var.w.get(i7)).intValue();
                        fr5 fr5Var2 = (fr5) r2.get(str6);
                        if (fr5Var2 == null) {
                            fr5Var2 = new fr5(rr5Var);
                            fr5Var2.a = fr5Var.a;
                            fr5Var2.h = fr5Var.h;
                            fr5Var2.o = fr5Var.o;
                            fr5Var2.p = ne4Var.e();
                            fr5Var2.j = fr5Var.j;
                            fr5Var2.c = fr5Var.c;
                            fr5Var2.d = str6;
                            fr5Var2.i = fr5Var.i;
                            fr5Var2.m = intValue;
                            fr5Var2.g = fr5Var.g;
                            fr5Var2.r = fr5Var.r;
                            fr5Var2.u = new gr5(rr5Var, fr5Var2);
                            fr5Var2.f = str7;
                            fr5Var2.l = fr5Var.l;
                            fr5Var2.n = fr5Var.n;
                            r2.put(str6, fr5Var2);
                            rr5Var.j.add(rr5.j(str6));
                            arrayList7.add(fr5Var2.u);
                        }
                        fr5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        gr5 gr5Var = (gr5) arrayList7.get(i8);
                        fr5 fr5Var3 = gr5Var.c;
                        if (fr5Var3.m == 1) {
                            rr5Var.q.b(gr5Var);
                        } else {
                            uy2 uy2Var = rr5Var.p;
                            boolean z = fr5Var3.a;
                            if (!z) {
                                uy2Var.getClass();
                                gr5Var = new er3(z ? 1 : 0, gr5Var);
                            }
                            ((dr3) uy2Var.b).execute(gr5Var);
                        }
                    }
                    break;
                }
                break;
            case 26:
                ((gr5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            case 27:
                hw5 hw5Var = (hw5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str8 = (String) obj;
                if (!hw5Var.N) {
                    hw5Var.f.setText(tL_langPackString.value);
                    qh7.e1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
            case 28:
                ow5 ow5Var = (ow5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (ow5Var.h) {
                    ow5Var.d = arrayList8;
                    ow5Var.e = arrayList9;
                    ow5Var.f();
                    ow5Var.n.r.e(false, true);
                    break;
                }
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((lx5) obj3).b2 = true;
                break;
        }
    }

    public /* synthetic */ ei4(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ ei4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
