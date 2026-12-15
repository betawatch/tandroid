// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
