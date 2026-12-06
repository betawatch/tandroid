// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class tz5 extends f06 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = wx.a;
        long j = f06.a;
        ri2 ri2Var = (ri2) unsafe.getObjectVolatile(this, j);
        si2 si2Var = ri2Var instanceof si2 ? (si2) ri2Var : null;
        if (si2Var != null) {
            f06 j2 = si2Var.j();
            while (!j2.s()) {
                ri2 ri2Var2 = (ri2) wx.a.getObjectVolatile(j2, j);
                si2 si2Var2 = ri2Var2 instanceof si2 ? (si2) ri2Var2 : null;
                if (si2Var2 != null) {
                    j2 = si2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // f06
    public final boolean s() {
        return this.d;
    }

    @Override // f06
    public final boolean t() {
        return true;
    }
}
