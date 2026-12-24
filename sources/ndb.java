// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ndb extends zcb {
    public bq1 E;
    public final int w;
    public final int x;
    public int y;

    public ndb(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // zcb
    public final void b(bdb bdbVar) {
        int i;
        if (bdbVar == null || (i = this.y) < 0) {
            return;
        }
        bdbVar.a(this.w, this.x, i, this.E);
    }
}
