// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j9b extends v8b {
    public dq1 E;
    public final int w;
    public final int x;
    public int y;

    public j9b(Context context, int i, int i2, rg0 rg0Var, int i3) {
        super(context, i2, rg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // v8b
    public final void b(x8b x8bVar) {
        int i;
        if (x8bVar == null || (i = this.y) < 0) {
            return;
        }
        x8bVar.a(this.w, this.x, i, this.E);
    }
}
