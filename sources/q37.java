// default package

import android.hardware.Camera;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraInfo;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ q37(b03 b03Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = b03Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [fv6, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v45 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z;
        ?? r2;
        String str2;
        String str3;
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                q57 q57Var = (q57) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                fv6 fv6Var = (fv6) this.n;
                fv6 fv6Var2 = (fv6) this.r;
                q57Var.getMessagesController().q4(arrayList2, z2);
                q57Var.getMessagesController().j4(arrayList3, z2);
                int size = arrayList4.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList4.get(i);
                    if ((vh7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (vh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList5.add(new vh7(q57Var.currentAccount, message, fv6Var, fv6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                an.h3(new b47(q57Var, arrayList5, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                b03 b03Var = (b03) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                b03Var.d0 = hashMap;
                b03Var.c0 = hashMap2;
                b03Var.e = false;
                b03Var.r = true;
                if (z3) {
                    b03Var.h = true;
                }
                if (!b03Var.x.isEmpty() && b03Var.h) {
                    b03Var.c(b03Var.x, null, null, null);
                    b03Var.x.clear();
                }
                an.h3(new oz2(b03Var, hashMap3, arrayList6, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new gz2(b03Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                z71 z71Var = (z71) this.c;
                c cVar = (c) this.d;
                wg5 wg5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                sg5 sg5Var = (sg5) this.f;
                TextView textView = (TextView) this.h;
                vg0 vg0Var = (vg0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList7 = wg5Var.d;
                    int size2 = arrayList7.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList7.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                sg5Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = sg5Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    z71Var.setEnabled(z5 && !sg5Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(qo6.V(null, null, 2131742603, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            vg0Var.q(oz5.p(r4f.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(qo6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742352 : 2131748418, str));
                            break;
                        } else {
                            wg5Var.getClass();
                            textView2.setText(qo6.M0(wg5.w(sg5Var) ? 2131742604 : 2131742606, str));
                            break;
                        }
                    } else {
                        textView2.setText(qo6.a0(str, str, 2131742362, num));
                        break;
                    }
                } else {
                    z71Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || z71Var.U) ? false : true);
                    break;
                }
                break;
            case 4:
                ue7 ue7Var = (ue7) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                at7 at7Var = (at7) this.n;
                String str6 = (String) this.r;
                ze7 ze7Var = ue7Var.Z;
                if (str4.equals(ue7Var.v0)) {
                    ue7Var.y0 = 0;
                    if (z6 && tLObject == null) {
                        ue7Var.T(false, user, str4, str5);
                    } else if (ze7Var != null) {
                        ze7Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            at7Var.A1(str6, tL_messages_botResults);
                        }
                        ue7Var.w0 = tL_messages_botResults.next_offset;
                        if (ue7Var.X == null) {
                            ue7Var.X = tL_messages_botResults.switch_pm;
                        }
                        ue7Var.Y = tL_messages_botResults.switch_webview;
                        int i5 = 0;
                        while (i5 < tL_messages_botResults.results.size()) {
                            TLRPC.BotInlineResult botInlineResult = tL_messages_botResults.results.get(i5);
                            if (!(botInlineResult.document instanceof TLRPC.TL_document) && !(botInlineResult.photo instanceof TLRPC.TL_photo) && !"game".equals(botInlineResult.type) && botInlineResult.content == null && (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaAuto)) {
                                tL_messages_botResults.results.remove(i5);
                                i5--;
                            }
                            botInlineResult.query_id = tL_messages_botResults.query_id;
                            i5++;
                        }
                        if (ue7Var.V == null || str5.length() == 0) {
                            ue7Var.V = tL_messages_botResults.results;
                            ue7Var.B0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            ue7Var.V.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                ue7Var.w0 = "";
                            }
                            z = true;
                        }
                        rt6 rt6Var = ue7Var.t0;
                        if (rt6Var != null) {
                            an.r(rt6Var);
                            r2 = 0;
                            ue7Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        ue7Var.M = r2;
                        ue7Var.E0 = r2;
                        ue7Var.y = r2;
                        ue7Var.H = r2;
                        ue7Var.N = r2;
                        ue7Var.U = r2;
                        ue7Var.Q = r2;
                        ue7Var.R = r2;
                        ue7Var.O = r2;
                        ue7Var.T = r2;
                        ue7Var.s0 = false;
                        ze7Var.a((ue7Var.V.isEmpty() && ue7Var.X == null && ue7Var.Y == null) ? false : true);
                        if (!z) {
                            ue7Var.f();
                            break;
                        } else {
                            int i6 = (ue7Var.X == null && ue7Var.Y == null) ? 0 : 1;
                            ue7Var.g(((ue7Var.V.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            ue7Var.p((ue7Var.V.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
                            break;
                        }
                    }
                }
                break;
            case 5:
                LinearLayout linearLayout = (LinearLayout) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                String str7 = (String) this.e;
                boolean z7 = this.b;
                HashSet hashSet = (HashSet) this.f;
                y66 y66Var = (y66) this.h;
                krd krdVar = (krd) this.n;
                s18 s18Var = (s18) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = l9e.n();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(str7);
                    if (z7) {
                        int size3 = n.size();
                        int i7 = 0;
                        str2 = null;
                        while (i7 < size3) {
                            Object obj2 = n.get(i7);
                            i7++;
                            d9e d9eVar = (d9e) obj2;
                            if (hashSet.contains(d9eVar.a) && !arrayList8.contains(d9eVar.a)) {
                                arrayList8.add(d9eVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = l9e.o(str2);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        d9e d9eVar2 = (d9e) obj3;
                        ArrayList arrayList9 = o;
                        String str8 = d9eVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(d9eVar2.a);
                        }
                        o = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList8.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        String H0 = a8e.H0(str9);
                        if (H0 == null) {
                            H0 = str9;
                            arrayList = arrayList8;
                            str3 = H0;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str3 = str9;
                            arrayList = arrayList10;
                        }
                        l2h.a(y66Var, linearLayout, krdVar, str3, H0, z7, hashSet, str7, s18Var);
                        hashSet2.add(str3);
                        arrayList8 = arrayList;
                    }
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), krdVar), tzg.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = n.get(i10);
                    i10++;
                    d9e d9eVar3 = (d9e) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(d9eVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = d9eVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = d9eVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = d9eVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        l2h.a(y66Var, linearLayout, krdVar, d9eVar3.a, d9eVar3.b, z7, hashSet, str7, s18Var);
                    }
                }
                break;
            default:
                wpa wpaVar = (wpa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                vh7 vh7Var = (vh7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                rx1 rx1Var = (rx1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    wpaVar.m0(z8, vh7Var, keyboardButtonProto, twoStepVerificationActivity.m0(), twoStepVerificationActivity, rx1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q37(wpa wpaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, vh7 vh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, rx1 rx1Var) {
        this.a = (byte) 6;
        this.c = wpaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = vh7Var;
        this.n = keyboardButtonProto;
        this.r = rx1Var;
    }

    public /* synthetic */ q37(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ q37(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = serializable;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }

    public /* synthetic */ q37(boolean z, z71 z71Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, sg5 sg5Var, TextView textView, vg0 vg0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = z71Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = sg5Var;
        this.h = textView;
        this.n = vg0Var;
        this.r = textView2;
    }
}
