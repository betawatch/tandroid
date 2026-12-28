// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ob2 extends y92 {
    @Override // y92, z92, om1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // y92, z92, om1, cr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // y92, z92, om1
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override // om1
    public ub2 getItemType() {
        return ub2.H;
    }

    @Override // y92, z92, om1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // y92, z92, om1, cr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // y92
    public final o61 m0() {
        return new i15(this, getCurrentAccount(), getResourcesProvider());
    }
}
