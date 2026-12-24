// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t6b extends sv9 implements q15 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6b(Iterator it, x13 x13Var) {
        super(2, x13Var);
        this.n = it;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        t6b t6bVar = new t6b(this.n, x13Var);
        t6bVar.h = obj;
        return t6bVar;
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        return ((t6b) create((xqa) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        g4a g4aVar;
        xqa xqaVar = (xqa) this.h;
        byte b2 = this.f;
        boolean z = true;
        t23 t23Var = t23.a;
        if (b2 == 0) {
            b = 1;
            jmf.b(obj);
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
                        g4a g4aVar2 = (g4a) this.b;
                        jmf.b(obj);
                        g4aVar2.g();
                        while (true) {
                            int i7 = g4aVar2.b;
                            Object[] objArr = g4aVar2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                g4aVar = g4aVar2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (g4aVar2.c() == i7) {
                                w5c.h("ring buffer is full");
                                return null;
                            }
                            int i8 = g4aVar2.c;
                            int i9 = g4aVar2.d;
                            objArr[(i8 + i9) % i7] = next;
                            g4aVar2.d = i9 + 1;
                            if (g4aVar2.c() == i7) {
                                if (g4aVar2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(g4aVar2);
                                    this.h = xqaVar;
                                    this.b = g4aVar2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    xqaVar.c(arrayList2, this);
                                    return t23Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                g4aVar2 = new g4a(g4aVar2.d, g4aVar2.c == 0 ? Arrays.copyOf(objArr, i10) : g4aVar2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        g4aVar = (g4a) this.b;
                        jmf.b(obj);
                        g4aVar.g();
                    } else {
                        if (b2 != 5) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (g4aVar.d > 20) {
                        ArrayList arrayList3 = new ArrayList(g4aVar);
                        this.h = xqaVar;
                        this.b = g4aVar;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        xqaVar.c(arrayList3, this);
                        return t23Var;
                    }
                    if (!g4aVar.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        xqaVar.c(g4aVar, this);
                        return t23Var;
                    }
                    return nuc.a;
                }
                jmf.b(obj);
                return nuc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            jmf.b(obj);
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
                    this.h = xqaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    xqaVar.c(arrayList, this);
                    return t23Var;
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
            xqaVar.c(arrayList, this);
            return t23Var;
        }
        return nuc.a;
    }
}
