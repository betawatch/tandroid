// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p11 extends t11 {
    @Override // t11
    public final float a() {
        return 1.0f;
    }

    @Override // t11
    public final float c() {
        return 1.0f;
    }

    @Override // t11
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // t11
    public final float f() {
        return 0.35f;
    }

    @Override // t11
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
