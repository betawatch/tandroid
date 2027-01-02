// default package

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.SoftReference;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class la {
    public static boolean i = true;
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public la(vm7 vm7Var) {
        this.a = (byte) 0;
        this.c = new pe(30, (byte) 14);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = 0;
        boolean z = i21.a;
        this.f = new ArrayList();
        this.g = vm7Var;
        this.h = new se3((Object) this, (byte) 29);
    }

    public final boolean a(int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ka kaVar = (ka) arrayList.get(i3);
            byte b = kaVar.a;
            if (b != 8) {
                if (b == 1) {
                    int i4 = kaVar.b;
                    int i5 = kaVar.d + i4;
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
                if (f(kaVar.d, i3 + 1) == i2) {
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
            ((vm7) this.g).n0((ka) arrayList.get(i2));
        }
        l(arrayList);
        this.b = 0;
    }

    public final void c() {
        vm7 vm7Var = (vm7) this.g;
        b();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ka kaVar = (ka) arrayList.get(i2);
            byte b = kaVar.a;
            if (b == 1) {
                vm7Var.n0(kaVar);
                vm7Var.w0(kaVar.b, kaVar.d);
            } else if (b == 2) {
                vm7Var.n0(kaVar);
                int i3 = kaVar.b;
                int i4 = kaVar.d;
                RecyclerView recyclerView = (RecyclerView) vm7Var.b;
                recyclerView.j0(i3, i4, true);
                recyclerView.B0 = true;
                recyclerView.y0.c += i4;
            } else if (b == 4) {
                vm7Var.n0(kaVar);
                vm7Var.v0(kaVar.b, kaVar.d, kaVar.c);
            } else if (b == 8) {
                vm7Var.n0(kaVar);
                vm7Var.A0(kaVar.b, kaVar.d);
            }
        }
        l(arrayList);
        this.b = 0;
    }

    public final void d(ka kaVar) {
        int i2;
        pe peVar = (pe) this.c;
        byte b = kaVar.a;
        if (b == 1 || b == 8) {
            ld6.l("should not dispatch add or move for pre layout");
            return;
        }
        int n = n(kaVar.b, b);
        int i3 = kaVar.b;
        byte b2 = kaVar.a;
        if (b2 == 2) {
            i2 = 0;
        } else {
            if (b2 != 4) {
                ld6.i(kaVar, "op should be remove or update.");
                return;
            }
            i2 = 1;
        }
        int i4 = 1;
        for (int i5 = 1; i5 < kaVar.d; i5++) {
            int n2 = n((i2 * i5) + kaVar.b, kaVar.a);
            byte b3 = kaVar.a;
            if (b3 == 2 ? n2 != n : !(b3 == 4 && n2 == n + 1)) {
                ka i6 = i(kaVar.c, b3, n, i4);
                e(i6, i3);
                i6.c = null;
                peVar.U0(i6);
                if (kaVar.a == 4) {
                    i3 += i4;
                }
                i4 = 1;
                n = n2;
            } else {
                i4++;
            }
        }
        Object obj = kaVar.c;
        kaVar.c = null;
        peVar.U0(kaVar);
        if (i4 > 0) {
            ka i7 = i(obj, kaVar.a, n, i4);
            e(i7, i3);
            i7.c = null;
            peVar.U0(i7);
        }
    }

    public final void e(ka kaVar, int i2) {
        vm7 vm7Var = (vm7) this.g;
        vm7Var.n0(kaVar);
        byte b = kaVar.a;
        if (b != 2) {
            if (b == 4) {
                vm7Var.v0(i2, kaVar.d, kaVar.c);
                return;
            } else {
                ld6.l("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = kaVar.d;
        RecyclerView recyclerView = (RecyclerView) vm7Var.b;
        recyclerView.j0(i2, i3, true);
        recyclerView.B0 = true;
        recyclerView.y0.c += i3;
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        while (i3 < size) {
            ka kaVar = (ka) arrayList.get(i3);
            byte b = kaVar.a;
            int i4 = kaVar.b;
            if (b == 8) {
                if (i4 == i2) {
                    i2 = kaVar.d;
                } else {
                    if (i4 < i2) {
                        i2--;
                    }
                    if (kaVar.d <= i2) {
                        i2++;
                    }
                }
            } else if (i4 > i2) {
                continue;
            } else if (b == 2) {
                int i5 = kaVar.d;
                if (i2 < i4 + i5) {
                    return -1;
                }
                i2 -= i5;
            } else if (b == 1) {
                i2 += kaVar.d;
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
    public final ka i(Object obj, int i2, int i3, int i4) {
        ka kaVar = (ka) ((pe) this.c).g();
        if (kaVar != null) {
            kaVar.a = i2;
            kaVar.b = i3;
            kaVar.d = i4;
            kaVar.c = obj;
            return kaVar;
        }
        ka kaVar2 = new ka();
        kaVar2.a = i2;
        kaVar2.b = i3;
        kaVar2.d = i4;
        kaVar2.c = obj;
        return kaVar2;
    }

    public final void j(ka kaVar) {
        vm7 vm7Var = (vm7) this.g;
        ((ArrayList) this.e).add(kaVar);
        byte b = kaVar.a;
        if (b == 1) {
            vm7Var.w0(kaVar.b, kaVar.d);
            return;
        }
        if (b == 2) {
            int i2 = kaVar.b;
            int i3 = kaVar.d;
            RecyclerView recyclerView = (RecyclerView) vm7Var.b;
            recyclerView.j0(i2, i3, false);
            recyclerView.B0 = true;
            return;
        }
        if (b == 4) {
            vm7Var.v0(kaVar.b, kaVar.d, kaVar.c);
        } else if (b == 8) {
            vm7Var.A0(kaVar.b, kaVar.d);
        } else {
            ld6.i(kaVar, "Unknown update op type for ");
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
        ka i2;
        int i3;
        int i4;
        ka i5;
        boolean z2;
        boolean z3;
        Object obj;
        ka kaVar;
        pe peVar = (pe) this.c;
        RecyclerView recyclerView = (RecyclerView) ((vm7) this.g).b;
        se3 se3Var = (se3) this.h;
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
                if (((ka) arrayList.get(size)).a != 8) {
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
            la laVar = (la) se3Var.b;
            pe peVar2 = (pe) laVar.c;
            ka kaVar2 = (ka) arrayList.get(size);
            ka kaVar3 = (ka) arrayList.get(i6);
            byte b2 = kaVar3.a;
            if (b2 == 1) {
                int i7 = kaVar2.d;
                int i8 = kaVar3.b;
                int i9 = i7 < i8 ? -1 : 0;
                int i10 = kaVar2.b;
                if (i10 < i8) {
                    i9++;
                } else {
                    kaVar2.b = i10 + kaVar3.d;
                }
                int i11 = kaVar3.b;
                if (i11 <= i7) {
                    kaVar2.d = i7 + kaVar3.d;
                }
                kaVar3.b = i11 + i9;
                arrayList.set(size, kaVar3);
                arrayList.set(i6, kaVar2);
            } else if (b2 == 2) {
                int i12 = kaVar2.b;
                int i13 = kaVar2.d;
                int i14 = kaVar3.b;
                if (i12 < i13) {
                    if (i14 == i12 && kaVar3.d == i13 - i12) {
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (i14 == i13 + 1 && kaVar3.d == i12 - i13) {
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i13 < i14) {
                    i14--;
                    kaVar3.b = i14;
                } else {
                    int i15 = kaVar3.d;
                    if (i13 < i14 + i15) {
                        kaVar3.d = i15 - 1;
                        kaVar2.a = (byte) 2;
                        kaVar2.d = 1;
                        if (kaVar3.d == 0) {
                            arrayList.remove(i6);
                            kaVar3.c = null;
                            peVar2.U0(kaVar3);
                        }
                    }
                }
                int i16 = kaVar2.b;
                if (i16 <= i14) {
                    kaVar3.b = i14 + 1;
                } else {
                    int i17 = i14 + kaVar3.d;
                    if (i16 < i17) {
                        obj = null;
                        ka i18 = laVar.i(null, 2, i16 + 1, i17 - i16);
                        kaVar3.d = kaVar2.b - kaVar3.b;
                        kaVar = i18;
                        if (z3) {
                            if (z2) {
                                if (kaVar != null) {
                                    int i19 = kaVar2.b;
                                    if (i19 > kaVar.b) {
                                        kaVar2.b = i19 - kaVar.d;
                                    }
                                    int i20 = kaVar2.d;
                                    if (i20 > kaVar.b) {
                                        kaVar2.d = i20 - kaVar.d;
                                    }
                                }
                                int i21 = kaVar2.b;
                                if (i21 > kaVar3.b) {
                                    kaVar2.b = i21 - kaVar3.d;
                                }
                                int i22 = kaVar2.d;
                                if (i22 > kaVar3.b) {
                                    kaVar2.d = i22 - kaVar3.d;
                                }
                            } else {
                                if (kaVar != null) {
                                    int i23 = kaVar2.b;
                                    if (i23 >= kaVar.b) {
                                        kaVar2.b = i23 - kaVar.d;
                                    }
                                    int i24 = kaVar2.d;
                                    if (i24 >= kaVar.b) {
                                        kaVar2.d = i24 - kaVar.d;
                                    }
                                }
                                int i25 = kaVar2.b;
                                if (i25 >= kaVar3.b) {
                                    kaVar2.b = i25 - kaVar3.d;
                                }
                                int i26 = kaVar2.d;
                                if (i26 >= kaVar3.b) {
                                    kaVar2.d = i26 - kaVar3.d;
                                }
                            }
                            arrayList.set(size, kaVar3);
                            if (kaVar2.b != kaVar2.d) {
                                arrayList.set(i6, kaVar2);
                            } else {
                                arrayList.remove(i6);
                            }
                            if (kaVar != null) {
                                arrayList.add(size, kaVar);
                            }
                        } else {
                            arrayList.set(size, kaVar3);
                            arrayList.remove(i6);
                            kaVar2.c = obj;
                            peVar2.U0(kaVar2);
                        }
                    }
                }
                obj = null;
                kaVar = null;
                if (z3) {
                }
            } else if (b2 == 4) {
                int i27 = kaVar2.d;
                int i28 = kaVar3.b;
                if (i27 < i28) {
                    kaVar3.b = i28 - 1;
                } else {
                    int i29 = kaVar3.d;
                    if (i27 < i28 + i29) {
                        kaVar3.d = i29 - 1;
                        i2 = laVar.i(kaVar3.c, 4, kaVar2.b, 1);
                        i3 = kaVar2.b;
                        i4 = kaVar3.b;
                        if (i3 > i4) {
                            kaVar3.b = i4 + 1;
                        } else {
                            int i30 = i4 + kaVar3.d;
                            if (i3 < i30) {
                                int i31 = i30 - i3;
                                i5 = laVar.i(kaVar3.c, 4, i3 + 1, i31);
                                kaVar3.d -= i31;
                                arrayList.set(i6, kaVar2);
                                if (kaVar3.d > 0) {
                                    arrayList.set(size, kaVar3);
                                } else {
                                    arrayList.remove(size);
                                    kaVar3.c = null;
                                    peVar2.U0(kaVar3);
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
                        arrayList.set(i6, kaVar2);
                        if (kaVar3.d > 0) {
                        }
                        if (i2 != null) {
                        }
                        if (i5 != null) {
                        }
                    }
                }
                i2 = null;
                i3 = kaVar2.b;
                i4 = kaVar3.b;
                if (i3 > i4) {
                }
                i5 = null;
                arrayList.set(i6, kaVar2);
                if (kaVar3.d > 0) {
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
            ka kaVar4 = (ka) arrayList.get(i32);
            byte b3 = kaVar4.a;
            if (b3 == 1) {
                j(kaVar4);
            } else if (b3 == 2) {
                int i33 = kaVar4.b;
                int i34 = kaVar4.d + i33;
                int i35 = i33;
                int i36 = 0;
                char c2 = 65535;
                while (i35 < i34) {
                    z89 O = recyclerView.O(i35, true);
                    if (O != null) {
                    }
                    O = null;
                    if (O != null || a(i35)) {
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
                if (i36 != kaVar4.d) {
                    kaVar4.c = null;
                    peVar.U0(kaVar4);
                    kaVar4 = i(null, 2, i33, i36);
                }
                if (c2 == 0) {
                    d(kaVar4);
                } else {
                    j(kaVar4);
                }
            } else if (b3 == 4) {
                int i37 = kaVar4.b;
                int i38 = kaVar4.d + i37;
                int i39 = i37;
                int i40 = 0;
                char c3 = 65535;
                while (i37 < i38) {
                    z89 O2 = recyclerView.O(i37, true);
                    if (O2 != null) {
                    }
                    O2 = null;
                    if (O2 != null || a(i37)) {
                        if (c3 == 0) {
                            d(i(kaVar4.c, 4, i39, i40));
                            i39 = i37;
                            i40 = 0;
                        }
                        c3 = 1;
                    } else {
                        if (c3 == 1) {
                            j(i(kaVar4.c, 4, i39, i40));
                            i39 = i37;
                            i40 = 0;
                        }
                        c3 = 0;
                    }
                    i40++;
                    i37++;
                }
                if (i40 != kaVar4.d) {
                    Object obj2 = kaVar4.c;
                    kaVar4.c = null;
                    peVar.U0(kaVar4);
                    kaVar4 = i(obj2, 4, i39, i40);
                }
                if (c3 == 0) {
                    d(kaVar4);
                } else {
                    j(kaVar4);
                }
            } else if (b3 == b) {
                j(kaVar4);
            }
            i32++;
            b = 8;
        }
        arrayList.clear();
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ka kaVar = (ka) arrayList.get(i2);
            kaVar.c = null;
            ((pe) this.c).U0(kaVar);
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
        lab labVar = lab.e;
        if (i) {
            i88 i88Var = (i88) this.f;
            if (i88Var == null) {
                try {
                    i88 i88Var2 = new i88((byte) 25);
                    i88Var2.b = new SoftReference(new String[3]);
                    this.f = i88Var2;
                } catch (Throwable unused) {
                    i = false;
                }
            } else {
                String[] strArr = (String[]) ((SoftReference) i88Var.b).get();
                if (strArr != null) {
                    str = strArr[0];
                    if (str == null) {
                        StringBuffer stringBuffer = new StringBuffer();
                        int i2 = this.b;
                        if (i2 == -1) {
                            throw null;
                        }
                        String str2 = "";
                        if (labVar.c) {
                            String modifier = Modifier.toString(i2);
                            if (modifier.length() != 0) {
                                str2 = modifier.concat(" ");
                            }
                        }
                        stringBuffer.append(str2);
                        if (labVar.b) {
                            ((Class) this.h).getClass();
                            Class cls = (Class) this.h;
                            stringBuffer.append(lab.a(cls.getName(), cls, labVar.a));
                        }
                        if (labVar.b) {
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
                        stringBuffer.append(lab.a(str3, cls2, labVar.d));
                        stringBuffer.append(".");
                        ((String) this.c).getClass();
                        stringBuffer.append((String) this.c);
                        Class[] clsArr = (Class[]) this.g;
                        if (labVar.b) {
                            stringBuffer.append("(");
                            for (int i3 = 0; i3 < clsArr.length; i3++) {
                                if (i3 > 0) {
                                    stringBuffer.append(", ");
                                }
                                Class cls3 = clsArr[i3];
                                stringBuffer.append(lab.a(cls3.getName(), cls3, labVar.a));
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
                        i88 i88Var3 = (i88) this.f;
                        String[] strArr2 = (String[]) ((SoftReference) i88Var3.b).get();
                        if (strArr2 == null) {
                            strArr2 = new String[3];
                            i88Var3.b = new SoftReference(strArr2);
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
        pe peVar = (pe) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ka kaVar = (ka) arrayList.get(size);
            byte b = kaVar.a;
            int i6 = kaVar.b;
            if (b == 8) {
                int i7 = kaVar.d;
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
                            kaVar.b = i6 + 1;
                            kaVar.d = i7 + 1;
                        } else if (i3 == 2) {
                            kaVar.b = i6 - 1;
                            kaVar.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i3 == 1) {
                        kaVar.d = i7 + 1;
                    } else if (i3 == 2) {
                        kaVar.d = i7 - 1;
                    }
                    i2++;
                } else {
                    if (i3 == 1) {
                        kaVar.b = i6 + 1;
                    } else if (i3 == 2) {
                        kaVar.b = i6 - 1;
                    }
                    i2--;
                }
            } else if (i6 <= i2) {
                if (b == 1) {
                    i2 -= kaVar.d;
                } else if (b == 2) {
                    i2 += kaVar.d;
                }
            } else if (i3 == 1) {
                kaVar.b = i6 + 1;
            } else if (i3 == 2) {
                kaVar.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ka kaVar2 = (ka) arrayList.get(size2);
            byte b2 = kaVar2.a;
            int i8 = kaVar2.d;
            if (b2 == 8) {
                if (i8 == kaVar2.b || i8 < 0) {
                    arrayList.remove(size2);
                    kaVar2.c = null;
                    peVar.U0(kaVar2);
                }
            } else if (i8 <= 0) {
                arrayList.remove(size2);
                kaVar2.c = null;
                peVar.U0(kaVar2);
            }
        }
        return i2;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                lab labVar = lab.e;
                return m();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ la(byte b) {
        this.a = b;
    }

    public la() {
        this.a = (byte) 3;
        this.c = new kkf();
        this.d = new kkf();
        this.b = TLObject.FLAG_31;
    }
}
