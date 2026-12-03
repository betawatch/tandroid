// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class n7b extends z6b {
    public yp1 E;
    public final int w;
    public final int x;
    public int y;

    public n7b(Context context, int i, int i2, mg0 mg0Var, int i3) {
        super(context, i2, mg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // z6b
    public final void b(b7b b7bVar) {
        int i;
        if (b7bVar == null || (i = this.y) < 0) {
            return;
        }
        b7bVar.a(this.w, this.x, i, this.E);
    }
}
