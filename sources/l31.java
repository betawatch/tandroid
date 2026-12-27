// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l31 extends p31 {
    @Override // p31
    public final float a() {
        return 1.0f;
    }

    @Override // p31
    public final float c() {
        return 1.0f;
    }

    @Override // p31
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // p31
    public final float f() {
        return 0.35f;
    }

    @Override // p31
    public final String h(int i) {
        if (i == 0) {
            return "blitWithMaskEraser";
        }
        if (i == 1) {
            return "compositeWithMaskEraser";
        }
        if (i != 2) {
            return null;
        }
        return "brush";
    }
}
