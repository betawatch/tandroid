// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ew9 extends ix2 implements uo4 {
    public final uo4 a;
    public final ux2 b;
    public final int c;
    public ux2 d;
    public hx2 e;

    public ew9(uo4 uo4Var, ux2 ux2Var) {
        super(eq2.c, c44.a);
        this.a = uo4Var;
        this.b = ux2Var;
        this.c = ((Number) ux2Var.fold(0, new gn2((byte) 5))).intValue();
    }

    @Override // uo4
    public final Object c(Object obj, hx2 hx2Var) {
        try {
            Object d = d(hx2Var, obj);
            return d == dy2.a ? d : fgf.a;
        } catch (Throwable th) {
            this.d = new us3(hx2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(hx2 hx2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        ux2 context = hx2Var.getContext();
        s1i.a(context);
        ux2 ux2Var = this.d;
        if (ux2Var != context) {
            int i = 0;
            if (ux2Var instanceof us3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((us3) ux2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                o86 o86Var = new o86(str2);
                if (o86Var.hasNext()) {
                    Object next = o86Var.next();
                    if (o86Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (o86Var.hasNext()) {
                            arrayList.add(o86Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = am2.a(next);
                    }
                } else {
                    list = f44.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!zfb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(bm2.c(arrayList2, 10));
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    String str3 = (String) obj3;
                    int length = str3.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            i3 = -1;
                            break;
                        }
                        char charAt = str3.charAt(i3);
                        if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 == -1) {
                        i3 = str3.length();
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    comparable = (Comparable) it.next();
                    while (it.hasNext()) {
                        Comparable comparable2 = (Comparable) it.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int intValue = num != null ? num.intValue() : 0;
                int length2 = str2.length();
                list.size();
                int size2 = list.size() - 1;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list2) {
                    int i4 = i + 1;
                    if (i < 0) {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                    String str4 = (String) obj4;
                    if ((i != 0 && i != size2) || !zfb.h(str4)) {
                        str4.getClass();
                        if (intValue >= 0) {
                            int length3 = str4.length();
                            if (intValue <= length3) {
                                length3 = intValue;
                            }
                            str = str4.substring(length3);
                            if (str == null) {
                                arrayList4.add(str);
                            }
                            i = i4;
                        } else {
                            qba.n(of4.q(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                zl2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new vu4() { // from class: hw9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // vu4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    sx2 sx2Var = (sx2) obj6;
                    tx2 key = sx2Var.getKey();
                    sx2 sx2Var2 = ew9.this.b.get(key);
                    if (key != fk7.c) {
                        if (sx2Var != sx2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        xy5 xy5Var = (xy5) sx2Var2;
                        xy5 xy5Var2 = (xy5) sx2Var;
                        while (true) {
                            if (xy5Var2 != null) {
                                if (xy5Var2 == xy5Var || !(xy5Var2 instanceof ky9)) {
                                    break;
                                }
                                fh2 fh2Var = (fh2) jy.a.getObjectVolatile((ky9) xy5Var2, lz5.a);
                                xy5Var2 = fh2Var != null ? fh2Var.getParent() : null;
                            } else {
                                xy5Var2 = null;
                                break;
                            }
                        }
                        if (xy5Var2 != xy5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + xy5Var2 + ", expected child of " + xy5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = hx2Var;
        xu4 xu4Var = gw9.a;
        uo4 uo4Var = this.a;
        uo4Var.getClass();
        Object a = xu4Var.a(uo4Var, obj, this);
        if (!lv5.a(a, dy2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // ih0, ey2
    public final ey2 getCallerFrame() {
        hx2 hx2Var = this.e;
        if (hx2Var instanceof ey2) {
            return (ey2) hx2Var;
        }
        return null;
    }

    @Override // ix2, hx2
    public final ux2 getContext() {
        ux2 ux2Var = this.d;
        return ux2Var == null ? c44.a : ux2Var;
    }

    @Override // ih0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        Throwable a = pi9.a(obj);
        if (a != null) {
            this.d = new us3(getContext(), a);
        }
        hx2 hx2Var = this.e;
        if (hx2Var != null) {
            hx2Var.resumeWith(obj);
        }
        return dy2.a;
    }
}
