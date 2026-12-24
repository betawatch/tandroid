// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class o01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ o01(d11 d11Var, int i, b11 b11Var, int i2, t01 t01Var, u01 u01Var) {
        this.a = (byte) 0;
        this.d = d11Var;
        this.b = i;
        this.e = b11Var;
        this.c = i2;
        this.f = t01Var;
        this.h = u01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [wi6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [wi6] */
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
                d11 d11Var = (d11) obj4;
                b11 b11Var = (b11) obj3;
                t01 t01Var = (t01) obj2;
                u01 u01Var = (u01) obj;
                if (i3 == d11Var.b) {
                    int i4 = b11Var.f;
                    String str4 = b11Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = d11Var.d;
                        long j = t01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == t01Var && t01Var.k.get(str4) == b11Var && b11Var.d != null) {
                            s01 s01Var = d11Var.a;
                            long h = s01Var.h();
                            b11Var.d = null;
                            d11Var.v--;
                            byte b2 = u01Var.a;
                            if (b2 == 0) {
                                b11Var.i = u01Var.b;
                                int i5 = u01Var.c;
                                b11Var.j = i5;
                                t01Var.l += i5;
                                d11Var.x(b11Var.c, i5);
                                d11Var.J.put(str4, Integer.valueOf(b11Var.c));
                                d11Var.i(t01Var, h);
                                break;
                            } else if (b2 == 1) {
                                d11Var.A(b11Var.g, h, b11Var.h);
                                b11Var.e = s01Var.j(new tw0(d11Var, t01Var, b11Var, (byte) 4), 100L);
                                break;
                            } else if (b2 == 2) {
                                StringBuilder o = vu8.o(j, "resync at video ", " ch ");
                                o.append(b11Var.b);
                                s01Var.a(o.toString());
                                d11Var.z(u01Var.d);
                                break;
                            } else if (b2 == 3) {
                                s01Var.a("rejoin needed at video " + j);
                                d11Var.e(false);
                                d11Var.c = (byte) 3;
                                d11Var.o = h;
                                s01Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                e42 e42Var = (e42) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                e42Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = wi6.D0().S0(lowerCase, true, false);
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
                        vx2 vx2Var = (vx2) arrayList.get(i7);
                        e42 e42Var2 = e42Var;
                        String lowerCase2 = yx2.m(r7, vx2Var.i, vx2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = wi6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = vx2Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = yx2.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = wi6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || nu9.t(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || nu9.t(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = vx2Var.m;
                                r10 = (user2 == null || (p = moc.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || nu9.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || nu9.t(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (vx2Var.e.isEmpty() && vx2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(bm.s0(vx2Var.i, vx2Var.j, str5));
                                } else {
                                    TLRPC.User user3 = vx2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(bm.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(bm.s0("@" + moc.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = vx2Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(vx2Var);
                                i7++;
                                e42Var = e42Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        e42Var = e42Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    e42 e42Var3 = e42Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = yx2.m(0, Z1.first_name, Z1.last_name).toLowerCase();
                            String S03 = wi6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || nu9.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || nu9.t(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = moc.p(Z1);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || Z1.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(bm.s0(Z1.first_name, Z1.last_name, str7));
                                    } else {
                                        arrayList4.add(bm.s0("@" + moc.p(Z1), null, "@" + str7));
                                    }
                                    arrayList3.add(Z1);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    bm.g3(new rw6((Object) e42Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    e42Var.h = -1;
                    bm.g3(new rw6((Object) e42Var, e42Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                k28 k28Var = (k28) obj;
                t28.e(this.b, this.c, k28Var.j(), new g28(k28Var, (byte) 3), (k0c) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            case 3:
                wq9 wq9Var = (wq9) obj3;
                qyb qybVar = (qyb) obj2;
                aq9 aq9Var = (aq9) obj;
                bq9 bq9Var = (bq9) ((xq4) obj4).c;
                if (wq9Var.length() >= i3 && wq9Var.getSelectionStart() != wq9Var.getSelectionEnd() && qybVar.i0(aq9Var.f1(), 0, i2, i3)) {
                    bq9Var.d = true;
                    wq9Var.setSelection(i3);
                    bq9Var.d = false;
                    break;
                }
                break;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = fpc.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = fpc.e(i3, str9);
                    if (e != 0) {
                        if (!(tLObject instanceof TL_fragment.TL_collectibleInfo) || !((TL_fragment.TL_collectibleInfo) tLObject).bot_allowed) {
                            int i12 = i2 + 1;
                            fpc.f(i3, i12 < 12 ? 5000L : 15000L, str9, i12);
                            break;
                        } else {
                            hashMap.remove(str8);
                            fpc.b(i3, str9, e);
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

    public /* synthetic */ o01(e42 e42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = e42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ o01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, k0c k0cVar, k28 k28Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = k0cVar;
        this.h = k28Var;
    }

    public /* synthetic */ o01(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
