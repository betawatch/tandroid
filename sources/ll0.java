// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ll0 extends ka3 {
    public Bitmap a;
    public final /* synthetic */ nl0 b;

    public ll0(nl0 nl0Var) {
        this.b = nl0Var;
    }

    @Override // ka3, d21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // ka3
    public final void release() {
        this.b.o(this);
    }
}
