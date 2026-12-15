// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a21 extends e21 {
    @Override // e21
    public final float a() {
        return 1.0f;
    }

    @Override // e21
    public final float c() {
        return 1.0f;
    }

    @Override // e21
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // e21
    public final float f() {
        return 0.35f;
    }

    @Override // e21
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
