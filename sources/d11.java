// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
