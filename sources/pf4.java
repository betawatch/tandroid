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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pf4(su4 su4Var, TLObject tLObject, rd7 rd7Var) {
        this.a = (byte) 9;
        this.d = su4Var;
        this.c = tLObject;
        this.b = rd7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [fg4, java.lang.Object, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v47, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v73, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r5v6, types: [op3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        y6g y6gVar;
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
                ?? r0 = (fg4) obj3;
                TLObject tLObject = (TLObject) obj;
                r0.getClass();
                fg4.F0((bvb) obj2, r0, d41.b0(r0));
                if (tLObject instanceof yhd) {
                    rd7.g1().edit().putBoolean("n_0", true).apply();
                    r0.getMessagesController().n3(true, null);
                    yhd yhdVar = (yhd) tLObject;
                    gf4 gf4Var = new gf4(r0.r, yhdVar.invite);
                    gf4Var.y = new lf4(r0, b2);
                    byte b4 = 4;
                    gf4Var.x = new lf4(r0, b4);
                    r0.presentFragment(gf4Var);
                    pm.i3(new of4(r0, yhdVar, b4), 200L);
                    break;
                }
                break;
            case 1:
                wf4 wf4Var = (wf4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                e eVar = wf4Var.q1;
                fg4.F0((bvb) obj2, eVar, new d41(wf4Var.U1, null));
                if (tLObject2 instanceof yhd) {
                    rd7.g1().edit().putBoolean("n_0", true).apply();
                    wf4Var.dismiss();
                    eVar.getMessagesController().n3(true, null);
                    eVar.presentFragment(new gf4(wf4Var.S1, ((yhd) tLObject2).invite));
                    break;
                }
                break;
            case 2:
                vf4 vf4Var = (vf4) obj3;
                bg4 bg4Var = (bg4) obj;
                if (((bvb) obj2) != null) {
                    d41.b0(vf4Var.a).t(md6.M0(2131743230, null), null).j();
                    pm.r(bg4Var);
                    break;
                }
                break;
            case 3:
                jg4 jg4Var = (jg4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                ng4 ng4Var = jg4Var.N;
                int[] iArr3 = ng4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!ng4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, ng4Var.g(!jg4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = jg4Var.Y;
                if (i4 != 0 && (i = jg4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i) << 2);
                    GLES20.glReadPixels(0, 0, jg4Var.Y, jg4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(jg4Var.Y, jg4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 4:
                bf bfVar = (bf) obj2;
                xc7 xc7Var = (xc7) obj;
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((z71) obj3).f;
                if (bfVar != null) {
                    try {
                        bfVar.dismiss();
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().x4(xc7Var);
                hg7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new kd7(messagesStorage, xc7Var, (byte) 11));
                break;
            case 5:
                bo4 bo4Var = (bo4) obj3;
                bo4Var.t2 = -1;
                w31 I = d41.b0((e) obj2).I(R.raw.ic_delete, md6.a0(null, null, 2131750581, bo4Var.W1), md6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                bo4Var.u2 = true;
                bo4Var.dismiss();
                bo4Var.q1.getMessagesController().m2(bo4Var.S1);
                break;
            case 6:
                bo4 bo4Var2 = (bo4) obj3;
                bo4Var2.t2 = bo4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new fx3(bo4Var2, (Pair) obj, (byte) 7));
                break;
            case 7:
                pu4 pu4Var = (pu4) obj3;
                String str = (String) obj;
                float f = pu4Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(pm.q.x / 3.0f, pm.M(330.0f));
                    if (obj2 instanceof vp6) {
                        vp6 vp6Var = (vp6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        pu4Var.c(vp6Var, options);
                        s5b.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = pu4Var.c(vp6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (vp6Var.T == 0 && vp6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = bvh.b(c, true);
                                vp6Var.T = iArr2[0];
                                vp6Var.U = iArr2[1];
                            } else {
                                int i5 = vp6Var.T;
                                if (i5 != 0 && (i2 = vp6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof s5b) || (file = ((s5b) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        s5b.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                pm.h3(new pf4((Object) pu4Var, (Object) str, (Object) pair, (byte) 8));
                break;
            case 8:
                pu4 pu4Var2 = (pu4) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        pu4.j0.put(str2, bitmap2);
                        HashMap hashMap = pu4.i0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, pu4Var2.V)) {
                        pu4Var2.a = bitmap2;
                        ?? r1 = pu4Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            pu4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            pu4Var2.e = linearGradient;
                            r1.setShader(linearGradient);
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
                rd7 rd7Var = (rd7) obj2;
                su4Var.r = true;
                su4Var.d = false;
                if (tLObject3 instanceof mid) {
                    mid midVar = (mid) tLObject3;
                    rd7Var.o4(midVar.users, false);
                    rd7Var.h4(midVar.chats, false);
                    hg7.c0(su4Var.x.a).s1(midVar.users, midVar.chats, true, true);
                    su4Var.E();
                    break;
                }
                break;
            case 10:
                ((ml1) obj2).r(((zw4) obj3).a, ((hac) obj).slug);
                break;
            case 11:
                mz4 mz4Var = (mz4) obj3;
                TLObject tLObject4 = (TLObject) obj;
                if (TextUtils.equals(mz4Var.j2, (String) obj2)) {
                    mz4Var.k2 = -1;
                    mz4Var.e2.clear();
                    mz4Var.f2.clear();
                    if (tLObject4 instanceof jid) {
                        jid jidVar = (jid) tLObject4;
                        rd7 w1 = rd7.w1(mz4Var.a);
                        w1.o4(jidVar.users, false);
                        w1.h4(jidVar.chats, false);
                        HashSet hashSet = new HashSet();
                        mz4Var.U0(jidVar.my_results, hashSet);
                        mz4Var.U0(jidVar.results, hashSet);
                    }
                    mz4Var.h2.O(true);
                    break;
                }
                break;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                qjf qjfVar = (qjf) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.p(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    qjfVar.a(null, str3);
                    break;
                } else {
                    c.V("proof done");
                    qjfVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 13:
                c cVar = (c) obj3;
                s55 s55Var = (s55) obj;
                if (cVar.R.get((String) obj2) == s55Var) {
                    s55Var.e = true;
                    ArrayList arrayList = s55Var.f;
                    cVar.F0(s55Var);
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj4 = arrayList.get(i3);
                        i3++;
                        ((xjf) obj4).a(s55Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    break;
                }
                break;
            case 14:
                ((a85) obj3).f = false;
                ((ik3) obj2).a((String) obj);
                break;
            case 15:
                e85 e85Var = (e85) obj3;
                y1d y1dVar = (y1d) obj2;
                e85Var.getClass();
                h62 h62Var = new h62((xjf) obj, b3);
                if (y1dVar != null && y1dVar.dapp_client_id != null && y1dVar.client_id != null && y1dVar.nonce != null) {
                    if (e85Var.c.add(Long.valueOf(y1dVar.id))) {
                        ec7 ec7Var = new ec7(e85Var, y1dVar, h62Var, (byte) 24);
                        if (y1dVar.closed) {
                            ec7Var.a(null);
                            break;
                        } else {
                            e85Var.b.H0(new pf4((Object) e85Var, (Object) ec7Var, (Object) y1dVar, (byte) 18));
                            break;
                        }
                    } else {
                        h62Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    h62Var.a("Missing TON Connect session data");
                    break;
                }
                break;
            case 16:
                ((de2) obj3).a((f6c) obj2, (String) obj);
                break;
            case 17:
                b85 b85Var = (b85) obj2;
                e61 e61Var = (e61) obj;
                if (!((gj3) obj3).canScrollVertically(1)) {
                    b85Var.p = true;
                }
                if (b85Var.p && !b85Var.m && !b85Var.n) {
                    z2 = true;
                }
                e61Var.setEnabled(z2);
                break;
            case 18:
                e85 e85Var2 = (e85) obj3;
                ec7 ec7Var2 = (ec7) obj2;
                y1d y1dVar2 = (y1d) obj;
                c cVar2 = e85Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G != null ? (byte[]) G.clone() : null;
                if (A != null && bArr != null) {
                    cVar2.H(true, false, false, new um1(e85Var2, ec7Var2, y1dVar2, A, bArr, (byte) 6));
                    break;
                } else {
                    ec7Var2.a("Wallet is not ready");
                    break;
                }
            case 19:
                e85 e85Var3 = (e85) obj3;
                a85 a85Var = (a85) obj2;
                e85Var3.getClass();
                ik3 ik3Var = new ik3((s75) obj, (byte) 15);
                y1d y1dVar3 = a85Var.e;
                if (!y1dVar3.closed && !y1dVar3.closing && y1dVar3.manifest_error == null && y1dVar3.manifest != null) {
                    if (a85Var.f) {
                        ik3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        a85Var.f = true;
                        e85Var3.b.H0(new po1(e85Var3, a85Var, ik3Var, y1dVar3, (byte) 27));
                        break;
                    }
                } else {
                    ik3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                p85 p85Var = (p85) obj;
                s85.a.remove((cv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    d41.d0(md6.M0(2131742206, null));
                    p85Var.a();
                    break;
                }
                break;
            case 21:
                r85 r85Var = (r85) obj3;
                e61 e61Var2 = (e61) obj2;
                e61 e61Var3 = (e61) obj;
                boolean a = r85Var.a();
                e61Var2.setEnabled((a || r85Var.d) ? false : true);
                if (!a && !r85Var.d) {
                    z = true;
                }
                e61Var3.setEnabled(z);
                break;
            case 22:
                w85 w85Var = (w85) obj3;
                bvb bvbVar = (bvb) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (bvbVar != null) {
                    w85Var.a.b(false);
                    d41.c0(bvbVar);
                    break;
                } else if (dja.b(xfb.a, tLObject5)) {
                    w85Var.a.b(false);
                    dja.u(null, 2131743230, d41.b0(w85Var), null);
                    break;
                } else {
                    w85Var.finishFragment();
                    break;
                }
            case 23:
                nd5 nd5Var = (nd5) obj3;
                uc5 uc5Var = (uc5) obj2;
                uc5 uc5Var2 = (uc5) obj;
                ValueAnimator valueAnimator = nd5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                uc5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ld5(nd5Var, uc5Var, b2)).setDuration(100L).start();
                if (uc5Var2 != null) {
                    uc5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new sc5(uc5Var2, b2)).start();
                    break;
                }
                break;
            case 24:
                oe5 oe5Var = (oe5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                qe5 qe5Var = oe5Var.M;
                jv9 jv9Var = oe5Var.f;
                if (oe5Var.n) {
                    oe5Var.h = null;
                    oe5Var.d = arrayList2;
                    oe5Var.e = arrayList3;
                    jv9Var.f(arrayList2, null);
                    qe5Var.C0(oe5Var.L);
                    oe5Var.f();
                    if (oe5Var.n && !jv9Var.e() && oe5Var.b() == 0) {
                        qe5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 25:
                tn0 tn0Var = (tn0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    p11 p11Var = (p11) arrayList4.get(i6);
                    if (tn0.n(p11Var.c, str4) || ((y6gVar = p11Var.d) != null && (tn0.n(y6gVar.c, str4) || tn0.n(p11Var.d.d, str4)))) {
                        arrayList5.add(p11Var);
                    }
                }
                pm.h3(new f65(tn0Var, arrayList5, (byte) 12));
                break;
            case 26:
                ((qn5) obj3).a.a((Bitmap) obj2, (wo4) obj);
                break;
            case 27:
                String str5 = (String) obj2;
                dc4 dc4Var = (dc4) obj;
                uo5 uo5Var = (uo5) ((pe) obj3).c;
                HashMap hashMap2 = uo5Var.h;
                ?? r2 = uo5Var.i;
                io5 io5Var = (io5) hashMap2.remove(str5);
                if (io5Var != null) {
                    ArrayList arrayList6 = io5Var.v;
                    uo5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) io5Var.x.get(i7);
                        String str7 = (String) io5Var.y.get(i7);
                        int intValue = ((Integer) io5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) io5Var.w.get(i7)).intValue();
                        io5 io5Var2 = (io5) r2.get(str6);
                        if (io5Var2 == null) {
                            io5Var2 = new io5(uo5Var);
                            io5Var2.a = io5Var.a;
                            io5Var2.h = io5Var.h;
                            io5Var2.o = io5Var.o;
                            io5Var2.p = dc4Var.g();
                            io5Var2.j = io5Var.j;
                            io5Var2.c = io5Var.c;
                            io5Var2.d = str6;
                            io5Var2.i = io5Var.i;
                            io5Var2.m = intValue;
                            io5Var2.g = io5Var.g;
                            io5Var2.r = io5Var.r;
                            io5Var2.u = new jo5(uo5Var, io5Var2);
                            io5Var2.f = str7;
                            io5Var2.l = io5Var.l;
                            io5Var2.n = io5Var.n;
                            r2.put(str6, io5Var2);
                            uo5Var.j.add(uo5.j(str6));
                            arrayList7.add(io5Var2.u);
                        }
                        io5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        jo5 jo5Var = (jo5) arrayList7.get(i8);
                        io5 io5Var3 = jo5Var.c;
                        if (io5Var3.m == 1) {
                            uo5Var.q.b(jo5Var);
                        } else {
                            bw2 bw2Var = uo5Var.p;
                            boolean z3 = io5Var3.a;
                            if (!z3) {
                                bw2Var.getClass();
                                jo5Var = new op3(z3 ? 1 : 0, jo5Var);
                            }
                            ((np3) bw2Var.b).execute(jo5Var);
                        }
                    }
                    break;
                }
                break;
            case 28:
                ((jo5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            default:
                qt5 qt5Var = (qt5) obj3;
                h8c h8cVar = (h8c) obj2;
                String str8 = (String) obj;
                if (!qt5Var.Q) {
                    qt5Var.f.setText(h8cVar.value);
                    rd7.g1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pf4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ pf4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, qjf qjfVar) {
        this.a = (byte) 12;
        this.d = importedWalletProof;
        this.b = exc;
        this.c = qjfVar;
    }
}
