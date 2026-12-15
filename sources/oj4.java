// default package

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, qmc qmcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = qmcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r4v50, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r5v16, types: [wr3] */
    /* JADX WARN: Type inference failed for: r7v31 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        z8d z8dVar;
        int i3;
        byte b = 3;
        byte b2 = 2;
        Bitmap bitmap = null;
        r6 = null;
        r6 = null;
        r6 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        switch (this.a) {
            case 0:
                rj4 rj4Var = (rj4) this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                uj4 uj4Var = rj4Var.K;
                int[] iArr3 = uj4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!uj4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, uj4Var.g(!rj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = rj4Var.V;
                if (i4 != 0 && (i = rj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i) << 2);
                    GLES20.glReadPixels(0, 0, rj4Var.V, rj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(rj4Var.V, rj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 1:
                hl4 hl4Var = (hl4) this.b;
                de deVar = (de) this.c;
                qi7 qi7Var = (qi7) this.d;
                FiltersSetupActivity filtersSetupActivity = hl4Var.e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(qi7Var);
                zl7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new af7(messagesStorage, qi7Var, (byte) 27));
                break;
            case 2:
                mr4 mr4Var = (mr4) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                mr4Var.q2 = -1;
                e41 I = m41.b0(eVar).I(R.raw.ic_delete, hi6.a0(null, null, 2131750617, mr4Var.T1), hi6.G(arrayList.size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                mr4Var.r2 = true;
                mr4Var.dismiss();
                mr4Var.n1.getMessagesController().i2(mr4Var.P1);
                break;
            case 3:
                mr4 mr4Var2 = (mr4) this.b;
                mr4Var2.q2 = mr4Var2.n1.getConnectionsManager().sendRequest((TLObject) this.c, new nz3(mr4Var2, (Pair) this.d, (byte) 6));
                break;
            case 4:
                wx4 wx4Var = (wx4) this.b;
                Object obj = this.c;
                String str = (String) this.d;
                float f = wx4Var.L;
                if (obj != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj instanceof tu6) {
                        tu6 tu6Var = (tu6) obj;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        wx4Var.c(tu6Var, options);
                        dib.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = wx4Var.c(tu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (tu6Var.T == 0 && tu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = lue.b(c, true);
                                tu6Var.T = iArr2[0];
                                tu6Var.U = iArr2[1];
                            } else {
                                int i5 = tu6Var.T;
                                if (i5 != 0 && (i2 = tu6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj instanceof dib) || (file = ((dib) obj).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        dib.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                bm.f3(new oj4((Object) wx4Var, (Object) str, (Object) pair, (byte) 5));
                break;
            case 5:
                wx4 wx4Var2 = (wx4) this.b;
                String str2 = (String) this.c;
                Pair pair2 = (Pair) this.d;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        wx4.g0.put(str2, bitmap2);
                        HashMap hashMap = wx4.f0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, wx4Var2.S)) {
                        wx4Var2.a = bitmap2;
                        ?? r0 = wx4Var2.d;
                        if (iArr4 == null) {
                            r0.setShader(null);
                            wx4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            wx4Var2.e = linearGradient;
                            r0.setShader(linearGradient);
                        }
                        wx4Var2.h();
                        wx4Var2.invalidate();
                        break;
                    } else {
                        wx4.d(str2);
                        break;
                    }
                }
                break;
            case 6:
                zx4 zx4Var = (zx4) this.b;
                TLObject tLObject = (TLObject) this.c;
                lj7 lj7Var = (lj7) this.d;
                zx4Var.r = true;
                zx4Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    lj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    lj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    zl7.a0(zx4Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    zx4Var.E();
                    break;
                }
                break;
            case 7:
                ((im1) this.c).o(((g05) this.b).a, ((TLRPC.TL_messageActionGiftCode) this.d).slug);
                break;
            case 8:
                t25 t25Var = (t25) this.b;
                String str3 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (TextUtils.equals(t25Var.g2, str3)) {
                    t25Var.h2 = -1;
                    t25Var.b2.clear();
                    t25Var.c2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        lj7 s1 = lj7.s1(t25Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        t25Var.T0(tL_contacts_found.my_results, hashSet);
                        t25Var.T0(tL_contacts_found.results, hashSet);
                    }
                    t25Var.e2.O(true);
                    break;
                }
                break;
            case 9:
                c cVar = (c) this.b;
                String str4 = (String) this.c;
                r85 r85Var = (r85) this.d;
                if (cVar.R.get(str4) == r85Var) {
                    r85Var.e = true;
                    ArrayList arrayList2 = r85Var.f;
                    cVar.C0(r85Var);
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = arrayList2.get(i6);
                        i6++;
                        ((xmc) obj2).a(r85Var);
                    }
                    arrayList2.clear();
                    cVar.W();
                    break;
                }
                break;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) this.b;
                Exception exc = (Exception) this.c;
                qmc qmcVar = (qmc) this.d;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str5 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str5 = exc.getMessage();
                    }
                    qmcVar.a(null, str5);
                    break;
                } else {
                    c.S("proof done");
                    qmcVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 11:
                za5 za5Var = (za5) this.b;
                bi3 bi3Var = (bi3) this.c;
                String str6 = (String) this.d;
                za5Var.f = false;
                bi3Var.a(str6);
                break;
            case 12:
                eb5 eb5Var = (eb5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                xmc xmcVar = (xmc) this.d;
                eb5Var.getClass();
                g82 g82Var = new g82(xmcVar, b2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (eb5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        rd rdVar = new rd(eb5Var, tonconnectsession, g82Var, (byte) 22);
                        if (tonconnectsession.closed) {
                            rdVar.a(null);
                            break;
                        } else {
                            eb5Var.b.E0(new oj4((Object) eb5Var, (Object) rdVar, (Object) tonconnectsession, (byte) 15));
                            break;
                        }
                    } else {
                        g82Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    g82Var.a("Missing TON Connect session data");
                    break;
                }
            case 13:
                ((xg2) this.b).a((TL_wallet.inputTonConnectOauthSession) this.c, (String) this.d);
                break;
            case 14:
                ol3 ol3Var = (ol3) this.b;
                ab5 ab5Var = (ab5) this.c;
                o61 o61Var = (o61) this.d;
                if (!ol3Var.canScrollVertically(1)) {
                    ab5Var.p = true;
                }
                o61Var.setEnabled((!ab5Var.p || ab5Var.m || ab5Var.n) ? false : true);
                break;
            case 15:
                eb5 eb5Var2 = (eb5) this.b;
                rd rdVar2 = (rd) this.c;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.d;
                c cVar2 = eb5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                if (y != null && bArr != null) {
                    cVar2.F(true, false, false, new xn1(eb5Var2, rdVar2, tonconnectsession2, y, bArr, (byte) 5));
                    break;
                } else {
                    rdVar2.a("Wallet is not ready");
                    break;
                }
            case 16:
                eb5 eb5Var3 = (eb5) this.b;
                za5 za5Var2 = (za5) this.c;
                sa5 sa5Var = (sa5) this.d;
                eb5Var3.getClass();
                bi3 bi3Var2 = new bi3(sa5Var, (byte) 16);
                TL_wallet.tonConnectSession tonconnectsession3 = za5Var2.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (za5Var2.f) {
                        bi3Var2.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        za5Var2.f = true;
                        eb5Var3.b.E0(new kp1(eb5Var3, za5Var2, bi3Var2, tonconnectsession3, (byte) 29));
                        break;
                    }
                } else {
                    bi3Var2.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 17:
                pu puVar = (pu) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qb5 qb5Var = (qb5) this.d;
                tb5.a.remove(puVar);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(hi6.M0(2131742416, null));
                    qb5Var.a();
                    break;
                }
                break;
            case 18:
                sb5 sb5Var = (sb5) this.b;
                o61 o61Var2 = (o61) this.c;
                o61 o61Var3 = (o61) this.d;
                boolean a = sb5Var.a();
                o61Var2.setEnabled((a || sb5Var.d) ? false : true);
                o61Var3.setEnabled((a || sb5Var.d) ? false : true);
                break;
            case 19:
                xb5 xb5Var = (xb5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (tL_error != null) {
                    xb5Var.a.b(false);
                    m41.e0(tL_error);
                    break;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    xb5Var.a.b(false);
                    j4c.x(null, 2131743437, m41.b0(xb5Var), null);
                    break;
                } else {
                    xb5Var.finishFragment();
                    break;
                }
            case 20:
                wh5 wh5Var = (wh5) this.b;
                vg5 vg5Var = (vg5) this.c;
                vg5 vg5Var2 = (vg5) this.d;
                ValueAnimator valueAnimator = wh5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                vg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new uh5(wh5Var, vg5Var, b)).setDuration(100L).start();
                if (vg5Var2 != null) {
                    vg5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new tg5(vg5Var2, b)).start();
                    break;
                }
                break;
            case 21:
                zi5 zi5Var = (zi5) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                bj5 bj5Var = zi5Var.J;
                p4a p4aVar = zi5Var.f;
                if (zi5Var.n) {
                    zi5Var.h = null;
                    zi5Var.d = arrayList3;
                    zi5Var.e = arrayList4;
                    p4aVar.f(arrayList3, null);
                    bj5Var.v0(zi5Var.I);
                    zi5Var.f();
                    if (zi5Var.n && !p4aVar.e() && zi5Var.b() == 0) {
                        bj5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 22:
                ln0 ln0Var = (ln0) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                String str7 = (String) this.d;
                ArrayList arrayList6 = new ArrayList();
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    w11 w11Var = (w11) arrayList5.get(i7);
                    if (ln0.n(w11Var.c, str7) || ((z8dVar = w11Var.d) != null && (ln0.n(z8dVar.c, str7) || ln0.n(w11Var.d.d, str7)))) {
                        arrayList6.add(w11Var);
                    }
                }
                bm.f3(new rj5(ln0Var, arrayList6, b));
                break;
            case 23:
                bt5 bt5Var = (bt5) this.b;
                String str8 = (String) this.c;
                gf4 gf4Var = (gf4) this.d;
                rt5 rt5Var = bt5Var.b;
                HashMap hashMap2 = rt5Var.h;
                ?? r4 = rt5Var.i;
                ft5 ft5Var = (ft5) hashMap2.remove(str8);
                if (ft5Var != null) {
                    ArrayList arrayList7 = ft5Var.v;
                    rt5Var.g.remove(str8);
                    ArrayList arrayList8 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        String str9 = (String) ft5Var.x.get(i8);
                        String str10 = (String) ft5Var.y.get(i8);
                        int intValue = ((Integer) ft5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList7.get(i8);
                        int intValue2 = ((Integer) ft5Var.w.get(i8)).intValue();
                        ft5 ft5Var2 = (ft5) r4.get(str9);
                        if (ft5Var2 == null) {
                            ft5Var2 = new ft5(rt5Var);
                            ft5Var2.a = ft5Var.a;
                            ft5Var2.h = ft5Var.h;
                            ft5Var2.o = ft5Var.o;
                            ft5Var2.p = gf4Var.e();
                            ft5Var2.j = ft5Var.j;
                            ft5Var2.c = ft5Var.c;
                            ft5Var2.d = str9;
                            ft5Var2.i = ft5Var.i;
                            ft5Var2.m = intValue;
                            ft5Var2.g = ft5Var.g;
                            ft5Var2.r = ft5Var.r;
                            ft5Var2.u = new gt5(rt5Var, ft5Var2);
                            ft5Var2.f = str10;
                            ft5Var2.l = ft5Var.l;
                            ft5Var2.n = ft5Var.n;
                            r4.put(str9, ft5Var2);
                            rt5Var.j.add(rt5.j(str9));
                            arrayList8.add(ft5Var2.u);
                        }
                        ft5Var2.a(imageReceiver, str9, str10, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList8.size(); i9++) {
                        gt5 gt5Var = (gt5) arrayList8.get(i9);
                        ft5 ft5Var3 = gt5Var.c;
                        if (ft5Var3.m == 1) {
                            rt5Var.q.b(gt5Var);
                        } else {
                            jz2 jz2Var = rt5Var.p;
                            boolean z = ft5Var3.a;
                            if (!z) {
                                jz2Var.getClass();
                                gt5Var = new wr3(z ? 1 : 0, gt5Var);
                            }
                            ((vr3) jz2Var.b).execute(gt5Var);
                        }
                    }
                    break;
                }
                break;
            case 24:
                ((gt5) this.b).c.c((Drawable) this.c, (String) this.d);
                break;
            case 25:
                iy5 iy5Var = (iy5) this.b;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) this.c;
                String str11 = (String) this.d;
                if (!iy5Var.N) {
                    iy5Var.f.setText(tL_langPackString.value);
                    lj7.e1().edit().putString("language_showed2", str11.toLowerCase()).apply();
                    break;
                }
                break;
            case 26:
                py5 py5Var = (py5) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                if (py5Var.h) {
                    py5Var.d = arrayList9;
                    py5Var.e = arrayList10;
                    py5Var.f();
                    py5Var.n.r.e(false, true);
                    break;
                }
                break;
            case 27:
                lz5 lz5Var = (lz5) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar2 = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar2.presentFragment(new ProfileActivity(bundle, null));
                lz5Var.b2 = true;
                break;
            case 28:
                fz5 fz5Var = (fz5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                gz5 gz5Var = fz5Var.a;
                if (tL_error2 == null) {
                    boolean z2 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    lz5 lz5Var2 = gz5Var.c;
                    if (z2) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = lz5Var2.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (lz5Var2.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            break;
                        }
                    } else {
                        TLRPC.ChatFull chatFull2 = lz5Var2.j1;
                        if (chatFull2 != null) {
                            int i10 = chatFull2.invitesCount - 1;
                            chatFull2.invitesCount = i10;
                            if (i10 < 0) {
                                chatFull2.invitesCount = 0;
                            }
                            zl7.a0(lz5Var2.a).A1(lz5Var2.j1.invitesCount, lz5Var2.W1);
                        }
                        yg1 yg1Var = lz5Var2.Z1;
                        if (yg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lz5Var2.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            ih1 ih1Var = yg1Var.a;
                            ArrayList arrayList11 = ih1Var.q0;
                            int size2 = arrayList11.size();
                            tL_chatInviteExported2.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = dlc.h(ih1Var.getAccountInstance().a).n;
                            i3 = ((e) ih1Var).currentAccount;
                            if (new ab7(i3, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
                                ih1Var.P0();
                                int size3 = arrayList11.size() - size2;
                                if (size3 > 0) {
                                    ih1Var.E0.N = true;
                                    fh1 fh1Var = ih1Var.F;
                                    fh1Var.p(fh1Var.h, size3);
                                    ih1Var.Z0();
                                }
                                ih1Var.A0.remove(tL_chatInviteExported2.link);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                wz5 wz5Var = (wz5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                if (tL_error3 == null) {
                    wz5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject5;
                    TLRPC.ChatFull N0 = lj7.s1(wz5Var.a).N0(wz5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = wz5Var.p2;
                    }
                    if (wz5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wz5Var.p2.link));
                        m41.j(wz5Var.g2).j();
                        wz5Var.dismiss();
                    }
                }
                wz5Var.o2 = false;
                break;
        }
    }

    public /* synthetic */ oj4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
