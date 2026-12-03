// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qx9 extends xy2 implements gp4 {
    public final gp4 a;
    public final jz2 b;
    public final int c;
    public jz2 d;
    public wy2 e;

    public qx9(gp4 gp4Var, jz2 jz2Var) {
        super(nr2.c, x44.a);
        this.a = gp4Var;
        this.b = jz2Var;
        this.c = ((Number) jz2Var.fold(0, new no2((byte) 5))).intValue();
    }

    @Override // gp4
    public final Object c(Object obj, wy2 wy2Var) {
        try {
            Object d = d(wy2Var, obj);
            return d == sz2.a ? d : gfc.a;
        } catch (Throwable th) {
            this.d = new vs3(wy2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(wy2 wy2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        jz2 context = wy2Var.getContext();
        dxe.a(context);
        jz2 jz2Var = this.d;
        if (jz2Var != context) {
            int i = 0;
            if (jz2Var instanceof vs3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((vs3) jz2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                y86 y86Var = new y86(str2);
                if (y86Var.hasNext()) {
                    Object next = y86Var.next();
                    if (y86Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (y86Var.hasNext()) {
                            arrayList.add(y86Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = kn2.a(next);
                    }
                } else {
                    list = a54.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!ajb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(ln2.c(arrayList2, 10));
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
                            cqa.h(jg4.n(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                jn2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new av4() { // from class: tx9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // av4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    hz2 hz2Var = (hz2) obj6;
                    iz2 key = hz2Var.getKey();
                    hz2 hz2Var2 = qx9.this.b.get(key);
                    if (key != kj5.c) {
                        if (hz2Var != hz2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        bz5 bz5Var = (bz5) hz2Var2;
                        bz5 bz5Var2 = (bz5) hz2Var;
                        while (true) {
                            if (bz5Var2 != null) {
                                if (bz5Var2 == bz5Var || !(bz5Var2 instanceof tz9)) {
                                    break;
                                }
                                mi2 mi2Var = (mi2) qx.a.getObjectVolatile((tz9) bz5Var2, pz5.a);
                                bz5Var2 = mi2Var != null ? mi2Var.getParent() : null;
                            } else {
                                bz5Var2 = null;
                                break;
                            }
                        }
                        if (bz5Var2 != bz5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + bz5Var2 + ", expected child of " + bz5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = wy2Var;
        cv4 cv4Var = sx9.a;
        gp4 gp4Var = this.a;
        gp4Var.getClass();
        Object a = cv4Var.a(gp4Var, obj, this);
        if (!pv5.a(a, sz2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // ng0, tz2
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.e;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override // xy2, wy2
    public final jz2 getContext() {
        jz2 jz2Var = this.d;
        return jz2Var == null ? x44.a : jz2Var;
    }

    @Override // ng0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        Throwable a = sj9.a(obj);
        if (a != null) {
            this.d = new vs3(getContext(), a);
        }
        wy2 wy2Var = this.e;
        if (wy2Var != null) {
            wy2Var.resumeWith(obj);
        }
        return sz2.a;
    }
}
