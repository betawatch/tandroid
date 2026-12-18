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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ o27(gz2 gz2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = gz2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [cu6, java.util.ArrayList] */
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
                l47 l47Var = (l47) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                cu6 cu6Var = (cu6) this.n;
                cu6 cu6Var2 = (cu6) this.r;
                l47Var.getMessagesController().k4(arrayList4, z2);
                l47Var.getMessagesController().d4(arrayList5, z2);
                int size = arrayList6.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList6.get(i);
                    if ((ug7.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (ug7.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList7.add(new ug7(l47Var.currentAccount, message, cu6Var, cu6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                cm.f3(new z27(l47Var, arrayList7, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                gz2 gz2Var = (gz2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList8 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                gz2Var.d0 = hashMap;
                gz2Var.c0 = hashMap2;
                gz2Var.e = false;
                gz2Var.r = true;
                if (z3) {
                    gz2Var.h = true;
                }
                if (!gz2Var.x.isEmpty() && gz2Var.h) {
                    gz2Var.c(gz2Var.x, null, null, null);
                    gz2Var.x.clear();
                }
                cm.f3(new ty2(gz2Var, hashMap3, arrayList8, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new ly2(gz2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                f71 f71Var = (f71) this.c;
                c cVar = (c) this.d;
                wf5 wf5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                rf5 rf5Var = (rf5) this.f;
                TextView textView = (TextView) this.h;
                xf0 xf0Var = (xf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList9 = wf5Var.d;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList9.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                rf5Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = rf5Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    f71Var.setEnabled(z5 && !rf5Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(on6.V(null, null, 2131742676, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            xf0Var.q(qy5.p(vid.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(on6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742425 : 2131748461, str));
                            break;
                        } else {
                            wf5Var.getClass();
                            textView2.setText(on6.M0(wf5.w(rf5Var) ? 2131742677 : 2131742679, str));
                            break;
                        }
                    } else {
                        textView2.setText(on6.a0(str, str, 2131742435, num));
                        break;
                    }
                } else {
                    f71Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || f71Var.U) ? false : true);
                    break;
                }
                break;
            case 4:
                pd7 pd7Var = (pd7) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                sr7 sr7Var = (sr7) this.n;
                String str6 = (String) this.r;
                ud7 ud7Var = pd7Var.Z;
                if (str4.equals(pd7Var.v0)) {
                    pd7Var.y0 = 0;
                    if (z6 && tLObject == null) {
                        pd7Var.T(false, user, str4, str5);
                    } else if (ud7Var != null) {
                        ud7Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            sr7Var.z1(str6, tL_messages_botResults);
                        }
                        pd7Var.w0 = tL_messages_botResults.next_offset;
                        if (pd7Var.X == null) {
                            pd7Var.X = tL_messages_botResults.switch_pm;
                        }
                        pd7Var.Y = tL_messages_botResults.switch_webview;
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
                        if (pd7Var.V == null || str5.length() == 0) {
                            pd7Var.V = tL_messages_botResults.results;
                            pd7Var.B0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            pd7Var.V.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                pd7Var.w0 = "";
                            }
                            z = true;
                        }
                        qs6 qs6Var = pd7Var.t0;
                        if (qs6Var != null) {
                            cm.r(qs6Var);
                            r6 = 0;
                            pd7Var.t0 = null;
                        } else {
                            r6 = 0;
                        }
                        pd7Var.M = r6;
                        pd7Var.E0 = r6;
                        pd7Var.y = r6;
                        pd7Var.H = r6;
                        pd7Var.N = r6;
                        pd7Var.U = r6;
                        pd7Var.Q = r6;
                        pd7Var.R = r6;
                        pd7Var.O = r6;
                        pd7Var.T = r6;
                        pd7Var.s0 = false;
                        ud7Var.a((pd7Var.V.isEmpty() && pd7Var.X == null && pd7Var.Y == null) ? false : true);
                        if (!z) {
                            pd7Var.f();
                            break;
                        } else {
                            int i6 = (pd7Var.X == null && pd7Var.Y == null) ? 0 : 1;
                            pd7Var.g(((pd7Var.V.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            pd7Var.p((pd7Var.V.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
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
                y56 y56Var = (y56) this.h;
                f6c f6cVar = (f6c) this.n;
                k08 k08Var = (k08) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = boc.n();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(str7);
                    if (z7) {
                        int size3 = n.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = n.get(i7);
                            i7++;
                            tnc tncVar = (tnc) obj2;
                            if (hashSet.contains(tncVar.a) && !arrayList10.contains(tncVar.a)) {
                                arrayList10.add(tncVar.a);
                            }
                        }
                    }
                    boolean[] zArr2 = null;
                    ArrayList o = boc.o(null);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        tnc tncVar2 = (tnc) obj3;
                        ArrayList arrayList11 = o;
                        String str8 = tncVar2.a;
                        if (str8 != null && !arrayList10.contains(str8)) {
                            arrayList10.add(tncVar2.a);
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
                        String A0 = rmc.A0(rmc.F0(str9, zArr3, zArr3, true));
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
                        rgf.a(y56Var, linearLayout, f6cVar, str3, str2, z7, hashSet, str7, k08Var);
                        hashSet2.add(str3);
                        n = arrayList2;
                        arrayList10 = arrayList3;
                        zArr2 = null;
                        size5 = i10;
                    }
                    arrayList = n;
                    if (!arrayList10.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), f6cVar), zdf.o(-1, 8));
                    }
                } else {
                    arrayList = n;
                }
                int size6 = arrayList.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj5 = arrayList.get(i11);
                    i11++;
                    tnc tncVar3 = (tnc) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(tncVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = tncVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = tncVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = tncVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        rgf.a(y56Var, linearLayout, f6cVar, tncVar3.a, tncVar3.b, z7, hashSet, str7, k08Var);
                    }
                }
                break;
            default:
                noa noaVar = (noa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                ug7 ug7Var = (ug7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                zw1 zw1Var = (zw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    noaVar.m0(z8, ug7Var, keyboardButtonProto, twoStepVerificationActivity.l0(), twoStepVerificationActivity, zw1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o27(noa noaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, ug7 ug7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zw1 zw1Var) {
        this.a = (byte) 6;
        this.c = noaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = ug7Var;
        this.n = keyboardButtonProto;
        this.r = zw1Var;
    }

    public /* synthetic */ o27(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ o27(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ o27(boolean z, f71 f71Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, rf5 rf5Var, TextView textView, xf0 xf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = f71Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = rf5Var;
        this.h = textView;
        this.n = xf0Var;
        this.r = textView2;
    }
}
