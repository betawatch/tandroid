// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ata extends pj9 implements zu4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ata(Iterator it, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = it;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        ata ataVar = new ata(this.n, wy2Var);
        ataVar.h = obj;
        return ataVar;
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        return ((ata) create((sda) obj, (wy2) obj2)).invokeSuspend(ffc.a);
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
        ds9 ds9Var;
        sda sdaVar = (sda) this.h;
        byte b2 = this.f;
        boolean z = true;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            b = 1;
            j4f.b(obj);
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
                        ds9 ds9Var2 = (ds9) this.b;
                        j4f.b(obj);
                        ds9Var2.i();
                        while (true) {
                            int i7 = ds9Var2.b;
                            Object[] objArr = ds9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                ds9Var = ds9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (ds9Var2.h() == i7) {
                                jnb.g("ring buffer is full");
                                return null;
                            }
                            int i8 = ds9Var2.c;
                            int i9 = ds9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            ds9Var2.d = i9 + 1;
                            if (ds9Var2.h() == i7) {
                                if (ds9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(ds9Var2);
                                    this.h = sdaVar;
                                    this.b = ds9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    sdaVar.c(arrayList2, this);
                                    return sz2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                ds9Var2 = new ds9(ds9Var2.d, ds9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : ds9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        ds9Var = (ds9) this.b;
                        j4f.b(obj);
                        ds9Var.i();
                    } else {
                        if (b2 != 5) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (ds9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(ds9Var);
                        this.h = sdaVar;
                        this.b = ds9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        sdaVar.c(arrayList3, this);
                        return sz2Var;
                    }
                    if (!ds9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        sdaVar.c(ds9Var, this);
                        return sz2Var;
                    }
                    return ffc.a;
                }
                j4f.b(obj);
                return ffc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            j4f.b(obj);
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
                    this.h = sdaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    sdaVar.c(arrayList, this);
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
            sdaVar.c(arrayList, this);
            return sz2Var;
        }
        return ffc.a;
    }
}
