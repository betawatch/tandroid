// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.text.TextUtils;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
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
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ of4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, zec zecVar) {
        this.a = (byte) 13;
        this.d = importedWalletProof;
        this.b = exc;
        this.c = zecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7, types: [hp3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        t0d t0dVar;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 3;
        byte b4 = 2;
        Bitmap bitmap = null;
        r9 = null;
        r9 = null;
        r9 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        byte b5 = 0;
        r10 = false;
        boolean z = false;
        r10 = false;
        r10 = false;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                kg4 kg4Var = (kg4) obj3;
                TLObject tLObject = (TLObject) obj;
                kg4Var.getClass();
                kg4.w0((TLRPC.TL_error) obj2, kg4Var, e31.b0(kg4Var));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ce7.e1().edit().putBoolean("n_0", true).apply();
                    kg4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject;
                    gf4 gf4Var = new gf4(kg4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    gf4Var.y = new kf4(kg4Var, b3);
                    gf4Var.x = new kf4(kg4Var, (byte) 4);
                    kg4Var.presentFragment(gf4Var);
                    gl.e3(new pf4(kg4Var, tL_chatlists_exportedChatlistInvite, b5), 200L);
                    break;
                }
                break;
            case 1:
                xf4 xf4Var = (xf4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                e eVar = xf4Var.r1;
                kg4.w0((TLRPC.TL_error) obj2, eVar, new e31(xf4Var.V1, null));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ce7.e1().edit().putBoolean("n_0", true).apply();
                    xf4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new gf4(xf4Var.T1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2).invite));
                    break;
                }
                break;
            case 2:
                eg4 eg4Var = (eg4) obj3;
                cg4 cg4Var = (cg4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    e31.b0(eg4Var.a).t(sc6.M0(2131743526, null), null).j();
                    gl.r(cg4Var);
                    break;
                }
                break;
            case 3:
                og4 og4Var = (og4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                rg4 rg4Var = og4Var.K;
                int[] iArr3 = rg4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!rg4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, rg4Var.g(!og4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i3 = og4Var.V;
                if (i3 != 0 && (i = og4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i3 * i) << 2);
                    GLES20.glReadPixels(0, 0, og4Var.V, og4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(og4Var.V, og4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 4:
                hd hdVar = (hd) obj2;
                id7 id7Var = (id7) obj;
                FiltersSetupActivity filtersSetupActivity = ((fi4) obj3).e;
                if (hdVar != null) {
                    try {
                        hdVar.dismiss();
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().s4(id7Var);
                rg7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new aa7(messagesStorage, id7Var, b2));
                break;
            case 5:
                no4 no4Var = (no4) obj3;
                no4Var.u2 = -1;
                w21 I = e31.b0((e) obj2).I(R.raw.ic_delete, sc6.a0(null, null, 2131750615, no4Var.X1), sc6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                no4Var.v2 = true;
                no4Var.dismiss();
                no4Var.r1.getMessagesController().i2(no4Var.T1);
                break;
            case 6:
                no4 no4Var2 = (no4) obj3;
                no4Var2.u2 = no4Var2.r1.getConnectionsManager().sendRequest((TLObject) obj, new vw3(no4Var2, (Pair) obj2, (byte) 6));
                break;
            case 7:
                pu4 pu4Var = (pu4) obj3;
                String str = (String) obj;
                float f = pu4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(gl.q.x / 3.0f, gl.M(330.0f));
                    if (obj2 instanceof rp6) {
                        rp6 rp6Var = (rp6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        pu4Var.c(rp6Var, options);
                        rab.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = pu4Var.c(rp6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (rp6Var.T == 0 && rp6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = yle.b(c, true);
                                rp6Var.T = iArr2[0];
                                rp6Var.U = iArr2[1];
                            } else {
                                int i4 = rp6Var.T;
                                if (i4 != 0 && (i2 = rp6Var.U) != 0) {
                                    iArr2 = new int[]{i4, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof rab) || (file = ((rab) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        rab.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                gl.d3(new of4((Object) pu4Var, (Object) str, (Object) pair, (byte) 8));
                break;
            case 8:
                pu4 pu4Var2 = (pu4) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        pu4.g0.put(str2, bitmap2);
                        HashMap hashMap = pu4.f0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, pu4Var2.S)) {
                        pu4Var2.a = bitmap2;
                        Paint paint = pu4Var2.d;
                        if (iArr4 == null) {
                            paint.setShader(null);
                            pu4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            pu4Var2.e = linearGradient;
                            paint.setShader(linearGradient);
                        }
                        pu4Var2.h();
                        pu4Var2.invalidate();
                        break;
                    } else {
                        pu4.d(str2);
                        break;
                    }
                }
                break;
            case 9:
                su4 su4Var = (su4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                ce7 ce7Var = (ce7) obj2;
                su4Var.r = true;
                su4Var.d = false;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    ce7Var.j4(tL_contacts_resolvedPeer.users, false);
                    ce7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    rg7.a0(su4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    su4Var.E();
                    break;
                }
                break;
            case 10:
                yx4 yx4Var = (yx4) obj3;
                TLObject tLObject4 = (TLObject) obj;
                if (TextUtils.equals(yx4Var.k2, (String) obj2)) {
                    yx4Var.l2 = -1;
                    yx4Var.f2.clear();
                    yx4Var.g2.clear();
                    if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                        ce7 s1 = ce7.s1(yx4Var.a);
                        s1.j4(tL_contacts_found.users, false);
                        s1.c4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        yx4Var.Z0(tL_contacts_found.my_results, hashSet);
                        yx4Var.Z0(tL_contacts_found.results, hashSet);
                    }
                    yx4Var.i2.O(true);
                    break;
                }
                break;
            case 11:
                vy4 vy4Var = (vy4) obj3;
                af9 af9Var = (af9) obj2;
                gv5 gv5Var = (gv5) obj;
                b05 b05Var = vy4Var.D2;
                if (b05Var == null) {
                    vy4Var.R();
                    b05Var = new b05(vy4Var.Z0, awd.l(vy4Var.J0), vy4Var.J0, gl.M(6.0f));
                    vy4Var.D2 = b05Var;
                }
                if (!b05Var.e(af9Var, af9Var.getContent(), false, vy4Var.R(), gv5Var)) {
                    gv5Var.c0();
                    break;
                }
                break;
            case 12:
                c cVar = (c) obj3;
                s35 s35Var = (s35) obj;
                if (cVar.Q.get((String) obj2) == s35Var) {
                    s35Var.e = true;
                    ArrayList arrayList = s35Var.f;
                    cVar.y0(s35Var);
                    int size = arrayList.size();
                    while (b5 < size) {
                        ((gfc) arrayList.get(b5)).a(s35Var);
                        b5++;
                    }
                    arrayList.clear();
                    cVar.T();
                    break;
                }
                break;
            case 13:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                zec zecVar = (zec) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    zecVar.a(null, str3);
                    break;
                } else {
                    c.P("proof done");
                    zecVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 14:
                ((s55) obj3).f = false;
                ((ik3) obj2).a((String) obj);
                break;
            case 15:
                x55 x55Var = (x55) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                x55Var.getClass();
                s62 s62Var = new s62((gfc) obj, b4);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (x55Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        ft ftVar = new ft(x55Var, tonconnectsession, s62Var, b2);
                        if (tonconnectsession.closed) {
                            ftVar.a(null);
                            break;
                        } else {
                            x55Var.b.A0(new of4((Object) x55Var, (Object) ftVar, (Object) tonconnectsession, (byte) 18));
                            break;
                        }
                    } else {
                        s62Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    s62Var.a("Missing TON Connect session data");
                    break;
                }
            case 16:
                ((ze2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                break;
            case 17:
                t55 t55Var = (t55) obj2;
                d51 d51Var = (d51) obj;
                if (!((cj3) obj3).canScrollVertically(1)) {
                    t55Var.p = true;
                }
                if (t55Var.p && !t55Var.m && !t55Var.n) {
                    z2 = true;
                }
                d51Var.setEnabled(z2);
                break;
            case 18:
                x55 x55Var2 = (x55) obj3;
                ft ftVar2 = (ft) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = x55Var2.b;
                String x = cVar2.x();
                byte[] D = cVar2.D();
                byte[] bArr = D != null ? (byte[]) D.clone() : null;
                if (x != null && bArr != null) {
                    cVar2.E(true, false, false, new rm1(x55Var2, ftVar2, tonconnectsession2, x, bArr, (byte) 5));
                    break;
                } else {
                    ftVar2.a("Wallet is not ready");
                    break;
                }
            case 19:
                x55 x55Var3 = (x55) obj3;
                s55 s55Var = (s55) obj2;
                x55Var3.getClass();
                ik3 ik3Var = new ik3((l55) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = s55Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (s55Var.f) {
                        ik3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        s55Var.f = true;
                        x55Var3.b.A0(new co1(x55Var3, s55Var, ik3Var, tonconnectsession3, (byte) 28));
                        break;
                    }
                } else {
                    ik3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                i65 i65Var = (i65) obj;
                l65.a.remove((rt) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    e31.c0(sc6.M0(2131742582, null));
                    i65Var.a();
                    break;
                }
                break;
            case 21:
                k65 k65Var = (k65) obj3;
                d51 d51Var2 = (d51) obj2;
                d51 d51Var3 = (d51) obj;
                boolean a = k65Var.a();
                d51Var2.setEnabled((a || k65Var.d) ? false : true);
                if (!a && !k65Var.d) {
                    z = true;
                }
                d51Var3.setEnabled(z);
                break;
            case 22:
                o65 o65Var = (o65) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tL_error != null) {
                    o65Var.a.b(false);
                    e31.e0(tL_error);
                    break;
                } else if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                    o65Var.a.b(false);
                    mqb.x(null, 2131743526, e31.b0(o65Var), null);
                    break;
                } else {
                    o65Var.finishFragment();
                    break;
                }
            case 23:
                kc5 kc5Var = (kc5) obj3;
                hb5 hb5Var = (hb5) obj2;
                hb5 hb5Var2 = (hb5) obj;
                ValueAnimator valueAnimator = kc5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                hb5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ic5(kc5Var, hb5Var, b3)).setDuration(100L).start();
                if (hb5Var2 != null) {
                    hb5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new fb5(hb5Var2, b3)).start();
                    break;
                }
                break;
            case 24:
                nd5 nd5Var = (nd5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                pd5 pd5Var = nd5Var.J;
                cy9 cy9Var = nd5Var.f;
                if (nd5Var.n) {
                    nd5Var.h = null;
                    nd5Var.d = arrayList2;
                    nd5Var.e = arrayList3;
                    cy9Var.f(arrayList2, null);
                    pd5Var.s0(nd5Var.I);
                    nd5Var.f();
                    if (nd5Var.n && !cy9Var.e() && nd5Var.b() == 0) {
                        pd5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 25:
                cm0 cm0Var = (cm0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    o01 o01Var = (o01) arrayList4.get(i5);
                    if (cm0.n(o01Var.c, str4) || ((t0dVar = o01Var.d) != null && (cm0.n(t0dVar.c, str4) || cm0.n(o01Var.d.d, str4)))) {
                        arrayList5.add(o01Var);
                    }
                }
                gl.d3(new pf4(cm0Var, arrayList5, (byte) 29));
                break;
            case 26:
                String str5 = (String) obj2;
                dc4 dc4Var = (dc4) obj;
                ho5 ho5Var = ((rn5) obj3).b;
                HashMap hashMap2 = ho5Var.h;
                ConcurrentHashMap concurrentHashMap = ho5Var.i;
                vn5 vn5Var = (vn5) hashMap2.remove(str5);
                if (vn5Var != null) {
                    ArrayList arrayList6 = vn5Var.v;
                    ho5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                        String str6 = (String) vn5Var.x.get(i6);
                        String str7 = (String) vn5Var.y.get(i6);
                        int intValue = ((Integer) vn5Var.z.get(i6)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i6);
                        int intValue2 = ((Integer) vn5Var.w.get(i6)).intValue();
                        vn5 vn5Var2 = (vn5) concurrentHashMap.get(str6);
                        if (vn5Var2 == null) {
                            vn5Var2 = new vn5(ho5Var);
                            vn5Var2.a = vn5Var.a;
                            vn5Var2.h = vn5Var.h;
                            vn5Var2.o = vn5Var.o;
                            vn5Var2.p = dc4Var.e();
                            vn5Var2.j = vn5Var.j;
                            vn5Var2.c = vn5Var.c;
                            vn5Var2.d = str6;
                            vn5Var2.i = vn5Var.i;
                            vn5Var2.m = intValue;
                            vn5Var2.g = vn5Var.g;
                            vn5Var2.r = vn5Var.r;
                            vn5Var2.u = new wn5(ho5Var, vn5Var2);
                            vn5Var2.f = str7;
                            vn5Var2.l = vn5Var.l;
                            vn5Var2.n = vn5Var.n;
                            concurrentHashMap.put(str6, vn5Var2);
                            ho5Var.j.add(ho5.j(str6));
                            arrayList7.add(vn5Var2.u);
                        }
                        vn5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        wn5 wn5Var = (wn5) arrayList7.get(i7);
                        vn5 vn5Var3 = wn5Var.c;
                        if (vn5Var3.m == 1) {
                            ho5Var.q.c(wn5Var);
                        } else {
                            bx2 bx2Var = ho5Var.p;
                            boolean z3 = vn5Var3.a;
                            if (!z3) {
                                bx2Var.getClass();
                                wn5Var = new hp3(z3 ? 1 : 0, wn5Var);
                            }
                            ((gp3) bx2Var.b).execute(wn5Var);
                        }
                    }
                    break;
                }
                break;
            case 27:
                ((wn5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            case 28:
                ys5 ys5Var = (ys5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str8 = (String) obj;
                if (!ys5Var.N) {
                    ys5Var.f.setText(tL_langPackString.value);
                    ce7.e1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
            default:
                et5 et5Var = (et5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (et5Var.h) {
                    et5Var.d = arrayList8;
                    et5Var.e = arrayList9;
                    et5Var.f();
                    et5Var.n.r.e(false, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ of4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ of4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.d = obj;
        this.c = tLObject;
        this.b = obj2;
    }
}
