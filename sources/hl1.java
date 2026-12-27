// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hl1 implements w15 {
    public final b23 a;
    public final int b;
    public final r31 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public hl1(Object obj, b23 b23Var, int i, r31 r31Var, byte b) {
        this.d = b;
        this.a = b23Var;
        this.b = i;
        this.c = r31Var;
        this.e = obj;
    }

    public final Object a(cv4 cv4Var, o13 o13Var) {
        Object b = amg.b(new fl1(cv4Var, this, null, (byte) 0), o13Var);
        return b == k23.a ? b : fce.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        o94 o94Var = o94.a;
        b23 b23Var = this.a;
        if (b23Var != o94Var) {
            arrayList.add("context=" + b23Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        r31 r31Var = r31.a;
        r31 r31Var2 = this.c;
        if (r31Var2 != r31Var) {
            arrayList.add("onBufferOverflow=" + r31Var2);
        }
        return getClass().getSimpleName() + '[' + aq2.g(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // bv4
    public final Object f(cv4 cv4Var, o13 o13Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                k23 k23Var = k23.a;
                fce fceVar = fce.a;
                if (i == -3) {
                    b23 context = o13Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    hr2 hr2Var = new hr2((byte) 2);
                    b23 b23Var = this.a;
                    b23 plus = !((Boolean) b23Var.fold(bool, hr2Var)).booleanValue() ? context.plus(b23Var) : hlg.a(context, b23Var, false);
                    if (g46.a(plus, context)) {
                        a = ((bv4) this.e).f(cv4Var, o13Var);
                        if (a != k23Var) {
                            a = fceVar;
                        }
                        if (a != k23Var) {
                            return fceVar;
                        }
                    } else {
                        qr5 qr5Var = qr5.a;
                        if (g46.a(plus.get(qr5Var), context.get(qr5Var))) {
                            b23 context2 = o13Var.getContext();
                            if (!(cv4Var instanceof kpa)) {
                                cv4Var = new nv4(cv4Var, context2);
                            }
                            a = d2g.a(plus, cv4Var, bof.b(plus), new gl1(this, null, (byte) 1), o13Var);
                            if (a != k23Var) {
                                return fceVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(cv4Var, o13Var);
                if (a != k23Var) {
                    return fceVar;
                }
                return a;
            default:
                return a(cv4Var, o13Var);
        }
    }

    @Override // w15
    public final bv4 n(int i, r31 r31Var) {
        r31 r31Var2;
        b23 b23Var = this.a;
        b23Var.getClass();
        r31 r31Var3 = r31.a;
        r31 r31Var4 = this.c;
        int i2 = this.b;
        if (r31Var != r31Var3) {
            r31Var2 = r31Var;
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
            r31Var2 = r31Var4;
        }
        if (b23Var.equals(b23Var) && i == i2 && r31Var2 == r31Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new hl1((wc3) obj, b23Var, i, r31Var2, (byte) 0);
            default:
                return new hl1((bv4) obj, b23Var, i, r31Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((wc3) obj) + "] -> " + b();
            default:
                return ((bv4) obj) + " -> " + b();
        }
    }
}
