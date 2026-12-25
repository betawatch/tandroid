// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p31 extends t31 {
    @Override // t31
    public final float a() {
        return 1.0f;
    }

    @Override // t31
    public final float c() {
        return 1.0f;
    }

    @Override // t31
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // t31
    public final float f() {
        return 0.35f;
    }

    @Override // t31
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
