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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gv0(pw0 pw0Var, nw0 nw0Var, String str, nu0 nu0Var, String str2) {
        this.a = (byte) 0;
        this.b = pw0Var;
        this.e = nw0Var;
        this.c = str;
        this.f = nu0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qic
    public final void a(Object obj) {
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
                pw0 pw0Var = (pw0) obj6;
                nw0 nw0Var = (nw0) obj5;
                String str = (String) obj4;
                nu0 nu0Var = (nu0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    pw0Var.u(nw0Var, "secure_storage_failed", pw0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        nu0Var.j(str3);
                        pw0Var.u(nw0Var, "secure_storage_key_restored", pw0.y("req_id", str, "value", (String) nu0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        pw0Var.u(nw0Var, "secure_storage_failed", pw0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                pl.e3(new yc7((pw0) obj6, (File) obj, (qd) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                pl.e3(new yc7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                cw1 cw1Var = (cw1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str4 = (String) obj4;
                q87 q87Var = (q87) obj3;
                Long l = (Long) obj;
                int i2 = cw1Var.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    rj.I(cw1Var.getParentActivity(), cw1Var.l6, new bu((Object) cw1Var, (Object) tL_document, obj7, str4, (byte) 3), cw1Var.Da);
                } else {
                    cw1Var.getSendMessagesHelper().t0(tL_document, str4, cw1Var.l6, cw1Var.F5, cw1Var.m4, null, cw1Var.D5, q87Var, true, 0, 0, false, obj7, cw1Var.X6(), l.longValue(), cw1Var.j7(), cw1Var.y5);
                }
                cw1Var.D7(false);
                cw1Var.a0.j(tL_document);
                cw1Var.a0.setFieldText("");
                break;
            case 4:
                final cw1 cw1Var2 = (cw1) obj6;
                md2 md2Var = (md2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull Y1 = user != null ? cw1Var2.getMessagesController().Y1(user.id) : null;
                dy5 L = dy5.L(cw1Var2, md2Var);
                wz9 wz9Var = new wz9(cw1Var2.getParentActivity(), cw1Var2.Da);
                L.p = new fn1(wz9Var, b2);
                tt ttVar = new tt(cw1Var2, user, str5, (byte) 8);
                dy5 M = L.M();
                M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(L, objArr4 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, qf6.M0(2131751674, null), new ko1((Object) cw1Var2, (Object) L, (Object) str5, (byte) (objArr3 == true ? 1 : 0)), false);
                M.b(R.drawable.menu_contact_existing, qf6.M0(2131754368, null), new ts0(ttVar, (byte) 29), false);
                if (tL_contact == null && (user == null || !cw1Var2.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(R.drawable.msg_contact_add, qf6.M0(2131754370, null), new a20(L, M, (byte) 3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, qf6.M0(2131748853, null), new jm1(cw1Var2, str5, (byte) 6), false);
                    L.b(R.drawable.msg_calls_regular, qf6.M0(2131743157, null), new jm1(cw1Var2, str5, (byte) 7), false);
                    L.b(R.drawable.msg_copy, qf6.M0(2131751717, null), new jm1(cw1Var2, str5, (byte) 8), false);
                    L.k();
                    L.p(13, -1, qf6.M0(2131747547, null));
                } else {
                    L.b(R.drawable.msg_discussion, qf6.M0(2131745313, null), new lo1(cw1Var2, user, objArr2 == true ? 1 : 0), false);
                    if (!mhc.D(user)) {
                        String M0 = qf6.M0(2131743156, null);
                        final Object[] objArr5 = objArr == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: io1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr5;
                                cw1 cw1Var3 = cw1Var2;
                                switch (b3) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        brc.m(user, false, userFull != null && userFull.video_calls_available, cw1Var3.getParentActivity(), userFull, cw1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        brc.m(user, true, userFull2 != null && userFull2.video_calls_available, cw1Var3.getParentActivity(), userFull2, cw1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b3 = 1;
                        L.b(R.drawable.msg_videocall, qf6.M0(2131743246, null), new Runnable() { // from class: io1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                cw1 cw1Var3 = cw1Var2;
                                switch (b32) {
                                    case 0:
                                        TLRPC.UserFull userFull = Y1;
                                        brc.m(user, false, userFull != null && userFull.video_calls_available, cw1Var3.getParentActivity(), userFull, cw1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = Y1;
                                        brc.m(user, true, userFull2 != null && userFull2.video_calls_available, cw1Var3.getParentActivity(), userFull2, cw1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, qf6.M0(2131743157, null), new jm1(cw1Var2, str5, (byte) 4), false);
                    L.b(R.drawable.msg_copy, qf6.M0(2131751717, null), new jm1(cw1Var2, str5, (byte) 5), false);
                    L.k();
                    L.n(user, qf6.M0(2131743181, null), new sv0(cw1Var2, wz9Var, user, (byte) 29));
                }
                wz9Var.e(L);
                if (characterStyle instanceof iec) {
                    String url = ((iec) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, es7.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    wz9Var.f(md2Var, characterStyle, spannableString, false);
                } else {
                    wz9Var.f(md2Var, characterStyle, null, false);
                }
                cw1Var2.showDialog(wz9Var);
                break;
            case 5:
                sl3 sl3Var = (sl3) obj6;
                Long l2 = (Long) obj4;
                ((qd) obj5).dismiss();
                sl3Var.getMessagesController().c3(l2, null, 32);
                ml3 ml3Var = sl3Var.E2;
                sl3Var.removeSelfFromStack();
                ((ij1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (ml3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(oj7.a(-l2.longValue(), 0L));
                    ml3Var.r(sl3Var, arrayList, null, false, sl3Var.L2, sl3Var.M2, sl3Var.N2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                s34 s34Var = ((r34) obj6).a;
                String str6 = s34Var.w;
                ArrayList arrayList5 = s34Var.r;
                ArrayList arrayList6 = s34Var.h;
                ArrayList arrayList7 = s34Var.s;
                s44 s44Var = s34Var.G;
                f34 f34Var = s44Var.Q;
                if (((String) obj4).equals(str6)) {
                    s44Var.W.d(false);
                    s34Var.E = true;
                    sc9 adapter = f34Var.getAdapter();
                    s34 s34Var2 = s44Var.T;
                    if (adapter != s34Var2) {
                        f34Var.setAdapter(s34Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(s34Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        l34 l34Var = (l34) obj8;
                        if (longSparseIntArray.indexOfKey(l34Var.c.id) < 0) {
                            longSparseIntArray.append(l34Var.c.id, 1);
                            arrayList7.add(l34Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        l34 l34Var2 = (l34) obj9;
                        if (longSparseIntArray.indexOfKey(l34Var2.c.id) < 0) {
                            longSparseIntArray.append(l34Var2.c.id, 1);
                            arrayList7.add(l34Var2);
                        }
                    }
                    s34Var.f();
                    break;
                }
                break;
            case 7:
                vo7 vo7Var = (vo7) obj4;
                stb stbVar = (stb) obj2;
                ep1 ep1Var = (ep1) obj3;
                String str7 = (String) obj;
                ((g95) obj6).d = false;
                ((b61) obj5).setLoading(false);
                if (str7 != null) {
                    c41.d0(str7, vo7Var.E, stbVar);
                }
                ep1Var.run();
                break;
            case 8:
                q0b q0bVar = (q0b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                x51[] x51VarArr = (x51[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new ywa(q0bVar.getContext(), q0bVar.H0, q0bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    q0bVar.p2(x51VarArr[0], qf6.a0(null, null, 2131749996, cc.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                nyb nybVar = (nyb) obj4;
                j4d j4dVar = (j4d) obj2;
                qic qicVar = (qic) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                nyb.a((myb) obj6);
                if (!((boolean[]) obj5)[0]) {
                    myb d = nyb.d(nybVar, "parseJSON");
                    try {
                        j4dVar.c = j4dVar.i(j4dVar.a, jSONObject);
                    } catch (Exception e2) {
                        nyb.c(nybVar, "error: " + e2);
                        ve4.g(e2, true);
                    }
                    nyb.a(d);
                    qicVar.a(j4dVar);
                    TLRPC.TL_webPage tL_webPage = j4dVar.c;
                    if (tL_webPage != null) {
                        j4d.e.put(tL_webPage, j4dVar);
                    }
                    nyb.b(nybVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gv0(r34 r34Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = r34Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ gv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
