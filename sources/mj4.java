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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, jmc jmcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = jmcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r4v55, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r5v21, types: [ur3] */
    /* JADX WARN: Type inference failed for: r5v24 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        q8d q8dVar;
        int i3;
        byte b = 15;
        byte b2 = 3;
        byte b3 = 2;
        Bitmap bitmap = null;
        r7 = null;
        r7 = null;
        r7 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        switch (this.a) {
            case 0:
                pj4 pj4Var = (pj4) this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                sj4 sj4Var = pj4Var.K;
                int[] iArr3 = sj4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!sj4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, sj4Var.g(!pj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = pj4Var.V;
                if (i4 != 0 && (i = pj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i) << 2);
                    GLES20.glReadPixels(0, 0, pj4Var.V, pj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(pj4Var.V, pj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 1:
                fl4 fl4Var = (fl4) this.b;
                de deVar = (de) this.c;
                ni7 ni7Var = (ni7) this.d;
                FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(ni7Var);
                wl7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new xe7(messagesStorage, ni7Var, (byte) 26));
                break;
            case 2:
                kr4 kr4Var = (kr4) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                kr4Var.q2 = -1;
                e41 I = m41.b0(eVar).I(R.raw.ic_delete, fi6.a0(null, null, 2131750617, kr4Var.T1), fi6.G(arrayList.size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                kr4Var.r2 = true;
                kr4Var.dismiss();
                kr4Var.n1.getMessagesController().i2(kr4Var.P1);
                break;
            case 3:
                kr4 kr4Var2 = (kr4) this.b;
                kr4Var2.q2 = kr4Var2.n1.getConnectionsManager().sendRequest((TLObject) this.c, new lz3(kr4Var2, (Pair) this.d, (byte) 6));
                break;
            case 4:
                ux4 ux4Var = (ux4) this.b;
                Object obj = this.c;
                String str = (String) this.d;
                float f = ux4Var.L;
                if (obj != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj instanceof qu6) {
                        qu6 qu6Var = (qu6) obj;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        ux4Var.c(qu6Var, options);
                        whb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = ux4Var.c(qu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (qu6Var.T == 0 && qu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = bue.b(c, true);
                                qu6Var.T = iArr2[0];
                                qu6Var.U = iArr2[1];
                            } else {
                                int i5 = qu6Var.T;
                                if (i5 != 0 && (i2 = qu6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj instanceof whb) || (file = ((whb) obj).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        whb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                bm.f3(new mj4((Object) ux4Var, (Object) str, (Object) pair, (byte) 5));
                break;
            case 5:
                ux4 ux4Var2 = (ux4) this.b;
                String str2 = (String) this.c;
                Pair pair2 = (Pair) this.d;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        ux4.g0.put(str2, bitmap2);
                        HashMap hashMap = ux4.f0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, ux4Var2.S)) {
                        ux4Var2.a = bitmap2;
                        ?? r0 = ux4Var2.d;
                        if (iArr4 == null) {
                            r0.setShader(null);
                            ux4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            ux4Var2.e = linearGradient;
                            r0.setShader(linearGradient);
                        }
                        ux4Var2.h();
                        ux4Var2.invalidate();
                        break;
                    } else {
                        ux4.d(str2);
                        break;
                    }
                }
                break;
            case 6:
                xx4 xx4Var = (xx4) this.b;
                TLObject tLObject = (TLObject) this.c;
                ij7 ij7Var = (ij7) this.d;
                xx4Var.r = true;
                xx4Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    ij7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ij7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    wl7.a0(xx4Var.x.a).p1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    xx4Var.E();
                    break;
                }
                break;
            case 7:
                ((im1) this.c).o(((e05) this.b).a, ((TLRPC.TL_messageActionGiftCode) this.d).slug);
                break;
            case 8:
                r25 r25Var = (r25) this.b;
                String str3 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (TextUtils.equals(r25Var.g2, str3)) {
                    r25Var.h2 = -1;
                    r25Var.b2.clear();
                    r25Var.c2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        ij7 s1 = ij7.s1(r25Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        r25Var.T0(tL_contacts_found.my_results, hashSet);
                        r25Var.T0(tL_contacts_found.results, hashSet);
                    }
                    r25Var.e2.O(true);
                    break;
                }
                break;
            case 9:
                c cVar = (c) this.b;
                String str4 = (String) this.c;
                p85 p85Var = (p85) this.d;
                if (cVar.R.get(str4) == p85Var) {
                    p85Var.e = true;
                    ArrayList arrayList2 = p85Var.f;
                    cVar.C0(p85Var);
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = arrayList2.get(i6);
                        i6++;
                        ((qmc) obj2).a(p85Var);
                    }
                    arrayList2.clear();
                    cVar.W();
                    break;
                }
                break;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) this.b;
                Exception exc = (Exception) this.c;
                jmc jmcVar = (jmc) this.d;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str5 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str5 = exc.getMessage();
                    }
                    jmcVar.a(null, str5);
                    break;
                } else {
                    c.S("proof done");
                    jmcVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 11:
                xa5 xa5Var = (xa5) this.b;
                sm3 sm3Var = (sm3) this.c;
                String str6 = (String) this.d;
                xa5Var.f = false;
                sm3Var.a(str6);
                break;
            case 12:
                cb5 cb5Var = (cb5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                qmc qmcVar = (qmc) this.d;
                cb5Var.getClass();
                g82 g82Var = new g82(qmcVar, b3);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (cb5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        rd rdVar = new rd(cb5Var, tonconnectsession, g82Var, (byte) 22);
                        if (tonconnectsession.closed) {
                            rdVar.a(null);
                            break;
                        } else {
                            cb5Var.b.E0(new mj4(cb5Var, rdVar, tonconnectsession, b));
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
                break;
            case 13:
                ((xg2) this.b).a((TL_wallet.inputTonConnectOauthSession) this.c, (String) this.d);
                break;
            case 14:
                nl3 nl3Var = (nl3) this.b;
                ya5 ya5Var = (ya5) this.c;
                o61 o61Var = (o61) this.d;
                if (!nl3Var.canScrollVertically(1)) {
                    ya5Var.p = true;
                }
                o61Var.setEnabled((!ya5Var.p || ya5Var.m || ya5Var.n) ? false : true);
                break;
            case 15:
                cb5 cb5Var2 = (cb5) this.b;
                rd rdVar2 = (rd) this.c;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.d;
                c cVar2 = cb5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                if (y != null && bArr != null) {
                    cVar2.F(true, false, false, new xn1(cb5Var2, rdVar2, tonconnectsession2, y, bArr, (byte) 5));
                    break;
                } else {
                    rdVar2.a("Wallet is not ready");
                    break;
                }
            case 16:
                cb5 cb5Var3 = (cb5) this.b;
                xa5 xa5Var2 = (xa5) this.c;
                qa5 qa5Var = (qa5) this.d;
                cb5Var3.getClass();
                sm3 sm3Var2 = new sm3(qa5Var, b);
                TL_wallet.tonConnectSession tonconnectsession3 = xa5Var2.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (xa5Var2.f) {
                        sm3Var2.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        xa5Var2.f = true;
                        cb5Var3.b.E0(new kp1(cb5Var3, xa5Var2, sm3Var2, tonconnectsession3, (byte) 29));
                        break;
                    }
                } else {
                    sm3Var2.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 17:
                pu puVar = (pu) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ob5 ob5Var = (ob5) this.d;
                rb5.a.remove(puVar);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(fi6.M0(2131742416, null));
                    ob5Var.a();
                    break;
                }
                break;
            case 18:
                qb5 qb5Var = (qb5) this.b;
                o61 o61Var2 = (o61) this.c;
                o61 o61Var3 = (o61) this.d;
                boolean a = qb5Var.a();
                o61Var2.setEnabled((a || qb5Var.d) ? false : true);
                o61Var3.setEnabled((a || qb5Var.d) ? false : true);
                break;
            case 19:
                vb5 vb5Var = (vb5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (tL_error != null) {
                    vb5Var.a.b(false);
                    m41.e0(tL_error);
                    break;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    vb5Var.a.b(false);
                    c4c.x(null, 2131743437, m41.b0(vb5Var), null);
                    break;
                } else {
                    vb5Var.finishFragment();
                    break;
                }
            case 20:
                uh5 uh5Var = (uh5) this.b;
                tg5 tg5Var = (tg5) this.c;
                tg5 tg5Var2 = (tg5) this.d;
                ValueAnimator valueAnimator = uh5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                tg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new sh5(uh5Var, tg5Var, b2)).setDuration(100L).start();
                if (tg5Var2 != null) {
                    tg5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new rg5(tg5Var2, b2)).start();
                    break;
                }
                break;
            case 21:
                xi5 xi5Var = (xi5) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                zi5 zi5Var = xi5Var.J;
                m4a m4aVar = xi5Var.f;
                if (xi5Var.n) {
                    xi5Var.h = null;
                    xi5Var.d = arrayList3;
                    xi5Var.e = arrayList4;
                    m4aVar.f(arrayList3, null);
                    zi5Var.v0(xi5Var.I);
                    xi5Var.f();
                    if (xi5Var.n && !m4aVar.e() && xi5Var.b() == 0) {
                        zi5Var.s.e(false, true);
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
                    if (ln0.n(w11Var.c, str7) || ((q8dVar = w11Var.d) != null && (ln0.n(q8dVar.c, str7) || ln0.n(w11Var.d.d, str7)))) {
                        arrayList6.add(w11Var);
                    }
                }
                bm.f3(new pj5(ln0Var, arrayList6, b2));
                break;
            case 23:
                zs5 zs5Var = (zs5) this.b;
                String str8 = (String) this.c;
                ef4 ef4Var = (ef4) this.d;
                pt5 pt5Var = zs5Var.b;
                HashMap hashMap2 = pt5Var.h;
                ?? r4 = pt5Var.i;
                dt5 dt5Var = (dt5) hashMap2.remove(str8);
                if (dt5Var != null) {
                    ArrayList arrayList7 = dt5Var.v;
                    pt5Var.g.remove(str8);
                    ArrayList arrayList8 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        String str9 = (String) dt5Var.x.get(i8);
                        String str10 = (String) dt5Var.y.get(i8);
                        int intValue = ((Integer) dt5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList7.get(i8);
                        int intValue2 = ((Integer) dt5Var.w.get(i8)).intValue();
                        dt5 dt5Var2 = (dt5) r4.get(str9);
                        if (dt5Var2 == null) {
                            dt5Var2 = new dt5(pt5Var);
                            dt5Var2.a = dt5Var.a;
                            dt5Var2.h = dt5Var.h;
                            dt5Var2.o = dt5Var.o;
                            dt5Var2.p = ef4Var.e();
                            dt5Var2.j = dt5Var.j;
                            dt5Var2.c = dt5Var.c;
                            dt5Var2.d = str9;
                            dt5Var2.i = dt5Var.i;
                            dt5Var2.m = intValue;
                            dt5Var2.g = dt5Var.g;
                            dt5Var2.r = dt5Var.r;
                            dt5Var2.u = new et5(pt5Var, dt5Var2);
                            dt5Var2.f = str10;
                            dt5Var2.l = dt5Var.l;
                            dt5Var2.n = dt5Var.n;
                            r4.put(str9, dt5Var2);
                            pt5Var.j.add(pt5.j(str9));
                            arrayList8.add(dt5Var2.u);
                        }
                        dt5Var2.a(imageReceiver, str9, str10, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList8.size(); i9++) {
                        et5 et5Var = (et5) arrayList8.get(i9);
                        dt5 dt5Var3 = et5Var.c;
                        if (dt5Var3.m == 1) {
                            pt5Var.q.b(et5Var);
                        } else {
                            jz2 jz2Var = pt5Var.p;
                            boolean z = dt5Var3.a;
                            if (!z) {
                                jz2Var.getClass();
                                et5Var = new ur3(z ? 1 : 0, et5Var);
                            }
                            ((tr3) jz2Var.b).execute(et5Var);
                        }
                    }
                    break;
                }
                break;
            case 24:
                ((et5) this.b).c.c((Drawable) this.c, (String) this.d);
                break;
            case 25:
                gy5 gy5Var = (gy5) this.b;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) this.c;
                String str11 = (String) this.d;
                if (!gy5Var.N) {
                    gy5Var.f.setText(tL_langPackString.value);
                    ij7.e1().edit().putString("language_showed2", str11.toLowerCase()).apply();
                    break;
                }
                break;
            case 26:
                ny5 ny5Var = (ny5) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                if (ny5Var.h) {
                    ny5Var.d = arrayList9;
                    ny5Var.e = arrayList10;
                    ny5Var.f();
                    ny5Var.n.r.e(false, true);
                    break;
                }
                break;
            case 27:
                jz5 jz5Var = (jz5) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar2 = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar2.presentFragment(new ProfileActivity(bundle, null));
                jz5Var.b2 = true;
                break;
            case 28:
                dz5 dz5Var = (dz5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ez5 ez5Var = dz5Var.a;
                if (tL_error2 == null) {
                    boolean z2 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    jz5 jz5Var2 = ez5Var.c;
                    if (z2) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = jz5Var2.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (jz5Var2.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            break;
                        }
                    } else {
                        TLRPC.ChatFull chatFull2 = jz5Var2.j1;
                        if (chatFull2 != null) {
                            int i10 = chatFull2.invitesCount - 1;
                            chatFull2.invitesCount = i10;
                            if (i10 < 0) {
                                chatFull2.invitesCount = 0;
                            }
                            wl7.a0(jz5Var2.a).z1(jz5Var2.j1.invitesCount, jz5Var2.W1);
                        }
                        yg1 yg1Var = jz5Var2.Z1;
                        if (yg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = jz5Var2.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            ih1 ih1Var = yg1Var.a;
                            ArrayList arrayList11 = ih1Var.q0;
                            int size2 = arrayList11.size();
                            tL_chatInviteExported2.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = wkc.h(ih1Var.getAccountInstance().a).n;
                            i3 = ((e) ih1Var).currentAccount;
                            if (new xa7(i3, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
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
                uz5 uz5Var = (uz5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                if (tL_error3 == null) {
                    uz5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject5;
                    TLRPC.ChatFull N0 = ij7.s1(uz5Var.a).N0(uz5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = uz5Var.p2;
                    }
                    if (uz5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", uz5Var.p2.link));
                        m41.j(uz5Var.g2).j();
                        uz5Var.dismiss();
                    }
                }
                uz5Var.o2 = false;
                break;
        }
    }

    public /* synthetic */ mj4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
