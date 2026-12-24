// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class je2 extends da2 {
    @Override // im1
    public final void d0(fc7 fc7Var, boolean z) {
        super.d0(fc7Var, z || (fc7Var != null && fc7Var.D == 21));
    }

    @Override // da2, ea2, im1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // da2, ea2, im1, mr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // da2, ea2, im1
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override // im1
    public ac2 getItemType() {
        return ac2.G;
    }

    @Override // da2, ea2, im1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // da2, ea2, im1, mr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // da2
    public final e61 l0() {
        return new iw7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // da2, ea2, im1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fc7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.d0(messageObject, true);
    }
}
