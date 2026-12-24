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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dx0(my0 my0Var, jy0 jy0Var, String str, kw0 kw0Var, String str2) {
        this.a = (byte) 0;
        this.b = my0Var;
        this.e = jy0Var;
        this.c = str;
        this.f = kw0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kyc
    public final void a(Object obj) {
        yx1 yx1Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (b) {
            case 0:
                my0 my0Var = (my0) obj6;
                jy0 jy0Var = (jy0) obj5;
                String str = (String) obj4;
                kw0 kw0Var = (kw0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    my0Var.u(jy0Var, "secure_storage_failed", my0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        kw0Var.j(str3);
                        my0Var.u(jy0Var, "secure_storage_key_restored", my0.y("req_id", str, "value", (String) kw0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        my0Var.u(jy0Var, "secure_storage_failed", my0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                cn.g3(new gm7((my0) obj6, (File) obj, (ef) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                cn.g3(new gm7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final yx1 yx1Var2 = (yx1) obj6;
                eg2 eg2Var = (eg2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull b22 = user != null ? yx1Var2.getMessagesController().b2(user.id) : null;
                g76 L = g76.L(yx1Var2, eg2Var);
                qca qcaVar = new qca(yx1Var2.getParentActivity(), yx1Var2.Ma);
                L.p = new fp1(qcaVar, b2);
                se seVar = new se(yx1Var2, user, str4, (byte) 9);
                g76 M = L.M();
                M.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new yq1(L, objArr4 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, xo6.M0(2131751640, null), new ky0(yx1Var2, L, str4), false);
                M.b(R.drawable.menu_contact_existing, xo6.M0(2131754368, null), new zq1(seVar, objArr3 == true ? 1 : 0), false);
                byte b3 = 4;
                if (tL_contact == null && (user == null || !yx1Var2.getContactsController().j0.containsKey(Long.valueOf(user.id)))) {
                    L.b(R.drawable.msg_contact_add, xo6.M0(2131754370, null), new u30(L, M, b3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, xo6.M0(2131748746, null), new jo1(yx1Var2, str4, (byte) 8), false);
                    L.b(R.drawable.msg_calls_regular, xo6.M0(2131742965, null), new jo1(yx1Var2, str4, (byte) 9), false);
                    L.b(R.drawable.msg_copy, xo6.M0(2131751683, null), new jo1(yx1Var2, str4, (byte) 10), false);
                    L.k();
                    L.p(13, -1, xo6.M0(2131747395, null));
                } else {
                    L.b(R.drawable.msg_discussion, xo6.M0(2131745154, null), new ar1(yx1Var2, user, objArr2 == true ? 1 : 0), false);
                    if (!uwc.D(user)) {
                        String M0 = xo6.M0(2131742964, null);
                        final Object[] objArr5 = objArr == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: xq1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr5;
                                yx1 yx1Var3 = yx1Var2;
                                switch (b4) {
                                    case 0:
                                        TLRPC.UserFull userFull = b22;
                                        d8d.m(user, false, userFull != null && userFull.video_calls_available, yx1Var3.getParentActivity(), userFull, yx1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = b22;
                                        d8d.m(user, true, userFull2 != null && userFull2.video_calls_available, yx1Var3.getParentActivity(), userFull2, yx1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b4 = 1;
                        L.b(R.drawable.msg_videocall, xo6.M0(2131743054, null), new Runnable() { // from class: xq1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                yx1 yx1Var3 = yx1Var2;
                                switch (b42) {
                                    case 0:
                                        TLRPC.UserFull userFull = b22;
                                        d8d.m(user, false, userFull != null && userFull.video_calls_available, yx1Var3.getParentActivity(), userFull, yx1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = b22;
                                        d8d.m(user, true, userFull2 != null && userFull2.video_calls_available, yx1Var3.getParentActivity(), userFull2, yx1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, xo6.M0(2131742965, null), new jo1(yx1Var2, str4, (byte) 6), false);
                    L.b(R.drawable.msg_copy, xo6.M0(2131751683, null), new jo1(yx1Var2, str4, (byte) 7), false);
                    L.k();
                    L.n(user, xo6.M0(2131742989, null), new ky0(yx1Var2, qcaVar, user, (byte) 28));
                }
                qcaVar.e(L);
                if (characterStyle instanceof ntc) {
                    String url = ((ntc) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, j38.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    qcaVar.f(eg2Var, characterStyle, spannableString, false);
                } else {
                    qcaVar.f(eg2Var, characterStyle, null, false);
                }
                yx1Var2.showDialog(qcaVar);
                break;
            case 4:
                yx1 yx1Var3 = (yx1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                bi7 bi7Var = (bi7) obj3;
                Long l = (Long) obj;
                int i2 = yx1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    yx1Var = yx1Var3;
                    el.I(yx1Var3.getParentActivity(), yx1Var3.p6, new ov((Object) yx1Var, (Object) tL_document, obj7, str5, (byte) 3), yx1Var.Ma);
                } else {
                    yx1Var = yx1Var3;
                    yx1Var.getSendMessagesHelper().t0(tL_document, str5, yx1Var.p6, yx1Var.J5, yx1Var.q4, null, yx1Var.H5, bi7Var, true, 0, 0, false, obj7, yx1Var.e7(), l.longValue(), yx1Var.q7(), yx1Var.C5);
                }
                yx1Var.J7(false);
                yx1Var.e0.k(tL_document);
                yx1Var.e0.setFieldText("");
                break;
            case 5:
                gq3 gq3Var = (gq3) obj6;
                Long l2 = (Long) obj4;
                ((ef) obj5).dismiss();
                gq3Var.getMessagesController().f3(l2, null, 32);
                aq3 aq3Var = gq3Var.H2;
                gq3Var.removeSelfFromStack();
                ((ll1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (aq3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dt7.a(-l2.longValue(), 0L));
                    aq3Var.t(gq3Var, arrayList, null, false, gq3Var.O2, gq3Var.P2, gq3Var.Q2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                p84 p84Var = ((o84) obj6).a;
                String str6 = p84Var.w;
                ArrayList arrayList5 = p84Var.r;
                ArrayList arrayList6 = p84Var.h;
                ArrayList arrayList7 = p84Var.s;
                p94 p94Var = p84Var.J;
                c84 c84Var = p94Var.T;
                if (((String) obj4).equals(str6)) {
                    p94Var.c0.d(false);
                    p84Var.H = true;
                    zo9 adapter = c84Var.getAdapter();
                    p84 p84Var2 = p94Var.W;
                    if (adapter != p84Var2) {
                        c84Var.setAdapter(p84Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(p84Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        i84 i84Var = (i84) obj8;
                        if (longSparseIntArray.indexOfKey(i84Var.c.id) < 0) {
                            longSparseIntArray.append(i84Var.c.id, 1);
                            arrayList7.add(i84Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        i84 i84Var2 = (i84) obj9;
                        if (longSparseIntArray.indexOfKey(i84Var2.c.id) < 0) {
                            longSparseIntArray.append(i84Var2.c.id, 1);
                            arrayList7.add(i84Var2);
                        }
                    }
                    p84Var.f();
                    break;
                }
                break;
            case 7:
                xy7 xy7Var = (xy7) obj4;
                h8c h8cVar = (h8c) obj2;
                dr1 dr1Var = (dr1) obj3;
                String str7 = (String) obj;
                ((sh5) obj6).d = false;
                ((f81) obj5).setLoading(false);
                if (str7 != null) {
                    d61.d0(str7, xy7Var.H, h8cVar);
                }
                dr1Var.run();
                break;
            case 8:
                meb mebVar = (meb) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                b81[] b81VarArr = (b81[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new pab(mebVar.getContext(), mebVar.K0, mebVar.a, starGift.title, arrayList8, false).show();
                } else {
                    mebVar.x2(b81VarArr[0], xo6.a0(null, null, 2131749924, fc.R0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                qdc qdcVar = (qdc) obj4;
                sld sldVar = (sld) obj2;
                kyc kycVar = (kyc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                qdc.a((pdc) obj6);
                if (!((boolean[]) obj5)[0]) {
                    pdc d = qdc.d(qdcVar, "parseJSON");
                    try {
                        sldVar.c = sldVar.i(sldVar.a, jSONObject);
                    } catch (Exception e2) {
                        qdc.c(qdcVar, "error: " + e2);
                        tk4.g(e2, true);
                    }
                    qdc.a(d);
                    kycVar.a(sldVar);
                    TLRPC.TL_webPage tL_webPage = sldVar.c;
                    if (tL_webPage != null) {
                        sld.e.put(tL_webPage, sldVar);
                    }
                    qdc.b(qdcVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dx0(o84 o84Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = o84Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ dx0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
