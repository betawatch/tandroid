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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ph4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, jic jicVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = jicVar;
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
        o4d o4dVar;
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
                th4 th4Var = (th4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = th4Var.n1;
                hi4.x0((TLRPC.TL_error) obj2, eVar, new b41(th4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    zg7.e1().edit().putBoolean("n_0", true).apply();
                    th4Var.dismiss();
                    eVar.getMessagesController().j3(true, null);
                    eVar.presentFragment(new dh4(th4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    break;
                }
                break;
            case 1:
                bi4 bi4Var = (bi4) obj3;
                zh4 zh4Var = (zh4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    b41.b0(bi4Var.a).t(pf6.M0(2131743520, null), null).j();
                    ol.r(zh4Var);
                    break;
                }
                break;
            case 2:
                mi4 mi4Var = (mi4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                pi4 pi4Var = mi4Var.K;
                int[] iArr3 = pi4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!pi4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, pi4Var.g(!mi4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i3 = mi4Var.V;
                if (i3 != 0 && (i = mi4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i3 * i) << 2);
                    GLES20.glReadPixels(0, 0, mi4Var.V, mi4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(mi4Var.V, mi4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 3:
                pd pdVar = (pd) obj2;
                fg7 fg7Var = (fg7) obj;
                FiltersSetupActivity filtersSetupActivity = ((dk4) obj3).e;
                if (pdVar != null) {
                    try {
                        pdVar.dismiss();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().r4(fg7Var);
                pj7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new wc7(messagesStorage, fg7Var, (byte) 20));
                break;
            case 4:
                iq4 iq4Var = (iq4) obj3;
                iq4Var.q2 = -1;
                t31 I = b41.b0((e) obj2).I(R.raw.ic_delete, pf6.a0(null, null, 2131750615, iq4Var.T1), pf6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                iq4Var.r2 = true;
                iq4Var.dismiss();
                iq4Var.n1.getMessagesController().i2(iq4Var.P1);
                break;
            case 5:
                iq4 iq4Var2 = (iq4) obj3;
                iq4Var2.q2 = iq4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new py3(iq4Var2, (Pair) obj2, (byte) 6));
                break;
            case 6:
                ow4 ow4Var = (ow4) obj3;
                String str = (String) obj;
                float f = ow4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(ol.q.x / 3.0f, ol.M(330.0f));
                    if (obj2 instanceof ls6) {
                        ls6 ls6Var = (ls6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        ow4Var.c(ls6Var, options);
                        wdb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = ow4Var.c(ls6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (ls6Var.T == 0 && ls6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = zpe.b(c, true);
                                ls6Var.T = iArr2[0];
                                ls6Var.U = iArr2[1];
                            } else {
                                int i4 = ls6Var.T;
                                if (i4 != 0 && (i2 = ls6Var.U) != 0) {
                                    iArr2 = new int[]{i4, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof wdb) || (file = ((wdb) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        wdb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                ol.d3(new ph4((Object) ow4Var, (Object) str, (Object) pair, (byte) 7));
                break;
            case 7:
                ow4 ow4Var2 = (ow4) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        ow4.g0.put(str2, bitmap2);
                        HashMap hashMap = ow4.f0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, ow4Var2.S)) {
                        ow4Var2.a = bitmap2;
                        ?? r1 = ow4Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            ow4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            ow4Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        ow4Var2.h();
                        ow4Var2.invalidate();
                        break;
                    } else {
                        ow4.d(str2);
                        break;
                    }
                }
                break;
            case 8:
                rw4 rw4Var = (rw4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                zg7 zg7Var = (zg7) obj2;
                rw4Var.r = true;
                rw4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    zg7Var.i4(tL_contacts_resolvedPeer.users, false);
                    zg7Var.b4(tL_contacts_resolvedPeer.chats, false);
                    pj7.a0(rw4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    rw4Var.E();
                    break;
                }
                break;
            case 9:
                k05 k05Var = (k05) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(k05Var.g2, (String) obj2)) {
                    k05Var.h2 = -1;
                    k05Var.b2.clear();
                    k05Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        zg7 s1 = zg7.s1(k05Var.a);
                        s1.i4(tL_contacts_found.users, false);
                        s1.b4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        k05Var.T0(tL_contacts_found.my_results, hashSet);
                        k05Var.T0(tL_contacts_found.results, hashSet);
                    }
                    k05Var.e2.O(true);
                    break;
                }
                break;
            case 10:
                h15 h15Var = (h15) obj3;
                bi9 bi9Var = (bi9) obj2;
                cy5 cy5Var = (cy5) obj;
                n25 n25Var = h15Var.z2;
                if (n25Var == null) {
                    h15Var.N();
                    n25Var = new n25(h15Var.X0, i0e.l(h15Var.H0), h15Var.H0, ol.M(6.0f));
                    h15Var.z2 = n25Var;
                }
                if (!n25Var.f(bi9Var, bi9Var.getContent(), false, h15Var.N(), cy5Var)) {
                    cy5Var.c0();
                    break;
                }
                break;
            case 11:
                c cVar = (c) obj3;
                f65 f65Var = (f65) obj;
                if (cVar.Q.get((String) obj2) == f65Var) {
                    f65Var.e = true;
                    ArrayList arrayList = f65Var.f;
                    cVar.B0(f65Var);
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList.get(i5);
                        i5++;
                        ((qic) obj4).a(f65Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    break;
                }
                break;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                jic jicVar = (jic) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    jicVar.a(null, str3);
                    break;
                } else {
                    c.S("proof done");
                    jicVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 13:
                ((n85) obj3).f = false;
                ((wl3) obj2).a((String) obj);
                break;
            case 14:
                s85 s85Var = (s85) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                s85Var.getClass();
                a82 a82Var = new a82((qic) obj, b2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (s85Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        st stVar = new st(s85Var, tonconnectsession, a82Var, (byte) 21);
                        if (tonconnectsession.closed) {
                            stVar.a(null);
                            break;
                        } else {
                            s85Var.b.D0(new ph4((Object) s85Var, (Object) stVar, (Object) tonconnectsession, (byte) 17));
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
                o85 o85Var = (o85) obj2;
                a61 a61Var = (a61) obj;
                if (!((rk3) obj3).canScrollVertically(1)) {
                    o85Var.p = true;
                }
                a61Var.setEnabled((!o85Var.p || o85Var.m || o85Var.n) ? false : true);
                break;
            case 17:
                s85 s85Var2 = (s85) obj3;
                st stVar2 = (st) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = s85Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                if (y != null && bArr != null) {
                    cVar2.F(true, false, false, new qn1(s85Var2, stVar2, tonconnectsession2, y, bArr, (byte) 5));
                    break;
                } else {
                    stVar2.a("Wallet is not ready");
                    break;
                }
            case 18:
                s85 s85Var3 = (s85) obj3;
                n85 n85Var = (n85) obj2;
                s85Var3.getClass();
                wl3 wl3Var = new wl3((g85) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = n85Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (n85Var.f) {
                        wl3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        n85Var.f = true;
                        s85Var3.b.D0(new cp1(s85Var3, n85Var, wl3Var, tonconnectsession3, (byte) 28));
                        break;
                    }
                } else {
                    wl3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                d95 d95Var = (d95) obj;
                g95.a.remove((du) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    b41.c0(pf6.M0(2131742503, null));
                    d95Var.a();
                    break;
                }
                break;
            case 20:
                f95 f95Var = (f95) obj3;
                a61 a61Var2 = (a61) obj2;
                a61 a61Var3 = (a61) obj;
                boolean a = f95Var.a();
                a61Var2.setEnabled((a || f95Var.d) ? false : true);
                a61Var3.setEnabled((a || f95Var.d) ? false : true);
                break;
            case 21:
                j95 j95Var = (j95) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    j95Var.a.b(false);
                    b41.e0(tL_error);
                    break;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    j95Var.a.b(false);
                    utb.x(null, 2131743520, b41.b0(j95Var), null);
                    break;
                } else {
                    j95Var.finishFragment();
                    break;
                }
            case 22:
                hf5 hf5Var = (hf5) obj3;
                fe5 fe5Var = (fe5) obj2;
                fe5 fe5Var2 = (fe5) obj;
                ValueAnimator valueAnimator = hf5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                byte b3 = 3;
                fe5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ff5(hf5Var, fe5Var, b3)).setDuration(100L).start();
                if (fe5Var2 != null) {
                    fe5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new de5(fe5Var2, b3)).start();
                    break;
                }
                break;
            case 23:
                kg5 kg5Var = (kg5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                mg5 mg5Var = kg5Var.J;
                c1a c1aVar = kg5Var.f;
                if (kg5Var.n) {
                    kg5Var.h = null;
                    kg5Var.d = arrayList2;
                    kg5Var.e = arrayList3;
                    c1aVar.f(arrayList2, null);
                    mg5Var.u0(kg5Var.I);
                    kg5Var.f();
                    if (kg5Var.n && !c1aVar.e() && kg5Var.b() == 0) {
                        mg5Var.s.e(false, true);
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
                    if (zm0.n(l11Var.c, str4) || ((o4dVar = l11Var.d) != null && (zm0.n(o4dVar.c, str4) || zm0.n(l11Var.d.d, str4)))) {
                        arrayList5.add(l11Var);
                    }
                }
                ol.d3(new ji4(zm0Var, arrayList5, (byte) 29));
                break;
            case 25:
                String str5 = (String) obj2;
                ae4 ae4Var = (ae4) obj;
                cr5 cr5Var = ((mq5) obj3).b;
                HashMap hashMap2 = cr5Var.h;
                ?? r2 = cr5Var.i;
                qq5 qq5Var = (qq5) hashMap2.remove(str5);
                if (qq5Var != null) {
                    ArrayList arrayList6 = qq5Var.v;
                    cr5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) qq5Var.x.get(i7);
                        String str7 = (String) qq5Var.y.get(i7);
                        int intValue = ((Integer) qq5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) qq5Var.w.get(i7)).intValue();
                        qq5 qq5Var2 = (qq5) r2.get(str6);
                        if (qq5Var2 == null) {
                            qq5Var2 = new qq5(cr5Var);
                            qq5Var2.a = qq5Var.a;
                            qq5Var2.h = qq5Var.h;
                            qq5Var2.o = qq5Var.o;
                            qq5Var2.p = ae4Var.e();
                            qq5Var2.j = qq5Var.j;
                            qq5Var2.c = qq5Var.c;
                            qq5Var2.d = str6;
                            qq5Var2.i = qq5Var.i;
                            qq5Var2.m = intValue;
                            qq5Var2.g = qq5Var.g;
                            qq5Var2.r = qq5Var.r;
                            qq5Var2.u = new rq5(cr5Var, qq5Var2);
                            qq5Var2.f = str7;
                            qq5Var2.l = qq5Var.l;
                            qq5Var2.n = qq5Var.n;
                            r2.put(str6, qq5Var2);
                            cr5Var.j.add(cr5.j(str6));
                            arrayList7.add(qq5Var2.u);
                        }
                        qq5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        rq5 rq5Var = (rq5) arrayList7.get(i8);
                        qq5 qq5Var3 = rq5Var.c;
                        if (qq5Var3.m == 1) {
                            cr5Var.q.c(rq5Var);
                        } else {
                            py2 py2Var = cr5Var.p;
                            boolean z = qq5Var3.a;
                            if (!z) {
                                py2Var.getClass();
                                rq5Var = new yq3(z ? 1 : 0, rq5Var);
                            }
                            ((xq3) py2Var.b).execute(rq5Var);
                        }
                    }
                    break;
                }
                break;
            case 26:
                ((rq5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            case 27:
                tv5 tv5Var = (tv5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str8 = (String) obj;
                if (!tv5Var.N) {
                    tv5Var.f.setText(tL_langPackString.value);
                    zg7.e1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
            case 28:
                aw5 aw5Var = (aw5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (aw5Var.h) {
                    aw5Var.d = arrayList8;
                    aw5Var.e = arrayList9;
                    aw5Var.f();
                    aw5Var.n.r.e(false, true);
                    break;
                }
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((xw5) obj3).b2 = true;
                break;
        }
    }

    public /* synthetic */ ph4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ph4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }
}
