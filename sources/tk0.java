// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tk0 extends ub3 {
    public Bitmap a;
    public final /* synthetic */ vk0 b;

    public tk0(vk0 vk0Var) {
        this.b = vk0Var;
    }

    @Override // ub3, v11
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // ub3
    public final void release() {
        this.b.o(this);
    }
}
