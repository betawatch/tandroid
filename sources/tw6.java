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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ tw6(by2 by2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = by2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.ArrayList, to6] */
    /* JADX WARN: Type inference failed for: r6v17 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z;
        ?? r6;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        String str3;
        ArrayList arrayList3;
        switch (this.a) {
            case 0:
                py6 py6Var = (py6) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                to6 to6Var = (to6) this.n;
                to6 to6Var2 = (to6) this.r;
                py6Var.getMessagesController().k4(arrayList4, z2);
                py6Var.getMessagesController().d4(arrayList5, z2);
                int size = arrayList6.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList6.get(i);
                    if ((ab7.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (ab7.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList7.add(new ab7(py6Var.currentAccount, message, to6Var, to6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                bm.f3(new ex6(py6Var, arrayList7, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                by2 by2Var = (by2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList8 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                by2Var.a0 = hashMap;
                by2Var.Z = hashMap2;
                by2Var.e = false;
                by2Var.r = true;
                if (z3) {
                    by2Var.h = true;
                }
                if (!by2Var.x.isEmpty() && by2Var.h) {
                    by2Var.c(by2Var.x, null, null, null);
                    by2Var.x.clear();
                }
                bm.f3(new px2(by2Var, hashMap3, arrayList8, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new hx2(by2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                o61 o61Var = (o61) this.c;
                c cVar = (c) this.d;
                eb5 eb5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                za5 za5Var = (za5) this.f;
                TextView textView = (TextView) this.h;
                mf0 mf0Var = (mf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList9 = eb5Var.d;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList9.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                za5Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = za5Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    o61Var.setEnabled(z5 && !za5Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(hi6.V(null, null, 2131742713, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            mf0Var.q(st5.p(k8d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(hi6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742463 : 2131748497, str));
                            break;
                        } else {
                            eb5Var.getClass();
                            textView2.setText(hi6.M0(eb5.w(za5Var) ? 2131742714 : 2131742716, str));
                            break;
                        }
                    } else {
                        textView2.setText(hi6.a0(str, str, 2131742473, num));
                        break;
                    }
                } else {
                    o61Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || o61Var.R) ? false : true);
                    break;
                }
                break;
            case 4:
                w77 w77Var = (w77) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                zl7 zl7Var = (zl7) this.n;
                String str6 = (String) this.r;
                b87 b87Var = w77Var.W;
                if (str4.equals(w77Var.s0)) {
                    w77Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        w77Var.T(false, user, str4, str5);
                    } else if (b87Var != null) {
                        b87Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            zl7Var.z1(str6, tL_messages_botResults);
                        }
                        w77Var.t0 = tL_messages_botResults.next_offset;
                        if (w77Var.U == null) {
                            w77Var.U = tL_messages_botResults.switch_pm;
                        }
                        w77Var.V = tL_messages_botResults.switch_webview;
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
                        if (w77Var.S == null || str5.length() == 0) {
                            w77Var.S = tL_messages_botResults.results;
                            w77Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            w77Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                w77Var.t0 = "";
                            }
                            z = true;
                        }
                        tn6 tn6Var = w77Var.q0;
                        if (tn6Var != null) {
                            bm.r(tn6Var);
                            r6 = 0;
                            w77Var.q0 = null;
                        } else {
                            r6 = 0;
                        }
                        w77Var.J = r6;
                        w77Var.B0 = r6;
                        w77Var.y = r6;
                        w77Var.E = r6;
                        w77Var.K = r6;
                        w77Var.R = r6;
                        w77Var.N = r6;
                        w77Var.O = r6;
                        w77Var.L = r6;
                        w77Var.Q = r6;
                        w77Var.p0 = false;
                        b87Var.a((w77Var.S.isEmpty() && w77Var.U == null && w77Var.V == null) ? false : true);
                        if (!z) {
                            w77Var.f();
                            break;
                        } else {
                            int i6 = (w77Var.U == null && w77Var.V == null) ? 0 : 1;
                            w77Var.g(((w77Var.S.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            w77Var.p((w77Var.S.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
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
                s06 s06Var = (s06) this.h;
                yxb yxbVar = (yxb) this.n;
                hu7 hu7Var = (hu7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = hfc.n();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(str7);
                    if (z7) {
                        int size3 = n.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = n.get(i7);
                            i7++;
                            zec zecVar = (zec) obj2;
                            if (hashSet.contains(zecVar.a) && !arrayList10.contains(zecVar.a)) {
                                arrayList10.add(zecVar.a);
                            }
                        }
                    }
                    boolean[] zArr2 = null;
                    ArrayList o = hfc.o(null);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        zec zecVar2 = (zec) obj3;
                        ArrayList arrayList11 = o;
                        String str8 = zecVar2.a;
                        if (str8 != null && !arrayList10.contains(str8)) {
                            arrayList10.add(zecVar2.a);
                        }
                        o = arrayList11;
                    }
                    int size5 = arrayList10.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList10.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        int i10 = size5;
                        boolean[] zArr3 = zArr2;
                        String A0 = xdc.A0(xdc.F0(str9, zArr3, zArr3, true));
                        if (A0 == null) {
                            arrayList2 = n;
                            str3 = str9;
                            arrayList3 = arrayList10;
                            str2 = str3;
                        } else {
                            ArrayList arrayList12 = arrayList10;
                            str2 = A0;
                            arrayList2 = n;
                            str3 = str9;
                            arrayList3 = arrayList12;
                        }
                        u5f.a(s06Var, linearLayout, yxbVar, str3, str2, z7, hashSet, str7, hu7Var);
                        hashSet2.add(str3);
                        n = arrayList2;
                        arrayList10 = arrayList3;
                        zArr2 = null;
                        size5 = i10;
                    }
                    arrayList = n;
                    if (!arrayList10.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), yxbVar), h3f.o(-1, 8));
                    }
                } else {
                    arrayList = n;
                }
                int size6 = arrayList.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj5 = arrayList.get(i11);
                    i11++;
                    zec zecVar3 = (zec) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(zecVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = zecVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = zecVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = zecVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        u5f.a(s06Var, linearLayout, yxbVar, zecVar3.a, zecVar3.b, z7, hashSet, str7, hu7Var);
                    }
                }
                break;
            default:
                qga qgaVar = (qga) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                ab7 ab7Var = (ab7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                gw1 gw1Var = (gw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    qgaVar.m0(z8, ab7Var, keyboardButtonProto, twoStepVerificationActivity.f0(), twoStepVerificationActivity, gw1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tw6(qga qgaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, ab7 ab7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var) {
        this.a = (byte) 6;
        this.c = qgaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = ab7Var;
        this.n = keyboardButtonProto;
        this.r = gw1Var;
    }

    public /* synthetic */ tw6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ tw6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ tw6(boolean z, o61 o61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, za5 za5Var, TextView textView, mf0 mf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = o61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = za5Var;
        this.h = textView;
        this.n = mf0Var;
        this.r = textView2;
    }
}
