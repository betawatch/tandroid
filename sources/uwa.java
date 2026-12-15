// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uwa extends wm9 implements ew4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwa(Iterator it, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = it;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        uwa uwaVar = new uwa(this.n, qz2Var);
        uwaVar.h = obj;
        return uwaVar;
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        return ((uwa) create((dha) obj, (qz2) obj2)).invokeSuspend(fjc.a);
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
        nv9 nv9Var;
        dha dhaVar = (dha) this.h;
        byte b2 = this.f;
        boolean z = true;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            b = 1;
            q8f.b(obj);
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
                        nv9 nv9Var2 = (nv9) this.b;
                        q8f.b(obj);
                        nv9Var2.i();
                        while (true) {
                            int i7 = nv9Var2.b;
                            Object[] objArr = nv9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                nv9Var = nv9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (nv9Var2.h() == i7) {
                                irb.b("ring buffer is full");
                                return null;
                            }
                            int i8 = nv9Var2.c;
                            int i9 = nv9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            nv9Var2.d = i9 + 1;
                            if (nv9Var2.h() == i7) {
                                if (nv9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(nv9Var2);
                                    this.h = dhaVar;
                                    this.b = nv9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    dhaVar.c(arrayList2, this);
                                    return m03Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                nv9Var2 = new nv9(nv9Var2.d, nv9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : nv9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        nv9Var = (nv9) this.b;
                        q8f.b(obj);
                        nv9Var.i();
                    } else {
                        if (b2 != 5) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (nv9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(nv9Var);
                        this.h = dhaVar;
                        this.b = nv9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        dhaVar.c(arrayList3, this);
                        return m03Var;
                    }
                    if (!nv9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        dhaVar.c(nv9Var, this);
                        return m03Var;
                    }
                    return fjc.a;
                }
                q8f.b(obj);
                return fjc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            q8f.b(obj);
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
                    this.h = dhaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    dhaVar.c(arrayList, this);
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
            dhaVar.c(arrayList, this);
            return m03Var;
        }
        return fjc.a;
    }
}
