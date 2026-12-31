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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ih4(mw4 mw4Var, TLObject tLObject, gg7 gg7Var) {
        this.a = (byte) 9;
        this.d = mw4Var;
        this.c = tLObject;
        this.b = gg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, org.telegram.ui.ActionBar.e, yh4] */
    /* JADX WARN: Type inference failed for: r1v46, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v73, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r5v6, types: [xq3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        d7g d7gVar;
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
                ?? r0 = (yh4) obj3;
                TLObject tLObject = (TLObject) obj;
                r0.getClass();
                yh4.E0((jxb) obj2, r0, j41.b0(r0));
                if (tLObject instanceof uhd) {
                    gg7.g1().edit().putBoolean("n_0", true).apply();
                    r0.getMessagesController().n3(true, null);
                    uhd uhdVar = (uhd) tLObject;
                    zg4 zg4Var = new zg4(r0.r, uhdVar.invite);
                    zg4Var.y = new eh4(r0, b2);
                    byte b4 = 4;
                    zg4Var.x = new eh4(r0, b4);
                    r0.presentFragment(zg4Var);
                    pm.i3(new hh4(r0, uhdVar, b4), 200L);
                    break;
                }
                break;
            case 1:
                ph4 ph4Var = (ph4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                e eVar = ph4Var.q1;
                yh4.E0((jxb) obj2, eVar, new j41(ph4Var.U1, null));
                if (tLObject2 instanceof uhd) {
                    gg7.g1().edit().putBoolean("n_0", true).apply();
                    ph4Var.dismiss();
                    eVar.getMessagesController().n3(true, null);
                    eVar.presentFragment(new zg4(ph4Var.S1, ((uhd) tLObject2).invite));
                    break;
                }
                break;
            case 2:
                oh4 oh4Var = (oh4) obj3;
                uh4 uh4Var = (uh4) obj;
                if (((jxb) obj2) != null) {
                    j41.b0(oh4Var.a).t(rf6.M0(2131743292, null), null).j();
                    pm.r(uh4Var);
                    break;
                }
                break;
            case 3:
                ci4 ci4Var = (ci4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                fi4 fi4Var = ci4Var.N;
                int[] iArr3 = fi4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!fi4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, fi4Var.g(!ci4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = ci4Var.Y;
                if (i4 != 0 && (i = ci4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i) << 2);
                    GLES20.glReadPixels(0, 0, ci4Var.Y, ci4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(ci4Var.Y, ci4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 4:
                bf bfVar = (bf) obj2;
                mf7 mf7Var = (mf7) obj;
                FiltersSetupActivity filtersSetupActivity = ((rj4) obj3).e;
                if (bfVar != null) {
                    try {
                        bfVar.dismiss();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().x4(mf7Var);
                wi7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new zf7(messagesStorage, mf7Var, (byte) 11));
                break;
            case 5:
                vp4 vp4Var = (vp4) obj3;
                vp4Var.t2 = -1;
                c41 I = j41.b0((e) obj2).I(R.raw.ic_delete, rf6.a0(null, null, 2131750581, vp4Var.W1), rf6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                vp4Var.u2 = true;
                vp4Var.dismiss();
                vp4Var.q1.getMessagesController().m2(vp4Var.S1);
                break;
            case 6:
                vp4 vp4Var2 = (vp4) obj3;
                vp4Var2.t2 = vp4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new sy3(vp4Var2, (Pair) obj, (byte) 7));
                break;
            case 7:
                jw4 jw4Var = (jw4) obj3;
                String str = (String) obj;
                float f = jw4Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(pm.q.x / 3.0f, pm.M(330.0f));
                    if (obj2 instanceof ds6) {
                        ds6 ds6Var = (ds6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        jw4Var.c(ds6Var, options);
                        bbb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = jw4Var.c(ds6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (ds6Var.T == 0 && ds6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = luh.b(c, true);
                                ds6Var.T = iArr2[0];
                                ds6Var.U = iArr2[1];
                            } else {
                                int i5 = ds6Var.T;
                                if (i5 != 0 && (i2 = ds6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof bbb) || (file = ((bbb) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        bbb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                pm.h3(new ih4((Object) jw4Var, (Object) str, (Object) pair, (byte) 8));
                break;
            case 8:
                jw4 jw4Var2 = (jw4) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        jw4.j0.put(str2, bitmap2);
                        HashMap hashMap = jw4.i0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, jw4Var2.V)) {
                        jw4Var2.a = bitmap2;
                        ?? r1 = jw4Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            jw4Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            jw4Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        jw4Var2.h();
                        jw4Var2.invalidate();
                        break;
                    } else {
                        jw4.d(str2);
                        break;
                    }
                }
                break;
            case 9:
                mw4 mw4Var = (mw4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                gg7 gg7Var = (gg7) obj2;
                mw4Var.r = true;
                mw4Var.d = false;
                if (tLObject3 instanceof hid) {
                    hid hidVar = (hid) tLObject3;
                    gg7Var.o4(hidVar.users, false);
                    gg7Var.h4(hidVar.chats, false);
                    wi7.c0(mw4Var.x.a).s1(hidVar.users, hidVar.chats, true, true);
                    mw4Var.E();
                    break;
                }
                break;
            case 10:
                ((tl1) obj2).l(((ty4) obj3).a, ((mbc) obj).slug);
                break;
            case 11:
                i15 i15Var = (i15) obj3;
                TLObject tLObject4 = (TLObject) obj;
                if (TextUtils.equals(i15Var.j2, (String) obj2)) {
                    i15Var.k2 = -1;
                    i15Var.e2.clear();
                    i15Var.f2.clear();
                    if (tLObject4 instanceof fid) {
                        fid fidVar = (fid) tLObject4;
                        gg7 w1 = gg7.w1(i15Var.a);
                        w1.o4(fidVar.users, false);
                        w1.h4(fidVar.chats, false);
                        HashSet hashSet = new HashSet();
                        i15Var.U0(fidVar.my_results, hashSet);
                        i15Var.U0(fidVar.results, hashSet);
                    }
                    i15Var.h2.O(true);
                    break;
                }
                break;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                rjf rjfVar = (rjf) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.p(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    rjfVar.a(null, str3);
                    break;
                } else {
                    c.V("proof done");
                    rjfVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 13:
                c cVar = (c) obj3;
                o75 o75Var = (o75) obj;
                if (cVar.R.get((String) obj2) == o75Var) {
                    o75Var.e = true;
                    ArrayList arrayList = o75Var.f;
                    cVar.F0(o75Var);
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj4 = arrayList.get(i3);
                        i3++;
                        ((yjf) obj4).a(o75Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    break;
                }
                break;
            case 14:
                ((w95) obj3).f = false;
                ((ol3) obj2).a((String) obj);
                break;
            case 15:
                aa5 aa5Var = (aa5) obj3;
                u1d u1dVar = (u1d) obj2;
                aa5Var.getClass();
                v62 v62Var = new v62((yjf) obj, b3);
                if (u1dVar != null && u1dVar.dapp_client_id != null && u1dVar.client_id != null && u1dVar.nonce != null) {
                    if (aa5Var.c.add(Long.valueOf(u1dVar.id))) {
                        se7 se7Var = new se7(aa5Var, u1dVar, v62Var, (byte) 24);
                        if (u1dVar.closed) {
                            se7Var.a(null);
                            break;
                        } else {
                            aa5Var.b.H0(new ih4((Object) aa5Var, (Object) se7Var, (Object) u1dVar, (byte) 18));
                            break;
                        }
                    } else {
                        v62Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    v62Var.a("Missing TON Connect session data");
                    break;
                }
                break;
            case 16:
                ((ye2) obj3).a((v7c) obj2, (String) obj);
                break;
            case 17:
                x95 x95Var = (x95) obj2;
                k61 k61Var = (k61) obj;
                if (!((mk3) obj3).canScrollVertically(1)) {
                    x95Var.p = true;
                }
                if (x95Var.p && !x95Var.m && !x95Var.n) {
                    z2 = true;
                }
                k61Var.setEnabled(z2);
                break;
            case 18:
                aa5 aa5Var2 = (aa5) obj3;
                se7 se7Var2 = (se7) obj2;
                u1d u1dVar2 = (u1d) obj;
                c cVar2 = aa5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G != null ? (byte[]) G.clone() : null;
                if (A != null && bArr != null) {
                    cVar2.H(true, false, false, new bn1(aa5Var2, se7Var2, u1dVar2, A, bArr, (byte) 6));
                    break;
                } else {
                    se7Var2.a("Wallet is not ready");
                    break;
                }
            case 19:
                aa5 aa5Var3 = (aa5) obj3;
                w95 w95Var = (w95) obj2;
                aa5Var3.getClass();
                ol3 ol3Var = new ol3((o95) obj, (byte) 15);
                u1d u1dVar3 = w95Var.e;
                if (!u1dVar3.closed && !u1dVar3.closing && u1dVar3.manifest_error == null && u1dVar3.manifest != null) {
                    if (w95Var.f) {
                        ol3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        w95Var.f = true;
                        aa5Var3.b.H0(new wo1(aa5Var3, w95Var, ol3Var, u1dVar3, (byte) 27));
                        break;
                    }
                } else {
                    ol3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                la5 la5Var = (la5) obj;
                oa5.a.remove((cv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    j41.d0(rf6.M0(2131742268, null));
                    la5Var.a();
                    break;
                }
                break;
            case 21:
                na5 na5Var = (na5) obj3;
                k61 k61Var2 = (k61) obj2;
                k61 k61Var3 = (k61) obj;
                boolean a = na5Var.a();
                k61Var2.setEnabled((a || na5Var.d) ? false : true);
                if (!a && !na5Var.d) {
                    z = true;
                }
                k61Var3.setEnabled(z);
                break;
            case 22:
                sa5 sa5Var = (sa5) obj3;
                jxb jxbVar = (jxb) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (jxbVar != null) {
                    sa5Var.a.b(false);
                    j41.c0(jxbVar);
                    break;
                } else if (loa.d(flb.a, tLObject5)) {
                    sa5Var.a.b(false);
                    loa.v(null, 2131743292, j41.b0(sa5Var), null);
                    break;
                } else {
                    sa5Var.finishFragment();
                    break;
                }
            case 23:
                jf5 jf5Var = (jf5) obj3;
                qe5 qe5Var = (qe5) obj2;
                qe5 qe5Var2 = (qe5) obj;
                ValueAnimator valueAnimator = jf5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                qe5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new hf5(jf5Var, qe5Var, b2)).setDuration(100L).start();
                if (qe5Var2 != null) {
                    qe5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new oe5(qe5Var2, b2)).start();
                    break;
                }
                break;
            case 24:
                kg5 kg5Var = (kg5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                mg5 mg5Var = kg5Var.M;
                sz9 sz9Var = kg5Var.f;
                if (kg5Var.n) {
                    kg5Var.h = null;
                    kg5Var.d = arrayList2;
                    kg5Var.e = arrayList3;
                    sz9Var.f(arrayList2, null);
                    mg5Var.B0(kg5Var.L);
                    kg5Var.f();
                    if (kg5Var.n && !sz9Var.e() && kg5Var.b() == 0) {
                        mg5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 25:
                wn0 wn0Var = (wn0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    u11 u11Var = (u11) arrayList4.get(i6);
                    if (wn0.n(u11Var.c, str4) || ((d7gVar = u11Var.d) != null && (wn0.n(d7gVar.c, str4) || wn0.n(u11Var.d.d, str4)))) {
                        arrayList5.add(u11Var);
                    }
                }
                pm.h3(new b85(wn0Var, arrayList5, (byte) 12));
                break;
            case 26:
                ((op5) obj3).a.a((Bitmap) obj2, (qq4) obj);
                break;
            case 27:
                String str5 = (String) obj2;
                wd4 wd4Var = (wd4) obj;
                sq5 sq5Var = (sq5) ((pe) obj3).c;
                HashMap hashMap2 = sq5Var.h;
                ?? r2 = sq5Var.i;
                gq5 gq5Var = (gq5) hashMap2.remove(str5);
                if (gq5Var != null) {
                    ArrayList arrayList6 = gq5Var.v;
                    sq5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) gq5Var.x.get(i7);
                        String str7 = (String) gq5Var.y.get(i7);
                        int intValue = ((Integer) gq5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) gq5Var.w.get(i7)).intValue();
                        gq5 gq5Var2 = (gq5) r2.get(str6);
                        if (gq5Var2 == null) {
                            gq5Var2 = new gq5(sq5Var);
                            gq5Var2.a = gq5Var.a;
                            gq5Var2.h = gq5Var.h;
                            gq5Var2.o = gq5Var.o;
                            gq5Var2.p = wd4Var.g();
                            gq5Var2.j = gq5Var.j;
                            gq5Var2.c = gq5Var.c;
                            gq5Var2.d = str6;
                            gq5Var2.i = gq5Var.i;
                            gq5Var2.m = intValue;
                            gq5Var2.g = gq5Var.g;
                            gq5Var2.r = gq5Var.r;
                            gq5Var2.u = new hq5(sq5Var, gq5Var2);
                            gq5Var2.f = str7;
                            gq5Var2.l = gq5Var.l;
                            gq5Var2.n = gq5Var.n;
                            r2.put(str6, gq5Var2);
                            sq5Var.j.add(sq5.j(str6));
                            arrayList7.add(gq5Var2.u);
                        }
                        gq5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        hq5 hq5Var = (hq5) arrayList7.get(i8);
                        gq5 gq5Var3 = hq5Var.c;
                        if (gq5Var3.m == 1) {
                            sq5Var.q.b(hq5Var);
                        } else {
                            ax2 ax2Var = sq5Var.p;
                            boolean z3 = gq5Var3.a;
                            if (!z3) {
                                ax2Var.getClass();
                                hq5Var = new xq3(z3 ? 1 : 0, hq5Var);
                            }
                            ((wq3) ax2Var.b).execute(hq5Var);
                        }
                    }
                    break;
                }
                break;
            case 28:
                ((hq5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            default:
                pv5 pv5Var = (pv5) obj3;
                m9c m9cVar = (m9c) obj2;
                String str8 = (String) obj;
                if (!pv5Var.Q) {
                    pv5Var.f.setText(m9cVar.value);
                    gg7.g1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ih4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ ih4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, rjf rjfVar) {
        this.a = (byte) 12;
        this.d = importedWalletProof;
        this.b = exc;
        this.c = rjfVar;
    }
}
