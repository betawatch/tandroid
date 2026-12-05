// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hn4 extends ekb {
    public in4 n;
    public sz0 o;

    @Override // ekb
    public final boolean c(l48 l48Var, long j, dkb dkbVar) {
        byte[] bArr = l48Var.a;
        in4 in4Var = this.n;
        if (in4Var == null) {
            in4 in4Var2 = new in4(17, bArr);
            this.n = in4Var2;
            lr4 a = in4Var2.c(Arrays.copyOfRange(bArr, 9, l48Var.c), null).a();
            a.r = uk7.n("audio/ogg");
            dkbVar.b = new mr4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            sz0 sz0Var = this.o;
            if (sz0Var != null) {
                sz0Var.a = j;
                dkbVar.c = sz0Var;
            }
            ((mr4) dkbVar.b).getClass();
            return false;
        }
        y17 b2 = due.b(l48Var);
        in4 in4Var3 = new in4(in4Var.a, in4Var.b, in4Var.c, in4Var.d, in4Var.e, in4Var.g, in4Var.h, in4Var.j, b2, in4Var.l);
        this.n = in4Var3;
        sz0 sz0Var2 = new sz0();
        sz0Var2.c = in4Var3;
        sz0Var2.d = b2;
        sz0Var2.a = -1L;
        sz0Var2.b = -1L;
        this.o = sz0Var2;
        return true;
    }

    @Override // ekb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
