// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mva extends tl9 implements rv4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mva(Iterator it, dz2 dz2Var) {
        super(2, dz2Var);
        this.n = it;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        mva mvaVar = new mva(this.n, dz2Var);
        mvaVar.h = obj;
        return mvaVar;
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        return ((mva) create((yfa) obj, (dz2) obj2)).invokeSuspend(mhc.a);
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
        hu9 hu9Var;
        yfa yfaVar = (yfa) this.h;
        byte b2 = this.f;
        boolean z = true;
        zz2 zz2Var = zz2.a;
        if (b2 == 0) {
            b = 1;
            w6f.b(obj);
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
                        hu9 hu9Var2 = (hu9) this.b;
                        w6f.b(obj);
                        hu9Var2.i();
                        while (true) {
                            int i7 = hu9Var2.b;
                            Object[] objArr = hu9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                hu9Var = hu9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (hu9Var2.h() == i7) {
                                xpb.d("ring buffer is full");
                                return null;
                            }
                            int i8 = hu9Var2.c;
                            int i9 = hu9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            hu9Var2.d = i9 + 1;
                            if (hu9Var2.h() == i7) {
                                if (hu9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(hu9Var2);
                                    this.h = yfaVar;
                                    this.b = hu9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    yfaVar.c(arrayList2, this);
                                    return zz2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                hu9Var2 = new hu9(hu9Var2.d, hu9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : hu9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        hu9Var = (hu9) this.b;
                        w6f.b(obj);
                        hu9Var.i();
                    } else {
                        if (b2 != 5) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (hu9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(hu9Var);
                        this.h = yfaVar;
                        this.b = hu9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        yfaVar.c(arrayList3, this);
                        return zz2Var;
                    }
                    if (!hu9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        yfaVar.c(hu9Var, this);
                        return zz2Var;
                    }
                    return mhc.a;
                }
                w6f.b(obj);
                return mhc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            w6f.b(obj);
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
                    this.h = yfaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    yfaVar.c(arrayList, this);
                    return zz2Var;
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
            yfaVar.c(arrayList, this);
            return zz2Var;
        }
        return mhc.a;
    }
}
