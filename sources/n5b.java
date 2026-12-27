// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n5b extends ou9 implements j15 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5b(Iterator it, o13 o13Var) {
        super(2, o13Var);
        this.n = it;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        n5b n5bVar = new n5b(this.n, o13Var);
        n5bVar.h = obj;
        return n5bVar;
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        return ((n5b) create((qpa) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        a3a a3aVar;
        qpa qpaVar = (qpa) this.h;
        byte b2 = this.f;
        boolean z = true;
        k23 k23Var = k23.a;
        if (b2 == 0) {
            b = 1;
            c4h.b(obj);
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
                        a3a a3aVar2 = (a3a) this.b;
                        c4h.b(obj);
                        a3aVar2.g();
                        while (true) {
                            int i7 = a3aVar2.b;
                            Object[] objArr = a3aVar2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                a3aVar = a3aVar2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (a3aVar2.c() == i7) {
                                ujd.b("ring buffer is full");
                                return null;
                            }
                            int i8 = a3aVar2.c;
                            int i9 = a3aVar2.d;
                            objArr[(i8 + i9) % i7] = next;
                            a3aVar2.d = i9 + 1;
                            if (a3aVar2.c() == i7) {
                                if (a3aVar2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(a3aVar2);
                                    this.h = qpaVar;
                                    this.b = a3aVar2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    qpaVar.c(arrayList2, this);
                                    return k23Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                a3aVar2 = new a3a(a3aVar2.d, a3aVar2.c == 0 ? Arrays.copyOf(objArr, i10) : a3aVar2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        a3aVar = (a3a) this.b;
                        c4h.b(obj);
                        a3aVar.g();
                    } else {
                        if (b2 != 5) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (a3aVar.d > 20) {
                        ArrayList arrayList3 = new ArrayList(a3aVar);
                        this.h = qpaVar;
                        this.b = a3aVar;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        qpaVar.c(arrayList3, this);
                        return k23Var;
                    }
                    if (!a3aVar.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        qpaVar.c(a3aVar, this);
                        return k23Var;
                    }
                    return fce.a;
                }
                c4h.b(obj);
                return fce.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            c4h.b(obj);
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
                    this.h = qpaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    qpaVar.c(arrayList, this);
                    return k23Var;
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
            qpaVar.c(arrayList, this);
            return k23Var;
        }
        return fce.a;
    }
}
