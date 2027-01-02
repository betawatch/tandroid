// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t11 extends x11 {
    @Override // x11
    public final float a() {
        return 1.0f;
    }

    @Override // x11
    public final float c() {
        return 1.0f;
    }

    @Override // x11
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // x11
    public final float f() {
        return 0.35f;
    }

    @Override // x11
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
