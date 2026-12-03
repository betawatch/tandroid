// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qx9 extends yy2 implements hp4 {
    public final hp4 a;
    public final kz2 b;
    public final int c;
    public kz2 d;
    public xy2 e;

    public qx9(hp4 hp4Var, kz2 kz2Var) {
        super(or2.c, y44.a);
        this.a = hp4Var;
        this.b = kz2Var;
        this.c = ((Number) kz2Var.fold(0, new oo2((byte) 5))).intValue();
    }

    @Override // hp4
    public final Object c(Object obj, xy2 xy2Var) {
        try {
            Object d = d(xy2Var, obj);
            return d == tz2.a ? d : gfc.a;
        } catch (Throwable th) {
            this.d = new ws3(xy2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(xy2 xy2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        kz2 context = xy2Var.getContext();
        cxe.a(context);
        kz2 kz2Var = this.d;
        if (kz2Var != context) {
            int i = 0;
            if (kz2Var instanceof ws3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((ws3) kz2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                z86 z86Var = new z86(str2);
                if (z86Var.hasNext()) {
                    Object next = z86Var.next();
                    if (z86Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (z86Var.hasNext()) {
                            arrayList.add(z86Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = ln2.a(next);
                    }
                } else {
                    list = b54.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!ajb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(mn2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !ajb.h(str4)) {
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
                            cqa.h(en4.n(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                kn2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new bv4() { // from class: tx9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // bv4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    iz2 iz2Var = (iz2) obj6;
                    jz2 key = iz2Var.getKey();
                    iz2 iz2Var2 = qx9.this.b.get(key);
                    if (key != lj5.c) {
                        if (iz2Var != iz2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        cz5 cz5Var = (cz5) iz2Var2;
                        cz5 cz5Var2 = (cz5) iz2Var;
                        while (true) {
                            if (cz5Var2 != null) {
                                if (cz5Var2 == cz5Var || !(cz5Var2 instanceof tz9)) {
                                    break;
                                }
                                ni2 ni2Var = (ni2) rx.a.getObjectVolatile((tz9) cz5Var2, qz5.a);
                                cz5Var2 = ni2Var != null ? ni2Var.getParent() : null;
                            } else {
                                cz5Var2 = null;
                                break;
                            }
                        }
                        if (cz5Var2 != cz5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + cz5Var2 + ", expected child of " + cz5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = xy2Var;
        dv4 dv4Var = sx9.a;
        hp4 hp4Var = this.a;
        hp4Var.getClass();
        Object a = dv4Var.a(hp4Var, obj, this);
        if (!qv5.a(a, tz2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // og0, uz2
    public final uz2 getCallerFrame() {
        xy2 xy2Var = this.e;
        if (xy2Var instanceof uz2) {
            return (uz2) xy2Var;
        }
        return null;
    }

    @Override // yy2, xy2
    public final kz2 getContext() {
        kz2 kz2Var = this.d;
        return kz2Var == null ? y44.a : kz2Var;
    }

    @Override // og0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        Throwable a = sj9.a(obj);
        if (a != null) {
            this.d = new ws3(getContext(), a);
        }
        xy2 xy2Var = this.e;
        if (xy2Var != null) {
            xy2Var.resumeWith(obj);
        }
        return tz2.a;
    }
}
