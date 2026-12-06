// default package

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.SoftReference;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ka {
    public static boolean i = true;
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ka(he9 he9Var) {
        this.a = (byte) 0;
        this.c = new rd(30, (byte) 11);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = 0;
        boolean z = j21.a;
        this.f = new ArrayList();
        this.g = he9Var;
        this.h = new xu4((Object) this, (byte) 17);
    }

    public final boolean a(int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ja jaVar = (ja) arrayList.get(i3);
            byte b = jaVar.a;
            if (b != 8) {
                if (b == 1) {
                    int i4 = jaVar.b;
                    int i5 = jaVar.d + i4;
                    while (i4 < i5) {
                        if (f(i4, i3 + 1) == i2) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (f(jaVar.d, i3 + 1) == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((he9) this.g).n2((ja) arrayList.get(i2));
        }
        l(arrayList);
        this.b = 0;
    }

    public final void c() {
        he9 he9Var = (he9) this.g;
        b();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ja jaVar = (ja) arrayList.get(i2);
            byte b = jaVar.a;
            if (b == 1) {
                he9Var.n2(jaVar);
                he9Var.p2(jaVar.b, jaVar.d);
            } else if (b == 2) {
                he9Var.n2(jaVar);
                int i3 = jaVar.b;
                int i4 = jaVar.d;
                RecyclerView recyclerView = (RecyclerView) he9Var.b;
                recyclerView.h0(i3, i4, true);
                recyclerView.y0 = true;
                recyclerView.v0.c += i4;
            } else if (b == 4) {
                he9Var.n2(jaVar);
                he9Var.o2(jaVar.b, jaVar.d, jaVar.c);
            } else if (b == 8) {
                he9Var.n2(jaVar);
                he9Var.q2(jaVar.b, jaVar.d);
            }
        }
        l(arrayList);
        this.b = 0;
    }

    public final void d(ja jaVar) {
        int i2;
        rd rdVar = (rd) this.c;
        byte b = jaVar.a;
        if (b == 1 || b == 8) {
            eg6.i("should not dispatch add or move for pre layout");
            return;
        }
        int n = n(jaVar.b, b);
        int i3 = jaVar.b;
        byte b2 = jaVar.a;
        if (b2 == 2) {
            i2 = 0;
        } else {
            if (b2 != 4) {
                eg6.h(jaVar, "op should be remove or update.");
                return;
            }
            i2 = 1;
        }
        int i4 = 1;
        for (int i5 = 1; i5 < jaVar.d; i5++) {
            int n2 = n((i2 * i5) + jaVar.b, jaVar.a);
            byte b3 = jaVar.a;
            if (b3 == 2 ? n2 != n : !(b3 == 4 && n2 == n + 1)) {
                ja i6 = i(jaVar.c, b3, n, i4);
                e(i6, i3);
                i6.c = null;
                rdVar.r0(i6);
                if (jaVar.a == 4) {
                    i3 += i4;
                }
                i4 = 1;
                n = n2;
            } else {
                i4++;
            }
        }
        Object obj = jaVar.c;
        jaVar.c = null;
        rdVar.r0(jaVar);
        if (i4 > 0) {
            ja i7 = i(obj, jaVar.a, n, i4);
            e(i7, i3);
            i7.c = null;
            rdVar.r0(i7);
        }
    }

    public final void e(ja jaVar, int i2) {
        he9 he9Var = (he9) this.g;
        he9Var.n2(jaVar);
        byte b = jaVar.a;
        if (b != 2) {
            if (b == 4) {
                he9Var.o2(i2, jaVar.d, jaVar.c);
                return;
            } else {
                eg6.i("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = jaVar.d;
        RecyclerView recyclerView = (RecyclerView) he9Var.b;
        recyclerView.h0(i2, i3, true);
        recyclerView.y0 = true;
        recyclerView.v0.c += i3;
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        while (i3 < size) {
            ja jaVar = (ja) arrayList.get(i3);
            byte b = jaVar.a;
            int i4 = jaVar.b;
            if (b == 8) {
                if (i4 == i2) {
                    i2 = jaVar.d;
                } else {
                    if (i4 < i2) {
                        i2--;
                    }
                    if (jaVar.d <= i2) {
                        i2++;
                    }
                }
            } else if (i4 > i2) {
                continue;
            } else if (b == 2) {
                int i5 = jaVar.d;
                if (i2 < i4 + i5) {
                    return -1;
                }
                i2 -= i5;
            } else if (b == 1) {
                i2 += jaVar.d;
            }
            i3++;
        }
        return i2;
    }

    public final boolean g() {
        return ((ArrayList) this.d).size() > 0;
    }

    public final void h(String str) {
        int i2;
        ArrayList arrayList = (ArrayList) this.f;
        while (true) {
            if (arrayList.size() <= 5) {
                break;
            } else {
                arrayList.remove(0);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(new Date().toString());
        sb.append("  ");
        sb.append(str);
        sb.append("\n");
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        int i3 = 0;
        for (i2 = 0; i2 < stackTrace.length && i3 < 5; i2++) {
            String stackTraceElement = stackTrace[i2].toString();
            if (!stackTraceElement.startsWith("androidx.recyclerview.widget.") || i3 != 0) {
                sb.append("\n");
                sb.append(stackTraceElement);
                sb.append("\n");
                i3++;
            }
        }
        arrayList.add(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ja i(Object obj, int i2, int i3, int i4) {
        ja jaVar = (ja) ((rd) this.c).V();
        if (jaVar != null) {
            jaVar.a = i2;
            jaVar.b = i3;
            jaVar.d = i4;
            jaVar.c = obj;
            return jaVar;
        }
        ja jaVar2 = new ja();
        jaVar2.a = i2;
        jaVar2.b = i3;
        jaVar2.d = i4;
        jaVar2.c = obj;
        return jaVar2;
    }

    public final void j(ja jaVar) {
        he9 he9Var = (he9) this.g;
        ((ArrayList) this.e).add(jaVar);
        byte b = jaVar.a;
        if (b == 1) {
            he9Var.p2(jaVar.b, jaVar.d);
            return;
        }
        if (b == 2) {
            int i2 = jaVar.b;
            int i3 = jaVar.d;
            RecyclerView recyclerView = (RecyclerView) he9Var.b;
            recyclerView.h0(i2, i3, false);
            recyclerView.y0 = true;
            return;
        }
        if (b == 4) {
            he9Var.o2(jaVar.b, jaVar.d, jaVar.c);
        } else if (b == 8) {
            he9Var.q2(jaVar.b, jaVar.d);
        } else {
            eg6.h(jaVar, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0210, code lost:
    
        if (((java.util.ArrayList) r2.e.d).contains(r15.a) != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x027a, code lost:
    
        if (((java.util.ArrayList) r2.e.d).contains(r13.a) != false) goto L158;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0126 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        byte b;
        boolean z;
        char c;
        ja i2;
        int i3;
        int i4;
        ja i5;
        boolean z2;
        boolean z3;
        Object obj;
        ja jaVar;
        rd rdVar = (rd) this.c;
        RecyclerView recyclerView = (RecyclerView) ((he9) this.g).b;
        xu4 xu4Var = (xu4) this.h;
        ArrayList arrayList = (ArrayList) this.d;
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                b = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((ja) arrayList.get(size)).a != 8) {
                    z4 = true;
                } else if (z4) {
                    break;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i6 = size + 1;
            ka kaVar = (ka) xu4Var.b;
            rd rdVar2 = (rd) kaVar.c;
            ja jaVar2 = (ja) arrayList.get(size);
            ja jaVar3 = (ja) arrayList.get(i6);
            byte b2 = jaVar3.a;
            if (b2 == 1) {
                int i7 = jaVar2.d;
                int i8 = jaVar3.b;
                int i9 = i7 < i8 ? -1 : 0;
                int i10 = jaVar2.b;
                if (i10 < i8) {
                    i9++;
                } else {
                    jaVar2.b = i10 + jaVar3.d;
                }
                int i11 = jaVar3.b;
                if (i11 <= i7) {
                    jaVar2.d = i7 + jaVar3.d;
                }
                jaVar3.b = i11 + i9;
                arrayList.set(size, jaVar3);
                arrayList.set(i6, jaVar2);
            } else if (b2 == 2) {
                int i12 = jaVar2.b;
                int i13 = jaVar2.d;
                int i14 = jaVar3.b;
                if (i12 < i13) {
                    if (i14 == i12 && jaVar3.d == i13 - i12) {
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (i14 == i13 + 1 && jaVar3.d == i12 - i13) {
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i13 < i14) {
                    i14--;
                    jaVar3.b = i14;
                } else {
                    int i15 = jaVar3.d;
                    if (i13 < i14 + i15) {
                        jaVar3.d = i15 - 1;
                        jaVar2.a = (byte) 2;
                        jaVar2.d = 1;
                        if (jaVar3.d == 0) {
                            arrayList.remove(i6);
                            jaVar3.c = null;
                            rdVar2.r0(jaVar3);
                        }
                    }
                }
                int i16 = jaVar2.b;
                if (i16 <= i14) {
                    jaVar3.b = i14 + 1;
                } else {
                    int i17 = i14 + jaVar3.d;
                    if (i16 < i17) {
                        obj = null;
                        ja i18 = kaVar.i(null, 2, i16 + 1, i17 - i16);
                        jaVar3.d = jaVar2.b - jaVar3.b;
                        jaVar = i18;
                        if (z3) {
                            if (z2) {
                                if (jaVar != null) {
                                    int i19 = jaVar2.b;
                                    if (i19 > jaVar.b) {
                                        jaVar2.b = i19 - jaVar.d;
                                    }
                                    int i20 = jaVar2.d;
                                    if (i20 > jaVar.b) {
                                        jaVar2.d = i20 - jaVar.d;
                                    }
                                }
                                int i21 = jaVar2.b;
                                if (i21 > jaVar3.b) {
                                    jaVar2.b = i21 - jaVar3.d;
                                }
                                int i22 = jaVar2.d;
                                if (i22 > jaVar3.b) {
                                    jaVar2.d = i22 - jaVar3.d;
                                }
                            } else {
                                if (jaVar != null) {
                                    int i23 = jaVar2.b;
                                    if (i23 >= jaVar.b) {
                                        jaVar2.b = i23 - jaVar.d;
                                    }
                                    int i24 = jaVar2.d;
                                    if (i24 >= jaVar.b) {
                                        jaVar2.d = i24 - jaVar.d;
                                    }
                                }
                                int i25 = jaVar2.b;
                                if (i25 >= jaVar3.b) {
                                    jaVar2.b = i25 - jaVar3.d;
                                }
                                int i26 = jaVar2.d;
                                if (i26 >= jaVar3.b) {
                                    jaVar2.d = i26 - jaVar3.d;
                                }
                            }
                            arrayList.set(size, jaVar3);
                            if (jaVar2.b != jaVar2.d) {
                                arrayList.set(i6, jaVar2);
                            } else {
                                arrayList.remove(i6);
                            }
                            if (jaVar != null) {
                                arrayList.add(size, jaVar);
                            }
                        } else {
                            arrayList.set(size, jaVar3);
                            arrayList.remove(i6);
                            jaVar2.c = obj;
                            rdVar2.r0(jaVar2);
                        }
                    }
                }
                obj = null;
                jaVar = null;
                if (z3) {
                }
            } else if (b2 == 4) {
                int i27 = jaVar2.d;
                int i28 = jaVar3.b;
                if (i27 < i28) {
                    jaVar3.b = i28 - 1;
                } else {
                    int i29 = jaVar3.d;
                    if (i27 < i28 + i29) {
                        jaVar3.d = i29 - 1;
                        i2 = kaVar.i(jaVar3.c, 4, jaVar2.b, 1);
                        i3 = jaVar2.b;
                        i4 = jaVar3.b;
                        if (i3 > i4) {
                            jaVar3.b = i4 + 1;
                        } else {
                            int i30 = i4 + jaVar3.d;
                            if (i3 < i30) {
                                int i31 = i30 - i3;
                                i5 = kaVar.i(jaVar3.c, 4, i3 + 1, i31);
                                jaVar3.d -= i31;
                                arrayList.set(i6, jaVar2);
                                if (jaVar3.d > 0) {
                                    arrayList.set(size, jaVar3);
                                } else {
                                    arrayList.remove(size);
                                    jaVar3.c = null;
                                    rdVar2.r0(jaVar3);
                                }
                                if (i2 != null) {
                                    arrayList.add(size, i2);
                                }
                                if (i5 != null) {
                                    arrayList.add(size, i5);
                                }
                            }
                        }
                        i5 = null;
                        arrayList.set(i6, jaVar2);
                        if (jaVar3.d > 0) {
                        }
                        if (i2 != null) {
                        }
                        if (i5 != null) {
                        }
                    }
                }
                i2 = null;
                i3 = jaVar2.b;
                i4 = jaVar3.b;
                if (i3 > i4) {
                }
                i5 = null;
                arrayList.set(i6, jaVar2);
                if (jaVar3.d > 0) {
                }
                if (i2 != null) {
                }
                if (i5 != null) {
                }
            }
        }
        int size2 = arrayList.size();
        int i32 = 0;
        while (i32 < size2) {
            ja jaVar4 = (ja) arrayList.get(i32);
            byte b3 = jaVar4.a;
            if (b3 == 1) {
                j(jaVar4);
            } else if (b3 == 2) {
                int i33 = jaVar4.b;
                int i34 = jaVar4.d + i33;
                int i35 = i33;
                int i36 = 0;
                char c2 = 65535;
                while (i35 < i34) {
                    ef9 M = recyclerView.M(i35, true);
                    if (M != null) {
                    }
                    M = null;
                    if (M != null || a(i35)) {
                        if (c2 == 0) {
                            d(i(null, 2, i33, i36));
                            z = true;
                        } else {
                            z = false;
                        }
                        c = 1;
                    } else {
                        if (c2 == 1) {
                            j(i(null, 2, i33, i36));
                            z = true;
                        } else {
                            z = false;
                        }
                        c = 0;
                    }
                    if (z) {
                        i35 -= i36;
                        i34 -= i36;
                        i36 = 1;
                    } else {
                        i36++;
                    }
                    i35++;
                    c2 = c;
                }
                if (i36 != jaVar4.d) {
                    jaVar4.c = null;
                    rdVar.r0(jaVar4);
                    jaVar4 = i(null, 2, i33, i36);
                }
                if (c2 == 0) {
                    d(jaVar4);
                } else {
                    j(jaVar4);
                }
            } else if (b3 == 4) {
                int i37 = jaVar4.b;
                int i38 = jaVar4.d + i37;
                int i39 = i37;
                int i40 = 0;
                char c3 = 65535;
                while (i37 < i38) {
                    ef9 M2 = recyclerView.M(i37, true);
                    if (M2 != null) {
                    }
                    M2 = null;
                    if (M2 != null || a(i37)) {
                        if (c3 == 0) {
                            d(i(jaVar4.c, 4, i39, i40));
                            i39 = i37;
                            i40 = 0;
                        }
                        c3 = 1;
                    } else {
                        if (c3 == 1) {
                            j(i(jaVar4.c, 4, i39, i40));
                            i39 = i37;
                            i40 = 0;
                        }
                        c3 = 0;
                    }
                    i40++;
                    i37++;
                }
                if (i40 != jaVar4.d) {
                    Object obj2 = jaVar4.c;
                    jaVar4.c = null;
                    rdVar.r0(jaVar4);
                    jaVar4 = i(obj2, 4, i39, i40);
                }
                if (c3 == 0) {
                    d(jaVar4);
                } else {
                    j(jaVar4);
                }
            } else if (b3 == b) {
                j(jaVar4);
            }
            i32++;
            b = 8;
        }
        arrayList.clear();
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ja jaVar = (ja) arrayList.get(i2);
            jaVar.c = null;
            ((rd) this.c).r0(jaVar);
        }
        arrayList.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m() {
        String str;
        qkb qkbVar = qkb.e;
        if (i) {
            he9 he9Var = (he9) this.f;
            if (he9Var == null) {
                try {
                    he9 he9Var2 = new he9((byte) 10);
                    he9Var2.b = new SoftReference(new String[3]);
                    this.f = he9Var2;
                } catch (Throwable unused) {
                    i = false;
                }
            } else {
                String[] strArr = (String[]) ((SoftReference) he9Var.b).get();
                if (strArr != null) {
                    str = strArr[0];
                    if (str == null) {
                        StringBuffer stringBuffer = new StringBuffer();
                        int i2 = this.b;
                        if (i2 == -1) {
                            throw null;
                        }
                        String str2 = "";
                        if (qkbVar.c) {
                            String modifier = Modifier.toString(i2);
                            if (modifier.length() != 0) {
                                str2 = modifier.concat(" ");
                            }
                        }
                        stringBuffer.append(str2);
                        if (qkbVar.b) {
                            ((Class) this.h).getClass();
                            Class cls = (Class) this.h;
                            stringBuffer.append(qkb.a(cls.getName(), cls, qkbVar.a));
                        }
                        if (qkbVar.b) {
                            stringBuffer.append(" ");
                        }
                        ((Class) this.e).getClass();
                        Class cls2 = (Class) this.e;
                        String str3 = (String) this.d;
                        if (str3 == null) {
                            cls2.getClass();
                            str3 = ((Class) this.e).getName();
                            this.d = str3;
                        }
                        stringBuffer.append(qkb.a(str3, cls2, qkbVar.d));
                        stringBuffer.append(".");
                        ((String) this.c).getClass();
                        stringBuffer.append((String) this.c);
                        Class[] clsArr = (Class[]) this.g;
                        if (qkbVar.b) {
                            stringBuffer.append("(");
                            for (int i3 = 0; i3 < clsArr.length; i3++) {
                                if (i3 > 0) {
                                    stringBuffer.append(", ");
                                }
                                Class cls3 = clsArr[i3];
                                stringBuffer.append(qkb.a(cls3.getName(), cls3, qkbVar.a));
                            }
                            stringBuffer.append(")");
                        } else if (clsArr.length == 0) {
                            stringBuffer.append("()");
                        } else {
                            stringBuffer.append("(..)");
                        }
                        str = stringBuffer.toString();
                    }
                    if (i) {
                        he9 he9Var3 = (he9) this.f;
                        String[] strArr2 = (String[]) ((SoftReference) he9Var3.b).get();
                        if (strArr2 == null) {
                            strArr2 = new String[3];
                            he9Var3.b = new SoftReference(strArr2);
                        }
                        strArr2[0] = str;
                    }
                    return str;
                }
            }
        }
        str = null;
        if (str == null) {
        }
        if (i) {
        }
        return str;
    }

    public final int n(int i2, int i3) {
        int i4;
        int i5;
        rd rdVar = (rd) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ja jaVar = (ja) arrayList.get(size);
            byte b = jaVar.a;
            int i6 = jaVar.b;
            if (b == 8) {
                int i7 = jaVar.d;
                if (i6 < i7) {
                    i5 = i7;
                    i4 = i6;
                } else {
                    i4 = i7;
                    i5 = i6;
                }
                if (i2 < i4 || i2 > i5) {
                    if (i2 < i6) {
                        if (i3 == 1) {
                            jaVar.b = i6 + 1;
                            jaVar.d = i7 + 1;
                        } else if (i3 == 2) {
                            jaVar.b = i6 - 1;
                            jaVar.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i3 == 1) {
                        jaVar.d = i7 + 1;
                    } else if (i3 == 2) {
                        jaVar.d = i7 - 1;
                    }
                    i2++;
                } else {
                    if (i3 == 1) {
                        jaVar.b = i6 + 1;
                    } else if (i3 == 2) {
                        jaVar.b = i6 - 1;
                    }
                    i2--;
                }
            } else if (i6 <= i2) {
                if (b == 1) {
                    i2 -= jaVar.d;
                } else if (b == 2) {
                    i2 += jaVar.d;
                }
            } else if (i3 == 1) {
                jaVar.b = i6 + 1;
            } else if (i3 == 2) {
                jaVar.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ja jaVar2 = (ja) arrayList.get(size2);
            byte b2 = jaVar2.a;
            int i8 = jaVar2.d;
            if (b2 == 8) {
                if (i8 == jaVar2.b || i8 < 0) {
                    arrayList.remove(size2);
                    jaVar2.c = null;
                    rdVar.r0(jaVar2);
                }
            } else if (i8 <= 0) {
                arrayList.remove(size2);
                jaVar2.c = null;
                rdVar.r0(jaVar2);
            }
        }
        return i2;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                qkb qkbVar = qkb.e;
                return m();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ka(byte b) {
        this.a = b;
    }

    public ka() {
        this.a = (byte) 3;
        this.c = new zkc();
        this.d = new zkc();
        this.b = TLObject.FLAG_31;
    }
}
