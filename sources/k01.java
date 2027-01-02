// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ k01(z01 z01Var, int i, x01 x01Var, int i2, p01 p01Var, q01 q01Var) {
        this.a = (byte) 0;
        this.d = z01Var;
        this.b = i;
        this.e = x01Var;
        this.c = i2;
        this.f = p01Var;
        this.h = q01Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [md6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [md6] */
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
                z01 z01Var = (z01) obj4;
                x01 x01Var = (x01) obj3;
                p01 p01Var = (p01) obj2;
                q01 q01Var = (q01) obj;
                if (i3 == z01Var.b) {
                    int i4 = x01Var.f;
                    String str4 = x01Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = z01Var.d;
                        long j = p01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == p01Var && p01Var.k.get(str4) == x01Var && x01Var.d != null) {
                            o01 o01Var = z01Var.a;
                            long h = o01Var.h();
                            x01Var.d = null;
                            z01Var.v--;
                            byte b2 = q01Var.a;
                            if (b2 == 0) {
                                x01Var.i = q01Var.b;
                                int i5 = q01Var.c;
                                x01Var.j = i5;
                                p01Var.l += i5;
                                z01Var.x(x01Var.c, i5);
                                z01Var.J.put(str4, Integer.valueOf(x01Var.c));
                                z01Var.i(p01Var, h);
                                break;
                            } else if (b2 == 1) {
                                z01Var.A(x01Var.g, h, x01Var.h);
                                x01Var.e = o01Var.j(new vv0(z01Var, p01Var, x01Var, (byte) 5), 100L);
                                break;
                            } else if (b2 == 2) {
                                StringBuilder o = qm8.o(j, "resync at video ", " ch ");
                                o.append(x01Var.b);
                                o01Var.d(o.toString());
                                z01Var.z(q01Var.d);
                                break;
                            } else if (b2 == 3) {
                                o01Var.d("rejoin needed at video " + j);
                                z01Var.e(false);
                                z01Var.c = (byte) 3;
                                z01Var.o = h;
                                o01Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                o22 o22Var = (o22) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                o22Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = md6.D0().S0(lowerCase, true, false);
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
                        tu2 tu2Var = (tu2) arrayList.get(i7);
                        o22 o22Var2 = o22Var;
                        String lowerCase2 = wu2.m(r7, tu2Var.i, tu2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = md6.D0().S0(lowerCase2, true, r7);
                        w8d w8dVar = tu2Var.m;
                        String[] strArr2 = strArr;
                        if (w8dVar != null) {
                            String lowerCase3 = wu2.m(r7, w8dVar.first_name, w8dVar.last_name).toLowerCase();
                            str2 = md6.D0().S0(lowerCase2, true, r7);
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
                            if ((str == null || !(str.startsWith(str5) || sr2.A(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || sr2.A(" ", str5, str2)))) {
                                str3 = str;
                                w8d w8dVar2 = tu2Var.m;
                                r10 = (w8dVar2 == null || (p = hif.p(w8dVar2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || sr2.A(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || sr2.A(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (tu2Var.e.isEmpty() && tu2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(pm.s0(tu2Var.i, tu2Var.j, str5));
                                } else {
                                    w8d w8dVar3 = tu2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(pm.s0(w8dVar3.first_name, w8dVar3.last_name, str5));
                                    } else {
                                        arrayList4.add(pm.s0("@" + hif.p(w8dVar3), null, "@" + str5));
                                    }
                                }
                                w8d w8dVar4 = tu2Var.m;
                                if (w8dVar4 != null) {
                                    longSparseIntArray.put(w8dVar4.id, 1);
                                }
                                arrayList3.add(tu2Var);
                                i7++;
                                o22Var = o22Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        o22Var = o22Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    o22 o22Var3 = o22Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        ppb ppbVar = (ppb) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(ppbVar.user_id) < 0) {
                            w8d b22 = rd7.w1(i3).b2(Long.valueOf(ppbVar.user_id));
                            String lowerCase4 = wu2.m(0, b22.first_name, b22.last_name).toLowerCase();
                            String S03 = md6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || sr2.A(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || sr2.A(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = hif.p(b22);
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
                                        arrayList4.add(pm.s0("@" + hif.p(b22), null, "@" + str7));
                                    }
                                    arrayList3.add(b22);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    pm.h3(new er6((Object) o22Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    o22Var.f = -1;
                    pm.h3(new er6((Object) o22Var, o22Var.f, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                vv7 vv7Var = (vv7) obj;
                ew7.e(this.b, this.c, vv7Var.j(), new rv7(vv7Var, (byte) 3), (dcc) obj3, (ave) obj2, (Context) obj4);
                break;
            case 3:
                kg9 kg9Var = (kg9) obj3;
                fte fteVar = (fte) obj2;
                sf9 sf9Var = (sf9) obj;
                mi4 mi4Var = (mi4) ((lq8) obj4).c;
                if (kg9Var.length() >= i3 && kg9Var.getSelectionStart() != kg9Var.getSelectionEnd() && fteVar.i0(sf9Var.K0(), 0, i2, i3)) {
                    mi4Var.b = true;
                    kg9Var.setSelection(i3);
                    mi4Var.b = false;
                    break;
                }
                break;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = bjf.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = bjf.e(i3, str9);
                    if (e != 0) {
                        if (!(tLObject instanceof kjd) || !((kjd) tLObject).bot_allowed) {
                            int i12 = i2 + 1;
                            bjf.f(i3, i12 < 12 ? 5000L : 15000L, str9, i12);
                            break;
                        } else {
                            hashMap.remove(str8);
                            bjf.b(i3, str9, e);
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

    public /* synthetic */ k01(o22 o22Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = o22Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ k01(Context context, int i, int i2, dcc dccVar, ave aveVar, vv7 vv7Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = dccVar;
        this.f = aveVar;
        this.h = vv7Var;
    }

    public /* synthetic */ k01(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
