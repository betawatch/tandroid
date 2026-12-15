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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements cnc {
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

    /* JADX WARN: Code restructure failed: missing block: B:75:0x02ad, code lost:
    
        if (r10.getContactsController().g0.containsKey(java.lang.Long.valueOf(r0.id)) == false) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // cnc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        CharacterStyle characterStyle;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        byte b2 = 1;
        Object obj2 = this.d;
        int i = 0;
        Object[] objArr = 0;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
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
                bm.f3(new cg7((zw0) obj6, (File) obj, (de) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                bm.f3(new cg7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final gw1 gw1Var = (gw1) obj6;
                yd2 yd2Var = (yd2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle2 = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull Y1 = user != null ? gw1Var.getMessagesController().Y1(user.id) : null;
                v06 L = v06.L(gw1Var, yd2Var);
                m3a m3aVar = new m3a(gw1Var.getParentActivity(), gw1Var.Ga);
                L.p = new ln1(m3aVar, b2);
                rd rdVar = new rd(gw1Var, user, str4, (byte) 9);
                v06 M = L.M();
                M.b(R.drawable.ic_ab_back, ki6.M0(2131753742, null), new uo1(L, objArr == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, ki6.M0(2131751676, null), new xw0(gw1Var, L, str4), false);
                M.b(R.drawable.menu_contact_existing, ki6.M0(2131754368, null), new ct0(rdVar, (byte) 29), false);
                byte b3 = 4;
                if (tL_contact == null) {
                    if (user != null) {
                        characterStyle = characterStyle2;
                        break;
                    } else {
                        characterStyle = characterStyle2;
                    }
                    L.b(R.drawable.msg_contact_add, ki6.M0(2131754370, null), new j20(L, M, b3), false);
                    L.k();
                } else {
                    characterStyle = characterStyle2;
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, ki6.M0(2131748828, null), new qm1(gw1Var, str4, (byte) 6), false);
                    L.b(R.drawable.msg_calls_regular, ki6.M0(2131743077, null), new qm1(gw1Var, str4, (byte) 7), false);
                    L.b(R.drawable.msg_copy, ki6.M0(2131751719, null), new qm1(gw1Var, str4, (byte) 8), false);
                    L.k();
                    L.p(13, -1, ki6.M0(2131747475, null));
                } else {
                    final byte b4 = 0;
                    L.b(R.drawable.msg_discussion, ki6.M0(2131745235, null), new vo1(gw1Var, user, b4), false);
                    if (!wlc.D(user)) {
                        L.b(R.drawable.msg_calls, ki6.M0(2131743076, null), new Runnable() { // from class: to1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                gw1 gw1Var2 = gw1Var;
                                switch (b5) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        lvc.m(user, false, userFull != null && userFull.video_calls_available, gw1Var2.getParentActivity(), userFull, gw1Var2.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        lvc.m(user, true, userFull2 != null && userFull2.video_calls_available, gw1Var2.getParentActivity(), userFull2, gw1Var2.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b5 = 1;
                        L.b(R.drawable.msg_videocall, ki6.M0(2131743166, null), new Runnable() { // from class: to1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                gw1 gw1Var2 = gw1Var;
                                switch (b52) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        lvc.m(user, false, userFull != null && userFull.video_calls_available, gw1Var2.getParentActivity(), userFull, gw1Var2.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        lvc.m(user, true, userFull2 != null && userFull2.video_calls_available, gw1Var2.getParentActivity(), userFull2, gw1Var2.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, ki6.M0(2131743077, null), new qm1(gw1Var, str4, b3), false);
                    L.b(R.drawable.msg_copy, ki6.M0(2131751719, null), new qm1(gw1Var, str4, (byte) 5), false);
                    L.k();
                    L.n(user, ki6.M0(2131743101, null), new xw0(gw1Var, m3aVar, user, (byte) 27));
                }
                m3aVar.e(L);
                CharacterStyle characterStyle3 = characterStyle;
                if (characterStyle3 instanceof qic) {
                    String url = ((qic) characterStyle3).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, uv7.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle3, 0, spannableString.length(), 33);
                    m3aVar.f(yd2Var, characterStyle3, spannableString, false);
                } else {
                    m3aVar.f(yd2Var, characterStyle3, null, false);
                }
                gw1Var.showDialog(m3aVar);
                break;
            case 4:
                gw1 gw1Var2 = (gw1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                za7 za7Var = (za7) obj3;
                Long l = (Long) obj;
                int i2 = gw1Var2.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    dk.I(gw1Var2.getParentActivity(), gw1Var2.l6, new mu((Object) gw1Var2, (Object) tL_document2, obj7, str5, (byte) 3), gw1Var2.Ga);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    gw1Var2.getSendMessagesHelper().t0(tL_document, str5, gw1Var2.l6, gw1Var2.F5, gw1Var2.m4, null, gw1Var2.D5, za7Var, true, 0, 0, false, obj7, gw1Var2.W6(), l.longValue(), gw1Var2.i7(), gw1Var2.y5);
                }
                gw1Var2.A7(false);
                gw1Var2.a0.j(tL_document);
                gw1Var2.a0.setFieldText("");
                break;
            case 5:
                om3 om3Var = (om3) obj6;
                Long l2 = (Long) obj4;
                ((de) obj5).dismiss();
                om3Var.getMessagesController().c3(l2, null, 32);
                im3 im3Var = om3Var.E2;
                om3Var.removeSelfFromStack();
                ((sj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (im3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bm7.a(-l2.longValue(), 0L));
                    im3Var.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                p44 p44Var = ((o44) obj6).a;
                String str6 = p44Var.w;
                ArrayList arrayList5 = p44Var.r;
                ArrayList arrayList6 = p44Var.h;
                ArrayList arrayList7 = p44Var.s;
                p54 p54Var = p44Var.G;
                c44 c44Var = p54Var.Q;
                if (((String) obj4).equals(str6)) {
                    p54Var.W.d(false);
                    p44Var.E = true;
                    lg9 adapter = c44Var.getAdapter();
                    p44 p44Var2 = p54Var.T;
                    if (adapter != p44Var2) {
                        c44Var.setAdapter(p44Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(p44Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        i44 i44Var = (i44) obj8;
                        if (longSparseIntArray.indexOfKey(i44Var.c.id) < 0) {
                            longSparseIntArray.append(i44Var.c.id, 1);
                            arrayList7.add(i44Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        i44 i44Var2 = (i44) obj9;
                        if (longSparseIntArray.indexOfKey(i44Var2.c.id) < 0) {
                            longSparseIntArray.append(i44Var2.c.id, 1);
                            arrayList7.add(i44Var2);
                        }
                    }
                    p44Var.f();
                    break;
                }
                break;
            case 7:
                jr7 jr7Var = (jr7) obj4;
                cyb cybVar = (cyb) obj2;
                kb5 kb5Var = (kb5) obj3;
                String str7 = (String) obj;
                ((wb5) obj6).d = false;
                ((o61) obj5).setLoading(false);
                if (str7 != null) {
                    m41.d0(str7, jr7Var.E, cybVar);
                }
                kb5Var.run();
                break;
            case 8:
                v4b v4bVar = (v4b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                k61[] k61VarArr = (k61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new a1b(v4bVar.getContext(), v4bVar.H0, v4bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    v4bVar.r2(k61VarArr[0], ki6.a0(null, null, 2131749994, fc.K0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                c3c c3cVar = (c3c) obj4;
                y8d y8dVar = (y8d) obj2;
                cnc cncVar = (cnc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                c3c.a((b3c) obj6);
                if (!((boolean[]) obj5)[0]) {
                    b3c d = c3c.d(c3cVar, "parseJSON");
                    try {
                        y8dVar.c = y8dVar.i(y8dVar.a, jSONObject);
                    } catch (Exception e2) {
                        c3c.c(c3cVar, "error: " + e2);
                        cg4.g(e2, true);
                    }
                    c3c.a(d);
                    cncVar.a(y8dVar);
                    TLRPC.TL_webPage tL_webPage = y8dVar.c;
                    if (tL_webPage != null) {
                        y8d.e.put(tL_webPage, y8dVar);
                    }
                    c3c.b(c3cVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qv0(o44 o44Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = o44Var;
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
