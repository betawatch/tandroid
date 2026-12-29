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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oj4(cz4 cz4Var, TLObject tLObject, mk7 mk7Var) {
        this.a = (byte) 9;
        this.d = cz4Var;
        this.c = tLObject;
        this.b = mk7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [ik4, java.lang.Object, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v46, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v73, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ns3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        kzf kzfVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        Bitmap bitmap = null;
        r8 = null;
        r8 = null;
        r8 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        int i3 = 0;
        r9 = false;
        boolean z = false;
        r9 = false;
        r9 = false;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ?? r0 = (ik4) obj3;
                TLObject tLObject = (TLObject) obj;
                r0.getClass();
                ik4.F0((TLRPC.TL_error) obj2, r0, v41.b0(r0));
                if (tLObject instanceof r9d) {
                    mk7.g1().edit().putBoolean("n_0", true).apply();
                    r0.getMessagesController().n3(true, null);
                    r9d r9dVar = (r9d) tLObject;
                    fj4 fj4Var = new fj4(r0.r, r9dVar.invite);
                    fj4Var.y = new jj4(r0, b2);
                    byte b4 = 4;
                    fj4Var.x = new jj4(r0, b4);
                    r0.presentFragment(fj4Var);
                    nm.i3(new nj4(r0, r9dVar, b4), 200L);
                    break;
                }
                break;
            case 1:
                wj4 wj4Var = (wj4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                e eVar = wj4Var.q1;
                ik4.F0((TLRPC.TL_error) obj2, eVar, new v41(wj4Var.U1, null));
                if (tLObject2 instanceof r9d) {
                    mk7.g1().edit().putBoolean("n_0", true).apply();
                    wj4Var.dismiss();
                    eVar.getMessagesController().n3(true, null);
                    eVar.presentFragment(new fj4(wj4Var.S1, ((r9d) tLObject2).invite));
                    break;
                }
                break;
            case 2:
                ck4 ck4Var = (ck4) obj3;
                bk4 bk4Var = (bk4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    v41.b0(ck4Var.a).t(fj6.M0(2131743294, null), null).j();
                    nm.r(bk4Var);
                    break;
                }
                break;
            case 3:
                mk4 mk4Var = (mk4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                qk4 qk4Var = mk4Var.N;
                int[] iArr3 = qk4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!qk4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, qk4Var.g(!mk4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = mk4Var.Y;
                if (i4 != 0 && (i = mk4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i) << 2);
                    GLES20.glReadPixels(0, 0, mk4Var.Y, mk4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(mk4Var.Y, mk4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 4:
                ze zeVar = (ze) obj2;
                sj7 sj7Var = (sj7) obj;
                FiltersSetupActivity filtersSetupActivity = ((em4) obj3).e;
                if (zeVar != null) {
                    try {
                        zeVar.dismiss();
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().x4(sj7Var);
                cn7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new fk7(messagesStorage, sj7Var, (byte) 10));
                break;
            case 5:
                js4 js4Var = (js4) obj3;
                js4Var.t2 = -1;
                o41 I = v41.b0((e) obj2).I(R.raw.ic_delete, fj6.a0(null, null, 2131750581, js4Var.W1), fj6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                js4Var.u2 = true;
                js4Var.dismiss();
                js4Var.q1.getMessagesController().m2(js4Var.S1);
                break;
            case 6:
                js4 js4Var2 = (js4) obj3;
                js4Var2.t2 = js4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new j04(js4Var2, (Pair) obj, (byte) 7));
                break;
            case 7:
                zy4 zy4Var = (zy4) obj3;
                String str = (String) obj;
                float f = zy4Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(nm.q.x / 3.0f, nm.M(330.0f));
                    if (obj2 instanceof bw6) {
                        bw6 bw6Var = (bw6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        zy4Var.c(bw6Var, options);
                        fib.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = zy4Var.c(bw6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (bw6Var.T == 0 && bw6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = tlh.b(c, true);
                                bw6Var.T = iArr2[0];
                                bw6Var.U = iArr2[1];
                            } else {
                                int i5 = bw6Var.T;
                                if (i5 != 0 && (i2 = bw6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof fib) || (file = ((fib) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        fib.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                nm.h3(new oj4((Object) zy4Var, (Object) str, (Object) pair, (byte) 8));
                break;
            case 8:
                zy4 zy4Var2 = (zy4) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        zy4.j0.put(str2, bitmap2);
                        HashMap hashMap = zy4.i0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, zy4Var2.V)) {
                        zy4Var2.a = bitmap2;
                        ?? r1 = zy4Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            zy4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            zy4Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        zy4Var2.h();
                        zy4Var2.invalidate();
                        break;
                    } else {
                        zy4.d(str2);
                        break;
                    }
                }
                break;
            case 9:
                cz4 cz4Var = (cz4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                mk7 mk7Var = (mk7) obj2;
                cz4Var.r = true;
                cz4Var.d = false;
                if (tLObject3 instanceof fad) {
                    fad fadVar = (fad) tLObject3;
                    mk7Var.o4(fadVar.users, false);
                    mk7Var.h4(fadVar.chats, false);
                    cn7.c0(cz4Var.x.a).s1(fadVar.users, fadVar.chats, true, true);
                    cz4Var.E();
                    break;
                }
                break;
            case 10:
                ((mm1) obj2).m(((j15) obj3).a, ((efc) obj).slug);
                break;
            case 11:
                a45 a45Var = (a45) obj3;
                TLObject tLObject4 = (TLObject) obj;
                if (TextUtils.equals(a45Var.j2, (String) obj2)) {
                    a45Var.k2 = -1;
                    a45Var.e2.clear();
                    a45Var.f2.clear();
                    if (tLObject4 instanceof dad) {
                        dad dadVar = (dad) tLObject4;
                        mk7 w1 = mk7.w1(a45Var.a);
                        w1.o4(dadVar.users, false);
                        w1.h4(dadVar.chats, false);
                        HashSet hashSet = new HashSet();
                        a45Var.U0(dadVar.my_results, hashSet);
                        a45Var.U0(dadVar.results, hashSet);
                    }
                    a45Var.h2.O(true);
                    break;
                }
                break;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                nbf nbfVar = (nbf) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.p(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    nbfVar.a(null, str3);
                    break;
                } else {
                    c.V("proof done");
                    nbfVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 13:
                c cVar = (c) obj3;
                ia5 ia5Var = (ia5) obj;
                if (cVar.R.get((String) obj2) == ia5Var) {
                    ia5Var.e = true;
                    ArrayList arrayList = ia5Var.f;
                    cVar.F0(ia5Var);
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj4 = arrayList.get(i3);
                        i3++;
                        ((ubf) obj4).a(ia5Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    break;
                }
                break;
            case 14:
                ((qc5) obj3).f = false;
                ((fn3) obj2).a((String) obj);
                break;
            case 15:
                uc5 uc5Var = (uc5) obj3;
                lvc lvcVar = (lvc) obj2;
                uc5Var.getClass();
                a82 a82Var = new a82((ubf) obj, b3);
                if (lvcVar != null && lvcVar.dapp_client_id != null && lvcVar.client_id != null && lvcVar.nonce != null) {
                    if (uc5Var.c.add(Long.valueOf(lvcVar.id))) {
                        xi7 xi7Var = new xi7(uc5Var, lvcVar, a82Var, (byte) 24);
                        if (lvcVar.closed) {
                            xi7Var.a(null);
                            break;
                        } else {
                            uc5Var.b.H0(new oj4((Object) uc5Var, (Object) xi7Var, (Object) lvcVar, (byte) 18));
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
                break;
            case 16:
                ((kg2) obj3).a((rbc) obj2, (String) obj);
                break;
            case 17:
                rc5 rc5Var = (rc5) obj2;
                w61 w61Var = (w61) obj;
                if (!((cm3) obj3).canScrollVertically(1)) {
                    rc5Var.p = true;
                }
                if (rc5Var.p && !rc5Var.m && !rc5Var.n) {
                    z2 = true;
                }
                w61Var.setEnabled(z2);
                break;
            case 18:
                uc5 uc5Var2 = (uc5) obj3;
                xi7 xi7Var2 = (xi7) obj2;
                lvc lvcVar2 = (lvc) obj;
                c cVar2 = uc5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G != null ? (byte[]) G.clone() : null;
                if (A != null && bArr != null) {
                    cVar2.H(true, false, false, new ao1(uc5Var2, xi7Var2, lvcVar2, A, bArr, (byte) 6));
                    break;
                } else {
                    xi7Var2.a("Wallet is not ready");
                    break;
                }
            case 19:
                uc5 uc5Var3 = (uc5) obj3;
                qc5 qc5Var = (qc5) obj2;
                uc5Var3.getClass();
                fn3 fn3Var = new fn3((ic5) obj, (byte) 15);
                lvc lvcVar3 = qc5Var.e;
                if (!lvcVar3.closed && !lvcVar3.closing && lvcVar3.manifest_error == null && lvcVar3.manifest != null) {
                    if (qc5Var.f) {
                        fn3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        qc5Var.f = true;
                        uc5Var3.b.H0(new qp1(uc5Var3, qc5Var, fn3Var, lvcVar3, (byte) 27));
                        break;
                    }
                } else {
                    fn3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                fd5 fd5Var = (fd5) obj;
                id5.a.remove((bv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    v41.c0(fj6.M0(2131742270, null));
                    fd5Var.a();
                    break;
                }
                break;
            case 21:
                hd5 hd5Var = (hd5) obj3;
                w61 w61Var2 = (w61) obj2;
                w61 w61Var3 = (w61) obj;
                boolean a = hd5Var.a();
                w61Var2.setEnabled((a || hd5Var.d) ? false : true);
                if (!a && !hd5Var.d) {
                    z = true;
                }
                w61Var3.setEnabled(z);
                break;
            case 22:
                md5 md5Var = (md5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tL_error != null) {
                    md5Var.a.b(false);
                    v41.e0(tL_error);
                    break;
                } else if (mob.d(psb.a, tLObject5)) {
                    md5Var.a.b(false);
                    mob.w(null, 2131743294, v41.b0(md5Var), null);
                    break;
                } else {
                    md5Var.finishFragment();
                    break;
                }
            case 23:
                hi5 hi5Var = (hi5) obj3;
                nh5 nh5Var = (nh5) obj2;
                nh5 nh5Var2 = (nh5) obj;
                ValueAnimator valueAnimator = hi5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                nh5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new fi5(hi5Var, nh5Var, b2)).setDuration(100L).start();
                if (nh5Var2 != null) {
                    nh5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new lh5(nh5Var2, b2)).start();
                    break;
                }
                break;
            case 24:
                jj5 jj5Var = (jj5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                lj5 lj5Var = jj5Var.M;
                q5a q5aVar = jj5Var.f;
                if (jj5Var.n) {
                    jj5Var.h = null;
                    jj5Var.d = arrayList2;
                    jj5Var.e = arrayList3;
                    q5aVar.f(arrayList2, null);
                    lj5Var.C0(jj5Var.L);
                    jj5Var.f();
                    if (jj5Var.n && !q5aVar.e() && jj5Var.b() == 0) {
                        lj5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 25:
                co0 co0Var = (co0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    g21 g21Var = (g21) arrayList4.get(i6);
                    if (co0.n(g21Var.c, str4) || ((kzfVar = g21Var.d) != null && (co0.n(kzfVar.c, str4) || co0.n(g21Var.d.d, str4)))) {
                        arrayList5.add(g21Var);
                    }
                }
                nm.h3(new va5(co0Var, arrayList5, (byte) 12));
                break;
            case 26:
                ((vs5) obj3).a.a((Bitmap) obj2, (et4) obj);
                break;
            case 27:
                String str5 = (String) obj2;
                ag4 ag4Var = (ag4) obj;
                zt5 zt5Var = (zt5) ((ne) obj3).c;
                HashMap hashMap2 = zt5Var.h;
                ?? r2 = zt5Var.i;
                nt5 nt5Var = (nt5) hashMap2.remove(str5);
                if (nt5Var != null) {
                    ArrayList arrayList6 = nt5Var.v;
                    zt5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) nt5Var.x.get(i7);
                        String str7 = (String) nt5Var.y.get(i7);
                        int intValue = ((Integer) nt5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) nt5Var.w.get(i7)).intValue();
                        nt5 nt5Var2 = (nt5) r2.get(str6);
                        if (nt5Var2 == null) {
                            nt5Var2 = new nt5(zt5Var);
                            nt5Var2.a = nt5Var.a;
                            nt5Var2.h = nt5Var.h;
                            nt5Var2.o = nt5Var.o;
                            nt5Var2.p = ag4Var.g();
                            nt5Var2.j = nt5Var.j;
                            nt5Var2.c = nt5Var.c;
                            nt5Var2.d = str6;
                            nt5Var2.i = nt5Var.i;
                            nt5Var2.m = intValue;
                            nt5Var2.g = nt5Var.g;
                            nt5Var2.r = nt5Var.r;
                            nt5Var2.u = new ot5(zt5Var, nt5Var2);
                            nt5Var2.f = str7;
                            nt5Var2.l = nt5Var.l;
                            nt5Var2.n = nt5Var.n;
                            r2.put(str6, nt5Var2);
                            zt5Var.j.add(zt5.j(str6));
                            arrayList7.add(nt5Var2.u);
                        }
                        nt5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        ot5 ot5Var = (ot5) arrayList7.get(i8);
                        nt5 nt5Var3 = ot5Var.c;
                        if (nt5Var3.m == 1) {
                            zt5Var.q.b(ot5Var);
                        } else {
                            py2 py2Var = zt5Var.p;
                            boolean z3 = nt5Var3.a;
                            if (!z3) {
                                py2Var.getClass();
                                ot5Var = new ns3(z3 ? 1 : 0, ot5Var);
                            }
                            ((ms3) py2Var.b).execute(ot5Var);
                        }
                    }
                    break;
                }
                break;
            case 28:
                ((ot5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            default:
                bz5 bz5Var = (bz5) obj3;
                hdc hdcVar = (hdc) obj2;
                String str8 = (String) obj;
                if (!bz5Var.Q) {
                    bz5Var.f.setText(hdcVar.value);
                    mk7.g1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oj4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ oj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, nbf nbfVar) {
        this.a = (byte) 12;
        this.d = importedWalletProof;
        this.b = exc;
        this.c = nbfVar;
    }
}
