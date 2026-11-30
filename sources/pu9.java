// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pu9 extends jx2 implements kn4 {
    public final kn4 a;
    public final vx2 b;
    public final int c;
    public vx2 d;
    public ix2 e;

    public pu9(kn4 kn4Var, vx2 vx2Var) {
        super(gq2.c, d34.a);
        this.a = kn4Var;
        this.b = vx2Var;
        this.c = ((Number) vx2Var.fold(0, new gn2((byte) 5))).intValue();
    }

    @Override // kn4
    public final Object c(Object obj, ix2 ix2Var) {
        try {
            Object d = d(ix2Var, obj);
            return d == ey2.a ? d : xbc.a;
        } catch (Throwable th) {
            this.d = new er3(ix2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ix2 ix2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        vx2 context = ix2Var.getContext();
        dte.a(context);
        vx2 vx2Var = this.d;
        if (vx2Var != context) {
            int i = 0;
            if (vx2Var instanceof er3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((er3) vx2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                d66 d66Var = new d66(str2);
                if (d66Var.hasNext()) {
                    Object next = d66Var.next();
                    if (d66Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (d66Var.hasNext()) {
                            arrayList.add(d66Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = cm2.a(next);
                    }
                } else {
                    list = g34.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!ufb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(dm2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !ufb.h(str4)) {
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
                            p0b.a(me4.n(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                bm2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new ft4() { // from class: su9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // ft4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    tx2 tx2Var = (tx2) obj6;
                    ux2 key = tx2Var.getKey();
                    tx2 tx2Var2 = pu9.this.b.get(key);
                    if (key != og5.c) {
                        if (tx2Var != tx2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        fw5 fw5Var = (fw5) tx2Var2;
                        fw5 fw5Var2 = (fw5) tx2Var;
                        while (true) {
                            if (fw5Var2 != null) {
                                if (fw5Var2 == fw5Var || !(fw5Var2 instanceof sw9)) {
                                    break;
                                }
                                fh2 fh2Var = (fh2) ex.a.getObjectVolatile((sw9) fw5Var2, tw5.a);
                                fw5Var2 = fh2Var != null ? fh2Var.getParent() : null;
                            } else {
                                fw5Var2 = null;
                                break;
                            }
                        }
                        if (fw5Var2 != fw5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + fw5Var2 + ", expected child of " + fw5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = ix2Var;
        ht4 ht4Var = ru9.a;
        kn4 kn4Var = this.a;
        kn4Var.getClass();
        Object a = ht4Var.a(kn4Var, obj, this);
        if (!us5.a(a, ey2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // qf0, fy2
    public final fy2 getCallerFrame() {
        ix2 ix2Var = this.e;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }

    @Override // jx2, ix2
    public final vx2 getContext() {
        vx2 vx2Var = this.d;
        return vx2Var == null ? d34.a : vx2Var;
    }

    @Override // qf0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        Throwable a = rg9.a(obj);
        if (a != null) {
            this.d = new er3(getContext(), a);
        }
        ix2 ix2Var = this.e;
        if (ix2Var != null) {
            ix2Var.resumeWith(obj);
        }
        return ey2.a;
    }
}
