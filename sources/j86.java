// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class j86 extends v86 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j86() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ez.a;
        long j = v86.a;
        nl2 nl2Var = (nl2) unsafe.getObjectVolatile(this, j);
        ol2 ol2Var = nl2Var instanceof ol2 ? (ol2) nl2Var : null;
        if (ol2Var != null) {
            v86 j2 = ol2Var.j();
            while (!j2.s()) {
                nl2 nl2Var2 = (nl2) ez.a.getObjectVolatile(j2, j);
                ol2 ol2Var2 = nl2Var2 instanceof ol2 ? (ol2) nl2Var2 : null;
                if (ol2Var2 != null) {
                    j2 = ol2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // v86
    public final boolean s() {
        return this.d;
    }

    @Override // v86
    public final boolean t() {
        return true;
    }
}
