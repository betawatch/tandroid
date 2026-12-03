// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
