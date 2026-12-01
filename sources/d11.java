// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d11 extends h11 {
    @Override // h11
    public final float a() {
        return 1.0f;
    }

    @Override // h11
    public final float c() {
        return 1.0f;
    }

    @Override // h11
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // h11
    public final float f() {
        return 0.35f;
    }

    @Override // h11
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
