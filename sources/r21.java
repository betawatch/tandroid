// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r21 extends v21 {
    @Override // v21
    public final float a() {
        return 1.0f;
    }

    @Override // v21
    public final float c() {
        return 1.0f;
    }

    @Override // v21
    public final int d() {
        return R.raw.photo_eraser;
    }

    @Override // v21
    public final float f() {
        return 0.35f;
    }

    @Override // v21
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
