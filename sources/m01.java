// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class m01 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ m01(b11 b11Var, int i, z01 z01Var, int i2, r01 r01Var, s01 s01Var) {
        this.d = b11Var;
        this.b = i;
        this.e = z01Var;
        this.c = i2;
        this.f = r01Var;
        this.h = s01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [fg6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [fg6] */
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
                b11 b11Var = (b11) obj4;
                z01 z01Var = (z01) obj3;
                r01 r01Var = (r01) obj2;
                s01 s01Var = (s01) obj;
                if (i3 == b11Var.b) {
                    int i4 = z01Var.f;
                    String str4 = z01Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = b11Var.d;
                        long j = r01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == r01Var && r01Var.k.get(str4) == z01Var && z01Var.d != null) {
                            q01 q01Var = b11Var.a;
                            long h = q01Var.h();
                            z01Var.d = null;
                            b11Var.v--;
                            byte b3 = s01Var.a;
                            if (b3 == 0) {
                                z01Var.i = s01Var.b;
                                int i5 = s01Var.c;
                                z01Var.j = i5;
                                r01Var.l += i5;
                                b11Var.x(z01Var.c, i5);
                                b11Var.J.put(str4, Integer.valueOf(z01Var.c));
                                b11Var.i(r01Var, h);
                                break;
                            } else if (b3 == 1) {
                                b11Var.A(z01Var.g, h, z01Var.h);
                                z01Var.e = q01Var.j(new xv0(b11Var, r01Var, z01Var, (byte) 5), 100L);
                                break;
                            } else if (b3 == 2) {
                                StringBuilder o = er8.o(j, "resync at video ", " ch ");
                                o.append(z01Var.b);
                                q01Var.a(o.toString());
                                b11Var.z(s01Var.d);
                                break;
                            } else if (b3 == 3) {
                                q01Var.a("rejoin needed at video " + j);
                                b11Var.e(false);
                                b11Var.c = (byte) 3;
                                b11Var.o = h;
                                q01Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                k42 k42Var = (k42) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                k42Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = fg6.D0().S0(lowerCase, true, false);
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
                        kx2 kx2Var = (kx2) arrayList.get(i7);
                        k42 k42Var2 = k42Var;
                        String lowerCase2 = nx2.m(r7, kx2Var.i, kx2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = fg6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = kx2Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = nx2.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = fg6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || to9.t(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || to9.t(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = kx2Var.m;
                                r10 = (user2 == null || (p = ijc.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || to9.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || to9.t(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (kx2Var.e.isEmpty() && kx2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(ul.s0(kx2Var.i, kx2Var.j, str5));
                                } else {
                                    TLRPC.User user3 = kx2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(ul.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(ul.s0("@" + ijc.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = kx2Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(kx2Var);
                                i7++;
                                k42Var = k42Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        k42Var = k42Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    k42 k42Var3 = k42Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = nx2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            String S03 = fg6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || to9.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || to9.t(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = ijc.p(X1);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || X1.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(ul.s0(X1.first_name, X1.last_name, str7));
                                    } else {
                                        arrayList4.add(ul.s0("@" + ijc.p(X1), null, "@" + str7));
                                    }
                                    arrayList3.add(X1);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    ul.e3(new vt6((Object) k42Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    k42Var.h = -1;
                    ul.e3(new vt6((Object) k42Var, k42Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                az7 az7Var = (az7) obj;
                jz7.e(this.b, this.c, az7Var.j(), new wy7(az7Var, b2), (nvb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            default:
                en9 en9Var = (en9) obj3;
                ttb ttbVar = (ttb) obj2;
                jm9 jm9Var = (jm9) obj;
                km9 km9Var = (km9) ((xp4) obj4).c;
                if (en9Var.length() >= i3 && en9Var.getSelectionStart() != en9Var.getSelectionEnd() && ttbVar.i0(jm9Var.L0(), 0, i2, i3)) {
                    km9Var.d = true;
                    en9Var.setSelection(i3);
                    km9Var.d = false;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m01(k42 k42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = k42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ m01(xp4 xp4Var, en9 en9Var, int i, ttb ttbVar, jm9 jm9Var, int i2) {
        this.d = xp4Var;
        this.e = en9Var;
        this.b = i;
        this.f = ttbVar;
        this.h = jm9Var;
        this.c = i2;
    }

    public /* synthetic */ m01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, nvb nvbVar, az7 az7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = nvbVar;
        this.h = az7Var;
    }
}
