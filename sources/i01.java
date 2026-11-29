// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class i01 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ i01(x01 x01Var, int i, v01 v01Var, int i2, n01 n01Var, o01 o01Var) {
        this.d = x01Var;
        this.b = i;
        this.e = v01Var;
        this.c = i2;
        this.f = n01Var;
        this.h = o01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [nd6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [nd6] */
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
                x01 x01Var = (x01) obj4;
                v01 v01Var = (v01) obj3;
                n01 n01Var = (n01) obj2;
                o01 o01Var = (o01) obj;
                if (i3 == x01Var.b) {
                    int i4 = v01Var.f;
                    String str4 = v01Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = x01Var.d;
                        long j = n01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == n01Var && n01Var.k.get(str4) == v01Var && v01Var.d != null) {
                            m01 m01Var = x01Var.a;
                            long h = m01Var.h();
                            v01Var.d = null;
                            x01Var.v--;
                            byte b3 = o01Var.a;
                            if (b3 == 0) {
                                v01Var.i = o01Var.b;
                                int i5 = o01Var.c;
                                v01Var.j = i5;
                                n01Var.l += i5;
                                x01Var.x(v01Var.c, i5);
                                x01Var.J.put(str4, Integer.valueOf(v01Var.c));
                                x01Var.i(n01Var, h);
                                break;
                            } else if (b3 == 1) {
                                x01Var.A(v01Var.g, h, v01Var.h);
                                v01Var.e = m01Var.j(new tv0(x01Var, n01Var, v01Var, (byte) 5), 100L);
                                break;
                            } else if (b3 == 2) {
                                StringBuilder o = um8.o(j, "resync at video ", " ch ");
                                o.append(v01Var.b);
                                m01Var.c(o.toString());
                                x01Var.z(o01Var.d);
                                break;
                            } else if (b3 == 3) {
                                m01Var.c("rejoin needed at video " + j);
                                x01Var.e(false);
                                x01Var.c = (byte) 3;
                                x01Var.o = h;
                                m01Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                y32 y32Var = (y32) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                y32Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = nd6.D0().S0(lowerCase, true, false);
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
                        ow2 ow2Var = (ow2) arrayList.get(i7);
                        y32 y32Var2 = y32Var;
                        String lowerCase2 = rw2.m(r7, ow2Var.i, ow2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = nd6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = ow2Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = rw2.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = nd6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || mk9.t(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || mk9.t(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = ow2Var.m;
                                r10 = (user2 == null || (p = nec.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || mk9.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || mk9.t(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (ow2Var.e.isEmpty() && ow2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(hm.r0(ow2Var.i, ow2Var.j, str5));
                                } else {
                                    TLRPC.User user3 = ow2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(hm.r0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(hm.r0("@" + nec.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = ow2Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(ow2Var);
                                i7++;
                                y32Var = y32Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        y32Var = y32Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    y32 y32Var3 = y32Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = rw2.m(0, Y1.first_name, Y1.last_name).toLowerCase();
                            String S03 = nd6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || mk9.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || mk9.t(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = nec.p(Y1);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || Y1.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(hm.r0(Y1.first_name, Y1.last_name, str7));
                                    } else {
                                        arrayList4.add(hm.r0("@" + nec.p(Y1), null, "@" + str7));
                                    }
                                    arrayList3.add(Y1);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    hm.c3(new er6((Object) y32Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    y32Var.h = -1;
                    hm.c3(new er6((Object) y32Var, y32Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                ru7 ru7Var = (ru7) obj;
                av7.e(this.b, this.c, ru7Var.j(), new nu7(ru7Var, b2), (wqb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            default:
                vi9 vi9Var = (vi9) obj3;
                cpb cpbVar = (cpb) obj2;
                zh9 zh9Var = (zh9) obj;
                ai9 ai9Var = (ai9) ((do4) obj4).c;
                if (vi9Var.length() >= i3 && vi9Var.getSelectionStart() != vi9Var.getSelectionEnd() && cpbVar.i0(zh9Var.S0(), 0, i2, i3)) {
                    ai9Var.d = true;
                    vi9Var.setSelection(i3);
                    ai9Var.d = false;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ i01(y32 y32Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = y32Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ i01(do4 do4Var, vi9 vi9Var, int i, cpb cpbVar, zh9 zh9Var, int i2) {
        this.d = do4Var;
        this.e = vi9Var;
        this.b = i;
        this.f = cpbVar;
        this.h = zh9Var;
        this.c = i2;
    }

    public /* synthetic */ i01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, wqb wqbVar, ru7 ru7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = wqbVar;
        this.h = ru7Var;
    }
}
