// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rbb extends dbb {
    public jq1 H;
    public final int w;
    public final int x;
    public int y;

    public rbb(Context context, int i, int i2, mh0 mh0Var, int i3) {
        super(context, i2, mh0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // dbb
    public final void b(fbb fbbVar) {
        int i;
        if (fbbVar == null || (i = this.y) < 0) {
            return;
        }
        fbbVar.a(this.w, this.x, i, this.H);
    }
}
