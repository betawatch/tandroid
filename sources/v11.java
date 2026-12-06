// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v11 extends z11 {
    @Override // z11
    public final float a() {
        return 1.0f;
    }

    @Override // z11
    public final float c() {
        return 1.0f;
    }

    @Override // z11
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // z11
    public final float f() {
        return 0.35f;
    }

    @Override // z11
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
