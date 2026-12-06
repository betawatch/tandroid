// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pu2 extends d21 {
    public final b21 G;

    public pu2(int i, b21 b21Var) {
        super(i);
        this.G = b21Var;
        if (b21Var != b21.a) {
            if (i >= 1) {
                return;
            }
            dma.i(xg4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + rf9.a(d21.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        b21 b21Var = this.G;
        b21 b21Var2 = b21.c;
        chc chcVar = chc.a;
        if (b21Var == b21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof vk1) || (d instanceof uk1)) ? d : chcVar;
        }
        Object obj2 = f21.d;
        xk1 xk1Var = (xk1) wx.a.getObjectVolatile(this, d21.E);
        while (true) {
            long andIncrement = d21.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = f21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (xk1Var.d != j3) {
                xk1 i3 = i(j3, xk1Var);
                if (i3 != null) {
                    xk1Var = i3;
                } else if (r) {
                    return new uk1(n());
                }
            }
            int D = D(xk1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                xk1Var.b();
                return chcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    fpb.c("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        xk1Var.b();
                    }
                    return new uk1(n());
                }
                if (D == 5) {
                    xk1Var.b();
                }
            } else {
                if (r) {
                    xk1Var.i();
                    return new uk1(n());
                }
                nwc nwcVar = obj2 instanceof nwc ? (nwc) obj2 : null;
                if (nwcVar != null) {
                    nwcVar.a(xk1Var, i2 + i);
                }
                f((xk1Var.d * j2) + i2);
            }
        }
    }

    @Override // d21, sba
    public final Object a(bz2 bz2Var, Object obj) {
        if (G(obj, true) instanceof uk1) {
            throw n();
        }
        return chc.a;
    }

    @Override // d21, sba
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // d21
    public final boolean u() {
        return this.G == b21.b;
    }
}
