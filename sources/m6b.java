// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class m6b extends nv9 implements k15 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6b(Iterator it, p13 p13Var) {
        super(2, p13Var);
        this.n = it;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        m6b m6bVar = new m6b(this.n, p13Var);
        m6bVar.h = obj;
        return m6bVar;
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        return ((m6b) create((pqa) obj, (p13) obj2)).invokeSuspend(rde.a);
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
        z3a z3aVar;
        pqa pqaVar = (pqa) this.h;
        byte b2 = this.f;
        boolean z = true;
        l23 l23Var = l23.a;
        if (b2 == 0) {
            b = 1;
            q5h.b(obj);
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
                        z3a z3aVar2 = (z3a) this.b;
                        q5h.b(obj);
                        z3aVar2.g();
                        while (true) {
                            int i7 = z3aVar2.b;
                            Object[] objArr = z3aVar2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                z3aVar = z3aVar2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (z3aVar2.c() == i7) {
                                dld.b("ring buffer is full");
                                return null;
                            }
                            int i8 = z3aVar2.c;
                            int i9 = z3aVar2.d;
                            objArr[(i8 + i9) % i7] = next;
                            z3aVar2.d = i9 + 1;
                            if (z3aVar2.c() == i7) {
                                if (z3aVar2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(z3aVar2);
                                    this.h = pqaVar;
                                    this.b = z3aVar2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    pqaVar.c(arrayList2, this);
                                    return l23Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                z3aVar2 = new z3a(z3aVar2.d, z3aVar2.c == 0 ? Arrays.copyOf(objArr, i10) : z3aVar2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        z3aVar = (z3a) this.b;
                        q5h.b(obj);
                        z3aVar.g();
                    } else {
                        if (b2 != 5) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (z3aVar.d > 20) {
                        ArrayList arrayList3 = new ArrayList(z3aVar);
                        this.h = pqaVar;
                        this.b = z3aVar;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        pqaVar.c(arrayList3, this);
                        return l23Var;
                    }
                    if (!z3aVar.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        pqaVar.c(z3aVar, this);
                        return l23Var;
                    }
                    return rde.a;
                }
                q5h.b(obj);
                return rde.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            q5h.b(obj);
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
                    this.h = pqaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    pqaVar.c(arrayList, this);
                    return l23Var;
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
            pqaVar.c(arrayList, this);
            return l23Var;
        }
        return rde.a;
    }
}
