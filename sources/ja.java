// default package

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.SoftReference;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ja {
    public static boolean i = true;
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ja(q19 q19Var) {
        this.a = (byte) 0;
        this.c = new ne(30, (byte) 11);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = 0;
        boolean z = y21.a;
        this.f = new ArrayList();
        this.g = q19Var;
        this.h = new p77((Object) this, (byte) 3);
    }

    public final boolean a(int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ia iaVar = (ia) arrayList.get(i3);
            byte b = iaVar.a;
            if (b != 8) {
                if (b == 1) {
                    int i4 = iaVar.b;
                    int i5 = iaVar.d + i4;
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
                if (f(iaVar.d, i3 + 1) == i2) {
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
            ((q19) this.g).x0((ia) arrayList.get(i2));
        }
        l(arrayList);
        this.b = 0;
    }

    public final void c() {
        q19 q19Var = (q19) this.g;
        b();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ia iaVar = (ia) arrayList.get(i2);
            byte b = iaVar.a;
            if (b == 1) {
                q19Var.x0(iaVar);
                q19Var.C0(iaVar.b, iaVar.d);
            } else if (b == 2) {
                q19Var.x0(iaVar);
                int i3 = iaVar.b;
                int i4 = iaVar.d;
                RecyclerView recyclerView = (RecyclerView) q19Var.b;
                recyclerView.j0(i3, i4, true);
                recyclerView.B0 = true;
                recyclerView.y0.c += i4;
            } else if (b == 4) {
                q19Var.x0(iaVar);
                q19Var.B0(iaVar.b, iaVar.d, iaVar.c);
            } else if (b == 8) {
                q19Var.x0(iaVar);
                q19Var.G0(iaVar.b, iaVar.d);
            }
        }
        l(arrayList);
        this.b = 0;
    }

    public final void d(ia iaVar) {
        int i2;
        ne neVar = (ne) this.c;
        byte b = iaVar.a;
        if (b == 1 || b == 8) {
            ji6.l("should not dispatch add or move for pre layout");
            return;
        }
        int n = n(iaVar.b, b);
        int i3 = iaVar.b;
        byte b2 = iaVar.a;
        if (b2 == 2) {
            i2 = 0;
        } else {
            if (b2 != 4) {
                ji6.j(iaVar, "op should be remove or update.");
                return;
            }
            i2 = 1;
        }
        int i4 = 1;
        for (int i5 = 1; i5 < iaVar.d; i5++) {
            int n2 = n((i2 * i5) + iaVar.b, iaVar.a);
            byte b3 = iaVar.a;
            if (b3 == 2 ? n2 != n : !(b3 == 4 && n2 == n + 1)) {
                ia i6 = i(iaVar.c, b3, n, i4);
                e(i6, i3);
                i6.c = null;
                neVar.T(i6);
                if (iaVar.a == 4) {
                    i3 += i4;
                }
                i4 = 1;
                n = n2;
            } else {
                i4++;
            }
        }
        Object obj = iaVar.c;
        iaVar.c = null;
        neVar.T(iaVar);
        if (i4 > 0) {
            ia i7 = i(obj, iaVar.a, n, i4);
            e(i7, i3);
            i7.c = null;
            neVar.T(i7);
        }
    }

    public final void e(ia iaVar, int i2) {
        q19 q19Var = (q19) this.g;
        q19Var.x0(iaVar);
        byte b = iaVar.a;
        if (b != 2) {
            if (b == 4) {
                q19Var.B0(i2, iaVar.d, iaVar.c);
                return;
            } else {
                ji6.l("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = iaVar.d;
        RecyclerView recyclerView = (RecyclerView) q19Var.b;
        recyclerView.j0(i2, i3, true);
        recyclerView.B0 = true;
        recyclerView.y0.c += i3;
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        while (i3 < size) {
            ia iaVar = (ia) arrayList.get(i3);
            byte b = iaVar.a;
            int i4 = iaVar.b;
            if (b == 8) {
                if (i4 == i2) {
                    i2 = iaVar.d;
                } else {
                    if (i4 < i2) {
                        i2--;
                    }
                    if (iaVar.d <= i2) {
                        i2++;
                    }
                }
            } else if (i4 > i2) {
                continue;
            } else if (b == 2) {
                int i5 = iaVar.d;
                if (i2 < i4 + i5) {
                    return -1;
                }
                i2 -= i5;
            } else if (b == 1) {
                i2 += iaVar.d;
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
    public final ia i(Object obj, int i2, int i3, int i4) {
        ia iaVar = (ia) ((ne) this.c).c();
        if (iaVar != null) {
            iaVar.a = i2;
            iaVar.b = i3;
            iaVar.d = i4;
            iaVar.c = obj;
            return iaVar;
        }
        ia iaVar2 = new ia();
        iaVar2.a = i2;
        iaVar2.b = i3;
        iaVar2.d = i4;
        iaVar2.c = obj;
        return iaVar2;
    }

    public final void j(ia iaVar) {
        q19 q19Var = (q19) this.g;
        ((ArrayList) this.e).add(iaVar);
        byte b = iaVar.a;
        if (b == 1) {
            q19Var.C0(iaVar.b, iaVar.d);
            return;
        }
        if (b == 2) {
            int i2 = iaVar.b;
            int i3 = iaVar.d;
            RecyclerView recyclerView = (RecyclerView) q19Var.b;
            recyclerView.j0(i2, i3, false);
            recyclerView.B0 = true;
            return;
        }
        if (b == 4) {
            q19Var.B0(iaVar.b, iaVar.d, iaVar.c);
        } else if (b == 8) {
            q19Var.G0(iaVar.b, iaVar.d);
        } else {
            ji6.j(iaVar, "Unknown update op type for ");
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
        ia i2;
        int i3;
        int i4;
        ia i5;
        boolean z2;
        boolean z3;
        Object obj;
        ia iaVar;
        ne neVar = (ne) this.c;
        RecyclerView recyclerView = (RecyclerView) ((q19) this.g).b;
        p77 p77Var = (p77) this.h;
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
                if (((ia) arrayList.get(size)).a != 8) {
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
            ja jaVar = (ja) p77Var.b;
            ne neVar2 = (ne) jaVar.c;
            ia iaVar2 = (ia) arrayList.get(size);
            ia iaVar3 = (ia) arrayList.get(i6);
            byte b2 = iaVar3.a;
            if (b2 == 1) {
                int i7 = iaVar2.d;
                int i8 = iaVar3.b;
                int i9 = i7 < i8 ? -1 : 0;
                int i10 = iaVar2.b;
                if (i10 < i8) {
                    i9++;
                } else {
                    iaVar2.b = i10 + iaVar3.d;
                }
                int i11 = iaVar3.b;
                if (i11 <= i7) {
                    iaVar2.d = i7 + iaVar3.d;
                }
                iaVar3.b = i11 + i9;
                arrayList.set(size, iaVar3);
                arrayList.set(i6, iaVar2);
            } else if (b2 == 2) {
                int i12 = iaVar2.b;
                int i13 = iaVar2.d;
                int i14 = iaVar3.b;
                if (i12 < i13) {
                    if (i14 == i12 && iaVar3.d == i13 - i12) {
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (i14 == i13 + 1 && iaVar3.d == i12 - i13) {
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i13 < i14) {
                    i14--;
                    iaVar3.b = i14;
                } else {
                    int i15 = iaVar3.d;
                    if (i13 < i14 + i15) {
                        iaVar3.d = i15 - 1;
                        iaVar2.a = (byte) 2;
                        iaVar2.d = 1;
                        if (iaVar3.d == 0) {
                            arrayList.remove(i6);
                            iaVar3.c = null;
                            neVar2.T(iaVar3);
                        }
                    }
                }
                int i16 = iaVar2.b;
                if (i16 <= i14) {
                    iaVar3.b = i14 + 1;
                } else {
                    int i17 = i14 + iaVar3.d;
                    if (i16 < i17) {
                        obj = null;
                        ia i18 = jaVar.i(null, 2, i16 + 1, i17 - i16);
                        iaVar3.d = iaVar2.b - iaVar3.b;
                        iaVar = i18;
                        if (z3) {
                            if (z2) {
                                if (iaVar != null) {
                                    int i19 = iaVar2.b;
                                    if (i19 > iaVar.b) {
                                        iaVar2.b = i19 - iaVar.d;
                                    }
                                    int i20 = iaVar2.d;
                                    if (i20 > iaVar.b) {
                                        iaVar2.d = i20 - iaVar.d;
                                    }
                                }
                                int i21 = iaVar2.b;
                                if (i21 > iaVar3.b) {
                                    iaVar2.b = i21 - iaVar3.d;
                                }
                                int i22 = iaVar2.d;
                                if (i22 > iaVar3.b) {
                                    iaVar2.d = i22 - iaVar3.d;
                                }
                            } else {
                                if (iaVar != null) {
                                    int i23 = iaVar2.b;
                                    if (i23 >= iaVar.b) {
                                        iaVar2.b = i23 - iaVar.d;
                                    }
                                    int i24 = iaVar2.d;
                                    if (i24 >= iaVar.b) {
                                        iaVar2.d = i24 - iaVar.d;
                                    }
                                }
                                int i25 = iaVar2.b;
                                if (i25 >= iaVar3.b) {
                                    iaVar2.b = i25 - iaVar3.d;
                                }
                                int i26 = iaVar2.d;
                                if (i26 >= iaVar3.b) {
                                    iaVar2.d = i26 - iaVar3.d;
                                }
                            }
                            arrayList.set(size, iaVar3);
                            if (iaVar2.b != iaVar2.d) {
                                arrayList.set(i6, iaVar2);
                            } else {
                                arrayList.remove(i6);
                            }
                            if (iaVar != null) {
                                arrayList.add(size, iaVar);
                            }
                        } else {
                            arrayList.set(size, iaVar3);
                            arrayList.remove(i6);
                            iaVar2.c = obj;
                            neVar2.T(iaVar2);
                        }
                    }
                }
                obj = null;
                iaVar = null;
                if (z3) {
                }
            } else if (b2 == 4) {
                int i27 = iaVar2.d;
                int i28 = iaVar3.b;
                if (i27 < i28) {
                    iaVar3.b = i28 - 1;
                } else {
                    int i29 = iaVar3.d;
                    if (i27 < i28 + i29) {
                        iaVar3.d = i29 - 1;
                        i2 = jaVar.i(iaVar3.c, 4, iaVar2.b, 1);
                        i3 = iaVar2.b;
                        i4 = iaVar3.b;
                        if (i3 > i4) {
                            iaVar3.b = i4 + 1;
                        } else {
                            int i30 = i4 + iaVar3.d;
                            if (i3 < i30) {
                                int i31 = i30 - i3;
                                i5 = jaVar.i(iaVar3.c, 4, i3 + 1, i31);
                                iaVar3.d -= i31;
                                arrayList.set(i6, iaVar2);
                                if (iaVar3.d > 0) {
                                    arrayList.set(size, iaVar3);
                                } else {
                                    arrayList.remove(size);
                                    iaVar3.c = null;
                                    neVar2.T(iaVar3);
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
                        arrayList.set(i6, iaVar2);
                        if (iaVar3.d > 0) {
                        }
                        if (i2 != null) {
                        }
                        if (i5 != null) {
                        }
                    }
                }
                i2 = null;
                i3 = iaVar2.b;
                i4 = iaVar3.b;
                if (i3 > i4) {
                }
                i5 = null;
                arrayList.set(i6, iaVar2);
                if (iaVar3.d > 0) {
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
            ia iaVar4 = (ia) arrayList.get(i32);
            byte b3 = iaVar4.a;
            if (b3 == 1) {
                j(iaVar4);
            } else if (b3 == 2) {
                int i33 = iaVar4.b;
                int i34 = iaVar4.d + i33;
                int i35 = i33;
                int i36 = 0;
                char c2 = 65535;
                while (i35 < i34) {
                    kg9 O = recyclerView.O(i35, true);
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
                if (i36 != iaVar4.d) {
                    iaVar4.c = null;
                    neVar.T(iaVar4);
                    iaVar4 = i(null, 2, i33, i36);
                }
                if (c2 == 0) {
                    d(iaVar4);
                } else {
                    j(iaVar4);
                }
            } else if (b3 == 4) {
                int i37 = iaVar4.b;
                int i38 = iaVar4.d + i37;
                int i39 = i37;
                int i40 = 0;
                char c3 = 65535;
                while (i37 < i38) {
                    kg9 O2 = recyclerView.O(i37, true);
                    if (O2 != null) {
                    }
                    O2 = null;
                    if (O2 != null || a(i37)) {
                        if (c3 == 0) {
                            d(i(iaVar4.c, 4, i39, i40));
                            i39 = i37;
                            i40 = 0;
                        }
                        c3 = 1;
                    } else {
                        if (c3 == 1) {
                            j(i(iaVar4.c, 4, i39, i40));
                            i39 = i37;
                            i40 = 0;
                        }
                        c3 = 0;
                    }
                    i40++;
                    i37++;
                }
                if (i40 != iaVar4.d) {
                    Object obj2 = iaVar4.c;
                    iaVar4.c = null;
                    neVar.T(iaVar4);
                    iaVar4 = i(obj2, 4, i39, i40);
                }
                if (c3 == 0) {
                    d(iaVar4);
                } else {
                    j(iaVar4);
                }
            } else if (b3 == b) {
                j(iaVar4);
            }
            i32++;
            b = 8;
        }
        arrayList.clear();
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ia iaVar = (ia) arrayList.get(i2);
            iaVar.c = null;
            ((ne) this.c).T(iaVar);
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
        dlb dlbVar = dlb.e;
        boolean z = false;
        if (i) {
            f98 f98Var = (f98) this.f;
            if (f98Var == null) {
                try {
                    f98 f98Var2 = new f98((byte) 25, z);
                    f98Var2.b = new SoftReference(new String[3]);
                    this.f = f98Var2;
                } catch (Throwable unused) {
                    i = false;
                }
            } else {
                String[] strArr = (String[]) ((SoftReference) f98Var.b).get();
                if (strArr != null) {
                    str = strArr[0];
                    if (str == null) {
                        StringBuffer stringBuffer = new StringBuffer();
                        int i2 = this.b;
                        if (i2 == -1) {
                            throw null;
                        }
                        String str2 = "";
                        if (dlbVar.c) {
                            String modifier = Modifier.toString(i2);
                            if (modifier.length() != 0) {
                                str2 = modifier.concat(" ");
                            }
                        }
                        stringBuffer.append(str2);
                        if (dlbVar.b) {
                            ((Class) this.h).getClass();
                            Class cls = (Class) this.h;
                            stringBuffer.append(dlb.a(cls.getName(), cls, dlbVar.a));
                        }
                        if (dlbVar.b) {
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
                        stringBuffer.append(dlb.a(str3, cls2, dlbVar.d));
                        stringBuffer.append(".");
                        ((String) this.c).getClass();
                        stringBuffer.append((String) this.c);
                        Class[] clsArr = (Class[]) this.g;
                        if (dlbVar.b) {
                            stringBuffer.append("(");
                            for (int i3 = 0; i3 < clsArr.length; i3++) {
                                if (i3 > 0) {
                                    stringBuffer.append(", ");
                                }
                                Class cls3 = clsArr[i3];
                                stringBuffer.append(dlb.a(cls3.getName(), cls3, dlbVar.a));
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
                        f98 f98Var3 = (f98) this.f;
                        String[] strArr2 = (String[]) ((SoftReference) f98Var3.b).get();
                        if (strArr2 == null) {
                            strArr2 = new String[3];
                            f98Var3.b = new SoftReference(strArr2);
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
        ne neVar = (ne) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ia iaVar = (ia) arrayList.get(size);
            byte b = iaVar.a;
            int i6 = iaVar.b;
            if (b == 8) {
                int i7 = iaVar.d;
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
                            iaVar.b = i6 + 1;
                            iaVar.d = i7 + 1;
                        } else if (i3 == 2) {
                            iaVar.b = i6 - 1;
                            iaVar.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i3 == 1) {
                        iaVar.d = i7 + 1;
                    } else if (i3 == 2) {
                        iaVar.d = i7 - 1;
                    }
                    i2++;
                } else {
                    if (i3 == 1) {
                        iaVar.b = i6 + 1;
                    } else if (i3 == 2) {
                        iaVar.b = i6 - 1;
                    }
                    i2--;
                }
            } else if (i6 <= i2) {
                if (b == 1) {
                    i2 -= iaVar.d;
                } else if (b == 2) {
                    i2 += iaVar.d;
                }
            } else if (i3 == 1) {
                iaVar.b = i6 + 1;
            } else if (i3 == 2) {
                iaVar.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ia iaVar2 = (ia) arrayList.get(size2);
            byte b2 = iaVar2.a;
            int i8 = iaVar2.d;
            if (b2 == 8) {
                if (i8 == iaVar2.b || i8 < 0) {
                    arrayList.remove(size2);
                    iaVar2.c = null;
                    neVar.T(iaVar2);
                }
            } else if (i8 <= 0) {
                arrayList.remove(size2);
                iaVar2.c = null;
                neVar.T(iaVar2);
            }
        }
        return i2;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                dlb dlbVar = dlb.e;
                return m();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ja(byte b) {
        this.a = b;
    }

    public ja() {
        this.a = (byte) 3;
        this.c = new q8f();
        this.d = new q8f();
        this.b = TLObject.FLAG_31;
    }
}
