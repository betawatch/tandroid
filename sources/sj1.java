// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sj1 implements ew4 {
    public final qz2 a;
    public final int b;
    public final g21 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public sj1(Object obj, qz2 qz2Var, int i, g21 g21Var, byte b) {
        this.d = b;
        this.a = qz2Var;
        this.b = i;
        this.c = g21Var;
        this.e = obj;
    }

    @Override // ew4
    public final up4 C(int i, g21 g21Var) {
        g21 g21Var2;
        qz2 qz2Var = this.a;
        qz2Var.getClass();
        g21 g21Var3 = g21.a;
        g21 g21Var4 = this.c;
        int i2 = this.b;
        if (g21Var != g21Var3) {
            g21Var2 = g21Var;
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
            g21Var2 = g21Var4;
        }
        if (qz2Var.equals(qz2Var) && i == i2 && g21Var2 == g21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new sj1((ha3) obj, qz2Var, i, g21Var2, (byte) 0);
            default:
                return new sj1((up4) obj, qz2Var, i, g21Var2, (byte) 1);
        }
    }

    public final Object a(vp4 vp4Var, dz2 dz2Var) {
        Object b = nne.b(new qj1(vp4Var, this, null, (byte) 0), dz2Var);
        return b == zz2.a ? b : mhc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        e54 e54Var = e54.a;
        qz2 qz2Var = this.a;
        if (qz2Var != e54Var) {
            arrayList.add("context=" + qz2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        g21 g21Var = g21.a;
        g21 g21Var2 = this.c;
        if (g21Var2 != g21Var) {
            arrayList.add("onBufferOverflow=" + g21Var2);
        }
        return getClass().getSimpleName() + '[' + sn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // up4
    public final Object i(vp4 vp4Var, dz2 dz2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                zz2 zz2Var = zz2.a;
                mhc mhcVar = mhc.a;
                if (i == -3) {
                    qz2 context = dz2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    xo2 xo2Var = new xo2((byte) 2);
                    qz2 qz2Var = this.a;
                    qz2 plus = !((Boolean) qz2Var.fold(bool, xo2Var)).booleanValue() ? context.plus(qz2Var) : ume.a(context, qz2Var, false);
                    if (fx5.a(plus, context)) {
                        a = ((up4) this.e).i(vp4Var, dz2Var);
                        if (a != zz2Var) {
                            a = mhcVar;
                        }
                        if (a != zz2Var) {
                            return mhcVar;
                        }
                    } else {
                        pl2 pl2Var = pl2.b;
                        if (fx5.a(plus.get(pl2Var), context.get(pl2Var))) {
                            qz2 context2 = dz2Var.getContext();
                            if (!(vp4Var instanceof vfa)) {
                                vp4Var = new hq4(vp4Var, context2);
                            }
                            a = s4e.a(plus, vp4Var, crd.b(plus), new rj1(this, null, (byte) 1), dz2Var);
                            if (a != zz2Var) {
                                return mhcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(vp4Var, dz2Var);
                if (a != zz2Var) {
                    return mhcVar;
                }
                return a;
            default:
                return a(vp4Var, dz2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((ha3) obj) + "] -> " + b();
            default:
                return ((up4) obj) + " -> " + b();
        }
    }
}
