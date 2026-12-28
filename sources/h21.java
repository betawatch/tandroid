// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h21 extends n21 {
    @Override // n21
    public final float a() {
        return 1.0f;
    }

    @Override // n21
    public final float c() {
        return 1.0f;
    }

    @Override // n21
    public final int d() {
        return R.raw.photo_blur;
    }

    @Override // n21
    public final float f() {
        return 0.35f;
    }

    @Override // n21
    public final String h(int i) {
        if (i == 0) {
            return "blitWithMaskBlurer";
        }
        if (i == 1) {
            return "compositeWithMaskBlurer";
        }
        if (i != 2) {
            return null;
        }
        return "brush";
    }
}
