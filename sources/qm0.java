// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qm0 extends bf3 {
    public Bitmap a;
    public final /* synthetic */ sm0 b;

    public qm0(sm0 sm0Var) {
        this.b = sm0Var;
    }

    @Override // bf3, u31
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // bf3
    public final void release() {
        this.b.o(this);
    }
}
