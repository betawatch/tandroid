// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pj2 extends jc2 {
    public oeb H0;

    @Override // jc2, fo1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // jc2, fo1, ax5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // jc2, fo1
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override // fo1
    public fe2 getItemType() {
        return fe2.K;
    }

    @Override // jc2, fo1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // jc2, fo1, ax5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // jc2
    public final q8 i0(fi7 fi7Var, boolean z) {
        oeb oebVar = this.H0;
        if (oebVar == null) {
            oebVar = new oeb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = oebVar;
        }
        oebVar.a(fi7Var, !z);
        return this.H0;
    }

    @Override // jc2, fo1
    public final void t(fi7 fi7Var, boolean z, boolean z2) {
        oeb oebVar;
        if (!z && (oebVar = this.H0) != null) {
            oebVar.a(null, false);
        }
        super.t(fi7Var, z, z2);
    }
}
