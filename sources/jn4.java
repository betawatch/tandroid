// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jn4(b35 b35Var, TLObject tLObject, kq7 kq7Var) {
        this.a = (byte) 8;
        this.c = b35Var;
        this.d = tLObject;
        this.b = kq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v37, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v61, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r5v9, types: [nv3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        e5f e5fVar;
        byte b = this.a;
        byte b2 = 7;
        byte b3 = 2;
        Bitmap bitmap = null;
        r7 = null;
        r7 = null;
        r7 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        int i3 = 0;
        r8 = false;
        boolean z = false;
        r8 = false;
        r8 = false;
        boolean z2 = false;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                nn4 nn4Var = (nn4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = nn4Var.q1;
                zn4.F0((TLRPC.TL_error) obj2, eVar, new x51(nn4Var.U1, null));
                if (tLObject instanceof wic) {
                    kq7.g1().edit().putBoolean("n_0", true).apply();
                    nn4Var.dismiss();
                    eVar.getMessagesController().p3(true, null);
                    eVar.presentFragment(new wm4(nn4Var.S1, ((wic) tLObject).invite));
                    break;
                }
                break;
            case 1:
                tn4 tn4Var = (tn4) obj3;
                sn4 sn4Var = (sn4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    x51.b0(tn4Var.a).t(qo6.M0(2131743328, null), null).j();
                    an.r(sn4Var);
                    break;
                }
                break;
            case 2:
                do4 do4Var = (do4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                go4 go4Var = do4Var.N;
                int[] iArr3 = go4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!go4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, go4Var.g(!do4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = do4Var.Y;
                if (i4 != 0 && (i = do4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i) << 2);
                    GLES20.glReadPixels(0, 0, do4Var.Y, do4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(do4Var.Y, do4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 3:
                df dfVar = (df) obj2;
                qp7 qp7Var = (qp7) obj;
                FiltersSetupActivity filtersSetupActivity = ((xp4) obj3).e;
                if (dfVar != null) {
                    try {
                        dfVar.dismiss();
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().z4(qp7Var);
                at7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new vq7(messagesStorage, qp7Var, (byte) 8));
                break;
            case 4:
                hw4 hw4Var = (hw4) obj3;
                hw4Var.t2 = -1;
                q51 I = x51.b0((e) obj2).I(R.raw.ic_delete, qo6.a0(null, null, 2131750581, hw4Var.W1), qo6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                hw4Var.u2 = true;
                hw4Var.dismiss();
                hw4Var.q1.getMessagesController().m2(hw4Var.S1);
                break;
            case 5:
                hw4 hw4Var2 = (hw4) obj3;
                hw4Var2.t2 = hw4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new l34(hw4Var2, (Pair) obj, b2));
                break;
            case 6:
                y25 y25Var = (y25) obj3;
                String str = (String) obj;
                float f = y25Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(an.q.x / 3.0f, an.M(330.0f));
                    if (obj2 instanceof t17) {
                        t17 t17Var = (t17) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        y25Var.c(t17Var, options);
                        urb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = y25Var.c(t17Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (t17Var.T == 0 && t17Var.U == 0 && !c.isRecycled()) {
                                iArr2 = irg.b(c, true);
                                t17Var.T = iArr2[0];
                                t17Var.U = iArr2[1];
                            } else {
                                int i5 = t17Var.T;
                                if (i5 != 0 && (i2 = t17Var.U) != 0) {
                                    iArr2 = new int[]{i5, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof urb) || (file = ((urb) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        urb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                an.h3(new jn4(y25Var, str, pair, b2));
                break;
            case 7:
                y25 y25Var2 = (y25) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        y25.j0.put(str2, bitmap2);
                        HashMap hashMap = y25.i0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, y25Var2.V)) {
                        y25Var2.a = bitmap2;
                        ?? r1 = y25Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            y25Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            y25Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        y25Var2.h();
                        y25Var2.invalidate();
                        break;
                    } else {
                        y25.d(str2);
                        break;
                    }
                }
                break;
            case 8:
                b35 b35Var = (b35) obj3;
                TLObject tLObject2 = (TLObject) obj;
                kq7 kq7Var = (kq7) obj2;
                b35Var.r = true;
                b35Var.d = false;
                if (tLObject2 instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject2;
                    kq7Var.q4(ijcVar.users, false);
                    kq7Var.j4(ijcVar.chats, false);
                    at7.b0(b35Var.x.a).r1(ijcVar.users, ijcVar.chats, true, true);
                    b35Var.E();
                    break;
                }
                break;
            case 9:
                ((wn1) obj2).m(((j55) obj3).a, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                break;
            case 10:
                b85 b85Var = (b85) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(b85Var.j2, (String) obj2)) {
                    b85Var.k2 = -1;
                    b85Var.e2.clear();
                    b85Var.f2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        kq7 w1 = kq7.w1(b85Var.a);
                        w1.q4(tL_contacts_found.users, false);
                        w1.j4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        b85Var.U0(tL_contacts_found.my_results, hashSet);
                        b85Var.U0(tL_contacts_found.results, hashSet);
                    }
                    b85Var.h2.O(true);
                    break;
                }
                break;
            case 11:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                jhe jheVar = (jhe) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.p(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    jheVar.a(null, str3);
                    break;
                } else {
                    c.V("proof done");
                    jheVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 12:
                c cVar = (c) obj3;
                ke5 ke5Var = (ke5) obj;
                if (cVar.R.get((String) obj2) == ke5Var) {
                    ke5Var.e = true;
                    ArrayList arrayList = ke5Var.f;
                    cVar.F0(ke5Var);
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj4 = arrayList.get(i3);
                        i3++;
                        ((qhe) obj4).a(ke5Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    break;
                }
                break;
            case 13:
                ((sg5) obj3).f = false;
                ((eq3) obj2).a((String) obj);
                break;
            case 14:
                wg5 wg5Var = (wg5) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                wg5Var.getClass();
                z92 z92Var = new z92((qhe) obj, b3);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (wg5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        vo7 vo7Var = new vo7(wg5Var, tonconnectsession, z92Var, (byte) 23);
                        if (tonconnectsession.closed) {
                            vo7Var.a(null);
                            break;
                        } else {
                            wg5Var.b.H0(new jn4((Object) wg5Var, (Object) vo7Var, (Object) tonconnectsession, (byte) 17));
                            break;
                        }
                    } else {
                        z92Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    z92Var.a("Missing TON Connect session data");
                    break;
                }
                break;
            case 15:
                ((vi2) obj3).a((k5c) obj2, (String) obj);
                break;
            case 16:
                tg5 tg5Var = (tg5) obj2;
                z71 z71Var = (z71) obj;
                if (!((zo3) obj3).canScrollVertically(1)) {
                    tg5Var.p = true;
                }
                if (tg5Var.p && !tg5Var.m && !tg5Var.n) {
                    z2 = true;
                }
                z71Var.setEnabled(z2);
                break;
            case 17:
                wg5 wg5Var2 = (wg5) obj3;
                vo7 vo7Var2 = (vo7) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = wg5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G != null ? (byte[]) G.clone() : null;
                if (A != null && bArr != null) {
                    cVar2.H(true, false, false, new kp1(wg5Var2, vo7Var2, tonconnectsession2, A, bArr, (byte) 6));
                    break;
                } else {
                    vo7Var2.a("Wallet is not ready");
                    break;
                }
            case 18:
                wg5 wg5Var3 = (wg5) obj3;
                sg5 sg5Var = (sg5) obj2;
                wg5Var3.getClass();
                eq3 eq3Var = new eq3((lg5) obj, (byte) 15);
                TL_wallet.tonConnectSession tonconnectsession3 = sg5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (sg5Var.f) {
                        eq3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        sg5Var.f = true;
                        wg5Var3.b.H0(new xq1(wg5Var3, sg5Var, eq3Var, tonconnectsession3, (byte) 27));
                        break;
                    }
                } else {
                    eq3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                hh5 hh5Var = (hh5) obj;
                kh5.a.remove((pv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    x51.c0(qo6.M0(2131742305, null));
                    hh5Var.a();
                    break;
                }
                break;
            case 20:
                jh5 jh5Var = (jh5) obj3;
                z71 z71Var2 = (z71) obj2;
                z71 z71Var3 = (z71) obj;
                boolean a = jh5Var.a();
                z71Var2.setEnabled((a || jh5Var.d) ? false : true);
                if (!a && !jh5Var.d) {
                    z = true;
                }
                z71Var3.setEnabled(z);
                break;
            case 21:
                oh5 oh5Var = (oh5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    oh5Var.a.b(false);
                    x51.e0(tL_error);
                    break;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    oh5Var.a.b(false);
                    ayb.v(null, 2131743328, x51.b0(oh5Var), null);
                    break;
                } else {
                    oh5Var.finishFragment();
                    break;
                }
            case 22:
                qn5 qn5Var = (qn5) obj3;
                pm5 pm5Var = (pm5) obj2;
                pm5 pm5Var2 = (pm5) obj;
                ValueAnimator valueAnimator = qn5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                byte b4 = 3;
                pm5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new on5(qn5Var, pm5Var, b4)).setDuration(100L).start();
                if (pm5Var2 != null) {
                    pm5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new nm5(pm5Var2, b4)).start();
                    break;
                }
                break;
            case 23:
                to5 to5Var = (to5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                vo5 vo5Var = to5Var.M;
                oda odaVar = to5Var.f;
                if (to5Var.n) {
                    to5Var.h = null;
                    to5Var.d = arrayList2;
                    to5Var.e = arrayList3;
                    odaVar.f(arrayList2, null);
                    vo5Var.C0(to5Var.L);
                    to5Var.f();
                    if (to5Var.n && !odaVar.e() && to5Var.b() == 0) {
                        vo5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 24:
                yo0 yo0Var = (yo0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    h31 h31Var = (h31) arrayList4.get(i6);
                    if (yo0.n(h31Var.c, str4) || ((e5fVar = h31Var.d) != null && (yo0.n(e5fVar.c, str4) || yo0.n(h31Var.d.d, str4)))) {
                        arrayList5.add(h31Var);
                    }
                }
                an.h3(new xe5(yo0Var, arrayList5, (byte) 12));
                break;
            case 25:
                ((iy5) obj3).a.a((Bitmap) obj2, (cx4) obj);
                break;
            case 26:
                String str5 = (String) obj2;
                rj4 rj4Var = (rj4) obj;
                nz5 nz5Var = ((xy5) obj3).b;
                HashMap hashMap2 = nz5Var.h;
                ?? r2 = nz5Var.i;
                bz5 bz5Var = (bz5) hashMap2.remove(str5);
                if (bz5Var != null) {
                    ArrayList arrayList6 = bz5Var.v;
                    nz5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) bz5Var.x.get(i7);
                        String str7 = (String) bz5Var.y.get(i7);
                        int intValue = ((Integer) bz5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) bz5Var.w.get(i7)).intValue();
                        bz5 bz5Var2 = (bz5) r2.get(str6);
                        if (bz5Var2 == null) {
                            bz5Var2 = new bz5(nz5Var);
                            bz5Var2.a = bz5Var.a;
                            bz5Var2.h = bz5Var.h;
                            bz5Var2.o = bz5Var.o;
                            bz5Var2.p = rj4Var.e();
                            bz5Var2.j = bz5Var.j;
                            bz5Var2.c = bz5Var.c;
                            bz5Var2.d = str6;
                            bz5Var2.i = bz5Var.i;
                            bz5Var2.m = intValue;
                            bz5Var2.g = bz5Var.g;
                            bz5Var2.r = bz5Var.r;
                            bz5Var2.u = new cz5(nz5Var, bz5Var2);
                            bz5Var2.f = str7;
                            bz5Var2.l = bz5Var.l;
                            bz5Var2.n = bz5Var.n;
                            r2.put(str6, bz5Var2);
                            nz5Var.j.add(nz5.j(str6));
                            arrayList7.add(bz5Var2.u);
                        }
                        bz5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        cz5 cz5Var = (cz5) arrayList7.get(i8);
                        bz5 bz5Var3 = cz5Var.c;
                        if (bz5Var3.m == 1) {
                            nz5Var.q.b(cz5Var);
                        } else {
                            i13 i13Var = nz5Var.p;
                            boolean z3 = bz5Var3.a;
                            if (!z3) {
                                i13Var.getClass();
                                cz5Var = new nv3(z3 ? 1 : 0, cz5Var);
                            }
                            ((mv3) i13Var.b).execute(cz5Var);
                        }
                    }
                    break;
                }
                break;
            case 27:
                ((cz5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            case 28:
                o46 o46Var = (o46) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str8 = (String) obj;
                if (!o46Var.Q) {
                    o46Var.f.setText(tL_langPackString.value);
                    kq7.g1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
            default:
                v46 v46Var = (v46) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (v46Var.h) {
                    v46Var.d = arrayList8;
                    v46Var.e = arrayList9;
                    v46Var.f();
                    v46Var.n.r.e(false, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jn4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ jn4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, jhe jheVar) {
        this.a = (byte) 11;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = jheVar;
    }
}
