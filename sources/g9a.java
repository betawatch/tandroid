// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class g9a extends w13 implements hv4 {
    public final hv4 a;
    public final i23 b;
    public final int c;
    public i23 d;
    public v13 e;

    public g9a(hv4 hv4Var, i23 i23Var) {
        super(ou2.c, t94.a);
        this.a = hv4Var;
        this.b = i23Var;
        this.c = ((Number) i23Var.fold(0, new or2((byte) 5))).intValue();
    }

    @Override // hv4
    public final Object c(Object obj, v13 v13Var) {
        try {
            Object d = d(v13Var, obj);
            return d == r23.a ? d : etc.a;
        } catch (Throwable th) {
            this.d = new px3(v13Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(v13 v13Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        i23 context = v13Var.getContext();
        ief.a(context);
        i23 i23Var = this.d;
        if (i23Var != context) {
            int i = 0;
            if (i23Var instanceof px3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((px3) i23Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                ei6 ei6Var = new ei6(str2);
                if (ei6Var.hasNext()) {
                    Object next = ei6Var.next();
                    if (ei6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (ei6Var.hasNext()) {
                            arrayList.add(ei6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = iq2.a(next);
                    }
                } else {
                    list = w94.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!fwb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jq2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !fwb.h(str4)) {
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
                            wfa.n(pl4.p(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                hq2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new o15() { // from class: j9a
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // o15
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    g23 g23Var = (g23) obj6;
                    h23 key = g23Var.getKey();
                    g23 g23Var2 = g9a.this.b.get(key);
                    if (key != zt7.b) {
                        if (g23Var != g23Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        e86 e86Var = (e86) g23Var2;
                        e86 e86Var2 = (e86) g23Var;
                        while (true) {
                            if (e86Var2 != null) {
                                if (e86Var2 == e86Var || !(e86Var2 instanceof nba)) {
                                    break;
                                }
                                ll2 ll2Var = (ll2) ez.a.getObjectVolatile((nba) e86Var2, s86.a);
                                e86Var2 = ll2Var != null ? ll2Var.getParent() : null;
                            } else {
                                e86Var2 = null;
                                break;
                            }
                        }
                        if (e86Var2 != e86Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + e86Var2 + ", expected child of " + e86Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = v13Var;
        q15 q15Var = i9a.a;
        hv4 hv4Var = this.a;
        hv4Var.getClass();
        Object a = q15Var.a(hv4Var, obj, this);
        if (!n46.a(a, r23.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // ki0, s23
    public final s23 getCallerFrame() {
        v13 v13Var = this.e;
        if (v13Var instanceof s23) {
            return (s23) v13Var;
        }
        return null;
    }

    @Override // w13, v13
    public final i23 getContext() {
        i23 i23Var = this.d;
        return i23Var == null ? t94.a : i23Var;
    }

    @Override // ki0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        Throwable a = uu9.a(obj);
        if (a != null) {
            this.d = new px3(getContext(), a);
        }
        v13 v13Var = this.e;
        if (v13Var != null) {
            v13Var.resumeWith(obj);
        }
        return r23.a;
    }
}
