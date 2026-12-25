// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nj2 extends hc2 {
    public pdb H0;

    @Override // hc2, do1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // hc2, do1, ww5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // hc2, do1
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override // do1
    public ee2 getItemType() {
        return ee2.K;
    }

    @Override // hc2, do1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // hc2, do1, ww5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // hc2
    public final q8 i0(qh7 qh7Var, boolean z) {
        pdb pdbVar = this.H0;
        if (pdbVar == null) {
            pdbVar = new pdb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = pdbVar;
        }
        pdbVar.a(qh7Var, !z);
        return this.H0;
    }

    @Override // hc2, do1
    public final void t(qh7 qh7Var, boolean z, boolean z2) {
        pdb pdbVar;
        if (!z && (pdbVar = this.H0) != null) {
            pdbVar.a(null, false);
        }
        super.t(qh7Var, z, z2);
    }
}
