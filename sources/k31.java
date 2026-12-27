// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k31 extends o31 {
    @Override // o31
    public final float a() {
        return 1.0f;
    }

    @Override // o31
    public final float c() {
        return 1.0f;
    }

    @Override // o31
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // o31
    public final float f() {
        return 0.35f;
    }

    @Override // o31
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
