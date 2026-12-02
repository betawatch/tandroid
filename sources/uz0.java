// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class uz0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ uz0(j01 j01Var, int i, h01 h01Var, int i2, zz0 zz0Var, a01 a01Var) {
        this.d = j01Var;
        this.b = i;
        this.e = h01Var;
        this.c = i2;
        this.f = zz0Var;
        this.h = a01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [ue6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [ue6] */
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
                j01 j01Var = (j01) obj4;
                h01 h01Var = (h01) obj3;
                zz0 zz0Var = (zz0) obj2;
                a01 a01Var = (a01) obj;
                if (i3 == j01Var.b) {
                    int i4 = h01Var.f;
                    String str4 = h01Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = j01Var.d;
                        long j = zz0Var.a;
                        if (treeMap.get(Long.valueOf(j)) == zz0Var && zz0Var.k.get(str4) == h01Var && h01Var.d != null) {
                            yz0 yz0Var = j01Var.a;
                            long h = yz0Var.h();
                            h01Var.d = null;
                            j01Var.v--;
                            byte b3 = a01Var.a;
                            if (b3 == 0) {
                                h01Var.i = a01Var.b;
                                int i5 = a01Var.c;
                                h01Var.j = i5;
                                zz0Var.l += i5;
                                j01Var.x(h01Var.c, i5);
                                j01Var.J.put(str4, Integer.valueOf(h01Var.c));
                                j01Var.i(zz0Var, h);
                                break;
                            } else if (b3 == 1) {
                                j01Var.A(h01Var.g, h, h01Var.h);
                                h01Var.e = yz0Var.j(new fv0(j01Var, zz0Var, h01Var, (byte) 5), 100L);
                                break;
                            } else if (b3 == 2) {
                                StringBuilder o = zo8.o(j, "resync at video ", " ch ");
                                o.append(h01Var.b);
                                yz0Var.c(o.toString());
                                j01Var.z(a01Var.d);
                                break;
                            } else if (b3 == 3) {
                                yz0Var.c("rejoin needed at video " + j);
                                j01Var.e(false);
                                j01Var.c = (byte) 3;
                                j01Var.o = h;
                                yz0Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                s32 s32Var = (s32) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                s32Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = ue6.D0().S0(lowerCase, true, false);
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
                        mw2 mw2Var = (mw2) arrayList.get(i7);
                        s32 s32Var2 = s32Var;
                        String lowerCase2 = pw2.m(r7, mw2Var.i, mw2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = ue6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = mw2Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = pw2.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = ue6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || nm9.s(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || nm9.s(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = mw2Var.m;
                                r10 = (user2 == null || (p = rgc.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || nm9.s(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || nm9.s(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (mw2Var.e.isEmpty() && mw2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(gl.s0(mw2Var.i, mw2Var.j, str5));
                                } else {
                                    TLRPC.User user3 = mw2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(gl.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(gl.s0("@" + rgc.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = mw2Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(mw2Var);
                                i7++;
                                s32Var = s32Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        s32Var = s32Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    s32 s32Var3 = s32Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = pw2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            String S03 = ue6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || nm9.s(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || nm9.s(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = rgc.p(X1);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || X1.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(gl.s0(X1.first_name, X1.last_name, str7));
                                    } else {
                                        arrayList4.add(gl.s0("@" + rgc.p(X1), null, "@" + str7));
                                    }
                                    arrayList3.add(X1);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    gl.d3(new ks6((Object) s32Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    s32Var.h = -1;
                    gl.d3(new ks6((Object) s32Var, s32Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                uw7 uw7Var = (uw7) obj;
                dx7.e(this.b, this.c, uw7Var.j(), new qw7(uw7Var, b2), (atb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            default:
                xk9 xk9Var = (xk9) obj3;
                grb grbVar = (grb) obj2;
                ck9 ck9Var = (ck9) obj;
                dk9 dk9Var = (dk9) ((zo4) obj4).c;
                if (xk9Var.length() >= i3 && xk9Var.getSelectionStart() != xk9Var.getSelectionEnd() && grbVar.i0(ck9Var.Y0(), 0, i2, i3)) {
                    dk9Var.d = true;
                    xk9Var.setSelection(i3);
                    dk9Var.d = false;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uz0(s32 s32Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = s32Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ uz0(zo4 zo4Var, xk9 xk9Var, int i, grb grbVar, ck9 ck9Var, int i2) {
        this.d = zo4Var;
        this.e = xk9Var;
        this.b = i;
        this.f = grbVar;
        this.h = ck9Var;
        this.c = i2;
    }

    public /* synthetic */ uz0(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, atb atbVar, uw7 uw7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = atbVar;
        this.h = uw7Var;
    }
}
