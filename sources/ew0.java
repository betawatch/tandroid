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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ew0(nx0 nx0Var, kx0 kx0Var, String str, lv0 lv0Var, String str2) {
        this.a = (byte) 0;
        this.b = nx0Var;
        this.e = kx0Var;
        this.c = str;
        this.f = lv0Var;
        this.d = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x02ac, code lost:
    
        if (r10.getContactsController().j0.containsKey(java.lang.Long.valueOf(r0.id)) == false) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yvc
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
                nx0 nx0Var = (nx0) obj6;
                kx0 kx0Var = (kx0) obj5;
                String str = (String) obj4;
                lv0 lv0Var = (lv0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    nx0Var.u(kx0Var, "secure_storage_failed", nx0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        lv0Var.j(str3);
                        nx0Var.u(kx0Var, "secure_storage_key_restored", nx0.y("req_id", str, "value", (String) lv0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        nx0Var.u(kx0Var, "secure_storage_failed", nx0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                cm.f3(new rl7((nx0) obj6, (File) obj, (ee) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                cm.f3(new rl7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final zw1 zw1Var = (zw1) obj6;
                bf2 bf2Var = (bf2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle2 = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull Y1 = user != null ? zw1Var.getMessagesController().Y1(user.id) : null;
                y56 L = y56.L(zw1Var, bf2Var);
                cba cbaVar = new cba(zw1Var.getParentActivity(), zw1Var.Ka);
                L.p = new go1(cbaVar, b2);
                sd sdVar = new sd(zw1Var, user, str4, (byte) 9);
                y56 M = L.M();
                M.b(R.drawable.ic_ab_back, on6.M0(2131753742, null), new aq1(L, objArr == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, on6.M0(2131751676, null), new lx0(zw1Var, L, str4), false);
                M.b(R.drawable.menu_contact_existing, on6.M0(2131754368, null), new rt0(sdVar, (byte) 28), false);
                byte b3 = 4;
                if (tL_contact == null) {
                    if (user != null) {
                        characterStyle = characterStyle2;
                        break;
                    } else {
                        characterStyle = characterStyle2;
                    }
                    L.b(R.drawable.msg_contact_add, on6.M0(2131754370, null), new t20(L, M, b3), false);
                    L.k();
                } else {
                    characterStyle = characterStyle2;
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, on6.M0(2131748792, null), new ln1(zw1Var, str4, (byte) 8), false);
                    L.b(R.drawable.msg_calls_regular, on6.M0(2131743041, null), new ln1(zw1Var, str4, (byte) 9), false);
                    L.b(R.drawable.msg_copy, on6.M0(2131751719, null), new ln1(zw1Var, str4, (byte) 10), false);
                    L.k();
                    L.p(13, -1, on6.M0(2131747439, null));
                } else {
                    final byte b4 = 0;
                    L.b(R.drawable.msg_discussion, on6.M0(2131745199, null), new bq1(zw1Var, user, b4), false);
                    if (!muc.D(user)) {
                        L.b(R.drawable.msg_calls, on6.M0(2131743040, null), new Runnable() { // from class: zp1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                zw1 zw1Var2 = zw1Var;
                                switch (b5) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        u5d.m(user, false, userFull != null && userFull.video_calls_available, zw1Var2.getParentActivity(), userFull, zw1Var2.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        u5d.m(user, true, userFull2 != null && userFull2.video_calls_available, zw1Var2.getParentActivity(), userFull2, zw1Var2.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b5 = 1;
                        L.b(R.drawable.msg_videocall, on6.M0(2131743130, null), new Runnable() { // from class: zp1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                zw1 zw1Var2 = zw1Var;
                                switch (b52) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        u5d.m(user, false, userFull != null && userFull.video_calls_available, zw1Var2.getParentActivity(), userFull, zw1Var2.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        u5d.m(user, true, userFull2 != null && userFull2.video_calls_available, zw1Var2.getParentActivity(), userFull2, zw1Var2.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, on6.M0(2131743041, null), new ln1(zw1Var, str4, (byte) 6), false);
                    L.b(R.drawable.msg_copy, on6.M0(2131751719, null), new ln1(zw1Var, str4, (byte) 7), false);
                    L.k();
                    L.n(user, on6.M0(2131743065, null), new lx0(zw1Var, cbaVar, user, (byte) 28));
                }
                cbaVar.e(L);
                if (characterStyle instanceof frc) {
                    String url = ((frc) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, v18.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    cbaVar.f(bf2Var, characterStyle, spannableString, false);
                } else {
                    cbaVar.f(bf2Var, characterStyle, null, false);
                }
                zw1Var.showDialog(cbaVar);
                break;
            case 4:
                zw1 zw1Var2 = (zw1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                qg7 qg7Var = (qg7) obj3;
                Long l = (Long) obj;
                int i2 = zw1Var2.j4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    ek.I(zw1Var2.getParentActivity(), zw1Var2.o6, new ou((Object) zw1Var2, (Object) tL_document2, obj7, str5, (byte) 3), zw1Var2.Ka);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    zw1Var2.getSendMessagesHelper().t0(tL_document, str5, zw1Var2.o6, zw1Var2.I5, zw1Var2.p4, null, zw1Var2.G5, qg7Var, true, 0, 0, false, obj7, zw1Var2.d7(), l.longValue(), zw1Var2.p7(), zw1Var2.B5);
                }
                zw1Var2.H7(false);
                zw1Var2.d0.k(tL_document);
                zw1Var2.d0.setFieldText("");
                break;
            case 5:
                bp3 bp3Var = (bp3) obj6;
                Long l2 = (Long) obj4;
                ((ee) obj5).dismiss();
                bp3Var.getMessagesController().c3(l2, null, 32);
                vo3 vo3Var = bp3Var.H2;
                bp3Var.removeSelfFromStack();
                ((mk1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (vo3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(rr7.a(-l2.longValue(), 0L));
                    vo3Var.t(bp3Var, arrayList, null, false, bp3Var.O2, bp3Var.P2, bp3Var.Q2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                i74 i74Var = ((h74) obj6).a;
                String str6 = i74Var.w;
                ArrayList arrayList5 = i74Var.r;
                ArrayList arrayList6 = i74Var.h;
                ArrayList arrayList7 = i74Var.s;
                i84 i84Var = i74Var.J;
                v64 v64Var = i84Var.T;
                if (((String) obj4).equals(str6)) {
                    i84Var.c0.d(false);
                    i74Var.H = true;
                    gn9 adapter = v64Var.getAdapter();
                    i74 i74Var2 = i84Var.W;
                    if (adapter != i74Var2) {
                        v64Var.setAdapter(i74Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(i74Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        b74 b74Var = (b74) obj8;
                        if (longSparseIntArray.indexOfKey(b74Var.c.id) < 0) {
                            longSparseIntArray.append(b74Var.c.id, 1);
                            arrayList7.add(b74Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        b74 b74Var2 = (b74) obj9;
                        if (longSparseIntArray.indexOfKey(b74Var2.c.id) < 0) {
                            longSparseIntArray.append(b74Var2.c.id, 1);
                            arrayList7.add(b74Var2);
                        }
                    }
                    i74Var.f();
                    break;
                }
                break;
            case 7:
                mx7 mx7Var = (mx7) obj4;
                f6c f6cVar = (f6c) obj2;
                yf5 yf5Var = (yf5) obj3;
                String str7 = (String) obj;
                ((lg5) obj6).d = false;
                ((f71) obj5).setLoading(false);
                if (str7 != null) {
                    d51.d0(str7, mx7Var.H, f6cVar);
                }
                yf5Var.run();
                break;
            case 8:
                pcb pcbVar = (pcb) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                b71[] b71VarArr = (b71[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new t8b(pcbVar.getContext(), pcbVar.K0, pcbVar.a, starGift.title, arrayList8, false).show();
                } else {
                    pcbVar.t2(b71VarArr[0], on6.a0(null, null, 2131749970, fc.R0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                lbc lbcVar = (lbc) obj4;
                fjd fjdVar = (fjd) obj2;
                yvc yvcVar = (yvc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                lbc.a((kbc) obj6);
                if (!((boolean[]) obj5)[0]) {
                    kbc d = lbc.d(lbcVar, "parseJSON");
                    try {
                        fjdVar.c = fjdVar.i(fjdVar.a, jSONObject);
                    } catch (Exception e2) {
                        lbc.c(lbcVar, "error: " + e2);
                        pj4.g(e2, true);
                    }
                    lbc.a(d);
                    yvcVar.a(fjdVar);
                    TLRPC.TL_webPage tL_webPage = fjdVar.c;
                    if (tL_webPage != null) {
                        fjd.e.put(tL_webPage, fjdVar);
                    }
                    lbc.b(lbcVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ew0(h74 h74Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = h74Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ ew0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
