// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qm0 extends df3 {
    public Bitmap a;
    public final /* synthetic */ sm0 b;

    public qm0(sm0 sm0Var) {
        this.b = sm0Var;
    }

    @Override // df3, w31
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // df3
    public final void release() {
        this.b.o(this);
    }
}
