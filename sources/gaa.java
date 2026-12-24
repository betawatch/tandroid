// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gaa extends y13 implements jv4 {
    public final jv4 a;
    public final k23 b;
    public final int c;
    public k23 d;
    public x13 e;

    public gaa(jv4 jv4Var, k23 k23Var) {
        super(qu2.c, v94.a);
        this.a = jv4Var;
        this.b = k23Var;
        this.c = ((Number) k23Var.fold(0, new qr2((byte) 5))).intValue();
    }

    @Override // jv4
    public final Object c(Object obj, x13 x13Var) {
        try {
            Object d = d(x13Var, obj);
            return d == t23.a ? d : nuc.a;
        } catch (Throwable th) {
            this.d = new rx3(x13Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(x13 x13Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        k23 context = x13Var.getContext();
        qff.a(context);
        k23 k23Var = this.d;
        if (k23Var != context) {
            int i = 0;
            if (k23Var instanceof rx3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((rx3) k23Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                gi6 gi6Var = new gi6(str2);
                if (gi6Var.hasNext()) {
                    Object next = gi6Var.next();
                    if (gi6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (gi6Var.hasNext()) {
                            arrayList.add(gi6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = kq2.a(next);
                    }
                } else {
                    list = y94.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!dxb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(lq2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !dxb.h(str4)) {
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
                            vga.n(rl4.p(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                jq2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new q15() { // from class: jaa
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // q15
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    i23 i23Var = (i23) obj6;
                    j23 key = i23Var.getKey();
                    i23 i23Var2 = gaa.this.b.get(key);
                    if (key != nu7.b) {
                        if (i23Var != i23Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        h86 h86Var = (h86) i23Var2;
                        h86 h86Var2 = (h86) i23Var;
                        while (true) {
                            if (h86Var2 != null) {
                                if (h86Var2 == h86Var || !(h86Var2 instanceof nca)) {
                                    break;
                                }
                                nl2 nl2Var = (nl2) ez.a.getObjectVolatile((nca) h86Var2, v86.a);
                                h86Var2 = nl2Var != null ? nl2Var.getParent() : null;
                            } else {
                                h86Var2 = null;
                                break;
                            }
                        }
                        if (h86Var2 != h86Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + h86Var2 + ", expected child of " + h86Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = x13Var;
        s15 s15Var = iaa.a;
        jv4 jv4Var = this.a;
        jv4Var.getClass();
        Object a = s15Var.a(jv4Var, obj, this);
        if (!q46.a(a, t23.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // ki0, u23
    public final u23 getCallerFrame() {
        x13 x13Var = this.e;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }

    @Override // y13, x13
    public final k23 getContext() {
        k23 k23Var = this.d;
        return k23Var == null ? v94.a : k23Var;
    }

    @Override // ki0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        Throwable a = uv9.a(obj);
        if (a != null) {
            this.d = new rx3(getContext(), a);
        }
        x13 x13Var = this.e;
        if (x13Var != null) {
            x13Var.resumeWith(obj);
        }
        return t23.a;
    }
}
