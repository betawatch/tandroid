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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ hw6(sx2 sx2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = sx2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.ArrayList, wn6] */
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
                dy6 dy6Var = (dy6) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                wn6 wn6Var = (wn6) this.n;
                wn6 wn6Var2 = (wn6) this.r;
                dy6Var.getMessagesController().k4(arrayList4, z2);
                dy6Var.getMessagesController().d4(arrayList5, z2);
                int size = arrayList6.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList6.get(i);
                    if ((pa7.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (pa7.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList7.add(new pa7(dy6Var.currentAccount, message, wn6Var, wn6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                bm.f3(new sw6(dy6Var, arrayList7, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                sx2 sx2Var = (sx2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList8 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                sx2Var.a0 = hashMap;
                sx2Var.Z = hashMap2;
                sx2Var.e = false;
                sx2Var.r = true;
                if (z3) {
                    sx2Var.h = true;
                }
                if (!sx2Var.x.isEmpty() && sx2Var.h) {
                    sx2Var.c(sx2Var.x, null, null, null);
                    sx2Var.x.clear();
                }
                bm.f3(new ex2(sx2Var, hashMap3, arrayList8, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new ww2(sx2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                l61 l61Var = (l61) this.c;
                c cVar = (c) this.d;
                ma5 ma5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                ha5 ha5Var = (ha5) this.f;
                TextView textView = (TextView) this.h;
                lf0 lf0Var = (lf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList9 = ma5Var.d;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList9.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                ha5Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = ha5Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    l61Var.setEnabled(z5 && !ha5Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(kh6.V(null, null, 2131742744, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            lf0Var.q(ws5.p(q6d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(kh6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742497 : 2131748514, str));
                            break;
                        } else {
                            ma5Var.getClass();
                            textView2.setText(kh6.M0(ma5.w(ha5Var) ? 2131742745 : 2131742747, str));
                            break;
                        }
                    } else {
                        textView2.setText(kh6.a0(str, str, 2131742507, num));
                        break;
                    }
                } else {
                    l61Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || l61Var.R) ? false : true);
                    break;
                }
                break;
            case 4:
                k77 k77Var = (k77) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                ml7 ml7Var = (ml7) this.n;
                String str6 = (String) this.r;
                p77 p77Var = k77Var.W;
                if (str4.equals(k77Var.s0)) {
                    k77Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        k77Var.T(false, user, str4, str5);
                    } else if (p77Var != null) {
                        p77Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            ml7Var.x1(str6, tL_messages_botResults);
                        }
                        k77Var.t0 = tL_messages_botResults.next_offset;
                        if (k77Var.U == null) {
                            k77Var.U = tL_messages_botResults.switch_pm;
                        }
                        k77Var.V = tL_messages_botResults.switch_webview;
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
                        if (k77Var.S == null || str5.length() == 0) {
                            k77Var.S = tL_messages_botResults.results;
                            k77Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            k77Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                k77Var.t0 = "";
                            }
                            z = true;
                        }
                        fn6 fn6Var = k77Var.q0;
                        if (fn6Var != null) {
                            bm.r(fn6Var);
                            r6 = 0;
                            k77Var.q0 = null;
                        } else {
                            r6 = 0;
                        }
                        k77Var.J = r6;
                        k77Var.B0 = r6;
                        k77Var.y = r6;
                        k77Var.E = r6;
                        k77Var.K = r6;
                        k77Var.R = r6;
                        k77Var.N = r6;
                        k77Var.O = r6;
                        k77Var.L = r6;
                        k77Var.Q = r6;
                        k77Var.p0 = false;
                        p77Var.a((k77Var.S.isEmpty() && k77Var.U == null && k77Var.V == null) ? false : true);
                        if (!z) {
                            k77Var.f();
                            break;
                        } else {
                            int i6 = (k77Var.U == null && k77Var.V == null) ? 0 : 1;
                            k77Var.g(((k77Var.S.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            k77Var.p((k77Var.S.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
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
                wz5 wz5Var = (wz5) this.h;
                iwb iwbVar = (iwb) this.n;
                tt7 tt7Var = (tt7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = ndc.n();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(str7);
                    if (z7) {
                        int size3 = n.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = n.get(i7);
                            i7++;
                            fdc fdcVar = (fdc) obj2;
                            if (hashSet.contains(fdcVar.a) && !arrayList10.contains(fdcVar.a)) {
                                arrayList10.add(fdcVar.a);
                            }
                        }
                    }
                    boolean[] zArr2 = null;
                    ArrayList o = ndc.o(null);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        fdc fdcVar2 = (fdc) obj3;
                        ArrayList arrayList11 = o;
                        String str8 = fdcVar2.a;
                        if (str8 != null && !arrayList10.contains(str8)) {
                            arrayList10.add(fdcVar2.a);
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
                        String A0 = dcc.A0(dcc.F0(str9, zArr3, zArr3, true));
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
                        y3f.a(wz5Var, linearLayout, iwbVar, str3, str2, z7, hashSet, str7, tt7Var);
                        hashSet2.add(str3);
                        n = arrayList2;
                        arrayList10 = arrayList3;
                        zArr2 = null;
                        size5 = i10;
                    }
                    arrayList = n;
                    if (!arrayList10.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), iwbVar), k1f.o(-1, 8));
                    }
                } else {
                    arrayList = n;
                }
                int size6 = arrayList.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj5 = arrayList.get(i11);
                    i11++;
                    fdc fdcVar3 = (fdc) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(fdcVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = fdcVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = fdcVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = fdcVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        y3f.a(wz5Var, linearLayout, iwbVar, fdcVar3.a, fdcVar3.b, z7, hashSet, str7, tt7Var);
                    }
                }
                break;
            default:
                qfa qfaVar = (qfa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                pa7 pa7Var = (pa7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                kw1 kw1Var = (kw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    qfaVar.m0(z8, pa7Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, kw1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hw6(qfa qfaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, pa7 pa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, kw1 kw1Var) {
        this.a = (byte) 6;
        this.c = qfaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = pa7Var;
        this.n = keyboardButtonProto;
        this.r = kw1Var;
    }

    public /* synthetic */ hw6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ hw6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ hw6(boolean z, l61 l61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, ha5 ha5Var, TextView textView, lf0 lf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = l61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = ha5Var;
        this.h = textView;
        this.n = lf0Var;
        this.r = textView2;
    }
}
