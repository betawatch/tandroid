// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rla extends se9 implements bt4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rla(Iterator it, iw2 iw2Var) {
        super(2, iw2Var);
        this.n = it;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        rla rlaVar = new rla(this.n, iw2Var);
        rlaVar.h = obj;
        return rlaVar;
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        return ((rla) create((m7a) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        fm9 fm9Var;
        m7a m7aVar = (m7a) this.h;
        byte b2 = this.f;
        boolean z = true;
        dx2 dx2Var = dx2.a;
        if (b2 == 0) {
            b = 1;
            d8i.b(obj);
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
                        fm9 fm9Var2 = (fm9) this.b;
                        d8i.b(obj);
                        fm9Var2.g();
                        while (true) {
                            int i7 = fm9Var2.b;
                            Object[] objArr = fm9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                fm9Var = fm9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (fm9Var2.c() == i7) {
                                fce.b("ring buffer is full");
                                return null;
                            }
                            int i8 = fm9Var2.c;
                            int i9 = fm9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            fm9Var2.d = i9 + 1;
                            if (fm9Var2.c() == i7) {
                                if (fm9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(fm9Var2);
                                    this.h = m7aVar;
                                    this.b = fm9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    m7aVar.c(arrayList2, this);
                                    return dx2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                fm9Var2 = new fm9(fm9Var2.d, fm9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : fm9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        fm9Var = (fm9) this.b;
                        d8i.b(obj);
                        fm9Var.g();
                    } else {
                        if (b2 != 5) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (fm9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(fm9Var);
                        this.h = m7aVar;
                        this.b = fm9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        m7aVar.c(arrayList3, this);
                        return dx2Var;
                    }
                    if (!fm9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        m7aVar.c(fm9Var, this);
                        return dx2Var;
                    }
                    return egf.a;
                }
                d8i.b(obj);
                return egf.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            d8i.b(obj);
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
                    this.h = m7aVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    m7aVar.c(arrayList, this);
                    return dx2Var;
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
            m7aVar.c(arrayList, this);
            return dx2Var;
        }
        return egf.a;
    }
}
