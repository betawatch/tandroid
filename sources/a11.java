// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class a11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ a11(p11 p11Var, int i, n11 n11Var, int i2, f11 f11Var, g11 g11Var) {
        this.a = (byte) 0;
        this.d = p11Var;
        this.b = i;
        this.e = n11Var;
        this.c = i2;
        this.f = f11Var;
        this.h = g11Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [fj6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [fj6] */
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
                p11 p11Var = (p11) obj4;
                n11 n11Var = (n11) obj3;
                f11 f11Var = (f11) obj2;
                g11 g11Var = (g11) obj;
                if (i3 == p11Var.b) {
                    int i4 = n11Var.f;
                    String str4 = n11Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = p11Var.d;
                        long j = f11Var.a;
                        if (treeMap.get(Long.valueOf(j)) == f11Var && f11Var.k.get(str4) == n11Var && n11Var.d != null) {
                            e11 e11Var = p11Var.a;
                            long h = e11Var.h();
                            n11Var.d = null;
                            p11Var.v--;
                            byte b2 = g11Var.a;
                            if (b2 == 0) {
                                n11Var.i = g11Var.b;
                                int i5 = g11Var.c;
                                n11Var.j = i5;
                                f11Var.l += i5;
                                p11Var.x(n11Var.c, i5);
                                p11Var.J.put(str4, Integer.valueOf(n11Var.c));
                                p11Var.i(f11Var, h);
                                break;
                            } else if (b2 == 1) {
                                p11Var.A(n11Var.g, h, n11Var.h);
                                n11Var.e = e11Var.j(new kw0(p11Var, f11Var, n11Var, (byte) 5), 100L);
                                break;
                            } else if (b2 == 2) {
                                StringBuilder o = nu8.o(j, "resync at video ", " ch ");
                                o.append(n11Var.b);
                                e11Var.a(o.toString());
                                p11Var.z(g11Var.d);
                                break;
                            } else if (b2 == 3) {
                                e11Var.a("rejoin needed at video " + j);
                                p11Var.e(false);
                                p11Var.c = (byte) 3;
                                p11Var.o = h;
                                e11Var.f();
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
                    String S0 = fj6.D0().S0(lowerCase, true, false);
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
                        gx2 gx2Var = (gx2) arrayList.get(i7);
                        f42 f42Var2 = f42Var;
                        String lowerCase2 = jx2.m(r7, gx2Var.i, gx2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = fj6.D0().S0(lowerCase2, true, r7);
                        k2d k2dVar = gx2Var.m;
                        String[] strArr2 = strArr;
                        if (k2dVar != null) {
                            String lowerCase3 = jx2.m(r7, k2dVar.first_name, k2dVar.last_name).toLowerCase();
                            str2 = fj6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || y69.s(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || y69.s(" ", str5, str2)))) {
                                str3 = str;
                                k2d k2dVar2 = gx2Var.m;
                                r10 = (k2dVar2 == null || (p = faf.p(k2dVar2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || y69.s(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || y69.s(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (gx2Var.e.isEmpty() && gx2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(nm.s0(gx2Var.i, gx2Var.j, str5));
                                } else {
                                    k2d k2dVar3 = gx2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(nm.s0(k2dVar3.first_name, k2dVar3.last_name, str5));
                                    } else {
                                        arrayList4.add(nm.s0("@" + faf.p(k2dVar3), null, "@" + str5));
                                    }
                                }
                                k2d k2dVar4 = gx2Var.m;
                                if (k2dVar4 != null) {
                                    longSparseIntArray.put(k2dVar4.id, 1);
                                }
                                arrayList3.add(gx2Var);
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
                        zzb zzbVar = (zzb) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(zzbVar.user_id) < 0) {
                            k2d b22 = mk7.w1(i3).b2(Long.valueOf(zzbVar.user_id));
                            String lowerCase4 = jx2.m(0, b22.first_name, b22.last_name).toLowerCase();
                            String S03 = fj6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || y69.s(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || y69.s(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = faf.p(b22);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || b22.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(nm.s0(b22.first_name, b22.last_name, str7));
                                    } else {
                                        arrayList4.add(nm.s0("@" + faf.p(b22), null, "@" + str7));
                                    }
                                    arrayList3.add(b22);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    nm.h3(new ww6((Object) f42Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    f42Var.f = -1;
                    nm.h3(new ww6((Object) f42Var, f42Var.f, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                u28 u28Var = (u28) obj;
                d38.e(this.b, this.c, u28Var.i(), new p28(u28Var, (byte) 3), (vgc) obj3, (ule) obj2, (Context) obj4);
                break;
            case 3:
                wp9 wp9Var = (wp9) obj3;
                yje yjeVar = (yje) obj2;
                bp9 bp9Var = (bp9) obj;
                cp9 cp9Var = (cp9) ((uk9) obj4).c;
                if (wp9Var.length() >= i3 && wp9Var.getSelectionStart() != wp9Var.getSelectionEnd() && yjeVar.i0(bp9Var.E0(), 0, i2, i3)) {
                    cp9Var.d = true;
                    wp9Var.setSelection(i3);
                    cp9Var.d = false;
                    break;
                }
                break;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = zaf.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = zaf.e(i3, str9);
                    if (e != 0) {
                        if (!(tLObject instanceof dbd) || !((dbd) tLObject).bot_allowed) {
                            int i12 = i2 + 1;
                            zaf.f(i3, i12 < 12 ? 5000L : 15000L, str9, i12);
                            break;
                        } else {
                            hashMap.remove(str8);
                            zaf.b(i3, str9, e);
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

    public /* synthetic */ a11(f42 f42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = f42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ a11(Context context, int i, int i2, vgc vgcVar, ule uleVar, u28 u28Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = vgcVar;
        this.f = uleVar;
        this.h = u28Var;
    }

    public /* synthetic */ a11(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
