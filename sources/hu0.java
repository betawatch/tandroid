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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu0 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hu0(rv0 rv0Var, pv0 pv0Var, String str, ot0 ot0Var, String str2) {
        this.a = (byte) 0;
        this.b = rv0Var;
        this.e = pv0Var;
        this.c = str;
        this.f = ot0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gfc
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
                rv0 rv0Var = (rv0) obj6;
                pv0 pv0Var = (pv0) obj5;
                String str = (String) obj4;
                ot0 ot0Var = (ot0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    rv0Var.u(pv0Var, "secure_storage_failed", rv0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        ot0Var.j(str3);
                        rv0Var.u(pv0Var, "secure_storage_key_restored", rv0.y("req_id", str, "value", (String) ot0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        rv0Var.u(pv0Var, "secure_storage_failed", rv0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                gl.d3(new ga7((rv0) obj6, (File) obj, (hd) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                gl.d3(new ga7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final cv1 cv1Var = (cv1) obj6;
                ec2 ec2Var = (ec2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull Y1 = user != null ? cv1Var.getMessagesController().Y1(user.id) : null;
                gv5 L = gv5.L(cv1Var, ec2Var);
                ww9 ww9Var = new ww9(cv1Var.getParentActivity(), cv1Var.Ca);
                L.p = new fm1(ww9Var, b2);
                ft ftVar = new ft(cv1Var, user, str4, (byte) 8);
                gv5 M = L.M();
                M.b(R.drawable.ic_ab_back, sc6.M0(2131753741, null), new xn1(L, objArr3 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, sc6.M0(2131751674, null), new qn1(cv1Var, L, str4, (byte) 2), false);
                M.b(R.drawable.menu_contact_existing, sc6.M0(2131754368, null), new fv0(ftVar, (byte) 27), false);
                byte b3 = 4;
                if (tL_contact == null && (user == null || !cv1Var.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(R.drawable.msg_contact_add, sc6.M0(2131754370, null), new b10(L, M, b3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, sc6.M0(2131748853, null), new jl1(cv1Var, str4, (byte) 8), false);
                    L.b(R.drawable.msg_calls_regular, sc6.M0(2131743166, null), new jl1(cv1Var, str4, (byte) 9), false);
                    L.b(R.drawable.msg_copy, sc6.M0(2131751717, null), new jl1(cv1Var, str4, (byte) 10), false);
                    L.k();
                    L.p(13, -1, sc6.M0(2131747552, null));
                } else {
                    L.b(R.drawable.msg_discussion, sc6.M0(2131745321, null), new yn1(cv1Var, user, objArr2 == true ? 1 : 0), false);
                    if (!cec.D(user)) {
                        String M0 = sc6.M0(2131743165, null);
                        final Object[] objArr4 = objArr == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: wn1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr4;
                                cv1 cv1Var2 = cv1Var;
                                switch (b4) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        pnc.m(user, false, userFull != null && userFull.video_calls_available, cv1Var2.getParentActivity(), userFull, cv1Var2.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        pnc.m(user, true, userFull2 != null && userFull2.video_calls_available, cv1Var2.getParentActivity(), userFull2, cv1Var2.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b4 = 1;
                        L.b(R.drawable.msg_videocall, sc6.M0(2131743255, null), new Runnable() { // from class: wn1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                cv1 cv1Var2 = cv1Var;
                                switch (b42) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        pnc.m(user, false, userFull != null && userFull.video_calls_available, cv1Var2.getParentActivity(), userFull, cv1Var2.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        pnc.m(user, true, userFull2 != null && userFull2.video_calls_available, cv1Var2.getParentActivity(), userFull2, cv1Var2.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, sc6.M0(2131743166, null), new jl1(cv1Var, str4, (byte) 6), false);
                    L.b(R.drawable.msg_copy, sc6.M0(2131751717, null), new jl1(cv1Var, str4, (byte) 7), false);
                    L.k();
                    L.n(user, sc6.M0(2131743190, null), new qn1(cv1Var, ww9Var, user, (byte) 1));
                }
                ww9Var.e(L);
                if (characterStyle instanceof zac) {
                    String url = ((zac) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, ep7.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    ww9Var.f(ec2Var, characterStyle, spannableString, false);
                } else {
                    ww9Var.f(ec2Var, characterStyle, null, false);
                }
                cv1Var.showDialog(ww9Var);
                break;
            case 4:
                cv1 cv1Var2 = (cv1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                u57 u57Var = (u57) obj3;
                Long l = (Long) obj;
                int i2 = cv1Var2.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    ij.J(cv1Var2.getParentActivity(), cv1Var2.l6, new ot((Object) cv1Var2, (Object) tL_document2, obj7, str5, (byte) 3), cv1Var2.Ca);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    cv1Var2.getSendMessagesHelper().t0(tL_document, str5, cv1Var2.l6, cv1Var2.F5, cv1Var2.m4, null, cv1Var2.D5, u57Var, true, 0, 0, false, obj7, cv1Var2.W6(), l.longValue(), cv1Var2.j7(), cv1Var2.y5);
                }
                cv1Var2.D7(false);
                cv1Var2.a0.j(tL_document);
                cv1Var2.a0.setFieldText("");
                break;
            case 5:
                dk3 dk3Var = (dk3) obj6;
                Long l2 = (Long) obj4;
                ((hd) obj5).dismiss();
                dk3Var.getMessagesController().c3(l2, null, 32);
                xj3 xj3Var = dk3Var.E2;
                dk3Var.removeSelfFromStack();
                ((ii1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (xj3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(qg7.a(-l2.longValue(), 0L));
                    xj3Var.q(dk3Var, arrayList, null, false, dk3Var.L2, dk3Var.M2, dk3Var.N2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                x14 x14Var = ((w14) obj6).a;
                String str6 = x14Var.w;
                ArrayList arrayList5 = x14Var.r;
                ArrayList arrayList6 = x14Var.h;
                ArrayList arrayList7 = x14Var.s;
                x24 x24Var = x14Var.G;
                k14 k14Var = x24Var.Q;
                if (((String) obj4).equals(str6)) {
                    x24Var.W.d(false);
                    x14Var.E = true;
                    r99 adapter = k14Var.getAdapter();
                    x14 x14Var2 = x24Var.T;
                    if (adapter != x14Var2) {
                        k14Var.setAdapter(x14Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(x14Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        q14 q14Var = (q14) obj8;
                        if (longSparseIntArray.indexOfKey(q14Var.c.id) < 0) {
                            longSparseIntArray.append(q14Var.c.id, 1);
                            arrayList7.add(q14Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        q14 q14Var2 = (q14) obj9;
                        if (longSparseIntArray.indexOfKey(q14Var2.c.id) < 0) {
                            longSparseIntArray.append(q14Var2.c.id, 1);
                            arrayList7.add(q14Var2);
                        }
                    }
                    x14Var.f();
                    break;
                }
                break;
            case 7:
                dm7 dm7Var = (dm7) obj4;
                kqb kqbVar = (kqb) obj2;
                co1 co1Var = (co1) obj3;
                String str7 = (String) obj;
                ((k65) obj6).d = false;
                ((d51) obj5).setLoading(false);
                if (str7 != null) {
                    e31.d0(str7, dm7Var.F, kqbVar);
                }
                co1Var.run();
                break;
            case 8:
                kxa kxaVar = (kxa) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                z41[] z41VarArr = (z41[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new sta(kxaVar.getContext(), kxaVar.J0, kxaVar.a, starGift.title, arrayList8, false).show();
                } else {
                    kxaVar.v2(z41VarArr[0], sc6.a0(null, null, 2131749996, bc.I0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                gvb gvbVar = (gvb) obj4;
                o0d o0dVar = (o0d) obj2;
                gfc gfcVar = (gfc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                gvb.a((fvb) obj6);
                if (!((boolean[]) obj5)[0]) {
                    fvb d = gvb.d(gvbVar, "parseJSON");
                    try {
                        o0dVar.c = o0dVar.i(o0dVar.a, jSONObject);
                    } catch (Exception e2) {
                        gvb.c(gvbVar, "error: " + e2);
                        yc4.g(e2, true);
                    }
                    gvb.a(d);
                    gfcVar.a(o0dVar);
                    TLRPC.TL_webPage tL_webPage = o0dVar.c;
                    if (tL_webPage != null) {
                        o0d.e.put(tL_webPage, o0dVar);
                    }
                    gvb.b(gvbVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hu0(w14 w14Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = w14Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ hu0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
