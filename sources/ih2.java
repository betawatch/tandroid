// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ih2 extends fa2 {
    public r4b E0;

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fa2, lm1, wq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public pa7 getCurrentPosition() {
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

    @Override // fa2, lm1, wq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fa2
    public final q8 j0(xa7 xa7Var, boolean z) {
        r4b r4bVar = this.E0;
        if (r4bVar == null) {
            r4bVar = new r4b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = r4bVar;
        }
        r4bVar.a(xa7Var, !z);
        return this.E0;
    }

    @Override // fa2, lm1
    public final void v(xa7 xa7Var, boolean z, boolean z2) {
        r4b r4bVar;
        if (!z && (r4bVar = this.E0) != null) {
            r4bVar.a(null, false);
        }
        super.v(xa7Var, z, z2);
    }
}
