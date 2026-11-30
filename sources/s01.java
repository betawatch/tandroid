// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s01 extends w01 {
    @Override // w01
    public final float a() {
        return 1.0f;
    }

    @Override // w01
    public final float c() {
        return 1.0f;
    }

    @Override // w01
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // w01
    public final float f() {
        return 0.35f;
    }

    @Override // w01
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
