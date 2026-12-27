// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class a21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ a21(p21 p21Var, int i, n21 n21Var, int i2, f21 f21Var, g21 g21Var) {
        this.a = (byte) 0;
        this.d = p21Var;
        this.b = i;
        this.e = n21Var;
        this.c = i2;
        this.f = f21Var;
        this.h = g21Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [oo6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [oo6] */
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
                p21 p21Var = (p21) obj4;
                n21 n21Var = (n21) obj3;
                f21 f21Var = (f21) obj2;
                g21 g21Var = (g21) obj;
                if (i3 == p21Var.b) {
                    int i4 = n21Var.f;
                    String str4 = n21Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = p21Var.d;
                        long j = f21Var.a;
                        if (treeMap.get(Long.valueOf(j)) == f21Var && f21Var.k.get(str4) == n21Var && n21Var.d != null) {
                            e21 e21Var = p21Var.a;
                            long h = e21Var.h();
                            n21Var.d = null;
                            p21Var.v--;
                            byte b2 = g21Var.a;
                            if (b2 == 0) {
                                n21Var.i = g21Var.b;
                                int i5 = g21Var.c;
                                n21Var.j = i5;
                                f21Var.l += i5;
                                p21Var.x(n21Var.c, i5);
                                p21Var.J.put(str4, Integer.valueOf(n21Var.c));
                                p21Var.i(f21Var, h);
                                break;
                            } else if (b2 == 1) {
                                p21Var.A(n21Var.g, h, n21Var.h);
                                n21Var.e = e21Var.j(new fy0(p21Var, f21Var, n21Var, (byte) 4), 100L);
                                break;
                            } else if (b2 == 2) {
                                StringBuilder o = g09.o(j, "resync at video ", " ch ");
                                o.append(n21Var.b);
                                e21Var.a(o.toString());
                                p21Var.z(g21Var.d);
                                break;
                            } else if (b2 == 3) {
                                e21Var.a("rejoin needed at video " + j);
                                p21Var.e(false);
                                p21Var.c = (byte) 3;
                                p21Var.o = h;
                                e21Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                b62 b62Var = (b62) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                b62Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = oo6.D0().S0(lowerCase, true, false);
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
                        xz2 xz2Var = (xz2) arrayList.get(i7);
                        b62 b62Var2 = b62Var;
                        String lowerCase2 = a03.m(r7, xz2Var.i, xz2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = oo6.D0().S0(lowerCase2, true, r7);
                        TLRPC.User user = xz2Var.m;
                        String[] strArr2 = strArr;
                        if (user != null) {
                            String lowerCase3 = a03.m(r7, user.first_name, user.last_name).toLowerCase();
                            str2 = oo6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || dd9.s(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || dd9.s(" ", str5, str2)))) {
                                str3 = str;
                                TLRPC.User user2 = xz2Var.m;
                                r10 = (user2 == null || (p = nee.p(user2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || dd9.s(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || dd9.s(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (xz2Var.e.isEmpty() && xz2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(an.s0(xz2Var.i, xz2Var.j, str5));
                                } else {
                                    TLRPC.User user3 = xz2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(an.s0(user3.first_name, user3.last_name, str5));
                                    } else {
                                        arrayList4.add(an.s0("@" + nee.p(user3), null, "@" + str5));
                                    }
                                }
                                TLRPC.User user4 = xz2Var.m;
                                if (user4 != null) {
                                    longSparseIntArray.put(user4.id, 1);
                                }
                                arrayList3.add(xz2Var);
                                i7++;
                                b62Var = b62Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        b62Var = b62Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    b62 b62Var3 = b62Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                            TLRPC.User b22 = wp7.w1(i3).b2(Long.valueOf(tL_contact.user_id));
                            String lowerCase4 = a03.m(0, b22.first_name, b22.last_name).toLowerCase();
                            String S03 = oo6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || dd9.s(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || dd9.s(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = nee.p(b22);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || b22.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(an.s0(b22.first_name, b22.last_name, str7));
                                    } else {
                                        arrayList4.add(an.s0("@" + nee.p(b22), null, "@" + str7));
                                    }
                                    arrayList3.add(b22);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    an.h3(new z17((Object) b62Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    b62Var.h = -1;
                    an.h3(new z17((Object) b62Var, b62Var.h, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                v78 v78Var = (v78) obj;
                e88.e(this.b, this.c, v78Var.j(), new r78(v78Var, (byte) 3), (bqd) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                break;
            case 3:
                jw9 jw9Var = (jw9) obj3;
                hod hodVar = (hod) obj2;
                ov9 ov9Var = (ov9) obj;
                pv9 pv9Var = (pv9) ((ts4) obj4).c;
                if (jw9Var.length() >= i3 && jw9Var.getSelectionStart() != jw9Var.getSelectionEnd() && hodVar.i0(ov9Var.X0(), 0, i2, i3)) {
                    pv9Var.d = true;
                    jw9Var.setSelection(i3);
                    pv9Var.d = false;
                    break;
                }
                break;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = ife.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = ife.e(i3, str9);
                    if (e != 0) {
                        if (!(tLObject instanceof TL_fragment.TL_collectibleInfo) || !((TL_fragment.TL_collectibleInfo) tLObject).bot_allowed) {
                            int i12 = i2 + 1;
                            ife.f(i3, i12 < 12 ? 5000L : 15000L, str9, i12);
                            break;
                        } else {
                            hashMap.remove(str8);
                            ife.b(i3, str9, e);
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

    public /* synthetic */ a21(b62 b62Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = b62Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ a21(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, bqd bqdVar, v78 v78Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = bqdVar;
        this.h = v78Var;
    }

    public /* synthetic */ a21(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
