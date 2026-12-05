// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r93 extends hnb implements vu4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ na3 n;
    public final /* synthetic */ ofa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r93(na3 na3Var, ofa ofaVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.n = na3Var;
        this.r = ofaVar;
    }

    @Override // og0
    public final wy2 create(wy2 wy2Var) {
        return new r93(this.n, this.r, wy2Var);
    }

    @Override // vu4
    public final Object invoke(Object obj) {
        return ((r93) create((wy2) obj)).invokeSuspend(vgc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        io7 ko7Var;
        bf9 bf9Var;
        ef9 ef9Var;
        ef9 ef9Var2;
        Iterator it;
        io7 io7Var;
        bf9 bf9Var2;
        ef9 ef9Var3;
        q93 q93Var;
        ko7 ko7Var2;
        ef9 ef9Var4;
        bf9 bf9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        ofa ofaVar = this.r;
        na3 na3Var = this.n;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            e6f.b(obj);
            ko7Var = new ko7();
            bf9Var = new bf9();
            ef9Var = new ef9();
            this.a = ko7Var;
            this.b = bf9Var;
            this.c = ef9Var;
            this.d = ef9Var;
            this.h = (byte) 1;
            obj = na3Var.h(true, this);
            if (obj != sz2Var) {
                ef9Var2 = ef9Var;
            }
            return sz2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    e6f.b(obj);
                    return new j83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (io7) this.c;
                ef9Var4 = (ef9) this.b;
                bf9Var3 = (bf9) this.a;
                e6f.b(obj);
                obj2 = obj4;
                try {
                    bf9Var3.a = true;
                    ((ko7) obj2).f(null);
                    Object obj5 = ef9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    rv5 c = na3Var.c();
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
                    ((ko7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            q93Var = (q93) this.d;
            ef9Var3 = (ef9) this.c;
            bf9Var2 = (bf9) this.b;
            io7Var = (io7) this.a;
            e6f.b(obj);
            while (it.hasNext()) {
                jv4 jv4Var = (jv4) it.next();
                this.a = io7Var;
                this.b = bf9Var2;
                this.c = ef9Var3;
                this.d = q93Var;
                this.e = it;
                this.h = (byte) 2;
                if (jv4Var.invoke(q93Var, this) == sz2Var) {
                    break;
                }
            }
            ef9Var2 = ef9Var3;
            bf9Var = bf9Var2;
            ko7Var = io7Var;
            ofaVar.c = null;
            this.a = bf9Var;
            this.b = ef9Var2;
            this.c = ko7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            ko7Var2 = (ko7) ko7Var;
            if (ko7Var2.d(this) != sz2Var) {
                ef9Var4 = ef9Var2;
                bf9Var3 = bf9Var;
                obj2 = ko7Var2;
                bf9Var3.a = true;
                ((ko7) obj2).f(null);
                Object obj52 = ef9Var4.a;
                if (obj52 == null) {
                }
                rv5 c2 = na3Var.c();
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
        ef9Var = (ef9) this.d;
        ef9Var2 = (ef9) this.c;
        bf9Var = (bf9) this.b;
        ko7Var = (io7) this.a;
        e6f.b(obj);
        ef9Var.a = ((j83) obj).b;
        q93 q93Var2 = new q93(ko7Var, bf9Var, ef9Var2, na3Var);
        List list = (List) ofaVar.c;
        if (list != null) {
            it = list.iterator();
            io7Var = ko7Var;
            bf9Var2 = bf9Var;
            ef9Var3 = ef9Var2;
            q93Var = q93Var2;
            while (it.hasNext()) {
            }
            ef9Var2 = ef9Var3;
            bf9Var = bf9Var2;
            ko7Var = io7Var;
        }
        ofaVar.c = null;
        this.a = bf9Var;
        this.b = ef9Var2;
        this.c = ko7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        ko7Var2 = (ko7) ko7Var;
        if (ko7Var2.d(this) != sz2Var) {
        }
        return sz2Var;
    }
}
