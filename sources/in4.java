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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ in4(a35 a35Var, TLObject tLObject, wp7 wp7Var) {
        this.a = (byte) 8;
        this.c = a35Var;
        this.d = tLObject;
        this.b = wp7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v37, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v72, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r5v5, types: [mv3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        p3f p3fVar;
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
                mn4 mn4Var = (mn4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = mn4Var.q1;
                yn4.F0((TLRPC.TL_error) obj2, eVar, new w51(mn4Var.U1, null));
                if (tLObject instanceof ohc) {
                    wp7.g1().edit().putBoolean("n_0", true).apply();
                    mn4Var.dismiss();
                    eVar.getMessagesController().p3(true, null);
                    eVar.presentFragment(new vm4(mn4Var.S1, ((ohc) tLObject).invite));
                    break;
                }
                break;
            case 1:
                sn4 sn4Var = (sn4) obj3;
                rn4 rn4Var = (rn4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    w51.b0(sn4Var.a).t(oo6.M0(2131743328, null), null).j();
                    an.r(rn4Var);
                    break;
                }
                break;
            case 2:
                co4 co4Var = (co4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                fo4 fo4Var = co4Var.N;
                int[] iArr3 = fo4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!fo4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, fo4Var.g(!co4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = co4Var.Y;
                if (i4 != 0 && (i = co4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i) << 2);
                    GLES20.glReadPixels(0, 0, co4Var.Y, co4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(co4Var.Y, co4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 3:
                df dfVar = (df) obj2;
                cp7 cp7Var = (cp7) obj;
                FiltersSetupActivity filtersSetupActivity = ((wp4) obj3).e;
                if (dfVar != null) {
                    try {
                        dfVar.dismiss();
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().z4(cp7Var);
                ms7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new qq7(messagesStorage, cp7Var, b2));
                break;
            case 4:
                gw4 gw4Var = (gw4) obj3;
                gw4Var.t2 = -1;
                p51 I = w51.b0((e) obj2).I(R.raw.ic_delete, oo6.a0(null, null, 2131750581, gw4Var.W1), oo6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                gw4Var.u2 = true;
                gw4Var.dismiss();
                gw4Var.q1.getMessagesController().m2(gw4Var.S1);
                break;
            case 5:
                gw4 gw4Var2 = (gw4) obj3;
                gw4Var2.t2 = gw4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new k34(gw4Var2, (Pair) obj, b2));
                break;
            case 6:
                x25 x25Var = (x25) obj3;
                String str = (String) obj;
                float f = x25Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(an.q.x / 3.0f, an.M(330.0f));
                    if (obj2 instanceof f17) {
                        f17 f17Var = (f17) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        x25Var.c(f17Var, options);
                        vqb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = x25Var.c(f17Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (f17Var.T == 0 && f17Var.U == 0 && !c.isRecycled()) {
                                iArr2 = upg.b(c, true);
                                f17Var.T = iArr2[0];
                                f17Var.U = iArr2[1];
                            } else {
                                int i5 = f17Var.T;
                                if (i5 != 0 && (i2 = f17Var.U) != 0) {
                                    iArr2 = new int[]{i5, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof vqb) || (file = ((vqb) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        vqb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                an.h3(new in4(x25Var, str, pair, b2));
                break;
            case 7:
                x25 x25Var2 = (x25) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        x25.j0.put(str2, bitmap2);
                        HashMap hashMap = x25.i0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, x25Var2.V)) {
                        x25Var2.a = bitmap2;
                        ?? r1 = x25Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            x25Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            x25Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        x25Var2.h();
                        x25Var2.invalidate();
                        break;
                    } else {
                        x25.d(str2);
                        break;
                    }
                }
                break;
            case 8:
                a35 a35Var = (a35) obj3;
                TLObject tLObject2 = (TLObject) obj;
                wp7 wp7Var = (wp7) obj2;
                a35Var.r = true;
                a35Var.d = false;
                if (tLObject2 instanceof aic) {
                    aic aicVar = (aic) tLObject2;
                    wp7Var.q4(aicVar.users, false);
                    wp7Var.j4(aicVar.chats, false);
                    ms7.b0(a35Var.x.a).r1(aicVar.users, aicVar.chats, true, true);
                    a35Var.E();
                    break;
                }
                break;
            case 9:
                ((vn1) obj2).m(((i55) obj3).a, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                break;
            case 10:
                a85 a85Var = (a85) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(a85Var.j2, (String) obj2)) {
                    a85Var.k2 = -1;
                    a85Var.e2.clear();
                    a85Var.f2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        wp7 w1 = wp7.w1(a85Var.a);
                        w1.q4(tL_contacts_found.users, false);
                        w1.j4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        a85Var.U0(tL_contacts_found.my_results, hashSet);
                        a85Var.U0(tL_contacts_found.results, hashSet);
                    }
                    a85Var.h2.O(true);
                    break;
                }
                break;
            case 11:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                xfe xfeVar = (xfe) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.p(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    xfeVar.a(null, str3);
                    break;
                } else {
                    c.V("proof done");
                    xfeVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 12:
                c cVar = (c) obj3;
                je5 je5Var = (je5) obj;
                if (cVar.R.get((String) obj2) == je5Var) {
                    je5Var.e = true;
                    ArrayList arrayList = je5Var.f;
                    cVar.F0(je5Var);
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj4 = arrayList.get(i3);
                        i3++;
                        ((ege) obj4).a(je5Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    break;
                }
                break;
            case 13:
                ((qg5) obj3).f = false;
                ((dq3) obj2).a((String) obj);
                break;
            case 14:
                ug5 ug5Var = (ug5) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                ug5Var.getClass();
                y92 y92Var = new y92((ege) obj, b3);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (ug5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        ho7 ho7Var = new ho7(ug5Var, tonconnectsession, y92Var, (byte) 23);
                        if (tonconnectsession.closed) {
                            ho7Var.a(null);
                            break;
                        } else {
                            ug5Var.b.H0(new in4((Object) ug5Var, (Object) ho7Var, (Object) tonconnectsession, (byte) 17));
                            break;
                        }
                    } else {
                        y92Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    y92Var.a("Missing TON Connect session data");
                    break;
                }
                break;
            case 15:
                ((ui2) obj3).a((d4c) obj2, (String) obj);
                break;
            case 16:
                rg5 rg5Var = (rg5) obj2;
                y71 y71Var = (y71) obj;
                if (!((yo3) obj3).canScrollVertically(1)) {
                    rg5Var.p = true;
                }
                if (rg5Var.p && !rg5Var.m && !rg5Var.n) {
                    z2 = true;
                }
                y71Var.setEnabled(z2);
                break;
            case 17:
                ug5 ug5Var2 = (ug5) obj3;
                ho7 ho7Var2 = (ho7) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = ug5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                byte[] bArr = G != null ? (byte[]) G.clone() : null;
                if (A != null && bArr != null) {
                    cVar2.H(true, false, false, new jp1(ug5Var2, ho7Var2, tonconnectsession2, A, bArr, (byte) 6));
                    break;
                } else {
                    ho7Var2.a("Wallet is not ready");
                    break;
                }
            case 18:
                ug5 ug5Var3 = (ug5) obj3;
                qg5 qg5Var = (qg5) obj2;
                ug5Var3.getClass();
                dq3 dq3Var = new dq3((jg5) obj, (byte) 15);
                TL_wallet.tonConnectSession tonconnectsession3 = qg5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (qg5Var.f) {
                        dq3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        qg5Var.f = true;
                        ug5Var3.b.H0(new wq1(ug5Var3, qg5Var, dq3Var, tonconnectsession3, (byte) 27));
                        break;
                    }
                } else {
                    dq3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                fh5 fh5Var = (fh5) obj;
                ih5.a.remove((pv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    w51.c0(oo6.M0(2131742305, null));
                    fh5Var.a();
                    break;
                }
                break;
            case 20:
                hh5 hh5Var = (hh5) obj3;
                y71 y71Var2 = (y71) obj2;
                y71 y71Var3 = (y71) obj;
                boolean a = hh5Var.a();
                y71Var2.setEnabled((a || hh5Var.d) ? false : true);
                if (!a && !hh5Var.d) {
                    z = true;
                }
                y71Var3.setEnabled(z);
                break;
            case 21:
                mh5 mh5Var = (mh5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    mh5Var.a.b(false);
                    w51.e0(tL_error);
                    break;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    mh5Var.a.b(false);
                    uwb.v(null, 2131743328, w51.b0(mh5Var), null);
                    break;
                } else {
                    mh5Var.finishFragment();
                    break;
                }
            case 22:
                on5 on5Var = (on5) obj3;
                nm5 nm5Var = (nm5) obj2;
                nm5 nm5Var2 = (nm5) obj;
                ValueAnimator valueAnimator = on5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                byte b4 = 3;
                nm5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new mn5(on5Var, nm5Var, b4)).setDuration(100L).start();
                if (nm5Var2 != null) {
                    nm5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new lm5(nm5Var2, b4)).start();
                    break;
                }
                break;
            case 23:
                ro5 ro5Var = (ro5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                to5 to5Var = ro5Var.M;
                pca pcaVar = ro5Var.f;
                if (ro5Var.n) {
                    ro5Var.h = null;
                    ro5Var.d = arrayList2;
                    ro5Var.e = arrayList3;
                    pcaVar.f(arrayList2, null);
                    to5Var.C0(ro5Var.L);
                    ro5Var.f();
                    if (ro5Var.n && !pcaVar.e() && ro5Var.b() == 0) {
                        to5Var.s.e(false, true);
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
                    g31 g31Var = (g31) arrayList4.get(i6);
                    if (yo0.n(g31Var.c, str4) || ((p3fVar = g31Var.d) != null && (yo0.n(p3fVar.c, str4) || yo0.n(g31Var.d.d, str4)))) {
                        arrayList5.add(g31Var);
                    }
                }
                an.h3(new xe5(yo0Var, arrayList5, (byte) 12));
                break;
            case 25:
                ((gy5) obj3).a.a((Bitmap) obj2, (bx4) obj);
                break;
            case 26:
                String str5 = (String) obj2;
                qj4 qj4Var = (qj4) obj;
                lz5 lz5Var = ((vy5) obj3).b;
                HashMap hashMap2 = lz5Var.h;
                ?? r2 = lz5Var.i;
                zy5 zy5Var = (zy5) hashMap2.remove(str5);
                if (zy5Var != null) {
                    ArrayList arrayList6 = zy5Var.v;
                    lz5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                        String str6 = (String) zy5Var.x.get(i7);
                        String str7 = (String) zy5Var.y.get(i7);
                        int intValue = ((Integer) zy5Var.z.get(i7)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i7);
                        int intValue2 = ((Integer) zy5Var.w.get(i7)).intValue();
                        zy5 zy5Var2 = (zy5) r2.get(str6);
                        if (zy5Var2 == null) {
                            zy5Var2 = new zy5(lz5Var);
                            zy5Var2.a = zy5Var.a;
                            zy5Var2.h = zy5Var.h;
                            zy5Var2.o = zy5Var.o;
                            zy5Var2.p = qj4Var.e();
                            zy5Var2.j = zy5Var.j;
                            zy5Var2.c = zy5Var.c;
                            zy5Var2.d = str6;
                            zy5Var2.i = zy5Var.i;
                            zy5Var2.m = intValue;
                            zy5Var2.g = zy5Var.g;
                            zy5Var2.r = zy5Var.r;
                            zy5Var2.u = new az5(lz5Var, zy5Var2);
                            zy5Var2.f = str7;
                            zy5Var2.l = zy5Var.l;
                            zy5Var2.n = zy5Var.n;
                            r2.put(str6, zy5Var2);
                            lz5Var.j.add(lz5.j(str6));
                            arrayList7.add(zy5Var2.u);
                        }
                        zy5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                        az5 az5Var = (az5) arrayList7.get(i8);
                        zy5 zy5Var3 = az5Var.c;
                        if (zy5Var3.m == 1) {
                            lz5Var.q.b(az5Var);
                        } else {
                            h13 h13Var = lz5Var.p;
                            boolean z3 = zy5Var3.a;
                            if (!z3) {
                                h13Var.getClass();
                                az5Var = new mv3(z3 ? 1 : 0, az5Var);
                            }
                            ((lv3) h13Var.b).execute(az5Var);
                        }
                    }
                    break;
                }
                break;
            case 27:
                ((az5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            case 28:
                m46 m46Var = (m46) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str8 = (String) obj;
                if (!m46Var.Q) {
                    m46Var.f.setText(tL_langPackString.value);
                    wp7.g1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
            default:
                t46 t46Var = (t46) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (t46Var.h) {
                    t46Var.d = arrayList8;
                    t46Var.e = arrayList9;
                    t46Var.f();
                    t46Var.n.r.e(false, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ in4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ in4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, xfe xfeVar) {
        this.a = (byte) 11;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = xfeVar;
    }
}
