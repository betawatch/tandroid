// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class je2 extends ea2 {
    @Override // lm1
    public final void e0(bb7 bb7Var, boolean z) {
        super.e0(bb7Var, z || (bb7Var != null && bb7Var.D == 21));
    }

    @Override // ea2, fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ea2, fa2, lm1, zq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, fa2, lm1
    public ta7 getCurrentPosition() {
        return null;
    }

    @Override // lm1
    public bc2 getItemType() {
        return bc2.G;
    }

    @Override // ea2, fa2, lm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ea2, fa2, lm1, zq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ea2
    public final h61 l0() {
        return new dv7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // ea2, fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bb7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.e0(messageObject, true);
    }
}
