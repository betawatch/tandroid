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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ug4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, lhc lhcVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = lhcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v83, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r5v7, types: [eq3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        o3d o3dVar;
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
                yg4 yg4Var = (yg4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = yg4Var.n1;
                mh4.w0((TLRPC.TL_error) obj2, eVar, new p31(yg4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    fg7.e1().edit().putBoolean("n_0", true).apply();
                    yg4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new ig4(yg4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    break;
                }
                break;
            case 1:
                gh4 gh4Var = (gh4) obj3;
                eh4 eh4Var = (eh4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    p31.b0(gh4Var.a).t(ve6.M0(2131743526, null), null).j();
                    gl.r(eh4Var);
                    break;
                }
                break;
            case 2:
                rh4 rh4Var = (rh4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                vh4 vh4Var = rh4Var.K;
                int[] iArr3 = vh4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!vh4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, vh4Var.g(!rh4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i3 = rh4Var.V;
                if (i3 != 0 && (i = rh4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i3 * i) << 2);
                    GLES20.glReadPixels(0, 0, rh4Var.V, rh4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(rh4Var.V, rh4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 3:
                hd hdVar = (hd) obj2;
                lf7 lf7Var = (lf7) obj;
                FiltersSetupActivity filtersSetupActivity = ((jj4) obj3).e;
                if (hdVar != null) {
                    try {
                        hdVar.dismiss();
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().s4(lf7Var);
                vi7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new dc7(messagesStorage, lf7Var, (byte) 20));
                break;
            case 4:
                pp4 pp4Var = (pp4) obj3;
                pp4Var.q2 = -1;
                h31 I = p31.b0((e) obj2).I(R.raw.ic_delete, ve6.a0(null, null, 2131750615, pp4Var.T1), ve6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                pp4Var.r2 = true;
                pp4Var.dismiss();
                pp4Var.n1.getMessagesController().i2(pp4Var.P1);
                break;
            case 5:
                pp4 pp4Var2 = (pp4) obj3;
                pp4Var2.q2 = pp4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new wx3(pp4Var2, (Pair) obj2, (byte) 6));
                break;
            case 6:
                vv4 vv4Var = (vv4) obj3;
                String str = (String) obj;
                float f = vv4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(gl.q.x / 3.0f, gl.M(330.0f));
                    if (obj2 instanceof sr6) {
                        sr6 sr6Var = (sr6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        vv4Var.c(sr6Var, options);
                        cdb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = vv4Var.c(sr6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (sr6Var.T == 0 && sr6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = zoe.b(c, true);
                                sr6Var.T = iArr2[0];
                                sr6Var.U = iArr2[1];
                            } else {
                                int i4 = sr6Var.T;
                                if (i4 != 0 && (i2 = sr6Var.U) != 0) {
                                    iArr2 = new int[]{i4, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof cdb) || (file = ((cdb) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        cdb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                gl.d3(new ug4((Object) vv4Var, (Object) str, (Object) pair, (byte) 7));
                break;
            case 7:
                vv4 vv4Var2 = (vv4) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        vv4.g0.put(str2, bitmap2);
                        HashMap hashMap = vv4.f0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, vv4Var2.S)) {
                        vv4Var2.a = bitmap2;
                        ?? r1 = vv4Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            vv4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            vv4Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        vv4Var2.h();
                        vv4Var2.invalidate();
                        break;
                    } else {
                        vv4.d(str2);
                        break;
                    }
                }
                break;
            case 8:
                yv4 yv4Var = (yv4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                fg7 fg7Var = (fg7) obj2;
                yv4Var.r = true;
                yv4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    fg7Var.j4(tL_contacts_resolvedPeer.users, false);
                    fg7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    vi7.a0(yv4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    yv4Var.E();
                    break;
                }
                break;
            case 9:
                qz4 qz4Var = (qz4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(qz4Var.g2, (String) obj2)) {
                    qz4Var.h2 = -1;
                    qz4Var.b2.clear();
                    qz4Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        fg7 s1 = fg7.s1(qz4Var.a);
                        s1.j4(tL_contacts_found.users, false);
                        s1.c4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        qz4Var.T0(tL_contacts_found.my_results, hashSet);
                        qz4Var.T0(tL_contacts_found.results, hashSet);
                    }
                    qz4Var.e2.O(true);
                    break;
                }
                break;
            case 10:
                n05 n05Var = (n05) obj3;
                lh9 lh9Var = (lh9) obj2;
                ix5 ix5Var = (ix5) obj;
                t15 t15Var = n05Var.z2;
                if (t15Var == null) {
                    n05Var.O();
                    t15Var = new t15(n05Var.X0, hzd.l(n05Var.H0), n05Var.H0, gl.M(6.0f));
                    n05Var.z2 = t15Var;
                }
                if (!t15Var.f(lh9Var, lh9Var.getContent(), false, n05Var.O(), ix5Var)) {
                    ix5Var.c0();
                    break;
                }
                break;
            case 11:
                c cVar = (c) obj3;
                l55 l55Var = (l55) obj;
                if (cVar.Q.get((String) obj2) == l55Var) {
                    l55Var.e = true;
                    ArrayList arrayList = l55Var.f;
                    cVar.B0(l55Var);
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList.get(i5);
                        i5++;
                        ((shc) obj4).a(l55Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    break;
                }
                break;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                lhc lhcVar = (lhc) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    lhcVar.a(null, str3);
                    break;
                } else {
                    c.S("proof done");
                    lhcVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 13:
                ((t75) obj3).f = false;
                ((dl3) obj2).a((String) obj);
                break;
            case 14:
                y75 y75Var = (y75) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                y75Var.getClass();
                n72 n72Var = new n72((shc) obj, b2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (y75Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        et etVar = new et(y75Var, tonconnectsession, n72Var, (byte) 21);
                        if (tonconnectsession.closed) {
                            etVar.a(null);
                            break;
                        } else {
                            y75Var.b.D0(new ug4((Object) y75Var, (Object) etVar, (Object) tonconnectsession, (byte) 17));
                            break;
                        }
                    } else {
                        n72Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    n72Var.a("Missing TON Connect session data");
                    break;
                }
            case 15:
                ((tf2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                break;
            case 16:
                u75 u75Var = (u75) obj2;
                o51 o51Var = (o51) obj;
                if (!((yj3) obj3).canScrollVertically(1)) {
                    u75Var.p = true;
                }
                o51Var.setEnabled((!u75Var.p || u75Var.m || u75Var.n) ? false : true);
                break;
            case 17:
                y75 y75Var2 = (y75) obj3;
                et etVar2 = (et) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = y75Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                if (y != null && bArr != null) {
                    cVar2.F(true, false, false, new dn1(y75Var2, etVar2, tonconnectsession2, y, bArr, (byte) 5));
                    break;
                } else {
                    etVar2.a("Wallet is not ready");
                    break;
                }
            case 18:
                y75 y75Var3 = (y75) obj3;
                t75 t75Var = (t75) obj2;
                y75Var3.getClass();
                dl3 dl3Var = new dl3((m75) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = t75Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (t75Var.f) {
                        dl3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        t75Var.f = true;
                        y75Var3.b.D0(new po1(y75Var3, t75Var, dl3Var, tonconnectsession3, (byte) 28));
                        break;
                    }
                } else {
                    dl3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                j85 j85Var = (j85) obj;
                m85.a.remove((qt) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    p31.c0(ve6.M0(2131742509, null));
                    j85Var.a();
                    break;
                }
                break;
            case 20:
                l85 l85Var = (l85) obj3;
                o51 o51Var2 = (o51) obj2;
                o51 o51Var3 = (o51) obj;
                boolean a = l85Var.a();
                o51Var2.setEnabled((a || l85Var.d) ? false : true);
                o51Var3.setEnabled((a || l85Var.d) ? false : true);
                break;
            case 21:
                p85 p85Var = (p85) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    p85Var.a.b(false);
                    p31.e0(tL_error);
                    break;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    p85Var.a.b(false);
                    nsb.y(null, 2131743526, p31.b0(p85Var), null);
                    break;
                } else {
                    p85Var.finishFragment();
                    break;
                }
            case 22:
                ne5 ne5Var = (ne5) obj3;
                ld5 ld5Var = (ld5) obj2;
                ld5 ld5Var2 = (ld5) obj;
                ValueAnimator valueAnimator = ne5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                byte b3 = 3;
                ld5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new le5(ne5Var, ld5Var, b3)).setDuration(100L).start();
                if (ld5Var2 != null) {
                    ld5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new jd5(ld5Var2, b3)).start();
                    break;
                }
                break;
            case 23:
                qf5 qf5Var = (qf5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                sf5 sf5Var = qf5Var.J;
                l0a l0aVar = qf5Var.f;
                if (qf5Var.n) {
                    qf5Var.h = null;
                    qf5Var.d = arrayList2;
                    qf5Var.e = arrayList3;
                    l0aVar.f(arrayList2, null);
                    sf5Var.t0(qf5Var.I);
                    qf5Var.f();
                    if (qf5Var.n && !l0aVar.e() && qf5Var.b() == 0) {
                        sf5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 24:
                nm0 nm0Var = (nm0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    z01 z01Var = (z01) arrayList4.get(i6);
                    if (nm0.n(z01Var.c, str4) || ((o3dVar = z01Var.d) != null && (nm0.n(o3dVar.c, str4) || nm0.n(z01Var.d.d, str4)))) {
                        arrayList5.add(z01Var);
                    }
                }
                gl.d3(new oh4(nm0Var, arrayList5, (byte) 29));
                break;
            case 25:
                String str5 = (String) obj2;
                fd4 fd4Var = (fd4) obj;
                iq5 iq5Var = ((sp5) obj3).b;
                HashMap hashMap2 = iq5Var.h;
                ?? r2 = iq5Var.i;
                wp5 wp5Var = (wp5) hashMap2.remove(str5);
                if (wp5Var != null) {
                    ArrayList arrayList6 = wp5Var.v;
                    iq5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) wp5Var.x.get(i7);
                        String str7 = (String) wp5Var.y.get(i7);
                        int intValue = ((Integer) wp5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) wp5Var.w.get(i7)).intValue();
                        wp5 wp5Var2 = (wp5) r2.get(str6);
                        if (wp5Var2 == null) {
                            wp5Var2 = new wp5(iq5Var);
                            wp5Var2.a = wp5Var.a;
                            wp5Var2.h = wp5Var.h;
                            wp5Var2.o = wp5Var.o;
                            wp5Var2.p = fd4Var.e();
                            wp5Var2.j = wp5Var.j;
                            wp5Var2.c = wp5Var.c;
                            wp5Var2.d = str6;
                            wp5Var2.i = wp5Var.i;
                            wp5Var2.m = intValue;
                            wp5Var2.g = wp5Var.g;
                            wp5Var2.r = wp5Var.r;
                            wp5Var2.u = new xp5(iq5Var, wp5Var2);
                            wp5Var2.f = str7;
                            wp5Var2.l = wp5Var.l;
                            wp5Var2.n = wp5Var.n;
                            r2.put(str6, wp5Var2);
                            iq5Var.j.add(iq5.j(str6));
                            arrayList7.add(wp5Var2.u);
                        }
                        wp5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        xp5 xp5Var = (xp5) arrayList7.get(i8);
                        wp5 wp5Var3 = xp5Var.c;
                        if (wp5Var3.m == 1) {
                            iq5Var.q.c(xp5Var);
                        } else {
                            wx2 wx2Var = iq5Var.p;
                            boolean z = wp5Var3.a;
                            if (!z) {
                                wx2Var.getClass();
                                xp5Var = new eq3(z ? 1 : 0, xp5Var);
                            }
                            ((dq3) wx2Var.b).execute(xp5Var);
                        }
                    }
                    break;
                }
                break;
            case 26:
                ((xp5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            case 27:
                zu5 zu5Var = (zu5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str8 = (String) obj;
                if (!zu5Var.N) {
                    zu5Var.f.setText(tL_langPackString.value);
                    fg7.e1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
            case 28:
                gv5 gv5Var = (gv5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (gv5Var.h) {
                    gv5Var.d = arrayList8;
                    gv5Var.e = arrayList9;
                    gv5Var.f();
                    gv5Var.n.r.e(false, true);
                    break;
                }
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((dw5) obj3).b2 = true;
                break;
        }
    }

    public /* synthetic */ ug4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ug4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }
}
