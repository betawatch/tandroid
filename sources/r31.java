// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r31 extends v31 {
    @Override // v31
    public final float a() {
        return 1.0f;
    }

    @Override // v31
    public final float c() {
        return 1.0f;
    }

    @Override // v31
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // v31
    public final float f() {
        return 0.35f;
    }

    @Override // v31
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
