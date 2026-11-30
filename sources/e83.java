// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e83 extends vjb implements ws4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ a93 n;
    public final /* synthetic */ nca r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e83(a93 a93Var, nca ncaVar, kx2 kx2Var) {
        super(1, kx2Var);
        this.n = a93Var;
        this.r = ncaVar;
    }

    @Override // qf0
    public final kx2 create(kx2 kx2Var) {
        return new e83(this.n, this.r, kx2Var);
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        return ((e83) create((kx2) obj)).invokeSuspend(edc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        hm7 jm7Var;
        bc9 bc9Var;
        ec9 ec9Var;
        ec9 ec9Var2;
        Iterator it;
        hm7 hm7Var;
        bc9 bc9Var2;
        ec9 ec9Var3;
        d83 d83Var;
        jm7 jm7Var2;
        ec9 ec9Var4;
        bc9 bc9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        nca ncaVar = this.r;
        a93 a93Var = this.n;
        gy2 gy2Var = gy2.a;
        if (b2 == 0) {
            e2f.b(obj);
            jm7Var = new jm7();
            bc9Var = new bc9();
            ec9Var = new ec9();
            this.a = jm7Var;
            this.b = bc9Var;
            this.c = ec9Var;
            this.d = ec9Var;
            this.h = (byte) 1;
            obj = a93Var.h(true, this);
            if (obj != gy2Var) {
                ec9Var2 = ec9Var;
            }
            return gy2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    e2f.b(obj);
                    return new w63(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (hm7) this.c;
                ec9Var4 = (ec9) this.b;
                bc9Var3 = (bc9) this.a;
                e2f.b(obj);
                obj2 = obj4;
                try {
                    bc9Var3.a = true;
                    ((jm7) obj2).f(null);
                    Object obj5 = ec9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    qt5 c = a93Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != gy2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new w63(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return gy2Var;
                } catch (Throwable th) {
                    ((jm7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            d83Var = (d83) this.d;
            ec9Var3 = (ec9) this.c;
            bc9Var2 = (bc9) this.b;
            hm7Var = (hm7) this.a;
            e2f.b(obj);
            while (it.hasNext()) {
                kt4 kt4Var = (kt4) it.next();
                this.a = hm7Var;
                this.b = bc9Var2;
                this.c = ec9Var3;
                this.d = d83Var;
                this.e = it;
                this.h = (byte) 2;
                if (kt4Var.invoke(d83Var, this) == gy2Var) {
                    break;
                }
            }
            ec9Var2 = ec9Var3;
            bc9Var = bc9Var2;
            jm7Var = hm7Var;
            ncaVar.c = null;
            this.a = bc9Var;
            this.b = ec9Var2;
            this.c = jm7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            jm7Var2 = (jm7) jm7Var;
            if (jm7Var2.d(this) != gy2Var) {
                ec9Var4 = ec9Var2;
                bc9Var3 = bc9Var;
                obj2 = jm7Var2;
                bc9Var3.a = true;
                ((jm7) obj2).f(null);
                Object obj52 = ec9Var4.a;
                if (obj52 == null) {
                }
                qt5 c2 = a93Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != gy2Var) {
                }
            }
            return gy2Var;
        }
        ec9Var = (ec9) this.d;
        ec9Var2 = (ec9) this.c;
        bc9Var = (bc9) this.b;
        jm7Var = (hm7) this.a;
        e2f.b(obj);
        ec9Var.a = ((w63) obj).b;
        d83 d83Var2 = new d83(jm7Var, bc9Var, ec9Var2, a93Var);
        List list = (List) ncaVar.c;
        if (list != null) {
            it = list.iterator();
            hm7Var = jm7Var;
            bc9Var2 = bc9Var;
            ec9Var3 = ec9Var2;
            d83Var = d83Var2;
            while (it.hasNext()) {
            }
            ec9Var2 = ec9Var3;
            bc9Var = bc9Var2;
            jm7Var = hm7Var;
        }
        ncaVar.c = null;
        this.a = bc9Var;
        this.b = ec9Var2;
        this.c = jm7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        jm7Var2 = (jm7) jm7Var;
        if (jm7Var2.d(this) != gy2Var) {
        }
        return gy2Var;
    }
}
