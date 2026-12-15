// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class je2 extends ea2 {
    @Override // lm1
    public final void e0(xa7 xa7Var, boolean z) {
        super.e0(xa7Var, z || (xa7Var != null && xa7Var.D == 21));
    }

    @Override // ea2, fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ea2, fa2, lm1, wq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, fa2, lm1
    public pa7 getCurrentPosition() {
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

    @Override // ea2, fa2, lm1, wq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ea2
    public final h61 l0() {
        return new zu7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override // ea2, fa2, lm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xa7 messageObject = getMessageObject();
        if (messageObject == null || messageObject.D != 21) {
            return;
        }
        super.e0(messageObject, true);
    }
}
