// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class f21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ f21(u21 u21Var, int i, s21 s21Var, int i2, k21 k21Var, l21 l21Var) {
        this.a = (byte) 0;
        this.d = u21Var;
        this.b = i;
        this.e = s21Var;
        this.c = i2;
        this.f = k21Var;
        this.h = l21Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [uo6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [uo6] */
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
                u21 u21Var = (u21) obj4;
                s21 s21Var = (s21) obj3;
                k21 k21Var = (k21) obj2;
                l21 l21Var = (l21) obj;
                if (i3 == u21Var.b) {
                    int i4 = s21Var.f;
                    String str4 = s21Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = u21Var.d;
                        long j = k21Var.a;
                        if (treeMap.get(Long.valueOf(j)) == k21Var && k21Var.k.get(str4) == s21Var && s21Var.d != null) {
                            j21 j21Var = u21Var.a;
                            long h = j21Var.h();
                            s21Var.d = null;
                            u21Var.v--;
                            byte b2 = l21Var.a;
                            if (b2 == 0) {
                                s21Var.i = l21Var.b;
                                int i5 = l21Var.c;
                                s21Var.j = i5;
                                k21Var.l += i5;
                                u21Var.x(s21Var.c, i5);
                                u21Var.J.put(str4, Integer.valueOf(s21Var.c));
                                u21Var.i(k21Var, h);
                                break;
                            } else if (b2 == 1) {
                                u21Var.A(s21Var.g, h, s21Var.h);
                                s21Var.e = j21Var.j(new jy0(u21Var, k21Var, s21Var, (byte) 4), 100L);
                                break;
                            } else if (b2 == 2) {
                                StringBuilder o = k09.o(j, "resync at video ", " ch ");
                                o.append(s21Var.b);
                                j21Var.a(o.toString());
                                u21Var.z(l21Var.d);
                                break;
                            } else if (b2 == 3) {
                                j21Var.a("rejoin needed at video " + j);
                                u21Var.e(false);
                                u21Var.c = (byte) 3;
                                u21Var.o = h;
                                j21Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                h62 h62Var = (h62) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                h62Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = uo6.D0().S0(lowerCase, true, false);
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
                        e03 e03Var = (e03) arrayList.get(i7);
                        h62 h62Var2 = h62Var;
                        String lowerCase2 = h03.m(r7, e03Var.i, e03Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = uo6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = e03Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = h03.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = uo6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || hd9.s(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || hd9.s(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = e03Var.m;
                                r10 = (user2 == null || (p = lvc.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || hd9.s(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || hd9.s(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (e03Var.e.isEmpty() && e03Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(cn.s0(e03Var.i, e03Var.j, str5));
                                } else {
                                    TLRPC.User user3 = e03Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(cn.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(cn.s0("@" + lvc.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = e03Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(e03Var);
                                i7++;
                                h62Var = h62Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        h62Var = h62Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    h62 h62Var3 = h62Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User b22 = cq7.w1(i3).b2(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = h03.m(0, b22.first_name, b22.last_name).toLowerCase();
                            String S03 = uo6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || hd9.s(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || hd9.s(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = lvc.p(b22);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || b22.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(cn.s0(b22.first_name, b22.last_name, str7));
                                    } else {
                                        arrayList4.add(cn.s0("@" + lvc.p(b22), null, "@" + str7));
                                    }
                                    arrayList3.add(b22);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    cn.g3(new g27((Object) h62Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    h62Var.h = -1;
                    cn.g3(new g27((Object) h62Var, h62Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                a88 a88Var = (a88) obj;
                j88.e(this.b, this.c, a88Var.j(), new w78(a88Var, (byte) 3), (z6c) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            case 3:
                pw9 pw9Var = (pw9) obj3;
                f5c f5cVar = (f5c) obj2;
                uv9 uv9Var = (uv9) obj;
                vv9 vv9Var = (vv9) ((at4) obj4).c;
                if (pw9Var.length() >= i3 && pw9Var.getSelectionStart() != pw9Var.getSelectionEnd() && f5cVar.i0(uv9Var.V0(), 0, i2, i3)) {
                    vv9Var.d = true;
                    pw9Var.setSelection(i3);
                    vv9Var.d = false;
                    break;
                }
                break;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = gwc.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = gwc.e(i3, str9);
                    if (e != 0) {
                        if (!(tLObject instanceof TL_fragment.TL_collectibleInfo) || !((TL_fragment.TL_collectibleInfo) tLObject).bot_allowed) {
                            int i12 = i2 + 1;
                            gwc.f(i3, i12 < 12 ? 5000L : 15000L, str9, i12);
                            break;
                        } else {
                            hashMap.remove(str8);
                            gwc.b(i3, str9, e);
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

    public /* synthetic */ f21(h62 h62Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = h62Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ f21(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, z6c z6cVar, a88 a88Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = z6cVar;
        this.h = a88Var;
    }

    public /* synthetic */ f21(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
