// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gj2 extends bc2 {
    public ieb H0;

    @Override // bc2, zn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // bc2, zn1, rw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // bc2, zn1
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override // zn1
    public xd2 getItemType() {
        return xd2.K;
    }

    @Override // bc2, zn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // bc2, zn1, rw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // bc2
    public final q8 j0(vh7 vh7Var, boolean z) {
        ieb iebVar = this.H0;
        if (iebVar == null) {
            iebVar = new ieb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = iebVar;
        }
        iebVar.a(vh7Var, !z);
        return this.H0;
    }

    @Override // bc2, zn1
    public final void r(vh7 vh7Var, boolean z, boolean z2) {
        ieb iebVar;
        if (!z && (iebVar = this.H0) != null) {
            iebVar.a(null, false);
        }
        super.r(vh7Var, z, z2);
    }
}
