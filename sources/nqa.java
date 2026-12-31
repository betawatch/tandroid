// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nqa extends ni9 implements vu4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nqa(Iterator it, hx2 hx2Var) {
        super(2, hx2Var);
        this.n = it;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        nqa nqaVar = new nqa(this.n, hx2Var);
        nqaVar.h = obj;
        return nqaVar;
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        return ((nqa) create((zba) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        mq9 mq9Var;
        zba zbaVar = (zba) this.h;
        byte b2 = this.f;
        boolean z = true;
        dy2 dy2Var = dy2.a;
        if (b2 == 0) {
            b = 1;
            x7i.b(obj);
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
                        mq9 mq9Var2 = (mq9) this.b;
                        x7i.b(obj);
                        mq9Var2.g();
                        while (true) {
                            int i7 = mq9Var2.b;
                            Object[] objArr = mq9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                mq9Var = mq9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (mq9Var2.c() == i7) {
                                une.b("ring buffer is full");
                                return null;
                            }
                            int i8 = mq9Var2.c;
                            int i9 = mq9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            mq9Var2.d = i9 + 1;
                            if (mq9Var2.c() == i7) {
                                if (mq9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(mq9Var2);
                                    this.h = zbaVar;
                                    this.b = mq9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    zbaVar.c(arrayList2, this);
                                    return dy2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                mq9Var2 = new mq9(mq9Var2.d, mq9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : mq9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        mq9Var = (mq9) this.b;
                        x7i.b(obj);
                        mq9Var.g();
                    } else {
                        if (b2 != 5) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (mq9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(mq9Var);
                        this.h = zbaVar;
                        this.b = mq9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        zbaVar.c(arrayList3, this);
                        return dy2Var;
                    }
                    if (!mq9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        zbaVar.c(mq9Var, this);
                        return dy2Var;
                    }
                    return fgf.a;
                }
                x7i.b(obj);
                return fgf.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            x7i.b(obj);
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
                    this.h = zbaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    zbaVar.c(arrayList, this);
                    return dy2Var;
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
            zbaVar.c(arrayList, this);
            return dy2Var;
        }
        return fgf.a;
    }
}
