// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class li1 implements xt4 {
    public final xx2 a;
    public final int b;
    public final y01 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public li1(Object obj, xx2 xx2Var, int i, y01 y01Var, byte b) {
        this.d = b;
        this.a = xx2Var;
        this.b = i;
        this.c = y01Var;
        this.e = obj;
    }

    @Override // xt4
    public final on4 D(int i, y01 y01Var) {
        y01 y01Var2;
        xx2 xx2Var = this.a;
        xx2Var.getClass();
        y01 y01Var3 = y01.a;
        y01 y01Var4 = this.c;
        int i2 = this.b;
        if (y01Var != y01Var3) {
            y01Var2 = y01Var;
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
            y01Var2 = y01Var4;
        }
        if (xx2Var.equals(xx2Var) && i == i2 && y01Var2 == y01Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new li1((m83) obj, xx2Var, i, y01Var2, (byte) 0);
            default:
                return new li1((on4) obj, xx2Var, i, y01Var2, (byte) 1);
        }
    }

    public final Object a(pn4 pn4Var, kx2 kx2Var) {
        Object b = yie.b(new ji1(pn4Var, this, null, (byte) 0), kx2Var);
        return b == gy2.a ? b : edc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        g34 g34Var = g34.a;
        xx2 xx2Var = this.a;
        if (xx2Var != g34Var) {
            arrayList.add("context=" + xx2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        y01 y01Var = y01.a;
        y01 y01Var2 = this.c;
        if (y01Var2 != y01Var) {
            arrayList.add("onBufferOverflow=" + y01Var2);
        }
        return getClass().getSimpleName() + '[' + cm2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // on4
    public final Object j(pn4 pn4Var, kx2 kx2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                gy2 gy2Var = gy2.a;
                edc edcVar = edc.a;
                if (i == -3) {
                    xx2 context = kx2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    hn2 hn2Var = new hn2((byte) 2);
                    xx2 xx2Var = this.a;
                    xx2 plus = !((Boolean) xx2Var.fold(bool, hn2Var)).booleanValue() ? context.plus(xx2Var) : iie.a(context, xx2Var, false);
                    if (xt5.a(plus, context)) {
                        a = ((on4) this.e).j(pn4Var, kx2Var);
                        if (a != gy2Var) {
                            a = edcVar;
                        }
                        if (a != gy2Var) {
                            return edcVar;
                        }
                    } else {
                        ak2 ak2Var = ak2.b;
                        if (xt5.a(plus.get(ak2Var), context.get(ak2Var))) {
                            xx2 context2 = kx2Var.getContext();
                            if (!(pn4Var instanceof wba)) {
                                pn4Var = new co4(pn4Var, context2);
                            }
                            a = d0e.a(plus, pn4Var, smd.b(plus), new ki1(this, null, (byte) 1), kx2Var);
                            if (a != gy2Var) {
                                return edcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(pn4Var, kx2Var);
                if (a != gy2Var) {
                    return edcVar;
                }
                return a;
            default:
                return a(pn4Var, kx2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((m83) obj) + "] -> " + b();
            default:
                return ((on4) obj) + " -> " + b();
        }
    }
}
