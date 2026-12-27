// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gd3 extends uyb implements v05 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ kd3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd3(ap9 ap9Var, kd3 kd3Var, yo9 yo9Var, o13 o13Var) {
        super(1, o13Var);
        this.e = ap9Var;
        this.c = kd3Var;
        this.f = yo9Var;
    }

    @Override // hi0
    public final o13 create(o13 o13Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        kd3 kd3Var = this.c;
        switch (b) {
            case 0:
                return new gd3((ap9) obj2, kd3Var, (yo9) obj, o13Var);
            default:
                return new gd3(kd3Var, (b23) obj2, (j15) obj, o13Var);
        }
    }

    @Override // v05
    public final Object invoke(Object obj) {
        byte b = this.a;
        fce fceVar = fce.a;
        o13 o13Var = (o13) obj;
        switch (b) {
        }
        return ((gd3) create(o13Var)).invokeSuspend(fceVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ap9 ap9Var;
        yo9 yo9Var;
        gb3 gb3Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        k23 k23Var = k23.a;
        kd3 kd3Var = this.c;
        switch (b) {
            case 0:
                yo9 yo9Var2 = (yo9) obj3;
                ap9 ap9Var2 = (ap9) obj4;
                byte b2 = this.b;
                try {
                } catch (o23 unused) {
                    Object obj5 = ap9Var2.a;
                    this.d = yo9Var2;
                    this.b = (byte) 3;
                    obj = kd3Var.i(obj5, true, this);
                    if (obj == k23Var) {
                        return k23Var;
                    }
                }
                if (b2 == 0) {
                    c4h.b(obj);
                    this.d = ap9Var2;
                    this.b = (byte) 1;
                    obj = ((ql4) kd3Var.j.getValue()).a(new tc3(3, (o13) null), this);
                    if (obj == k23Var) {
                        return k23Var;
                    }
                    ap9Var = ap9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            yo9Var = (yo9) ((Serializable) this.d);
                            c4h.b(obj);
                            yo9Var.a = ((Number) obj).intValue();
                            return fce.a;
                        }
                        if (b2 != 3) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yo9Var2 = (yo9) ((Serializable) this.d);
                        c4h.b(obj);
                        yo9Var2.a = ((Number) obj).intValue();
                        return fce.a;
                    }
                    ap9Var = (ap9) ((Serializable) this.d);
                    c4h.b(obj);
                }
                ap9Var.a = obj;
                z36 c = kd3Var.c();
                this.d = yo9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == k23Var) {
                    return k23Var;
                }
                yo9Var = yo9Var2;
                yo9Var.a = ((Number) obj).intValue();
                return fce.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    c4h.b(obj);
                    this.b = (byte) 1;
                    obj = kd3Var.h(true, this);
                    if (obj == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            c4h.b(obj);
                            return obj6;
                        }
                        gb3Var = (gb3) this.d;
                        c4h.b(obj);
                        obj2 = gb3Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == gb3Var.c) {
                            ujd.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!g46.a(gb3Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (kd3Var.i(obj, true, this) == k23Var) {
                                return k23Var;
                            }
                        }
                        return obj;
                    }
                    c4h.b(obj);
                }
                gb3Var = (gb3) obj;
                gl1 gl1Var = new gl1((j15) obj3, gb3Var, null, (byte) 4);
                this.d = gb3Var;
                this.b = (byte) 2;
                obj = z0g.c((b23) obj4, gl1Var, this);
                if (obj == k23Var) {
                    return k23Var;
                }
                obj2 = gb3Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == gb3Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd3(kd3 kd3Var, b23 b23Var, j15 j15Var, o13 o13Var) {
        super(1, o13Var);
        this.c = kd3Var;
        this.e = b23Var;
        this.f = j15Var;
    }
}
