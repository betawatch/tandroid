// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ba3 extends lob implements fv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ xa3 n;
    public final /* synthetic */ uga r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba3(xa3 xa3Var, uga ugaVar, gz2 gz2Var) {
        super(1, gz2Var);
        this.n = xa3Var;
        this.r = ugaVar;
    }

    @Override // yg0
    public final gz2 create(gz2 gz2Var) {
        return new ba3(this.n, this.r, gz2Var);
    }

    @Override // fv4
    public final Object invoke(Object obj) {
        return ((ba3) create((gz2) obj)).invokeSuspend(whc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        vp7 xp7Var;
        pg9 pg9Var;
        sg9 sg9Var;
        sg9 sg9Var2;
        Iterator it;
        vp7 vp7Var;
        pg9 pg9Var2;
        sg9 sg9Var3;
        aa3 aa3Var;
        xp7 xp7Var2;
        sg9 sg9Var4;
        pg9 pg9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        uga ugaVar = this.r;
        xa3 xa3Var = this.n;
        c03 c03Var = c03.a;
        if (b2 == 0) {
            f7f.b(obj);
            xp7Var = new xp7();
            pg9Var = new pg9();
            sg9Var = new sg9();
            this.a = xp7Var;
            this.b = pg9Var;
            this.c = sg9Var;
            this.d = sg9Var;
            this.h = (byte) 1;
            obj = xa3Var.h(true, this);
            if (obj != c03Var) {
                sg9Var2 = sg9Var;
            }
            return c03Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    f7f.b(obj);
                    return new t83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (vp7) this.c;
                sg9Var4 = (sg9) this.b;
                pg9Var3 = (pg9) this.a;
                f7f.b(obj);
                obj2 = obj4;
                try {
                    pg9Var3.a = true;
                    ((xp7) obj2).f(null);
                    Object obj5 = sg9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    ax5 c = xa3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != c03Var) {
                        obj = b;
                        obj3 = obj5;
                        return new t83(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return c03Var;
                } catch (Throwable th) {
                    ((xp7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            aa3Var = (aa3) this.d;
            sg9Var3 = (sg9) this.c;
            pg9Var2 = (pg9) this.b;
            vp7Var = (vp7) this.a;
            f7f.b(obj);
            while (it.hasNext()) {
                tv4 tv4Var = (tv4) it.next();
                this.a = vp7Var;
                this.b = pg9Var2;
                this.c = sg9Var3;
                this.d = aa3Var;
                this.e = it;
                this.h = (byte) 2;
                if (tv4Var.invoke(aa3Var, this) == c03Var) {
                    break;
                }
            }
            sg9Var2 = sg9Var3;
            pg9Var = pg9Var2;
            xp7Var = vp7Var;
            ugaVar.d = null;
            this.a = pg9Var;
            this.b = sg9Var2;
            this.c = xp7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            xp7Var2 = (xp7) xp7Var;
            if (xp7Var2.d(this) != c03Var) {
                sg9Var4 = sg9Var2;
                pg9Var3 = pg9Var;
                obj2 = xp7Var2;
                pg9Var3.a = true;
                ((xp7) obj2).f(null);
                Object obj52 = sg9Var4.a;
                if (obj52 == null) {
                }
                ax5 c2 = xa3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != c03Var) {
                }
            }
            return c03Var;
        }
        sg9Var = (sg9) this.d;
        sg9Var2 = (sg9) this.c;
        pg9Var = (pg9) this.b;
        xp7Var = (vp7) this.a;
        f7f.b(obj);
        sg9Var.a = ((t83) obj).b;
        aa3 aa3Var2 = new aa3(xp7Var, pg9Var, sg9Var2, xa3Var);
        List list = (List) ugaVar.d;
        if (list != null) {
            it = list.iterator();
            vp7Var = xp7Var;
            pg9Var2 = pg9Var;
            sg9Var3 = sg9Var2;
            aa3Var = aa3Var2;
            while (it.hasNext()) {
            }
            sg9Var2 = sg9Var3;
            pg9Var = pg9Var2;
            xp7Var = vp7Var;
        }
        ugaVar.d = null;
        this.a = pg9Var;
        this.b = sg9Var2;
        this.c = xp7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        xp7Var2 = (xp7) xp7Var;
        if (xp7Var2.d(this) != c03Var) {
        }
        return c03Var;
    }
}
