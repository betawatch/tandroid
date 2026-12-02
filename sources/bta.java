// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bta extends qj9 implements av4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bta(Iterator it, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = it;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        bta btaVar = new bta(this.n, wy2Var);
        btaVar.h = obj;
        return btaVar;
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        return ((bta) create((tda) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        es9 es9Var;
        tda tdaVar = (tda) this.h;
        byte b2 = this.f;
        boolean z = true;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            b = 1;
            k4f.b(obj);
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
                        es9 es9Var2 = (es9) this.b;
                        k4f.b(obj);
                        es9Var2.i();
                        while (true) {
                            int i7 = es9Var2.b;
                            Object[] objArr = es9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                es9Var = es9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (es9Var2.h() == i7) {
                                knb.g("ring buffer is full");
                                return null;
                            }
                            int i8 = es9Var2.c;
                            int i9 = es9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            es9Var2.d = i9 + 1;
                            if (es9Var2.h() == i7) {
                                if (es9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(es9Var2);
                                    this.h = tdaVar;
                                    this.b = es9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    tdaVar.c(arrayList2, this);
                                    return sz2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                es9Var2 = new es9(es9Var2.d, es9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : es9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        es9Var = (es9) this.b;
                        k4f.b(obj);
                        es9Var.i();
                    } else {
                        if (b2 != 5) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (es9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(es9Var);
                        this.h = tdaVar;
                        this.b = es9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        tdaVar.c(arrayList3, this);
                        return sz2Var;
                    }
                    if (!es9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        tdaVar.c(es9Var, this);
                        return sz2Var;
                    }
                    return gfc.a;
                }
                k4f.b(obj);
                return gfc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            k4f.b(obj);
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
                    this.h = tdaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    tdaVar.c(arrayList, this);
                    return sz2Var;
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
            tdaVar.c(arrayList, this);
            return sz2Var;
        }
        return gfc.a;
    }
}
