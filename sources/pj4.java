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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, smc smcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = smcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r4v50, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r5v16, types: [xr3] */
    /* JADX WARN: Type inference failed for: r7v31 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        b9d b9dVar;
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
                sj4 sj4Var = (sj4) this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                vj4 vj4Var = sj4Var.K;
                int[] iArr3 = vj4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!vj4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, vj4Var.g(!sj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = sj4Var.V;
                if (i4 != 0 && (i = sj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i) << 2);
                    GLES20.glReadPixels(0, 0, sj4Var.V, sj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(sj4Var.V, sj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 1:
                il4 il4Var = (il4) this.b;
                de deVar = (de) this.c;
                ri7 ri7Var = (ri7) this.d;
                FiltersSetupActivity filtersSetupActivity = il4Var.e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(ri7Var);
                am7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new bf7(messagesStorage, ri7Var, (byte) 27));
                break;
            case 2:
                nr4 nr4Var = (nr4) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                nr4Var.q2 = -1;
                e41 I = m41.b0(eVar).I(R.raw.ic_delete, ii6.a0(null, null, 2131750617, nr4Var.T1), ii6.G(arrayList.size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                nr4Var.r2 = true;
                nr4Var.dismiss();
                nr4Var.n1.getMessagesController().i2(nr4Var.P1);
                break;
            case 3:
                nr4 nr4Var2 = (nr4) this.b;
                nr4Var2.q2 = nr4Var2.n1.getConnectionsManager().sendRequest((TLObject) this.c, new oz3(nr4Var2, (Pair) this.d, (byte) 6));
                break;
            case 4:
                xx4 xx4Var = (xx4) this.b;
                Object obj = this.c;
                String str = (String) this.d;
                float f = xx4Var.L;
                if (obj != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj instanceof uu6) {
                        uu6 uu6Var = (uu6) obj;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        xx4Var.c(uu6Var, options);
                        gib.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = xx4Var.c(uu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (uu6Var.T == 0 && uu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = nue.b(c, true);
                                uu6Var.T = iArr2[0];
                                uu6Var.U = iArr2[1];
                            } else {
                                int i5 = uu6Var.T;
                                if (i5 != 0 && (i2 = uu6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj instanceof gib) || (file = ((gib) obj).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        gib.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                bm.f3(new pj4((Object) xx4Var, (Object) str, (Object) pair, (byte) 5));
                break;
            case 5:
                xx4 xx4Var2 = (xx4) this.b;
                String str2 = (String) this.c;
                Pair pair2 = (Pair) this.d;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        xx4.g0.put(str2, bitmap2);
                        HashMap hashMap = xx4.f0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, xx4Var2.S)) {
                        xx4Var2.a = bitmap2;
                        ?? r0 = xx4Var2.d;
                        if (iArr4 == null) {
                            r0.setShader(null);
                            xx4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            xx4Var2.e = linearGradient;
                            r0.setShader(linearGradient);
                        }
                        xx4Var2.h();
                        xx4Var2.invalidate();
                        break;
                    } else {
                        xx4.d(str2);
                        break;
                    }
                }
                break;
            case 6:
                ay4 ay4Var = (ay4) this.b;
                TLObject tLObject = (TLObject) this.c;
                mj7 mj7Var = (mj7) this.d;
                ay4Var.r = true;
                ay4Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    mj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    mj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    am7.a0(ay4Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    ay4Var.E();
                    break;
                }
                break;
            case 7:
                ((im1) this.c).o(((h05) this.b).a, ((TLRPC.TL_messageActionGiftCode) this.d).slug);
                break;
            case 8:
                u25 u25Var = (u25) this.b;
                String str3 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (TextUtils.equals(u25Var.g2, str3)) {
                    u25Var.h2 = -1;
                    u25Var.b2.clear();
                    u25Var.c2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        mj7 s1 = mj7.s1(u25Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        u25Var.T0(tL_contacts_found.my_results, hashSet);
                        u25Var.T0(tL_contacts_found.results, hashSet);
                    }
                    u25Var.e2.O(true);
                    break;
                }
                break;
            case 9:
                c cVar = (c) this.b;
                String str4 = (String) this.c;
                s85 s85Var = (s85) this.d;
                if (cVar.R.get(str4) == s85Var) {
                    s85Var.e = true;
                    ArrayList arrayList2 = s85Var.f;
                    cVar.C0(s85Var);
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = arrayList2.get(i6);
                        i6++;
                        ((zmc) obj2).a(s85Var);
                    }
                    arrayList2.clear();
                    cVar.W();
                    break;
                }
                break;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) this.b;
                Exception exc = (Exception) this.c;
                smc smcVar = (smc) this.d;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str5 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str5 = exc.getMessage();
                    }
                    smcVar.a(null, str5);
                    break;
                } else {
                    c.S("proof done");
                    smcVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 11:
                ab5 ab5Var = (ab5) this.b;
                bi3 bi3Var = (bi3) this.c;
                String str6 = (String) this.d;
                ab5Var.f = false;
                bi3Var.a(str6);
                break;
            case 12:
                fb5 fb5Var = (fb5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                zmc zmcVar = (zmc) this.d;
                fb5Var.getClass();
                g82 g82Var = new g82(zmcVar, b2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (fb5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        rd rdVar = new rd(fb5Var, tonconnectsession, g82Var, (byte) 22);
                        if (tonconnectsession.closed) {
                            rdVar.a(null);
                            break;
                        } else {
                            fb5Var.b.E0(new pj4((Object) fb5Var, (Object) rdVar, (Object) tonconnectsession, (byte) 15));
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
                bb5 bb5Var = (bb5) this.c;
                o61 o61Var = (o61) this.d;
                if (!ol3Var.canScrollVertically(1)) {
                    bb5Var.p = true;
                }
                o61Var.setEnabled((!bb5Var.p || bb5Var.m || bb5Var.n) ? false : true);
                break;
            case 15:
                fb5 fb5Var2 = (fb5) this.b;
                rd rdVar2 = (rd) this.c;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.d;
                c cVar2 = fb5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                if (y != null && bArr != null) {
                    cVar2.F(true, false, false, new xn1(fb5Var2, rdVar2, tonconnectsession2, y, bArr, (byte) 5));
                    break;
                } else {
                    rdVar2.a("Wallet is not ready");
                    break;
                }
            case 16:
                fb5 fb5Var3 = (fb5) this.b;
                ab5 ab5Var2 = (ab5) this.c;
                ta5 ta5Var = (ta5) this.d;
                fb5Var3.getClass();
                bi3 bi3Var2 = new bi3(ta5Var, (byte) 16);
                TL_wallet.tonConnectSession tonconnectsession3 = ab5Var2.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (ab5Var2.f) {
                        bi3Var2.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        ab5Var2.f = true;
                        fb5Var3.b.E0(new kp1(fb5Var3, ab5Var2, bi3Var2, tonconnectsession3, (byte) 29));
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
                rb5 rb5Var = (rb5) this.d;
                ub5.a.remove(puVar);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(ii6.M0(2131742416, null));
                    rb5Var.a();
                    break;
                }
                break;
            case 18:
                tb5 tb5Var = (tb5) this.b;
                o61 o61Var2 = (o61) this.c;
                o61 o61Var3 = (o61) this.d;
                boolean a = tb5Var.a();
                o61Var2.setEnabled((a || tb5Var.d) ? false : true);
                o61Var3.setEnabled((a || tb5Var.d) ? false : true);
                break;
            case 19:
                yb5 yb5Var = (yb5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (tL_error != null) {
                    yb5Var.a.b(false);
                    m41.e0(tL_error);
                    break;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    yb5Var.a.b(false);
                    l4c.x(null, 2131743437, m41.b0(yb5Var), null);
                    break;
                } else {
                    yb5Var.finishFragment();
                    break;
                }
            case 20:
                xh5 xh5Var = (xh5) this.b;
                wg5 wg5Var = (wg5) this.c;
                wg5 wg5Var2 = (wg5) this.d;
                ValueAnimator valueAnimator = xh5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                wg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new vh5(xh5Var, wg5Var, b)).setDuration(100L).start();
                if (wg5Var2 != null) {
                    wg5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new ug5(wg5Var2, b)).start();
                    break;
                }
                break;
            case 21:
                aj5 aj5Var = (aj5) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                cj5 cj5Var = aj5Var.J;
                q4a q4aVar = aj5Var.f;
                if (aj5Var.n) {
                    aj5Var.h = null;
                    aj5Var.d = arrayList3;
                    aj5Var.e = arrayList4;
                    q4aVar.f(arrayList3, null);
                    cj5Var.v0(aj5Var.I);
                    aj5Var.f();
                    if (aj5Var.n && !q4aVar.e() && aj5Var.b() == 0) {
                        cj5Var.s.e(false, true);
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
                    if (ln0.n(w11Var.c, str7) || ((b9dVar = w11Var.d) != null && (ln0.n(b9dVar.c, str7) || ln0.n(w11Var.d.d, str7)))) {
                        arrayList6.add(w11Var);
                    }
                }
                bm.f3(new sj5(ln0Var, arrayList6, b));
                break;
            case 23:
                ct5 ct5Var = (ct5) this.b;
                String str8 = (String) this.c;
                hf4 hf4Var = (hf4) this.d;
                st5 st5Var = ct5Var.b;
                HashMap hashMap2 = st5Var.h;
                ?? r4 = st5Var.i;
                gt5 gt5Var = (gt5) hashMap2.remove(str8);
                if (gt5Var != null) {
                    ArrayList arrayList7 = gt5Var.v;
                    st5Var.g.remove(str8);
                    ArrayList arrayList8 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        String str9 = (String) gt5Var.x.get(i8);
                        String str10 = (String) gt5Var.y.get(i8);
                        int intValue = ((Integer) gt5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList7.get(i8);
                        int intValue2 = ((Integer) gt5Var.w.get(i8)).intValue();
                        gt5 gt5Var2 = (gt5) r4.get(str9);
                        if (gt5Var2 == null) {
                            gt5Var2 = new gt5(st5Var);
                            gt5Var2.a = gt5Var.a;
                            gt5Var2.h = gt5Var.h;
                            gt5Var2.o = gt5Var.o;
                            gt5Var2.p = hf4Var.e();
                            gt5Var2.j = gt5Var.j;
                            gt5Var2.c = gt5Var.c;
                            gt5Var2.d = str9;
                            gt5Var2.i = gt5Var.i;
                            gt5Var2.m = intValue;
                            gt5Var2.g = gt5Var.g;
                            gt5Var2.r = gt5Var.r;
                            gt5Var2.u = new ht5(st5Var, gt5Var2);
                            gt5Var2.f = str10;
                            gt5Var2.l = gt5Var.l;
                            gt5Var2.n = gt5Var.n;
                            r4.put(str9, gt5Var2);
                            st5Var.j.add(st5.j(str9));
                            arrayList8.add(gt5Var2.u);
                        }
                        gt5Var2.a(imageReceiver, str9, str10, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList8.size(); i9++) {
                        ht5 ht5Var = (ht5) arrayList8.get(i9);
                        gt5 gt5Var3 = ht5Var.c;
                        if (gt5Var3.m == 1) {
                            st5Var.q.b(ht5Var);
                        } else {
                            jz2 jz2Var = st5Var.p;
                            boolean z = gt5Var3.a;
                            if (!z) {
                                jz2Var.getClass();
                                ht5Var = new xr3(z ? 1 : 0, ht5Var);
                            }
                            ((wr3) jz2Var.b).execute(ht5Var);
                        }
                    }
                    break;
                }
                break;
            case 24:
                ((ht5) this.b).c.c((Drawable) this.c, (String) this.d);
                break;
            case 25:
                jy5 jy5Var = (jy5) this.b;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) this.c;
                String str11 = (String) this.d;
                if (!jy5Var.N) {
                    jy5Var.f.setText(tL_langPackString.value);
                    mj7.e1().edit().putString("language_showed2", str11.toLowerCase()).apply();
                    break;
                }
                break;
            case 26:
                qy5 qy5Var = (qy5) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                if (qy5Var.h) {
                    qy5Var.d = arrayList9;
                    qy5Var.e = arrayList10;
                    qy5Var.f();
                    qy5Var.n.r.e(false, true);
                    break;
                }
                break;
            case 27:
                mz5 mz5Var = (mz5) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar2 = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar2.presentFragment(new ProfileActivity(bundle, null));
                mz5Var.b2 = true;
                break;
            case 28:
                gz5 gz5Var = (gz5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                hz5 hz5Var = gz5Var.a;
                if (tL_error2 == null) {
                    boolean z2 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    mz5 mz5Var2 = hz5Var.c;
                    if (z2) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = mz5Var2.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (mz5Var2.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            break;
                        }
                    } else {
                        TLRPC.ChatFull chatFull2 = mz5Var2.j1;
                        if (chatFull2 != null) {
                            int i10 = chatFull2.invitesCount - 1;
                            chatFull2.invitesCount = i10;
                            if (i10 < 0) {
                                chatFull2.invitesCount = 0;
                            }
                            am7.a0(mz5Var2.a).A1(mz5Var2.j1.invitesCount, mz5Var2.W1);
                        }
                        yg1 yg1Var = mz5Var2.Z1;
                        if (yg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = mz5Var2.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            ih1 ih1Var = yg1Var.a;
                            ArrayList arrayList11 = ih1Var.q0;
                            int size2 = arrayList11.size();
                            tL_chatInviteExported2.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = glc.h(ih1Var.getAccountInstance().a).n;
                            i3 = ((e) ih1Var).currentAccount;
                            if (new bb7(i3, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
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
                xz5 xz5Var = (xz5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                if (tL_error3 == null) {
                    xz5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject5;
                    TLRPC.ChatFull N0 = mj7.s1(xz5Var.a).N0(xz5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = xz5Var.p2;
                    }
                    if (xz5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xz5Var.p2.link));
                        m41.j(xz5Var.g2).j();
                        xz5Var.dismiss();
                    }
                }
                xz5Var.o2 = false;
                break;
        }
    }

    public /* synthetic */ pj4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
