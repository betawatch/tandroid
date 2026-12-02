// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b11 extends h11 {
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
        return R.raw.photo_blur;
    }

    @Override // h11
    public final float f() {
        return 0.35f;
    }

    @Override // h11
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
