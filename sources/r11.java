// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r11 extends v11 {
    @Override // v11
    public final float a() {
        return 1.0f;
    }

    @Override // v11
    public final float c() {
        return 1.0f;
    }

    @Override // v11
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // v11
    public final float f() {
        return 0.35f;
    }

    @Override // v11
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
