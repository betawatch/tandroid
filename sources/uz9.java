// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uz9 extends ez2 implements vp4 {
    public final vp4 a;
    public final qz2 b;
    public final int c;
    public qz2 d;
    public dz2 e;

    public uz9(vp4 vp4Var, qz2 qz2Var) {
        super(wr2.c, e54.a);
        this.a = vp4Var;
        this.b = qz2Var;
        this.c = ((Number) qz2Var.fold(0, new xo2((byte) 5))).intValue();
    }

    @Override // vp4
    public final Object c(Object obj, dz2 dz2Var) {
        try {
            Object d = d(dz2Var, obj);
            return d == zz2.a ? d : mhc.a;
        } catch (Throwable th) {
            this.d = new dt3(dz2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(dz2 dz2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        qz2 context = dz2Var.getContext();
        nze.a(context);
        qz2 qz2Var = this.d;
        if (qz2Var != context) {
            int i = 0;
            if (qz2Var instanceof dt3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((dt3) qz2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                sa6 sa6Var = new sa6(str2);
                if (sa6Var.hasNext()) {
                    Object next = sa6Var.next();
                    if (sa6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (sa6Var.hasNext()) {
                            arrayList.add(sa6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = tn2.a(next);
                    }
                } else {
                    list = h54.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!mlb.h((String) obj2)) {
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
                    if ((i != 0 && i != size2) || !mlb.h(str4)) {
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
                            sma.i(ah4.n(intValue, "Requested character count ", " is less than zero."));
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
            if (((Number) context.fold(0, new rv4() { // from class: xz9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // rv4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    oz2 oz2Var = (oz2) obj6;
                    pz2 key = oz2Var.getKey();
                    oz2 oz2Var2 = uz9.this.b.get(key);
                    if (key != cl5.c) {
                        if (oz2Var != oz2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        t06 t06Var = (t06) oz2Var2;
                        t06 t06Var2 = (t06) oz2Var;
                        while (true) {
                            if (t06Var2 != null) {
                                if (t06Var2 == t06Var || !(t06Var2 instanceof x1a)) {
                                    break;
                                }
                                vi2 vi2Var = (vi2) ay.a.getObjectVolatile((x1a) t06Var2, h16.a);
                                t06Var2 = vi2Var != null ? vi2Var.getParent() : null;
                            } else {
                                t06Var2 = null;
                                break;
                            }
                        }
                        if (t06Var2 != t06Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + t06Var2 + ", expected child of " + t06Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = dz2Var;
        tv4 tv4Var = wz9.a;
        vp4 vp4Var = this.a;
        vp4Var.getClass();
        Object a = tv4Var.a(vp4Var, obj, this);
        if (!fx5.a(a, zz2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // yg0, a03
    public final a03 getCallerFrame() {
        dz2 dz2Var = this.e;
        if (dz2Var instanceof a03) {
            return (a03) dz2Var;
        }
        return null;
    }

    @Override // ez2, dz2
    public final qz2 getContext() {
        qz2 qz2Var = this.d;
        return qz2Var == null ? e54.a : qz2Var;
    }

    @Override // yg0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Throwable a = vl9.a(obj);
        if (a != null) {
            this.d = new dt3(getContext(), a);
        }
        dz2 dz2Var = this.e;
        if (dz2Var != null) {
            dz2Var.resumeWith(obj);
        }
        return zz2.a;
    }
}
