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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lv0(uw0 uw0Var, sw0 sw0Var, String str, su0 su0Var, String str2) {
        this.a = (byte) 0;
        this.b = uw0Var;
        this.e = sw0Var;
        this.c = str;
        this.f = su0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mkc
    public final void a(Object obj) {
        gw1 gw1Var;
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
                uw0 uw0Var = (uw0) obj6;
                sw0 sw0Var = (sw0) obj5;
                String str = (String) obj4;
                su0 su0Var = (su0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    uw0Var.u(sw0Var, "secure_storage_failed", uw0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        su0Var.j(str3);
                        uw0Var.u(sw0Var, "secure_storage_key_restored", uw0.y("req_id", str, "value", (String) su0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        uw0Var.u(sw0Var, "secure_storage_failed", uw0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                ul.e3(new ge7((uw0) obj6, (File) obj, (wd) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                ul.e3(new ge7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final gw1 gw1Var2 = (gw1) obj6;
                qd2 qd2Var = (qd2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull Y1 = user != null ? gw1Var2.getMessagesController().Y1(user.id) : null;
                sy5 L = sy5.L(gw1Var2, qd2Var);
                o1a o1aVar = new o1a(gw1Var2.getParentActivity(), gw1Var2.Da);
                L.p = new kn1(o1aVar, b2);
                yt ytVar = new yt(gw1Var2, user, str4, (byte) 8);
                sy5 M = L.M();
                M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(L, objArr4 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, fg6.M0(2131751675, null), new to1(gw1Var2, L, str4, (byte) 1), false);
                M.b(R.drawable.menu_contact_existing, fg6.M0(2131754368, null), new ys0(ytVar, (byte) 29), false);
                byte b3 = 4;
                if (tL_contact == null && (user == null || !gw1Var2.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(R.drawable.msg_contact_add, fg6.M0(2131754370, null), new f20(L, M, b3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, fg6.M0(2131748854, null), new pm1(gw1Var2, str4, (byte) 6), false);
                    L.b(R.drawable.msg_calls_regular, fg6.M0(2131743116, null), new pm1(gw1Var2, str4, (byte) 7), false);
                    L.b(R.drawable.msg_copy, fg6.M0(2131751718, null), new pm1(gw1Var2, str4, (byte) 8), false);
                    L.k();
                    L.p(13, -1, fg6.M0(2131747508, null));
                } else {
                    L.b(R.drawable.msg_discussion, fg6.M0(2131745274, null), new vo1(gw1Var2, user, objArr3 == true ? 1 : 0), false);
                    if (!ijc.D(user)) {
                        String M0 = fg6.M0(2131743115, null);
                        final Object[] objArr5 = objArr2 == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: so1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr5;
                                gw1 gw1Var3 = gw1Var2;
                                switch (b4) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        xsc.m(user, false, userFull != null && userFull.video_calls_available, gw1Var3.getParentActivity(), userFull, gw1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        xsc.m(user, true, userFull2 != null && userFull2.video_calls_available, gw1Var3.getParentActivity(), userFull2, gw1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b4 = 1;
                        L.b(R.drawable.msg_videocall, fg6.M0(2131743205, null), new Runnable() { // from class: so1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                gw1 gw1Var3 = gw1Var2;
                                switch (b42) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        xsc.m(user, false, userFull != null && userFull.video_calls_available, gw1Var3.getParentActivity(), userFull, gw1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        xsc.m(user, true, userFull2 != null && userFull2.video_calls_available, gw1Var3.getParentActivity(), userFull2, gw1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, fg6.M0(2131743116, null), new pm1(gw1Var2, str4, (byte) 4), false);
                    L.b(R.drawable.msg_copy, fg6.M0(2131751718, null), new pm1(gw1Var2, str4, (byte) 5), false);
                    L.k();
                    L.n(user, fg6.M0(2131743140, null), new to1(gw1Var2, o1aVar, user, objArr == true ? 1 : 0));
                }
                o1aVar.e(L);
                if (characterStyle instanceof egc) {
                    String url = ((egc) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, yt7.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    o1aVar.f(qd2Var, characterStyle, spannableString, false);
                } else {
                    o1aVar.f(qd2Var, characterStyle, null, false);
                }
                gw1Var2.showDialog(o1aVar);
                break;
            case 4:
                gw1 gw1Var3 = (gw1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                g97 g97Var = (g97) obj3;
                Long l = (Long) obj;
                int i2 = gw1Var3.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    gw1Var = gw1Var3;
                    xj.I(gw1Var3.getParentActivity(), gw1Var3.l6, new gu((Object) gw1Var, (Object) tL_document, obj7, str5, (byte) 3), gw1Var.Da);
                } else {
                    gw1Var = gw1Var3;
                    gw1Var.getSendMessagesHelper().t0(tL_document, str5, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, gw1Var.D5, g97Var, true, 0, 0, false, obj7, gw1Var.X6(), l.longValue(), gw1Var.j7(), gw1Var.y5);
                }
                gw1Var.D7(false);
                gw1Var.a0.j(tL_document);
                gw1Var.a0.setFieldText("");
                break;
            case 5:
                xl3 xl3Var = (xl3) obj6;
                Long l2 = (Long) obj4;
                ((wd) obj5).dismiss();
                xl3Var.getMessagesController().c3(l2, null, 32);
                rl3 rl3Var = xl3Var.E2;
                xl3Var.removeSelfFromStack();
                ((nj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (rl3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(fk7.a(-l2.longValue(), 0L));
                    rl3Var.s(xl3Var, arrayList, null, false, xl3Var.L2, xl3Var.M2, xl3Var.N2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                w34 w34Var = ((v34) obj6).a;
                String str6 = w34Var.w;
                ArrayList arrayList5 = w34Var.r;
                ArrayList arrayList6 = w34Var.h;
                ArrayList arrayList7 = w34Var.s;
                w44 w44Var = w34Var.G;
                j34 j34Var = w44Var.Q;
                if (((String) obj4).equals(str6)) {
                    w44Var.W.d(false);
                    w34Var.E = true;
                    ie9 adapter = j34Var.getAdapter();
                    w34 w34Var2 = w44Var.T;
                    if (adapter != w34Var2) {
                        j34Var.setAdapter(w34Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(w34Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        p34 p34Var = (p34) obj8;
                        if (longSparseIntArray.indexOfKey(p34Var.c.id) < 0) {
                            longSparseIntArray.append(p34Var.c.id, 1);
                            arrayList7.add(p34Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        p34 p34Var2 = (p34) obj9;
                        if (longSparseIntArray.indexOfKey(p34Var2.c.id) < 0) {
                            longSparseIntArray.append(p34Var2.c.id, 1);
                            arrayList7.add(p34Var2);
                        }
                    }
                    w34Var.f();
                    break;
                }
                break;
            case 7:
                mp7 mp7Var = (mp7) obj4;
                nvb nvbVar = (nvb) obj2;
                jp1 jp1Var = (jp1) obj3;
                String str7 = (String) obj;
                ((u95) obj6).d = false;
                ((g61) obj5).setLoading(false);
                if (str7 != null) {
                    h41.d0(str7, mp7Var.E, nvbVar);
                }
                jp1Var.run();
                break;
            case 8:
                m2b m2bVar = (m2b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                c61[] c61VarArr = (c61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new vya(m2bVar.getContext(), m2bVar.H0, m2bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    m2bVar.p2(c61VarArr[0], fg6.a0(null, null, 2131749997, ec.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                k0c k0cVar = (k0c) obj4;
                f6d f6dVar = (f6d) obj2;
                mkc mkcVar = (mkc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                k0c.a((j0c) obj6);
                if (!((boolean[]) obj5)[0]) {
                    j0c d = k0c.d(k0cVar, "parseJSON");
                    try {
                        f6dVar.c = f6dVar.i(f6dVar.a, jSONObject);
                    } catch (Exception e2) {
                        k0c.c(k0cVar, "error: " + e2);
                        if4.g(e2, true);
                    }
                    k0c.a(d);
                    mkcVar.a(f6dVar);
                    TLRPC.TL_webPage tL_webPage = f6dVar.c;
                    if (tL_webPage != null) {
                        f6d.e.put(tL_webPage, f6dVar);
                    }
                    k0c.b(k0cVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lv0(v34 v34Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = v34Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ lv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
