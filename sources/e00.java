// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e00 extends u8f {
    public final /* synthetic */ m00 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e00(m00 m00Var, j00 j00Var) {
        super(j00Var);
        this.g = m00Var;
    }

    @Override // u8f
    public final void b(h9f h9fVar) {
        if ((h9fVar.a.c() & 8) != 0) {
            m00 m00Var = this.g;
            m00Var.X = false;
            m00Var.b.removeCallbacks(m00Var.Y);
        }
        super.b(h9fVar);
    }

    @Override // u8f
    public final void c(h9f h9fVar) {
        m00 m00Var = this.g;
        c00 c00Var = m00Var.Y;
        j00 j00Var = m00Var.b;
        if (Build.VERSION.SDK_INT < 30 || (h9fVar.a.c() & 8) == 0) {
            return;
        }
        m00Var.X = true;
        j00Var.removeCallbacks(c00Var);
        j00Var.postDelayed(c00Var, 150L);
    }

    @Override // u8f
    public final x5b e(h9f h9fVar, x5b x5bVar) {
        if ((h9fVar.a.c() & 8) != 0) {
            m00 m00Var = this.g;
            m00Var.X = false;
            m00Var.b.removeCallbacks(m00Var.Y);
        }
        super.e(h9fVar, x5bVar);
        return x5bVar;
    }
}
