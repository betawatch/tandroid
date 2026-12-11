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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qv0(zw0 zw0Var, ww0 ww0Var, String str, xu0 xu0Var, String str2) {
        this.a = (byte) 0;
        this.b = zw0Var;
        this.e = ww0Var;
        this.c = str;
        this.f = xu0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xkc
    public final void a(Object obj) {
        uz5 uz5Var;
        uz5 uz5Var2;
        hw1 hw1Var;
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
        switch (b) {
            case 0:
                zw0 zw0Var = (zw0) obj6;
                ww0 ww0Var = (ww0) obj5;
                String str = (String) obj4;
                xu0 xu0Var = (xu0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    zw0Var.u(ww0Var, "secure_storage_failed", zw0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        xu0Var.j(str3);
                        zw0Var.u(ww0Var, "secure_storage_key_restored", zw0.y("req_id", str, "value", (String) xu0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        zw0Var.u(ww0Var, "secure_storage_failed", zw0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                am.f3(new ze7((zw0) obj6, (File) obj, (ce) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                am.f3(new ze7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final hw1 hw1Var2 = (hw1) obj6;
                td2 td2Var = (td2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull Y1 = user != null ? hw1Var2.getMessagesController().Y1(user.id) : null;
                uz5 L = uz5.L(hw1Var2, td2Var);
                a2a a2aVar = new a2a(hw1Var2.getParentActivity(), hw1Var2.Ha);
                L.p = new mn1(a2aVar, b2);
                qd qdVar = new qd(hw1Var2, user, str4, (byte) 9);
                uz5 M = L.M();
                M.b(R.drawable.ic_ab_back, jh6.M0(2131753742, null), new vo1(L, objArr2 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, jh6.M0(2131751676, null), new wo1((Object) hw1Var2, (Object) L, (Object) str4, (byte) (objArr == true ? 1 : 0)), false);
                M.b(R.drawable.menu_contact_existing, jh6.M0(2131754368, null), new ct0(qdVar, (byte) 29), false);
                byte b3 = 4;
                if (tL_contact == null) {
                    if (user != null) {
                        uz5Var2 = L;
                        if (hw1Var2.getContactsController().g0.containsKey(Long.valueOf(user.id))) {
                            uz5Var = uz5Var2;
                        }
                    } else {
                        uz5Var2 = L;
                    }
                    uz5Var = uz5Var2;
                    uz5Var.b(R.drawable.msg_contact_add, jh6.M0(2131754370, null), new j20(uz5Var, M, b3), false);
                    uz5Var.k();
                } else {
                    uz5Var = L;
                }
                if (user == null) {
                    uz5Var.b(R.drawable.menu_invit_telegram, jh6.M0(2131748837, null), new rm1(hw1Var2, str4, (byte) 6), false);
                    uz5Var.b(R.drawable.msg_calls_regular, jh6.M0(2131743093, null), new rm1(hw1Var2, str4, (byte) 7), false);
                    uz5Var.b(R.drawable.msg_copy, jh6.M0(2131751719, null), new rm1(hw1Var2, str4, (byte) 8), false);
                    uz5Var.k();
                    uz5Var.p(13, -1, jh6.M0(2131747491, null));
                } else {
                    final byte b4 = 0;
                    uz5Var.b(R.drawable.msg_discussion, jh6.M0(2131745251, null), new xo1(hw1Var2, user, b4), false);
                    if (!rjc.D(user)) {
                        uz5Var.b(R.drawable.msg_calls, jh6.M0(2131743092, null), new Runnable() { // from class: uo1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                hw1 hw1Var3 = hw1Var2;
                                switch (b5) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        gtc.m(user, false, userFull != null && userFull.video_calls_available, hw1Var3.getParentActivity(), userFull, hw1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        gtc.m(user, true, userFull2 != null && userFull2.video_calls_available, hw1Var3.getParentActivity(), userFull2, hw1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b5 = 1;
                        uz5Var.b(R.drawable.msg_videocall, jh6.M0(2131743182, null), new Runnable() { // from class: uo1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                hw1 hw1Var3 = hw1Var2;
                                switch (b52) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        gtc.m(user, false, userFull != null && userFull.video_calls_available, hw1Var3.getParentActivity(), userFull, hw1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        gtc.m(user, true, userFull2 != null && userFull2.video_calls_available, hw1Var3.getParentActivity(), userFull2, hw1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    uz5Var.b(R.drawable.msg_calls_regular, jh6.M0(2131743093, null), new rm1(hw1Var2, str4, (byte) 4), false);
                    uz5Var.b(R.drawable.msg_copy, jh6.M0(2131751719, null), new rm1(hw1Var2, str4, (byte) 5), false);
                    uz5Var.k();
                    uz5Var.n(user, jh6.M0(2131743117, null), new xw0(hw1Var2, a2aVar, user, (byte) 29));
                }
                a2aVar.e(uz5Var);
                if (characterStyle instanceof mgc) {
                    String url = ((mgc) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, ru7.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    a2aVar.f(td2Var, characterStyle, spannableString, false);
                } else {
                    a2aVar.f(td2Var, characterStyle, null, false);
                }
                hw1Var2.showDialog(a2aVar);
                break;
            case 4:
                hw1 hw1Var3 = (hw1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                y97 y97Var = (y97) obj3;
                Long l = (Long) obj;
                int i2 = hw1Var3.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    hw1Var = hw1Var3;
                    ck.I(hw1Var3.getParentActivity(), hw1Var3.l6, new lu((Object) hw1Var, (Object) tL_document, obj7, str5, (byte) 3), hw1Var.Ha);
                } else {
                    hw1Var = hw1Var3;
                    hw1Var.getSendMessagesHelper().t0(tL_document, str5, hw1Var.l6, hw1Var.F5, hw1Var.m4, null, hw1Var.D5, y97Var, true, 0, 0, false, obj7, hw1Var.Y6(), l.longValue(), hw1Var.k7(), hw1Var.y5);
                }
                hw1Var.E7(false);
                hw1Var.a0.j(tL_document);
                hw1Var.a0.setFieldText("");
                break;
            case 5:
                am3 am3Var = (am3) obj6;
                Long l2 = (Long) obj4;
                ((ce) obj5).dismiss();
                am3Var.getMessagesController().c3(l2, null, 32);
                ul3 ul3Var = am3Var.E2;
                am3Var.removeSelfFromStack();
                ((pj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (ul3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(yk7.a(-l2.longValue(), 0L));
                    ul3Var.t(am3Var, arrayList, null, false, am3Var.L2, am3Var.M2, am3Var.N2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                y34 y34Var = ((x34) obj6).a;
                String str6 = y34Var.w;
                ArrayList arrayList5 = y34Var.r;
                ArrayList arrayList6 = y34Var.h;
                ArrayList arrayList7 = y34Var.s;
                y44 y44Var = y34Var.G;
                l34 l34Var = y44Var.Q;
                if (((String) obj4).equals(str6)) {
                    y44Var.W.d(false);
                    y34Var.E = true;
                    df9 adapter = l34Var.getAdapter();
                    y34 y34Var2 = y44Var.T;
                    if (adapter != y34Var2) {
                        l34Var.setAdapter(y34Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(y34Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        r34 r34Var = (r34) obj8;
                        if (longSparseIntArray.indexOfKey(r34Var.c.id) < 0) {
                            longSparseIntArray.append(r34Var.c.id, 1);
                            arrayList7.add(r34Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        r34 r34Var2 = (r34) obj9;
                        if (longSparseIntArray.indexOfKey(r34Var2.c.id) < 0) {
                            longSparseIntArray.append(r34Var2.c.id, 1);
                            arrayList7.add(r34Var2);
                        }
                    }
                    y34Var.f();
                    break;
                }
                break;
            case 7:
                hq7 hq7Var = (hq7) obj4;
                ewb ewbVar = (ewb) obj2;
                lp1 lp1Var = (lp1) obj3;
                String str7 = (String) obj;
                ((ya5) obj6).d = false;
                ((l61) obj5).setLoading(false);
                if (str7 != null) {
                    m41.d0(str7, hq7Var.E, ewbVar);
                }
                lp1Var.run();
                break;
            case 8:
                d3b d3bVar = (d3b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                h61[] h61VarArr = (h61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new kza(d3bVar.getContext(), d3bVar.H0, d3bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    d3bVar.s2(h61VarArr[0], jh6.a0(null, null, 2131749998, ec.K0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                z0c z0cVar = (z0c) obj4;
                p6d p6dVar = (p6d) obj2;
                xkc xkcVar = (xkc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                z0c.a((y0c) obj6);
                if (!((boolean[]) obj5)[0]) {
                    y0c d = z0c.d(z0cVar, "parseJSON");
                    try {
                        p6dVar.c = p6dVar.i(p6dVar.a, jSONObject);
                    } catch (Exception e2) {
                        z0c.c(z0cVar, "error: " + e2);
                        lf4.g(e2, true);
                    }
                    z0c.a(d);
                    xkcVar.a(p6dVar);
                    TLRPC.TL_webPage tL_webPage = p6dVar.c;
                    if (tL_webPage != null) {
                        p6d.e.put(tL_webPage, p6dVar);
                    }
                    z0c.b(z0cVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qv0(x34 x34Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = x34Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ qv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
