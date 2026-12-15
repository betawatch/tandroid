// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class axa extends cn9 implements jw4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public axa(Iterator it, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = it;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        axa axaVar = new axa(this.n, qz2Var);
        axaVar.h = obj;
        return axaVar;
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        return ((axa) create((jha) obj, (qz2) obj2)).invokeSuspend(qjc.a);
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
        tv9 tv9Var;
        jha jhaVar = (jha) this.h;
        byte b2 = this.f;
        boolean z = true;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            b = 1;
            e9f.b(obj);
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
                        tv9 tv9Var2 = (tv9) this.b;
                        e9f.b(obj);
                        tv9Var2.i();
                        while (true) {
                            int i7 = tv9Var2.b;
                            Object[] objArr = tv9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                tv9Var = tv9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (tv9Var2.h() == i7) {
                                vrb.b("ring buffer is full");
                                return null;
                            }
                            int i8 = tv9Var2.c;
                            int i9 = tv9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            tv9Var2.d = i9 + 1;
                            if (tv9Var2.h() == i7) {
                                if (tv9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(tv9Var2);
                                    this.h = jhaVar;
                                    this.b = tv9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    jhaVar.c(arrayList2, this);
                                    return m03Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                tv9Var2 = new tv9(tv9Var2.d, tv9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : tv9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        tv9Var = (tv9) this.b;
                        e9f.b(obj);
                        tv9Var.i();
                    } else {
                        if (b2 != 5) {
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (tv9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(tv9Var);
                        this.h = jhaVar;
                        this.b = tv9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        jhaVar.c(arrayList3, this);
                        return m03Var;
                    }
                    if (!tv9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        jhaVar.c(tv9Var, this);
                        return m03Var;
                    }
                    return qjc.a;
                }
                e9f.b(obj);
                return qjc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            e9f.b(obj);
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
                    this.h = jhaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    jhaVar.c(arrayList, this);
                    return m03Var;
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
            jhaVar.c(arrayList, this);
            return m03Var;
        }
        return qjc.a;
    }
}
