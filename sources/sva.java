// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sva extends bm9 implements tv4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sva(Iterator it, gz2 gz2Var) {
        super(2, gz2Var);
        this.n = it;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        sva svaVar = new sva(this.n, gz2Var);
        svaVar.h = obj;
        return svaVar;
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        return ((sva) create((gga) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        qu9 qu9Var;
        gga ggaVar = (gga) this.h;
        byte b2 = this.f;
        boolean z = true;
        c03 c03Var = c03.a;
        if (b2 == 0) {
            b = 1;
            f7f.b(obj);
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
                        qu9 qu9Var2 = (qu9) this.b;
                        f7f.b(obj);
                        qu9Var2.i();
                        while (true) {
                            int i7 = qu9Var2.b;
                            Object[] objArr = qu9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                qu9Var = qu9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (qu9Var2.h() == i7) {
                                bqb.d("ring buffer is full");
                                return null;
                            }
                            int i8 = qu9Var2.c;
                            int i9 = qu9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            qu9Var2.d = i9 + 1;
                            if (qu9Var2.h() == i7) {
                                if (qu9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(qu9Var2);
                                    this.h = ggaVar;
                                    this.b = qu9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    ggaVar.c(arrayList2, this);
                                    return c03Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                qu9Var2 = new qu9(qu9Var2.d, qu9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : qu9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        qu9Var = (qu9) this.b;
                        f7f.b(obj);
                        qu9Var.i();
                    } else {
                        if (b2 != 5) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (qu9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(qu9Var);
                        this.h = ggaVar;
                        this.b = qu9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        ggaVar.c(arrayList3, this);
                        return c03Var;
                    }
                    if (!qu9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        ggaVar.c(qu9Var, this);
                        return c03Var;
                    }
                    return whc.a;
                }
                f7f.b(obj);
                return whc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            f7f.b(obj);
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
                    this.h = ggaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    ggaVar.c(arrayList, this);
                    return c03Var;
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
            ggaVar.c(arrayList, this);
            return c03Var;
        }
        return whc.a;
    }
}
