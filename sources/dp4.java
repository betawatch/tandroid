// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dp4 implements uo4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ uo4 b;
    public final /* synthetic */ Serializable c;

    public dp4(uo4 uo4Var, cd9 cd9Var) {
        this.b = uo4Var;
        this.c = cd9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r11.c(r10, r0) == r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (r11 != r3) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /* JADX WARN: Type inference failed for: r9v14 */
    @Override // uo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, hx2 hx2Var) {
        cp4 cp4Var;
        int i;
        hp4 hp4Var;
        Object obj2;
        int i2;
        ?? r9;
        dp4 dp4Var;
        byte b = this.a;
        Object obj3 = fgf.a;
        Object obj4 = dy2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (hx2Var instanceof cp4) {
                        cp4Var = (cp4) hx2Var;
                        int i3 = cp4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            cp4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = cp4Var.b;
                            i = cp4Var.d;
                            if (i != 0) {
                                x7i.b(obj5);
                                uo4 uo4Var = this.b;
                                cp4Var.a = this;
                                cp4Var.d = 1;
                                Object c = uo4Var.c(obj, cp4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    une.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                dp4 dp4Var2 = cp4Var.a;
                                x7i.b(obj5);
                                this = dp4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((cd9) this.c).a = th;
                    throw th;
                }
                cp4Var = new cp4(this, hx2Var);
                Object obj52 = cp4Var.b;
                i = cp4Var.d;
            default:
                if (hx2Var instanceof hp4) {
                    hp4Var = (hp4) hx2Var;
                    int i4 = hp4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        hp4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = hp4Var.b;
                        i2 = hp4Var.c;
                        if (i2 != 0) {
                            x7i.b(obj2);
                            h83 h83Var = (h83) this.c;
                            hp4Var.a = this;
                            hp4Var.e = obj;
                            hp4Var.c = 1;
                            obj2 = h83Var.invoke(obj, hp4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    une.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                dp4 dp4Var3 = hp4Var.a;
                                x7i.b(obj2);
                                dp4Var = dp4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(dp4Var);
                            }
                            obj = hp4Var.e;
                            dp4 dp4Var4 = hp4Var.a;
                            x7i.b(obj2);
                            r9 = dp4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            uo4 uo4Var2 = r9.b;
                            hp4Var.a = r9;
                            hp4Var.e = null;
                            hp4Var.c = 2;
                            dp4Var = r9;
                            break;
                        } else {
                            z = false;
                            dp4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                hp4Var = new hp4(this, hx2Var);
                obj2 = hp4Var.b;
                i2 = hp4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public dp4(h83 h83Var, uo4 uo4Var) {
        this.c = h83Var;
        this.b = uo4Var;
    }
}
