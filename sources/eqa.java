// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class eqa extends zg9 implements kt4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqa(Iterator it, fy2 fy2Var) {
        super(2, fy2Var);
        this.n = it;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        eqa eqaVar = new eqa(this.n, fy2Var);
        eqaVar.h = obj;
        return eqaVar;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((eqa) create((zaa) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        mp9 mp9Var;
        zaa zaaVar = (zaa) this.h;
        byte b2 = this.f;
        boolean z = true;
        bz2 bz2Var = bz2.a;
        if (b2 == 0) {
            b = 1;
            w0f.b(obj);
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
                        mp9 mp9Var2 = (mp9) this.b;
                        w0f.b(obj);
                        mp9Var2.i();
                        while (true) {
                            int i7 = mp9Var2.b;
                            Object[] objArr = mp9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                mp9Var = mp9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (mp9Var2.h() == i7) {
                                okb.g("ring buffer is full");
                                return null;
                            }
                            int i8 = mp9Var2.c;
                            int i9 = mp9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            mp9Var2.d = i9 + 1;
                            if (mp9Var2.h() == i7) {
                                if (mp9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(mp9Var2);
                                    this.h = zaaVar;
                                    this.b = mp9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    zaaVar.c(arrayList2, this);
                                    return bz2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                mp9Var2 = new mp9(mp9Var2.d, mp9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : mp9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        mp9Var = (mp9) this.b;
                        w0f.b(obj);
                        mp9Var.i();
                    } else {
                        if (b2 != 5) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (mp9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(mp9Var);
                        this.h = zaaVar;
                        this.b = mp9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        zaaVar.c(arrayList3, this);
                        return bz2Var;
                    }
                    if (!mp9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        zaaVar.c(mp9Var, this);
                        return bz2Var;
                    }
                    return icc.a;
                }
                w0f.b(obj);
                return icc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            w0f.b(obj);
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
                    this.h = zaaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    zaaVar.c(arrayList, this);
                    return bz2Var;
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
            zaaVar.c(arrayList, this);
            return bz2Var;
        }
        return icc.a;
    }
}
