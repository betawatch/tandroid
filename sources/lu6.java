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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ lu6(ix2 ix2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = ix2Var;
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
                hw6 hw6Var = (hw6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                ArrayList arrayList4 = (ArrayList) this.h;
                am6 am6Var = (am6) this.n;
                am6 am6Var2 = (am6) this.r;
                hw6Var.getMessagesController().i4(arrayList, z2);
                hw6Var.getMessagesController().b4(arrayList2, z2);
                int size = arrayList3.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList3.get(i2);
                    if ((t87.n1(message) instanceof TLRPC.TL_messageMediaDocument) || (t87.n1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i++;
                    }
                    arrayList4.add(new t87(hw6Var.currentAccount, message, am6Var, am6Var2, false, i < 30));
                }
                ol.d3(new wu6(hw6Var, arrayList4, r4));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                ix2 ix2Var = (ix2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                ix2Var.a0 = hashMap;
                ix2Var.Z = hashMap2;
                ix2Var.e = false;
                ix2Var.r = true;
                if (z3) {
                    ix2Var.h = true;
                }
                if (!ix2Var.x.isEmpty() && ix2Var.h) {
                    ix2Var.c(ix2Var.x, null, null, null);
                    ix2Var.x.clear();
                }
                ol.d3(new uw2(ix2Var, hashMap3, arrayList5, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.d(new mw2(ix2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                a61 a61Var = (a61) this.c;
                c cVar = (c) this.d;
                s85 s85Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                n85 n85Var = (n85) this.f;
                TextView textView = (TextView) this.h;
                af0 af0Var = (af0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z4) {
                    a61Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || a61Var.R) ? false : true);
                    break;
                } else {
                    ArrayList arrayList6 = s85Var.d;
                    int size2 = arrayList6.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            Object obj = arrayList6.get(i3);
                            i3++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                n85Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = n85Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    a61Var.setEnabled(z5 && !n85Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(pf6.V(null, null, 2131742797, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            af0Var.q(dr5.p(b4d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num != null) {
                        textView2.setText(pf6.a0(str, str, 2131742560, num));
                        break;
                    } else if (z5) {
                        s85Var.getClass();
                        textView2.setText(pf6.M0(s85.w(n85Var) ? 2131742798 : 2131742800, str));
                        break;
                    } else {
                        textView2.setText(pf6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742550 : 2131748522, str));
                        break;
                    }
                }
                break;
            case 4:
                p57 p57Var = (p57) this.c;
                String str2 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str3 = (String) this.h;
                pj7 pj7Var = (pj7) this.n;
                String str4 = (String) this.r;
                u57 u57Var = p57Var.W;
                if (str2.equals(p57Var.s0)) {
                    p57Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        p57Var.T(false, user, str2, str3);
                    } else if (u57Var != null) {
                        u57Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            pj7Var.w1(str4, tL_messages_botResults);
                        }
                        p57Var.t0 = tL_messages_botResults.next_offset;
                        if (p57Var.U == null) {
                            p57Var.U = tL_messages_botResults.switch_pm;
                        }
                        p57Var.V = tL_messages_botResults.switch_webview;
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
                        if (p57Var.S == null || str3.length() == 0) {
                            p57Var.S = tL_messages_botResults.results;
                            p57Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            p57Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                p57Var.t0 = "";
                            }
                            z = true;
                        }
                        jl6 jl6Var = p57Var.q0;
                        if (jl6Var != null) {
                            ol.r(jl6Var);
                            p57Var.q0 = null;
                        }
                        p57Var.J = null;
                        p57Var.B0 = null;
                        p57Var.y = null;
                        p57Var.E = null;
                        p57Var.K = null;
                        p57Var.R = null;
                        p57Var.N = null;
                        p57Var.O = null;
                        p57Var.L = null;
                        p57Var.Q = null;
                        p57Var.p0 = false;
                        u57Var.a((p57Var.S.isEmpty() && p57Var.U == null && p57Var.V == null) ? false : true);
                        if (z) {
                            r4 = (p57Var.U == null && p57Var.V == null) ? (byte) 0 : (byte) 1;
                            p57Var.g(((p57Var.S.size() - tL_messages_botResults.results.size()) + r4) - 1);
                            p57Var.p((p57Var.S.size() - tL_messages_botResults.results.size()) + r4, tL_messages_botResults.results.size());
                            break;
                        } else {
                            p57Var.f();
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
                t87 t87Var = (t87) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                bw1 bw1Var = (bw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    ddaVar.m0(z7, t87Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, bw1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lu6(dda ddaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, t87 t87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, bw1 bw1Var) {
        this.a = (byte) 5;
        this.c = ddaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = t87Var;
        this.n = keyboardButtonProto;
        this.r = bw1Var;
    }

    public /* synthetic */ lu6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ lu6(CameraController cameraController, Camera camera, CameraSession cameraSession, boolean z, File file, CameraInfo cameraInfo, CameraController.VideoTakeCallback videoTakeCallback, Runnable runnable) {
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

    public /* synthetic */ lu6(boolean z, a61 a61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, n85 n85Var, TextView textView, af0 af0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = a61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = n85Var;
        this.h = textView;
        this.n = af0Var;
        this.r = textView2;
    }
}
