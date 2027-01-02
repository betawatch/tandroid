// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aj1 implements ot4 {
    public final uw2 a;
    public final int b;
    public final a21 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public aj1(Object obj, uw2 uw2Var, int i, a21 a21Var, byte b) {
        this.d = b;
        this.a = uw2Var;
        this.b = i;
        this.c = a21Var;
        this.e = obj;
    }

    @Override // ot4
    public final zm4 I(int i, a21 a21Var) {
        a21 a21Var2;
        uw2 uw2Var = this.a;
        uw2Var.getClass();
        a21 a21Var3 = a21.a;
        a21 a21Var4 = this.c;
        int i2 = this.b;
        if (a21Var != a21Var3) {
            a21Var2 = a21Var;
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
            a21Var2 = a21Var4;
        }
        if (uw2Var.equals(uw2Var) && i == i2 && a21Var2 == a21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new aj1((i73) obj, uw2Var, i, a21Var2, (byte) 0);
            default:
                return new aj1((zm4) obj, uw2Var, i, a21Var2, (byte) 1);
        }
    }

    public final Object a(an4 an4Var, iw2 iw2Var) {
        Object b = uqh.b(new yi1(an4Var, this, null, (byte) 0), iw2Var);
        return b == dx2.a ? b : egf.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        j24 j24Var = j24.a;
        uw2 uw2Var = this.a;
        if (uw2Var != j24Var) {
            arrayList.add("context=" + uw2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        a21 a21Var = a21.a;
        a21 a21Var2 = this.c;
        if (a21Var2 != a21Var) {
            arrayList.add("onBufferOverflow=" + a21Var2);
        }
        return getClass().getSimpleName() + '[' + dl2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // zm4
    public final Object q(an4 an4Var, iw2 iw2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                dx2 dx2Var = dx2.a;
                egf egfVar = egf.a;
                if (i == -3) {
                    uw2 context = iw2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    km2 km2Var = new km2((byte) 2);
                    uw2 uw2Var = this.a;
                    uw2 plus = !((Boolean) uw2Var.fold(bool, km2Var)).booleanValue() ? context.plus(uw2Var) : oqh.a(context, uw2Var, false);
                    if (mt5.a(plus, context)) {
                        a = ((zm4) this.e).q(an4Var, iw2Var);
                        if (a != dx2Var) {
                            a = egfVar;
                        }
                        if (a != dx2Var) {
                            return egfVar;
                        }
                    } else {
                        fh5 fh5Var = fh5.b;
                        if (mt5.a(plus.get(fh5Var), context.get(fh5Var))) {
                            uw2 context2 = iw2Var.getContext();
                            if (!(an4Var instanceof g7a)) {
                                an4Var = new ln4(an4Var, context2);
                            }
                            a = vch.a(plus, an4Var, arg.b(plus), new zi1(this, null, (byte) 1), iw2Var);
                            if (a != dx2Var) {
                                return egfVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(an4Var, iw2Var);
                if (a != dx2Var) {
                    return egfVar;
                }
                return a;
            default:
                return a(an4Var, iw2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((i73) obj) + "] -> " + b();
            default:
                return ((zm4) obj) + " -> " + b();
        }
    }
}
