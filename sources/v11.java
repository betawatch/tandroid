// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v11 extends b21 {
    @Override // b21
    public final float a() {
        return 1.0f;
    }

    @Override // b21
    public final float c() {
        return 1.0f;
    }

    @Override // b21
    public final int d() {
        return R.raw.photo_blur;
    }

    @Override // b21
    public final float f() {
        return 0.35f;
    }

    @Override // b21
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
