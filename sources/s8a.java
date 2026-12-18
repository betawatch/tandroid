// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class s8a extends w03 implements eu4 {
    public final eu4 a;
    public final i13 b;
    public final int c;
    public i13 d;
    public v03 e;

    public s8a(eu4 eu4Var, i13 i13Var) {
        super(nt2.c, o84.a);
        this.a = eu4Var;
        this.b = i13Var;
        this.c = ((Number) i13Var.fold(0, new nq2((byte) 5))).intValue();
    }

    @Override // eu4
    public final Object c(Object obj, v03 v03Var) {
        try {
            Object d = d(v03Var, obj);
            return d == r13.a ? d : fsc.a;
        } catch (Throwable th) {
            this.d = new kw3(v03Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(v03 v03Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        i13 context = v03Var.getContext();
        ddf.a(context);
        i13 i13Var = this.d;
        if (i13Var != context) {
            int i = 0;
            if (i13Var instanceof kw3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((kw3) i13Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                xg6 xg6Var = new xg6(str2);
                if (xg6Var.hasNext()) {
                    Object next = xg6Var.next();
                    if (xg6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (xg6Var.hasNext()) {
                            arrayList.add(xg6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = ip2.a(next);
                    }
                } else {
                    list = r84.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!cvb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jp2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !cvb.h(str4)) {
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
                            ffa.l(nk4.p(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                hp2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new l05() { // from class: v8a
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // l05
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    g13 g13Var = (g13) obj6;
                    h13 key = g13Var.getKey();
                    g13 g13Var2 = s8a.this.b.get(key);
                    if (key != bt7.b) {
                        if (g13Var != g13Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        z66 z66Var = (z66) g13Var2;
                        z66 z66Var2 = (z66) g13Var;
                        while (true) {
                            if (z66Var2 != null) {
                                if (z66Var2 == z66Var || !(z66Var2 instanceof zaa)) {
                                    break;
                                }
                                kk2 kk2Var = (kk2) ey.a.getObjectVolatile((zaa) z66Var2, n76.a);
                                z66Var2 = kk2Var != null ? kk2Var.getParent() : null;
                            } else {
                                z66Var2 = null;
                                break;
                            }
                        }
                        if (z66Var2 != z66Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + z66Var2 + ", expected child of " + z66Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = v03Var;
        n05 n05Var = u8a.a;
        eu4 eu4Var = this.a;
        eu4Var.getClass();
        Object a = n05Var.a(eu4Var, obj, this);
        if (!j36.a(a, r13.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // jh0, s13
    public final s13 getCallerFrame() {
        v03 v03Var = this.e;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }

    @Override // w03, v03
    public final i13 getContext() {
        i13 i13Var = this.d;
        return i13Var == null ? o84.a : i13Var;
    }

    @Override // jh0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        Throwable a = du9.a(obj);
        if (a != null) {
            this.d = new kw3(getContext(), a);
        }
        v03 v03Var = this.e;
        if (v03Var != null) {
            v03Var.resumeWith(obj);
        }
        return r13.a;
    }
}
