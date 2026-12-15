// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nbb extends zab {
    public eq1 E;
    public final int w;
    public final int x;
    public int y;

    public nbb(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // zab
    public final void b(bbb bbbVar) {
        int i;
        if (bbbVar == null || (i = this.y) < 0) {
            return;
        }
        bbbVar.a(this.w, this.x, i, this.E);
    }
}
