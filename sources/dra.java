// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dra extends wh9 implements kt4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dra(Iterator it, kx2 kx2Var) {
        super(2, kx2Var);
        this.n = it;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        dra draVar = new dra(this.n, kx2Var);
        draVar.h = obj;
        return draVar;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((dra) create((zba) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        kq9 kq9Var;
        zba zbaVar = (zba) this.h;
        byte b2 = this.f;
        boolean z = true;
        gy2 gy2Var = gy2.a;
        if (b2 == 0) {
            b = 1;
            e2f.b(obj);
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
                        kq9 kq9Var2 = (kq9) this.b;
                        e2f.b(obj);
                        kq9Var2.i();
                        while (true) {
                            int i7 = kq9Var2.b;
                            Object[] objArr = kq9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                kq9Var = kq9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (kq9Var2.h() == i7) {
                                llb.g("ring buffer is full");
                                return null;
                            }
                            int i8 = kq9Var2.c;
                            int i9 = kq9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            kq9Var2.d = i9 + 1;
                            if (kq9Var2.h() == i7) {
                                if (kq9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(kq9Var2);
                                    this.h = zbaVar;
                                    this.b = kq9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    zbaVar.c(arrayList2, this);
                                    return gy2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                kq9Var2 = new kq9(kq9Var2.d, kq9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : kq9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        kq9Var = (kq9) this.b;
                        e2f.b(obj);
                        kq9Var.i();
                    } else {
                        if (b2 != 5) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (kq9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(kq9Var);
                        this.h = zbaVar;
                        this.b = kq9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        zbaVar.c(arrayList3, this);
                        return gy2Var;
                    }
                    if (!kq9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        zbaVar.c(kq9Var, this);
                        return gy2Var;
                    }
                    return edc.a;
                }
                e2f.b(obj);
                return edc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            e2f.b(obj);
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
                    return gy2Var;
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
            return gy2Var;
        }
        return edc.a;
    }
}
