// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d0a extends hz2 implements xp4 {
    public final xp4 a;
    public final tz2 b;
    public final int c;
    public tz2 d;
    public gz2 e;

    public d0a(xp4 xp4Var, tz2 tz2Var) {
        super(xr2.c, g54.a);
        this.a = xp4Var;
        this.b = tz2Var;
        this.c = ((Number) tz2Var.fold(0, new xo2((byte) 5))).intValue();
    }

    @Override // xp4
    public final Object c(Object obj, gz2 gz2Var) {
        try {
            Object d = d(gz2Var, obj);
            return d == c03.a ? d : whc.a;
        } catch (Throwable th) {
            this.d = new ft3(gz2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(gz2 gz2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        tz2 context = gz2Var.getContext();
        wze.a(context);
        tz2 tz2Var = this.d;
        if (tz2Var != context) {
            int i = 0;
            if (tz2Var instanceof ft3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((ft3) tz2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                ua6 ua6Var = new ua6(str2);
                if (ua6Var.hasNext()) {
                    Object next = ua6Var.next();
                    if (ua6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (ua6Var.hasNext()) {
                            arrayList.add(ua6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = tn2.a(next);
                    }
                } else {
                    list = j54.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!rlb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(un2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !rlb.h(str4)) {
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
                            zma.i(bh4.n(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                sn2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new tv4() { // from class: g0a
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // tv4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    rz2 rz2Var = (rz2) obj6;
                    sz2 key = rz2Var.getKey();
                    rz2 rz2Var2 = d0a.this.b.get(key);
                    if (key != dl5.c) {
                        if (rz2Var != rz2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        v06 v06Var = (v06) rz2Var2;
                        v06 v06Var2 = (v06) rz2Var;
                        while (true) {
                            if (v06Var2 != null) {
                                if (v06Var2 == v06Var || !(v06Var2 instanceof g2a)) {
                                    break;
                                }
                                vi2 vi2Var = (vi2) cy.a.getObjectVolatile((g2a) v06Var2, j16.a);
                                v06Var2 = vi2Var != null ? vi2Var.getParent() : null;
                            } else {
                                v06Var2 = null;
                                break;
                            }
                        }
                        if (v06Var2 != v06Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + v06Var2 + ", expected child of " + v06Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = gz2Var;
        vv4 vv4Var = f0a.a;
        xp4 xp4Var = this.a;
        xp4Var.getClass();
        Object a = vv4Var.a(xp4Var, obj, this);
        if (!hx5.a(a, c03.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // yg0, d03
    public final d03 getCallerFrame() {
        gz2 gz2Var = this.e;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }

    @Override // hz2, gz2
    public final tz2 getContext() {
        tz2 tz2Var = this.d;
        return tz2Var == null ? g54.a : tz2Var;
    }

    @Override // yg0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Throwable a = dm9.a(obj);
        if (a != null) {
            this.d = new ft3(getContext(), a);
        }
        gz2 gz2Var = this.e;
        if (gz2Var != null) {
            gz2Var.resumeWith(obj);
        }
        return c03.a;
    }
}
