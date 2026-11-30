// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bl4 extends lfb {
    public cl4 n;
    public uy0 o;

    @Override // lfb
    public final boolean c(b08 b08Var, long j, z9b z9bVar) {
        byte[] bArr = b08Var.a;
        cl4 cl4Var = this.n;
        if (cl4Var == null) {
            cl4 cl4Var2 = new cl4(17, bArr);
            this.n = cl4Var2;
            hp4 a = cl4Var2.c(Arrays.copyOfRange(bArr, 9, b08Var.c), null).a();
            a.r = lh7.n("audio/ogg");
            z9bVar.b = new ip4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            uy0 uy0Var = this.o;
            if (uy0Var != null) {
                uy0Var.a = j;
                z9bVar.c = uy0Var;
            }
            ((ip4) z9bVar.b).getClass();
            return false;
        }
        th2 b2 = ioe.b(b08Var);
        cl4 cl4Var3 = new cl4(cl4Var.a, cl4Var.b, cl4Var.c, cl4Var.d, cl4Var.e, cl4Var.g, cl4Var.h, cl4Var.j, b2, cl4Var.l);
        this.n = cl4Var3;
        uy0 uy0Var2 = new uy0();
        uy0Var2.c = cl4Var3;
        uy0Var2.d = b2;
        uy0Var2.a = -1L;
        uy0Var2.b = -1L;
        this.o = uy0Var2;
        return true;
    }

    @Override // lfb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
