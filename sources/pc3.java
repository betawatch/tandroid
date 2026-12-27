// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pc3 extends b0c implements w05 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ ld3 n;
    public final /* synthetic */ ira r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc3(ld3 ld3Var, ira iraVar, p13 p13Var) {
        super(1, p13Var);
        this.n = ld3Var;
        this.r = iraVar;
    }

    @Override // hi0
    public final p13 create(p13 p13Var) {
        return new pc3(this.n, this.r, p13Var);
    }

    @Override // w05
    public final Object invoke(Object obj) {
        return ((pc3) create((p13) obj)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        qx7 sx7Var;
        wp9 wp9Var;
        zp9 zp9Var;
        zp9 zp9Var2;
        Iterator it;
        qx7 qx7Var;
        wp9 wp9Var2;
        zp9 zp9Var3;
        oc3 oc3Var;
        sx7 sx7Var2;
        zp9 zp9Var4;
        wp9 wp9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        ira iraVar = this.r;
        ld3 ld3Var = this.n;
        l23 l23Var = l23.a;
        if (b2 == 0) {
            q5h.b(obj);
            sx7Var = new sx7();
            wp9Var = new wp9();
            zp9Var = new zp9();
            this.a = sx7Var;
            this.b = wp9Var;
            this.c = zp9Var;
            this.d = zp9Var;
            this.h = (byte) 1;
            obj = ld3Var.h(true, this);
            if (obj != l23Var) {
                zp9Var2 = zp9Var;
            }
            return l23Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    q5h.b(obj);
                    return new hb3(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (qx7) this.c;
                zp9Var4 = (zp9) this.b;
                wp9Var3 = (wp9) this.a;
                q5h.b(obj);
                obj2 = obj4;
                try {
                    wp9Var3.a = true;
                    ((sx7) obj2).f(null);
                    Object obj5 = zp9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    b46 c = ld3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != l23Var) {
                        obj = b;
                        obj3 = obj5;
                        return new hb3(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return l23Var;
                } catch (Throwable th) {
                    ((sx7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            oc3Var = (oc3) this.d;
            zp9Var3 = (zp9) this.c;
            wp9Var2 = (wp9) this.b;
            qx7Var = (qx7) this.a;
            q5h.b(obj);
            while (it.hasNext()) {
                k15 k15Var = (k15) it.next();
                this.a = qx7Var;
                this.b = wp9Var2;
                this.c = zp9Var3;
                this.d = oc3Var;
                this.e = it;
                this.h = (byte) 2;
                if (k15Var.invoke(oc3Var, this) == l23Var) {
                    break;
                }
            }
            zp9Var2 = zp9Var3;
            wp9Var = wp9Var2;
            sx7Var = qx7Var;
            iraVar.d = null;
            this.a = wp9Var;
            this.b = zp9Var2;
            this.c = sx7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            sx7Var2 = (sx7) sx7Var;
            if (sx7Var2.d(this) != l23Var) {
                zp9Var4 = zp9Var2;
                wp9Var3 = wp9Var;
                obj2 = sx7Var2;
                wp9Var3.a = true;
                ((sx7) obj2).f(null);
                Object obj52 = zp9Var4.a;
                if (obj52 == null) {
                }
                b46 c2 = ld3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != l23Var) {
                }
            }
            return l23Var;
        }
        zp9Var = (zp9) this.d;
        zp9Var2 = (zp9) this.c;
        wp9Var = (wp9) this.b;
        sx7Var = (qx7) this.a;
        q5h.b(obj);
        zp9Var.a = ((hb3) obj).b;
        oc3 oc3Var2 = new oc3(sx7Var, wp9Var, zp9Var2, ld3Var);
        List list = (List) iraVar.d;
        if (list != null) {
            it = list.iterator();
            qx7Var = sx7Var;
            wp9Var2 = wp9Var;
            zp9Var3 = zp9Var2;
            oc3Var = oc3Var2;
            while (it.hasNext()) {
            }
            zp9Var2 = zp9Var3;
            wp9Var = wp9Var2;
            sx7Var = qx7Var;
        }
        iraVar.d = null;
        this.a = wp9Var;
        this.b = zp9Var2;
        this.c = sx7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        sx7Var2 = (sx7) sx7Var;
        if (sx7Var2.d(this) != l23Var) {
        }
        return l23Var;
    }
}
