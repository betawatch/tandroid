// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class r01 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ r01(g11 g11Var, int i, e11 e11Var, int i2, w01 w01Var, x01 x01Var) {
        this.d = g11Var;
        this.b = i;
        this.e = e11Var;
        this.c = i2;
        this.f = w01Var;
        this.h = x01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [jh6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [jh6] */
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
                g11 g11Var = (g11) obj4;
                e11 e11Var = (e11) obj3;
                w01 w01Var = (w01) obj2;
                x01 x01Var = (x01) obj;
                if (i3 == g11Var.b) {
                    int i4 = e11Var.f;
                    String str4 = e11Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = g11Var.d;
                        long j = w01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == w01Var && w01Var.k.get(str4) == e11Var && e11Var.d != null) {
                            v01 v01Var = g11Var.a;
                            long h = v01Var.h();
                            e11Var.d = null;
                            g11Var.v--;
                            byte b3 = x01Var.a;
                            if (b3 == 0) {
                                e11Var.i = x01Var.b;
                                int i5 = x01Var.c;
                                e11Var.j = i5;
                                w01Var.l += i5;
                                g11Var.x(e11Var.c, i5);
                                g11Var.J.put(str4, Integer.valueOf(e11Var.c));
                                g11Var.i(w01Var, h);
                                break;
                            } else if (b3 == 1) {
                                g11Var.A(e11Var.g, h, e11Var.h);
                                e11Var.e = v01Var.j(new xw0(g11Var, w01Var, e11Var, (byte) 4), 100L);
                                break;
                            } else if (b3 == 2) {
                                StringBuilder o = zr8.o(j, "resync at video ", " ch ");
                                o.append(e11Var.b);
                                v01Var.a(o.toString());
                                g11Var.z(x01Var.d);
                                break;
                            } else if (b3 == 3) {
                                v01Var.a("rejoin needed at video " + j);
                                g11Var.e(false);
                                g11Var.c = (byte) 3;
                                g11Var.o = h;
                                v01Var.f();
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
                    String S0 = jh6.D0().S0(lowerCase, true, false);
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
                        mx2 mx2Var = (mx2) arrayList.get(i7);
                        k42 k42Var2 = k42Var;
                        String lowerCase2 = px2.m(r7, mx2Var.i, mx2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = jh6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = mx2Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = px2.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = jh6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || gp9.t(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || gp9.t(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = mx2Var.m;
                                r10 = (user2 == null || (p = rjc.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || gp9.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || gp9.t(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (mx2Var.e.isEmpty() && mx2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(am.s0(mx2Var.i, mx2Var.j, str5));
                                } else {
                                    TLRPC.User user3 = mx2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(am.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(am.s0("@" + rjc.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = mx2Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(mx2Var);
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
                            TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = px2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            String S03 = jh6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || gp9.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || gp9.t(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = rjc.p(X1);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || X1.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(am.s0(X1.first_name, X1.last_name, str7));
                                    } else {
                                        arrayList4.add(am.s0("@" + rjc.p(X1), null, "@" + str7));
                                    }
                                    arrayList3.add(X1);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    am.f3(new ou6((Object) k42Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    k42Var.h = -1;
                    am.f3(new ou6((Object) k42Var, k42Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                sz7 sz7Var = (sz7) obj;
                b08.e(this.b, this.c, sz7Var.j(), new oz7(sz7Var, b2), (ewb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            default:
                pn9 pn9Var = (pn9) obj3;
                lub lubVar = (lub) obj2;
                um9 um9Var = (um9) obj;
                vm9 vm9Var = (vm9) ((bq4) obj4).c;
                if (pn9Var.length() >= i3 && pn9Var.getSelectionStart() != pn9Var.getSelectionEnd() && lubVar.i0(um9Var.M0(), 0, i2, i3)) {
                    vm9Var.d = true;
                    pn9Var.setSelection(i3);
                    vm9Var.d = false;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r01(k42 k42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = k42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ r01(bq4 bq4Var, pn9 pn9Var, int i, lub lubVar, um9 um9Var, int i2) {
        this.d = bq4Var;
        this.e = pn9Var;
        this.b = i;
        this.f = lubVar;
        this.h = um9Var;
        this.c = i2;
    }

    public /* synthetic */ r01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, ewb ewbVar, sz7 sz7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = ewbVar;
        this.h = sz7Var;
    }
}
