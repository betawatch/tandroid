// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ug2 extends aa2 {
    public x4b H0;

    @Override // aa2, pm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // aa2, pm1, er5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // aa2, pm1
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override // pm1
    public vb2 getItemType() {
        return vb2.K;
    }

    @Override // aa2, pm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // aa2, pm1, er5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // aa2
    public final o8 k0(dc7 dc7Var, boolean z) {
        x4b x4bVar = this.H0;
        if (x4bVar == null) {
            x4bVar = new x4b(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = x4bVar;
        }
        x4bVar.a(dc7Var, !z);
        return this.H0;
    }

    @Override // aa2, pm1
    public final void u(dc7 dc7Var, boolean z, boolean z2) {
        x4b x4bVar;
        if (!z && (x4bVar = this.H0) != null) {
            x4bVar.a(null, false);
        }
        super.u(dc7Var, z, z2);
    }
}
