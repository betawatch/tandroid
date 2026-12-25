// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ml1 implements b25 {
    public final i23 a;
    public final int b;
    public final w31 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public ml1(Object obj, i23 i23Var, int i, w31 w31Var, byte b) {
        this.d = b;
        this.a = i23Var;
        this.b = i;
        this.c = w31Var;
        this.e = obj;
    }

    public final Object a(hv4 hv4Var, v13 v13Var) {
        Object b = q2f.b(new kl1(hv4Var, this, null, (byte) 0), v13Var);
        return b == r23.a ? b : etc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        t94 t94Var = t94.a;
        i23 i23Var = this.a;
        if (i23Var != t94Var) {
            arrayList.add("context=" + i23Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        w31 w31Var = w31.a;
        w31 w31Var2 = this.c;
        if (w31Var2 != w31Var) {
            arrayList.add("onBufferOverflow=" + w31Var2);
        }
        return getClass().getSimpleName() + '[' + hq2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // gv4
    public final Object e(hv4 hv4Var, v13 v13Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                r23 r23Var = r23.a;
                etc etcVar = etc.a;
                if (i == -3) {
                    i23 context = v13Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    or2 or2Var = new or2((byte) 2);
                    i23 i23Var = this.a;
                    i23 plus = !((Boolean) i23Var.fold(bool, or2Var)).booleanValue() ? context.plus(i23Var) : w1f.a(context, i23Var, false);
                    if (n46.a(plus, context)) {
                        a = ((gv4) this.e).e(hv4Var, v13Var);
                        if (a != r23Var) {
                            a = etcVar;
                        }
                        if (a != r23Var) {
                            return etcVar;
                        }
                    } else {
                        xr5 xr5Var = xr5.a;
                        if (n46.a(plus.get(xr5Var), context.get(xr5Var))) {
                            i23 context2 = v13Var.getContext();
                            if (!(hv4Var instanceof rpa)) {
                                hv4Var = new sv4(hv4Var, context2);
                            }
                            a = yie.a(plus, hv4Var, y4e.b(plus), new ll1(this, null, (byte) 1), v13Var);
                            if (a != r23Var) {
                                return etcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(hv4Var, v13Var);
                if (a != r23Var) {
                    return etcVar;
                }
                return a;
            default:
                return a(hv4Var, v13Var);
        }
    }

    @Override // b25
    public final gv4 l(int i, w31 w31Var) {
        w31 w31Var2;
        i23 i23Var = this.a;
        i23Var.getClass();
        w31 w31Var3 = w31.a;
        w31 w31Var4 = this.c;
        int i2 = this.b;
        if (w31Var != w31Var3) {
            w31Var2 = w31Var;
        } else {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                        }
                    }
                }
                i = i2;
            }
            w31Var2 = w31Var4;
        }
        if (i23Var.equals(i23Var) && i == i2 && w31Var2 == w31Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new ml1((dd3) obj, i23Var, i, w31Var2, (byte) 0);
            default:
                return new ml1((gv4) obj, i23Var, i, w31Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((dd3) obj) + "] -> " + b();
            default:
                return ((gv4) obj) + " -> " + b();
        }
    }
}
