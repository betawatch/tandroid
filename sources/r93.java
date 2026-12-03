// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class r93 extends tlb implements lu4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ na3 n;
    public final /* synthetic */ gea r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r93(na3 na3Var, gea geaVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.n = na3Var;
        this.r = geaVar;
    }

    @Override // ng0
    public final wy2 create(wy2 wy2Var) {
        return new r93(this.n, this.r, wy2Var);
    }

    @Override // lu4
    public final Object invoke(Object obj) {
        return ((r93) create((wy2) obj)).invokeSuspend(ffc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        wn7 yn7Var;
        vd9 vd9Var;
        yd9 yd9Var;
        yd9 yd9Var2;
        Iterator it;
        wn7 wn7Var;
        vd9 vd9Var2;
        yd9 yd9Var3;
        q93 q93Var;
        yn7 yn7Var2;
        yd9 yd9Var4;
        vd9 vd9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        gea geaVar = this.r;
        na3 na3Var = this.n;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            j4f.b(obj);
            yn7Var = new yn7();
            vd9Var = new vd9();
            yd9Var = new yd9();
            this.a = yn7Var;
            this.b = vd9Var;
            this.c = yd9Var;
            this.d = yd9Var;
            this.h = (byte) 1;
            obj = na3Var.h(true, this);
            if (obj != sz2Var) {
                yd9Var2 = yd9Var;
            }
            return sz2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    j4f.b(obj);
                    return new j83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (wn7) this.c;
                yd9Var4 = (yd9) this.b;
                vd9Var3 = (vd9) this.a;
                j4f.b(obj);
                obj2 = obj4;
                try {
                    vd9Var3.a = true;
                    ((yn7) obj2).f(null);
                    Object obj5 = yd9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    hv5 c = na3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != sz2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new j83(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return sz2Var;
                } catch (Throwable th) {
                    ((yn7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            q93Var = (q93) this.d;
            yd9Var3 = (yd9) this.c;
            vd9Var2 = (vd9) this.b;
            wn7Var = (wn7) this.a;
            j4f.b(obj);
            while (it.hasNext()) {
                zu4 zu4Var = (zu4) it.next();
                this.a = wn7Var;
                this.b = vd9Var2;
                this.c = yd9Var3;
                this.d = q93Var;
                this.e = it;
                this.h = (byte) 2;
                if (zu4Var.invoke(q93Var, this) == sz2Var) {
                    break;
                }
            }
            yd9Var2 = yd9Var3;
            vd9Var = vd9Var2;
            yn7Var = wn7Var;
            geaVar.c = null;
            this.a = vd9Var;
            this.b = yd9Var2;
            this.c = yn7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            yn7Var2 = (yn7) yn7Var;
            if (yn7Var2.d(this) != sz2Var) {
                yd9Var4 = yd9Var2;
                vd9Var3 = vd9Var;
                obj2 = yn7Var2;
                vd9Var3.a = true;
                ((yn7) obj2).f(null);
                Object obj52 = yd9Var4.a;
                if (obj52 == null) {
                }
                hv5 c2 = na3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != sz2Var) {
                }
            }
            return sz2Var;
        }
        yd9Var = (yd9) this.d;
        yd9Var2 = (yd9) this.c;
        vd9Var = (vd9) this.b;
        yn7Var = (wn7) this.a;
        j4f.b(obj);
        yd9Var.a = ((j83) obj).b;
        q93 q93Var2 = new q93(yn7Var, vd9Var, yd9Var2, na3Var);
        List list = (List) geaVar.c;
        if (list != null) {
            it = list.iterator();
            wn7Var = yn7Var;
            vd9Var2 = vd9Var;
            yd9Var3 = yd9Var2;
            q93Var = q93Var2;
            while (it.hasNext()) {
            }
            yd9Var2 = yd9Var3;
            vd9Var = vd9Var2;
            yn7Var = wn7Var;
        }
        geaVar.c = null;
        this.a = vd9Var;
        this.b = yd9Var2;
        this.c = yn7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        yn7Var2 = (yn7) yn7Var;
        if (yn7Var2.d(this) != sz2Var) {
        }
        return sz2Var;
    }
}
