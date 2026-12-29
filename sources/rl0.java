// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rl0 extends zb3 {
    public Bitmap a;
    public final /* synthetic */ tl0 b;

    public rl0(tl0 tl0Var) {
        this.b = tl0Var;
    }

    @Override // zb3, p21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // zb3
    public final void release() {
        this.b.o(this);
    }
}
