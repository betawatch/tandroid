// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tk0 extends tb3 {
    public Bitmap a;
    public final /* synthetic */ vk0 b;

    public tk0(vk0 vk0Var) {
        this.b = vk0Var;
    }

    @Override // tb3, v11
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // tb3
    public final void release() {
        this.b.o(this);
    }
}
