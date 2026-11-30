// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q01 extends w01 {
    @Override // w01
    public final float a() {
        return 1.0f;
    }

    @Override // w01
    public final float c() {
        return 1.0f;
    }

    @Override // w01
    public final int d() {
        return R.raw.photo_blur;
    }

    @Override // w01
    public final float f() {
        return 0.35f;
    }

    @Override // w01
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
