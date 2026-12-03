// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kj1 implements mv4 {
    public final jz2 a;
    public final int b;
    public final v11 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public kj1(Object obj, jz2 jz2Var, int i, v11 v11Var, byte b) {
        this.d = b;
        this.a = jz2Var;
        this.b = i;
        this.c = v11Var;
        this.e = obj;
    }

    @Override // mv4
    public final ep4 D(int i, v11 v11Var) {
        v11 v11Var2;
        jz2 jz2Var = this.a;
        jz2Var.getClass();
        v11 v11Var3 = v11.a;
        v11 v11Var4 = this.c;
        int i2 = this.b;
        if (v11Var != v11Var3) {
            v11Var2 = v11Var;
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
            v11Var2 = v11Var4;
        }
        if (jz2Var.equals(jz2Var) && i == i2 && v11Var2 == v11Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new kj1((z93) obj, jz2Var, i, v11Var2, (byte) 0);
            default:
                return new kj1((ep4) obj, jz2Var, i, v11Var2, (byte) 1);
        }
    }

    public final Object a(fp4 fp4Var, wy2 wy2Var) {
        Object b = hle.b(new ij1(fp4Var, this, null, (byte) 0), wy2Var);
        return b == sz2.a ? b : ffc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        x44 x44Var = x44.a;
        jz2 jz2Var = this.a;
        if (jz2Var != x44Var) {
            arrayList.add("context=" + jz2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        v11 v11Var = v11.a;
        v11 v11Var2 = this.c;
        if (v11Var2 != v11Var) {
            arrayList.add("onBufferOverflow=" + v11Var2);
        }
        return getClass().getSimpleName() + '[' + jn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // ep4
    public final Object k(fp4 fp4Var, wy2 wy2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                sz2 sz2Var = sz2.a;
                ffc ffcVar = ffc.a;
                if (i == -3) {
                    jz2 context = wy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    no2 no2Var = new no2((byte) 2);
                    jz2 jz2Var = this.a;
                    jz2 plus = !((Boolean) jz2Var.fold(bool, no2Var)).booleanValue() ? context.plus(jz2Var) : oke.a(context, jz2Var, false);
                    if (ov5.a(plus, context)) {
                        a = ((ep4) this.e).k(fp4Var, wy2Var);
                        if (a != sz2Var) {
                            a = ffcVar;
                        }
                        if (a != sz2Var) {
                            return ffcVar;
                        }
                    } else {
                        gl2 gl2Var = gl2.b;
                        if (ov5.a(plus.get(gl2Var), context.get(gl2Var))) {
                            jz2 context2 = wy2Var.getContext();
                            if (!(fp4Var instanceof pda)) {
                                fp4Var = new qp4(fp4Var, context2);
                            }
                            a = l2e.a(plus, fp4Var, wod.b(plus), new jj1(this, null, (byte) 1), wy2Var);
                            if (a != sz2Var) {
                                return ffcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(fp4Var, wy2Var);
                if (a != sz2Var) {
                    return ffcVar;
                }
                return a;
            default:
                return a(fp4Var, wy2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((z93) obj) + "] -> " + b();
            default:
                return ((ep4) obj) + " -> " + b();
        }
    }
}
