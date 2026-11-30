// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jz0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jz0(yz0 yz0Var, int i, wz0 wz0Var, int i2, oz0 oz0Var, pz0 pz0Var) {
        this.d = yz0Var;
        this.b = i;
        this.e = wz0Var;
        this.c = i2;
        this.f = oz0Var;
        this.h = pz0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [xd6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [xd6] */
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
        byte b2 = 3;
        ?? r7 = 0;
        int i3 = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                yz0 yz0Var = (yz0) obj4;
                wz0 wz0Var = (wz0) obj3;
                oz0 oz0Var = (oz0) obj2;
                pz0 pz0Var = (pz0) obj;
                if (i3 == yz0Var.b) {
                    int i4 = wz0Var.f;
                    String str4 = wz0Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = yz0Var.d;
                        long j = oz0Var.a;
                        if (treeMap.get(Long.valueOf(j)) == oz0Var && oz0Var.k.get(str4) == wz0Var && wz0Var.d != null) {
                            nz0 nz0Var = yz0Var.a;
                            long h = nz0Var.h();
                            wz0Var.d = null;
                            yz0Var.v--;
                            byte b3 = pz0Var.a;
                            if (b3 == 0) {
                                wz0Var.i = pz0Var.b;
                                int i5 = pz0Var.c;
                                wz0Var.j = i5;
                                oz0Var.l += i5;
                                yz0Var.x(wz0Var.c, i5);
                                yz0Var.J.put(str4, Integer.valueOf(wz0Var.c));
                                yz0Var.i(oz0Var, h);
                                break;
                            } else if (b3 == 1) {
                                yz0Var.A(wz0Var.g, h, wz0Var.h);
                                wz0Var.e = nz0Var.j(new tu0(yz0Var, oz0Var, wz0Var, (byte) 5), 100L);
                                break;
                            } else if (b3 == 2) {
                                StringBuilder o = tn8.o(j, "resync at video ", " ch ");
                                o.append(wz0Var.b);
                                nz0Var.c(o.toString());
                                yz0Var.z(pz0Var.d);
                                break;
                            } else if (b3 == 3) {
                                nz0Var.c("rejoin needed at video " + j);
                                yz0Var.e(false);
                                yz0Var.c = (byte) 3;
                                yz0Var.o = h;
                                nz0Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                c32 c32Var = (c32) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                c32Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = xd6.D0().S0(lowerCase, true, false);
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
                        tv2 tv2Var = (tv2) arrayList.get(i7);
                        c32 c32Var2 = c32Var;
                        String lowerCase2 = wv2.m(r7, tv2Var.i, tv2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = xd6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = tv2Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = wv2.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = xd6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || jl9.s(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || jl9.s(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = tv2Var.m;
                                r10 = (user2 == null || (p = jfc.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || jl9.s(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || jl9.s(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (tv2Var.e.isEmpty() && tv2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(hl.s0(tv2Var.i, tv2Var.j, str5));
                                } else {
                                    TLRPC.User user3 = tv2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(hl.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(hl.s0("@" + jfc.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = tv2Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(tv2Var);
                                i7++;
                                c32Var = c32Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        c32Var = c32Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    c32 c32Var3 = c32Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = wv2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            String S03 = xd6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || jl9.s(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || jl9.s(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = jfc.p(X1);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || X1.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(hl.s0(X1.first_name, X1.last_name, str7));
                                    } else {
                                        arrayList4.add(hl.s0("@" + jfc.p(X1), null, "@" + str7));
                                    }
                                    arrayList3.add(X1);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    hl.d3(new nr6((Object) c32Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    c32Var.h = -1;
                    hl.d3(new nr6((Object) c32Var, c32Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                pv7 pv7Var = (pv7) obj;
                yv7.e(this.b, this.c, pv7Var.j(), new lv7(pv7Var, b2), (trb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            default:
                tj9 tj9Var = (tj9) obj3;
                ypb ypbVar = (ypb) obj2;
                yi9 yi9Var = (yi9) obj;
                zi9 zi9Var = (zi9) ((wn4) obj4).c;
                if (tj9Var.length() >= i3 && tj9Var.getSelectionStart() != tj9Var.getSelectionEnd() && ypbVar.i0(yi9Var.S0(), 0, i2, i3)) {
                    zi9Var.d = true;
                    tj9Var.setSelection(i3);
                    zi9Var.d = false;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jz0(c32 c32Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = c32Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ jz0(wn4 wn4Var, tj9 tj9Var, int i, ypb ypbVar, yi9 yi9Var, int i2) {
        this.d = wn4Var;
        this.e = tj9Var;
        this.b = i;
        this.f = ypbVar;
        this.h = yi9Var;
        this.c = i2;
    }

    public /* synthetic */ jz0(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, trb trbVar, pv7 pv7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = trbVar;
        this.h = pv7Var;
    }
}
