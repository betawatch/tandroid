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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ay6(jx2 jx2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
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

    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.ArrayList, sp6] */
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
                zz6 zz6Var = (zz6) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                boolean z2 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                sp6 sp6Var = (sp6) this.n;
                sp6 sp6Var2 = (sp6) this.r;
                zz6Var.getMessagesController().o4(arrayList2, z2);
                zz6Var.getMessagesController().h4(arrayList3, z2);
                int size = arrayList4.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList4.get(i);
                    if ((dc7.s1(message) instanceof TLRPC.TL_messageMediaDocument) || (dc7.s1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i2++;
                    }
                    int i3 = i2;
                    arrayList5.add(new dc7(zz6Var.currentAccount, message, sp6Var, sp6Var2, false, i3 < 30));
                    i++;
                    i2 = i3;
                }
                nm.h3(new my6(zz6Var, arrayList5, (byte) 0));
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
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap4 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                jx2Var.d0 = hashMap;
                jx2Var.c0 = hashMap2;
                jx2Var.e = false;
                jx2Var.r = true;
                if (z3) {
                    jx2Var.h = true;
                }
                if (!jx2Var.x.isEmpty() && jx2Var.h) {
                    jx2Var.c(jx2Var.x, null, null, null);
                    jx2Var.x.clear();
                }
                nm.h3(new vw2(jx2Var, hashMap3, arrayList6, hashMap4, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new nw2(jx2Var, (byte) 8), 300000L);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.b;
                w61 w61Var = (w61) this.c;
                c cVar = (c) this.d;
                uc5 uc5Var = cVar.g;
                lvc lvcVar = (lvc) this.e;
                qc5 qc5Var = (qc5) this.f;
                TextView textView = (TextView) this.h;
                cg0 cg0Var = (cg0) this.n;
                TextView textView2 = (TextView) this.r;
                if (!z4) {
                    ArrayList arrayList7 = uc5Var.d;
                    int size2 = arrayList7.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj = arrayList7.get(i4);
                            i4++;
                            lvc lvcVar2 = (lvc) obj;
                            if (lvcVar2.id == lvcVar.id) {
                                qc5Var.e = lvcVar2;
                            }
                        }
                    }
                    lvc lvcVar3 = qc5Var.e;
                    boolean z5 = (lvcVar3.manifest == null || lvcVar3.manifest_error != null || lvcVar3.closed || lvcVar3.closing) ? false : true;
                    w61Var.setEnabled(z5 && !qc5Var.f);
                    ivc ivcVar = lvcVar3.manifest;
                    if (ivcVar != null) {
                        str = null;
                        textView.setText(fj6.V(null, null, 2131742568, ivcVar.name));
                        z4d z4dVar = lvcVar3.manifest.icon;
                        if (z4dVar != null) {
                            cg0Var.q(au5.p(wyf.c(z4dVar)), "76_76", null, lvcVar3.manifest);
                        }
                    } else {
                        str = null;
                    }
                    Integer num = lvcVar3.manifest_error;
                    if (num == null) {
                        if (!z5) {
                            textView2.setText(fj6.M0((lvcVar3.closed || lvcVar3.closing) ? 2131742317 : 2131748415, str));
                            break;
                        } else {
                            uc5Var.getClass();
                            textView2.setText(fj6.M0(uc5.w(qc5Var) ? 2131742569 : 2131742571, str));
                            break;
                        }
                    } else {
                        textView2.setText(fj6.a0(str, str, 2131742327, num));
                        break;
                    }
                } else {
                    w61Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || w61Var.U) ? false : true);
                    break;
                }
                break;
            case 4:
                d97 d97Var = (d97) this.c;
                String str4 = (String) this.d;
                boolean z6 = this.b;
                TLObject tLObject = (TLObject) this.e;
                k2d k2dVar = (k2d) this.f;
                String str5 = (String) this.h;
                cn7 cn7Var = (cn7) this.n;
                String str6 = (String) this.r;
                kf4 kf4Var = d97Var.Z;
                if (str4.equals(d97Var.v0)) {
                    d97Var.y0 = 0;
                    if (z6 && tLObject == null) {
                        d97Var.T(false, k2dVar, str4, str5);
                    } else if (kf4Var != null) {
                        kf4Var.P(false);
                    }
                    if (tLObject instanceof fdd) {
                        edd eddVar = (edd) tLObject;
                        if (!z6 && eddVar.cache_time != 0) {
                            cn7Var.B1(str6, eddVar);
                        }
                        d97Var.w0 = eddVar.next_offset;
                        if (d97Var.X == null) {
                            d97Var.X = eddVar.switch_pm;
                        }
                        d97Var.Y = eddVar.switch_webview;
                        int i5 = 0;
                        while (i5 < eddVar.results.size()) {
                            ntb ntbVar = eddVar.results.get(i5);
                            if (!(ntbVar.document instanceof TLRPC.TL_document) && !(ntbVar.photo instanceof TLRPC.TL_photo) && !"game".equals(ntbVar.type) && ntbVar.content == null && (ntbVar.send_message instanceof ctb)) {
                                eddVar.results.remove(i5);
                                i5--;
                            }
                            ntbVar.query_id = eddVar.query_id;
                            i5++;
                        }
                        if (d97Var.V == null || str5.length() == 0) {
                            d97Var.V = eddVar.results;
                            d97Var.B0 = eddVar.gallery;
                            z = false;
                        } else {
                            d97Var.V.addAll(eddVar.results);
                            if (eddVar.results.isEmpty()) {
                                d97Var.w0 = "";
                            }
                            z = true;
                        }
                        un6 un6Var = d97Var.t0;
                        if (un6Var != null) {
                            nm.r(un6Var);
                            r2 = 0;
                            d97Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        d97Var.M = r2;
                        d97Var.E0 = r2;
                        d97Var.y = r2;
                        d97Var.H = r2;
                        d97Var.N = r2;
                        d97Var.U = r2;
                        d97Var.Q = r2;
                        d97Var.R = r2;
                        d97Var.O = r2;
                        d97Var.T = r2;
                        d97Var.s0 = false;
                        kf4Var.O((d97Var.V.isEmpty() && d97Var.X == null && d97Var.Y == null) ? false : true);
                        if (!z) {
                            d97Var.f();
                            break;
                        } else {
                            int i6 = (d97Var.X == null && d97Var.Y == null) ? 0 : 1;
                            d97Var.g(((d97Var.V.size() - eddVar.results.size()) + i6) - 1);
                            d97Var.p((d97Var.V.size() - eddVar.results.size()) + i6, eddVar.results.size());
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
                h16 h16Var = (h16) this.h;
                ule uleVar = (ule) this.n;
                uv7 uv7Var = (uv7) this.r;
                linearLayout.removeAllViews();
                String lowerCase = editTextBoldCursor.getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList p = x3f.p();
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
                            p3f p3fVar = (p3f) obj2;
                            if (hashSet.contains(p3fVar.a) && !arrayList8.contains(p3fVar.a)) {
                                arrayList8.add(p3fVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList q = x3f.q(str2);
                    int size4 = q.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = q.get(i8);
                        i8++;
                        p3f p3fVar2 = (p3f) obj3;
                        ArrayList arrayList9 = q;
                        String str8 = p3fVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(p3fVar2.a);
                        }
                        q = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = arrayList8.get(i9);
                        i9++;
                        String str9 = (String) obj4;
                        String I0 = h2f.I0(str9);
                        if (I0 == null) {
                            I0 = str9;
                            arrayList = arrayList8;
                            str3 = I0;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str3 = str9;
                            arrayList = arrayList10;
                        }
                        wwh.a(h16Var, linearLayout, uleVar, str3, I0, z7, hashSet, str7, uv7Var);
                        hashSet2.add(str3);
                        arrayList8 = arrayList;
                    }
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new j8(linearLayout.getContext(), uleVar), euh.o(-1, 8));
                    }
                }
                int size6 = p.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = p.get(i10);
                    i10++;
                    p3f p3fVar3 = (p3f) obj5;
                    if (!lowerCase.isEmpty() || !hashSet2.contains(p3fVar3.a)) {
                        if (!lowerCase.isEmpty()) {
                            String str10 = p3fVar3.b;
                            String lowerCase2 = str10 == null ? "" : str10.toLowerCase();
                            String str11 = p3fVar3.c;
                            String lowerCase3 = str11 == null ? "" : str11.toLowerCase();
                            if (!lowerCase2.contains(lowerCase)) {
                                if (!lowerCase3.contains(lowerCase)) {
                                    String str12 = p3fVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase)) {
                                    }
                                }
                            }
                        }
                        wwh.a(h16Var, linearLayout, uleVar, p3fVar3.a, p3fVar3.b, z7, hashSet, str7, uv7Var);
                    }
                }
                break;
            default:
                oha ohaVar = (oha) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z8 = this.b;
                dc7 dc7Var = (dc7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                yv1 yv1Var = (yv1) this.r;
                if (tL_error == null) {
                    j6d j6dVar = (j6d) tLObject2;
                    twoStepVerificationActivity.H = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    ohaVar.m0(z8, dc7Var, keyboardButtonProto, twoStepVerificationActivity.m0(), twoStepVerificationActivity, yv1Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ay6(oha ohaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, dc7 dc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yv1 yv1Var) {
        this.a = (byte) 6;
        this.c = ohaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = dc7Var;
        this.n = keyboardButtonProto;
        this.r = yv1Var;
    }

    public /* synthetic */ ay6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ ay6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ ay6(boolean z, w61 w61Var, c cVar, lvc lvcVar, qc5 qc5Var, TextView textView, cg0 cg0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = w61Var;
        this.d = cVar;
        this.e = lvcVar;
        this.f = qc5Var;
        this.h = textView;
        this.n = cg0Var;
        this.r = textView2;
    }
}
