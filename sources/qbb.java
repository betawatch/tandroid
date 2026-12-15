// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qbb extends cbb {
    public eq1 E;
    public final int w;
    public final int x;
    public int y;

    public qbb(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // cbb
    public final void b(ebb ebbVar) {
        int i;
        if (ebbVar == null || (i = this.y) < 0) {
            return;
        }
        ebbVar.a(this.w, this.x, i, this.E);
    }
}
