// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jv0(sw0 sw0Var, qw0 qw0Var, String str, ru0 ru0Var, String str2) {
        this.a = (byte) 0;
        this.b = sw0Var;
        this.e = qw0Var;
        this.c = str;
        this.f = ru0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xjf
    public final void a(Object obj) {
        ku1 ku1Var;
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
        Object[] objArr5 = 0;
        switch (b) {
            case 0:
                sw0 sw0Var = (sw0) obj6;
                qw0 qw0Var = (qw0) obj5;
                String str = (String) obj4;
                ru0 ru0Var = (ru0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    sw0Var.u(qw0Var, "secure_storage_failed", sw0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        ru0Var.j(str3);
                        sw0Var.u(qw0Var, "secure_storage_key_restored", sw0.y("req_id", str, "value", (String) ru0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        sw0Var.u(qw0Var, "secure_storage_failed", sw0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                pm.h3(new h97((sw0) obj6, (File) obj, (bf) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                pm.h3(new h97(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final ku1 ku1Var2 = (ku1) obj6;
                nb2 nb2Var = (nb2) obj5;
                String str4 = (String) obj4;
                ppb ppbVar = (ppb) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final w8d w8dVar = (w8d) obj;
                final x8d c2 = w8dVar != null ? ku1Var2.getMessagesController().c2(w8dVar.id) : null;
                uv5 L = uv5.L(ku1Var2, nb2Var);
                fu9 fu9Var = new fu9(ku1Var2.getParentActivity(), ku1Var2.Na);
                L.p = new pm1(fu9Var, b2);
                ec7 ec7Var = new ec7(ku1Var2, w8dVar, str4, (byte) 10);
                uv5 M = L.M();
                M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(L, objArr5 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, md6.M0(2131751640, null), new jo1((Object) ku1Var2, (Object) L, (Object) str4, (byte) (objArr4 == true ? 1 : 0)), false);
                M.b(R.drawable.menu_contact_existing, md6.M0(2131754368, null), new ko1(ec7Var, objArr3 == true ? 1 : 0), false);
                byte b3 = 4;
                if (ppbVar == null && (w8dVar == null || !ku1Var2.getContactsController().j0.containsKey(Long.valueOf(w8dVar.id)))) {
                    L.b(R.drawable.msg_contact_add, md6.M0(2131754370, null), new x20(L, M, b3), false);
                    L.k();
                }
                if (w8dVar == null) {
                    L.b(R.drawable.menu_invit_telegram, md6.M0(2131748749, null), new tl1(ku1Var2, str4, (byte) 8), false);
                    L.b(R.drawable.msg_calls_regular, md6.M0(2131742869, null), new tl1(ku1Var2, str4, (byte) 9), false);
                    L.b(R.drawable.msg_copy, md6.M0(2131751683, null), new tl1(ku1Var2, str4, (byte) 10), false);
                    L.k();
                    L.p(13, -1, md6.M0(2131747365, null));
                } else {
                    L.b(R.drawable.msg_discussion, md6.M0(2131745124, null), new lo1(ku1Var2, w8dVar, objArr2 == true ? 1 : 0), false);
                    if (!hif.D(w8dVar)) {
                        String M0 = md6.M0(2131742868, null);
                        final Object[] objArr6 = objArr == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: ho1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr6;
                                ku1 ku1Var3 = ku1Var2;
                                switch (b4) {
                                    case 0:
                                        x8d x8dVar = c2;
                                        efi.m(w8dVar, false, x8dVar != null && x8dVar.video_calls_available, ku1Var3.getParentActivity(), x8dVar, ku1Var3.getAccountInstance());
                                        break;
                                    default:
                                        x8d x8dVar2 = c2;
                                        efi.m(w8dVar, true, x8dVar2 != null && x8dVar2.video_calls_available, ku1Var3.getParentActivity(), x8dVar2, ku1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b4 = 1;
                        L.b(R.drawable.msg_videocall, md6.M0(2131742959, null), new Runnable() { // from class: ho1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                ku1 ku1Var3 = ku1Var2;
                                switch (b42) {
                                    case 0:
                                        x8d x8dVar = c2;
                                        efi.m(w8dVar, false, x8dVar != null && x8dVar.video_calls_available, ku1Var3.getParentActivity(), x8dVar, ku1Var3.getAccountInstance());
                                        break;
                                    default:
                                        x8d x8dVar2 = c2;
                                        efi.m(w8dVar, true, x8dVar2 != null && x8dVar2.video_calls_available, ku1Var3.getParentActivity(), x8dVar2, ku1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, md6.M0(2131742869, null), new tl1(ku1Var2, str4, (byte) 6), false);
                    L.b(R.drawable.msg_copy, md6.M0(2131751683, null), new tl1(ku1Var2, str4, (byte) 7), false);
                    L.k();
                    L.n(w8dVar, md6.M0(2131742893, null), new vv0(ku1Var2, fu9Var, w8dVar, (byte) 29));
                }
                fu9Var.e(L);
                if (characterStyle instanceof fff) {
                    String url = ((fff) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, jq7.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    fu9Var.f(nb2Var, characterStyle, spannableString, false);
                } else {
                    fu9Var.f(nb2Var, characterStyle, null, false);
                }
                ku1Var2.showDialog(fu9Var);
                break;
            case 4:
                ku1 ku1Var3 = (ku1) obj6;
                rsb rsbVar = (rsb) obj5;
                String str5 = (String) obj4;
                j57 j57Var = (j57) obj3;
                Long l = (Long) obj;
                int i2 = ku1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    ku1Var = ku1Var3;
                    sk.I(ku1Var3.getParentActivity(), ku1Var3.q6, new zu((Object) ku1Var, (Object) rsbVar, str5, obj7, (byte) 3), ku1Var.Na);
                } else {
                    ku1Var = ku1Var3;
                    ku1Var.getSendMessagesHelper().t0(rsbVar, str5, ku1Var.q6, ku1Var.K5, ku1Var.q4, null, ku1Var.I5, j57Var, true, 0, 0, false, obj7, ku1Var.h7(), l.longValue(), ku1Var.t7(), ku1Var.D5);
                }
                ku1Var.M7(false);
                ku1Var.e0.j(rsbVar);
                ku1Var.e0.setFieldText("");
                break;
            case 5:
                dk3 dk3Var = (dk3) obj6;
                Long l2 = (Long) obj4;
                ((bf) obj5).dismiss();
                dk3Var.getMessagesController().e3(l2, null, 32);
                xj3 xj3Var = dk3Var.H2;
                dk3Var.removeSelfFromStack();
                ((xi1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (xj3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(gg7.a(-l2.longValue(), 0L));
                    xj3Var.s(dk3Var, arrayList, null, false, dk3Var.O2, dk3Var.P2, dk3Var.Q2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                h14 h14Var = (h14) ((zq3) obj6).b;
                String str6 = h14Var.w;
                ArrayList arrayList5 = h14Var.r;
                ArrayList arrayList6 = h14Var.h;
                ArrayList arrayList7 = h14Var.s;
                d24 d24Var = h14Var.J;
                w04 w04Var = d24Var.T;
                if (((String) obj4).equals(str6)) {
                    d24Var.c0.d(false);
                    h14Var.H = true;
                    d89 adapter = w04Var.getAdapter();
                    h14 h14Var2 = d24Var.W;
                    if (adapter != h14Var2) {
                        w04Var.setAdapter(h14Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(h14Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        c14 c14Var = (c14) obj8;
                        if (longSparseIntArray.indexOfKey(c14Var.c.id) < 0) {
                            longSparseIntArray.append(c14Var.c.id, 1);
                            arrayList7.add(c14Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        c14 c14Var2 = (c14) obj9;
                        if (longSparseIntArray.indexOfKey(c14Var2.c.id) < 0) {
                            longSparseIntArray.append(c14Var2.c.id, 1);
                            arrayList7.add(c14Var2);
                        }
                    }
                    h14Var.f();
                    break;
                }
                break;
            case 7:
                zl7 zl7Var = (zl7) obj4;
                ave aveVar = (ave) obj2;
                po1 po1Var = (po1) obj3;
                String str7 = (String) obj;
                ((r85) obj6).d = false;
                ((e61) obj5).setLoading(false);
                if (str7 != null) {
                    d41.e0(str7, zl7Var.H, aveVar);
                }
                po1Var.run();
                break;
            case 8:
                bta btaVar = (bta) obj6;
                cwc cwcVar = (cwc) obj5;
                ewc ewcVar = (ewc) obj4;
                a61[] a61VarArr = (a61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new mpa(btaVar.getContext(), btaVar.K0, btaVar.a, cwcVar.title, arrayList8, false).show();
                } else {
                    btaVar.y2(a61VarArr[0], md6.a0(null, null, 2131749923, fc.R0(uci.a(ewcVar))), false);
                }
                zArr[0] = false;
                break;
            default:
                yze yzeVar = (yze) obj4;
                t6g t6gVar = (t6g) obj2;
                xjf xjfVar = (xjf) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                yze.a((xze) obj6);
                if (!((boolean[]) obj5)[0]) {
                    xze d = yze.d(yzeVar, "parseJSON");
                    try {
                        t6gVar.c = t6gVar.i(t6gVar.a, jSONObject);
                    } catch (Exception e2) {
                        yze.c(yzeVar, "error: " + e2);
                        xc4.g(e2, true);
                    }
                    yze.a(d);
                    xjfVar.a(t6gVar);
                    hdd hddVar = t6gVar.c;
                    if (hddVar != null) {
                        t6g.e.put(hddVar, t6gVar);
                    }
                    yze.b(yzeVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jv0(zq3 zq3Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = zq3Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ jv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
