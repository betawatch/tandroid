// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e00 extends f7f {
    public final /* synthetic */ m00 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e00(m00 m00Var, j00 j00Var) {
        super(j00Var);
        this.g = m00Var;
    }

    @Override // f7f
    public final void b(s7f s7fVar) {
        if ((s7fVar.a.c() & 8) != 0) {
            m00 m00Var = this.g;
            m00Var.X = false;
            m00Var.b.removeCallbacks(m00Var.Y);
        }
        super.b(s7fVar);
    }

    @Override // f7f
    public final void c(s7f s7fVar) {
        m00 m00Var = this.g;
        c00 c00Var = m00Var.Y;
        j00 j00Var = m00Var.b;
        if (Build.VERSION.SDK_INT < 30 || (s7fVar.a.c() & 8) == 0) {
            return;
        }
        m00Var.X = true;
        j00Var.removeCallbacks(c00Var);
        j00Var.postDelayed(c00Var, 150L);
    }

    @Override // f7f
    public final y4b e(s7f s7fVar, y4b y4bVar) {
        if ((s7fVar.a.c() & 8) != 0) {
            m00 m00Var = this.g;
            m00Var.X = false;
            m00Var.b.removeCallbacks(m00Var.Y);
        }
        super.e(s7fVar, y4bVar);
        return y4bVar;
    }
}
