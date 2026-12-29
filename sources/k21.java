// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k21 extends o21 {
    @Override // o21
    public final float a() {
        return 1.0f;
    }

    @Override // o21
    public final float c() {
        return 1.0f;
    }

    @Override // o21
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // o21
    public final float f() {
        return 0.35f;
    }

    @Override // o21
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
