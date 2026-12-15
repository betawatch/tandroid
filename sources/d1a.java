// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d1a extends rz2 implements kq4 {
    public final kq4 a;
    public final d03 b;
    public final int c;
    public d03 d;
    public qz2 e;

    public d1a(kq4 kq4Var, d03 d03Var) {
        super(is2.c, u54.a);
        this.a = kq4Var;
        this.b = d03Var;
        this.c = ((Number) d03Var.fold(0, new jp2((byte) 5))).intValue();
    }

    @Override // kq4
    public final Object c(Object obj, qz2 qz2Var) {
        try {
            Object d = d(qz2Var, obj);
            return d == m03.a ? d : mjc.a;
        } catch (Throwable th) {
            this.d = new tt3(qz2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(qz2 qz2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        d03 context = qz2Var.getContext();
        s1f.a(context);
        d03 d03Var = this.d;
        if (d03Var != context) {
            int i = 0;
            if (d03Var instanceof tt3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((tt3) d03Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                qb6 qb6Var = new qb6(str2);
                if (qb6Var.hasNext()) {
                    Object next = qb6Var.next();
                    if (qb6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (qb6Var.hasNext()) {
                            arrayList.add(qb6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = fo2.a(next);
                    }
                } else {
                    list = x54.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!fnb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(go2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !fnb.h(str4)) {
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
                            jja.j(io4.n(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                eo2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new gw4() { // from class: g1a
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // gw4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    b03 b03Var = (b03) obj6;
                    c03 key = b03Var.getKey();
                    b03 b03Var2 = d1a.this.b.get(key);
                    if (key != zl5.c) {
                        if (b03Var != b03Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        r16 r16Var = (r16) b03Var2;
                        r16 r16Var2 = (r16) b03Var;
                        while (true) {
                            if (r16Var2 != null) {
                                if (r16Var2 == r16Var || !(r16Var2 instanceof g3a)) {
                                    break;
                                }
                                hj2 hj2Var = (hj2) cy.a.getObjectVolatile((g3a) r16Var2, f26.a);
                                r16Var2 = hj2Var != null ? hj2Var.getParent() : null;
                            } else {
                                r16Var2 = null;
                                break;
                            }
                        }
                        if (r16Var2 != r16Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + r16Var2 + ", expected child of " + r16Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = qz2Var;
        iw4 iw4Var = f1a.a;
        kq4 kq4Var = this.a;
        kq4Var.getClass();
        Object a = iw4Var.a(kq4Var, obj, this);
        if (!dy5.a(a, m03.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // yg0, n03
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.e;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    @Override // rz2, qz2
    public final d03 getContext() {
        d03 d03Var = this.d;
        return d03Var == null ? u54.a : d03Var;
    }

    @Override // yg0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Throwable a = cn9.a(obj);
        if (a != null) {
            this.d = new tt3(getContext(), a);
        }
        qz2 qz2Var = this.e;
        if (qz2Var != null) {
            qz2Var.resumeWith(obj);
        }
        return m03.a;
    }
}
