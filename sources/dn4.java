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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dn4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, rvc rvcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = rvcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v35, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r2v64, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r5v5, types: [mu3] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        File file;
        int i2;
        kjd kjdVar;
        int i3;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 15;
        byte b4 = 2;
        Bitmap bitmap = null;
        r7 = null;
        r7 = null;
        r7 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        int i4 = 0;
        r8 = false;
        boolean z = false;
        r8 = false;
        r8 = false;
        boolean z2 = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gn4 gn4Var = (gn4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                ln4 ln4Var = gn4Var.N;
                int[] iArr3 = ln4Var.U0;
                GLES20.glBindFramebuffer(36160, iArr3 != null ? iArr3[!ln4Var.g1 ? 1 : 0] : 0);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, ln4Var.g(!gn4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = gn4Var.Y;
                if (i5 != 0 && (i = gn4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i) << 2);
                    GLES20.glReadPixels(0, 0, gn4Var.Y, gn4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(gn4Var.Y, gn4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                break;
            case 1:
                ee eeVar = (ee) obj2;
                ko7 ko7Var = (ko7) obj;
                FiltersSetupActivity filtersSetupActivity = ((zo4) obj3).e;
                if (eeVar != null) {
                    try {
                        eeVar.dismiss();
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(ko7Var);
                sr7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new dq7(messagesStorage, ko7Var, b2));
                break;
            case 2:
                jv4 jv4Var = (jv4) obj3;
                jv4Var.t2 = -1;
                w41 I = d51.b0((e) obj2).I(R.raw.ic_delete, on6.a0(null, null, 2131750617, jv4Var.W1), on6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                jv4Var.u2 = true;
                jv4Var.dismiss();
                jv4Var.q1.getMessagesController().i2(jv4Var.S1);
                break;
            case 3:
                jv4 jv4Var2 = (jv4) obj3;
                jv4Var2.t2 = jv4Var2.q1.getConnectionsManager().sendRequest((TLObject) obj2, new i24(jv4Var2, (Pair) obj, b2));
                break;
            case 4:
                a25 a25Var = (a25) obj3;
                String str = (String) obj;
                float f = a25Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(cm.q.x / 3.0f, cm.M(330.0f));
                    if (obj2 instanceof p07) {
                        p07 p07Var = (p07) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        a25Var.c(p07Var, options);
                        aqb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = a25Var.c(p07Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (p07Var.T == 0 && p07Var.U == 0 && !c.isRecycled()) {
                                iArr2 = l5f.b(c, true);
                                p07Var.T = iArr2[0];
                                p07Var.U = iArr2[1];
                            } else {
                                int i6 = p07Var.T;
                                if (i6 != 0 && (i2 = p07Var.U) != 0) {
                                    iArr2 = new int[]{i6, i2};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if (!(obj2 instanceof aqb) || (file = ((aqb) obj2).O0) == null) {
                        iArr = null;
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        aqb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                cm.f3(new dn4((Object) a25Var, (Object) str, (Object) pair, (byte) 5));
                break;
            case 5:
                a25 a25Var2 = (a25) obj3;
                String str2 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str2 != null) {
                        a25.j0.put(str2, bitmap2);
                        HashMap hashMap = a25.i0;
                        Integer num = (Integer) hashMap.get(str2);
                        if (num != null) {
                            hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str2, 1);
                        }
                    }
                    if (TextUtils.equals(str2, a25Var2.V)) {
                        a25Var2.a = bitmap2;
                        ?? r1 = a25Var2.d;
                        if (iArr4 == null) {
                            r1.setShader(null);
                            a25Var2.e = null;
                        } else {
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            a25Var2.e = linearGradient;
                            r1.setShader(linearGradient);
                        }
                        a25Var2.h();
                        a25Var2.invalidate();
                        break;
                    } else {
                        a25.d(str2);
                        break;
                    }
                }
                break;
            case 6:
                d25 d25Var = (d25) obj3;
                TLObject tLObject = (TLObject) obj2;
                ep7 ep7Var = (ep7) obj;
                d25Var.r = true;
                d25Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    ep7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ep7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    sr7.a0(d25Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    d25Var.E();
                    break;
                }
                break;
            case 7:
                ((en1) obj2).n(((k45) obj3).a, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                break;
            case 8:
                y65 y65Var = (y65) obj3;
                TLObject tLObject2 = (TLObject) obj;
                if (TextUtils.equals(y65Var.j2, (String) obj2)) {
                    y65Var.k2 = -1;
                    y65Var.e2.clear();
                    y65Var.f2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        ep7 s1 = ep7.s1(y65Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        y65Var.T0(tL_contacts_found.my_results, hashSet);
                        y65Var.T0(tL_contacts_found.results, hashSet);
                    }
                    y65Var.h2.O(true);
                    break;
                }
                break;
            case 9:
                c cVar = (c) obj3;
                id5 id5Var = (id5) obj;
                if (cVar.R.get((String) obj2) == id5Var) {
                    id5Var.e = true;
                    ArrayList arrayList = id5Var.f;
                    cVar.C0(id5Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((yvc) obj4).a(id5Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    break;
                }
                break;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                rvc rvcVar = (rvc) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str3 = "PROOF_ERROR";
                    sb.append((exc == null || exc.getMessage() == null) ? "PROOF_ERROR" : exc.getMessage());
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str3 = exc.getMessage();
                    }
                    rvcVar.a(null, str3);
                    break;
                } else {
                    c.S("proof done");
                    rvcVar.a(importedWalletProof, null);
                    break;
                }
                break;
            case 11:
                ((rf5) obj3).f = false;
                ((gp3) obj2).a((String) obj);
                break;
            case 12:
                wf5 wf5Var = (wf5) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                wf5Var.getClass();
                j92 j92Var = new j92((yvc) obj, b4);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (wf5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        sd sdVar = new sd(wf5Var, tonconnectsession, j92Var, (byte) 22);
                        if (tonconnectsession.closed) {
                            sdVar.a(null);
                            break;
                        } else {
                            wf5Var.b.E0(new dn4(wf5Var, sdVar, tonconnectsession, b3));
                            break;
                        }
                    } else {
                        j92Var.a("A TON Connect operation is already in progress");
                        break;
                    }
                } else {
                    j92Var.a("Missing TON Connect session data");
                    break;
                }
                break;
            case 13:
                ((ai2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                break;
            case 14:
                sf5 sf5Var = (sf5) obj2;
                f71 f71Var = (f71) obj;
                if (!((bo3) obj3).canScrollVertically(1)) {
                    sf5Var.p = true;
                }
                if (sf5Var.p && !sf5Var.m && !sf5Var.n) {
                    z2 = true;
                }
                f71Var.setEnabled(z2);
                break;
            case 15:
                wf5 wf5Var2 = (wf5) obj3;
                sd sdVar2 = (sd) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = wf5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                if (y != null && bArr != null) {
                    cVar2.F(true, false, false, new so1(wf5Var2, sdVar2, tonconnectsession2, y, bArr, (byte) 5));
                    break;
                } else {
                    sdVar2.a("Wallet is not ready");
                    break;
                }
            case 16:
                wf5 wf5Var3 = (wf5) obj3;
                rf5 rf5Var = (rf5) obj2;
                wf5Var3.getClass();
                gp3 gp3Var = new gp3((kf5) obj, b3);
                TL_wallet.tonConnectSession tonconnectsession3 = rf5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (rf5Var.f) {
                        gp3Var.a("A TON Connect operation is already in progress");
                        break;
                    } else {
                        rf5Var.f = true;
                        wf5Var3.b.E0(new eq1((Object) wf5Var3, (Object) rf5Var, (Object) gp3Var, (Object) tonconnectsession3, (byte) 29));
                        break;
                    }
                } else {
                    gp3Var.a("The dApp manifest is unavailable or the session is closed");
                    break;
                }
                break;
            case 17:
                boolean[] zArr = (boolean[]) obj2;
                jg5 jg5Var = (jg5) obj;
                mg5.a.remove((ru) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    d51.c0(on6.M0(2131742378, null));
                    jg5Var.a();
                    break;
                }
                break;
            case 18:
                lg5 lg5Var = (lg5) obj3;
                f71 f71Var2 = (f71) obj2;
                f71 f71Var3 = (f71) obj;
                boolean a = lg5Var.a();
                f71Var2.setEnabled((a || lg5Var.d) ? false : true);
                if (!a && !lg5Var.d) {
                    z = true;
                }
                f71Var3.setEnabled(z);
                break;
            case 19:
                qg5 qg5Var = (qg5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject3 = (TLObject) obj;
                if (tL_error != null) {
                    qg5Var.a.b(false);
                    d51.e0(tL_error);
                    break;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    qg5Var.a.b(false);
                    cyb.v(null, 2131743401, d51.b0(qg5Var), null);
                    break;
                } else {
                    qg5Var.finishFragment();
                    break;
                }
            case 20:
                sm5 sm5Var = (sm5) obj3;
                rl5 rl5Var = (rl5) obj2;
                rl5 rl5Var2 = (rl5) obj;
                ValueAnimator valueAnimator = sm5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                byte b5 = 3;
                rl5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new qm5(sm5Var, rl5Var, b5)).setDuration(100L).start();
                if (rl5Var2 != null) {
                    rl5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new pl5(rl5Var2, b5)).start();
                    break;
                }
                break;
            case 21:
                vn5 vn5Var = (vn5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                xn5 xn5Var = vn5Var.M;
                ica icaVar = vn5Var.f;
                if (vn5Var.n) {
                    vn5Var.h = null;
                    vn5Var.d = arrayList2;
                    vn5Var.e = arrayList3;
                    icaVar.f(arrayList2, null);
                    xn5Var.C0(vn5Var.L);
                    vn5Var.f();
                    if (vn5Var.n && !icaVar.e() && vn5Var.b() == 0) {
                        xn5Var.s.e(false, true);
                        break;
                    }
                }
                break;
            case 22:
                co0 co0Var = (co0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str4 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    n21 n21Var = (n21) arrayList4.get(i7);
                    if (co0.n(n21Var.c, str4) || ((kjdVar = n21Var.d) != null && (co0.n(kjdVar.c, str4) || co0.n(n21Var.d.d, str4)))) {
                        arrayList5.add(n21Var);
                    }
                }
                cm.f3(new dg5(co0Var, arrayList5, (byte) 10));
                break;
            case 23:
                ((kx5) obj3).a.a((Bitmap) obj2, (ew4) obj);
                break;
            case 24:
                String str5 = (String) obj2;
                ui4 ui4Var = (ui4) obj;
                py5 py5Var = ((zx5) obj3).b;
                HashMap hashMap2 = py5Var.h;
                ?? r2 = py5Var.i;
                dy5 dy5Var = (dy5) hashMap2.remove(str5);
                if (dy5Var != null) {
                    ArrayList arrayList6 = dy5Var.v;
                    py5Var.g.remove(str5);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str6 = (String) dy5Var.x.get(i8);
                        String str7 = (String) dy5Var.y.get(i8);
                        int intValue = ((Integer) dy5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) dy5Var.w.get(i8)).intValue();
                        dy5 dy5Var2 = (dy5) r2.get(str6);
                        if (dy5Var2 == null) {
                            dy5Var2 = new dy5(py5Var);
                            dy5Var2.a = dy5Var.a;
                            dy5Var2.h = dy5Var.h;
                            dy5Var2.o = dy5Var.o;
                            dy5Var2.p = ui4Var.e();
                            dy5Var2.j = dy5Var.j;
                            dy5Var2.c = dy5Var.c;
                            dy5Var2.d = str6;
                            dy5Var2.i = dy5Var.i;
                            dy5Var2.m = intValue;
                            dy5Var2.g = dy5Var.g;
                            dy5Var2.r = dy5Var.r;
                            dy5Var2.u = new ey5(py5Var, dy5Var2);
                            dy5Var2.f = str7;
                            dy5Var2.l = dy5Var.l;
                            dy5Var2.n = dy5Var.n;
                            r2.put(str6, dy5Var2);
                            py5Var.j.add(py5.j(str6));
                            arrayList7.add(dy5Var2.u);
                        }
                        dy5Var2.a(imageReceiver, str6, str7, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        ey5 ey5Var = (ey5) arrayList7.get(i9);
                        dy5 dy5Var3 = ey5Var.c;
                        if (dy5Var3.m == 1) {
                            py5Var.q.b(ey5Var);
                        } else {
                            o03 o03Var = py5Var.p;
                            boolean z3 = dy5Var3.a;
                            if (!z3) {
                                o03Var.getClass();
                                ey5Var = new mu3(z3 ? 1 : 0, ey5Var);
                            }
                            ((lu3) o03Var.b).execute(ey5Var);
                        }
                    }
                    break;
                }
                break;
            case 25:
                ((ey5) obj3).c.c((Drawable) obj2, (String) obj);
                break;
            case 26:
                o36 o36Var = (o36) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str8 = (String) obj;
                if (!o36Var.Q) {
                    o36Var.f.setText(tL_langPackString.value);
                    ep7.e1().edit().putString("language_showed2", str8.toLowerCase()).apply();
                    break;
                }
                break;
            case 27:
                v36 v36Var = (v36) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (v36Var.h) {
                    v36Var.d = arrayList8;
                    v36Var.e = arrayList9;
                    v36Var.f();
                    v36Var.n.r.e(false, true);
                    break;
                }
                break;
            case 28:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((r46) obj3).e2 = true;
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                m46 m46Var = ((l46) obj3).a;
                if (tL_error2 == null) {
                    boolean z4 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    r46 r46Var = m46Var.c;
                    if (z4) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = r46Var.m1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (r46Var.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            break;
                        }
                    } else {
                        TLRPC.ChatFull chatFull2 = r46Var.m1;
                        if (chatFull2 != null) {
                            int i10 = chatFull2.invitesCount - 1;
                            chatFull2.invitesCount = i10;
                            if (i10 < 0) {
                                chatFull2.invitesCount = 0;
                            }
                            sr7.a0(r46Var.a).A1(r46Var.m1.invitesCount, r46Var.Z1);
                        }
                        sh1 sh1Var = r46Var.c2;
                        if (sh1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = r46Var.k1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            ci1 ci1Var = sh1Var.a;
                            ArrayList arrayList10 = ci1Var.t0;
                            int size2 = arrayList10.size();
                            tL_chatInviteExported2.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = ztc.h(ci1Var.getAccountInstance().a).n;
                            i3 = ((e) ci1Var).currentAccount;
                            if (new ug7(i3, tL_channelAdminLogEvent, ci1Var.s0, ci1Var.r0, ci1Var.f, ci1Var.X, true).U != ed2.y) {
                                ci1Var.W0();
                                int size3 = arrayList10.size() - size2;
                                if (size3 > 0) {
                                    ci1Var.H0.N = true;
                                    zh1 zh1Var = ci1Var.I;
                                    zh1Var.p(zh1Var.h, size3);
                                    ci1Var.g1();
                                }
                                ci1Var.D0.remove(tL_chatInviteExported2.link);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ dn4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
