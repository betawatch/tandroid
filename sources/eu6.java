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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ eu6(uv2 uv2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = uv2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [bm6, java.util.ArrayList] */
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
                cw6 cw6Var = (cw6) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                bm6 bm6Var = (bm6) this.n;
                bm6 bm6Var2 = (bm6) this.r;
                cw6Var.getMessagesController().o4(arrayList2, z2);
                cw6Var.getMessagesController().h4(arrayList3, z2);
                int size = arrayList4.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    fac facVar = (fac) arrayList4.get(i);
                    if ((z77.s1(facVar) instanceof rfc) || (z77.s1(facVar) instanceof fgc)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList5.add(new z77(cw6Var.currentAccount, facVar, bm6Var, bm6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                pm.h3(new ru6(cw6Var, arrayList5, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                uv2 uv2Var = (uv2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                uv2Var.d0 = hashMap;
                uv2Var.c0 = hashMap2;
                uv2Var.e = false;
                uv2Var.r = true;
                if (z3) {
                    uv2Var.h = true;
                }
                if (!uv2Var.x.isEmpty() && uv2Var.h) {
                    uv2Var.c(uv2Var.x, null, null, null);
                    uv2Var.x.clear();
                }
                pm.h3(new gv2(uv2Var, hashMap3, arrayList6, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new yu2(uv2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                k61 k61Var = (k61) this.c;
                c cVar = (c) this.d;
                aa5 aa5Var = cVar.g;
                u1d u1dVar = (u1d) this.e;
                w95 w95Var = (w95) this.f;
                TextView textView = (TextView) this.h;
                wf0 wf0Var = (wf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList7 = aa5Var.d;
                    int size2 = arrayList7.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList7.get(i4);
                            i4++;
                            u1d u1dVar2 = (u1d) obj;
                            if (u1dVar2.id == u1dVar.id) {
                                w95Var.e = u1dVar2;
                            }
                        }
                    }
                    u1d u1dVar3 = w95Var.e;
                    boolean z5 = (u1dVar3.manifest == null || u1dVar3.manifest_error != null || u1dVar3.closed || u1dVar3.closing) ? false : true;
                    k61Var.setEnabled(z5 && !w95Var.f);
                    r1d r1dVar = u1dVar3.manifest;
                    if (r1dVar != null) {
                        str = null;
                        textView.setText(rf6.V(null, null, 2131742566, r1dVar.name));
                        ocd ocdVar = u1dVar3.manifest.icon;
                        if (ocdVar != null) {
                            wf0Var.q(tq5.p(o6g.c(ocdVar)), "76_76", null, u1dVar3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = u1dVar3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(rf6.M0((u1dVar3.closed || u1dVar3.closing) ? 2131742315 : 2131748415, str));
                            break;
                        } else {
                            aa5Var.getClass();
                            textView2.setText(rf6.M0(aa5.w(w95Var) ? 2131742567 : 2131742569, str));
                            break;
                        }
                    } else {
                        textView2.setText(rf6.a0(str, str, 2131742325, num));
                        break;
                    }
                } else {
                    k61Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || k61Var.U) ? false : true);
                    break;
                }
                break;
            case 4:
                d57 d57Var = (d57) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                s8d s8dVar = (s8d) this.f;
                String str5 = (String) this.h;
                wi7 wi7Var = (wi7) this.n;
                String str6 = (String) this.r;
                nw3 nw3Var = d57Var.Z;
                if (str4.equals(d57Var.v0)) {
                    d57Var.y0 = 0;
                    if (z6 && tLObject == null) {
                        d57Var.T(false, s8dVar, str4, str5);
                    } else if (nw3Var != null) {
                        nw3Var.U(false);
                    }
                    if (tLObject instanceof lld) {
                        kld kldVar = (kld) tLObject;
                        if (!z6 && kldVar.cache_time != 0) {
                            wi7Var.B1(str6, kldVar);
                        }
                        d57Var.w0 = kldVar.next_offset;
                        if (d57Var.X == null) {
                            d57Var.X = kldVar.switch_pm;
                        }
                        d57Var.Y = kldVar.switch_webview;
                        int i5 = 0;
                        while (i5 < kldVar.results.size()) {
                            pmb pmbVar = kldVar.results.get(i5);
                            if (!(pmbVar.document instanceof TLRPC.TL_document) && !(pmbVar.photo instanceof TLRPC.TL_photo) && !"game".equals(pmbVar.type) && pmbVar.content == null && (pmbVar.send_message instanceof bmb)) {
                                kldVar.results.remove(i5);
                                i5--;
                            }
                            pmbVar.query_id = kldVar.query_id;
                            i5++;
                        }
                        if (d57Var.V == null || str5.length() == 0) {
                            d57Var.V = kldVar.results;
                            d57Var.B0 = kldVar.gallery;
                            z = false;
                        } else {
                            d57Var.V.addAll(kldVar.results);
                            if (kldVar.results.isEmpty()) {
                                d57Var.w0 = "";
                            }
                            z = true;
                        }
                        dk6 dk6Var = d57Var.t0;
                        if (dk6Var != null) {
                            pm.r(dk6Var);
                            r2 = 0;
                            d57Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        d57Var.M = r2;
                        d57Var.E0 = r2;
                        d57Var.y = r2;
                        d57Var.H = r2;
                        d57Var.N = r2;
                        d57Var.U = r2;
                        d57Var.Q = r2;
                        d57Var.R = r2;
                        d57Var.O = r2;
                        d57Var.T = r2;
                        d57Var.s0 = false;
                        nw3Var.T((d57Var.V.isEmpty() && d57Var.X == null && d57Var.Y == null) ? false : true);
                        if (!z) {
                            d57Var.f();
                            break;
                        } else {
                            int i6 = (d57Var.X == null && d57Var.Y == null) ? 0 : 1;
                            d57Var.g(((d57Var.V.size() - kldVar.results.size()) + i6) - 1);
                            d57Var.p((d57Var.V.size() - kldVar.results.size()) + i6, kldVar.results.size());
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
                wx5 wx5Var = (wx5) this.h;
                wue wueVar = (wue) this.n;
                lr7 lr7Var = (lr7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList p = ecf.p();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(str7);
                    if (z7) {
                        int size3 = p.size();
                        int i7 = 0;
                        str2 = null;
                        while (i7 < size3) {
                            Object obj2 = p.get(i7);
                            i7++;
                            xbf xbfVar = (xbf) obj2;
                            if (hashSet.contains(xbfVar.a) && !arrayList8.contains(xbfVar.a)) {
                                arrayList8.add(xbfVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList q = ecf.q(str2);
                    int size4 = q.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = q.get(i8);
                        i8++;
                        xbf xbfVar2 = (xbf) obj3;
                        ArrayList arrayList9 = q;
                        String str8 = xbfVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(xbfVar2.a);
                        }
                        q = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList8.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        String I0 = paf.I0(str9);
                        if (I0 == null) {
                            I0 = str9;
                            arrayList = arrayList8;
                            str3 = I0;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str3 = str9;
                            arrayList = arrayList10;
                        }
                        b5i.a(wx5Var, linearLayout, wueVar, str3, I0, z7, hashSet, str7, lr7Var);
                        hashSet2.add(str3);
                        arrayList8 = arrayList;
                    }
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), wueVar), g2i.o(-1, 8));
                    }
                }
                int size6 = p.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = p.get(i10);
                    i10++;
                    xbf xbfVar3 = (xbf) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(xbfVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = xbfVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = xbfVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = xbfVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        b5i.a(wx5Var, linearLayout, wueVar, xbfVar3.a, xbfVar3.b, z7, hashSet, str7, lr7Var);
                    }
                }
                break;
            default:
                hba hbaVar = (hba) this.c;
                jxb jxbVar = (jxb) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                z77 z77Var = (z77) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                wu1 wu1Var = (wu1) this.r;
                if (jxbVar == null) {
                    led ledVar = (led) tLObject2;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    hbaVar.m0(z8, z77Var, keyboardButtonProto, twoStepVerificationActivity.l0(), twoStepVerificationActivity, wu1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ eu6(hba hbaVar, jxb jxbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, wu1 wu1Var) {
        this.a = (byte) 6;
        this.c = hbaVar;
        this.d = jxbVar;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = z77Var;
        this.n = keyboardButtonProto;
        this.r = wu1Var;
    }

    public /* synthetic */ eu6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ eu6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ eu6(boolean z, k61 k61Var, c cVar, u1d u1dVar, w95 w95Var, TextView textView, wf0 wf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = k61Var;
        this.d = cVar;
        this.e = u1dVar;
        this.f = w95Var;
        this.h = textView;
        this.n = wf0Var;
        this.r = textView2;
    }
}
