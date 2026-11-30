// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gl4 extends sgb {
    public hl4 n;
    public uy0 o;

    @Override // sgb
    public final boolean c(i18 i18Var, long j, gbb gbbVar) {
        byte[] bArr = i18Var.a;
        hl4 hl4Var = this.n;
        if (hl4Var == null) {
            hl4 hl4Var2 = new hl4(17, bArr);
            this.n = hl4Var2;
            mp4 a = hl4Var2.c(Arrays.copyOfRange(bArr, 9, i18Var.c), null).a();
            a.r = oi7.n("audio/ogg");
            gbbVar.b = new np4(a);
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
                gbbVar.c = uy0Var;
            }
            ((np4) gbbVar.b).getClass();
            return false;
        }
        uh2 b2 = iqe.b(i18Var);
        hl4 hl4Var3 = new hl4(hl4Var.a, hl4Var.b, hl4Var.c, hl4Var.d, hl4Var.e, hl4Var.g, hl4Var.h, hl4Var.j, b2, hl4Var.l);
        this.n = hl4Var3;
        uy0 uy0Var2 = new uy0();
        uy0Var2.c = hl4Var3;
        uy0Var2.d = b2;
        uy0Var2.a = -1L;
        uy0Var2.b = -1L;
        this.o = uy0Var2;
        return true;
    }

    @Override // sgb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
