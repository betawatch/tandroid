// default package

import android.hardware.Camera;
import android.widget.TextView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraInfo;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ mu6(jx2 jx2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = jx2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z;
        switch (this.a) {
            case 0:
                iw6 iw6Var = (iw6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                ArrayList arrayList4 = (ArrayList) this.h;
                bm6 bm6Var = (bm6) this.n;
                bm6 bm6Var2 = (bm6) this.r;
                iw6Var.getMessagesController().k4(arrayList, z2);
                iw6Var.getMessagesController().d4(arrayList2, z2);
                int size = arrayList3.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList3.get(i2);
                    if ((u87.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (u87.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i++;
                    }
                    arrayList4.add(new u87(iw6Var.currentAccount, message, bm6Var, bm6Var2, false, i < 30));
                }
                pl.e3(new xu6(iw6Var, arrayList4, r4));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                jx2 jx2Var = (jx2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                jx2Var.a0 = hashMap;
                jx2Var.Z = hashMap2;
                jx2Var.e = false;
                jx2Var.r = true;
                if (z3) {
                    jx2Var.h = true;
                }
                if (!jx2Var.x.isEmpty() && jx2Var.h) {
                    jx2Var.c(jx2Var.x, null, null, null);
                    jx2Var.x.clear();
                }
                pl.e3(new vw2(jx2Var, hashMap3, arrayList5, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new nw2(jx2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                b61 b61Var = (b61) this.c;
                c cVar = (c) this.d;
                t85 t85Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                o85 o85Var = (o85) this.f;
                TextView textView = (TextView) this.h;
                bf0 bf0Var = (bf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z4) {
                    b61Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || b61Var.R) ? false : true);
                    break;
                } else {
                    ArrayList arrayList6 = t85Var.d;
                    int size2 = arrayList6.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            Object obj = arrayList6.get(i3);
                            i3++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                o85Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = o85Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    b61Var.setEnabled(z5 && !o85Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(qf6.V(null, null, 2131742795, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            bf0Var.q(er5.p(b4d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num != null) {
                        textView2.setText(qf6.a0(str, str, 2131742558, num));
                        break;
                    } else if (z5) {
                        t85Var.getClass();
                        textView2.setText(qf6.M0(t85.w(o85Var) ? 2131742796 : 2131742798, str));
                        break;
                    } else {
                        textView2.setText(qf6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742548 : 2131748522, str));
                        break;
                    }
                }
                break;
            case 4:
                q57 q57Var = (q57) this.c;
                String str2 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str3 = (String) this.h;
                pj7 pj7Var = (pj7) this.n;
                String str4 = (String) this.r;
                v57 v57Var = q57Var.W;
                if (str2.equals(q57Var.s0)) {
                    q57Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        q57Var.T(false, user, str2, str3);
                    } else if (v57Var != null) {
                        v57Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            pj7Var.x1(str4, tL_messages_botResults);
                        }
                        q57Var.t0 = tL_messages_botResults.next_offset;
                        if (q57Var.U == null) {
                            q57Var.U = tL_messages_botResults.switch_pm;
                        }
                        q57Var.V = tL_messages_botResults.switch_webview;
                        int i4 = 0;
                        while (i4 < tL_messages_botResults.results.size()) {
                            TLRPC.BotInlineResult botInlineResult = tL_messages_botResults.results.get(i4);
                            if (!(botInlineResult.document instanceof TLRPC.TL_document) && !(botInlineResult.photo instanceof TLRPC.TL_photo) && !"game".equals(botInlineResult.type) && botInlineResult.content == null && (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaAuto)) {
                                tL_messages_botResults.results.remove(i4);
                                i4--;
                            }
                            botInlineResult.query_id = tL_messages_botResults.query_id;
                            i4++;
                        }
                        if (q57Var.S == null || str3.length() == 0) {
                            q57Var.S = tL_messages_botResults.results;
                            q57Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            q57Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                q57Var.t0 = "";
                            }
                            z = true;
                        }
                        kl6 kl6Var = q57Var.q0;
                        if (kl6Var != null) {
                            pl.r(kl6Var);
                            q57Var.q0 = null;
                        }
                        q57Var.J = null;
                        q57Var.B0 = null;
                        q57Var.y = null;
                        q57Var.E = null;
                        q57Var.K = null;
                        q57Var.R = null;
                        q57Var.N = null;
                        q57Var.O = null;
                        q57Var.L = null;
                        q57Var.Q = null;
                        q57Var.p0 = false;
                        v57Var.a((q57Var.S.isEmpty() && q57Var.U == null && q57Var.V == null) ? false : true);
                        if (z) {
                            r4 = (q57Var.U == null && q57Var.V == null) ? (byte) 0 : (byte) 1;
                            q57Var.g(((q57Var.S.size() - tL_messages_botResults.results.size()) + r4) - 1);
                            q57Var.p((q57Var.S.size() - tL_messages_botResults.results.size()) + r4, tL_messages_botResults.results.size());
                            break;
                        } else {
                            q57Var.f();
                            break;
                        }
                    }
                }
                break;
            default:
                dda ddaVar = (dda) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z7 = this.b;
                u87 u87Var = (u87) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                cw1 cw1Var = (cw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    ddaVar.m0(z7, u87Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, cw1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mu6(dda ddaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, u87 u87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cw1 cw1Var) {
        this.a = (byte) 5;
        this.c = ddaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = u87Var;
        this.n = keyboardButtonProto;
        this.r = cw1Var;
    }

    public /* synthetic */ mu6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = serializable;
        this.b = z;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable2;
        this.n = obj4;
        this.r = obj5;
    }

    public /* synthetic */ mu6(CameraController cameraController, Camera camera, CameraSession cameraSession, boolean z, File file, CameraInfo cameraInfo, CameraController.VideoTakeCallback videoTakeCallback, Runnable runnable) {
        this.a = (byte) 1;
        this.c = cameraController;
        this.d = camera;
        this.e = cameraSession;
        this.b = z;
        this.f = file;
        this.h = cameraInfo;
        this.n = videoTakeCallback;
        this.r = runnable;
    }

    public /* synthetic */ mu6(boolean z, b61 b61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, o85 o85Var, TextView textView, bf0 bf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = b61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = o85Var;
        this.h = textView;
        this.n = bf0Var;
        this.r = textView2;
    }
}
