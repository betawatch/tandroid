// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class p01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ p01(e11 e11Var, int i, c11 c11Var, int i2, u01 u01Var, v01 v01Var) {
        this.a = (byte) 0;
        this.d = e11Var;
        this.b = i;
        this.e = c11Var;
        this.c = i2;
        this.f = u01Var;
        this.h = v01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [rf6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [rf6] */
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
                e11 e11Var = (e11) obj4;
                c11 c11Var = (c11) obj3;
                u01 u01Var = (u01) obj2;
                v01 v01Var = (v01) obj;
                if (i3 == e11Var.b) {
                    int i4 = c11Var.f;
                    String str4 = c11Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = e11Var.d;
                        long j = u01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == u01Var && u01Var.k.get(str4) == c11Var && c11Var.d != null) {
                            t01 t01Var = e11Var.a;
                            long h = t01Var.h();
                            c11Var.d = null;
                            e11Var.v--;
                            byte b2 = v01Var.a;
                            if (b2 == 0) {
                                c11Var.i = v01Var.b;
                                int i5 = v01Var.c;
                                c11Var.j = i5;
                                u01Var.l += i5;
                                e11Var.x(c11Var.c, i5);
                                e11Var.J.put(str4, Integer.valueOf(c11Var.c));
                                e11Var.i(u01Var, h);
                                break;
                            } else if (b2 == 1) {
                                e11Var.A(c11Var.g, h, c11Var.h);
                                c11Var.e = t01Var.j(new zv0(e11Var, u01Var, c11Var, (byte) 5), 100L);
                                break;
                            } else if (b2 == 2) {
                                StringBuilder o = qp8.o(j, "resync at video ", " ch ");
                                o.append(c11Var.b);
                                t01Var.d(o.toString());
                                e11Var.z(v01Var.d);
                                break;
                            } else if (b2 == 3) {
                                t01Var.d("rejoin needed at video " + j);
                                e11Var.e(false);
                                e11Var.c = (byte) 3;
                                e11Var.o = h;
                                t01Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                b32 b32Var = (b32) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                b32Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = rf6.D0().S0(lowerCase, true, false);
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
                        rv2 rv2Var = (rv2) arrayList.get(i7);
                        b32 b32Var2 = b32Var;
                        String lowerCase2 = uv2.m(r7, rv2Var.i, rv2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = rf6.D0().S0(lowerCase2, true, r7);
                        s8d s8dVar = rv2Var.m;
                        String[] strArr2 = strArr;
                        if (s8dVar != null) {
                            String lowerCase3 = uv2.m(r7, s8dVar.first_name, s8dVar.last_name).toLowerCase();
                            str2 = rf6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || dd8.t(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || dd8.t(" ", str5, str2)))) {
                                str3 = str;
                                s8d s8dVar2 = rv2Var.m;
                                r10 = (s8dVar2 == null || (p = iif.p(s8dVar2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || dd8.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || dd8.t(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (rv2Var.e.isEmpty() && rv2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(pm.s0(rv2Var.i, rv2Var.j, str5));
                                } else {
                                    s8d s8dVar3 = rv2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(pm.s0(s8dVar3.first_name, s8dVar3.last_name, str5));
                                    } else {
                                        arrayList4.add(pm.s0("@" + iif.p(s8dVar3), null, "@" + str5));
                                    }
                                }
                                s8d s8dVar4 = rv2Var.m;
                                if (s8dVar4 != null) {
                                    longSparseIntArray.put(s8dVar4.id, 1);
                                }
                                arrayList3.add(rv2Var);
                                i7++;
                                b32Var = b32Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        b32Var = b32Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    b32 b32Var3 = b32Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        jub jubVar = (jub) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(jubVar.user_id) < 0) {
                            s8d b22 = gg7.w1(i3).b2(Long.valueOf(jubVar.user_id));
                            String lowerCase4 = uv2.m(0, b22.first_name, b22.last_name).toLowerCase();
                            String S03 = rf6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || dd8.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || dd8.t(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = iif.p(b22);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || b22.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(pm.s0(b22.first_name, b22.last_name, str7));
                                    } else {
                                        arrayList4.add(pm.s0("@" + iif.p(b22), null, "@" + str7));
                                    }
                                    arrayList3.add(b22);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    pm.h3(new jt6((Object) b32Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    b32Var.f = -1;
                    pm.h3(new jt6((Object) b32Var, b32Var.f, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                ly7 ly7Var = (ly7) obj;
                uy7.e(this.b, this.c, ly7Var.j(), new hy7(ly7Var, (byte) 3), (idc) obj3, (wue) obj2, (Context) obj4);
                break;
            case 3:
                gk9 gk9Var = (gk9) obj3;
                ate ateVar = (ate) obj2;
                pj9 pj9Var = (pj9) obj;
                gk4 gk4Var = (gk4) ((xc9) obj4).c;
                if (gk9Var.length() >= i3 && gk9Var.getSelectionStart() != gk9Var.getSelectionEnd() && ateVar.i0(pj9Var.S(), 0, i2, i3)) {
                    gk4Var.b = true;
                    gk9Var.setSelection(i3);
                    gk4Var.b = false;
                    break;
                }
                break;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = cjf.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = cjf.e(i3, str9);
                    if (e != 0) {
                        if (!(tLObject instanceof gjd) || !((gjd) tLObject).bot_allowed) {
                            int i12 = i2 + 1;
                            cjf.f(i3, i12 < 12 ? 5000L : 15000L, str9, i12);
                            break;
                        } else {
                            hashMap.remove(str8);
                            cjf.b(i3, str9, e);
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

    public /* synthetic */ p01(b32 b32Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = b32Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ p01(Context context, int i, int i2, idc idcVar, wue wueVar, ly7 ly7Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = idcVar;
        this.f = wueVar;
        this.h = ly7Var;
    }

    public /* synthetic */ p01(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
