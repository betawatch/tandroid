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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ rt6(pw2 pw2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = pw2Var;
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
                nv6 nv6Var = (nv6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                ArrayList arrayList4 = (ArrayList) this.h;
                fl6 fl6Var = (fl6) this.n;
                fl6 fl6Var2 = (fl6) this.r;
                nv6Var.getMessagesController().j4(arrayList, z2);
                nv6Var.getMessagesController().c4(arrayList2, z2);
                int size = arrayList3.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList3.get(i2);
                    if ((z77.n1(message) instanceof TLRPC.TL_messageMediaDocument) || (z77.n1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i++;
                    }
                    arrayList4.add(new z77(nv6Var.currentAccount, message, fl6Var, fl6Var2, false, i < 30));
                }
                gl.d3(new cu6(nv6Var, arrayList4, r4));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                pw2 pw2Var = (pw2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                pw2Var.a0 = hashMap;
                pw2Var.Z = hashMap2;
                pw2Var.e = false;
                pw2Var.r = true;
                if (z3) {
                    pw2Var.h = true;
                }
                if (!pw2Var.x.isEmpty() && pw2Var.h) {
                    pw2Var.c(pw2Var.x, null, null, null);
                    pw2Var.x.clear();
                }
                gl.d3(new bw2(pw2Var, hashMap3, arrayList5, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.d(new tv2(pw2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                o51 o51Var = (o51) this.c;
                c cVar = (c) this.d;
                x75 x75Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                s75 s75Var = (s75) this.f;
                TextView textView = (TextView) this.h;
                ne0 ne0Var = (ne0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z4) {
                    o51Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || o51Var.R) ? false : true);
                    break;
                } else {
                    ArrayList arrayList6 = x75Var.d;
                    int size2 = arrayList6.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            Object obj = arrayList6.get(i3);
                            i3++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                s75Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = s75Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    o51Var.setEnabled(z5 && !s75Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(ue6.V(null, null, 2131742801, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            ne0Var.q(iq5.p(c3d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num != null) {
                        textView2.setText(ue6.a0(str, str, 2131742564, num));
                        break;
                    } else if (z5) {
                        x75Var.getClass();
                        textView2.setText(ue6.M0(x75.w(s75Var) ? 2131742802 : 2131742804, str));
                        break;
                    } else {
                        textView2.setText(ue6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742554 : 2131748525, str));
                        break;
                    }
                }
                break;
            case 4:
                v47 v47Var = (v47) this.c;
                String str2 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str3 = (String) this.h;
                vi7 vi7Var = (vi7) this.n;
                String str4 = (String) this.r;
                a57 a57Var = v47Var.W;
                if (str2.equals(v47Var.s0)) {
                    v47Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        v47Var.T(false, user, str2, str3);
                    } else if (a57Var != null) {
                        a57Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            vi7Var.w1(str4, tL_messages_botResults);
                        }
                        v47Var.t0 = tL_messages_botResults.next_offset;
                        if (v47Var.U == null) {
                            v47Var.U = tL_messages_botResults.switch_pm;
                        }
                        v47Var.V = tL_messages_botResults.switch_webview;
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
                        if (v47Var.S == null || str3.length() == 0) {
                            v47Var.S = tL_messages_botResults.results;
                            v47Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            v47Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                v47Var.t0 = "";
                            }
                            z = true;
                        }
                        ok6 ok6Var = v47Var.q0;
                        if (ok6Var != null) {
                            gl.r(ok6Var);
                            v47Var.q0 = null;
                        }
                        v47Var.J = null;
                        v47Var.B0 = null;
                        v47Var.y = null;
                        v47Var.E = null;
                        v47Var.K = null;
                        v47Var.R = null;
                        v47Var.N = null;
                        v47Var.O = null;
                        v47Var.L = null;
                        v47Var.Q = null;
                        v47Var.p0 = false;
                        a57Var.a((v47Var.S.isEmpty() && v47Var.U == null && v47Var.V == null) ? false : true);
                        if (z) {
                            r4 = (v47Var.U == null && v47Var.V == null) ? (byte) 0 : (byte) 1;
                            v47Var.g(((v47Var.S.size() - tL_messages_botResults.results.size()) + r4) - 1);
                            v47Var.p((v47Var.S.size() - tL_messages_botResults.results.size()) + r4, tL_messages_botResults.results.size());
                            break;
                        } else {
                            v47Var.f();
                            break;
                        }
                    }
                }
                break;
            default:
                oca ocaVar = (oca) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z7 = this.b;
                z77 z77Var = (z77) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                ov1 ov1Var = (ov1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    ocaVar.m0(z7, z77Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, ov1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rt6(oca ocaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ov1 ov1Var) {
        this.a = (byte) 5;
        this.c = ocaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = z77Var;
        this.n = keyboardButtonProto;
        this.r = ov1Var;
    }

    public /* synthetic */ rt6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ rt6(CameraController cameraController, Camera camera, CameraSession cameraSession, boolean z, File file, CameraInfo cameraInfo, CameraController.VideoTakeCallback videoTakeCallback, Runnable runnable) {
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

    public /* synthetic */ rt6(boolean z, o51 o51Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, s75 s75Var, TextView textView, ne0 ne0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = o51Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = s75Var;
        this.h = textView;
        this.n = ne0Var;
        this.r = textView2;
    }
}
