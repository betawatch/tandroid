// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class h21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ h21(w21 w21Var, int i, u21 u21Var, int i2, m21 m21Var, n21 n21Var) {
        this.a = (byte) 0;
        this.d = w21Var;
        this.b = i;
        this.e = u21Var;
        this.c = i2;
        this.f = m21Var;
        this.h = n21Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [xo6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [xo6] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        String str;
        String str2;
        String str3;
        ?? r10;
        String p;
        byte b = this.a;
        int i2 = this.c;
        ?? r7 = 0;
        int i3 = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                w21 w21Var = (w21) obj4;
                u21 u21Var = (u21) obj3;
                m21 m21Var = (m21) obj2;
                n21 n21Var = (n21) obj;
                if (i3 == w21Var.b) {
                    int i4 = u21Var.f;
                    String str4 = u21Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = w21Var.d;
                        long j = m21Var.a;
                        if (treeMap.get(Long.valueOf(j)) == m21Var && m21Var.k.get(str4) == u21Var && u21Var.d != null) {
                            l21 l21Var = w21Var.a;
                            long h = l21Var.h();
                            u21Var.d = null;
                            w21Var.v--;
                            byte b2 = n21Var.a;
                            if (b2 == 0) {
                                u21Var.i = n21Var.b;
                                int i5 = n21Var.c;
                                u21Var.j = i5;
                                m21Var.l += i5;
                                w21Var.x(u21Var.c, i5);
                                w21Var.J.put(str4, Integer.valueOf(u21Var.c));
                                w21Var.i(m21Var, h);
                                break;
                            } else if (b2 == 1) {
                                w21Var.A(u21Var.g, h, u21Var.h);
                                u21Var.e = l21Var.j(new ky0(w21Var, m21Var, u21Var, (byte) 4), 100L);
                                break;
                            } else if (b2 == 2) {
                                StringBuilder o = j19.o(j, "resync at video ", " ch ");
                                o.append(u21Var.b);
                                l21Var.a(o.toString());
                                w21Var.z(n21Var.d);
                                break;
                            } else if (b2 == 3) {
                                l21Var.a("rejoin needed at video " + j);
                                w21Var.e(false);
                                w21Var.c = (byte) 3;
                                w21Var.o = h;
                                l21Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                j62 j62Var = (j62) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                j62Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = xo6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i6 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i6];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int i7 = 0;
                    while (i7 < arrayList.size()) {
                        g03 g03Var = (g03) arrayList.get(i7);
                        j62 j62Var2 = j62Var;
                        String lowerCase2 = j03.m(r7, g03Var.i, g03Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = xo6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = g03Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = j03.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = xo6.D0().S0(lowerCase2, true, r7);
                            str = lowerCase3;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z = r7;
                        int i8 = r7;
                        while (i8 < i6) {
                            int i9 = i8;
                            String str5 = strArr2[i9];
                            if ((str == null || !(str.startsWith(str5) || dg9.t(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || dg9.t(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = g03Var.m;
                                r10 = (user2 == null || (p = uwc.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || dg9.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || dg9.t(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (g03Var.e.isEmpty() && g03Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(cn.s0(g03Var.i, g03Var.j, str5));
                                } else {
                                    TLRPC.User user3 = g03Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(cn.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(cn.s0("@" + uwc.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = g03Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(g03Var);
                                i7++;
                                j62Var = j62Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        j62Var = j62Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    j62 j62Var3 = j62Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User a2 = pq7.v1(i3).a2(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = j03.m(0, a2.first_name, a2.last_name).toLowerCase();
                            String S03 = xo6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || dg9.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || dg9.t(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = uwc.p(a2);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || a2.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(cn.s0(a2.first_name, a2.last_name, str7));
                                    } else {
                                        arrayList4.add(cn.s0("@" + uwc.p(a2), null, "@" + str7));
                                    }
                                    arrayList3.add(a2);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    cn.g3(new u27((Object) j62Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    j62Var.h = -1;
                    cn.g3(new u27((Object) j62Var, j62Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                x88 x88Var = (x88) obj;
                g98.e(this.b, this.c, x88Var.j(), new t88(x88Var, (byte) 3), (h8c) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            case 3:
                px9 px9Var = (px9) obj3;
                m6c m6cVar = (m6c) obj2;
                uw9 uw9Var = (uw9) obj;
                vw9 vw9Var = (vw9) ((ct4) obj4).c;
                if (px9Var.length() >= i3 && px9Var.getSelectionStart() != px9Var.getSelectionEnd() && m6cVar.i0(uw9Var.W0(), 0, i2, i3)) {
                    vw9Var.d = true;
                    px9Var.setSelection(i3);
                    vw9Var.d = false;
                    break;
                }
                break;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = oxc.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = oxc.e(i3, str9);
                    if (e != 0) {
                        if (!(tLObject instanceof TL_fragment.TL_collectibleInfo) || !((TL_fragment.TL_collectibleInfo) tLObject).bot_allowed) {
                            int i12 = i2 + 1;
                            oxc.f(i3, i12 < 12 ? 5000L : 15000L, str9, i12);
                            break;
                        } else {
                            hashMap.remove(str8);
                            oxc.b(i3, str9, e);
                            break;
                        }
                    } else {
                        hashMap.remove(str8);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ h21(j62 j62Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = j62Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ h21(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, h8c h8cVar, x88 x88Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = h8cVar;
        this.h = x88Var;
    }

    public /* synthetic */ h21(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
