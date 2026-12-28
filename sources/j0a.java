// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j0a extends vy2 implements fr4 {
    public final fr4 a;
    public final hz2 b;
    public final int c;
    public hz2 d;
    public uy2 e;

    public j0a(fr4 fr4Var, hz2 hz2Var) {
        super(tr2.c, z54.a);
        this.a = fr4Var;
        this.b = hz2Var;
        this.c = ((Number) hz2Var.fold(0, new to2((byte) 5))).intValue();
    }

    @Override // fr4
    public final Object c(Object obj, uy2 uy2Var) {
        try {
            Object d = d(uy2Var, obj);
            return d == qz2.a ? d : j4f.a;
        } catch (Throwable th) {
            this.d = new ju3(uy2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(uy2 uy2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        hz2 context = uy2Var.getContext();
        tph.a(context);
        hz2 hz2Var = this.d;
        if (hz2Var != context) {
            int i = 0;
            if (hz2Var instanceof ju3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((ju3) hz2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                wb6 wb6Var = new wb6(str2);
                if (wb6Var.hasNext()) {
                    Object next = wb6Var.next();
                    if (wb6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (wb6Var.hasNext()) {
                            arrayList.add(wb6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = nn2.a(next);
                    }
                } else {
                    list = c64.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!ilb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(on2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !ilb.h(str4)) {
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
                            t6a.o(rh4.p(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                mn2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new kx4() { // from class: m0a
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // kx4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    fz2 fz2Var = (fz2) obj6;
                    gz2 key = fz2Var.getKey();
                    fz2 fz2Var2 = j0a.this.b.get(key);
                    if (key != gn7.b) {
                        if (fz2Var != fz2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        h26 h26Var = (h26) fz2Var2;
                        h26 h26Var2 = (h26) fz2Var;
                        while (true) {
                            if (h26Var2 != null) {
                                if (h26Var2 == h26Var || !(h26Var2 instanceof n2a)) {
                                    break;
                                }
                                ri2 ri2Var = (ri2) ny.a.getObjectVolatile((n2a) h26Var2, v26.a);
                                h26Var2 = ri2Var != null ? ri2Var.getParent() : null;
                            } else {
                                h26Var2 = null;
                                break;
                            }
                        }
                        if (h26Var2 != h26Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + h26Var2 + ", expected child of " + h26Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = uy2Var;
        mx4 mx4Var = l0a.a;
        fr4 fr4Var = this.a;
        fr4Var.getClass();
        Object a = mx4Var.a(fr4Var, obj, this);
        if (!uy5.a(a, qz2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // oh0, rz2
    public final rz2 getCallerFrame() {
        uy2 uy2Var = this.e;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }

    @Override // vy2, uy2
    public final hz2 getContext() {
        hz2 hz2Var = this.d;
        return hz2Var == null ? z54.a : hz2Var;
    }

    @Override // oh0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        Throwable a = jm9.a(obj);
        if (a != null) {
            this.d = new ju3(getContext(), a);
        }
        uy2 uy2Var = this.e;
        if (uy2Var != null) {
            uy2Var.resumeWith(obj);
        }
        return qz2.a;
    }
}
