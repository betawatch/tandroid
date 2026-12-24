// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ih2 extends ea2 {
    public q6b E0;

    @Override // ea2, im1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ea2, im1, mr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, im1
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override // im1
    public ac2 getItemType() {
        return ac2.H;
    }

    @Override // ea2, im1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ea2, im1, mr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ea2
    public final q8 j0(fc7 fc7Var, boolean z) {
        q6b q6bVar = this.E0;
        if (q6bVar == null) {
            q6bVar = new q6b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = q6bVar;
        }
        q6bVar.a(fc7Var, !z);
        return this.E0;
    }

    @Override // ea2, im1
    public final void u(fc7 fc7Var, boolean z, boolean z2) {
        q6b q6bVar;
        if (!z && (q6bVar = this.E0) != null) {
            q6bVar.a(null, false);
        }
        super.u(fc7Var, z, z2);
    }
}
