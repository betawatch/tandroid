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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qv0(zw0 zw0Var, xw0 xw0Var, String str, xu0 xu0Var, String str2) {
        this.a = (byte) 0;
        this.b = zw0Var;
        this.e = xw0Var;
        this.c = str;
        this.f = xu0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glc
    public final void a(Object obj) {
        wz5 wz5Var;
        wz5 wz5Var2;
        kw1 kw1Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        int i = 0;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                zw0 zw0Var = (zw0) obj6;
                xw0 xw0Var = (xw0) obj5;
                String str = (String) obj4;
                xu0 xu0Var = (xu0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    zw0Var.u(xw0Var, "secure_storage_failed", zw0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        xu0Var.j(str3);
                        zw0Var.u(xw0Var, "secure_storage_key_restored", zw0.y("req_id", str, "value", (String) xu0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        zw0Var.u(xw0Var, "secure_storage_failed", zw0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                bm.f3(new lf7((zw0) obj6, (File) obj, (de) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                bm.f3(new lf7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final kw1 kw1Var2 = (kw1) obj6;
                vd2 vd2Var = (vd2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull Y1 = user != null ? kw1Var2.getMessagesController().Y1(user.id) : null;
                wz5 L = wz5.L(kw1Var2, vd2Var);
                j2a j2aVar = new j2a(kw1Var2.getParentActivity(), kw1Var2.Da);
                L.p = new pn1(j2aVar, b2);
                rd rdVar = new rd(kw1Var2, user, str4, (byte) 9);
                wz5 M = L.M();
                M.b(R.drawable.ic_ab_back, kh6.M0(2131753741, null), new zo1(L, objArr == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, kh6.M0(2131751675, null), new yo1(kw1Var2, L, str4, (byte) 1), false);
                M.b(R.drawable.menu_contact_existing, kh6.M0(2131754368, null), new wj1(rdVar, (byte) 1), false);
                byte b3 = 4;
                if (tL_contact == null) {
                    if (user != null) {
                        wz5Var2 = L;
                        if (kw1Var2.getContactsController().g0.containsKey(Long.valueOf(user.id))) {
                            wz5Var = wz5Var2;
                        }
                    } else {
                        wz5Var2 = L;
                    }
                    wz5Var = wz5Var2;
                    wz5Var.b(R.drawable.msg_contact_add, kh6.M0(2131754370, null), new k20(wz5Var, M, b3), false);
                    wz5Var.k();
                } else {
                    wz5Var = L;
                }
                if (user == null) {
                    wz5Var.b(R.drawable.menu_invit_telegram, kh6.M0(2131748845, null), new um1(kw1Var2, str4, (byte) 6), false);
                    wz5Var.b(R.drawable.msg_calls_regular, kh6.M0(2131743107, null), new um1(kw1Var2, str4, (byte) 7), false);
                    wz5Var.b(R.drawable.msg_copy, kh6.M0(2131751718, null), new um1(kw1Var2, str4, (byte) 8), false);
                    wz5Var.k();
                    wz5Var.p(13, -1, kh6.M0(2131747499, null));
                } else {
                    final byte b4 = 0;
                    wz5Var.b(R.drawable.msg_discussion, kh6.M0(2131745265, null), new ap1(kw1Var2, user, b4), false);
                    if (!bkc.D(user)) {
                        wz5Var.b(R.drawable.msg_calls, kh6.M0(2131743106, null), new Runnable() { // from class: xo1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                kw1 kw1Var3 = kw1Var2;
                                switch (b5) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        ptc.m(user, false, userFull != null && userFull.video_calls_available, kw1Var3.getParentActivity(), userFull, kw1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        ptc.m(user, true, userFull2 != null && userFull2.video_calls_available, kw1Var3.getParentActivity(), userFull2, kw1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b5 = 1;
                        wz5Var.b(R.drawable.msg_videocall, kh6.M0(2131743196, null), new Runnable() { // from class: xo1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                kw1 kw1Var3 = kw1Var2;
                                switch (b52) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        ptc.m(user, false, userFull != null && userFull.video_calls_available, kw1Var3.getParentActivity(), userFull, kw1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        ptc.m(user, true, userFull2 != null && userFull2.video_calls_available, kw1Var3.getParentActivity(), userFull2, kw1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    wz5Var.b(R.drawable.msg_calls_regular, kh6.M0(2131743107, null), new um1(kw1Var2, str4, (byte) 4), false);
                    wz5Var.b(R.drawable.msg_copy, kh6.M0(2131751718, null), new um1(kw1Var2, str4, (byte) 5), false);
                    wz5Var.k();
                    wz5Var.n(user, kh6.M0(2131743131, null), new yo1(kw1Var2, j2aVar, user, b4));
                }
                j2aVar.e(wz5Var);
                if (characterStyle instanceof ygc) {
                    String url = ((ygc) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, dv7.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    j2aVar.f(vd2Var, characterStyle, spannableString, false);
                } else {
                    j2aVar.f(vd2Var, characterStyle, null, false);
                }
                kw1Var2.showDialog(j2aVar);
                break;
            case 4:
                kw1 kw1Var3 = (kw1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                la7 la7Var = (la7) obj3;
                Long l = (Long) obj;
                int i2 = kw1Var3.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    kw1Var = kw1Var3;
                    dk.I(kw1Var3.getParentActivity(), kw1Var3.l6, new lu((Object) kw1Var, (Object) tL_document, obj7, str5, (byte) 3), kw1Var.Da);
                } else {
                    kw1Var = kw1Var3;
                    kw1Var.getSendMessagesHelper().t0(tL_document, str5, kw1Var.l6, kw1Var.F5, kw1Var.m4, null, kw1Var.D5, la7Var, true, 0, 0, false, obj7, kw1Var.X6(), l.longValue(), kw1Var.j7(), kw1Var.y5);
                }
                kw1Var.D7(false);
                kw1Var.a0.j(tL_document);
                kw1Var.a0.setFieldText("");
                break;
            case 5:
                bm3 bm3Var = (bm3) obj6;
                Long l2 = (Long) obj4;
                ((de) obj5).dismiss();
                bm3Var.getMessagesController().c3(l2, null, 32);
                vl3 vl3Var = bm3Var.E2;
                bm3Var.removeSelfFromStack();
                ((rj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (vl3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ll7.a(-l2.longValue(), 0L));
                    vl3Var.r(bm3Var, arrayList, null, false, bm3Var.L2, bm3Var.M2, bm3Var.N2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                a44 a44Var = ((z34) obj6).a;
                String str6 = a44Var.w;
                ArrayList arrayList5 = a44Var.r;
                ArrayList arrayList6 = a44Var.h;
                ArrayList arrayList7 = a44Var.s;
                a54 a54Var = a44Var.G;
                n34 n34Var = a54Var.Q;
                if (((String) obj4).equals(str6)) {
                    a54Var.W.d(false);
                    a44Var.E = true;
                    mf9 adapter = n34Var.getAdapter();
                    a44 a44Var2 = a54Var.T;
                    if (adapter != a44Var2) {
                        n34Var.setAdapter(a44Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(a44Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        t34 t34Var = (t34) obj8;
                        if (longSparseIntArray.indexOfKey(t34Var.c.id) < 0) {
                            longSparseIntArray.append(t34Var.c.id, 1);
                            arrayList7.add(t34Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        t34 t34Var2 = (t34) obj9;
                        if (longSparseIntArray.indexOfKey(t34Var2.c.id) < 0) {
                            longSparseIntArray.append(t34Var2.c.id, 1);
                            arrayList7.add(t34Var2);
                        }
                    }
                    a44Var.f();
                    break;
                }
                break;
            case 7:
                uq7 uq7Var = (uq7) obj4;
                iwb iwbVar = (iwb) obj2;
                np1 np1Var = (np1) obj3;
                String str7 = (String) obj;
                ((za5) obj6).d = false;
                ((l61) obj5).setLoading(false);
                if (str7 != null) {
                    m41.d0(str7, uq7Var.E, iwbVar);
                }
                np1Var.run();
                break;
            case 8:
                h3b h3bVar = (h3b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                h61[] h61VarArr = (h61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new qza(h3bVar.getContext(), h3bVar.H0, h3bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    h3bVar.q2(h61VarArr[0], kh6.a0(null, null, 2131749997, fc.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                e1c e1cVar = (e1c) obj4;
                z6d z6dVar = (z6d) obj2;
                glc glcVar = (glc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                e1c.a((d1c) obj6);
                if (!((boolean[]) obj5)[0]) {
                    d1c d = e1c.d(e1cVar, "parseJSON");
                    try {
                        z6dVar.c = z6dVar.i(z6dVar.a, jSONObject);
                    } catch (Exception e2) {
                        e1c.c(e1cVar, "error: " + e2);
                        mf4.g(e2, true);
                    }
                    e1c.a(d);
                    glcVar.a(z6dVar);
                    TLRPC.TL_webPage tL_webPage = z6dVar.c;
                    if (tL_webPage != null) {
                        z6d.e.put(tL_webPage, z6dVar);
                    }
                    e1c.b(e1cVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qv0(z34 z34Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = z34Var;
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
