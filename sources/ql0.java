// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ql0 extends zd3 {
    public Bitmap a;
    public final /* synthetic */ sl0 b;

    public ql0(sl0 sl0Var) {
        this.b = sl0Var;
    }

    @Override // zd3, w21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // zd3
    public final void release() {
        this.b.o(this);
    }
}
