// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class iz9 extends cz2 implements rp4 {
    public final rp4 a;
    public final oz2 b;
    public final int c;
    public oz2 d;
    public bz2 e;

    public iz9(rp4 rp4Var, oz2 oz2Var) {
        super(sr2.c, c54.a);
        this.a = rp4Var;
        this.b = oz2Var;
        this.c = ((Number) oz2Var.fold(0, new so2((byte) 5))).intValue();
    }

    @Override // rp4
    public final Object c(Object obj, bz2 bz2Var) {
        try {
            Object d = d(bz2Var, obj);
            return d == xz2.a ? d : chc.a;
        } catch (Throwable th) {
            this.d = new bt3(bz2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bz2 bz2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        oz2 context = bz2Var.getContext();
        xye.a(context);
        oz2 oz2Var = this.d;
        if (oz2Var != context) {
            int i = 0;
            if (oz2Var instanceof bt3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((bt3) oz2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                o96 o96Var = new o96(str2);
                if (o96Var.hasNext()) {
                    Object next = o96Var.next();
                    if (o96Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (o96Var.hasNext()) {
                            arrayList.add(o96Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = on2.a(next);
                    }
                } else {
                    list = f54.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!vkb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(pn2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !vkb.h(str4)) {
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
                            dma.i(xg4.n(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                nn2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new ov4() { // from class: lz9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // ov4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    mz2 mz2Var = (mz2) obj6;
                    nz2 key = mz2Var.getKey();
                    mz2 mz2Var2 = iz9.this.b.get(key);
                    if (key != zj5.c) {
                        if (mz2Var != mz2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        rz5 rz5Var = (rz5) mz2Var2;
                        rz5 rz5Var2 = (rz5) mz2Var;
                        while (true) {
                            if (rz5Var2 != null) {
                                if (rz5Var2 == rz5Var || !(rz5Var2 instanceof l1a)) {
                                    break;
                                }
                                ri2 ri2Var = (ri2) wx.a.getObjectVolatile((l1a) rz5Var2, f06.a);
                                rz5Var2 = ri2Var != null ? ri2Var.getParent() : null;
                            } else {
                                rz5Var2 = null;
                                break;
                            }
                        }
                        if (rz5Var2 != rz5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + rz5Var2 + ", expected child of " + rz5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = bz2Var;
        qv4 qv4Var = kz9.a;
        rp4 rp4Var = this.a;
        rp4Var.getClass();
        Object a = qv4Var.a(rp4Var, obj, this);
        if (!dw5.a(a, xz2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // tg0, yz2
    public final yz2 getCallerFrame() {
        bz2 bz2Var = this.e;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }

    @Override // cz2, bz2
    public final oz2 getContext() {
        oz2 oz2Var = this.d;
        return oz2Var == null ? c54.a : oz2Var;
    }

    @Override // tg0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        Throwable a = jl9.a(obj);
        if (a != null) {
            this.d = new bt3(getContext(), a);
        }
        bz2 bz2Var = this.e;
        if (bz2Var != null) {
            bz2Var.resumeWith(obj);
        }
        return xz2.a;
    }
}
