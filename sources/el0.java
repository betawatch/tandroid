// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class el0 extends kc3 {
    public Bitmap a;
    public final /* synthetic */ gl0 b;

    public el0(gl0 gl0Var) {
        this.b = gl0Var;
    }

    @Override // kc3, c21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // kc3
    public final void release() {
        this.b.o(this);
    }
}
