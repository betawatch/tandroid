// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class isa extends aj9 implements gu4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public isa(Iterator it, dy2 dy2Var) {
        super(2, dy2Var);
        this.n = it;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        isa isaVar = new isa(this.n, dy2Var);
        isaVar.h = obj;
        return isaVar;
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        return ((isa) create((eda) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        or9 or9Var;
        eda edaVar = (eda) this.h;
        byte b2 = this.f;
        boolean z = true;
        zy2 zy2Var = zy2.a;
        if (b2 == 0) {
            b = 1;
            m3f.b(obj);
            i = 0;
            i2 = 0;
            arrayList = new ArrayList(20);
            it = this.n;
            i3 = 20;
        } else {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 == 3) {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        or9 or9Var2 = (or9) this.b;
                        m3f.b(obj);
                        or9Var2.i();
                        while (true) {
                            int i7 = or9Var2.b;
                            Object[] objArr = or9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                or9Var = or9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (or9Var2.h() == i7) {
                                rmb.g("ring buffer is full");
                                return null;
                            }
                            int i8 = or9Var2.c;
                            int i9 = or9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            or9Var2.d = i9 + 1;
                            if (or9Var2.h() == i7) {
                                if (or9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(or9Var2);
                                    this.h = edaVar;
                                    this.b = or9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    edaVar.c(arrayList2, this);
                                    return zy2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                or9Var2 = new or9(or9Var2.d, or9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : or9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        or9Var = (or9) this.b;
                        m3f.b(obj);
                        or9Var.i();
                    } else {
                        if (b2 != 5) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (or9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(or9Var);
                        this.h = edaVar;
                        this.b = or9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        edaVar.c(arrayList3, this);
                        return zy2Var;
                    }
                    if (!or9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        edaVar.c(or9Var, this);
                        return zy2Var;
                    }
                    return lec.a;
                }
                m3f.b(obj);
                return lec.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            m3f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i > 0) {
                i--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 20) {
                    this.h = edaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    edaVar.c(arrayList, this);
                    return zy2Var;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.h = null;
            this.b = null;
            this.c = null;
            this.d = i3;
            this.e = i2;
            this.f = (byte) 2;
            edaVar.c(arrayList, this);
            return zy2Var;
        }
        return lec.a;
    }
}
