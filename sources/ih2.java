// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ih2 extends fa2 {
    public u4b E0;

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fa2, lm1, yq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public sa7 getCurrentPosition() {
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

    @Override // fa2, lm1, yq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fa2
    public final q8 j0(ab7 ab7Var, boolean z) {
        u4b u4bVar = this.E0;
        if (u4bVar == null) {
            u4bVar = new u4b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = u4bVar;
        }
        u4bVar.a(ab7Var, !z);
        return this.E0;
    }

    @Override // fa2, lm1
    public final void w(ab7 ab7Var, boolean z, boolean z2) {
        u4b u4bVar;
        if (!z && (u4bVar = this.E0) != null) {
            u4bVar.a(null, false);
        }
        super.w(ab7Var, z, z2);
    }
}
