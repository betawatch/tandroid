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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cx0(ly0 ly0Var, iy0 iy0Var, String str, jw0 jw0Var, String str2) {
        this.a = (byte) 0;
        this.b = ly0Var;
        this.e = iy0Var;
        this.c = str;
        this.f = jw0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cxc
    public final void a(Object obj) {
        wx1 wx1Var;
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
                ly0 ly0Var = (ly0) obj6;
                iy0 iy0Var = (iy0) obj5;
                String str = (String) obj4;
                jw0 jw0Var = (jw0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    ly0Var.u(iy0Var, "secure_storage_failed", ly0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        jw0Var.j(str3);
                        ly0Var.u(iy0Var, "secure_storage_key_restored", ly0.y("req_id", str, "value", (String) jw0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        ly0Var.u(iy0Var, "secure_storage_failed", ly0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                cn.g3(new ol7((ly0) obj6, (File) obj, (ef) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                cn.g3(new ol7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final wx1 wx1Var2 = (wx1) obj6;
                dg2 dg2Var = (dg2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull c2 = user != null ? wx1Var2.getMessagesController().c2(user.id) : null;
                d76 L = d76.L(wx1Var2, dg2Var);
                qba qbaVar = new qba(wx1Var2.getParentActivity(), wx1Var2.Ma);
                L.p = new dp1(qbaVar, b2);
                se seVar = new se(wx1Var2, user, str4, (byte) 9);
                d76 M = L.M();
                M.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new wq1(L, objArr4 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, uo6.M0(2131751640, null), new jy0(wx1Var2, L, str4), false);
                M.b(R.drawable.menu_contact_existing, uo6.M0(2131754368, null), new xq1(seVar, objArr3 == true ? 1 : 0), false);
                byte b3 = 4;
                if (tL_contact == null && (user == null || !wx1Var2.getContactsController().j0.containsKey(Long.valueOf(user.id)))) {
                    L.b(R.drawable.msg_contact_add, uo6.M0(2131754370, null), new u30(L, M, b3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, uo6.M0(2131748749, null), new ho1(wx1Var2, str4, (byte) 8), false);
                    L.b(R.drawable.msg_calls_regular, uo6.M0(2131742968, null), new ho1(wx1Var2, str4, (byte) 9), false);
                    L.b(R.drawable.msg_copy, uo6.M0(2131751683, null), new ho1(wx1Var2, str4, (byte) 10), false);
                    L.k();
                    L.p(13, -1, uo6.M0(2131747398, null));
                } else {
                    L.b(R.drawable.msg_discussion, uo6.M0(2131745157, null), new yq1(wx1Var2, user, objArr2 == true ? 1 : 0), false);
                    if (!lvc.D(user)) {
                        String M0 = uo6.M0(2131742967, null);
                        final Object[] objArr5 = objArr == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: vq1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr5;
                                wx1 wx1Var3 = wx1Var2;
                                switch (b4) {
                                    case 0:
                                        TLRPC.UserFull userFull = c2;
                                        t6d.m(user, false, userFull != null && userFull.video_calls_available, wx1Var3.getParentActivity(), userFull, wx1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = c2;
                                        t6d.m(user, true, userFull2 != null && userFull2.video_calls_available, wx1Var3.getParentActivity(), userFull2, wx1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b4 = 1;
                        L.b(R.drawable.msg_videocall, uo6.M0(2131743057, null), new Runnable() { // from class: vq1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                wx1 wx1Var3 = wx1Var2;
                                switch (b42) {
                                    case 0:
                                        TLRPC.UserFull userFull = c2;
                                        t6d.m(user, false, userFull != null && userFull.video_calls_available, wx1Var3.getParentActivity(), userFull, wx1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = c2;
                                        t6d.m(user, true, userFull2 != null && userFull2.video_calls_available, wx1Var3.getParentActivity(), userFull2, wx1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, uo6.M0(2131742968, null), new ho1(wx1Var2, str4, (byte) 6), false);
                    L.b(R.drawable.msg_copy, uo6.M0(2131751683, null), new ho1(wx1Var2, str4, (byte) 7), false);
                    L.k();
                    L.n(user, uo6.M0(2131742992, null), new jy0(wx1Var2, qbaVar, user, (byte) 28));
                }
                qbaVar.e(L);
                if (characterStyle instanceof esc) {
                    String url = ((esc) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, v28.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    qbaVar.f(dg2Var, characterStyle, spannableString, false);
                } else {
                    qbaVar.f(dg2Var, characterStyle, null, false);
                }
                wx1Var2.showDialog(qbaVar);
                break;
            case 4:
                wx1 wx1Var3 = (wx1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                mh7 mh7Var = (mh7) obj3;
                Long l = (Long) obj;
                int i2 = wx1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    wx1Var = wx1Var3;
                    el.I(wx1Var3.getParentActivity(), wx1Var3.p6, new ov((Object) wx1Var, (Object) tL_document, obj7, str5, (byte) 3), wx1Var.Ma);
                } else {
                    wx1Var = wx1Var3;
                    wx1Var.getSendMessagesHelper().t0(tL_document, str5, wx1Var.p6, wx1Var.J5, wx1Var.q4, null, wx1Var.H5, mh7Var, true, 0, 0, false, obj7, wx1Var.e7(), l.longValue(), wx1Var.q7(), wx1Var.C5);
                }
                wx1Var.J7(false);
                wx1Var.e0.k(tL_document);
                wx1Var.e0.setFieldText("");
                break;
            case 5:
                eq3 eq3Var = (eq3) obj6;
                Long l2 = (Long) obj4;
                ((ef) obj5).dismiss();
                eq3Var.getMessagesController().g3(l2, null, 32);
                yp3 yp3Var = eq3Var.H2;
                eq3Var.removeSelfFromStack();
                ((jl1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (yp3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ps7.a(-l2.longValue(), 0L));
                    yp3Var.t(eq3Var, arrayList, null, false, eq3Var.O2, eq3Var.P2, eq3Var.Q2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                n84 n84Var = ((m84) obj6).a;
                String str6 = n84Var.w;
                ArrayList arrayList5 = n84Var.r;
                ArrayList arrayList6 = n84Var.h;
                ArrayList arrayList7 = n84Var.s;
                n94 n94Var = n84Var.J;
                a84 a84Var = n94Var.T;
                if (((String) obj4).equals(str6)) {
                    n94Var.c0.d(false);
                    n84Var.H = true;
                    zn9 adapter = a84Var.getAdapter();
                    n84 n84Var2 = n94Var.W;
                    if (adapter != n84Var2) {
                        a84Var.setAdapter(n84Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(n84Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        g84 g84Var = (g84) obj8;
                        if (longSparseIntArray.indexOfKey(g84Var.c.id) < 0) {
                            longSparseIntArray.append(g84Var.c.id, 1);
                            arrayList7.add(g84Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        g84 g84Var2 = (g84) obj9;
                        if (longSparseIntArray.indexOfKey(g84Var2.c.id) < 0) {
                            longSparseIntArray.append(g84Var2.c.id, 1);
                            arrayList7.add(g84Var2);
                        }
                    }
                    n84Var.f();
                    break;
                }
                break;
            case 7:
                jy7 jy7Var = (jy7) obj4;
                z6c z6cVar = (z6c) obj2;
                br1 br1Var = (br1) obj3;
                String str7 = (String) obj;
                ((oh5) obj6).d = false;
                ((d81) obj5).setLoading(false);
                if (str7 != null) {
                    b61.d0(str7, jy7Var.H, z6cVar);
                }
                br1Var.run();
                break;
            case 8:
                ndb ndbVar = (ndb) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                z71[] z71VarArr = (z71[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new q9b(ndbVar.getContext(), ndbVar.K0, ndbVar.a, starGift.title, arrayList8, false).show();
                } else {
                    ndbVar.x2(z71VarArr[0], uo6.a0(null, null, 2131749923, fc.R0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                gcc gccVar = (gcc) obj4;
                jkd jkdVar = (jkd) obj2;
                cxc cxcVar = (cxc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                gcc.a((fcc) obj6);
                if (!((boolean[]) obj5)[0]) {
                    fcc d = gcc.d(gccVar, "parseJSON");
                    try {
                        jkdVar.c = jkdVar.i(jkdVar.a, jSONObject);
                    } catch (Exception e2) {
                        gcc.c(gccVar, "error: " + e2);
                        rk4.g(e2, true);
                    }
                    gcc.a(d);
                    cxcVar.a(jkdVar);
                    TLRPC.TL_webPage tL_webPage = jkdVar.c;
                    if (tL_webPage != null) {
                        jkd.e.put(tL_webPage, jkdVar);
                    }
                    gcc.b(gccVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cx0(m84 m84Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = m84Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ cx0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
