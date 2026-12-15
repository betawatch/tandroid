// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ih2 extends fa2 {
    public v4b E0;

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fa2, lm1, zq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public ta7 getCurrentPosition() {
        return null;
    }

    @Override // lm1
    public bc2 getItemType() {
        return bc2.H;
    }

    @Override // fa2, lm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // fa2, lm1, zq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fa2
    public final q8 j0(bb7 bb7Var, boolean z) {
        v4b v4bVar = this.E0;
        if (v4bVar == null) {
            v4bVar = new v4b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = v4bVar;
        }
        v4bVar.a(bb7Var, !z);
        return this.E0;
    }

    @Override // fa2, lm1
    public final void w(bb7 bb7Var, boolean z, boolean z2) {
        v4b v4bVar;
        if (!z && (v4bVar = this.E0) != null) {
            v4bVar.a(null, false);
        }
        super.w(bb7Var, z, z2);
    }
}
