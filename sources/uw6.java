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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ uw6(hx2 hx2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = hx2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.ArrayList, xo6] */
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
                sy6 sy6Var = (sy6) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                xo6 xo6Var = (xo6) this.n;
                xo6 xo6Var2 = (xo6) this.r;
                sy6Var.getMessagesController().q4(arrayList2, z2);
                sy6Var.getMessagesController().j4(arrayList3, z2);
                int size = arrayList4.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList4.get(i);
                    if ((xa7.s1(message) instanceof TLRPC.TL_messageMediaDocument) || (xa7.s1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList5.add(new xa7(sy6Var.currentAccount, message, xo6Var, xo6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                nm.h3(new gx6(sy6Var, arrayList5, (byte) 0));
                break;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                break;
            case 2:
                hx2 hx2Var = (hx2) this.c;
                HashMap hashMap = (HashMap) this.e;
                HashMap hashMap2 = (HashMap) this.f;
                boolean z3 = this.b;
                HashMap hashMap3 = (HashMap) this.h;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                hx2Var.d0 = hashMap;
                hx2Var.c0 = hashMap2;
                hx2Var.e = false;
                hx2Var.r = true;
                if (z3) {
                    hx2Var.h = true;
                }
                if (!hx2Var.x.isEmpty() && hx2Var.h) {
                    hx2Var.c(hx2Var.x, null, null, null);
                    hx2Var.x.clear();
                }
                nm.h3(new uw2(hx2Var, hashMap3, arrayList6, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new mw2(hx2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                v61 v61Var = (v61) this.c;
                c cVar = (c) this.d;
                sc5 sc5Var = cVar.g;
                ssc sscVar = (ssc) this.e;
                oc5 oc5Var = (oc5) this.f;
                TextView textView = (TextView) this.h;
                cg0 cg0Var = (cg0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList7 = sc5Var.d;
                    int size2 = arrayList7.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList7.get(i4);
                            i4++;
                            ssc sscVar2 = (ssc) obj;
                            if (sscVar2.id == sscVar.id) {
                                oc5Var.e = sscVar2;
                            }
                        }
                    }
                    ssc sscVar3 = oc5Var.e;
                    boolean z5 = (sscVar3.manifest == null || sscVar3.manifest_error != null || sscVar3.closed || sscVar3.closing) ? false : true;
                    v61Var.setEnabled(z5 && !oc5Var.f);
                    psc pscVar = sscVar3.manifest;
                    if (pscVar != null) {
                        str = null;
                        textView.setText(ki6.V(null, null, 2131742603, pscVar.name));
                        f2d f2dVar = sscVar3.manifest.icon;
                        if (f2dVar != null) {
                            cg0Var.q(yt5.p(zuf.c(f2dVar)), "76_76", null, sscVar3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = sscVar3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(ki6.M0((sscVar3.closed || sscVar3.closing) ? 2131742352 : 2131748418, str));
                            break;
                        } else {
                            sc5Var.getClass();
                            textView2.setText(ki6.M0(sc5.w(oc5Var) ? 2131742604 : 2131742606, str));
                            break;
                        }
                    } else {
                        textView2.setText(ki6.a0(str, str, 2131742362, num));
                        break;
                    }
                } else {
                    v61Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || v61Var.U) ? false : true);
                    break;
                }
                break;
            case 4:
                x77 x77Var = (x77) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                qzc qzcVar = (qzc) this.f;
                String str5 = (String) this.h;
                xl7 xl7Var = (xl7) this.n;
                String str6 = (String) this.r;
                jf4 jf4Var = x77Var.Z;
                if (str4.equals(x77Var.v0)) {
                    x77Var.y0 = 0;
                    if (z6 && tLObject == null) {
                        x77Var.T(false, qzcVar, str4, str5);
                    } else if (jf4Var != null) {
                        jf4Var.P(false);
                    }
                    if (tLObject instanceof lad) {
                        kad kadVar = (kad) tLObject;
                        if (!z6 && kadVar.cache_time != 0) {
                            xl7Var.A1(str6, kadVar);
                        }
                        x77Var.w0 = kadVar.next_offset;
                        if (x77Var.X == null) {
                            x77Var.X = kadVar.switch_pm;
                        }
                        x77Var.Y = kadVar.switch_webview;
                        int i5 = 0;
                        while (i5 < kadVar.results.size()) {
                            frb frbVar = kadVar.results.get(i5);
                            if (!(frbVar.document instanceof TLRPC.TL_document) && !(frbVar.photo instanceof TLRPC.TL_photo) && !"game".equals(frbVar.type) && frbVar.content == null && (frbVar.send_message instanceof uqb)) {
                                kadVar.results.remove(i5);
                                i5--;
                            }
                            frbVar.query_id = kadVar.query_id;
                            i5++;
                        }
                        if (x77Var.V == null || str5.length() == 0) {
                            x77Var.V = kadVar.results;
                            x77Var.B0 = kadVar.gallery;
                            z = false;
                        } else {
                            x77Var.V.addAll(kadVar.results);
                            if (kadVar.results.isEmpty()) {
                                x77Var.w0 = "";
                            }
                            z = true;
                        }
                        in6 in6Var = x77Var.t0;
                        if (in6Var != null) {
                            nm.r(in6Var);
                            r2 = 0;
                            x77Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        x77Var.M = r2;
                        x77Var.E0 = r2;
                        x77Var.y = r2;
                        x77Var.H = r2;
                        x77Var.N = r2;
                        x77Var.U = r2;
                        x77Var.Q = r2;
                        x77Var.R = r2;
                        x77Var.O = r2;
                        x77Var.T = r2;
                        x77Var.s0 = false;
                        jf4Var.O((x77Var.V.isEmpty() && x77Var.X == null && x77Var.Y == null) ? false : true);
                        if (!z) {
                            x77Var.f();
                            break;
                        } else {
                            int i6 = (x77Var.X == null && x77Var.Y == null) ? 0 : 1;
                            x77Var.g(((x77Var.V.size() - kadVar.results.size()) + i6) - 1);
                            x77Var.p((x77Var.V.size() - kadVar.results.size()) + i6, kadVar.results.size());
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
                g16 g16Var = (g16) this.h;
                wie wieVar = (wie) this.n;
                mu7 mu7Var = (mu7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = i0f.n();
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
                            a0f a0fVar = (a0f) obj2;
                            if (hashSet.contains(a0fVar.a) && !arrayList8.contains(a0fVar.a)) {
                                arrayList8.add(a0fVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = i0f.o(str2);
                    int size4 = o.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = o.get(i8);
                        i8++;
                        a0f a0fVar2 = (a0f) obj3;
                        ArrayList arrayList9 = o;
                        String str8 = a0fVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(a0fVar2.a);
                        }
                        o = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList8.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        String H0 = yye.H0(str9);
                        if (H0 == null) {
                            H0 = str9;
                            arrayList = arrayList8;
                            str3 = H0;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str3 = str9;
                            arrayList = arrayList10;
                        }
                        gth.a(g16Var, linearLayout, wieVar, str3, H0, z7, hashSet, str7, mu7Var);
                        hashSet2.add(str3);
                        arrayList8 = arrayList;
                    }
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new j8(linearLayout.getContext(), wieVar), nqh.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = n.get(i10);
                    i10++;
                    a0f a0fVar3 = (a0f) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(a0fVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = a0fVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = a0fVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = a0fVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        gth.a(g16Var, linearLayout, wieVar, a0fVar3.a, a0fVar3.b, z7, hashSet, str7, mu7Var);
                    }
                }
                break;
            default:
                vfa vfaVar = (vfa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                xa7 xa7Var = (xa7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                yv1 yv1Var = (yv1) this.r;
                if (tL_error == null) {
                    p3d p3dVar = (p3d) tLObject2;
                    twoStepVerificationActivity.H = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    vfaVar.m0(z8, xa7Var, keyboardButtonProto, twoStepVerificationActivity.m0(), twoStepVerificationActivity, yv1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uw6(vfa vfaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, xa7 xa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yv1 yv1Var) {
        this.a = (byte) 6;
        this.c = vfaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = xa7Var;
        this.n = keyboardButtonProto;
        this.r = yv1Var;
    }

    public /* synthetic */ uw6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ uw6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ uw6(boolean z, v61 v61Var, c cVar, ssc sscVar, oc5 oc5Var, TextView textView, cg0 cg0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = v61Var;
        this.d = cVar;
        this.e = sscVar;
        this.f = oc5Var;
        this.h = textView;
        this.n = cg0Var;
        this.r = textView2;
    }
}
