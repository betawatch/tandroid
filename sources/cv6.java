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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ cv6(nx2 nx2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = nx2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.ArrayList, qm6] */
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
                yw6 yw6Var = (yw6) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                qm6 qm6Var = (qm6) this.n;
                qm6 qm6Var2 = (qm6) this.r;
                yw6Var.getMessagesController().k4(arrayList4, z2);
                yw6Var.getMessagesController().d4(arrayList5, z2);
                int size = arrayList6.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList6.get(i);
                    if ((k97.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (k97.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList7.add(new k97(yw6Var.currentAccount, message, qm6Var, qm6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                ul.e3(new nv6(yw6Var, arrayList7, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                nx2 nx2Var = (nx2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList8 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                nx2Var.a0 = hashMap;
                nx2Var.Z = hashMap2;
                nx2Var.e = false;
                nx2Var.r = true;
                if (z3) {
                    nx2Var.h = true;
                }
                if (!nx2Var.x.isEmpty() && nx2Var.h) {
                    nx2Var.c(nx2Var.x, null, null, null);
                    nx2Var.x.clear();
                }
                ul.e3(new zw2(nx2Var, hashMap3, arrayList8, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new rw2(nx2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                g61 g61Var = (g61) this.c;
                c cVar = (c) this.d;
                h95 h95Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                c95 c95Var = (c95) this.f;
                TextView textView = (TextView) this.h;
                gf0 gf0Var = (gf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList9 = h95Var.d;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList9.get(i4);
                            i4++;
                            TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                            if (tonconnectsession2.id == tonconnectsession.id) {
                                c95Var.e = tonconnectsession2;
                            }
                        }
                    }
                    TL_wallet.tonConnectSession tonconnectsession3 = c95Var.e;
                    boolean z5 = (tonconnectsession3.manifest == null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing) ? false : true;
                    g61Var.setEnabled(z5 && !c95Var.f);
                    TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                    if (tonconnectmanifest != null) {
                        str = null;
                        textView.setText(fg6.V(null, null, 2131742753, tonconnectmanifest.name));
                        TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                        if (webDocument != null) {
                            gf0Var.q(sr5.p(x5d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = tonconnectsession3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(fg6.M0((tonconnectsession3.closed || tonconnectsession3.closing) ? 2131742506 : 2131748523, str));
                            break;
                        } else {
                            h95Var.getClass();
                            textView2.setText(fg6.M0(h95.w(c95Var) ? 2131742754 : 2131742756, str));
                            break;
                        }
                    } else {
                        textView2.setText(fg6.a0(str, str, 2131742516, num));
                        break;
                    }
                } else {
                    g61Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || g61Var.R) ? false : true);
                    break;
                }
                break;
            case 4:
                g67 g67Var = (g67) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                gk7 gk7Var = (gk7) this.n;
                String str6 = (String) this.r;
                l67 l67Var = g67Var.W;
                if (str4.equals(g67Var.s0)) {
                    g67Var.v0 = 0;
                    if (z6 && tLObject == null) {
                        g67Var.T(false, user, str4, str5);
                    } else if (l67Var != null) {
                        l67Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z6 && tL_messages_botResults.cache_time != 0) {
                            gk7Var.x1(str6, tL_messages_botResults);
                        }
                        g67Var.t0 = tL_messages_botResults.next_offset;
                        if (g67Var.U == null) {
                            g67Var.U = tL_messages_botResults.switch_pm;
                        }
                        g67Var.V = tL_messages_botResults.switch_webview;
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
                        if (g67Var.S == null || str5.length() == 0) {
                            g67Var.S = tL_messages_botResults.results;
                            g67Var.y0 = tL_messages_botResults.gallery;
                            z = false;
                        } else {
                            g67Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                g67Var.t0 = "";
                            }
                            z = true;
                        }
                        ql6 ql6Var = g67Var.q0;
                        if (ql6Var != null) {
                            ul.r(ql6Var);
                            r6 = 0;
                            g67Var.q0 = null;
                        } else {
                            r6 = 0;
                        }
                        g67Var.J = r6;
                        g67Var.B0 = r6;
                        g67Var.y = r6;
                        g67Var.E = r6;
                        g67Var.K = r6;
                        g67Var.R = r6;
                        g67Var.N = r6;
                        g67Var.O = r6;
                        g67Var.L = r6;
                        g67Var.Q = r6;
                        g67Var.p0 = false;
                        l67Var.a((g67Var.S.isEmpty() && g67Var.U == null && g67Var.V == null) ? false : true);
                        if (!z) {
                            g67Var.f();
                            break;
                        } else {
                            int i6 = (g67Var.U == null && g67Var.V == null) ? 0 : 1;
                            g67Var.g(((g67Var.S.size() - tL_messages_botResults.results.size()) + i6) - 1);
                            g67Var.p((g67Var.S.size() - tL_messages_botResults.results.size()) + i6, tL_messages_botResults.results.size());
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
                sy5 sy5Var = (sy5) this.h;
                nvb nvbVar = (nvb) this.n;
                ns7 ns7Var = (ns7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = tcc.n();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(str7);
                    if (z7) {
                        int size3 = n.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = n.get(i7);
                            i7++;
                            lcc lccVar = (lcc) obj2;
                            if (hashSet.contains(lccVar.a) && !arrayList10.contains(lccVar.a)) {
                                arrayList10.add(lccVar.a);
                            }
                        }
                    }
                    boolean[] zArr2 = null;
                    ArrayList o = tcc.o(null);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        lcc lccVar2 = (lcc) obj3;
                        ArrayList arrayList11 = o;
                        String str8 = lccVar2.a;
                        if (str8 != null && !arrayList10.contains(str8)) {
                            arrayList10.add(lccVar2.a);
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
                        String A0 = jbc.A0(jbc.F0(str9, zArr3, zArr3, true));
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
                        d3f.a(sy5Var, linearLayout, nvbVar, str3, str2, z7, hashSet, str7, ns7Var);
                        hashSet2.add(str3);
                        n = arrayList2;
                        arrayList10 = arrayList3;
                        zArr2 = null;
                        size5 = i10;
                    }
                    arrayList = n;
                    if (!arrayList10.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), nvbVar), n0f.o(-1, 8));
                    }
                } else {
                    arrayList = n;
                }
                int size6 = arrayList.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj5 = arrayList.get(i11);
                    i11++;
                    lcc lccVar3 = (lcc) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(lccVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = lccVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = lccVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = lccVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        d3f.a(sy5Var, linearLayout, nvbVar, lccVar3.a, lccVar3.b, z7, hashSet, str7, ns7Var);
                    }
                }
                break;
            default:
                vea veaVar = (vea) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                k97 k97Var = (k97) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                gw1 gw1Var = (gw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    veaVar.m0(z8, k97Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, gw1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cv6(vea veaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, k97 k97Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var) {
        this.a = (byte) 6;
        this.c = veaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = k97Var;
        this.n = keyboardButtonProto;
        this.r = gw1Var;
    }

    public /* synthetic */ cv6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ cv6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ cv6(boolean z, g61 g61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, c95 c95Var, TextView textView, gf0 gf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = g61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = c95Var;
        this.h = textView;
        this.n = gf0Var;
        this.r = textView2;
    }
}
