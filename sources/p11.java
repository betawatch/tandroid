// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
