// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu0 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tu0(cw0 cw0Var, aw0 aw0Var, String str, au0 au0Var, String str2) {
        this.a = (byte) 0;
        this.b = cw0Var;
        this.e = aw0Var;
        this.c = str;
        this.f = au0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // shc
    public final void a(Object obj) {
        TLRPC.TL_document tL_document;
        byte b = this.a;
        byte b2 = 1;
        Object obj2 = this.d;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                cw0 cw0Var = (cw0) obj6;
                aw0 aw0Var = (aw0) obj5;
                String str = (String) obj4;
                au0 au0Var = (au0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    cw0Var.u(aw0Var, "secure_storage_failed", cw0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        au0Var.j(str3);
                        cw0Var.u(aw0Var, "secure_storage_key_restored", cw0.y("req_id", str, "value", (String) au0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        cw0Var.u(aw0Var, "secure_storage_failed", cw0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                gl.d3(new jc7((cw0) obj6, (File) obj, (hd) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                gl.d3(new jc7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final ov1 ov1Var = (ov1) obj6;
                yc2 yc2Var = (yc2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull Y1 = user != null ? ov1Var.getMessagesController().Y1(user.id) : null;
                ix5 L = ix5.L(ov1Var, yc2Var);
                fz9 fz9Var = new fz9(ov1Var.getParentActivity(), ov1Var.Da);
                L.p = new rm1(fz9Var, b2);
                et etVar = new et(ov1Var, user, str4, (byte) 8);
                ix5 M = L.M();
                M.b(R.drawable.ic_ab_back, ve6.M0(2131753741, null), new jo1(L, objArr3 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, ve6.M0(2131751674, null), new co1(ov1Var, L, str4, (byte) 2), false);
                M.b(R.drawable.menu_contact_existing, ve6.M0(2131754368, null), new gs0(etVar, (byte) 29), false);
                byte b3 = 4;
                if (tL_contact == null && (user == null || !ov1Var.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(R.drawable.msg_contact_add, ve6.M0(2131754370, null), new m10(L, M, b3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, ve6.M0(2131748853, null), new vl1(ov1Var, str4, (byte) 8), false);
                    L.b(R.drawable.msg_calls_regular, ve6.M0(2131743166, null), new vl1(ov1Var, str4, (byte) 9), false);
                    L.b(R.drawable.msg_copy, ve6.M0(2131751717, null), new vl1(ov1Var, str4, (byte) 10), false);
                    L.k();
                    L.p(13, -1, ve6.M0(2131747552, null));
                } else {
                    L.b(R.drawable.msg_discussion, ve6.M0(2131745321, null), new ko1(ov1Var, user, objArr2 == true ? 1 : 0), false);
                    if (!ogc.D(user)) {
                        String M0 = ve6.M0(2131743165, null);
                        final Object[] objArr4 = objArr == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: io1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr4;
                                ov1 ov1Var2 = ov1Var;
                                switch (b4) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        dqc.m(user, false, userFull != null && userFull.video_calls_available, ov1Var2.getParentActivity(), userFull, ov1Var2.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        dqc.m(user, true, userFull2 != null && userFull2.video_calls_available, ov1Var2.getParentActivity(), userFull2, ov1Var2.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b4 = 1;
                        L.b(R.drawable.msg_videocall, ve6.M0(2131743255, null), new Runnable() { // from class: io1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                ov1 ov1Var2 = ov1Var;
                                switch (b42) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        dqc.m(user, false, userFull != null && userFull.video_calls_available, ov1Var2.getParentActivity(), userFull, ov1Var2.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        dqc.m(user, true, userFull2 != null && userFull2.video_calls_available, ov1Var2.getParentActivity(), userFull2, ov1Var2.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, ve6.M0(2131743166, null), new vl1(ov1Var, str4, (byte) 6), false);
                    L.b(R.drawable.msg_copy, ve6.M0(2131751717, null), new vl1(ov1Var, str4, (byte) 7), false);
                    L.k();
                    L.n(user, ve6.M0(2131743190, null), new co1(ov1Var, fz9Var, user, (byte) 1));
                }
                fz9Var.e(L);
                if (characterStyle instanceof ldc) {
                    String url = ((ldc) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, nr7.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    fz9Var.f(yc2Var, characterStyle, spannableString, false);
                } else {
                    fz9Var.f(yc2Var, characterStyle, null, false);
                }
                ov1Var.showDialog(fz9Var);
                break;
            case 4:
                ov1 ov1Var2 = (ov1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                w77 w77Var = (w77) obj3;
                Long l = (Long) obj;
                int i2 = ov1Var2.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    ij.I(ov1Var2.getParentActivity(), ov1Var2.l6, new nt((Object) ov1Var2, (Object) tL_document2, obj7, str5, (byte) 3), ov1Var2.Da);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    ov1Var2.getSendMessagesHelper().t0(tL_document, str5, ov1Var2.l6, ov1Var2.F5, ov1Var2.m4, null, ov1Var2.D5, w77Var, true, 0, 0, false, obj7, ov1Var2.W6(), l.longValue(), ov1Var2.i7(), ov1Var2.y5);
                }
                ov1Var2.C7(false);
                ov1Var2.a0.j(tL_document);
                ov1Var2.a0.setFieldText("");
                break;
            case 5:
                yk3 yk3Var = (yk3) obj6;
                Long l2 = (Long) obj4;
                ((hd) obj5).dismiss();
                yk3Var.getMessagesController().c3(l2, null, 32);
                sk3 sk3Var = yk3Var.E2;
                yk3Var.removeSelfFromStack();
                ((ui1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (sk3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ui7.a(-l2.longValue(), 0L));
                    sk3Var.q(yk3Var, arrayList, null, false, yk3Var.L2, yk3Var.M2, yk3Var.N2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                x24 x24Var = ((w24) obj6).a;
                String str6 = x24Var.w;
                ArrayList arrayList5 = x24Var.r;
                ArrayList arrayList6 = x24Var.h;
                ArrayList arrayList7 = x24Var.s;
                x34 x34Var = x24Var.G;
                k24 k24Var = x34Var.Q;
                if (((String) obj4).equals(str6)) {
                    x34Var.W.d(false);
                    x24Var.E = true;
                    bc9 adapter = k24Var.getAdapter();
                    x24 x24Var2 = x34Var.T;
                    if (adapter != x24Var2) {
                        k24Var.setAdapter(x24Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(x24Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        q24 q24Var = (q24) obj8;
                        if (longSparseIntArray.indexOfKey(q24Var.c.id) < 0) {
                            longSparseIntArray.append(q24Var.c.id, 1);
                            arrayList7.add(q24Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        q24 q24Var2 = (q24) obj9;
                        if (longSparseIntArray.indexOfKey(q24Var2.c.id) < 0) {
                            longSparseIntArray.append(q24Var2.c.id, 1);
                            arrayList7.add(q24Var2);
                        }
                    }
                    x24Var.f();
                    break;
                }
                break;
            case 7:
                fo7 fo7Var = (fo7) obj4;
                ysb ysbVar = (ysb) obj2;
                po1 po1Var = (po1) obj3;
                String str7 = (String) obj;
                ((l85) obj6).d = false;
                ((o51) obj5).setLoading(false);
                if (str7 != null) {
                    p31.d0(str7, fo7Var.E, ysbVar);
                }
                po1Var.run();
                break;
            case 8:
                wza wzaVar = (wza) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                k51[] k51VarArr = (k51[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new ewa(wzaVar.getContext(), wzaVar.H0, wzaVar.a, starGift.title, arrayList8, false).show();
                } else {
                    wzaVar.p2(k51VarArr[0], ve6.a0(null, null, 2131749996, bc.I0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                txb txbVar = (txb) obj4;
                j3d j3dVar = (j3d) obj2;
                shc shcVar = (shc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                txb.a((sxb) obj6);
                if (!((boolean[]) obj5)[0]) {
                    sxb d = txb.d(txbVar, "parseJSON");
                    try {
                        j3dVar.c = j3dVar.i(j3dVar.a, jSONObject);
                    } catch (Exception e2) {
                        txb.c(txbVar, "error: " + e2);
                        ae4.g(e2, true);
                    }
                    txb.a(d);
                    shcVar.a(j3dVar);
                    TLRPC.TL_webPage tL_webPage = j3dVar.c;
                    if (tL_webPage != null) {
                        j3d.e.put(tL_webPage, j3dVar);
                    }
                    txb.b(txbVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tu0(w24 w24Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = w24Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ tu0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
