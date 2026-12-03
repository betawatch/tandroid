// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class g01 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ g01(v01 v01Var, int i, t01 t01Var, int i2, l01 l01Var, m01 m01Var) {
        this.d = v01Var;
        this.b = i;
        this.e = t01Var;
        this.c = i2;
        this.f = l01Var;
        this.h = m01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [pf6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [pf6] */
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
                v01 v01Var = (v01) obj4;
                t01 t01Var = (t01) obj3;
                l01 l01Var = (l01) obj2;
                m01 m01Var = (m01) obj;
                if (i3 == v01Var.b) {
                    int i4 = t01Var.f;
                    String str4 = t01Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = v01Var.d;
                        long j = l01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == l01Var && l01Var.k.get(str4) == t01Var && t01Var.d != null) {
                            k01 k01Var = v01Var.a;
                            long h = k01Var.h();
                            t01Var.d = null;
                            v01Var.v--;
                            byte b3 = m01Var.a;
                            if (b3 == 0) {
                                t01Var.i = m01Var.b;
                                int i5 = m01Var.c;
                                t01Var.j = i5;
                                l01Var.l += i5;
                                v01Var.x(t01Var.c, i5);
                                v01Var.J.put(str4, Integer.valueOf(t01Var.c));
                                v01Var.i(l01Var, h);
                                break;
                            } else if (b3 == 1) {
                                v01Var.A(t01Var.g, h, t01Var.h);
                                t01Var.e = k01Var.j(new rv0(v01Var, l01Var, t01Var, (byte) 5), 100L);
                                break;
                            } else if (b3 == 2) {
                                StringBuilder o = op8.o(j, "resync at video ", " ch ");
                                o.append(t01Var.b);
                                k01Var.c(o.toString());
                                v01Var.z(m01Var.d);
                                break;
                            } else if (b3 == 3) {
                                k01Var.c("rejoin needed at video " + j);
                                v01Var.e(false);
                                v01Var.c = (byte) 3;
                                v01Var.o = h;
                                k01Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                f42 f42Var = (f42) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                f42Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = pf6.D0().S0(lowerCase, true, false);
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
                        fx2 fx2Var = (fx2) arrayList.get(i7);
                        f42 f42Var2 = f42Var;
                        String lowerCase2 = ix2.m(r7, fx2Var.i, fx2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = pf6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = fx2Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = ix2.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = pf6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || dn9.t(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || dn9.t(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = fx2Var.m;
                                r10 = (user2 == null || (p = mhc.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || dn9.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || dn9.t(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (fx2Var.e.isEmpty() && fx2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(ol.s0(fx2Var.i, fx2Var.j, str5));
                                } else {
                                    TLRPC.User user3 = fx2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(ol.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(ol.s0("@" + mhc.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = fx2Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(fx2Var);
                                i7++;
                                f42Var = f42Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        f42Var = f42Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    f42 f42Var3 = f42Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User X1 = zg7.s1(i3).X1(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = ix2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            String S03 = pf6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || dn9.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || dn9.t(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = mhc.p(X1);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || X1.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(ol.s0(X1.first_name, X1.last_name, str7));
                                    } else {
                                        arrayList4.add(ol.s0("@" + mhc.p(X1), null, "@" + str7));
                                    }
                                    arrayList3.add(X1);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    ol.d3(new et6((Object) f42Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    f42Var.h = -1;
                    ol.d3(new et6((Object) f42Var, f42Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                kx7 kx7Var = (kx7) obj;
                tx7.e(this.b, this.c, kx7Var.j(), new gx7(kx7Var, b2), (stb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            default:
                nl9 nl9Var = (nl9) obj3;
                zrb zrbVar = (zrb) obj2;
                sk9 sk9Var = (sk9) obj;
                tk9 tk9Var = (tk9) ((tp4) obj4).c;
                if (nl9Var.length() >= i3 && nl9Var.getSelectionStart() != nl9Var.getSelectionEnd() && zrbVar.i0(sk9Var.S0(), 0, i2, i3)) {
                    tk9Var.d = true;
                    nl9Var.setSelection(i3);
                    tk9Var.d = false;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ g01(f42 f42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = f42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ g01(tp4 tp4Var, nl9 nl9Var, int i, zrb zrbVar, sk9 sk9Var, int i2) {
        this.d = tp4Var;
        this.e = nl9Var;
        this.b = i;
        this.f = zrbVar;
        this.h = sk9Var;
        this.c = i2;
    }

    public /* synthetic */ g01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, stb stbVar, kx7 kx7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = stbVar;
        this.h = kx7Var;
    }
}
