// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hsa extends aj9 implements hu4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsa(Iterator it, dy2 dy2Var) {
        super(2, dy2Var);
        this.n = it;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        hsa hsaVar = new hsa(this.n, dy2Var);
        hsaVar.h = obj;
        return hsaVar;
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        return ((hsa) create((dda) obj, (dy2) obj2)).invokeSuspend(jec.a);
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
        nr9 nr9Var;
        dda ddaVar = (dda) this.h;
        byte b2 = this.f;
        boolean z = true;
        zy2 zy2Var = zy2.a;
        if (b2 == 0) {
            b = 1;
            l3f.b(obj);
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
                        nr9 nr9Var2 = (nr9) this.b;
                        l3f.b(obj);
                        nr9Var2.i();
                        while (true) {
                            int i7 = nr9Var2.b;
                            Object[] objArr = nr9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                nr9Var = nr9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (nr9Var2.h() == i7) {
                                qmb.g("ring buffer is full");
                                return null;
                            }
                            int i8 = nr9Var2.c;
                            int i9 = nr9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            nr9Var2.d = i9 + 1;
                            if (nr9Var2.h() == i7) {
                                if (nr9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(nr9Var2);
                                    this.h = ddaVar;
                                    this.b = nr9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    ddaVar.c(arrayList2, this);
                                    return zy2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                nr9Var2 = new nr9(nr9Var2.d, nr9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : nr9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        nr9Var = (nr9) this.b;
                        l3f.b(obj);
                        nr9Var.i();
                    } else {
                        if (b2 != 5) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (nr9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(nr9Var);
                        this.h = ddaVar;
                        this.b = nr9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        ddaVar.c(arrayList3, this);
                        return zy2Var;
                    }
                    if (!nr9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        ddaVar.c(nr9Var, this);
                        return zy2Var;
                    }
                    return jec.a;
                }
                l3f.b(obj);
                return jec.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            l3f.b(obj);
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
                    this.h = ddaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    ddaVar.c(arrayList, this);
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
            ddaVar.c(arrayList, this);
            return zy2Var;
        }
        return jec.a;
    }
}
