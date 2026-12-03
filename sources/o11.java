// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o11 extends u11 {
    @Override // u11
    public final float a() {
        return 1.0f;
    }

    @Override // u11
    public final float c() {
        return 1.0f;
    }

    @Override // u11
    public final int d() {
        return R.raw.photo_blur;
    }

    @Override // u11
    public final float f() {
        return 0.35f;
    }

    @Override // u11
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
